package com.smiledev.rafiq_quran.di

import android.content.Context
import com.smiledev.rafiq_quran.core.DatabaseCopier
import com.smiledev.rafiq_quran.core.DefaultDispatcherProvider
import com.smiledev.rafiq_quran.core.DispatcherProvider
import com.smiledev.rafiq_quran.data.local.BookmarkDatabase
import com.smiledev.rafiq_quran.data.local.BookmarkDao
import com.smiledev.rafiq_quran.data.local.HifzDatabase
import com.smiledev.rafiq_quran.data.local.HifzDao
import com.smiledev.rafiq_quran.data.local.PrayerLogDatabase
import com.smiledev.rafiq_quran.data.local.PrayerLogDao
import com.smiledev.rafiq_quran.data.preferences.PreferencesManager
import com.smiledev.rafiq_quran.data.remote.AladhanApiService
import com.smiledev.rafiq_quran.data.remote.EQuranApiService
import com.smiledev.rafiq_quran.data.remote.IslamicAppApiService
import com.smiledev.rafiq_quran.data.remote.MetalPriceApiService
import com.smiledev.rafiq_quran.data.remote.OverpassApi
import com.smiledev.rafiq_quran.data.remote.OverpassApiService
import com.smiledev.rafiq_quran.data.repository.AsmaulHusnaRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.BookmarkRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.HadithRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.HifzRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.IslamicCalendarRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.LocationProviderImpl
import com.smiledev.rafiq_quran.data.repository.MetalPriceRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.MosqueRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.PrayerLogRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.PrayerTimesRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.ProphetRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.QuranRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.ReciterRepositoryImpl
import com.smiledev.rafiq_quran.data.repository.TasbihRepositoryImpl
import com.smiledev.rafiq_quran.domain.repository.AsmaulHusnaRepository
import com.smiledev.rafiq_quran.domain.repository.BookmarkRepository
import com.smiledev.rafiq_quran.domain.repository.HadithRepository
import com.smiledev.rafiq_quran.domain.repository.HifzRepository
import com.smiledev.rafiq_quran.domain.repository.IslamicCalendarRepository
import com.smiledev.rafiq_quran.domain.repository.LocationProvider
import com.smiledev.rafiq_quran.domain.repository.MetalPriceRepository
import com.smiledev.rafiq_quran.domain.repository.MosqueRepository
import com.smiledev.rafiq_quran.domain.repository.PrayerLogRepository
import com.smiledev.rafiq_quran.domain.repository.PrayerTimesRepository
import com.smiledev.rafiq_quran.domain.repository.ProphetRepository
import com.smiledev.rafiq_quran.domain.repository.QuranRepository
import com.smiledev.rafiq_quran.domain.repository.ReciterRepository
import com.smiledev.rafiq_quran.domain.repository.TasbihRepository
import com.smiledev.rafiq_quran.domain.util.SystemTodayProvider
import com.smiledev.rafiq_quran.domain.util.TodayProvider
import com.smiledev.rafiq_quran.domain.usecase.CalculateQiblaUseCase
import com.smiledev.rafiq_quran.domain.usecase.CalculateZakatUseCase
import com.smiledev.rafiq_quran.domain.usecase.GetAyahsWithTranslationUseCase
import com.smiledev.rafiq_quran.domain.usecase.GetAsmaulHusnaUseCase
import com.smiledev.rafiq_quran.domain.usecase.GetIslamicEventsUseCase
import com.smiledev.rafiq_quran.domain.usecase.GetPrayerTimesUseCase
import com.smiledev.rafiq_quran.domain.usecase.GetProphetsUseCase
import com.smiledev.rafiq_quran.domain.usecase.GetRecitersUseCase
import com.smiledev.rafiq_quran.domain.usecase.GetSurahsUseCase
import com.smiledev.rafiq_quran.data.remote.GithubReleaseApiService
import com.smiledev.rafiq_quran.data.repository.AppUpdateRepositoryImpl
import com.smiledev.rafiq_quran.domain.repository.AppUpdateRepository
import com.smiledev.rafiq_quran.domain.usecase.CheckAppUpdateUseCase
import com.smiledev.rafiq_quran.data.remote.ktor.KtorAladhanApiService
import com.smiledev.rafiq_quran.data.remote.ktor.KtorClientFactory
import com.smiledev.rafiq_quran.data.remote.ktor.KtorEQuranApiService
import com.smiledev.rafiq_quran.data.remote.ktor.KtorGithubReleaseApiService
import com.smiledev.rafiq_quran.data.remote.ktor.KtorIslamicAppApiService
import com.smiledev.rafiq_quran.data.remote.ktor.KtorMetalPriceApiService
import com.smiledev.rafiq_quran.data.remote.ktor.KtorOverpassApiService
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindQuranRepository(impl: QuranRepositoryImpl): QuranRepository
    @Binds @Singleton abstract fun bindAsmaulHusnaRepository(impl: AsmaulHusnaRepositoryImpl): AsmaulHusnaRepository
    @Binds @Singleton abstract fun bindIslamicCalendarRepository(impl: IslamicCalendarRepositoryImpl): IslamicCalendarRepository
    @Binds @Singleton abstract fun bindPrayerTimesRepository(impl: PrayerTimesRepositoryImpl): PrayerTimesRepository
    @Binds @Singleton abstract fun bindMetalPriceRepository(impl: MetalPriceRepositoryImpl): MetalPriceRepository
    @Binds @Singleton abstract fun bindProphetRepository(impl: ProphetRepositoryImpl): ProphetRepository
    @Binds @Singleton abstract fun bindHadithRepository(impl: HadithRepositoryImpl): HadithRepository
    @Binds @Singleton abstract fun bindReciterRepository(impl: ReciterRepositoryImpl): ReciterRepository
    @Binds @Singleton abstract fun bindBookmarkRepository(impl: BookmarkRepositoryImpl): BookmarkRepository
    @Binds @Singleton abstract fun bindPrayerLogRepository(impl: PrayerLogRepositoryImpl): PrayerLogRepository
    @Binds @Singleton abstract fun bindHifzRepository(impl: HifzRepositoryImpl): HifzRepository
    @Binds @Singleton abstract fun bindMosqueRepository(impl: MosqueRepositoryImpl): MosqueRepository
    @Binds @Singleton abstract fun bindLocationProvider(impl: LocationProviderImpl): LocationProvider
    @Binds @Singleton abstract fun bindPrayerGuidanceRepository(impl: com.smiledev.rafiq_quran.data.repository.PrayerGuidanceRepositoryImpl): com.smiledev.rafiq_quran.domain.repository.PrayerGuidanceRepository
    @Binds @Singleton abstract fun bindSunnahGuidanceRepository(impl: com.smiledev.rafiq_quran.data.repository.SunnahGuidanceRepositoryImpl): com.smiledev.rafiq_quran.domain.repository.SunnahGuidanceRepository
    @Binds @Singleton abstract fun bindTasbihRepository(impl: TasbihRepositoryImpl): TasbihRepository
    @Binds @Singleton abstract fun bindTasbihHistoryRepository(impl: com.smiledev.rafiq_quran.data.repository.TasbihHistoryRepositoryImpl): com.smiledev.rafiq_quran.domain.repository.TasbihHistoryRepository
    @Binds @Singleton abstract fun bindAppUpdateRepository(impl: AppUpdateRepositoryImpl): AppUpdateRepository
}

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabaseCopier(@ApplicationContext context: Context): DatabaseCopier {
        return DatabaseCopier(context)
    }

    @Provides
    @Singleton
    fun provideDispatcherProvider(): DispatcherProvider = DefaultDispatcherProvider

    @Provides
    @Singleton
    fun provideTodayProvider(): TodayProvider = SystemTodayProvider

    @Provides
    @Singleton
    fun provideBookmarkDatabase(@ApplicationContext context: Context): BookmarkDatabase {
        return BookmarkDatabase.getInstance(context)
    }

    @Provides
    fun provideBookmarkDao(database: BookmarkDatabase): BookmarkDao {
        return database.bookmarkDao()
    }

    @Provides
    @Singleton
    fun providePrayerLogDatabase(@ApplicationContext context: Context): PrayerLogDatabase {
        return PrayerLogDatabase.getInstance(context)
    }

    @Provides
    fun providePrayerLogDao(database: PrayerLogDatabase): PrayerLogDao {
        return database.prayerLogDao()
    }

    @Provides
    @Singleton
    fun provideHifzDatabase(@ApplicationContext context: Context): HifzDatabase {
        return HifzDatabase.getInstance(context)
    }

    @Provides
    fun provideHifzDao(database: HifzDatabase): HifzDao {
        return database.hifzDao()
    }

    @Provides
    @Singleton
    fun provideTasbihDatabase(@ApplicationContext context: Context): com.smiledev.rafiq_quran.data.local.TasbihDatabase {
        return com.smiledev.rafiq_quran.data.local.TasbihDatabase.getInstance(context)
    }

    @Provides
    fun provideTasbihDao(database: com.smiledev.rafiq_quran.data.local.TasbihDatabase): com.smiledev.rafiq_quran.data.local.TasbihDao {
        return database.tasbihDao()
    }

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
            timeoutMs = 30_000L,
            enableLogging = isDebuggable,
            userAgent = "RafiqApp/1.0 (Android Islamic App)"
        )
    }

    @Provides
    @Singleton
    @Named("metalpriceClient")
    fun provideMetalPriceHttpClient(@ApplicationContext context: Context): HttpClient {
        val isDebuggable = (context.applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0
        return KtorClientFactory.createDefaultHttpClient(
            timeoutMs = 5_000L,
            enableLogging = isDebuggable,
            userAgent = "RafiqApp/1.0 (Android Islamic App)"
        )
    }

    @Provides
    @Singleton
    fun provideAladhanApiService(client: HttpClient): AladhanApiService {
        return KtorAladhanApiService(client = client)
    }

    @Provides
    @Singleton
    fun provideMetalPriceApiService(@Named("metalpriceClient") client: HttpClient): MetalPriceApiService {
        return KtorMetalPriceApiService(client = client)
    }

    @Provides
    @Singleton
    fun provideIslamicAppApiService(client: HttpClient): IslamicAppApiService {
        return KtorIslamicAppApiService(client = client)
    }

    @Provides
    @Singleton
    fun provideEQuranApiService(client: HttpClient): EQuranApiService {
        return KtorEQuranApiService(client = client)
    }

    @Provides
    @Singleton
    fun provideOverpassApiServices(client: HttpClient): List<@JvmSuppressWildcards OverpassApiService> {
        return listOf(
            KtorOverpassApiService(client = client, baseUrl = "https://overpass-api.de/api/"),
            KtorOverpassApiService(client = client, baseUrl = "https://overpass.kumi.systems/api/"),
            KtorOverpassApiService(client = client, baseUrl = "https://maps.mail.ru/osm/tools/overpass/api/")
        )
    }

    @Provides @Singleton
    fun provideOverpassApi(services: List<@JvmSuppressWildcards OverpassApiService>): OverpassApi = OverpassApi(services)

    @Provides @Singleton
    fun provideGetSurahsUseCase(repo: QuranRepository): GetSurahsUseCase = GetSurahsUseCase(repo)

    @Provides @Singleton
    fun provideGetAyahsWithTranslationUseCase(repo: QuranRepository): GetAyahsWithTranslationUseCase = GetAyahsWithTranslationUseCase(repo)

    @Provides @Singleton
    fun provideGetAsmaulHusnaUseCase(repo: AsmaulHusnaRepository): GetAsmaulHusnaUseCase = GetAsmaulHusnaUseCase(repo)

    @Provides @Singleton
    fun provideGetPrayerTimesUseCase(repo: PrayerTimesRepository): GetPrayerTimesUseCase = GetPrayerTimesUseCase(repo)

    @Provides @Singleton
    fun provideGetIslamicEventsUseCase(repo: IslamicCalendarRepository): GetIslamicEventsUseCase = GetIslamicEventsUseCase(repo)

    @Provides @Singleton
    fun provideGetProphetsUseCase(repo: ProphetRepository): GetProphetsUseCase = GetProphetsUseCase(repo)

    @Provides @Singleton
    fun provideGetRecitersUseCase(repo: ReciterRepository): GetRecitersUseCase = GetRecitersUseCase(repo)

    @Provides @Singleton
    fun provideCalculateZakatUseCase(): CalculateZakatUseCase = CalculateZakatUseCase()

    @Provides @Singleton
    fun provideCalculateQiblaUseCase(): CalculateQiblaUseCase = CalculateQiblaUseCase()

    @Provides @Singleton
    fun provideGetPrayerGuidanceUseCase(repo: com.smiledev.rafiq_quran.domain.repository.PrayerGuidanceRepository): com.smiledev.rafiq_quran.domain.usecase.GetPrayerGuidanceUseCase =
        com.smiledev.rafiq_quran.domain.usecase.GetPrayerGuidanceUseCase(repo)

    @Provides @Singleton
    fun provideGetSunnahGuidanceUseCase(repo: com.smiledev.rafiq_quran.domain.repository.SunnahGuidanceRepository): com.smiledev.rafiq_quran.domain.usecase.GetSunnahGuidanceUseCase =
        com.smiledev.rafiq_quran.domain.usecase.GetSunnahGuidanceUseCase(repo)

    @Provides
    @Singleton
    fun provideGithubReleaseApiService(client: HttpClient): GithubReleaseApiService {
        return KtorGithubReleaseApiService(client = client)
    }

    @Provides
    @Singleton
    fun provideCheckAppUpdateUseCase(repo: AppUpdateRepository): CheckAppUpdateUseCase =
        CheckAppUpdateUseCase(repo)
}
