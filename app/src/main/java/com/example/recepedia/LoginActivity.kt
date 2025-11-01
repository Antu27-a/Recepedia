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


class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnIrregistro = findViewById<Button>(R.id.btnIr)
        btnIrregistro.setOnClickListener {
            startActivity(Intent(baseContext, RegistroActivity::class.java))
        }
        var correo = findViewById<EditText>(R.id.etcorreo)
        var contraseña = findViewById<EditText>(R.id.etcontraseña)
        var btnlogin = findViewById<Button>(R.id.btniniciar)

        btnlogin.setOnClickListener {
            if (contraseña.text.toString() != "") {
                if (correo.text.toString() != "" && Patterns.EMAIL_ADDRESS.matcher(correo.text.toString()).matches()) {
                    login(correo.text.toString(), contraseña.text.toString())
                } else {
                    Toast.makeText(
                        applicationContext,
                        "Escriba un correo valido",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } else {
                Toast.makeText(applicationContext, "Escriba la contraseña", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
    fun login(correo: String, contraseña: String) {
        FirebaseAuth.getInstance().signInWithEmailAndPassword(correo, contraseña)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    var intent = Intent(applicationContext, MainActivity::class.java)
                    intent.putExtra("Correo",task.result.user?.email)
                    intent.putExtra("proveedor","Nose")
                    startActivity(intent)
                } else {
                    Toast.makeText(applicationContext, "Correo o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                }
            }
    }
}