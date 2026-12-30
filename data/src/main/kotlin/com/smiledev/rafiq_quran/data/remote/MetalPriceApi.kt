package com.smiledev.rafiq_quran.data.remote

import kotlinx.serialization.Serializable
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class MetalSpotPrice(
    val price: Double,
    val unit: String? = null,
    val date: String? = null,
    val timestamp: Long? = null
)

interface MetalPriceApiService {
    suspend fun getGoldPrice(): List<MetalSpotPrice>

    suspend fun getSilverPrice(): List<MetalSpotPrice>
}

@Singleton
class MetalPriceApi @Inject constructor(
    private val service: MetalPriceApiService
) {
    suspend fun getGoldPricePerGram(): Double {
        val prices = service.getGoldPrice()
        if (prices.isEmpty()) return 65.0
        return prices[0].price / 31.1035
    }

    suspend fun getSilverPricePerGram(): Double {
        val prices = service.getSilverPrice()
        if (prices.isEmpty()) return 0.75
        return prices[0].price / 31.1035
    }
}
