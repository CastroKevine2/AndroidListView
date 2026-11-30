package com.example.androidlistview.modelos

import kotlinx.serialization.Serializable

/** Fila de la tabla `revistas`. */
@Serializable
data class Revista(
    val id: Long,
    val titulo: String,
    val anio: Int,
    val mes: Int,
    val url: String,
    val imagen: String
)
