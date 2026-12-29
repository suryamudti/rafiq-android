package com.smiledev.rafiq_quran.data.repository

import android.content.Context
import com.smiledev.rafiq_quran.core.AppError
import com.smiledev.rafiq_quran.core.Result
import com.smiledev.rafiq_quran.data.asSuccess
import com.smiledev.rafiq_quran.data.remote.ktor.KtorClientFactory
import com.smiledev.rafiq_quran.domain.model.PrayerGuidanceCategory
import com.smiledev.rafiq_quran.domain.model.PrayerGuidanceItem
import com.smiledev.rafiq_quran.domain.model.PrayerStep
import com.smiledev.rafiq_quran.domain.repository.PrayerGuidanceRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.Serializable
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PrayerGuidanceRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : PrayerGuidanceRepository {
    private val jsonParser = KtorClientFactory.defaultJson
    private var cachedItems: List<PrayerGuidanceItem>? = null

    override fun getGuidanceList(): Result<List<PrayerGuidanceItem>, AppError> {
        cachedItems?.let { return it.asSuccess() }
        return try {
            val json = context.assets.open("quran-data/prayer_guidance.json").bufferedReader().use { it.readText() }
            val raw: List<PrayerGuidanceRaw> = jsonParser.decodeFromString(json)
            val items = raw.map { it.toDomain() }
            cachedItems = items
            items.asSuccess()
        } catch (e: Throwable) {
            Result.Error(AppError.Database("Failed to load prayer guidance", e))
        }
    }

    override fun getGuidanceById(id: String): Result<PrayerGuidanceItem, AppError> {
        return when (val listResult = getGuidanceList()) {
            is Result.Success -> {
                val item = listResult.data.find { it.id == id }
                if (item != null) {
                    item.asSuccess()
                } else {
                    Result.Error(AppError.NotFound)
                }
            }
            is Result.Error -> Result.Error(listResult.error)
        }
    }
}

@Serializable
internal data class PrayerGuidanceRaw(
    val id: String? = null,
    val nameEn: String? = null,
    val nameId: String? = null,
    val nameArabic: String? = null,
    val category: String? = null,
    val rakaat: Int? = null,
    val descriptionEn: String? = null,
    val descriptionId: String? = null,
    val niyyahArabic: String? = null,
    val niyyahTransliteration: String? = null,
    val niyyahTranslationEn: String? = null,
    val niyyahTranslationId: String? = null,
    val hadithReference: String? = null,
    val surahReference: String? = null,
    val dalilArabic: String? = null,
    val dalilTranslationEn: String? = null,
    val dalilTranslationId: String? = null,
    val steps: List<PrayerStepRaw>? = null,
    val tipsEn: List<String>? = null,
    val tipsId: List<String>? = null
) {
    fun toDomain(): PrayerGuidanceItem {
        val cat = try {
            if (category != null) PrayerGuidanceCategory.valueOf(category) else PrayerGuidanceCategory.OBLIGATORY
        } catch (e: Exception) {
            PrayerGuidanceCategory.OBLIGATORY
        }
        return PrayerGuidanceItem(
            id = id ?: "",
            nameEn = nameEn ?: "",
            nameId = nameId ?: "",
            nameArabic = nameArabic ?: "",
            category = cat,
            rakaat = rakaat,
            descriptionEn = descriptionEn ?: "",
            descriptionId = descriptionId ?: "",
            niyyahArabic = niyyahArabic,
            niyyahTransliteration = niyyahTransliteration,
            niyyahTranslationEn = niyyahTranslationEn,
            niyyahTranslationId = niyyahTranslationId,
            hadithReference = hadithReference,
            surahReference = surahReference,
            dalilArabic = dalilArabic,
            dalilTranslationEn = dalilTranslationEn,
            dalilTranslationId = dalilTranslationId,
            steps = steps?.map { it.toDomain() } ?: emptyList(),
            tipsEn = tipsEn ?: emptyList(),
            tipsId = tipsId ?: emptyList()
        )
    }
}

@Serializable
internal data class PrayerStepRaw(
    val order: Int? = null,
    val titleEn: String? = null,
    val titleId: String? = null,
    val descriptionEn: String? = null,
    val descriptionId: String? = null,
    val arabic: String? = null,
    val transliteration: String? = null,
    val translationEn: String? = null,
    val translationId: String? = null,
    val hadithReference: String? = null,
    val surahReference: String? = null
) {
    fun toDomain(): PrayerStep {
        return PrayerStep(
            order = order ?: 0,
            titleEn = titleEn ?: "",
            titleId = titleId ?: "",
            descriptionEn = descriptionEn ?: "",
            descriptionId = descriptionId ?: "",
            arabic = arabic,
            transliteration = transliteration,
            translationEn = translationEn,
            translationId = translationId,
            hadithReference = hadithReference,
            surahReference = surahReference
        )
    }
}
