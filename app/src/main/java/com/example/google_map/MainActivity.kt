package com.example.google_map

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.Circle
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.gson.Gson
import com.google.maps.android.clustering.ClusterManager
import com.google.maps.android.ktx.addCircle
import com.google.maps.android.ktx.awaitMap
import com.google.maps.android.ktx.awaitMapLoad

class MainActivity : AppCompatActivity() {

    private lateinit var clusterManager: ClusterManager<Lugar>
    private var circle: Circle? = null

    private val lugares: List<Lugar> by lazy {
        val input = resources.openRawResource(R.raw.lugares)
        val json = input.bufferedReader().use { it.readText() }
        Gson().fromJson(json, Array<Lugar>::class.java).toList()
    }

    private fun filtrarAsia(): List<Lugar> {
        return lugares.filter { lugar ->
            lugar.lat in 1.0..60.0 &&
                    lugar.lng in 25.0..150.0
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mapFragment =
            supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment

        lifecycleScope.launchWhenCreated {

            val googleMap = mapFragment.awaitMap()
            googleMap.awaitMapLoad()

            googleMap.uiSettings.isZoomControlsEnabled = true

            val lugaresAsia = filtrarAsia()

            agregarMarcadoresCluster(googleMap, lugaresAsia)

            val bounds = LatLngBounds.builder()
            lugaresAsia.forEach { lugar ->
                bounds.include(LatLng(lugar.lat, lugar.lng))
            }

            googleMap.moveCamera(
                CameraUpdateFactory.newLatLngBounds(bounds.build(), 150)
            )
        }
    }

    private fun agregarMarcadoresCluster(googleMap: GoogleMap, listaFiltrada: List<Lugar>) {

        clusterManager = ClusterManager(this, googleMap)
        clusterManager.renderer = LugarRenderer(this, googleMap, clusterManager)

        clusterManager.markerCollection.setInfoWindowAdapter(MarkerInfoWindowAdapter(this))

        clusterManager.addItems(listaFiltrada)
        clusterManager.cluster()

        clusterManager.setOnClusterItemClickListener { item ->
            addCircle(googleMap, item)
            false
        }

        googleMap.setOnMarkerClickListener(clusterManager)

        googleMap.setOnCameraMoveStartedListener {
            clusterManager.markerCollection.markers.forEach { it.alpha = 0.3f }
            clusterManager.clusterMarkerCollection.markers.forEach { it.alpha = 0.3f }
        }

        googleMap.setOnCameraIdleListener {
            clusterManager.markerCollection.markers.forEach { it.alpha = 1f }
            clusterManager.clusterMarkerCollection.markers.forEach { it.alpha = 1f }
            clusterManager.onCameraIdle()
        }
    }

    private fun addCircle(googleMap: GoogleMap, item: Lugar) {
        circle?.remove()

        circle = googleMap.addCircle {
            center(LatLng(item.lat, item.lng))
            radius(5000.0)
            fillColor(ContextCompat.getColor(this@MainActivity, R.color.azulBonito))
            strokeColor(ContextCompat.getColor(this@MainActivity, R.color.amarilloPollo))
        }
    }
}
