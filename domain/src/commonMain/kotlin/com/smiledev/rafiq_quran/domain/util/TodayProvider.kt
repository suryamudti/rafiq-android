package com.smiledev.rafiq_quran.domain.util

import com.smiledev.rafiq_quran.domain.model.GregorianDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.number
import kotlinx.datetime.todayIn
import kotlin.time.Clock

fun interface TodayProvider {
    fun today(): GregorianDate
}

object SystemTodayProvider : TodayProvider {
    override fun today(): GregorianDate {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        return GregorianDate(today.year, today.month.number, today.day)
    }
}
