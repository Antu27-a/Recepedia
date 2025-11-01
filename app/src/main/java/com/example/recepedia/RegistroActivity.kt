package com.example.recepedia

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegistroActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val nusuario= findViewById<EditText>(R.id.etusuario)
        val correo = findViewById<EditText>(R.id.etcorreo)
        val contraseña = findViewById<EditText>(R.id.etcontraseña)
        val confcontraseña = findViewById<EditText>(R.id.etconfcontraseña)
        val btncrear_cuenta = findViewById<Button>(R.id.btncrearcuenta)

        val contrat1 = contraseña.text.toString()
        val contrat2 = confcontraseña.text.toString()


        btncrear_cuenta.setOnClickListener {

                if (contraseña.text.toString() != "") {
                    if (contrat1==contrat2){
                        if (correo.text.toString() != "" && Patterns.EMAIL_ADDRESS.matcher(correo.text.toString()).matches()){
                            crearcuenta(nusuario.text.toString(),correo.text.toString(), contraseña.text.toString())
                        } else {
                            Toast.makeText(
                                applicationContext,
                                "Escriba un correo valido",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }else{
                        Toast.makeText(applicationContext, "Las contraseñas no coinciden", Toast.LENGTH_SHORT)
                            .show()
                    }
                } else {
                    Toast.makeText(applicationContext, "Escriba la contraseña", Toast.LENGTH_SHORT)
                        .show()
                }

        }
    }
    fun crearcuenta(nusuario: String, correo: String, contraseña: String) {
        val db = FirebaseFirestore.getInstance()


        db.collection("usuarios")
            .whereEqualTo("nombre", nusuario)
            .get()
            .addOnSuccessListener { documents ->
                if (!documents.isEmpty) {
                    Toast.makeText(applicationContext, "Ese nombre de usuario ya está en uso", Toast.LENGTH_SHORT).show()
                } else {
                    FirebaseAuth.getInstance().createUserWithEmailAndPassword(correo, contraseña)
                        .addOnCompleteListener(this) { task ->
                            if (task.isSuccessful) {
                                val user = FirebaseAuth.getInstance().currentUser
                                if (user != null) {
                                    val userId = user.uid

                                    val datosUsuario = hashMapOf(
                                        "nombre" to nusuario,
                                        "email" to correo
                                    )

                                    db.collection("usuarios").document(userId)
                                        .set(datosUsuario)
                                        .addOnSuccessListener {
                                            Toast.makeText(applicationContext, "Registro exitoso", Toast.LENGTH_SHORT).show()
                                        }
                                        .addOnFailureListener {
                                            Toast.makeText(applicationContext, "Error al guardar los datos", Toast.LENGTH_SHORT).show()
                                        }

                                    val intent = Intent(applicationContext, MainActivity::class.java)
                                    startActivity(intent)
                                }
                            } else {
                                Toast.makeText(
                                    applicationContext,
                                    "Contraseña menor a 6 caracteres o correo ya registrado",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                }
            }
            .addOnFailureListener {
                Toast.makeText(applicationContext, "Error al verificar nombre de usuario", Toast.LENGTH_SHORT).show()
            }
    }
}