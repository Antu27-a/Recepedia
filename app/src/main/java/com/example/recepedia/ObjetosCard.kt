package com.example.recepedia

class ObjetosCard(imagen: Int, titulo: String,dificultad:String, descripcion: String, val id:String="") {
    private val image= imagen
    private val title=titulo

    private val dif=dificultad
    private val description=descripcion

    fun getTitulo(): String {
        return title
    }
    fun getDificultad(): String {
        return dif
    }
    fun getImagen(): Int {
        return image
    }
    fun getDescripcion(): String {
        return description
    }
}