package com.example.santheconnects.ui.screens

import android.view.ViewGroup
import androidx.compose.runtime.*
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

@Composable
fun MapScreen() {

    AndroidView(
        factory = { context ->

            Configuration.getInstance().userAgentValue =
                context.packageName

            val mapView = MapView(context)

            mapView.setTileSource(TileSourceFactory.MAPNIK)

            mapView.layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )

            mapView.setMultiTouchControls(true)

            val mapController = mapView.controller

            mapController.setZoom(12.0)

            val startPoint = GeoPoint(
                12.9784,
                77.6408
            )

            mapController.setCenter(startPoint)

            // val marker = Marker(mapView)
//
// marker.position = startPoint
//
// marker.title = "Tea Corner"
//
// marker.setAnchor(
//     Marker.ANCHOR_CENTER,
//     Marker.ANCHOR_BOTTOM
// )
//
// mapView.overlays.add(marker)

            mapView
        },

        update = {

        }
    )
}