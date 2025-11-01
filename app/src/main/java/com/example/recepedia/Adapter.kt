package com.example.recepedia

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Adapter(
    private val dataSet: ArrayList<ObjetosCard>,
    private val Eliminarclick: (ObjetosCard) -> Unit
) : RecyclerView.Adapter<Adapter.ViewHolder>() {

    /**
     * Provide a reference to the type of views that you are using
     * (custom ViewHolder)
     */
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titulo: TextView=view.findViewById(R.id.titulo_cardview)
        val imagen: ImageView =view.findViewById(R.id.imagen_cardview)
        val dificultad: TextView=view.findViewById(R.id.dificultad_cardview)
        val borrar: ImageButton =view.findViewById(R.id.borrarbtn)
    }

    // Create new views (invoked by the layout manager)
    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        // Create a new view, which defines the UI of the list item
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.recetas_cardview, viewGroup, false)

        return ViewHolder(view)
    }

    // Replace the contents of a view (invoked by the layout manager)
    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {

        // Get element from your dataset at this position and replace the
        // contents of the view with that element
        val objetos = dataSet[position]
        viewHolder.titulo.text = objetos.getTitulo()
        viewHolder.imagen.setImageResource(objetos.getImagen())
        viewHolder.dificultad.text=objetos.getDificultad()

        viewHolder.borrar.setOnClickListener {
            Eliminarclick(objetos)
        }

        viewHolder.itemView.setOnClickListener {
            val intent= Intent(viewHolder.itemView.context, RecetaActivity::class.java)
            intent.putExtra("titulo",objetos.getTitulo())
            intent.putExtra("imagen",objetos.getImagen())
            intent.putExtra("dificultad",objetos.getDificultad())
            intent.putExtra("descripcion",objetos.getDescripcion())
            viewHolder.itemView.context.startActivity(intent)
        }
    }

    // Return the size of your dataset (invoked by the layout manager)
    override fun getItemCount() = dataSet.size

}