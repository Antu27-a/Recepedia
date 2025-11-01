package com.example.recepedia

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnvolver=findViewById<Button>(R.id.btnVolver)
        btnvolver.setOnClickListener {
            finish()
        }
        val btnInicio = findViewById<Button>(R.id.btnInicio)
        btnInicio.setOnClickListener{
            startActivity(Intent(baseContext, MainActivity::class.java))
        }
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        btnLogin.setOnClickListener{
            startActivity(Intent(baseContext, LoginActivity::class.java))
        }
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        btnRegistrar.setOnClickListener{
            startActivity(Intent(baseContext, RegistroActivity::class.java))
        }


    }


}

