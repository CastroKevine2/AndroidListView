package com.example.androidlistview.pantallas

import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.androidlistview.R
import com.example.androidlistview.adaptadores.VideosAdapter
import com.example.androidlistview.datos.ConsultasSupabase
import kotlinx.coroutines.launch

/**
 * Pantalla 2: últimos 10 resúmenes semanales en video leídos desde Supabase.
 */
class VideosActivity : AppCompatActivity() {

    private lateinit var adaptador: VideosAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_videos)

        val lista = findViewById<ListView>(R.id.listaVideos)
        val progreso = findViewById<ProgressBar>(R.id.progreso)

        adaptador = VideosAdapter(this, emptyList())
        lista.adapter = adaptador

        cargarVideos(progreso)
    }

    private fun cargarVideos(progreso: ProgressBar) {
        progreso.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                adaptador.actualizar(ConsultasSupabase.videos())
            } catch (e: Exception) {
                Toast.makeText(
                    this@VideosActivity,
                    "No se pudieron cargar los videos: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                progreso.visibility = View.GONE
            }
        }
    }
}
