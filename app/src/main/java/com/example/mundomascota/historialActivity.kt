package com.example.mundomascota

import Controller.ControladorItemCarrito
import Entity.Compra
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HistorialActivity : AppCompatActivity() {

    private lateinit var rvHistorial: RecyclerView
    private lateinit var adapter: HistorialAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historial)


        rvHistorial = findViewById(R.id.rvHistorial)
        rvHistorial.layoutManager = LinearLayoutManager(this)

        val compras = ControladorItemCarrito(this).obtenerHistorialCompras()

        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)

        if (compras.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE
            rvHistorial.visibility = View.GONE
        } else {
            tvEmpty.visibility = View.GONE
            rvHistorial.visibility = View.VISIBLE
            adapter = HistorialAdapter(compras)
            rvHistorial.adapter = adapter
        }

        findViewById<Button>(R.id.btnLimpiarHistorial).setOnClickListener {
            val controlador = ControladorItemCarrito(this)
            controlador.limpiarHistorial()

            Toast.makeText(this, "Historial eliminado 🧹", Toast.LENGTH_SHORT).show()

            // Recargar la pantalla
            recreate()
        }


        findViewById<ImageButton>(R.id.btnBack)?.setOnClickListener {
            finish()
        }
    }
}