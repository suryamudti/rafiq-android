package com.smiledev.rafiq_quran.ui.sunnahguidance

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.height
import androidx.compose.ui.unit.width
import com.smiledev.rafiq_quran.domain.model.SunnahStep
import com.smiledev.rafiq_quran.theme.RafiqAppTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class SunnahStepCardTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun longHadithReferenceDoesNotSquishStepTitle() {
        val step = SunnahStep(
            order = 5,
            titleEn = "Ghayr Mu'akkadah (Additional Rawatib)",
            titleId = "Rawatib Ghayr Mu'akkadah (Anjuran Tambahan)",
            descriptionEn = "4 rak'ahs before Asr, 2 before Maghrib, and 2 before Isha.",
            descriptionId = "4 rakaat sebelum Ashar, 2 rakaat sebelum Maghrib, dan 2 rakaat sebelum Isya.",
            hadithReference = "HR. At-Tirmidhi no. 430 & Abu Dawood no. 1271 (Hasan)"
        )

        composeTestRule.setContent {
            RafiqAppTheme {
                Box(modifier = Modifier.width(360.dp).padding(16.dp)) {
                    SunnahStepCard(step = step, isId = true)
                }
            }
        }

        val titleNode = composeTestRule.onNodeWithText(step.titleId).assertIsDisplayed()
        val refNode = composeTestRule.onNodeWithText(step.hadithReference!!).assertIsDisplayed()
        composeTestRule.onNodeWithText(step.descriptionId).assertIsDisplayed()

        val titleBounds = titleNode.getUnclippedBoundsInRoot()
        val refBounds = refNode.getUnclippedBoundsInRoot()

        // Title should get full horizontal space rather than wrapping vertically letter-by-letter
        assertTrue(
            "Expected step title width >= 200.dp, was ${titleBounds.width}",
            titleBounds.width >= 200.dp
        )
        assertTrue(
            "Expected step title height <= 80.dp, was ${titleBounds.height}",
            titleBounds.height <= 80.dp
        )
        // Reference badge should be stacked below the title header
        assertTrue(
            "Expected hadith ref top (${refBounds.top}) >= title bottom (${titleBounds.bottom})",
            refBounds.top >= titleBounds.bottom
        )
    }

    @Test
    fun bothSurahAndHadithReferencesAreDisplayed() {
        val step = SunnahStep(
            order = 1,
            titleEn = "Recite Before Sleep",
            titleId = "Membaca Sebelum Tidur",
            descriptionEn = "Recite Ayat al-Kursi before sleeping.",
            descriptionId = "Membaca Ayat Kursi sebelum tidur.",
            surahReference = "QS. Al-Baqarah [2:255]",
            hadithReference = "HR. Bukhari no. 2311"
        )

        composeTestRule.setContent {
            RafiqAppTheme {
                Box(modifier = Modifier.width(360.dp).padding(16.dp)) {
                    SunnahStepCard(step = step, isId = true)
                }
            }
        }

        composeTestRule.onNodeWithText(step.surahReference!!).assertIsDisplayed()
        composeTestRule.onNodeWithText(step.hadithReference!!).assertIsDisplayed()
    }
}
