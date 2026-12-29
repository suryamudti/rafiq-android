package com.smiledev.rafiq_quran.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class PrayerTimings(
    val imsak: String,
    val fajr: String,
    val sunrise: String,
    val dhuhr: String,
    val asr: String,
    val maghrib: String,
    val isha: String
)

@Serializable
data class PrayerTimesData(
    val timings: PrayerTimings,
    val hijriDate: String? = null
)

data class PrayerTimeEntry(
    val name: String,
    val time: String
)
