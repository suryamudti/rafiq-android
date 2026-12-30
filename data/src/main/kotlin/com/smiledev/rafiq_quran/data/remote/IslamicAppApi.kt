package com.smiledev.rafiq_quran.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class IslamicAppTafsirEntry(
    val resource_id: Int,
    val resource_name: String,
    val language_name: String,
    val text: String
)

@Serializable
data class IslamicAppVerse(
    val tafsirs: List<IslamicAppTafsirEntry>?
)

@Serializable
data class IslamicAppData(
    val verse: IslamicAppVerse
)

@Serializable
data class IslamicAppResponse(
    val code: Int,
    val status: String,
    val data: IslamicAppData
)

interface IslamicAppApiService {
    suspend fun getVerseWithTafsir(
        sura: Int,
        aya: Int,
        tafsirs: String = "en-tafisr-ibn-kathir"
    ): IslamicAppResponse
}
