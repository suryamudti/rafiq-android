package com.smiledev.rafiq_quran.data.repository

import android.content.Context
import com.smiledev.rafiq_quran.core.AppError
import com.smiledev.rafiq_quran.core.Result
import com.smiledev.rafiq_quran.data.asSuccess
import com.smiledev.rafiq_quran.data.remote.ktor.KtorClientFactory
import com.smiledev.rafiq_quran.domain.model.AsmaulHusna
import com.smiledev.rafiq_quran.domain.repository.AsmaulHusnaRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.Serializable
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AsmaulHusnaRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : AsmaulHusnaRepository {
    private val jsonParser = KtorClientFactory.defaultJson
    private var cachedNames: List<AsmaulHusna>? = null

    override fun getNames(): Result<List<AsmaulHusna>, AppError> {
        cachedNames?.let { return it.asSuccess() }
        return try {
            val json = context.assets.open("quran-data/asmaul_husna.json").bufferedReader().use { it.readText() }
            val raw: List<AsmaulHusnaRaw> = jsonParser.decodeFromString(json)
            val names = raw.map {
                AsmaulHusna(
                    id = it.id,
                    arabic = it.arabic,
                    transliteration = it.transliteration,
                    meaningEn = it.meaning_en,
                    meaningId = it.meaning_id,
                    benefitEn = it.benefit_en,
                    benefitId = it.benefit_id
                )
            }
            cachedNames = names
            names.asSuccess()
        } catch (e: Throwable) {
            Result.Error(AppError.Database("Failed to load Asmaul Husna", e))
        }
    }
}

@Serializable
private data class AsmaulHusnaRaw(
    val id: Int,
    val arabic: String,
    val transliteration: String,
    val meaning_en: String,
    val meaning_id: String,
    val benefit_en: String,
    val benefit_id: String
)
