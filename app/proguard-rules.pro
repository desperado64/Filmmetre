# R8 / ProGuard rules for release builds

# Keep readable stack traces for Play Console / deobfuscation
-keepattributes SourceFile,LineNumberTable,Signature,InnerClasses,EnclosingMethod
-keepattributes RuntimeVisibleAnnotations,RuntimeVisibleParameterAnnotations,AnnotationDefault
-renamesourcefileattribute SourceFile

# Kotlin metadata and coroutines
-keepattributes *Annotation*
-dontwarn kotlinx.coroutines.**
-dontwarn org.jetbrains.annotations.**

# Retrofit API interfaces and annotations
-keep,allowobfuscation,allowshrinking interface retrofit2.Call
-keep,allowobfuscation,allowshrinking class retrofit2.Response
-keep,allowobfuscation,allowshrinking class kotlin.coroutines.Continuation
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}
-if interface * { @retrofit2.http.* public *** *(...); }
-keep,allowobfuscation interface <1>
-keep,allowobfuscation interface mg.com.filmmetre.data.remote.api.**

# Gson serialized DTOs (field names are mapped with @SerializedName)
-keep class mg.com.filmmetre.data.remote.dto.** { *; }
-keepclassmembers,allowobfuscation class * {
    @com.google.gson.annotations.SerializedName <fields>;
}
-keep,allowobfuscation,allowoptimization class * extends com.google.gson.reflect.TypeToken
-dontwarn sun.misc.**

# OkHttp / Okio optional TLS providers
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**

# Glide
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class com.bumptech.glide.load.resource.bitmap.** { *; }
-keep class com.bumptech.glide.request.** { *; }

# Joda-Time uses reflection for chronologies and time-zone data
-keep class org.joda.time.** { *; }
-dontwarn org.joda.convert.**

# AndroidX Fragment / ViewModel instantiation via reflection
-keepclassmembers class * extends androidx.fragment.app.Fragment {
    <init>();
}
-keepclassmembers class * extends androidx.lifecycle.ViewModel {
    <init>();
}

# AndroidX / Material / ViewBinding safety
-dontwarn androidx.**
-dontwarn com.google.android.material.**
