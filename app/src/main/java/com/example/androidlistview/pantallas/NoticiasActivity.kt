package com.example.androidlistview.pantallas

import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.androidlistview.R
import com.example.androidlistview.adaptadores.NoticiasAdapter
import com.example.androidlistview.datos.ConsultasSupabase
import kotlinx.coroutines.launch

/**
 * Pantalla 1: últimas 10 noticias de la UTEQ leídas desde Supabase.
 */
class NoticiasActivity : AppCompatActivity() {

    private lateinit var adaptador: NoticiasAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_noticias)

        val lista = findViewById<ListView>(R.id.listaNoticias)
        val progreso = findViewById<ProgressBar>(R.id.progreso)

        adaptador = NoticiasAdapter(this, emptyList())
        lista.adapter = adaptador

        cargarNoticias(progreso)
    }

    private fun cargarNoticias(progreso: ProgressBar) {
        progreso.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                adaptador.actualizar(ConsultasSupabase.noticias())
            } catch (e: Exception) {
                Toast.makeText(
                    this@NoticiasActivity,
                    "No se pudieron cargar las noticias: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                progreso.visibility = View.GONE
            }
        }
    }
}
