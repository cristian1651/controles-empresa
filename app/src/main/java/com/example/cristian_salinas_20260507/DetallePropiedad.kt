package com.example.cristian_salinas_20260507

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetallePropiedad : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val imagen = findViewById<ImageView>(R.id.imagenCompleta)
        val datos = findViewById<TextView>(R.id.txtDatos)

        val ubicacion = intent.getStringExtra("ubicacion")
        val precio = intent.getStringExtra("precio")
        val tipo = intent.getStringExtra("tipo")
        val imagenID = intent.getIntExtra("imagen", 0)

        imagen.setImageResource(imagenID)

        datos.text = "Ubicación: $ubicacion\nPrecio: $precio\nTipo: $tipo"
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}