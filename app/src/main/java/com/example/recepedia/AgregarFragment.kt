package com.example.recepedia

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore


class AgregarFragment : DialogFragment() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        var view: View = inflater.inflate(R.layout.fragment_agregar, container, false)
        val receta=view.findViewById<EditText>(R.id.receta_nombre)
        val dificultad=view.findViewById<EditText>(R.id.receta_dificultad)
        val descripcion=view.findViewById<EditText>(R.id.receta_descripcion)
        val btn = view.findViewById<Button>(R.id.btnreceta)
        btn.setOnClickListener {
            val nombreReceta = receta.text.toString().trim()
            val dificultadReceta = dificultad.text.toString().trim()
            val descripcionReceta = descripcion.text.toString().trim()

            if (receta.text.toString() != "" && dificultad.text.toString() != "" && descripcion.text.toString() != "") {
                val user = auth.currentUser
                if (user != null) {
                    val userId = user.uid


                    db.collection("usuarios").document(userId).get()
                        .addOnSuccessListener { document ->
                            val nombreUsuario = document.getString("nombre") ?: "Anónimo"

                            val recetaData = hashMapOf(
                                "nombre" to nombreReceta,
                                "dificultad" to dificultadReceta,
                                "descripcion" to descripcionReceta,
                                "autorId" to userId,
                                "autorNombre" to nombreUsuario
                            )

                            db.collection("recetas").add(recetaData)
                                .addOnSuccessListener {
                                    Toast.makeText(context, "Receta subida correctamente", Toast.LENGTH_SHORT).show()
                                    dismiss()
                                    val intent = Intent(requireContext(), MisrecetasActivity::class.java)
                                    startActivity(intent)
                                }
                                .addOnFailureListener { e ->
                                    Toast.makeText(context, "Error al subir receta: ${e.message}", Toast.LENGTH_SHORT).show()
                                }
                        }
                        .addOnFailureListener {
                            Toast.makeText(context, "Error al obtener nombre de usuario", Toast.LENGTH_SHORT).show()
                        }
                } else {
                    Toast.makeText(context, "Debe iniciar sesión para agregar recetas", Toast.LENGTH_SHORT).show()
                }

            } else {
                Toast.makeText(context, "Por favor complete los campos", Toast.LENGTH_SHORT).show();
            }


        }

        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        return view
    }
}