package com.example.recepedia

class ObjetosCardPublic(imagen: Int, titulo: String, dificultad: String, descripcion: String, autor: String) {
    private val image= imagen
    private val title=titulo
    private val auto=autor
    private val dif=dificultad
    private val description=descripcion


    fun getTitulo(): String {
        return title
    }
    fun getDificultad(): String {
        return dif
    }
    fun getDescripcion(): String {
      return description
    }
    fun getAutor(): String {
        return auto
    }
    fun getImagen(): Int {
        return image
    }
}
