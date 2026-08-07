# ==========================================================
# 1. R8 AGGRESSIVE COMPRESSION & OPTIMIZATION
# ==========================================================

# Enable aggressive optimizations
-optimizationpasses 5
-allowaccessmodification
-mergeinterfacesaggressively
-overloadaggressively

# Use this to further reduce size by renaming all packages to the root
# Note: Remove this if you have trouble with third-party library licenses
-repackageclasses ''

# Preserve line numbers for crash reporting (Firebase Crashlytics)
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# ==========================================================
# 2. CORE BRAHMANDA PROJECT RULES
# ==========================================================

# Keep all UI Screens and ViewModels for Compose/Hilt reflection
-keep class com.brahmanda.ui.screens.** { *; }
-keep class com.brahmanda.ui.viewmodel.** { *; }

# Dagger Hilt specific requirements
-keep class dagger.hilt.** { *; }
-keep class * extends org.checkerframework.checker.nullness.qual.Nullable
-keepattributes *Annotation*
-dontwarn javax.annotation.**
-dontwarn org.checkerframework.**

# ==========================================================
# 3. DATA & REFLECTION (Room & GSON)
# ==========================================================

# GSON: Required because it uses reflection to map JSON to your Entities
-keepattributes Signature
-keep class com.google.gson.** { *; }
-keep class com.brahmanda.ui.screens.time.AlarmEntity { *; }
-keep class com.brahmanda.ui.screens.time.StopwatchLapEntity { *; }
-keep class com.brahmanda.ui.screens.time.TimerPresetEntity { *; }

# Room: Prevent R8 from removing database implementation classes
-keep class * extends androidx.room.RoomDatabase
-dontwarn androidx.room.paging.**

# ==========================================================
# 4. EXTERNAL LIBRARIES (Firebase & Suncalc)
# ==========================================================

# Firebase Auth/Firestore
-keepattributes *Annotation*
-dontwarn com.google.firebase.**
-keep class com.google.firebase.** { *; }

# Suncalc (Vedic calculations)
-keep class org.shredzone.commons.suncalc.** { *; }

# Google Play Services (Location)
-keep class com.google.android.gms.** { *; }
-dontwarn com.google.android.gms.**
# Ignore missing FindBugs annotations used by suncalc
-dontwarn edu.umd.cs.findbugs.annotations.**

# If the error persists for other JSR-305 or static analysis annotations
-dontwarn javax.annotation.**
-dontwarn org.checkerframework.**
# ==========================================================
# 5. COROUTINES & FLOW
# ==========================================================
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepnames class kotlinx.coroutines.android.AndroidExceptionPreHandler {}
-keepnames class kotlinx.coroutines.android.AndroidDispatcherFactory {}
-dontwarn kotlinx.coroutines.**