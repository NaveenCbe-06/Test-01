package com.craftora.app.data.repository

import android.content.Context
import com.craftora.app.data.model.IndiaMapData
import com.craftora.app.data.model.IndiaMapRegion
import com.craftora.app.data.model.MapPoint
import com.craftora.app.data.model.MapPolygon
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject

/**
 * Loads the simplified offline India state boundaries asset and provides
 * ray-casting hit-testing for accurate tap selection on all 28 states.
 */
object IndiaMapLoader {

    private const val ASSET_FILE = "india_map_states.json"

    suspend fun loadFromAssets(context: Context): IndiaMapData = withContext(Dispatchers.IO) {
        val raw = context.assets.open(ASSET_FILE).bufferedReader(Charsets.UTF_8).use { it.readText() }
        parseGeoAsset(raw)
    }

    internal fun parseGeoAsset(jsonString: String): IndiaMapData {
        val root = JSONObject(jsonString)
        val viewBox = root.getJSONObject("viewBox")
        val width = viewBox.getDouble("width").toFloat()
        val height = viewBox.getDouble("height").toFloat()
        val regionsJson = root.getJSONArray("regions")

        val regions = ArrayList<IndiaMapRegion>(regionsJson.length())
        for (i in 0 until regionsJson.length()) {
            val obj = regionsJson.getJSONObject(i)
            val polysJson = obj.getJSONArray("polygons")
            val polygons = ArrayList<MapPolygon>(polysJson.length())
            for (p in 0 until polysJson.length()) {
                val ringJson = polysJson.getJSONArray(p)
                val points = ArrayList<MapPoint>(ringJson.length())
                for (k in 0 until ringJson.length()) {
                    val coord = ringJson.getJSONArray(k)
                    points.add(
                        MapPoint(
                            x = coord.getDouble(0).toFloat(),
                            y = coord.getDouble(1).toFloat()
                        )
                    )
                }
                polygons.add(MapPolygon(points))
            }
            regions.add(
                IndiaMapRegion(
                    name = obj.getString("name"),
                    isState = obj.getBoolean("isState"),
                    centroidX = obj.getDouble("cx").toFloat(),
                    centroidY = obj.getDouble("cy").toFloat(),
                    polygons = polygons
                )
            )
        }
        return IndiaMapData(
            viewBoxWidth = width,
            viewBoxHeight = height,
            regions = regions
        )
    }

    /**
     * Returns the interactive state name whose polygon contains [x], [y] in map viewBox coordinates.
     */
    fun findStateAtPoint(mapData: IndiaMapData, x: Float, y: Float): String? {
        for (region in mapData.regions) {
            if (!region.isState) continue
            for (polygon in region.polygons) {
                if (isPointInPolygon(x, y, polygon.points)) {
                    return region.name
                }
            }
        }
        return null
    }

    internal fun isPointInPolygon(x: Float, y: Float, polygon: List<MapPoint>): Boolean {
        if (polygon.size < 3) return false
        var inside = false
        var j = polygon.lastIndex
        for (i in polygon.indices) {
            val xi = polygon[i].x
            val yi = polygon[i].y
            val xj = polygon[j].x
            val yj = polygon[j].y

            val intersects = ((yi > y) != (yj > y)) &&
                (x < (xj - xi) * (y - yi) / ((yj - yi) + 1e-7f) + xi)
            if (intersects) {
                inside = !inside
            }
            j = i
        }
        return inside
    }
}
