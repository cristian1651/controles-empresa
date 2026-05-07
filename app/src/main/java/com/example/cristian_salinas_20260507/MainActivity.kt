package com.example.cristian_salinas_20260507

import android.content.Intent
import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var lista: ListView

    var propiedades = arrayListOf(
        Propiedad("Santiago Centro", "\$120.000.000", "Venta", R.drawable.casa1),
        Propiedad("Viña del Mar", "\$850.000", "Arriendo", R.drawable.casa2)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        lista = findViewById(R.id.listadoPropiedades)

        val adaptador = Adaptador(this, propiedades)

        lista.adapter = adaptador

        lista.onItemClickListener =
            AdapterView.OnItemClickListener { _, _, position, _ ->

                val intent = Intent(this, DetallePropiedad::class.java)

                intent.putExtra("ubicacion", propiedades[position].ubicacion)
                intent.putExtra("precio", propiedades[position].precio)
                intent.putExtra("tipo", propiedades[position].tipo)
                intent.putExtra("imagen", propiedades[position].imagen)

                startActivity(intent)
            }

        registerForContextMenu(lista)
    }

    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        menuInflater.inflate(R.menu.menu_contextual, menu)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {

            R.id.agregar_item -> {
                return true
            }

            R.id.eliminar_item -> {
                return true
            }

            R.id.avanzar_item -> {
                return true
            }

            R.id.retroceder_item -> {
                return true
            }

            R.id.menuprincipal_item -> {
                return true
            }
        }

        return super.onContextItemSelected(item)
    }
}