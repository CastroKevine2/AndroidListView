package com.example.androidlistview.datos

import com.example.androidlistview.modelos.Noticia
import com.example.androidlistview.modelos.Revista
import com.example.androidlistview.modelos.Video
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order

/**
 * Consultas directas a Supabase mediante el SDK oficial para Kotlin.
 *
 * Todas las funciones son `suspend`, por lo que se ejecutan en una corrutina
 * y nunca bloquean el hilo de la interfaz gráfica.
 * El ordenamiento y el límite de 10 registros se aplican en la propia consulta
 * (PostgreSQL/PostgREST), no en el dispositivo.
 */
object ConsultasSupabase {

    private val cliente get() = SupabaseCliente.cliente

    /** Últimas 10 noticias ordenadas por fecha de publicación (descendente). */
    suspend fun noticias(): List<Noticia> =
        cliente.from("noticias")
            .select(
                Columns.list(
                    "id", "titulo", "categoria", "fecha_publicacion", "url", "imagen"
                )
            ) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(10)
            }
            .decodeList<Noticia>()

    /** Últimos 10 videos ordenados por fecha de publicación (descendente). */
    suspend fun videos(): List<Video> =
        cliente.from("videos_youtube")
            .select(Columns.list("id", "titulo", "fecha_publicacion", "url", "imagen")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(10)
            }
            .decodeList<Video>()

    /** Últimas 10 revistas: primero por año y luego por mes, ambos descendentes. */
    suspend fun revistas(): List<Revista> =
        cliente.from("revistas")
            .select(Columns.list("id", "titulo", "anio", "mes", "url", "imagen")) {
                order("anio", Order.DESCENDING)
                order("mes", Order.DESCENDING)
                limit(10)
            }
            .decodeList<Revista>()
}
