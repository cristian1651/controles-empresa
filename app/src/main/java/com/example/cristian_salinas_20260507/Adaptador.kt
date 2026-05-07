package com.example.cristian_salinas_20260507

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class Adaptador(
    private val contexto: Context,
    private val propiedades: ArrayList<Propiedad>
) : BaseAdapter() {

    override fun getCount(): Int {
        return propiedades.size
    }

    override fun getItem(position: Int): Any {
        return propiedades[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val vista = LayoutInflater.from(contexto)
            .inflate(R.layout.elementos_lista, parent, false)

        val imagen = vista.findViewById<ImageView>(R.id.imagen_propiedad)
        val ubicacion = vista.findViewById<TextView>(R.id.txtUbicacion)
        val precio = vista.findViewById<TextView>(R.id.txtPrecio)

        imagen.setImageResource(propiedades[position].imagen)
        ubicacion.text = propiedades[position].ubicacion
        precio.text = propiedades[position].precio

        return vista
    }
}