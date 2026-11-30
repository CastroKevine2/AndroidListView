package com.example.androidlistview

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.androidlistview.pantallas.NoticiasActivity
import com.example.androidlistview.pantallas.RevistasActivity
import com.example.androidlistview.pantallas.VideosActivity

/**
 * Menú de acceso a las tres interfaces de consulta.
 * Es el único mecanismo de navegación: tres botones, sin más pantallas.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<View>(R.id.btnNoticias).setOnClickListener {
            startActivity(Intent(this, NoticiasActivity::class.java))
        }
        findViewById<View>(R.id.btnVideos).setOnClickListener {
            startActivity(Intent(this, VideosActivity::class.java))
        }
        findViewById<View>(R.id.btnRevistas).setOnClickListener {
            startActivity(Intent(this, RevistasActivity::class.java))
        }
    }
}
