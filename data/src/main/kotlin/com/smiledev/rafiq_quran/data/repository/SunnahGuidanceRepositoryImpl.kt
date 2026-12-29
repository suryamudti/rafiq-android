package com.smiledev.rafiq_quran.data.repository

import android.content.Context
import com.smiledev.rafiq_quran.core.AppError
import com.smiledev.rafiq_quran.core.Result
import com.smiledev.rafiq_quran.data.asSuccess
import com.smiledev.rafiq_quran.data.remote.ktor.KtorClientFactory
import com.smiledev.rafiq_quran.domain.model.SunnahCategory
import com.smiledev.rafiq_quran.domain.model.SunnahGuidanceItem
import com.smiledev.rafiq_quran.domain.model.SunnahStep
import com.smiledev.rafiq_quran.domain.repository.SunnahGuidanceRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.Serializable
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SunnahGuidanceRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : SunnahGuidanceRepository {
    private val jsonParser = KtorClientFactory.defaultJson
    private var cachedItems: List<SunnahGuidanceItem>? = null

    override fun getSunnahList(): Result<List<SunnahGuidanceItem>, AppError> {
        cachedItems?.let { return it.asSuccess() }
        return try {
            val json = context.assets.open("quran-data/sunnah_guidance.json").bufferedReader().use { it.readText() }
            val raw: List<SunnahGuidanceRaw> = jsonParser.decodeFromString(json)
            val items = raw.map { it.toDomain() }
            cachedItems = items
            items.asSuccess()
        } catch (e: Throwable) {
            Result.Error(AppError.Database("Failed to load sunnah guidance", e))
        }
    }

    override fun getSunnahById(id: String): Result<SunnahGuidanceItem, AppError> {
        return when (val listResult = getSunnahList()) {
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

    override fun getSunnahByCategory(category: SunnahCategory): Result<List<SunnahGuidanceItem>, AppError> {
        return when (val listResult = getSunnahList()) {
            is Result.Success -> {
                listResult.data.filter { it.category == category }.asSuccess()
            }
            is Result.Error -> Result.Error(listResult.error)
        }
    }
}

@Serializable
internal data class SunnahGuidanceRaw(
    val id: String? = null,
    val titleEn: String? = null,
    val titleId: String? = null,
    val titleArabic: String? = null,
    val category: String? = null,
    val summaryEn: String? = null,
    val summaryId: String? = null,
    val descriptionEn: String? = null,
    val descriptionId: String? = null,
    val hadithReference: String? = null,
    val surahReference: String? = null,
    val dalilArabic: String? = null,
    val dalilTranslationEn: String? = null,
    val dalilTranslationId: String? = null,
    val virtuesEn: List<String>? = null,
    val virtuesId: List<String>? = null,
    val steps: List<SunnahStepRaw>? = null,
    val tipsEn: List<String>? = null,
    val tipsId: List<String>? = null
) {
    fun toDomain(): SunnahGuidanceItem {
        val cat = try {
            if (category != null) SunnahCategory.valueOf(category) else SunnahCategory.PRAYER
        } catch (e: Exception) {
            SunnahCategory.PRAYER
        }
        return SunnahGuidanceItem(
            id = id ?: "",
            titleEn = titleEn ?: "",
            titleId = titleId ?: "",
            titleArabic = titleArabic ?: "",
            category = cat,
            summaryEn = summaryEn ?: "",
            summaryId = summaryId ?: "",
            descriptionEn = descriptionEn ?: "",
            descriptionId = descriptionId ?: "",
            hadithReference = hadithReference,
            surahReference = surahReference,
            dalilArabic = dalilArabic,
            dalilTranslationEn = dalilTranslationEn,
            dalilTranslationId = dalilTranslationId,
            virtuesEn = virtuesEn ?: emptyList(),
            virtuesId = virtuesId ?: emptyList(),
            steps = steps?.map { it.toDomain() } ?: emptyList(),
            tipsEn = tipsEn ?: emptyList(),
            tipsId = tipsId ?: emptyList()
        )
    }
}

@Serializable
internal data class SunnahStepRaw(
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
    fun toDomain(): SunnahStep {
        return SunnahStep(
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
