package com.example.androidlistview.modelos

import kotlinx.serialization.Serializable

/** Fila de la tabla `videos_youtube`. */
@Serializable
data class Video(
    val id: Long,
    val titulo: String,
    val fecha_publicacion: String,
    val url: String,
    val imagen: String
)
