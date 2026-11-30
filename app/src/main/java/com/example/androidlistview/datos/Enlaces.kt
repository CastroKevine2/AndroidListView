package com.example.androidlistview.datos

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

/**
 * Utilidad común: abre una dirección web en el navegador del dispositivo
 * (o en YouTube si el enlace lo permite) mediante [Intent.ACTION_VIEW].
 */
object Enlaces {

    fun abrir(contexto: Context, url: String) {
        try {
            val intento = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            contexto.startActivity(intento)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(contexto, "No hay una aplicación para abrir este enlace", Toast.LENGTH_SHORT).show()
        }
    }
}
