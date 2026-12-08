package com.uteq.software.apprevistacient.utils

import android.content.Intent
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.uteq.software.apprevistacient.R
import com.uteq.software.apprevistacient.RevistaActivity

/**
 * Configura la pantalla de lista. En pantallas secundarias muestra
 * "‹ Volver" (cierra la pantalla) e "Inicio" (regresa a la lista de revistas).
 * En la pantalla raíz (esRaiz = true) ambos botones se ocultan.
 */
fun AppCompatActivity.configurarLista(
    titulo: String,
    adaptador: RecyclerView.Adapter<*>,
    esRaiz: Boolean = false,
    recargar: () -> Unit
) {
    setContentView(R.layout.activity_lista)
    findViewById<TextView>(R.id.encabezado).text = titulo

    val volver = findViewById<TextView>(R.id.volver)
    val inicio = findViewById<TextView>(R.id.inicio)
    val visible = if (esRaiz) android.view.View.GONE else android.view.View.VISIBLE
    volver.visibility = visible
    inicio.visibility = visible
    volver.setOnClickListener { finish() }
    inicio.setOnClickListener {
        startActivity(
            Intent(this, RevistaActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        )
    }

    findViewById<TextView>(R.id.estado).setOnClickListener { recargar() }
    findViewById<RecyclerView>(R.id.lista).apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
        val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(i.left, i.top, i.right, i.bottom)
        w
    }
}
