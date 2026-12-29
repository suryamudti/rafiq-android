package com.smiledev.rafiq_quran.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class EQuranTafsirEntry(
    val ayat: Int,
    val teks: String
)

@Serializable
data class EQuranTafsirData(
    val nomor: Int,
    val nama: String,
    val namaLatin: String,
    val jumlahAyat: Int,
    val tafsir: List<EQuranTafsirEntry>
)

@Serializable
data class EQuranTafsirResponse(
    val code: Int,
    val message: String,
    val data: EQuranTafsirData
)

interface EQuranApiService {
    suspend fun getTafsir(surah: Int): EQuranTafsirResponse
}
