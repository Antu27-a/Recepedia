package com.example.recepedia

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdapterPublic(private val dataSet: ArrayList<ObjetosCardPublic>) :
    RecyclerView.Adapter<AdapterPublic.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titulo: TextView = view.findViewById(R.id.titulo_public)
        val imagen: ImageView = view.findViewById(R.id.imagen_public)
        val dificultad: TextView = view.findViewById(R.id.dificultad_public)
        val autor: TextView = view.findViewById(R.id.autor_public)
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.recetas_cardview_public, viewGroup, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        val receta = dataSet[position]
        viewHolder.titulo.text = receta.getTitulo()
        viewHolder.imagen.setImageResource(receta.getImagen())
        viewHolder.dificultad.text = receta.getDificultad()
        viewHolder.autor.text = "Autor: ${receta.getAutor()}"

        viewHolder.itemView.setOnClickListener {
            val intent = Intent(viewHolder.itemView.context, RecetaActivity::class.java)
            intent.putExtra("titulo", receta.getTitulo())
            intent.putExtra("imagen", receta.getImagen())
            intent.putExtra("dificultad", receta.getDificultad())
            intent.putExtra("descripcion", receta.getDescripcion())
            intent.putExtra("autor", receta.getAutor())
            viewHolder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = dataSet.size
}