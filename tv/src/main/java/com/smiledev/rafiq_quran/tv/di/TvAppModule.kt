package com.smiledev.rafiq_quran.tv.di

import android.content.Context
import com.smiledev.rafiq_quran.core.DefaultDispatcherProvider
import com.smiledev.rafiq_quran.core.DispatcherProvider
import com.smiledev.rafiq_quran.data.preferences.PreferencesManager
import com.smiledev.rafiq_quran.data.remote.AladhanApi
import com.smiledev.rafiq_quran.data.remote.AladhanApiService
import com.smiledev.rafiq_quran.data.remote.ktor.KtorAladhanApiService
import com.smiledev.rafiq_quran.data.remote.ktor.KtorClientFactory
import com.smiledev.rafiq_quran.data.repository.PrayerTimesRepositoryImpl
import com.smiledev.rafiq_quran.domain.repository.PrayerTimesRepository
import com.smiledev.rafiq_quran.domain.usecase.GetPrayerTimesUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class TvRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindPrayerTimesRepository(impl: PrayerTimesRepositoryImpl): PrayerTimesRepository
}

@Module
@InstallIn(SingletonComponent::class)
object TvAppModule {

    @Provides
    @Singleton
    fun provideDispatcherProvider(): DispatcherProvider = DefaultDispatcherProvider

    @Provides
    @Singleton
    fun providePreferencesManager(@ApplicationContext context: Context): PreferencesManager {
        return PreferencesManager(context)
    }

    @Provides
    @Singleton
    fun provideHttpClient(@ApplicationContext context: Context): HttpClient {
        val isDebuggable = (context.applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0
        return KtorClientFactory.createDefaultHttpClient(
            timeoutMs = 20_000L,
            enableLogging = isDebuggable,
            userAgent = "RafiqTvApp/1.0 (Android TV Masjid Ambient Display)"
        )
    }

    @Provides
    @Singleton
    fun provideAladhanApiService(client: HttpClient): AladhanApiService {
        return KtorAladhanApiService(client = client)
    }

    @Provides
    @Singleton
    fun provideAladhanApi(service: AladhanApiService): AladhanApi = AladhanApi(service)

    @Provides
    @Singleton
    fun provideGetPrayerTimesUseCase(repo: PrayerTimesRepository): GetPrayerTimesUseCase =
        GetPrayerTimesUseCase(repo)
}
