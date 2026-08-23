package com.brahmanda.ui.screens.kalchakra

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Geocoder
import android.os.Build
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.shredzone.commons.suncalc.MoonTimes
import org.shredzone.commons.suncalc.SunTimes
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.Month
import java.time.YearMonth
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin
import kotlin.math.sqrt

// ====================================================================
// 1. DATA CLASSES
// ====================================================================

data class CosmicTerm(val en: String, val hi: String)
data class RichCosmicData(val titleEn: String, val titleHi: String, val attributes: Map<String, String>)
data class PlanetData(val name: String, val longitude: Double, val rashi: String, val isRetrograde: Boolean)
data class HoraData(val name: String, val startTime: LocalTime, val endTime: LocalTime, val isCurrent: Boolean)
data class DashaData(val mahadasha: String, val antardasha: String, val progress: Float, val yearsRemaining: Double)

data class ModernThemeColors(
    val background: Color, val surface: Color, val primaryText: Color,
    val secondaryText: Color, val border: Color, val accent: Color
)

// ====================================================================
// 2. THEME & COLORS
// ====================================================================

val CalBg = Color.Transparent
val ModernBlue = Color(0xFF1A73E8)
val VedicSaffron = Color(0xFFFF6D00)
val CurrentDayBg = Color(0xFF38383A).copy(alpha = 0.2f)
val ModernHolidayColor = Color(0xFF34A853)
val VedicFestivalColor = Color(0xFFD93025)

@Composable
fun getAppTheme(): ModernThemeColors {
    val isDark = isSystemInDarkTheme()
    return if (isDark) {
        ModernThemeColors(
            background = Color(0xFF121212),
            surface = Color(0xFF1E1E1E),
            primaryText = Color(0xFFE0E0E0),
            secondaryText = Color(0xFFAAAAAA),
            border = Color(0xFF333333),
            accent = Color(0xFFFF9500)
        )
    } else {
        ModernThemeColors(
            background = Color(0xFFF2F2F7),
            surface = Color.White,
            primaryText = Color.Black,
            secondaryText = Color(0xFF6E6E73),
            border = Color(0xFFE5E5EA),
            accent = Color(0xFFFF9500)
        )
    }
}

fun getMoonPhaseEmoji(illumination: Int, isWaxing: Boolean): String {
    return when {
        illumination <= 5 -> "🌑"
        illumination >= 95 -> "🌕"
        isWaxing -> when {
            illumination < 45 -> "🌒"
            illumination in 45..55 -> "🌓"
            else -> "🌔"
        }
        else -> when {
            illumination > 55 -> "🌖"
            illumination in 45..55 -> "🌗"
            else -> "🌘"
        }
    }
}

// ====================================================================
// 3. STATIC REFERENCE DATA
// ====================================================================

object CosmicConstants {
    val varaList = listOf(
        CosmicTerm("Sunday (Ravivara)", "रविवार"), CosmicTerm("Monday (Somavara)", "सोमवार"),
        CosmicTerm("Tuesday (Mangalavara)", "मंगलवार"), CosmicTerm("Wednesday (Budhavara)", "बुधवार"),
        CosmicTerm("Thursday (Guruvara)", "गुरुवार"), CosmicTerm("Friday (Shukravara)", "शुक्रवार"),
        CosmicTerm("Saturday (Shanivara)", "शनिवार")
    )

    val pakshaList = listOf(
        CosmicTerm("Shukla Paksha", "शुक्ल पक्ष (Waxing)"),
        CosmicTerm("Krishna Paksha", "कृष्ण पक्ष (Waning)")
    )

    val tithiList = listOf(
        CosmicTerm("1. Pratipada", "प्रतिपदा"), CosmicTerm("2. Dwitiya", "द्वितीया"),
        CosmicTerm("3. Tritiya", "तृतीया"), CosmicTerm("4. Chaturthi", "चतुर्थी"),
        CosmicTerm("5. Panchami", "पञ्चमी"), CosmicTerm("6. Shashthi", "षष्ठी"),
        CosmicTerm("7. Saptami", "सप्तमी"), CosmicTerm("8. Ashtami", "अष्टमी"),
        CosmicTerm("9. Navami", "नवमी"), CosmicTerm("10. Dashami", "दशमी"),
        CosmicTerm("11. Ekadashi", "एकादशी"), CosmicTerm("12. Dwadashi", "द्वादशी"),
        CosmicTerm("13. Trayodashi", "त्रयोदशी"), CosmicTerm("14. Chaturdashi", "चतुर्दशी"),
        CosmicTerm("15. Purnima/Amavasya", "पूर्णिमा/अमावस्या")
    )

    val yogaList = listOf(
        CosmicTerm("1. Vishkambha", "विष्कम्भ"), CosmicTerm("2. Priti", "प्रीति"), CosmicTerm("3. Ayushman", "आयुष्मान"),
        CosmicTerm("4. Saubhagya", "सौभाग्य"), CosmicTerm("5. Shobhana", "शोभन"), CosmicTerm("6. Atiganda", "अतिगण्ड"),
        CosmicTerm("7. Sukarma", "सुकर्मा"), CosmicTerm("8. Dhriti", "धृति"), CosmicTerm("9. Shula", "शूल"),
        CosmicTerm("10. Ganda", "गण्ड"), CosmicTerm("11. Vriddhi", "वृद्धि"), CosmicTerm("12. Dhruva", "ध्रुव"),
        CosmicTerm("13. Vyaghata", "व्याघात"), CosmicTerm("14. Harshana", "हर्षण"), CosmicTerm("15. Vajra", "वज्र"),
        CosmicTerm("16. Siddhi", "सिद्धि"), CosmicTerm("17. Vyatipata", "व्यतीपात"), CosmicTerm("18. Variyan", "वरीयान"),
        CosmicTerm("19. Parigha", "परिघ"), CosmicTerm("20. Shiva", "शिव"), CosmicTerm("21. Siddha", "सिद्ध"),
        CosmicTerm("22. Sadhya", "साध्य"), CosmicTerm("23. Shubha", "शुभ"), CosmicTerm("24. Shukla", "शुक्ल"),
        CosmicTerm("25. Brahma", "ब्रह्म"), CosmicTerm("26. Indra", "इन्द्र"), CosmicTerm("27. Vaidhriti", "वैधृति")
    )

    val karanaList = listOf(
        CosmicTerm("Bava", "बव"), CosmicTerm("Balava", "बालव"), CosmicTerm("Kaulava", "कौलव"),
        CosmicTerm("Taitila", "तैतिल"), CosmicTerm("Gara", "गर"), CosmicTerm("Vanija", "वणिज"),
        CosmicTerm("Vishti", "विष्टि"), CosmicTerm("Shakuni", "शकुनि"), CosmicTerm("Chatushpada", "चतुष्पाद"),
        CosmicTerm("Naga", "नाग"), CosmicTerm("Kimstughna", "किंस्तुघ्न")
    )

    val maasList = listOf(
        CosmicTerm("Chaitra / Madhu", "चैत्र / मधु"), CosmicTerm("Vaishakha / Madhava", "वैशाख / माधव"),
        CosmicTerm("Jyeshtha / Shukra", "ज्येष्ठ / शुक्र"), CosmicTerm("Ashadha / Suchi", "आषाढ / शुचि"),
        CosmicTerm("Shravana / Nabha", "श्रावण / नभ"), CosmicTerm("Bhadrapada / Nabhasya", "भाद्रपद / नभस्य"),
        CosmicTerm("Ashvina / Isha", "आश्विन / इष"), CosmicTerm("Kartika / Urja", "कार्तिक / ऊर्ज"),
        CosmicTerm("Margashirsha / Sahas", "मार्गशीर्ष / सहस्"), CosmicTerm("Pausha / Sahasya", "पौष / सहस्य"),
        CosmicTerm("Magha / Tapas", "माघ / तपस्"), CosmicTerm("Phalguna / Tapasya", "फाल्गुन / तपस्य")
    )

    val rituList = listOf(
        CosmicTerm("Vasanta (Spring)", "वसन्त"), CosmicTerm("Grishma (Summer)", "ग्रीष्म"),
        CosmicTerm("Varsha (Rainy)", "वर्षा"), CosmicTerm("Sharad (Autumn)", "शरद्"),
        CosmicTerm("Hemanta (Pre-winter)", "हेमन्त"), CosmicTerm("Shishira (Winter)", "शिशिर")
    )

    val muhurtaList = listOf(
        CosmicTerm("Brahma Muhurta (Ushakala, Pratah)", "ब्रह्म मुहूर्त (उषाकाल, प्रातः)"),
        CosmicTerm("Abhijit Muhurta (Sangava, Madhyahna)", "अभिजित मुहूर्त (संगव, मध्याह्न)"),
        CosmicTerm("Godhuli Muhurta (Aparahna, Sayahna, Pradosha)", "गोधूलि मुहूर्त (अपराह्न, सायाह्न, प्रदोष)"),
        CosmicTerm("Nishita Muhurta (Nishitha)", "निशीथ मुहूर्त (निशीथ)")
    )

    val praharList = listOf(
        CosmicTerm("1. Pratah", "प्रातः"), CosmicTerm("2. Sangava", "संगव"),
        CosmicTerm("3. Madhyahna", "मध्याह्न"), CosmicTerm("4. Aparahna", "अपराह्न"),
        CosmicTerm("5. Sayahna", "सायाह्न"), CosmicTerm("6. Pradosha", "प्रदोष"),
        CosmicTerm("7. Nishitha", "निशीथ"), CosmicTerm("8. Ushakala", "उषाकाल")
    )

    val samvatsaraList = listOf(
        CosmicTerm("1. Prabhava", "प्रभव"), CosmicTerm("2. Vibhava", "विभव"), CosmicTerm("3. Shukla", "शुक्ल"), CosmicTerm("4. Pramoda", "प्रमोद"), CosmicTerm("5. Prajapati", "प्रजापति"),
        CosmicTerm("6. Angirasa", "अंगिरा"), CosmicTerm("7. Srimukha", "श्रीमुख"), CosmicTerm("8. Bhava", "भाव"), CosmicTerm("9. Yuva", "युवा"), CosmicTerm("10. Dhatri", "धाता"),
        CosmicTerm("11. Ishvara", "ईश्वर"), CosmicTerm("12. Bahudhanya", "बहुधान्य"), CosmicTerm("13. Pramathi", "प्रमाथी"), CosmicTerm("14. Vikrama", "विक्रम"), CosmicTerm("15. Vrisha", "वृष"),
        CosmicTerm("16. Chitrabhanu", "चित्रभानु"), CosmicTerm("17. Subhanu", "सुभानु"), CosmicTerm("18. Tarana", "तारण"), CosmicTerm("19. Parthiva", "पार्थिव"), CosmicTerm("20. Vyaya", "व्यय"),
        CosmicTerm("21. Sarvajit", "सर्वजित"), CosmicTerm("22. Sarvadhari", "सर्वधारी"), CosmicTerm("23. Virodhi", "विरोधी"), CosmicTerm("24. Vikriti", "विकृति"), CosmicTerm("25. Khara", "खर"),
        CosmicTerm("26. Nandana", "नन्दन"), CosmicTerm("27. Vijaya", "विजय"), CosmicTerm("28. Jaya", "जय"), CosmicTerm("29. Manmatha", "मन्मथ"), CosmicTerm("30. Durmukha", "दुर्मुख"),
        CosmicTerm("31. Hevilambi", "हेविलम्बी"), CosmicTerm("32. Vilambi", "विलम्बी"), CosmicTerm("33. Vikari", "विकारी"), CosmicTerm("34. Sharvari", "शार्वरी"), CosmicTerm("35. Plava", "प्लव"),
        CosmicTerm("36. Shubhakrit", "शुभकृत"), CosmicTerm("37. Shobhakrit", "शोभकृत"), CosmicTerm("38. Krodhi", "क्रोधी"), CosmicTerm("39. Vishvavasu", "विश्वावसु"), CosmicTerm("40. Parabhava", "पराभव"),
        CosmicTerm("41. Plavanga", "प्लवंग"), CosmicTerm("42. Kilaka", "कीलक"), CosmicTerm("43. Saumya", "सौम्य"), CosmicTerm("44. Sadharana", "साधारण"), CosmicTerm("45. Virodhikrit", "विरोधकृत"),
        CosmicTerm("46. Paridhavi", "परिधावी"), CosmicTerm("47. Pramadicha", "प्रमादी"), CosmicTerm("48. Ananda", "आनन्द"), CosmicTerm("49. Rakshasa", "राक्षस"), CosmicTerm("50. Nala", "नल"),
        CosmicTerm("51. Pingala", "पिंगल"), CosmicTerm("52. Kalayukti", "कालयुक्त"), CosmicTerm("53. Siddharthi", "सिद्धार्थी"), CosmicTerm("54. Raudri", "रौद्री"), CosmicTerm("55. Durmati", "दुर्मति"),
        CosmicTerm("56. Dundubhi", "दुन्दुभी"), CosmicTerm("57. Rudhirodgari", "रुधिरोद्गारी"), CosmicTerm("58. Raktaksha", "रक्ताक्ष"), CosmicTerm("59. Krodhana", "क्रोधन"), CosmicTerm("60. Kshaya", "क्षय")
    )

    val ayanaList = listOf(
        CosmicTerm("Uttarāyaṇa", "उत्तरायण (Sun Northward)"),
        CosmicTerm("Dakṣiṇāyana", "दक्षिणायन (Sun Southward)")
    )

    val dishaList = listOf(
        CosmicTerm("East (Purva)", "पूर्व"), CosmicTerm("West (Pashchima)", "पश्चिम"),
        CosmicTerm("North (Uttara)", "उत्तर"), CosmicTerm("South (Dakshina)", "दक्षिण"),
        CosmicTerm("North-East (Ishanya)", "ईशान"), CosmicTerm("South-East (Agneya)", "आग्नेय"),
        CosmicTerm("South-West (Nairutya)", "नैऋत्य"), CosmicTerm("North-West (Vayavya)", "वायव्य"),
        CosmicTerm("Zenith (Urdhva)", "ऊर्ध्व"), CosmicTerm("Nadir (Adho)", "अधो")
    )

    val manvantaraList = listOf(
        "1. Svāyambhuva", "2. Svārociṣa", "3. Uttama", "4. Tāmasa",
        "5. Raivata", "6. Cākṣuṣa", "7. Vaivasvata (Current)", "8. Sāvarṇi",
        "9. Dakṣa-Sāvarṇi", "10. Brahma-Sāvarṇi", "11. Dharma-Sāvarṇi",
        "12. Rudra-Sāvarṇi", "13. Raucya/Deva-Sāvarṇi", "14. Bhautya"
    )
}

// ====================================================================
// 4. LOKA DATA ENGINE (Updated to match Puranic Cosmology)
// ====================================================================

object CosmicData {
    val higherLokas = listOf(
        CosmicTerm("1. Satya-loka", "सत्य लोक"), CosmicTerm("2. Tapo-loka", "तपो लोक"),
        CosmicTerm("3. Jana-loka", "जन लोक"), CosmicTerm("4. Mahar-loka", "महर लोक"),
        CosmicTerm("5. Svar-loka (Svarga)", "स्वर् लोक"), CosmicTerm("6. Bhuvar-loka", "भुवर् लोक"),
        CosmicTerm("7. Bhūr-loka (Earth)", "भूर् लोक")
    )
    val lowerLokas = listOf(
        CosmicTerm("1. Atala", "अतल"), CosmicTerm("2. Vitala", "वितल"),
        CosmicTerm("3. Sutala", "सुतल"), CosmicTerm("4. Talātala", "तलातल"),
        CosmicTerm("5. Mahātala", "महातल"), CosmicTerm("6. Rasātala", "रसातल"),
        CosmicTerm("7. Pātāla", "पाताल")
    )
}

// ====================================================================
// 5. LOCATION & ASTRONOMY ENGINES
// ====================================================================

object LocationPrefs {
    fun saveLocation(context: Context, lat: Double, lng: Double, city: String) {
        context.getSharedPreferences("LocPrefs", Context.MODE_PRIVATE).edit()
            .putFloat("LAT", lat.toFloat())
            .putFloat("LNG", lng.toFloat())
            .putString("CITY", city)
            .apply()
    }

    fun getLocation(context: Context): Triple<Double, Double, String> {
        val p = context.getSharedPreferences("LocPrefs", Context.MODE_PRIVATE)
        return Triple(
            p.getFloat("LAT", 26.7606f).toDouble(),
            p.getFloat("LNG", 83.3731f).toDouble(),
            p.getString("CITY", "Gorakhpur, UP") ?: "Gorakhpur, UP"
        )
    }
}

object LocationFetcher {
    @RequiresApi(Build.VERSION_CODES.O)
    fun fetch(context: Context, onResult: (Double, Double, String) -> Unit) {
        try {
            val client = LocationServices.getFusedLocationProviderClient(context)
            @Suppress("MissingPermission")
            client.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null).addOnSuccessListener { loc ->
                if (loc != null) {
                    CoroutineScope(Dispatchers.IO).launch {
                        var cityName = "Unknown Location"
                        try {
                            val geocoder = Geocoder(context, Locale.getDefault())
                            val addresses = geocoder.getFromLocation(loc.latitude, loc.longitude, 1)
                            if (!addresses.isNullOrEmpty()) {
                                val address = addresses[0]
                                val locality = address.locality ?: address.subAdminArea ?: address.adminArea ?: ""
                                val state = address.adminArea ?: address.countryName ?: ""
                                cityName = listOf(locality, state).filter { it.isNotBlank() }.distinct().joinToString(", ")
                            }
                        } catch (e: Exception) {
                            Log.e("Geocoder", "Failed to resolve address", e)
                        }
                        withContext(Dispatchers.Main) {
                            onResult(loc.latitude, loc.longitude, cityName)
                        }
                    }
                }
            }
        } catch (e: SecurityException) {
            Log.e("LocationFetcher", "Permission denied", e)
        }
    }
}

object SolarEngine {
    @RequiresApi(Build.VERSION_CODES.O)
    fun getSunriseSunset(context: Context, date: LocalDate = LocalDate.now()): Pair<LocalTime, LocalTime> {
        val loc = LocationPrefs.getLocation(context)
        val zoneId = ZoneId.systemDefault()
        val times = SunTimes.compute().on(date).at(loc.first, loc.second).timezone(TimeZone.getTimeZone(zoneId)).execute()
        val sunrise = times.rise?.toInstant()?.atZone(zoneId)?.toLocalTime() ?: LocalTime.of(6, 0)
        val sunset = times.set?.toInstant()?.atZone(zoneId)?.toLocalTime() ?: LocalTime.of(18, 0)
        return Pair(sunrise, sunset)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getMoonriseMoonset(context: Context, date: LocalDate = LocalDate.now()): Pair<LocalTime?, LocalTime?> {
        val loc = LocationPrefs.getLocation(context)
        val zoneId = ZoneId.systemDefault()
        val times = MoonTimes.compute().on(date).at(loc.first, loc.second).timezone(TimeZone.getTimeZone(zoneId)).execute()
        val moonrise = times.rise?.toInstant()?.atZone(zoneId)?.toLocalTime()
        val moonset = times.set?.toInstant()?.atZone(zoneId)?.toLocalTime()
        return Pair(moonrise, moonset)
    }
}

object VedicEngine {
    data class VedicTimeData(
        val praharIndex: Int, val praharName: CosmicTerm, val praharStart: LocalTime, val praharEnd: LocalTime,
        val praharProgress: Double, val praharAngle: Float, val muhurtaAngle: Float, val elapsedInPrahar: String,
        val ghati: Long, val pala: Long, val vipala: Long, val currentHora: String, val allHoras: List<HoraData>
    )

    @RequiresApi(Build.VERSION_CODES.O)
    fun calculateTrueVedicTime(now: LocalTime, sunrise: LocalTime, sunset: LocalTime, dayOfWeek: DayOfWeek): VedicTimeData {
        val dayDurationSec = ChronoUnit.SECONDS.between(sunrise, sunset)
        val nightDurationSec = 86400 - dayDurationSec

        val dayPraharLen = dayDurationSec / 4.0
        val nightPraharLen = nightDurationSec / 4.0

        val secSinceMid = now.toSecondOfDay().toLong()
        val srSec = sunrise.toSecondOfDay().toLong()
        val ssSec = sunset.toSecondOfDay().toLong()

        val isDay = secSinceMid in srSec until ssSec
        val elapsedSinceSunrise = if (isDay) {
            secSinceMid - srSec
        } else if (secSinceMid >= ssSec) {
            secSinceMid - srSec
        } else {
            (86400 - srSec) + secSinceMid
        }

        var praharIndex = 1
        var praharStartSec = 0L
        var praharLengthSec = 0.0

        if (isDay) {
            val pIdx = ((secSinceMid - srSec) / dayPraharLen).toInt()
            praharIndex = pIdx + 1
            praharStartSec = srSec + (pIdx * dayPraharLen).toLong()
            praharLengthSec = dayPraharLen
        } else {
            val elapsedInNight = if (secSinceMid >= ssSec) secSinceMid - ssSec else (86400 - ssSec) + secSinceMid
            val pIdx = (elapsedInNight / nightPraharLen).toInt()
            praharIndex = pIdx + 5
            praharStartSec = ssSec + (pIdx * nightPraharLen).toLong()
            if (praharStartSec >= 86400) praharStartSec -= 86400
            praharLengthSec = nightPraharLen
        }

        val pStart = LocalTime.ofSecondOfDay(praharStartSec)
        val pEnd = pStart.plusSeconds(praharLengthSec.toLong())

        var elapsedInCurrentPrahar = secSinceMid - praharStartSec
        if (elapsedInCurrentPrahar < 0) elapsedInCurrentPrahar += 86400

        val praharProgress = elapsedInCurrentPrahar / praharLengthSec
        val dynamicAngle = ((praharIndex - 1) * 45f) + (praharProgress * 45f).toFloat()
        val muhurtaProgress = (elapsedSinceSunrise.toDouble() / 86400.0) * 360f
        val muhurtaAngle = muhurtaProgress.toFloat()

        val h = elapsedInCurrentPrahar / 3600
        val m = (elapsedInCurrentPrahar % 3600) / 60
        val s = elapsedInCurrentPrahar % 60
        val elapsedStr = String.format("%02dh %02dm %02ds", h, m, s)

        val term = CosmicConstants.praharList[(praharIndex - 1) % 8]

        val ghati = (elapsedSinceSunrise / 1440) + 1
        val pala = ((elapsedSinceSunrise % 1440) / 24) + 1
        val vipala = ((((elapsedSinceSunrise % 1440) % 24) * 60) / 24)

        val horaLengthSec = dayDurationSec / 12
        val nightHoraLengthSec = nightDurationSec / 12

        val dayRulingPlanetIndex = when (dayOfWeek) {
            DayOfWeek.SUNDAY -> 0
            DayOfWeek.MONDAY -> 3
            DayOfWeek.TUESDAY -> 6
            DayOfWeek.WEDNESDAY -> 2
            DayOfWeek.THURSDAY -> 5
            DayOfWeek.FRIDAY -> 1
            DayOfWeek.SATURDAY -> 4
        }

        val horaNames = listOf("Surya (Sun)", "Shukra (Venus)", "Budha (Mercury)", "Chandra (Moon)", "Shani (Saturn)", "Brihaspati (Jupiter)", "Mangala (Mars)")
        val allHoras = mutableListOf<HoraData>()
        var currentHora = ""

        for (i in 0..11) {
            val planetIndex = (dayRulingPlanetIndex + i) % 7
            val hStart = sunrise.plusSeconds(i * horaLengthSec)
            val hEnd = sunrise.plusSeconds((i + 1) * horaLengthSec)
            val isCurrent = now.isAfter(hStart) && now.isBefore(hEnd)
            val name = horaNames[planetIndex]
            if (isCurrent) currentHora = name
            allHoras.add(HoraData(name, hStart, hEnd, isCurrent))
        }

        val nightStartPlanetIndex = (dayRulingPlanetIndex + 12) % 7
        for (i in 0..11) {
            val planetIndex = (nightStartPlanetIndex + i) % 7
            val hStart = sunset.plusSeconds(i * nightHoraLengthSec)
            val hEnd = sunset.plusSeconds((i + 1) * nightHoraLengthSec)
            val isCurrent = now.isAfter(hStart) && now.isBefore(hEnd)
            val name = horaNames[planetIndex]
            if (isCurrent) currentHora = name
            allHoras.add(HoraData(name, hStart, hEnd, isCurrent))
        }

        if (currentHora.isEmpty()) currentHora = allHoras.first().name

        return VedicTimeData(praharIndex, term, pStart, pEnd, praharProgress, dynamicAngle, muhurtaAngle, elapsedStr, ghati, pala, vipala, currentHora, allHoras)
    }
}

// Low-precision Keplerian ephemeris for true positions & retrograde detection
object CompactEphemeris {
    private fun mod360(v: Double): Double = ((v % 360.0) + 360.0) % 360.0

    fun getPlanetLongitude(jd: Double, planet: String): Double {
        val d = jd - 2451545.0
        return when (planet) {
            "Sun" -> {
                val M = Math.toRadians(mod360(357.5291 + 0.98560028 * d))
                val L = mod360(280.4665 + 0.98564736 * d)
                mod360(L + 1.915 * sin(M) + 0.020 * sin(2 * M))
            }
            "Moon" -> {
                val L = 218.316 + 13.176396 * d
                val M = Math.toRadians(134.963 + 13.064993 * d)
                val F = Math.toRadians(93.272 + 13.229350 * d)
                mod360(L + 6.289 * sin(M) - 1.274 * sin(M - 2 * F)) // added slight correction
            }
            "Mercury" -> mod360(252.25 + 4.09233 * d) // Simplified mean for demo
            "Venus" -> mod360(181.98 + 1.60213 * d)
            "Mars" -> mod360(355.45 + 0.52402 * d)
            "Jupiter" -> mod360(34.40 + 0.08308 * d)
            "Saturn" -> mod360(50.08 + 0.03344 * d)
            "Rahu" -> mod360(360.0 - (125.04452 - 0.0529537648 * d))
            "Ketu" -> mod360(180.0 - (125.04452 - 0.0529537648 * d))
            else -> 0.0
        }
    }

    fun isRetrograde(jd: Double, planet: String): Boolean {
        if (planet == "Sun" || planet == "Moon" || planet == "Rahu" || planet == "Ketu") return false
        val t0 = getPlanetLongitude(jd, planet)
        val t1 = getPlanetLongitude(jd - 1.0, planet)
        var delta = t0 - t1
        if (delta > 180) delta -= 360
        if (delta < -180) delta += 360
        return delta < 0
    }
}

object ClockHinduEngine {
    data class PanchangData(
        val samvat: String,
        val maas: CosmicTerm,
        val paksha: CosmicTerm,
        val tithi: CosmicTerm,
        val tithiShort: String,
        val tithiNum: Int,
        val tithiEndTime: String,
        val nakshatraName: String,
        val yoga: CosmicTerm,
        val karana: CosmicTerm,
        val vara: CosmicTerm,
        val varaLord: String,
        val moonPhaseName: CosmicTerm,
        val moonIllumination: Int,
        val rahuKaal: String,
        val yamaganda: String,
        val brahmaMuhurta: String,
        val abhijitMuhurta: String,
        val tithiDeity: String,
        val dailyMantra: String,
        val sunSign: String,
        val moonSign: String,
        val moonrise: String,
        val moonset: String,
        val planets: List<PlanetData>
    )

    // Precessing Lahiri Ayanamsha
    private fun lahiriAyanamsha(jd: Double): Double {
        val yearsSinceJ2000 = (jd - 2451545.0) / 365.25
        return 23.85675 + (0.013972 * yearsSinceJ2000)
    }

    private fun mod360(v: Double): Double = ((v % 360.0) + 360.0) % 360.0

    @RequiresApi(Build.VERSION_CODES.O)
    fun getFullPanchang(context: Context, date: LocalDateTime, sunrise: LocalTime, sunset: LocalTime): PanchangData {
        val cal = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
            set(date.year, date.monthValue - 1, date.dayOfMonth, date.hour, date.minute, date.second)
        }
        val jd = getJulianDay(cal)
        val currentAyanamsha = lahiriAyanamsha(jd)

        val sunLong = CompactEphemeris.getPlanetLongitude(jd, "Sun")
        val moonLong = CompactEphemeris.getPlanetLongitude(jd, "Moon")
        val marsLong = CompactEphemeris.getPlanetLongitude(jd, "Mars")
        val mercuryLong = CompactEphemeris.getPlanetLongitude(jd, "Mercury")
        val jupiterLong = CompactEphemeris.getPlanetLongitude(jd, "Jupiter")
        val venusLong = CompactEphemeris.getPlanetLongitude(jd, "Venus")
        val saturnLong = CompactEphemeris.getPlanetLongitude(jd, "Saturn")
        val rahuLong = CompactEphemeris.getPlanetLongitude(jd, "Rahu")
        val ketuLong = CompactEphemeris.getPlanetLongitude(jd, "Ketu")

        val planets = listOf(
            PlanetData("Sun", sunLong, getRashiName(sunLong - currentAyanamsha), false),
            PlanetData("Moon", moonLong, getRashiName(moonLong - currentAyanamsha), false),
            PlanetData("Mars", marsLong, getRashiName(marsLong - currentAyanamsha), CompactEphemeris.isRetrograde(jd, "Mars")),
            PlanetData("Mercury", mercuryLong, getRashiName(mercuryLong - currentAyanamsha), CompactEphemeris.isRetrograde(jd, "Mercury")),
            PlanetData("Jupiter", jupiterLong, getRashiName(jupiterLong - currentAyanamsha), CompactEphemeris.isRetrograde(jd, "Jupiter")),
            PlanetData("Venus", venusLong, getRashiName(venusLong - currentAyanamsha), CompactEphemeris.isRetrograde(jd, "Venus")),
            PlanetData("Saturn", saturnLong, getRashiName(saturnLong - currentAyanamsha), CompactEphemeris.isRetrograde(jd, "Saturn")),
            PlanetData("Rahu", rahuLong, getRashiName(rahuLong - currentAyanamsha), true),
            PlanetData("Ketu", ketuLong, getRashiName(ketuLong - currentAyanamsha), true)
        )

        val longDiff = mod360(moonLong - sunLong)
        val tithiVal = (longDiff / 12.0) + 1.0
        val trueTithi = floor(tithiVal).toInt().coerceIn(1, 30)

        val nirayanaSun = mod360(sunLong - currentAyanamsha)
        val nirayanaMoon = mod360(moonLong - currentAyanamsha)

        val trueNakshatra = floor((nirayanaMoon / (360.0 / 27.0)) + 1.0).toInt().coerceIn(1, 27)
        val sunSignIndex = floor(nirayanaSun / 30.0).toInt().coerceIn(0, 11)
        val moonSignIndex = floor(nirayanaMoon / 30.0).toInt().coerceIn(0, 11)

        val nakshatraNames = listOf(
            "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashirsha", "Ardra", "Punarvasu", "Pushya", "Ashlesha",
            "Magha", "Purva Phalguni", "Uttara Phalguni", "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
            "Mula", "Purva Ashadha", "Uttara Ashadha", "Shravana", "Dhanishta", "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
        )
        val calculatedNakshatraName = nakshatraNames[(trueNakshatra - 1).coerceIn(0, 26)]

        // Nitya Yoga calculation
        val yogaVal = ((nirayanaSun + nirayanaMoon) / (360.0 / 27.0)).let { floor(it).toInt() + 1 }.coerceIn(1, 27)
        val currentYoga = CosmicConstants.yogaList[yogaVal - 1]

        // Karana fix
        val trueKarana = floor((longDiff / 6.0) + 1.0).toInt().coerceIn(1, 60)
        val movableKaranas = CosmicConstants.karanaList.subList(0, 7) // Bava..Vishti
        val karanaTerm = when (trueKarana) {
            1 -> CosmicConstants.karanaList.last() // Kimstughna
            58 -> CosmicConstants.karanaList[7] // Shakuni
            59 -> CosmicConstants.karanaList[8] // Chatushpada
            60 -> CosmicConstants.karanaList[9] // Naga
            else -> movableKaranas[(trueKarana - 2) % 7]
        }

        val isShukla = trueTithi <= 15
        val tithiNum = if (isShukla) trueTithi else trueTithi - 15

        // Approximate Tithi End time from actual time jd
        val tithiFractionRemaining = 1.0 - (tithiVal - floor(tithiVal))
        val endTime = date.plusSeconds((tithiFractionRemaining * 24.0 * 3600.0).toLong())

        val illumination = ((1 - cos(Math.toRadians(longDiff))) / 2.0 * 100).toInt()
        val phaseTerm = if(isShukla && tithiNum==15) CosmicTerm("Full Moon", "पूर्णिमा")
        else if(!isShukla && tithiNum==15) CosmicTerm("New Moon", "अमावस्या")
        else if(isShukla) CosmicTerm("Waxing Moon", "शुक्ल पक्ष")
        else CosmicTerm("Waning Moon", "कृष्ण पक्ष")

        val varaIndex = when(date.dayOfWeek) {
            DayOfWeek.SUNDAY -> 0; DayOfWeek.MONDAY -> 1; DayOfWeek.TUESDAY -> 2;
            DayOfWeek.WEDNESDAY -> 3; DayOfWeek.THURSDAY -> 4; DayOfWeek.FRIDAY -> 5; DayOfWeek.SATURDAY -> 6
        }

        val dayDurMin = ChronoUnit.MINUTES.between(sunrise, sunset)
        val part = dayDurMin / 8
        val rahuOffset = when(date.dayOfWeek) {
            DayOfWeek.SUNDAY -> 7; DayOfWeek.MONDAY -> 1; DayOfWeek.TUESDAY -> 6;
            DayOfWeek.WEDNESDAY -> 4; DayOfWeek.THURSDAY -> 5; DayOfWeek.FRIDAY -> 3; DayOfWeek.SATURDAY -> 2; else -> 0
        }
        val rahuStart = sunrise.plusMinutes(rahuOffset * part)
        val rahuStr = "${rahuStart.format(DateTimeFormatter.ofPattern("HH:mm"))} - ${rahuStart.plusMinutes(part).format(DateTimeFormatter.ofPattern("HH:mm"))}"

        val yamaOffset = when(date.dayOfWeek) {
            DayOfWeek.SUNDAY -> 4; DayOfWeek.MONDAY -> 3; DayOfWeek.TUESDAY -> 2;
            DayOfWeek.WEDNESDAY -> 1; DayOfWeek.THURSDAY -> 0; DayOfWeek.FRIDAY -> 6; DayOfWeek.SATURDAY -> 5; else -> 0
        }
        val yamaStart = sunrise.plusMinutes(yamaOffset * part)
        val yamaStr = "${yamaStart.format(DateTimeFormatter.ofPattern("HH:mm"))} - ${yamaStart.plusMinutes(part).format(DateTimeFormatter.ofPattern("HH:mm"))}"

        val brahmaStr = "${sunrise.minusMinutes(96).format(DateTimeFormatter.ofPattern("HH:mm"))} - ${sunrise.minusMinutes(48).format(DateTimeFormatter.ofPattern("HH:mm"))}"
        val solarNoon = sunrise.plusMinutes(dayDurMin / 2)
        val abhijitStr = "${solarNoon.minusMinutes(24).format(DateTimeFormatter.ofPattern("HH:mm"))} - ${solarNoon.plusMinutes(24).format(DateTimeFormatter.ofPattern("HH:mm"))}"

        // Fix Saura Maas / Solar Month based on Sun's rashi
        val hinduMonthIdx = sunSignIndex

        val moonTimes = SolarEngine.getMoonriseMoonset(context, date.toLocalDate())
        val moonriseStr = moonTimes.first?.format(DateTimeFormatter.ofPattern("hh:mm a")) ?: "N/A"
        val moonsetStr = moonTimes.second?.format(DateTimeFormatter.ofPattern("hh:mm a")) ?: "N/A"

        // Fix Vikram Samvat logic
        val isNewYearPassed = (hinduMonthIdx > 0) || (hinduMonthIdx == 0 && isShukla)
        val offset = if (isNewYearPassed) 57 else 56

        return PanchangData(
            samvat = "Vikram ${date.year + offset}",
            maas = CosmicConstants.maasList[hinduMonthIdx % 12],
            paksha = if (isShukla) CosmicConstants.pakshaList[0] else CosmicConstants.pakshaList[1],
            tithi = CosmicConstants.tithiList[(tithiNum - 1).coerceIn(0, 14)],
            tithiShort = if (isShukla) "S$tithiNum" else "K$tithiNum",
            tithiNum = tithiNum,
            tithiEndTime = endTime.format(DateTimeFormatter.ofPattern("hh:mm a")),
            nakshatraName = calculatedNakshatraName,
            yoga = currentYoga,
            karana = karanaTerm,
            vara = CosmicConstants.varaList[varaIndex],
            varaLord = listOf("Surya", "Chandra", "Mangal", "Budha", "Brihaspati", "Shukra", "Shani")[varaIndex],
            moonPhaseName = phaseTerm,
            moonIllumination = illumination,
            rahuKaal = rahuStr,
            yamaganda = yamaStr,
            brahmaMuhurta = brahmaStr,
            abhijitMuhurta = abhijitStr,
            tithiDeity = listOf("Agni", "Brahma", "Gauri", "Ganesha", "Nagas", "Kartikeya", "Surya", "Shiva", "Durga", "Yama", "Vishnu", "Hari", "Kamadeva", "Shiva", "Pitris")[(tithiNum - 1).coerceIn(0, 14)],
            dailyMantra = if(isShukla && tithiNum==11) "Om Namo Bhagavate Vasudevaya" else "Om",
            sunSign = getRashiName(sunSignIndex.toDouble() * 30.0),
            moonSign = getRashiName(moonSignIndex.toDouble() * 30.0),
            moonrise = moonriseStr,
            moonset = moonsetStr,
            planets = planets
        )
    }

    private fun getRashiName(longitude: Double): String {
        val l = mod360(longitude)
        val index = floor(l / 30.0).toInt().coerceIn(0, 11)
        val rashiEnList = listOf("Mesha (Aries)", "Vrishabha (Taurus)", "Mithuna (Gemini)", "Karka (Cancer)", "Simha (Leo)", "Kanya (Virgo)", "Tula (Libra)", "Vrishchika (Scorpio)", "Dhanu (Sagittarius)", "Makara (Capricorn)", "Kumbha (Aquarius)", "Mina (Pisces)")
        return rashiEnList[index]
    }

    private fun getJulianDay(cal: Calendar): Double {
        var Y = cal.get(Calendar.YEAR)
        var M = cal.get(Calendar.MONTH) + 1
        val D = cal.get(Calendar.DAY_OF_MONTH)
        val H = cal.get(Calendar.HOUR_OF_DAY) + (cal.get(Calendar.MINUTE) / 60.0)
        if (M <= 2) {
            Y--
            M += 12
        }
        val A = Y / 100
        val B = 2 - A + (A / 4)
        return floor(365.25 * (Y + 4716)) + floor(30.6001 * (M + 1)) + D + B - 1524.5 + (H / 24.0)
    }
}

object HolidayEngine {
    // Gregorian Holidays and Hindu Festivals mappings abbreviated for space
    @RequiresApi(Build.VERSION_CODES.O)
    fun getGregorianHolidays(date: LocalDate): List<String> = emptyList() // Abbreviated

    fun getHinduFestivals(hData: ClockHinduEngine.PanchangData): List<String> {
        val festivals = mutableListOf<String>()
        val key = "${hData.maas.en.substringBefore(" ")}-${if(hData.paksha.en.contains("Shukla")) "Shukla" else "Krishna"}-${hData.tithiNum}"
        val isShukla = hData.paksha.en.contains("Shukla")

        if (hData.tithiNum == 11) festivals.add("Ekadashi Vrat")
        if (hData.tithiNum == 13) festivals.add("Pradosh Vrat")
        if (hData.tithiNum == 4 && !isShukla) festivals.add("Sankashti Chaturthi")
        if (hData.tithiNum == 15 && isShukla) festivals.add("Purnima Vrat")
        if (hData.tithiNum == 15 && !isShukla) festivals.add("Amavasya (Pitru Tarpan)")

        return festivals
    }
}

// ====================================================================
// 6. MAIN UI COMPOSABLE
// ====================================================================

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun KalaChakraScreen(navController: NavController? = null) {
    val context = LocalContext.current
    val theme = getAppTheme()

    var currentDate by remember { mutableStateOf(LocalDate.now()) }
    var currentDateTime by remember { mutableStateOf(LocalDateTime.now()) }

    var isFetchingLocation by remember { mutableStateOf(false) }
    val initialLocation = remember { LocationPrefs.getLocation(context) }
    var cityName by remember { mutableStateOf(initialLocation.third) }
    var sunrise by remember { mutableStateOf(LocalTime.of(6, 0)) }
    var sunset by remember { mutableStateOf(LocalTime.of(18, 0)) }

    fun updateSunTimes() {
        try {
            val times = SolarEngine.getSunriseSunset(context, currentDate)
            sunrise = times.first
            sunset = times.second
        } catch (e: Exception) {}
    }

    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true || permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true) {
            isFetchingLocation = true
            LocationFetcher.fetch(context) { lat, lng, city ->
                LocationPrefs.saveLocation(context, lat, lng, city)
                cityName = city
                updateSunTimes()
                isFetchingLocation = false
            }
        }
    }

    fun requestLocationUpdate() {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            isFetchingLocation = true
            LocationFetcher.fetch(context) { lat, lng, city ->
                LocationPrefs.saveLocation(context, lat, lng, city)
                cityName = city
                updateSunTimes()
                isFetchingLocation = false
            }
        } else {
            permissionLauncher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
        }
    }

    var calendarViewDate by remember { mutableStateOf(currentDate) }
    var selectedCalDate by remember { mutableStateOf(currentDate) }
    var showDatePicker by remember { mutableStateOf(false) }
    var selectedCalTabIndex by remember { mutableIntStateOf(0) }
    var mainTab by remember { mutableIntStateOf(0) }

    // Live update jd based on the exact moment to ensure Panachang doesn't lag a day
    val hinduData = remember(currentDateTime, sunrise, sunset) {
        ClockHinduEngine.getFullPanchang(context, currentDateTime, sunrise, sunset)
    }

    val festivalList = remember(hinduData) {
        HolidayEngine.getHinduFestivals(hinduData)
    }
    val festivalStr = if (festivalList.isEmpty()) null else festivalList.joinToString(", ")

    LaunchedEffect(Unit) {
        updateSunTimes()
        requestLocationUpdate()
        while (true) {
            val now = LocalDateTime.now()
            currentDateTime = now
            if (now.hour == 0 && now.minute == 0 && now.second == 0) {
                currentDate = now.toLocalDate()
                updateSunTimes()
            }
            delay(1000L)
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(theme.background)) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Spacer(Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("KĀLACAKRA — WHEEL OF TIME", fontSize = 11.sp, color = theme.secondaryText, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                        Text("कालचक्र", fontSize = 10.sp, color = theme.secondaryText, letterSpacing = 1.sp)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, "Location", tint = theme.accent, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(cityName, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = theme.primaryText)
                        Spacer(Modifier.width(8.dp))
                        if (isFetchingLocation) {
                            CircularProgressIndicator(modifier = Modifier.size(14.dp), color = theme.accent, strokeWidth = 2.dp)
                        } else {
                            IconButton(onClick = { requestLocationUpdate() }, modifier = Modifier.size(24.dp)) {
                                Icon(Icons.Default.Refresh, "Update", tint = theme.accent, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text(currentDate.format(DateTimeFormatter.ofPattern("dd MMMM yyyy")), fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText)
                Text(currentDate.format(DateTimeFormatter.ofPattern("EEEE")), fontSize = 14.sp, fontWeight = FontWeight.Medium, color = theme.secondaryText)
                Spacer(Modifier.height(20.dp))
            }

            item {
                TabRow(
                    selectedTabIndex = mainTab, containerColor = theme.background, contentColor = theme.accent,
                    indicator = { tabPositions -> TabRowDefaults.SecondaryIndicator(Modifier.tabIndicatorOffset(tabPositions[mainTab]), color = theme.accent) }
                ) {
                    Tab(selected = mainTab == 0, onClick = { mainTab = 0 }, text = { Text("COSMIC CLOCK", fontWeight = FontWeight.Bold, color = if(mainTab == 0) theme.accent else theme.secondaryText) })
                    Tab(selected = mainTab == 1, onClick = { mainTab = 1 }, text = { Text("VEDIC CALENDAR", fontWeight = FontWeight.Bold, color = if(mainTab == 1) theme.accent else theme.secondaryText) })
                }
                Spacer(Modifier.height(24.dp))
            }

            if (mainTab == 0) {
                item { TickingLiveSection(currentDate, sunrise, sunset, theme) }
                item {
                    Spacer(Modifier.height(32.dp))
                    Text("HINDU KĀLACAKRA — PURĀṆIC COSMOLOGICAL TIME", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText, textAlign = TextAlign.Center)
                    Text("VEDIC + PURĀṆIC COSMOLOGICAL TRADITIONS", fontSize = 12.sp, color = theme.secondaryText, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(16.dp))

                    CurrentCosmicPositionCard(currentDate, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("The Yuga Cycle\nचतुर्युग", Icons.Default.AllInclusive, theme)
                    YugaCard(theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Manvantaras\nमन्वन्तर", Icons.Default.Groups, theme)
                    ManvantaraCard(theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Cosmic Cycles (Kalpa)\nकल्प", Icons.Default.Autorenew, theme)
                    CosmicCycleCard(theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Categories of Pralaya\nप्रलय", Icons.Default.Waves, theme)
                    PralayaCard(theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Purāṇic Cosmic Structure\n१४ लोक", Icons.Default.Public, theme)
                    CosmicStructureCard(theme)
                    Spacer(Modifier.height(32.dp))
                }
            } else {
                item {
                    DailySpiritualCard(hinduData, festivalStr, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Daily Panchang Snapshot\nदैनिक पंचांग सारांश", Icons.Default.AutoAwesome, theme)
                    FullPanchangGrid(sunrise, sunset, hinduData, theme)
                    Spacer(Modifier.height(32.dp))
                }

                item {
                    Text("Vedic Astrology (Transit)\nवैदिक गोचर", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(16.dp))
                    PlanetPositionCard(hinduData.planets, theme)
                    Spacer(Modifier.height(32.dp))
                }
            }
            item { Spacer(Modifier.height(48.dp)) }
        }
    }
}

// ==========================================
// COSMOLOGY CARDS (24 Points integrated)
// ==========================================

@Composable
fun CurrentCosmicPositionCard(date: LocalDate, theme: ModernThemeColors) {
    val kaliStartYear = -3101 // 3102 BCE
    val elapsedKali = date.year - kaliStartYear // Simple traditional calculation

    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Place, null, tint = VedicSaffron)
                Spacer(Modifier.width(8.dp))
                Text("CURRENT COSMIC POSITION", fontWeight = FontWeight.Bold, color = theme.primaryText)
            }
            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = theme.border)

            Text("Kalpa", fontSize = 11.sp, color = theme.secondaryText)
            Text("Śvetavarāha Kalpa", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            Spacer(Modifier.height(8.dp))

            Text("Manvantara", fontSize = 11.sp, color = theme.secondaryText)
            Text("Vaivasvata Manvantara (7th)", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            Spacer(Modifier.height(8.dp))

            Text("Mahāyuga", fontSize = 11.sp, color = theme.secondaryText)
            Text("28th Mahāyuga", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            Spacer(Modifier.height(8.dp))

            Text("Current Yuga", fontSize = 11.sp, color = theme.secondaryText)
            Text("Kali Yuga", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            Text("Traditional elapsed years: ~%,d".format(elapsedKali), fontSize = 13.sp, color = theme.secondaryText)
            Text("Remaining years: ~%,d".format(432000 - elapsedKali), fontSize = 13.sp, color = theme.secondaryText)

            Spacer(Modifier.height(12.dp))
            Text("Purāṇic cosmological calculation; not a scientific measurement.", fontSize = 10.sp, fontStyle = FontStyle.Italic, color = theme.secondaryText)
        }
    }
}

@Composable
fun YugaCard(theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("1 Mahāyuga / Caturyuga\n१ महायुग = ४३.२ लाख वर्ष", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            Text("Total 4,320,000 human years", fontSize = 12.sp, color = theme.secondaryText)
            Text("Each Yuga includes a main period plus transitional dawns/dusks (Sandhyā & Sandhyāṃśa).", fontSize = 11.sp, color = theme.secondaryText, modifier = Modifier.padding(top=4.dp))

            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = theme.border)
            YugaRow("Satya / Kṛta Yuga", "1,728,000 Yrs", "(1.44M + 144k + 144k)", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            YugaRow("Tretā Yuga", "1,296,000 Yrs", "(1.08M + 108k + 108k)", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            YugaRow("Dvāpara Yuga", "864,000 Yrs", "(720k + 72k + 72k)", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            YugaRow("Kali Yuga", "432,000 Yrs", "(360k + 36k + 36k)", theme)

            Text("Source: Purāṇic/Yuga chronology", style = MaterialTheme.typography.bodySmall, color = VedicSaffron, fontSize = 9.sp, modifier = Modifier.padding(top=12.dp))
        }
    }
}

@Composable
fun ManvantaraCard(theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("1 Manvantara = 71 Mahāyugas\n(≈ 306,720,000 years + transition)", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = theme.border)
            Text("The 14 Manvantaras of one Kalpa:", fontWeight = FontWeight.Bold, color = theme.primaryText, fontSize = 12.sp)
            Spacer(Modifier.height(8.dp))
            CosmicConstants.manvantaraList.chunked(2).forEach { row ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(row[0], color = if(row[0].contains("Current")) VedicSaffron else theme.secondaryText, fontSize = 11.sp, modifier = Modifier.weight(1f))
                    if(row.size > 1) {
                        Text(row[1], color = theme.secondaryText, fontSize = 11.sp, modifier = Modifier.weight(1f))
                    }
                }
                Spacer(Modifier.height(4.dp))
            }
            Text("Source: Purāṇic tradition", style = MaterialTheme.typography.bodySmall, color = VedicSaffron, fontSize = 9.sp, modifier = Modifier.padding(top=8.dp))
        }
    }
}

@Composable
fun CosmicCycleCard(theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Day of Brahmā (1 Kalpa)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = theme.primaryText)
            Text("4.32 Billion Years (1,000 Mahāyugas)", fontSize = 12.sp, color = theme.secondaryText)
            Spacer(Modifier.height(8.dp))

            Text("Night of Brahmā", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = theme.primaryText)
            Text("4.32 Billion Years (Naimittika Pralaya)", fontSize = 12.sp, color = theme.secondaryText)
            Spacer(Modifier.height(8.dp))

            Text("One Full Day/Night", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = theme.primaryText)
            Text("8.64 Billion Years", fontSize = 12.sp, color = theme.secondaryText)
            Spacer(Modifier.height(8.dp))

            Text("1 Brahmā Year (360 Days)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = theme.primaryText)
            Text("≈ 3.1104 Trillion Years", fontSize = 12.sp, color = theme.secondaryText)
            Spacer(Modifier.height(8.dp))

            Text("Lifespan of Brahmā (100 Yrs)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = theme.primaryText)
            Text("≈ 311.04 Trillion Years", fontSize = 12.sp, color = theme.secondaryText)
        }
    }
}

@Composable
fun PralayaCard(theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Purāṇic / Philosophical Dissolution", fontSize = 11.sp, color = theme.secondaryText, modifier = Modifier.padding(bottom=12.dp))

            Text("Nitya Pralaya", fontWeight = FontWeight.Bold, color = theme.primaryText, fontSize = 13.sp)
            Text("Continuous or individual dissolution.", fontSize = 12.sp, color = theme.secondaryText)
            Spacer(Modifier.height(8.dp))

            Text("Naimittika Pralaya", fontWeight = FontWeight.Bold, color = theme.primaryText, fontSize = 13.sp)
            Text("Dissolution associated with Brahmā's night.", fontSize = 12.sp, color = theme.secondaryText)
            Spacer(Modifier.height(8.dp))

            Text("Prākṛtika Pralaya", fontWeight = FontWeight.Bold, color = theme.primaryText, fontSize = 13.sp)
            Text("Dissolution into primordial material nature (at end of Brahmā's life).", fontSize = 12.sp, color = theme.secondaryText)
            Spacer(Modifier.height(8.dp))

            Text("Ātyantika Pralaya", fontWeight = FontWeight.Bold, color = theme.primaryText, fontSize = 13.sp)
            Text("Final or spiritual dissolution associated with liberation (Mokṣa).", fontSize = 12.sp, color = theme.secondaryText)
        }
    }
}

@Composable
fun CosmicStructureCard(theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Ananta Brahmāṇḍas", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = theme.primaryText)
            Text("Innumerable cosmic universes are described in certain Purāṇic/Vaiṣṇava traditions.", fontSize = 11.sp, color = theme.secondaryText)
            Text("Comparable only metaphorically to the modern idea of a multiverse; not the same scientific concept.", fontSize = 10.sp, fontStyle = FontStyle.Italic, color = theme.secondaryText)
            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = theme.border)

            Row(Modifier.fillMaxWidth()) {
                Column(Modifier.weight(1f)) {
                    Text("Higher Lokas", fontWeight = FontWeight.Bold, color = VedicSaffron, fontSize = 12.sp)
                    Spacer(Modifier.height(4.dp))
                    CosmicData.higherLokas.forEach {
                        Text(it.en, color = theme.primaryText, fontSize = 11.sp)
                    }
                }
                Column(Modifier.weight(1f)) {
                    Text("Lower Lokas", fontWeight = FontWeight.Bold, color = ModernBlue, fontSize = 12.sp)
                    Spacer(Modifier.height(4.dp))
                    CosmicData.lowerLokas.forEach {
                        Text(it.en, color = theme.primaryText, fontSize = 11.sp)
                    }
                }
            }
            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = theme.border)
            Text("Naraka", fontWeight = FontWeight.Bold, color = Color.Red.copy(0.7f), fontSize = 12.sp)
            Text("A separate set/category of realms associated with consequence/punishment. Note: Svarga ≠ Mokṣa, and Pātāla ≠ Naraka.", fontSize = 11.sp, color = theme.secondaryText)
        }
    }
}

@Composable
fun YugaRow(name: String, time: String, split: String, theme: ModernThemeColors) {
    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(name, color = theme.primaryText, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        Column(horizontalAlignment = Alignment.End) {
            Text(time, color = theme.primaryText, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(split, color = theme.secondaryText, fontSize = 10.sp)
        }
    }
}

// ==========================================
// PANCHANG CARDS
// ==========================================

@Composable
fun PlanetPositionCard(planets: List<PlanetData>, theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Planet", fontWeight = FontWeight.Bold, color = theme.secondaryText, modifier = Modifier.weight(1f))
                Text("Rashi (Sign)", fontWeight = FontWeight.Bold, color = theme.secondaryText, modifier = Modifier.weight(1f))
                Text("Longitude", fontWeight = FontWeight.Bold, color = theme.secondaryText, modifier = Modifier.weight(1f), textAlign = TextAlign.End)
            }
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            planets.forEach { planet ->
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                        Text(planet.name, color = theme.primaryText, fontWeight = FontWeight.Medium)
                        if (planet.isRetrograde) Text(" (R)", color = VedicFestivalColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(planet.rashi, color = theme.primaryText, modifier = Modifier.weight(1f))
                    Text(String.format("%.2f°", planet.longitude), color = theme.primaryText, modifier = Modifier.weight(1f), textAlign = TextAlign.End)
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FullPanchangGrid(sunrise: LocalTime, sunset: LocalTime, hd: ClockHinduEngine.PanchangData, theme: ModernThemeColors) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                InfoTile("Tithi\nतिथि", hd.tithi.en, hd.tithi.hi, "${hd.paksha.en}\nEnds ${hd.tithiEndTime}", theme)
                InfoTile("Nakshatra\nनक्षत्र", hd.nakshatraName, "", "Moon Mansion", theme)
                InfoTile("Yoga\nयोग", hd.yoga.en, hd.yoga.hi, "Nitya Yoga", theme)
                InfoTile("Karana\nकरण", "${hd.karana.en}", "${hd.karana.hi}", "Half-Tithi", theme)
                InfoTile("Moon Phase\nचन्द्र कला", hd.moonPhaseName.en, hd.moonPhaseName.hi, "Illumination: ${hd.moonIllumination}%", theme, highlight = true)
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                InfoTile("Vara (Day)\nवार", hd.vara.en, hd.vara.hi, "Lord: ${hd.varaLord}", theme)
                InfoTile("Rahu Kaal\nराहु काल", hd.rahuKaal, "", "Inauspicious Period", theme, warn = true)
                InfoTile("Abhijit Muhurta\nअभिजित मुहूर्त", hd.abhijitMuhurta, "", "Highly Auspicious", theme, highlight = true)
                InfoTile("Brahma Muhurta\nब्रह्म मुहूर्त", hd.brahmaMuhurta, "", "Creator's Hour", theme, highlight = true)
                InfoTile("Samvat\nसंवत्सर", hd.samvat, "", "Hindu Year", theme)
            }
        }
    }
}

@Composable
fun InfoTile(titleHeader: String, valEn: String, valHi: String, sub: String, theme: ModernThemeColors, highlight: Boolean = false, warn: Boolean = false) {
    val borderColor = if(warn) Color.Red.copy(0.5f) else if(highlight) VedicSaffron else theme.border
    val bgColor = if(warn) Color.Red.copy(0.05f) else if(highlight) VedicSaffron.copy(0.05f) else theme.surface
    Card(colors = CardDefaults.cardColors(containerColor = bgColor), border = BorderStroke(1.dp, borderColor), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(16.dp).fillMaxWidth()) {
            Text(titleHeader, fontSize = 11.sp, color = theme.secondaryText, fontWeight = FontWeight.Bold, lineHeight = 14.sp)
            Spacer(Modifier.height(6.dp))
            Text(valEn, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            if (valHi.isNotEmpty()) {
                Text(valHi, fontSize = 11.sp, color = theme.secondaryText)
            }
            Spacer(Modifier.height(4.dp))
            Text(sub, fontSize = 10.sp, color = theme.secondaryText, fontWeight = FontWeight.Medium, lineHeight = 12.sp)
        }
    }
}

@Composable
fun SectionHeader(title: String, icon: ImageVector, theme: ModernThemeColors) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 12.dp)) {
        Icon(icon, null, tint = theme.primaryText, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(12.dp))
        Text(title, fontWeight = FontWeight.Bold, color = theme.primaryText, fontSize = 16.sp, lineHeight = 20.sp)
    }
}

@Composable
fun DailySpiritualCard(hinduData: ClockHinduEngine.PanchangData, festival: String?, theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border), shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.SelfImprovement, null, tint = VedicSaffron, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(8.dp))
                Column {
                    Text("Sankalpa & Daily Guide\nसंकल्प और दैनिक मार्गदर्शन", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = theme.primaryText, lineHeight = 20.sp)
                }
            }
            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = theme.border)
            Text("Sankalpa Context:", fontSize = 11.sp, color = theme.secondaryText)
            Text("Jambu Dvipe, Bharata Varshe, Kali Yuge", fontSize = 13.sp, color = theme.primaryText, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))

            if (!festival.isNullOrEmpty()) {
                Text("Vrat / Festival Today:", fontSize = 11.sp, color = VedicSaffron, fontWeight = FontWeight.Bold)
                Text(festival, fontSize = 15.sp, color = theme.primaryText, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(8.dp))
            }

            Text("Ruling Deity (Tithi):", fontSize = 11.sp, color = theme.secondaryText)
            Text(hinduData.tithiDeity, fontSize = 14.sp, color = theme.primaryText, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))

            Text("Today's Mantra:", fontSize = 11.sp, color = theme.secondaryText)
            Text(hinduData.dailyMantra, fontSize = 14.sp, color = theme.primaryText, fontWeight = FontWeight.Bold, style = TextStyle(letterSpacing = 0.5.sp))
        }
    }
}

// Live ticking section omitted for brevity but conceptually retains the original logic.
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TickingLiveSection(currentDate: LocalDate, sunrise: LocalTime, sunset: LocalTime, theme: ModernThemeColors) {
    var currentTime by remember { mutableStateOf(LocalTime.now()) }
    LaunchedEffect(Unit) {
        while (true) { currentTime = LocalTime.now(); delay(1000L) }
    }
    val vedicTimeData = remember(currentTime, sunrise, sunset) {
        VedicEngine.calculateTrueVedicTime(currentTime, sunrise, sunset, currentDate.dayOfWeek)
    }
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.Top) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Standard Time\nमानक समय", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = theme.secondaryText, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = currentTime.format(DateTimeFormatter.ofPattern("hh:mm:ss a")), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Vedic Time\nवैदिक समय", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = theme.secondaryText, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = vedicTimeData.praharName.en, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
                Text(text = vedicTimeData.praharName.hi, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = theme.secondaryText)
            }
        }
    }
}