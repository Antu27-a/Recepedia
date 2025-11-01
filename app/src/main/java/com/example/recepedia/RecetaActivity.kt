package com.example.recepedia

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RecetaActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_receta)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val nombre=findViewById<TextView>(R.id.nombre_receta)
        val dificultad=findViewById<TextView>(R.id.dificultad_receta)
        val descripcion=findViewById<TextView>(R.id.descripcion_receta)
        val imagen=findViewById<ImageView>(R.id.imagen_receta)

        val volver=findViewById<Button>(R.id.volver)

        val datos=getIntent()
        nombre.text=datos.getStringExtra("titulo")
        dificultad.text=datos.getStringExtra("dificultad")
        descripcion.text=datos.getStringExtra("descripcion")
        imagen.setImageResource(datos.getIntExtra("imagen",0))
        volver.setOnClickListener {
            finish()
        }

    }
}