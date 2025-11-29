package com.example.google_map

import android.content.Context
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.BitmapDescriptor
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.maps.android.clustering.Cluster
import com.google.maps.android.clustering.ClusterManager
import com.google.maps.android.clustering.view.DefaultClusterRenderer

class LugarRenderer(
    context: Context,
    map: GoogleMap,
    clusterManager: ClusterManager<Lugar>
) : DefaultClusterRenderer<Lugar>(context, map, clusterManager) {

    override fun onBeforeClusterItemRendered(item: Lugar, markerOptions: com.google.android.gms.maps.model.MarkerOptions) {
        markerOptions.icon(
            BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)
        )
        super.onBeforeClusterItemRendered(item, markerOptions)
    }

    override fun shouldRenderAsCluster(cluster: Cluster<Lugar>): Boolean {
        return cluster.size > 5
    }
}
