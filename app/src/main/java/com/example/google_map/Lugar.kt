package com.example.google_map

import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.clustering.ClusterItem

data class Lugar(
    val name: String,
    val lat: Double,
    val lng: Double,
    val address: String? = null,
    val rating: Float? = null
) : ClusterItem {

    override fun getPosition(): LatLng = LatLng(lat, lng)

    override fun getTitle(): String = name

    override fun getSnippet(): String = address ?: ""

    override fun getZIndex(): Float = 0f
}
