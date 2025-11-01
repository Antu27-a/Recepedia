package com.example.recepedia

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore

class MisrecetasActivity : AppCompatActivity() {

    private lateinit var objetos: ArrayList<ObjetosCard>
    private lateinit var adapter: Adapter

    private lateinit var recyclerView: RecyclerView

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_misrecetas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        objetos = ArrayList()
        val recyclerView: RecyclerView = findViewById(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = Adapter(objetos){receta ->
            Eliminar(receta)
        }
        recyclerView.adapter = adapter
        val btn = findViewById<ImageButton>(R.id.imagebtn)
        var auth = FirebaseAuth.getInstance()

        val mas=findViewById<Button>(R.id.btnmas)

        mas.setOnClickListener {
            var dialogo= AgregarFragment()
            dialogo.show(supportFragmentManager,"Dialogo")
        }

        val currentUser: FirebaseUser? = auth.currentUser
        if (currentUser != null) {
            btn.setOnClickListener{
                startActivity(Intent(baseContext, MenulogActivity::class.java))
            }
            cargarRecetasUsuario(currentUser.uid)
        } else {
            btn.setOnClickListener{
                startActivity(Intent(baseContext, MenuActivity::class.java))
            }
        }
    }
    fun Eliminar(receta:ObjetosCard){
        val db = FirebaseFirestore.getInstance()
        val recetaId = receta.id  // Asegurate de que tu modelo tenga un campo "id" con el document ID

        db.collection("recetas").document(recetaId)
            .delete()
            .addOnSuccessListener {
                Toast.makeText(this, "Receta eliminada", Toast.LENGTH_SHORT).show()
                // Eliminar del RecyclerView localmente
                objetos.remove(receta)
                adapter.notifyDataSetChanged()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al eliminar la receta", Toast.LENGTH_SHORT).show()
            }
    }
    fun cargarRecetasUsuario(userId: String) {
        db.collection("recetas")
            .whereEqualTo("autorId", userId)
            .get()
            .addOnSuccessListener { result ->
                objetos.clear()
                for (document in result) {
                    val nombre = document.getString("nombre") ?: "Sin nombre"
                    val dificultad = document.getString("dificultad") ?: "Sin dificultad"
                    val descripcion = document.getString("descripcion") ?: "Sin descripción"
                    val id = document.id // 🔹 obtenemos el ID del documento

                    val imagen = R.drawable.recetas

                    objetos.add(ObjetosCard(imagen, nombre, dificultad, descripcion,id))
                }
                adapter.notifyDataSetChanged()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al cargar recetas: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

}