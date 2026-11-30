package com.example.androidlistview.adaptadores

import android.content.Context
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.example.androidlistview.R
import com.example.androidlistview.datos.Enlaces
import com.example.androidlistview.modelos.Noticia

/**
 * Adaptador personalizado para la lista de noticias.
 * Muestra categoría, titular, imagen, fecha y enlace de cada noticia.
 */
class NoticiasAdapter(
    private val contexto: Context,
    private var elementos: List<Noticia>
) : BaseAdapter() {

    private val inflador = LayoutInflater.from(contexto)

    fun actualizar(nuevos: List<Noticia>) {
        elementos = nuevos
        notifyDataSetChanged()
    }

    override fun getCount(): Int = elementos.size
    override fun getItem(position: Int): Noticia = elementos[position]
    override fun getItemId(position: Int): Long = elementos[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: inflador.inflate(R.layout.item_noticia, parent, false)
        val titular = vista.findViewById<TextView>(R.id.tvTitulo)
        val categoria = vista.findViewById<TextView>(R.id.tvCategoria)
        val imagen = vista.findViewById<ImageView>(R.id.ivPortada)
        val fecha = vista.findViewById<TextView>(R.id.tvFecha)
        val enlace = vista.findViewById<TextView>(R.id.tvEnlace)
        val item = getItem(position)

        categoria.text = item.categoria
        categoria.setTextColor(colorDeCategoria(item.categoria))
        titular.text = item.titulo
        fecha.text = contexto.getString(R.string.publicada_el, item.fecha_publicacion)
        enlace.text = item.url
        enlace.paintFlags = enlace.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        Glide.with(contexto)
            .load(item.imagen)
            .placeholder(R.drawable.imagen_contenido)
            .centerCrop()
            .into(imagen)

        // Abrir la noticia completa en el navegador
        val abrir = View.OnClickListener { Enlaces.abrir(contexto, item.url) }
        enlace.setOnClickListener(abrir)
        imagen.setOnClickListener(abrir)

        return vista
    }

    /** Colores institucionales asociados a cada categoría. */
    private fun colorDeCategoria(categoria: String): Int =
        when (categoria) {
            "Institucional" -> contexto.getColor(R.color.categoria_institucional)
            "Académica" -> contexto.getColor(R.color.categoria_academica)
            "Investigación" -> contexto.getColor(R.color.categoria_investigacion)
            "Social/Cultural" -> contexto.getColor(R.color.categoria_social)
            else -> contexto.getColor(R.color.categoria_institucional)
        }
}
