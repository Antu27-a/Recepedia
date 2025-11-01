package com.example.recepedia

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseUser


class MainActivity : AppCompatActivity() {


    private lateinit var objetos: ArrayList<ObjetosCardPublic>
    private lateinit var adapter: AdapterPublic
    private lateinit var recyclerView: RecyclerView
    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    @SuppressLint("MissingInflatedId")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        db = Firebase.firestore
        auth = FirebaseAuth.getInstance()

        objetos = ArrayList()
        recyclerView = findViewById(R.id.recycler_view_public)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = AdapterPublic(objetos)
        recyclerView.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btn = findViewById<ImageButton>(R.id.imagebtn)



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
        cargarRecetasPublicas()

    }
    fun cargarRecetasPublicas() {
        db.collection("recetas")
            .get()
            .addOnSuccessListener { result ->
                objetos.clear()
                for (document in result) {
                    val nombre = document.getString("nombre") ?: "Sin nombre"
                    val dificultad = document.getString("dificultad") ?: "Sin dificultad"
                    val descripcion = document.getString("descripcion") ?: "Sin descripción"
                    val autor = document.getString("autorNombre") ?: "Autor desconocido"
                    val imagen = R.drawable.recetas

                    objetos.add(ObjetosCardPublic(imagen, nombre, dificultad, descripcion, autor))
                }
                adapter.notifyDataSetChanged()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al cargar recetas: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }


}

