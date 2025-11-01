package com.example.recepedia

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

class PerfilActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    private lateinit var usuario: TextView
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_perfil)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        db = Firebase.firestore
        auth = FirebaseAuth.getInstance()

        usuario=findViewById(R.id.txuser)
        val btn = findViewById<ImageButton>(R.id.imagebtn)

        val modify=findViewById<Button>(R.id.modificar)

        modify.setOnClickListener {
            var dialogo= CambiarFragment()
            dialogo.show(supportFragmentManager,"Dialogo")
        }

        val currentUser: FirebaseUser? = auth.currentUser
        if (currentUser != null) {
            btn.setOnClickListener{
                startActivity(Intent(baseContext, MenulogActivity::class.java))
            }
        } else {
            btn.setOnClickListener{
                startActivity(Intent(baseContext, MenuActivity::class.java))
            }

        }
        obtenerNombreUsuario()
    }
    fun obtenerNombreUsuario() {
        val user = FirebaseAuth.getInstance().currentUser
        if (user == null) {
            Toast.makeText(applicationContext, "No hay usuario logueado", Toast.LENGTH_SHORT).show()
            return
        }

        val userId = user.uid
        val db = FirebaseFirestore.getInstance()

        db.collection("usuarios").document(userId)
            .get()
            .addOnSuccessListener { document ->
                if (document != null && document.exists()) {
                    val nombre = document.getString("nombre")
                    usuario.text = nombre ?: "Nombre no disponible"
                } else {
                    usuario.text = "Usuario no encontrado"
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al obtener datos", Toast.LENGTH_SHORT).show()
            }
    }
}