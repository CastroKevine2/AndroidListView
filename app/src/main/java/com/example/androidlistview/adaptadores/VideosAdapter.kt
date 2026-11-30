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
import com.example.androidlistview.modelos.Video

/**
 * Adaptador personalizado para la lista de resúmenes semanales en video.
 * Al tocar la portada o el enlace se abre el video en YouTube/navegador.
 */
class VideosAdapter(
    private val contexto: Context,
    private var elementos: List<Video>
) : BaseAdapter() {

    private val inflador = LayoutInflater.from(contexto)

    fun actualizar(nuevos: List<Video>) {
        elementos = nuevos
        notifyDataSetChanged()
    }

    override fun getCount(): Int = elementos.size
    override fun getItem(position: Int): Video = elementos[position]
    override fun getItemId(position: Int): Long = elementos[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: inflador.inflate(R.layout.item_video, parent, false)
        val titulo = vista.findViewById<TextView>(R.id.tvTitulo)
        val imagen = vista.findViewById<ImageView>(R.id.ivPortada)
        val fecha = vista.findViewById<TextView>(R.id.tvFecha)
        val enlace = vista.findViewById<TextView>(R.id.tvEnlace)
        val item = getItem(position)

        titulo.text = item.titulo
        fecha.text = contexto.getString(R.string.publicado_el, item.fecha_publicacion)
        enlace.text = item.url
        enlace.paintFlags = enlace.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        Glide.with(contexto)
            .load(item.imagen)
            .placeholder(R.drawable.imagen_contenido)
            .centerCrop()
            .into(imagen)

        val abrir = View.OnClickListener { Enlaces.abrir(contexto, item.url) }
        enlace.setOnClickListener(abrir)
        imagen.setOnClickListener(abrir)

        return vista
    }
}
