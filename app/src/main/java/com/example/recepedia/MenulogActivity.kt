package com.example.recepedia

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class MenulogActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menulog)
        var auth = FirebaseAuth.getInstance()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnvolver=findViewById<Button>(R.id.btnVolver)
        btnvolver.setOnClickListener {
            finish()
        }
        val btnperfil = findViewById<Button>(R.id.btnperfil)
        btnperfil.setOnClickListener{
            startActivity(Intent(baseContext, PerfilActivity::class.java))
        }
        val btnMi = findViewById<Button>(R.id.btnMi)
        btnMi.setOnClickListener{
            startActivity(Intent(baseContext, MisrecetasActivity::class.java))
        }
        val btnInicio = findViewById<Button>(R.id.btnInicio)
        btnInicio.setOnClickListener{
            startActivity(Intent(baseContext, MainActivity::class.java))
        }
        val cerrar = findViewById<Button>(R.id.btncerrarsesion)
        cerrar.setOnClickListener{
            auth.signOut()
            startActivity(Intent(baseContext, MainActivity::class.java))
        }
    }
}