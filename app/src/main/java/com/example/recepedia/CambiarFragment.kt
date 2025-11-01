package com.example.recepedia

import android.annotation.SuppressLint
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


class CambiarFragment : DialogFragment() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        var view: View = inflater.inflate(R.layout.fragment_cambiar, container, false)
        val nombre=view.findViewById<EditText>(R.id.cambio_nombre)

        val btn = view.findViewById<Button>(R.id.btncambiar)
        btn.setOnClickListener {
            val nuevonom = nombre.text.toString().trim()
            if (nombre.text.toString()!=""){
                val user = FirebaseAuth.getInstance().currentUser
                if (user !=null){
                    val userId = user.uid
                    val db = FirebaseFirestore.getInstance()


                    db.collection("usuarios")
                        .whereEqualTo("nombre", nuevonom)
                        .get()
                        .addOnSuccessListener { documents ->
                            if (!documents.isEmpty) {
                                Toast.makeText(context, "Ese nombre ya está en uso", Toast.LENGTH_SHORT).show()
                            } else {

                                db.collection("usuarios").document(userId)
                                    .update("nombre", nuevonom)
                                    .addOnSuccessListener {
                                        Toast.makeText(context, "Nombre actualizado con éxito", Toast.LENGTH_SHORT).show()
                                        dismiss()
                                        val intent = Intent(requireContext(), PerfilActivity::class.java)
                                        startActivity(intent)
                                    }
                                    .addOnFailureListener {
                                        Toast.makeText(context, "Error al actualizar el nombre", Toast.LENGTH_SHORT).show()
                                    }
                            }
                        }
                        .addOnFailureListener {
                            Toast.makeText(context, "Error al verificar nombre de usuario", Toast.LENGTH_SHORT).show()
                        }
            }
            }else{
                Toast.makeText(context, "Por favor complete los campos", Toast.LENGTH_SHORT).show();
            }
        }

        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        return view
    }
}