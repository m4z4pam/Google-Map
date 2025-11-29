package com.example.google_map

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.Marker

class MarkerInfoWindowAdapter(private val context: Context) : GoogleMap.InfoWindowAdapter {

    @SuppressLint("InflateParams")
    override fun getInfoWindow(marker: Marker): View? {
        return null
    }

    @SuppressLint("InflateParams", "MissingInflatedId")
    override fun getInfoContents(marker: Marker): View {
        val view = LayoutInflater.from(context).inflate(R.layout.item_info_window, null)

        val titulo = view.findViewById<TextView>(R.id.title)
        val direccion = view.findViewById<TextView>(R.id.address)
        val rating = view.findViewById<TextView>(R.id.rating)

        val lugar = marker.tag as? Lugar

        titulo.text = lugar?.name
        direccion.text = "Dirección: ${lugar?.address ?: "desconocida"}"
        rating.text = "Rating: ${lugar?.rating ?: 0f}"

        return view
    }
}
