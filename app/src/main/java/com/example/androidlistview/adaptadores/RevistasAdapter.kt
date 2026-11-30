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
import com.example.androidlistview.modelos.Revista

/**
 * Adaptador personalizado para las revistas mensuales.
 * Portada a la izquierda y, a la derecha, título, año/mes y enlace al PDF.
 */
class RevistasAdapter(
    private val contexto: Context,
    private var elementos: List<Revista>
) : BaseAdapter() {

    private val inflador = LayoutInflater.from(contexto)

    fun actualizar(nuevos: List<Revista>) {
        elementos = nuevos
        notifyDataSetChanged()
    }

    override fun getCount(): Int = elementos.size
    override fun getItem(position: Int): Revista = elementos[position]
    override fun getItemId(position: Int): Long = elementos[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: inflador.inflate(R.layout.item_revista, parent, false)
        val portada = vista.findViewById<ImageView>(R.id.ivPortada)
        val titulo = vista.findViewById<TextView>(R.id.tvTitulo)
        val fecha = vista.findViewById<TextView>(R.id.tvFecha)
        val enlace = vista.findViewById<TextView>(R.id.tvEnlace)
        val item = getItem(position)

        titulo.text = item.titulo
        fecha.text = contexto.getString(R.string.anio_mes, item.anio, item.mes)
        enlace.text = item.url
        enlace.paintFlags = enlace.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        Glide.with(contexto)
            .load(item.imagen)
            .placeholder(R.drawable.imagen_contenido)
            .centerCrop()
            .into(portada)

        val abrir = View.OnClickListener { Enlaces.abrir(contexto, item.url) }
        enlace.setOnClickListener(abrir)
        portada.setOnClickListener(abrir)

        return vista
    }
}
