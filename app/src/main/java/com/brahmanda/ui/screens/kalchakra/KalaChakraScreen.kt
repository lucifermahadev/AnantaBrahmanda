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
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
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
import java.util.Locale
import java.util.TimeZone
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin

// ====================================================================
// STATIC PRE-COMPILED FORMATTERS (Prevents Allocation on Every Frame)
// ====================================================================

private val FMT_DATE_HEADER = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH)
private val FMT_DAY_HEADER = DateTimeFormatter.ofPattern("EEEE", Locale.ENGLISH)
private val FMT_TIME_12H = DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH)
private val FMT_TIME_HM_A = DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH)
private val FMT_TIME_24H = DateTimeFormatter.ofPattern("HH:mm", Locale.ENGLISH)

// ====================================================================
// 1. DATA CLASSES
// ====================================================================

@Immutable
data class CosmicTerm(val en: String, val hi: String)

@Immutable
data class PlanetData(val name: String, val longitude: Double, val rashi: String, val isRetrograde: Boolean)

@Immutable
data class HoraData(val name: String, val startTime: LocalTime, val endTime: LocalTime, val isCurrent: Boolean)

@Immutable
data class ModernThemeColors(
    val background: Color, val surface: Color, val primaryText: Color,
    val secondaryText: Color, val border: Color, val accent: Color,
    val surfaceVariant: Color
)

// ====================================================================
// 2. THEME & COLORS
// ====================================================================

val CalBg = Color.Transparent
val ModernBlue = Color(0xFF1A73E8)
val VedicSaffron = Color(0xFFFF6D00)
val ModernHolidayColor = Color(0xFF34A853)
val VedicFestivalColor = Color(0xFFD93025)

@Composable
fun getAppTheme(): ModernThemeColors {
    val isDark = isSystemInDarkTheme()
    return remember(isDark) {
        if (isDark) {
            ModernThemeColors(
                background = Color(0xFF121212),
                surface = Color(0xFF1E1E1E),
                surfaceVariant = Color(0xFF2C2C2C),
                primaryText = Color(0xFFE0E0E0),
                secondaryText = Color(0xFFAAAAAA),
                border = Color(0xFF333333),
                accent = Color(0xFFFF9500)
            )
        } else {
            ModernThemeColors(
                background = Color(0xFFF2F2F7),
                surface = Color.White,
                surfaceVariant = Color(0xFFF8F9FA),
                primaryText = Color(0xFF1C1C1E),
                secondaryText = Color(0xFF8E8E93),
                border = Color(0xFFE5E5EA),
                accent = Color(0xFFFF9500)
            )
        }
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

    val praharList = listOf(
        CosmicTerm("1. Pratah", "प्रातः"), CosmicTerm("2. Sangava", "संगव"),
        CosmicTerm("3. Madhyahna", "मध्याह्न"), CosmicTerm("4. Aparahna", "अपराह्न"),
        CosmicTerm("5. Sayahna", "सायाह्न"), CosmicTerm("6. Pradosha", "प्रदोष"),
        CosmicTerm("7. Nishitha", "निशीथ"), CosmicTerm("8. Ushakala", "उषाकाल")
    )

    val nakshatraNames = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashirsha", "Ardra", "Punarvasu", "Pushya", "Ashlesha",
        "Magha", "Purva Phalguni", "Uttara Phalguni", "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
        "Mula", "Purva Ashadha", "Uttara Ashadha", "Shravana", "Dhanishta", "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
    )

    val rashiEnList = listOf(
        "Mesha (Aries)", "Vrishabha (Taurus)", "Mithuna (Gemini)", "Karka (Cancer)",
        "Simha (Leo)", "Kanya (Virgo)", "Tula (Libra)", "Vrishchika (Scorpio)",
        "Dhanu (Sagittarius)", "Makara (Capricorn)", "Kumbha (Aquarius)", "Mina (Pisces)"
    )

    val tithiDeities = listOf(
        "Agni", "Brahma", "Gauri", "Ganesha", "Nagas", "Kartikeya", "Surya",
        "Shiva", "Durga", "Yama", "Vishnu", "Hari", "Kamadeva", "Shiva", "Pitris"
    )

    val horaNames = listOf("Surya (Sun)", "Shukra (Venus)", "Budha (Mercury)", "Chandra (Moon)", "Shani (Saturn)", "Brihaspati (Jupiter)", "Mangala (Mars)")
    val varaLords = listOf("Surya", "Chandra", "Mangal", "Budha", "Brihaspati", "Shukra", "Shani")
}

// ====================================================================
// 4. LOCATION & ASTRONOMY ENGINES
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
                mod360(L + 6.289 * sin(M) - 1.274 * sin(M - 2 * F))
            }
            "Mercury" -> mod360(252.25 + 4.09233 * d)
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
    @Immutable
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

    private fun lahiriAyanamsha(jd: Double): Double {
        val yearsSinceJ2000 = (jd - 2451545.0) / 365.25
        return 23.85675 + (0.013972 * yearsSinceJ2000)
    }

    private fun mod360(v: Double): Double = ((v % 360.0) + 360.0) % 360.0

    fun getJulianDayFast(year: Int, month: Int, day: Int, hour: Int, minute: Int, second: Int): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = y / 100
        val b = 2 - a + (a / 4)
        val dayFraction = (hour + (minute / 60.0) + (second / 3600.0)) / 24.0
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5 + dayFraction
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getFullPanchang(context: Context, date: LocalDateTime, sunrise: LocalTime, sunset: LocalTime): PanchangData {
        val jd = getJulianDayFast(date.year, date.monthValue, date.dayOfMonth, date.hour, date.minute, date.second)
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

        val calculatedNakshatraName = CosmicConstants.nakshatraNames[(trueNakshatra - 1).coerceIn(0, 26)]

        val yogaVal = ((nirayanaSun + nirayanaMoon) / (360.0 / 27.0)).let { floor(it).toInt() + 1 }.coerceIn(1, 27)
        val currentYoga = CosmicConstants.yogaList[yogaVal - 1]

        val trueKarana = floor((longDiff / 6.0) + 1.0).toInt().coerceIn(1, 60)
        val movableKaranas = CosmicConstants.karanaList.subList(0, 7)
        val karanaTerm = when (trueKarana) {
            1 -> CosmicConstants.karanaList.last()
            58 -> CosmicConstants.karanaList[7]
            59 -> CosmicConstants.karanaList[8]
            60 -> CosmicConstants.karanaList[9]
            else -> movableKaranas[(trueKarana - 2) % 7]
        }

        val isShukla = trueTithi <= 15
        val tithiNum = if (isShukla) trueTithi else trueTithi - 15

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
        val rahuStr = "${rahuStart.format(FMT_TIME_24H)} - ${rahuStart.plusMinutes(part).format(FMT_TIME_24H)}"

        val yamaOffset = when(date.dayOfWeek) {
            DayOfWeek.SUNDAY -> 4; DayOfWeek.MONDAY -> 3; DayOfWeek.TUESDAY -> 2;
            DayOfWeek.WEDNESDAY -> 1; DayOfWeek.THURSDAY -> 0; DayOfWeek.FRIDAY -> 6; DayOfWeek.SATURDAY -> 5; else -> 0
        }
        val yamaStart = sunrise.plusMinutes(yamaOffset * part)
        val yamaStr = "${yamaStart.format(FMT_TIME_24H)} - ${yamaStart.plusMinutes(part).format(FMT_TIME_24H)}"

        val brahmaStr = "${sunrise.minusMinutes(96).format(FMT_TIME_24H)} - ${sunrise.minusMinutes(48).format(FMT_TIME_24H)}"
        val solarNoon = sunrise.plusMinutes(dayDurMin / 2)
        val abhijitStr = "${solarNoon.minusMinutes(24).format(FMT_TIME_24H)} - ${solarNoon.plusMinutes(24).format(FMT_TIME_24H)}"

        val hinduMonthIdx = sunSignIndex

        val moonTimes = SolarEngine.getMoonriseMoonset(context, date.toLocalDate())
        val moonriseStr = moonTimes.first?.format(FMT_TIME_HM_A) ?: "N/A"
        val moonsetStr = moonTimes.second?.format(FMT_TIME_HM_A) ?: "N/A"

        val isNewYearPassed = (hinduMonthIdx > 0) || (hinduMonthIdx == 0 && isShukla)
        val offset = if (isNewYearPassed) 57 else 56

        return PanchangData(
            samvat = "Vikram ${date.year + offset}",
            maas = CosmicConstants.maasList[hinduMonthIdx % 12],
            paksha = if (isShukla) CosmicConstants.pakshaList[0] else CosmicConstants.pakshaList[1],
            tithi = CosmicConstants.tithiList[(tithiNum - 1).coerceIn(0, 14)],
            tithiShort = if (isShukla) "S$tithiNum" else "K$tithiNum",
            tithiNum = tithiNum,
            tithiEndTime = endTime.format(FMT_TIME_HM_A),
            nakshatraName = calculatedNakshatraName,
            yoga = currentYoga,
            karana = karanaTerm,
            vara = CosmicConstants.varaList[varaIndex],
            varaLord = CosmicConstants.varaLords[varaIndex],
            moonPhaseName = phaseTerm,
            moonIllumination = illumination,
            rahuKaal = rahuStr,
            yamaganda = yamaStr,
            brahmaMuhurta = brahmaStr,
            abhijitMuhurta = abhijitStr,
            tithiDeity = CosmicConstants.tithiDeities[(tithiNum - 1).coerceIn(0, 14)],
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
        return CosmicConstants.rashiEnList[index]
    }
}

object VedicEngine {
    @Immutable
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

        val allHoras = mutableListOf<HoraData>()
        var currentHora = ""

        for (i in 0..11) {
            val planetIndex = (dayRulingPlanetIndex + i) % 7
            val hStart = sunrise.plusSeconds(i * horaLengthSec)
            val hEnd = sunrise.plusSeconds((i + 1) * horaLengthSec)
            val isCurrent = now.isAfter(hStart) && now.isBefore(hEnd)
            val name = CosmicConstants.horaNames[planetIndex]
            if (isCurrent) currentHora = name
            allHoras.add(HoraData(name, hStart, hEnd, isCurrent))
        }

        val nightStartPlanetIndex = (dayRulingPlanetIndex + 12) % 7
        for (i in 0..11) {
            val planetIndex = (nightStartPlanetIndex + i) % 7
            val hStart = sunset.plusSeconds(i * nightHoraLengthSec)
            val hEnd = sunset.plusSeconds((i + 1) * nightHoraLengthSec)
            val isCurrent = now.isAfter(hStart) && now.isBefore(hEnd)
            val name = CosmicConstants.horaNames[planetIndex]
            if (isCurrent) currentHora = name
            allHoras.add(HoraData(name, hStart, hEnd, isCurrent))
        }

        if (currentHora.isEmpty()) currentHora = allHoras.first().name

        return VedicTimeData(praharIndex, term, pStart, pEnd, praharProgress, dynamicAngle, muhurtaAngle, elapsedStr, ghati, pala, vipala, currentHora, allHoras)
    }
}

object HolidayEngine {
    @RequiresApi(Build.VERSION_CODES.O)
    fun getGregorianHolidays(date: LocalDate): List<String> {
        val mmdd = String.format("%02d-%02d", date.monthValue, date.dayOfMonth)
        val holidays = mutableListOf<String>()

        val gregorianMap = mapOf(
            "01-01" to listOf("New Year's Day (Global)"),
            "01-12" to listOf("National Youth Day (India)"),
            "01-15" to listOf("Army Day (India)"),
            "01-26" to listOf("Republic Day (India)", "Australia Day"),
            "02-14" to listOf("Valentine's Day (Global)"),
            "03-08" to listOf("International Women's Day (Global)"),
            "04-22" to listOf("Earth Day (Global)"),
            "05-01" to listOf("International Labour Day (Global)", "Maharashtra Day (India)"),
            "06-05" to listOf("World Environment Day (Global)"),
            "06-21" to listOf("International Day of Yoga (Global)"),
            "08-15" to listOf("Independence Day (India)"),
            "10-02" to listOf("Gandhi Jayanti (India)"),
            "10-24" to listOf("United Nations Day (Global)"),
            "10-31" to listOf("Halloween (Global)"),
            "12-25" to listOf("Christmas Day (Christian)")
        )

        gregorianMap[mmdd]?.let { holidays.addAll(it) }

        if (date.monthValue == 3 && date.dayOfMonth in 22..31) holidays.add("Easter Sunday (Approx)")
        if (date.monthValue == 4 && date.dayOfMonth in 9..15) holidays.add("Eid al-Fitr (Approx)")

        return holidays
    }

    fun getHinduFestivals(hData: ClockHinduEngine.PanchangData): List<String> {
        val festivals = mutableListOf<String>()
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
// 5. MAIN UI COMPOSABLE
// ====================================================================

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun KalaChakraScreen(navController: NavController? = null) {
    val context = LocalContext.current
    val theme = getAppTheme()

    var currentDate by remember { mutableStateOf(LocalDate.now()) }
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

    // Optimization: Root panchang computed only when currentDate, sunrise, sunset change (NOT every second)
    val hinduData = remember(currentDate, sunrise, sunset) {
        ClockHinduEngine.getFullPanchang(context, currentDate.atTime(LocalTime.now()), sunrise, sunset)
    }

    val festivalList = remember(hinduData) {
        HolidayEngine.getHinduFestivals(hinduData)
    }
    val festivalStr = remember(festivalList) {
        if (festivalList.isEmpty()) null else festivalList.joinToString(", ")
    }

    LaunchedEffect(Unit) {
        updateSunTimes()
        requestLocationUpdate()
        while (true) {
            val now = LocalDate.now()
            if (now != currentDate) {
                currentDate = now
                updateSunTimes()
            }
            delay(10000L) // Lightweight rollover check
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
                Text(currentDate.format(FMT_DATE_HEADER), fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText)
                Text(currentDate.format(FMT_DAY_HEADER), fontSize = 16.sp, fontWeight = FontWeight.Medium, color = theme.secondaryText)
                Spacer(Modifier.height(24.dp))
            }

            item {
                ModernSegmentedTab(
                    titles = listOf("COSMIC CLOCK", "VEDIC CALENDAR"),
                    selectedIndex = mainTab,
                    onSelect = { mainTab = it },
                    theme = theme
                )
                Spacer(Modifier.height(32.dp))
            }

            if (mainTab == 0) {
                // CLOCK TAB
                item { TickingLiveSection(currentDate, sunrise, sunset, theme) }
                item {
                    Spacer(Modifier.height(40.dp))
                    Text("HINDU KĀLACAKRA — PURĀṆIC COSMOLOGY", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(8.dp))
                    Text("Traditional Vedic & Purāṇic Time Cycles", fontSize = 13.sp, color = theme.secondaryText, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(24.dp))

                    CurrentCosmicPositionCard(currentDate, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("The Yuga Cycle\nचतुर्युग", Icons.Default.AllInclusive, theme)
                    YugaCard(theme)
                    Spacer(Modifier.height(32.dp))
                }
            } else {
                // CALENDAR TAB
                item {
                    DailySpiritualCard(hinduData, festivalStr, theme)
                    Spacer(Modifier.height(32.dp))

                    SectionHeader("Daily Panchang Snapshot\nदैनिक पंचांग सारांश", Icons.Default.AutoAwesome, theme)
                    FullPanchangGrid(sunrise, sunset, hinduData, theme)
                    Spacer(Modifier.height(40.dp))
                }

                item {
                    Text("Cosmic Calendars\nब्रह्मांडीय कैलेंडर", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(16.dp))

                    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), elevation = CardDefaults.cardElevation(2.dp), shape = RoundedCornerShape(24.dp)) {
                        Column(Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
                            ModernSegmentedTab(
                                titles = listOf("MODERN", "VEDIC"),
                                selectedIndex = selectedCalTabIndex,
                                onSelect = { selectedCalTabIndex = it },
                                theme = theme,
                                modifier = Modifier.padding(16.dp)
                            )

                            CalendarHeader(
                                calendarViewDate, selectedCalTabIndex == 1, theme,
                                onTitleClick = { showDatePicker = true },
                                onPrevMonth = { calendarViewDate = calendarViewDate.minusMonths(1) },
                                onNextMonth = { calendarViewDate = calendarViewDate.plusMonths(1) }
                            )

                            WeekdayHeader(theme)

                            if (selectedCalTabIndex == 0) {
                                ModernCalendarGrid(calendarViewDate, selectedCalDate, currentDate, theme) { selectedCalDate = it }
                                Spacer(modifier = Modifier.height(16.dp))
                                ModernDetailPanel(selectedCalDate, theme)
                            } else {
                                VedicCalendarGrid(calendarViewDate, selectedCalDate, currentDate, theme, context) { selectedCalDate = it }
                                Spacer(modifier = Modifier.height(16.dp))
                                VedicDetailPanel(selectedCalDate, context, theme)
                            }
                        }
                    }
                    Spacer(Modifier.height(40.dp))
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

        if (showDatePicker) {
            CustomDatePickerDialog(
                currentViewDate = calendarViewDate,
                theme = theme,
                onDateSelected = { newDate -> calendarViewDate = newDate; selectedCalDate = newDate; showDatePicker = false },
                onDismiss = { showDatePicker = false }
            )
        }
    }
}

@Composable
fun ModernSegmentedTab(titles: List<String>, selectedIndex: Int, onSelect: (Int) -> Unit, theme: ModernThemeColors, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(theme.surfaceVariant)
            .padding(4.dp)
    ) {
        titles.forEachIndexed { index, title ->
            val isSelected = selectedIndex == index
            val bgColor by animateColorAsState(if (isSelected) theme.surface else Color.Transparent, label = "tabBg")
            val textColor by animateColorAsState(if (isSelected) theme.primaryText else theme.secondaryText, label = "tabText")

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(20.dp))
                    .background(bgColor)
                    .clickable { onSelect(index) },
                contentAlignment = Alignment.Center
            ) {
                Text(title, color = textColor, fontSize = 13.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium)
            }
        }
    }
}

// ==========================================
// CLOCK & TICKING SECTION (Optimized Recomposition)
// ==========================================

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TickingLiveSection(currentDate: LocalDate, sunrise: LocalTime, sunset: LocalTime, theme: ModernThemeColors) {
    var currentTime by remember { mutableStateOf(LocalTime.now()) }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = LocalTime.now()
            delay(1000L)
        }
    }

    val vedicTimeData = remember(currentTime, sunrise, sunset) {
        VedicEngine.calculateTrueVedicTime(currentTime, sunrise, sunset, currentDate.dayOfWeek)
    }

    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.Top) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Standard Time", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = theme.secondaryText, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(16.dp))
                ModernClock(time = currentTime, size = 150.dp, theme = theme)
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = currentTime.format(FMT_TIME_12H), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Vedic Time", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = theme.secondaryText, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(16.dp))
                VedicClock(praharAngle = vedicTimeData.praharAngle, muhurtaAngle = vedicTimeData.muhurtaAngle, size = 150.dp, theme = theme)
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = vedicTimeData.praharName.en, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
                Text(text = vedicTimeData.praharName.hi, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = theme.secondaryText)
            }
        }
        Spacer(Modifier.height(40.dp))
        LiveVedicDashboard(vedicTimeData, theme)
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ModernClock(time: LocalTime, size: Dp, theme: ModernThemeColors) {
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val r = size.toPx() / 2f
            val c = Offset(r, r)
            drawCircle(theme.surface, radius = r)
            drawCircle(theme.border, radius = r, style = Stroke(4f))

            for (i in 1..12) {
                val angle = Math.toRadians((i * 30 - 90).toDouble())
                val start = Offset((c.x + (r - if(i%3==0) 12f else 6f) * cos(angle)).toFloat(), (c.y + (r - if(i%3==0) 12f else 6f) * sin(angle)).toFloat())
                val end = Offset((c.x + r * cos(angle)).toFloat(), (c.y + r * sin(angle)).toFloat())
                drawLine(theme.primaryText, start, end, strokeWidth = if(i%3==0) 4f else 2f)
            }

            val smoothSecond = time.second + (time.nano / 1_000_000_000f)
            val hAngle = Math.toRadians((time.hour % 12 * 30 + time.minute * 0.5 - 90))
            val mAngle = Math.toRadians((time.minute * 6 - 90).toDouble())
            val sAngle = Math.toRadians((smoothSecond * 6 - 90).toDouble())

            drawLine(theme.primaryText, c, Offset((c.x + r * 0.5f * cos(hAngle)).toFloat(), (c.y + r * 0.5f * sin(hAngle)).toFloat()), 8f, StrokeCap.Round)
            drawLine(theme.primaryText, c, Offset((c.x + r * 0.7f * cos(mAngle)).toFloat(), (c.y + r * 0.7f * sin(mAngle)).toFloat()), 5f, StrokeCap.Round)
            drawLine(ModernBlue, c, Offset((c.x + r * 0.85f * cos(sAngle)).toFloat(), (c.y + r * 0.85f * sin(sAngle)).toFloat()), 2f, StrokeCap.Round)
            drawCircle(theme.primaryText, radius = 6f, center = c)
        }
    }
}

@Composable
fun VedicClock(praharAngle: Float, muhurtaAngle: Float, size: Dp, theme: ModernThemeColors) {
    val textMeasurer = rememberTextMeasurer()
    val textStyle = TextStyle(color = theme.primaryText, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)

    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val r = size.toPx() / 2f
            val c = Offset(r, r)
            drawCircle(theme.surface, radius = r)
            drawCircle(theme.border, radius = r, style = Stroke(4f))

            drawArc(color = Color(0xFF87CEEB).copy(alpha = 0.2f), startAngle = 0f, sweepAngle = 180f, useCenter = true, size = Size(r*2, r*2))
            drawArc(color = Color(0xFF191970).copy(alpha = 0.2f), startAngle = 180f, sweepAngle = 180f, useCenter = true, size = Size(r*2, r*2))

            for (i in 1..8) {
                val lineAngle = Math.toRadians((i * 45f - 90f).toDouble())
                drawLine(theme.border, c, Offset(c.x + r * cos(lineAngle).toFloat(), c.y + r * sin(lineAngle).toFloat()), strokeWidth = 2f)
                val textAngle = Math.toRadians((i * 45.0 - 90.0 - 22.5))
                val tr = textMeasurer.measure("$i", textStyle)
                drawText(tr, topLeft = Offset(c.x + (r * 0.75f) * cos(textAngle).toFloat() - (tr.size.width / 2f), c.y + (r * 0.75f) * sin(textAngle).toFloat() - (tr.size.height / 2f)))
            }

            val pRad = Math.toRadians((praharAngle - 90f).toDouble())
            drawLine(theme.primaryText, c, Offset(c.x + r * 0.65f * cos(pRad).toFloat(), c.y + r * 0.65f * sin(pRad).toFloat()), 10f, StrokeCap.Round)

            val mRad = Math.toRadians((muhurtaAngle - 90f).toDouble())
            drawLine(VedicSaffron, c, Offset(c.x + r * 0.8f * cos(mRad).toFloat(), c.y + r * 0.8f * sin(mRad).toFloat()), 4f, StrokeCap.Round)

            drawCircle(theme.primaryText, radius = 6f, center = c)
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun LiveVedicDashboard(data: VedicEngine.VedicTimeData, theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), elevation = CardDefaults.cardElevation(2.dp), shape = RoundedCornerShape(24.dp)) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                Column {
                    Text(data.praharName.en.uppercase(), fontSize = 18.sp, fontWeight = FontWeight.Bold, color = theme.primaryText, letterSpacing = 1.sp)
                    Text("${data.praharName.hi} (Prahar ${data.praharIndex})", fontSize = 13.sp, color = theme.secondaryText)
                }
                Text("${(data.praharProgress * 100).toInt()}%", fontSize = 28.sp, fontWeight = FontWeight.Light, color = theme.primaryText)
            }
            Spacer(Modifier.height(16.dp))
            LinearProgressIndicator(progress = { data.praharProgress.toFloat() }, modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)), color = theme.primaryText, trackColor = theme.surfaceVariant)
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(data.praharStart.format(FMT_TIME_HM_A), fontSize = 12.sp, color = theme.secondaryText)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Elapsed: ${data.elapsedInPrahar}", fontSize = 12.sp, color = theme.primaryText, fontWeight = FontWeight.Medium)
                    Text("Hora: ${data.currentHora}", fontSize = 11.sp, color = VedicSaffron, fontWeight = FontWeight.Bold)
                }
                Text(data.praharEnd.format(FMT_TIME_HM_A), fontSize = 12.sp, color = theme.secondaryText)
            }

            Spacer(Modifier.height(24.dp))
            Text("Full Day Hora Sequence", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = theme.secondaryText, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))

            LazyRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(data.allHoras) { hora ->
                    val bgColor = if (hora.isCurrent) VedicSaffron else theme.surfaceVariant
                    val txtColor = if (hora.isCurrent) Color.White else theme.primaryText
                    Box(modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(bgColor).padding(horizontal = 12.dp, vertical = 8.dp)) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(hora.name.substringBefore(" "), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = txtColor)
                            Text(hora.startTime.format(FMT_TIME_24H), fontSize = 10.sp, color = txtColor.copy(alpha=0.8f))
                        }
                    }
                }
            }

            Spacer(Modifier.height(32.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                CircularTimeBox(CosmicTerm("GHATI", "घटी"), data.ghati, 60, theme)
                CircularTimeBox(CosmicTerm("PALA", "पल"), data.pala, 60, theme)
                CircularTimeBox(CosmicTerm("VIPALA", "विपल"), data.vipala, 60, theme)
            }
        }
    }
}

@Composable
fun CircularTimeBox(term: CosmicTerm, value: Long, max: Int, theme: ModernThemeColors) {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(80.dp)) {
        CircularProgressIndicator(progress = { value.toFloat() / max.toFloat() }, modifier = Modifier.fillMaxSize(), color = theme.primaryText, trackColor = theme.surfaceVariant, strokeWidth = 6.dp)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("$value", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            Text(term.en, fontSize = 9.sp, color = theme.secondaryText, letterSpacing = 1.sp, fontWeight = FontWeight.Bold)
            Text(term.hi, fontSize = 8.sp, color = theme.secondaryText)
        }
    }
}

// ==========================================
// CALENDAR & PANCHANG UI COMPONENTS
// ==========================================

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarHeader(viewDate: LocalDate, isVedic: Boolean, theme: ModernThemeColors, onTitleClick: () -> Unit, onPrevMonth: () -> Unit, onNextMonth: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable { onTitleClick() }.padding(8.dp)) {
            if (isVedic) {
                val hData = ClockHinduEngine.getFullPanchang(LocalContext.current, viewDate.withDayOfMonth(15).atStartOfDay(), LocalTime.of(6,0), LocalTime.of(18,0))
                Text(text = "${hData.maas.en.substringBefore(" ")} • ${hData.samvat}", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = VedicSaffron)
            } else {
                Text(text = "${viewDate.month.getDisplayName(java.time.format.TextStyle.FULL, Locale.ENGLISH)} ${viewDate.year}", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = ModernBlue)
            }
            Icon(Icons.Default.ArrowDropDown, null, tint = theme.primaryText)
        }
        Row {
            IconButton(onClick = onPrevMonth) { Icon(Icons.Default.ChevronLeft, null, tint = theme.primaryText) }
            IconButton(onClick = onNextMonth) { Icon(Icons.Default.ChevronRight, null, tint = theme.primaryText) }
        }
    }
}

@Composable
fun WeekdayHeader(theme: ModernThemeColors) {
    Row(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
        listOf("S", "M", "T", "W", "T", "F", "S").forEach { day ->
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Text(text = day, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = if (day == "S") Color.Red.copy(alpha = 0.7f) else theme.secondaryText, textAlign = TextAlign.Center)
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ModernCalendarGrid(viewDate: LocalDate, selectedDate: LocalDate, today: LocalDate, theme: ModernThemeColors, onDateClick: (LocalDate) -> Unit) {
    CalendarGridSkeleton(viewDate, selectedDate, today, onDateClick) { date, isSelected, isToday ->
        val holidays = HolidayEngine.getGregorianHolidays(date)
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(if (isSelected) ModernBlue else if (isToday) theme.surfaceVariant else Color.Transparent)
                .clickable { onDateClick(date) }
        ) {
            Text(
                text = "${date.dayOfMonth}",
                fontSize = 16.sp,
                fontWeight = if (isSelected || isToday) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) Color.White else if (isToday) ModernBlue else theme.primaryText
            )
            if (holidays.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 6.dp)
                        .size(5.dp)
                        .background(if (isSelected) Color.White else ModernHolidayColor, CircleShape)
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ModernDetailPanel(date: LocalDate, theme: ModernThemeColors) {
    val holidays = HolidayEngine.getGregorianHolidays(date)
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("${date.dayOfMonth}", fontSize = 42.sp, color = ModernBlue, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(16.dp))
            Column {
                Text(date.dayOfWeek.getDisplayName(java.time.format.TextStyle.FULL, Locale.ENGLISH), fontSize = 18.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
                Text("${date.month.getDisplayName(java.time.format.TextStyle.FULL, Locale.ENGLISH)} ${date.year}", fontSize = 14.sp, color = theme.secondaryText)
            }
        }
        Spacer(Modifier.height(24.dp))
        if (holidays.isEmpty()) {
            Text("No official world holidays on this date.", color = theme.secondaryText, fontStyle = FontStyle.Italic, fontSize = 14.sp)
        } else {
            Text("Official Events:", fontWeight = FontWeight.Bold, color = theme.primaryText, modifier = Modifier.padding(bottom = 12.dp))
            holidays.forEach { event ->
                EventChip(Icons.Default.Public, event, ModernHolidayColor, theme)
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun VedicCalendarGrid(viewDate: LocalDate, selectedDate: LocalDate, today: LocalDate, theme: ModernThemeColors, context: Context, onDateClick: (LocalDate) -> Unit) {
    // Optimization: Cache all days of month in a lookup map
    val monthPanchangMap = remember(viewDate) {
        val days = YearMonth.from(viewDate).lengthOfMonth()
        (1..days).associate { day ->
            val d = viewDate.withDayOfMonth(day)
            val hData = ClockHinduEngine.getFullPanchang(context, d.atStartOfDay(), LocalTime.of(6,0), LocalTime.of(18,0))
            val festivals = HolidayEngine.getHinduFestivals(hData)
            d to Pair(hData.tithiShort, festivals.isNotEmpty())
        }
    }

    CalendarGridSkeleton(viewDate, selectedDate, today, onDateClick) { date, isSelected, isToday ->
        val panchangInfo = monthPanchangMap[date] ?: Pair("", false)
        val tithiShort = panchangInfo.first
        val hasFestivals = panchangInfo.second

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(if (isSelected) VedicSaffron else if (isToday) theme.surfaceVariant else Color.Transparent)
                .clickable { onDateClick(date) }
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Text(
                    text = "${date.dayOfMonth}",
                    fontSize = 12.sp,
                    color = if (isSelected) Color.White.copy(0.9f) else theme.secondaryText
                )
                Text(
                    text = tithiShort,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) Color.White else if(hasFestivals) VedicFestivalColor else theme.primaryText
                )
            }
            if (hasFestivals) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 4.dp)
                        .size(5.dp)
                        .background(if (isSelected) Color.White else VedicFestivalColor, CircleShape)
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun VedicDetailPanel(date: LocalDate, context: Context, theme: ModernThemeColors) {
    val sunTimes = SolarEngine.getSunriseSunset(context, date)
    val hData = ClockHinduEngine.getFullPanchang(context, date.atStartOfDay(), sunTimes.first, sunTimes.second)
    val festival = HolidayEngine.getHinduFestivals(hData)

    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(hData.tithiShort, fontSize = 42.sp, color = VedicSaffron, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(16.dp))
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(hData.tithi.en, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
                    Spacer(Modifier.width(8.dp))
                    Text(getMoonPhaseEmoji(hData.moonIllumination, hData.paksha.en.contains("Shukla")), fontSize = 18.sp)
                }
                Text("${hData.maas.hi} (${hData.maas.en}) • ${hData.samvat}", fontSize = 14.sp, color = theme.secondaryText)
            }
        }
        Spacer(Modifier.height(24.dp))

        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) { LabelValue("Paksha\nपक्ष", "${hData.paksha.en}\n${hData.paksha.hi}", theme) }
            Column(Modifier.weight(1f)) { LabelValue("Nakshatra\nनक्षत्र", "${hData.nakshatraName}", theme) }
        }
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) { LabelValue("Yoga\nयोग", "${hData.yoga.en}\n${hData.yoga.hi}", theme) }
            Column(Modifier.weight(1f)) { LabelValue("Karana\nकरण", "${hData.karana.en}\n${hData.karana.hi}", theme) }
        }
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) { LabelValue("Sunrise\nसूर्योदय", sunTimes.first.format(FMT_TIME_HM_A), theme) }
            Column(Modifier.weight(1f)) { LabelValue("Sunset\nसूर्यास्त", sunTimes.second.format(FMT_TIME_HM_A), theme) }
        }

        Spacer(Modifier.height(24.dp))
        if (festival.isEmpty()) {
            Text("No major Hindu festivals on this tithi.", color = theme.secondaryText, fontStyle = FontStyle.Italic, fontSize = 14.sp)
        } else {
            Text("Vedic Festivals & Vrats:", fontWeight = FontWeight.Bold, color = theme.primaryText, modifier = Modifier.padding(bottom = 12.dp))
            festival.forEach { evt ->
                EventChip(Icons.Default.Stars, evt, VedicFestivalColor, theme)
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarGridSkeleton(
    viewDate: LocalDate,
    selectedDate: LocalDate,
    today: LocalDate,
    onDateClick: (LocalDate) -> Unit,
    dayContent: @Composable BoxScope.(LocalDate, Boolean, Boolean) -> Unit
) {
    val daysInMonth = YearMonth.from(viewDate).lengthOfMonth()
    val firstDayOfWeek = viewDate.withDayOfMonth(1).dayOfWeek.value % 7
    val totalSlots = daysInMonth + firstDayOfWeek
    val rows = (totalSlots / 7.0).let { if (totalSlots % 7 != 0) it.toInt() + 1 else it.toInt() }

    Column(Modifier.fillMaxWidth().padding(horizontal = 8.dp)) {
        for (r in 0 until rows) {
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                for (c in 0 until 7) {
                    val index = (r * 7) + c
                    val dayNum = index - firstDayOfWeek + 1
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        if (dayNum in 1..daysInMonth) {
                            val date = viewDate.withDayOfMonth(dayNum)
                            dayContent(date, date == selectedDate, date == today)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LabelValue(label: String, value: String, theme: ModernThemeColors) {
    Column {
        Text(label, fontSize = 12.sp, color = theme.secondaryText)
        Spacer(Modifier.height(2.dp))
        Text(value, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = theme.primaryText)
    }
}

@Composable
fun EventChip(icon: ImageVector, text: String, color: Color, theme: ModernThemeColors) {
    Surface(color = color.copy(alpha = 0.1f), shape = RoundedCornerShape(12.dp)) {
        Row(Modifier.padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(text = text, color = color, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CustomDatePickerDialog(currentViewDate: LocalDate, theme: ModernThemeColors, onDateSelected: (LocalDate) -> Unit, onDismiss: () -> Unit) {
    var step by remember { mutableIntStateOf(0) }
    var selectedYear by remember { mutableIntStateOf(currentViewDate.year) }
    val years = remember { (1900..3000).toList() }
    val listState = rememberLazyGridState(initialFirstVisibleItemIndex = years.indexOf(currentViewDate.year).coerceAtLeast(0))

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = theme.surface), modifier = Modifier.fillMaxWidth().height(450.dp)) {
            Column(Modifier.padding(24.dp)) {
                Text(text = if (step == 0) "Select Year" else "Select Month ($selectedYear)", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = theme.primaryText, modifier = Modifier.padding(bottom = 16.dp))
                HorizontalDivider(color = theme.surfaceVariant)

                if (step == 0) {
                    LazyVerticalGrid(columns = GridCells.Fixed(4), state = listState, modifier = Modifier.weight(1f).padding(top = 16.dp)) {
                        items(years) { year ->
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(4.dp).height(48.dp).clip(RoundedCornerShape(12.dp)).background(if (year == selectedYear) ModernBlue else Color.Transparent).clickable { selectedYear = year; step = 1 }) {
                                Text(text = "$year", color = if (year == selectedYear) Color.White else theme.primaryText, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                } else {
                    LazyVerticalGrid(columns = GridCells.Fixed(3), modifier = Modifier.weight(1f).padding(top = 16.dp)) {
                        items(Month.values()) { month ->
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp).height(56.dp).clip(RoundedCornerShape(12.dp)).background(theme.surfaceVariant).clickable { onDateSelected(LocalDate.of(selectedYear, month, 1)) }) {
                                Text(text = month.getDisplayName(java.time.format.TextStyle.SHORT, Locale.ENGLISH), fontWeight = FontWeight.Bold, color = theme.primaryText)
                            }
                        }
                    }
                }

                if (step == 1) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        TextButton(onClick = { step = 0 }) {
                            Text("Back", color = ModernBlue, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// COSMOLOGY CARDS
// ==========================================

@Composable
fun CurrentCosmicPositionCard(date: LocalDate, theme: ModernThemeColors) {
    val kaliStartYear = -3101 // 3102 BCE
    val elapsedKali = date.year - kaliStartYear

    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), elevation = CardDefaults.cardElevation(2.dp), shape = RoundedCornerShape(20.dp)) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Place, null, tint = VedicSaffron)
                Spacer(Modifier.width(8.dp))
                Text("CURRENT COSMIC POSITION", fontWeight = FontWeight.Bold, color = theme.primaryText, fontSize = 15.sp)
            }
            Spacer(Modifier.height(20.dp))

            TimelineStep(isFirst = true, isLast = false, title = "Mahāyuga", subtitle = "28th Mahāyuga", theme = theme)
            TimelineStep(isFirst = false, isLast = true, title = "Current Yuga", subtitle = "Kali Yuga", theme = theme,
                extraInfo = {
                    Text("Traditional elapsed years: ~%,d".format(elapsedKali), fontSize = 13.sp, color = theme.secondaryText)
                    Text("Remaining years: ~%,d".format(432000 - elapsedKali), fontSize = 13.sp, color = theme.secondaryText)
                }
            )

            Spacer(Modifier.height(16.dp))
            Text("Purāṇic cosmological calculation; not a scientific measurement.", fontSize = 11.sp, fontStyle = FontStyle.Italic, color = theme.secondaryText)
        }
    }
}

@Composable
fun TimelineStep(isFirst: Boolean, isLast: Boolean, title: String, subtitle: String, theme: ModernThemeColors, extraInfo: (@Composable () -> Unit)? = null) {
    Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(24.dp)) {
            if (!isFirst) {
                Box(modifier = Modifier.width(2.dp).height(12.dp).background(theme.surfaceVariant))
            }
            Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(if(isLast) VedicSaffron else theme.secondaryText))
            if (!isLast) {
                Box(modifier = Modifier.width(2.dp).fillMaxHeight().background(theme.surfaceVariant))
            }
        }
        Column(modifier = Modifier.padding(start = 12.dp, bottom = if(isLast) 0.dp else 24.dp)) {
            Text(title, fontSize = 12.sp, color = theme.secondaryText)
            Text(subtitle, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            extraInfo?.invoke()
        }
    }
}

@Composable
fun YugaCard(theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), elevation = CardDefaults.cardElevation(2.dp), shape = RoundedCornerShape(20.dp)) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text("1 Mahāyuga / Caturyuga", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            Text("Total 4,320,000 human years", fontSize = 14.sp, color = theme.secondaryText)
            Spacer(Modifier.height(16.dp))

            Row(Modifier.fillMaxWidth().height(12.dp).clip(RoundedCornerShape(6.dp))) {
                Box(Modifier.weight(4f).fillMaxHeight().background(Color(0xFF4CAF50)))
                Box(Modifier.weight(3f).fillMaxHeight().background(Color(0xFFFFC107)))
                Box(Modifier.weight(2f).fillMaxHeight().background(Color(0xFFFF9800)))
                Box(Modifier.weight(1f).fillMaxHeight().background(Color(0xFFF44336)))
            }
            Spacer(Modifier.height(8.dp))

            Text("Each Yuga includes a main period plus transitional dawns/dusks (Sandhyā & Sandhyāṃśa).", fontSize = 12.sp, color = theme.secondaryText)
            Spacer(Modifier.height(16.dp))

            YugaRow(Color(0xFF4CAF50), "Satya / Kṛta Yuga", "1,728,000 Yrs", "(1.44M + 144k + 144k)", theme)
            Spacer(Modifier.height(12.dp))
            YugaRow(Color(0xFFFFC107), "Tretā Yuga", "1,296,000 Yrs", "(1.08M + 108k + 108k)", theme)
            Spacer(Modifier.height(12.dp))
            YugaRow(Color(0xFFFF9800), "Dvāpara Yuga", "864,000 Yrs", "(720k + 72k + 72k)", theme)
            Spacer(Modifier.height(12.dp))
            YugaRow(Color(0xFFF44336), "Kali Yuga", "432,000 Yrs", "(360k + 36k + 36k)", theme)

            Spacer(Modifier.height(16.dp))
            Text("Source: Purāṇic/Yuga chronology", style = MaterialTheme.typography.bodySmall, color = VedicSaffron, fontSize = 11.sp)
        }
    }
}

@Composable
fun YugaRow(color: Color, name: String, time: String, split: String, theme: ModernThemeColors) {
    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(8.dp).clip(CircleShape).background(color))
            Spacer(Modifier.width(8.dp))
            Text(name, color = theme.primaryText, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(time, color = theme.primaryText, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(split, color = theme.secondaryText, fontSize = 11.sp)
        }
    }
}

@Composable
fun PlanetPositionCard(planets: List<PlanetData>, theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), elevation = CardDefaults.cardElevation(2.dp), shape = RoundedCornerShape(20.dp)) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Planet", fontWeight = FontWeight.Bold, color = theme.secondaryText, modifier = Modifier.weight(1f), fontSize = 13.sp)
                Text("Rashi (Sign)", fontWeight = FontWeight.Bold, color = theme.secondaryText, modifier = Modifier.weight(1f), fontSize = 13.sp)
                Text("Longitude", fontWeight = FontWeight.Bold, color = theme.secondaryText, modifier = Modifier.weight(1f), textAlign = TextAlign.End, fontSize = 13.sp)
            }
            Spacer(Modifier.height(12.dp))
            planets.forEachIndexed { index, planet ->
                val bg = if(index % 2 == 0) theme.surfaceVariant else Color.Transparent
                Row(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(bg).padding(horizontal = 8.dp, vertical = 10.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                        Text(planet.name, color = theme.primaryText, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        if (planet.isRetrograde) Text(" (R)", color = VedicFestivalColor, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                    }
                    Text(planet.rashi, color = theme.primaryText, modifier = Modifier.weight(1f), fontSize = 14.sp)
                    Text(String.format("%.2f°", planet.longitude), color = theme.primaryText, modifier = Modifier.weight(1f), textAlign = TextAlign.End, fontSize = 14.sp)
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FullPanchangGrid(sunrise: LocalTime, sunset: LocalTime, hd: ClockHinduEngine.PanchangData, theme: ModernThemeColors) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                PanchangTile(Icons.Default.Brightness2, "Tithi\nतिथि", hd.tithi.en, hd.tithi.hi, "${hd.paksha.en}\nEnds ${hd.tithiEndTime}", theme, Color(0xFFE3F2FD), Color(0xFF1976D2))
                PanchangTile(Icons.Default.AutoAwesome, "Nakshatra\nनक्षत्र", hd.nakshatraName, "", "Moon Mansion", theme, Color(0xFFF3E5F5), Color(0xFF7B1FA2))
                PanchangTile(Icons.Default.SelfImprovement, "Yoga\nयोग", hd.yoga.en, hd.yoga.hi, "Nitya Yoga", theme, Color(0xFFE8F5E9), Color(0xFF388E3C))
                PanchangTile(Icons.Default.PieChart, "Karana\nकरण", hd.karana.en, hd.karana.hi, "Half-Tithi", theme, Color(0xFFFFF3E0), Color(0xFFF57C00))
                PanchangTile(Icons.Default.Stars, "Moon Phase\nचन्द्र कला", hd.moonPhaseName.en, hd.moonPhaseName.hi, "Illumination: ${hd.moonIllumination}%", theme, Color(0xFFE0F7FA), Color(0xFF0097A7))
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                PanchangTile(Icons.Default.WbSunny, "Vara (Day)\nवार", hd.vara.en, hd.vara.hi, "Lord: ${hd.varaLord}", theme, Color(0xFFFFF8E1), Color(0xFFFFA000))
                PanchangTile(Icons.Default.Warning, "Rahu Kaal\nराहु काल", hd.rahuKaal, "", "Inauspicious Period", theme, Color(0xFFFFEBEE), Color(0xFFD32F2F))
                PanchangTile(Icons.Default.Timer, "Abhijit Muhurta\nअभिजित मुहूर्त", hd.abhijitMuhurta, "", "Highly Auspicious", theme, Color(0xFFF1F8E9), Color(0xFF689F38))
                PanchangTile(Icons.Default.WbTwilight, "Brahma Muhurta\nब्रह्म मुहूर्त", hd.brahmaMuhurta, "", "Creator's Hour", theme, Color(0xFFEFEBE9), Color(0xFF5D4037))
                PanchangTile(Icons.Default.CalendarToday, "Samvat\nसंवत्सर", hd.samvat, "", "Hindu Year", theme, Color(0xFFECEFF1), Color(0xFF455A64))
            }
        }
    }
}

@Composable
fun PanchangTile(icon: ImageVector, titleHeader: String, valEn: String, valHi: String, sub: String, theme: ModernThemeColors, bgColor: Color, iconColor: Color) {
    val isDark = isSystemInDarkTheme()
    val finalBgColor = if(isDark) theme.surfaceVariant else bgColor
    val finalIconColor = if(isDark) theme.primaryText else iconColor

    Card(colors = CardDefaults.cardColors(containerColor = finalBgColor), elevation = CardDefaults.cardElevation(0.dp), shape = RoundedCornerShape(20.dp)) {
        Column(Modifier.padding(20.dp).fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = finalIconColor, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(titleHeader, fontSize = 12.sp, color = theme.secondaryText, fontWeight = FontWeight.Bold, lineHeight = 16.sp)
            }
            Spacer(Modifier.height(12.dp))
            Text(valEn, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText)
            if (valHi.isNotEmpty()) {
                Text(valHi, fontSize = 13.sp, color = theme.secondaryText)
            }
            Spacer(Modifier.height(8.dp))
            Text(sub, fontSize = 11.sp, color = theme.secondaryText, fontWeight = FontWeight.Medium, lineHeight = 14.sp)
        }
    }
}

@Composable
fun SectionHeader(title: String, icon: ImageVector, theme: ModernThemeColors) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 16.dp)) {
        Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(theme.surfaceVariant), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = theme.primaryText, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(12.dp))
        Text(title, fontWeight = FontWeight.ExtraBold, color = theme.primaryText, fontSize = 18.sp, lineHeight = 22.sp)
    }
}

@Composable
fun DailySpiritualCard(hinduData: ClockHinduEngine.PanchangData, festival: String?, theme: ModernThemeColors) {
    val bgBrush = Brush.linearGradient(listOf(Color(0xFFFF9933), Color(0xFFD84315)))

    Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(4.dp), shape = RoundedCornerShape(24.dp)) {
        Box(modifier = Modifier.background(bgBrush).padding(24.dp)) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.SelfImprovement, null, tint = Color.White, modifier = Modifier.size(28.dp))
                    Spacer(Modifier.width(12.dp))
                    Text("Sankalpa & Daily Guide\nसंकल्प और दैनिक मार्गदर्शन", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = Color.White, lineHeight = 22.sp)
                }
                HorizontalDivider(Modifier.padding(vertical = 16.dp), color = Color.White.copy(alpha=0.3f))

                Text("Sankalpa Context:", fontSize = 12.sp, color = Color.White.copy(alpha=0.8f))
                Text("Jambu Dvipe, Bharata Varshe, Kali Yuge", fontSize = 15.sp, color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(16.dp))

                if (!festival.isNullOrEmpty()) {
                    Text("Vrat / Festival Today:", fontSize = 12.sp, color = Color(0xFFFFD54F), fontWeight = FontWeight.Bold)
                    Text(festival, fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.height(16.dp))
                }

                Row(Modifier.fillMaxWidth()) {
                    Column(Modifier.weight(1f)) {
                        Text("Ruling Deity (Tithi):", fontSize = 12.sp, color = Color.White.copy(alpha=0.8f))
                        Text(hinduData.tithiDeity, fontSize = 15.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    Column(Modifier.weight(1f)) {
                        Text("Today's Mantra:", fontSize = 12.sp, color = Color.White.copy(alpha=0.8f))
                        Text(hinduData.dailyMantra, fontSize = 15.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}