# Hilt / Dagger
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper { *; }
-keepnames class * extends androidx.lifecycle.ViewModel

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-dontwarn androidx.room.paging.**

# Ktor / OkHttp engine
-keepattributes Signature, InnerClasses, EnclosingMethod
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations
-dontwarn org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
-dontwarn javax.annotation.**
-dontwarn kotlin.Unit
-dontwarn okhttp3.**
-dontwarn okio.**

# Kotlin Serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-dontwarn kotlin.uuid.ExperimentalUuidApi
-dontwarn kotlin.uuid.Uuid$Companion
-dontwarn kotlin.uuid.Uuid
-keepclassmembers class kotlinx.serialization.json.** { *** Companion; }
-keepclasseswithmembers class kotlinx.serialization.json.** { kotlinx.serialization.KSerializer serializer(...); }
-keep,includedescriptorclasses class com.smiledev.rafiq_quran.**$$serializer { *; }
-keepclassmembers class com.smiledev.rafiq_quran.** { *** Companion; }
-keepclasseswithmembers class com.smiledev.rafiq_quran.** { kotlinx.serialization.KSerializer serializer(...); }

# Compose
-dontwarn androidx.compose.**

# Media3 / ExoPlayer
-keep class androidx.media3.** { *; }
-dontwarn androidx.media3.**

# Navigation3 (Navi)
-dontwarn com.serranofast.navigation3.**

# Kotlin Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepclassmembers class kotlinx.coroutines.** { volatile <fields>; }

# DataStore
-dontwarn androidx.datastore.**

# Google Play Services (location)
-keep class com.google.android.gms.** { *; }
-dontwarn com.google.android.gms.**

# MapLibre Native
-keep class org.maplibre.android.** { *; }
-dontwarn org.maplibre.android.**

# Keep domain model classes and local/remote DTOs (used by kotlinx.serialization and Room)
-keepclassmembers class com.smiledev.rafiq_quran.domain.model.** { *; }
-keepclassmembers class com.smiledev.rafiq_quran.data.local.** { *; }
-keepclassmembers class com.smiledev.rafiq_quran.data.remote.** { *; }
