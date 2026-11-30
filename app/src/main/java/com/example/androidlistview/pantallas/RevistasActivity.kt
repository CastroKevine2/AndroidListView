package com.example.androidlistview.pantallas

import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.androidlistview.R
import com.example.androidlistview.adaptadores.RevistasAdapter
import com.example.androidlistview.datos.ConsultasSupabase
import kotlinx.coroutines.launch

/**
 * Pantalla 3: últimas 10 revistas mensuales leídas desde Supabase.
 */
class RevistasActivity : AppCompatActivity() {

    private lateinit var adaptador: RevistasAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_revistas)

        val lista = findViewById<ListView>(R.id.listaRevistas)
        val progreso = findViewById<ProgressBar>(R.id.progreso)

        adaptador = RevistasAdapter(this, emptyList())
        lista.adapter = adaptador

        cargarRevistas(progreso)
    }

    private fun cargarRevistas(progreso: ProgressBar) {
        progreso.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                adaptador.actualizar(ConsultasSupabase.revistas())
            } catch (e: Exception) {
                Toast.makeText(
                    this@RevistasActivity,
                    "No se pudieron cargar las revistas: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                progreso.visibility = View.GONE
            }
        }
    }
}
