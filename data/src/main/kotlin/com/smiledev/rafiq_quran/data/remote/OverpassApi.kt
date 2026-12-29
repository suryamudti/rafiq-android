package com.smiledev.rafiq_quran.data.remote

import kotlinx.serialization.Serializable
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class OverpassElement(
    val type: String? = null,
    val id: Long,
    val lat: Double? = null,
    val lon: Double? = null,
    val center: OverpassCenter? = null,
    val tags: Map<String, String>? = null
)

@Serializable
data class OverpassCenter(
    val lat: Double,
    val lon: Double
)

@Serializable
data class OverpassResponse(
    val elements: List<OverpassElement>
)

interface OverpassApiService {
    suspend fun query(query: String): OverpassResponse
}

@Singleton
class OverpassApi @Inject constructor(
    private val services: List<OverpassApiService>
) {
    suspend fun fetchMosques(lat: Double, lon: Double, radius: Int = 5000): List<OverpassElement> {
        val query = buildString {
            append("[out:json];")
            append("(")
            append("""node["amenity"="place_of_worship"]["religion"="muslim"](around:$radius,$lat,$lon);""")
            append("""way["amenity"="place_of_worship"]["religion"="muslim"](around:$radius,$lat,$lon);""")
            append(");")
            append("out center 50;")
        }
        var lastError: Exception? = null
        for (service in services) {
            try {
                return service.query(query).elements
            } catch (e: Exception) {
                lastError = e
            }
        }
        throw lastError ?: IllegalStateException("No Overpass mirrors configured")
    }
}
