package com.craftora.app.data.model

/**
 * Geographic summary of one of India's 28 official states for the Map screen.
 */
data class StateCraftSummary(
    val name: String,
    val region: String,
    val signatureCraft: String,
    val heritageNote: String
)

data class MapPoint(
    val x: Float,
    val y: Float
)

data class MapPolygon(
    val points: List<MapPoint>
)

data class IndiaMapRegion(
    val name: String,
    val isState: Boolean,
    val centroidX: Float,
    val centroidY: Float,
    val polygons: List<MapPolygon>
)

data class IndiaMapData(
    val viewBoxWidth: Float,
    val viewBoxHeight: Float,
    val regions: List<IndiaMapRegion>
)
