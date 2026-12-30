# Keep kotlinx.serialization DTOs and domain models consumed across modules
-keep,includedescriptorclasses class com.smiledev.rafiq_quran.**$$serializer { *; }
-keepclassmembers class com.smiledev.rafiq_quran.** { *** Companion; }
-keepclasseswithmembers class com.smiledev.rafiq_quran.** { kotlinx.serialization.KSerializer serializer(...); }
-keep class com.smiledev.rafiq_quran.data.remote.** { *; }
-keep class com.smiledev.rafiq_quran.domain.model.** { *; }
