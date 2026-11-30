package com.example.androidlistview.modelos

import kotlinx.serialization.Serializable

/**
 * Fila de la tabla `noticias`.
 * Los nombres de las propiedades son idénticos a los nombres de las columnas
 * de Supabase (no se aplica ninguna conversión automática).
 */
@Serializable
data class Noticia(
    val id: Long,
    val titulo: String,
    val categoria: String,
    val fecha_publicacion: String,
    val url: String,
    val imagen: String
)
