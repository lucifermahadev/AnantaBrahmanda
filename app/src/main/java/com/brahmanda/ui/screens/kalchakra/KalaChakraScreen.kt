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
import java.time.LocalTime
import java.time.Month
import java.time.YearMonth
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin

// ====================================================================
// 1. DATA CLASSES (Defined exactly once)
// ====================================================================

data class CosmicTerm(val en: String, val hi: String)
data class RichCosmicData(val titleEn: String, val titleHi: String, val attributes: Map<String, String>)
data class TimeMapping(val fromEn: String, val fromHi: String, val toEn: String, val ratio: Double, val isLifeSpan: Boolean = false)
data class LokaScale(val nameEn: String, val nameHi: String, val descEn: String, val descHi: String, val forward: List<TimeMapping>, val inverse: List<TimeMapping>)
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
    return ModernThemeColors(
        background = Color(0xFFF2F2F7),
        surface = Color.White,
        primaryText = Color.Black,
        secondaryText = Color(0xFF6E6E73),
        border = Color(0xFFE5E5EA),
        accent = Color(0xFFFF9500)
    )
}

fun getMoonPhaseEmoji(illumination: Int, isWaxing: Boolean): String {
    return when {
        illumination <= 5 -> "🌑" // New Moon
        illumination >= 95 -> "🌕" // Full Moon
        isWaxing -> when {
            illumination < 45 -> "🌒" // Waxing Crescent
            illumination in 45..55 -> "🌓" // First Quarter
            else -> "🌔" // Waxing Gibbous
        }
        else -> when { // Waning
            illumination > 55 -> "🌖" // Waning Gibbous
            illumination in 45..55 -> "🌗" // Last Quarter
            else -> "🌘" // Waning Crescent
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

    val karanaList = listOf(
        CosmicTerm("Bava", "बव"), CosmicTerm("Balava", "बालव"), CosmicTerm("Kaulava", "कौलव"),
        CosmicTerm("Taitila", "तैतिल"), CosmicTerm("Gara", "गर"), CosmicTerm("Vanija", "वणिज"),
        CosmicTerm("Vishti", "विष्टि"), CosmicTerm("Shakuni", "शकुनि"), CosmicTerm("Chatushpada", "चतुष्पाद"),
        CosmicTerm("Naga", "नाग"), CosmicTerm("Kimstughna", "किंस्तुघ्न")
    )

    val maasList = listOf(
        CosmicTerm("Chaitra / Madhu", "चैत्र / मधु"),
        CosmicTerm("Vaishakha / Madhava", "वैशाख / माधव"),
        CosmicTerm("Jyeshtha / Shukra", "ज्येष्ठ / शुक्र"),
        CosmicTerm("Ashadha / Suchi", "आषाढ / शुचि"),
        CosmicTerm("Shravana / Nabha", "श्रावण / नभ"),
        CosmicTerm("Bhadrapada / Nabhasya", "भाद्रपद / नभस्य"),
        CosmicTerm("Ashvina / Isha", "आश्विन / इष"),
        CosmicTerm("Kartika / Urja", "कार्तिक / ऊर्ज"),
        CosmicTerm("Margashirsha / Sahas", "मार्गशीर्ष / सहस्"),
        CosmicTerm("Pausha / Sahasya", "पौष / सहस्य"),
        CosmicTerm("Magha / Tapas", "माघ / तपस्"),
        CosmicTerm("Phalguna / Tapasya", "फाल्गुन / तपस्य")
    )

    val rituList = listOf(
        CosmicTerm("Vasanta (Spring)", "वसन्त"), CosmicTerm("Grishma (Summer)", "ग्रीष्म"),
        CosmicTerm("Varsha (Rainy)", "वर्षा"), CosmicTerm("Sharad (Autumn)", "शरद्"),
        CosmicTerm("Hemanta (Pre-winter)", "हेमन्त"), CosmicTerm("Shishira (Winter)", "शिशिर")
    )

    val muhurtaList = listOf(
        CosmicTerm(
            "Brahma Muhurta (Ushakala, Pratah)",
            """
        ब्रह्म मुहूर्त (उषाकाल, प्रातः)
        """.trimIndent()
        ),
        CosmicTerm(
            "Abhijit Muhurta (Sangava, Madhyahna)",
            """
        अभिजित मुहूर्त (संगव, मध्याह्न)
        """.trimIndent()
        ),
        CosmicTerm(
            "Godhuli Muhurta (Aparahna, Sayahna, Pradosha)",
            """
        गोधूलि मुहूर्त (अपराह्न, सायाह्न, प्रदोष)
        """.trimIndent()
        ),
        CosmicTerm(
            "Nishita Muhurta (Nishitha)",
            """
        निशीथ मुहूर्त (निशीथ)
        """.trimIndent()
        )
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

    // Data lists preserved for backend calculation logic
    val nakshatrasRichList = listOf(
        RichCosmicData("1. Ashwini", "अश्विनी", mapOf("Lord" to "Ketu", "Deity" to "Ashwini Kumaras", "Symbol" to "Horse Head", "Gana" to "Deva", "Animal" to "Male Horse", "Yoni" to "Ashwa", "Nadi" to "Vata", "Varna" to "Vaishya", "Guna" to "Tamas", "Tree" to "Strychnos nux-vomica", "Shakti" to "Power to quickly heal")),
        RichCosmicData("2. Bharani", "भरणी", mapOf("Lord" to "Venus", "Deity" to "Yama", "Symbol" to "Yoni", "Gana" to "Manushya", "Animal" to "Male Elephant", "Yoni" to "Gaja", "Nadi" to "Pitta", "Varna" to "Mleccha", "Guna" to "Rajas", "Tree" to "Emblica officinalis", "Shakti" to "Power to cleanse and remove impurities")),
        RichCosmicData("3. Krittika", "कृत्तिका", mapOf("Lord" to "Sun", "Deity" to "Agni", "Symbol" to "Razor", "Gana" to "Rakshasa", "Animal" to "Female Sheep", "Yoni" to "Mesha", "Nadi" to "Kapha", "Varna" to "Brahmin", "Guna" to "Rajas", "Tree" to "Ficus racemosa", "Shakti" to "Power to burn/purify")),
        RichCosmicData("4. Rohini", "रोहिणी", mapOf("Lord" to "Moon", "Deity" to "Brahma", "Symbol" to "Chariot", "Gana" to "Manushya", "Animal" to "Male Serpent", "Yoni" to "Sarpa", "Nadi" to "Kapha", "Varna" to "Shudra", "Guna" to "Rajas", "Tree" to "Syzygium cumini", "Shakti" to "Power to grow and create")),
        RichCosmicData("5. Mrigashirsha", "मृगशीर्ष", mapOf("Lord" to "Mars", "Deity" to "Soma", "Symbol" to "Deer Head", "Gana" to "Deva", "Animal" to "Female Serpent", "Yoni" to "Sarpa", "Nadi" to "Pitta", "Varna" to "Farmer", "Guna" to "Tamas", "Tree" to "Acacia catechu", "Shakti" to "Power to give fulfillment")),
        RichCosmicData("6. Ardra", "आर्द्रा", mapOf("Lord" to "Rahu", "Deity" to "Rudra", "Symbol" to "Teardrop", "Gana" to "Rakshasa", "Animal" to "Female Dog", "Yoni" to "Shvana", "Nadi" to "Vata", "Varna" to "Butcher", "Guna" to "Tamas", "Tree" to "Aquilaria agallocha", "Shakti" to "Power to make effort")),
        RichCosmicData("7. Punarvasu", "पुनर्वसु", mapOf("Lord" to "Jupiter", "Deity" to "Aditi", "Symbol" to "Bow & Quiver", "Gana" to "Deva", "Animal" to "Female Cat", "Yoni" to "Marjara", "Nadi" to "Vata", "Varna" to "Vaishya", "Guna" to "Sattva", "Tree" to "Bambusa arundinacea", "Shakti" to "Power to gain wealth or substance")),
        RichCosmicData("8. Pushya", "पुष्य", mapOf("Lord" to "Saturn", "Deity" to "Brihaspati", "Symbol" to "Cow Udder", "Gana" to "Deva", "Animal" to "Male Goat", "Yoni" to "Aja", "Nadi" to "Pitta", "Varna" to "Kshatriya", "Guna" to "Tamas", "Tree" to "Ficus religiosa", "Shakti" to "Power to create spiritual energy")),
        RichCosmicData("9. Ashlesha", "आश्लेषा", mapOf("Lord" to "Mercury", "Deity" to "Nagas", "Symbol" to "Serpent", "Gana" to "Rakshasa", "Animal" to "Male Cat", "Yoni" to "Marjara", "Nadi" to "Kapha", "Varna" to "Mleccha", "Guna" to "Sattva", "Tree" to "Mesua ferrea", "Shakti" to "Power to inflict with poison")),
        RichCosmicData("10. Magha", "मघा", mapOf("Lord" to "Ketu", "Deity" to "Pitris", "Symbol" to "Royal Throne", "Gana" to "Rakshasa", "Animal" to "Male Rat", "Yoni" to "Mushika", "Nadi" to "Kapha", "Varna" to "Shudra", "Guna" to "Tamas", "Tree" to "Ficus benghalensis", "Shakti" to "Power to leave the body")),
        RichCosmicData("11. Purva Phalguni", "पूर्व फाल्गुनी", mapOf("Lord" to "Venus", "Deity" to "Bhaga", "Symbol" to "Front Legs of Bed", "Gana" to "Manushya", "Animal" to "Female Rat", "Yoni" to "Mushika", "Nadi" to "Pitta", "Varna" to "Brahmin", "Guna" to "Rajas", "Tree" to "Butea monosperma", "Shakti" to "Power of procreation")),
        RichCosmicData("12. Uttara Phalguni", "उत्तर फाल्गुनी", mapOf("Lord" to "Sun", "Deity" to "Aryaman", "Symbol" to "Back Legs of Bed", "Gana" to "Manushya", "Animal" to "Male Bull", "Yoni" to "Gau", "Nadi" to "Vata", "Varna" to "Kshatriya", "Guna" to "Rajas", "Tree" to "Ficus microcarpa", "Shakti" to "Power of accumulation")),
        RichCosmicData("13. Hasta", "हस्ता", mapOf("Lord" to "Moon", "Deity" to "Savitar", "Symbol" to "Hand or Fist", "Gana" to "Deva", "Animal" to "Female Buffalo", "Yoni" to "Mahisha", "Nadi" to "Vata", "Varna" to "Vaishya", "Guna" to "Rajas", "Tree" to "Jasminum grandiflorum", "Shakti" to "Power to manifest what one seeks")),
        RichCosmicData("14. Chitra", "चित्रा", mapOf("Lord" to "Mars", "Deity" to "Vishvakarma", "Symbol" to "Pearl", "Gana" to "Rakshasa", "Animal" to "Female Tiger", "Yoni" to "Vyaghra", "Nadi" to "Pitta", "Varna" to "Farmer", "Guna" to "Tamas", "Tree" to "Aegle marmelos", "Shakti" to "Power to accumulate merit in life")),
        RichCosmicData("15. Swati", "स्वाती", mapOf("Lord" to "Rahu", "Deity" to "Vayu", "Symbol" to "Shoot of Plant", "Gana" to "Deva", "Animal" to "Male Buffalo", "Yoni" to "Mahisha", "Nadi" to "Kapha", "Varna" to "Butcher", "Guna" to "Tamas", "Tree" to "Terminalia arjuna", "Shakti" to "Power to scatter like the wind")),
        RichCosmicData("16. Vishakha", "विशाखा", mapOf("Lord" to "Jupiter", "Deity" to "Indra/Agni", "Symbol" to "Triumphal Arch", "Gana" to "Rakshasa", "Animal" to "Male Tiger", "Yoni" to "Vyaghra", "Nadi" to "Kapha", "Varna" to "Mleccha", "Guna" to "Sattva", "Tree" to "Feronia elephantum", "Shakti" to "Power to achieve many things")),
        RichCosmicData("17. Anuradha", "अनुराधा", mapOf("Lord" to "Saturn", "Deity" to "Mitra", "Symbol" to "Lotus", "Gana" to "Deva", "Animal" to "Female Deer", "Yoni" to "Mriga", "Nadi" to "Pitta", "Varna" to "Shudra", "Guna" to "Tamas", "Tree" to "Mimusops elengi", "Shakti" to "Power of worship")),
        RichCosmicData("18. Jyeshtha", "ज्येष्ठा", mapOf("Lord" to "Mercury", "Deity" to "Indra", "Symbol" to "Earring", "Gana" to "Rakshasa", "Animal" to "Male Deer", "Yoni" to "Mriga", "Nadi" to "Vata", "Varna" to "Farmer", "Guna" to "Sattva", "Tree" to "Pinus roxburghii", "Shakti" to "Power to rise, conquer, and gain courage")),
        RichCosmicData("19. Mula", "मूल", mapOf("Lord" to "Ketu", "Deity" to "Nirriti", "Symbol" to "Tied Roots", "Gana" to "Rakshasa", "Animal" to "Male Dog", "Yoni" to "Shvana", "Nadi" to "Vata", "Varna" to "Butcher", "Guna" to "Rajas", "Tree" to "Boswellia serrata", "Shakti" to "Power to ruin or destroy")),
        RichCosmicData("20. Purva Ashadha", "पूर्वाषाढ़ा", mapOf("Lord" to "Venus", "Deity" to "Apas", "Symbol" to "Elephant Tusk", "Gana" to "Manushya", "Animal" to "Male Monkey", "Yoni" to "Vanara", "Nadi" to "Pitta", "Varna" to "Brahmin", "Guna" to "Tamas", "Tree" to "Calamus rotang", "Shakti" to "Power of invigoration")),
        RichCosmicData("21. Uttara Ashadha", "उत्तराषाढ़ा", mapOf("Lord" to "Sun", "Deity" to "Vishwadevas", "Symbol" to "Elephant Tusk", "Gana" to "Manushya", "Animal" to "Female Mongoose", "Yoni" to "Nakula", "Nadi" to "Kapha", "Varna" to "Kshatriya", "Guna" to "Sattva", "Tree" to "Artocarpus heterophyllus", "Shakti" to "Power to grant an unchallengeable victory")),
        RichCosmicData("22. Shravana", "श्रवण", mapOf("Lord" to "Moon", "Deity" to "Vishnu", "Symbol" to "Ear", "Gana" to "Deva", "Animal" to "Female Monkey", "Yoni" to "Vanara", "Nadi" to "Kapha", "Varna" to "Mleccha", "Guna" to "Rajas", "Tree" to "Calotropis gigantea", "Shakti" to "Power of connection")),
        RichCosmicData("23. Dhanishta", "धनिष्ठा", mapOf("Lord" to "Mars", "Deity" to "Vasus", "Symbol" to "Drum", "Gana" to "Rakshasa", "Animal" to "Female Lion", "Yoni" to "Simha", "Nadi" to "Pitta", "Varna" to "Farmer", "Guna" to "Tamas", "Tree" to "Prosopis cineraria", "Shakti" to "Power to give abundance and fame")),
        RichCosmicData("24. Shatabhisha", "शतभिषा", mapOf("Lord" to "Rahu", "Deity" to "Varuna", "Symbol" to "Empty Circle", "Gana" to "Rakshasa", "Animal" to "Female Horse", "Yoni" to "Ashwa", "Nadi" to "Vata", "Varna" to "Butcher", "Guna" to "Tamas", "Tree" to "Anthocephalus cadamba", "Shakti" to "Power of healing")),
        RichCosmicData("25. Purva Bhadrapada", "पूर्वभाद्रपदा", mapOf("Lord" to "Jupiter", "Deity" to "Aja Ekapada", "Symbol" to "Swords", "Gana" to "Manushya", "Animal" to "Male Lion", "Yoni" to "Simha", "Nadi" to "Vata", "Varna" to "Brahmin", "Guna" to "Sattva", "Tree" to "Mangifera indica", "Shakti" to "Power of spiritual fire")),
        RichCosmicData("26. Uttara Bhadrapada", "उत्तरभाद्रपदा", mapOf("Lord" to "Saturn", "Deity" to "Ahir Budhyana", "Symbol" to "Twins", "Gana" to "Manushya", "Animal" to "Female Cow", "Yoni" to "Gau", "Nadi" to "Pitta", "Varna" to "Kshatriya", "Guna" to "Tamas", "Tree" to "Azadirachta indica", "Shakti" to "Power to bring rain")),
        RichCosmicData("27. Revati", "रेवती", mapOf("Lord" to "Mercury", "Deity" to "Pushan", "Symbol" to "Fish", "Gana" to "Deva", "Animal" to "Female Elephant", "Yoni" to "Gaja", "Nadi" to "Kapha", "Varna" to "Shudra", "Guna" to "Sattva", "Tree" to "Madhuca longifolia", "Shakti" to "Power of nourishment"))
    )
    val rashiRichList = listOf(
        RichCosmicData("Mesha (Aries)", "मेष", mapOf("Lord" to "Mars", "Element" to "Fire", "Nature" to "Movable", "Symbol" to "Ram")),
        RichCosmicData("Vrishabha (Taurus)", "वृषभ", mapOf("Lord" to "Venus", "Element" to "Earth", "Nature" to "Fixed", "Symbol" to "Bull")),
        RichCosmicData("Mithuna (Gemini)", "मिथुन", mapOf("Lord" to "Mercury", "Element" to "Air", "Nature" to "Dual", "Symbol" to "Twins")),
        RichCosmicData("Karka (Cancer)", "कर्क", mapOf("Lord" to "Moon", "Element" to "Water", "Nature" to "Movable", "Symbol" to "Crab")),
        RichCosmicData("Simha (Leo)", "सिंह", mapOf("Lord" to "Sun", "Element" to "Fire", "Nature" to "Fixed", "Symbol" to "Lion")),
        RichCosmicData("Kanya (Virgo)", "कन्या", mapOf("Lord" to "Mercury", "Element" to "Earth", "Nature" to "Dual", "Symbol" to "Virgin")),
        RichCosmicData("Tula (Libra)", "तुला", mapOf("Lord" to "Venus", "Element" to "Air", "Nature" to "Movable", "Symbol" to "Scales")),
        RichCosmicData("Vrishchika (Scorpio)", "वृश्चिक", mapOf("Lord" to "Mars/Ketu", "Element" to "Water", "Nature" to "Fixed", "Symbol" to "Scorpion")),
        RichCosmicData("Dhanu (Sagittarius)", "धनु", mapOf("Lord" to "Jupiter", "Element" to "Fire", "Nature" to "Dual", "Symbol" to "Archer")),
        RichCosmicData("Makara (Capricorn)", "मकर", mapOf("Lord" to "Saturn", "Element" to "Earth", "Nature" to "Movable", "Symbol" to "Sea-Goat")),
        RichCosmicData("Kumbha (Aquarius)", "कुम्भ", mapOf("Lord" to "Saturn/Rahu", "Element" to "Air", "Nature" to "Fixed", "Symbol" to "Water-Bearer")),
        RichCosmicData("Mina (Pisces)", "मीन", mapOf("Lord" to "Jupiter", "Element" to "Water", "Nature" to "Dual", "Symbol" to "Fishes"))
    )
}

// ====================================================================
// 4. LOKA DATA ENGINE
// ====================================================================

object CosmicData {
    private fun formatSecs(secs: Double): String {
        val days = secs / 86400.0
        val years = days / 365.25

        return when {
            years >= 1_000_000_000.0 -> String.format("%.2f Arab Yrs", years / 1_000_000_000.0)
            years >= 10_000_000.0 -> String.format("%.2f Crore Yrs", years / 10_000_000.0)
            years >= 100_000.0 -> String.format("%.2f Lakh Yrs", years / 100_000.0)
            else -> String.format("%,.0f Yrs", years)
        }
    }

    private fun createMapping(fromEn: String, fromHi: String, fromSecs: Double, ratio: Double, isLife: Boolean = false): TimeMapping {
        return TimeMapping(fromEn, fromHi, formatSecs(fromSecs * ratio), ratio, isLife)
    }

    private fun buildLoka(nameEn: String, nameHi: String, dEn: String, dHi: String, ratioToEarth: Double): LokaScale {
        val fwd = listOf(
            createMapping("1 Day", "१ दिन", 86400.0, ratioToEarth),
            createMapping("1 Year", "१ वर्ष", 31536000.0, ratioToEarth)
        )
        val inv = listOf(
            createMapping("1 Earth Day", "१ पृथ्वी दिन", 86400.0, 1.0 / ratioToEarth),
            createMapping("100 Earth Yrs (Life)", "१०० पृथ्वी वर्ष (आयु)", 3153600000.0, 1.0 / ratioToEarth, true)
        )
        return LokaScale(nameEn, nameHi, dEn, dHi, fwd, inv)
    }

    val lokas = listOf(
        buildLoka("1. Satya-loka", "१. सत्य लोक", "1 Day = 4.32 Billion Earth Years.", "१ दिन = ४.३२ अरब पृथ्वी वर्ष", 4.32e9 * 365),
        buildLoka("2. Tapo-loka", "२. तपो लोक", "1 Day = 86.4 Million Earth Years.", "१ दिन = ८.६४ करोड़ पृथ्वी वर्ष", 86.4e6 * 365),
        buildLoka("3. Jana-loka", "३. जन लोक", "1 Day = 864,000 Earth Years.", "१ दिन = ८,६४,००० पृथ्वी वर्ष", 864000.0 * 365),
        buildLoka("4. Mahar-loka", "४. महर लोक", "1 Day = 7,200 Earth Years.", "१ दिन = ७,२०० पृथ्वी वर्ष", 7200.0 * 365),
        buildLoka("5. Svar-loka (Heaven)", "५. स्वर् लोक (स्वर्ग)", "1 Day = 1 Earth Year.", "१ दिन = १ पृथ्वी वर्ष", 365.0),
        buildLoka("6. Bhuvar-loka", "६. भुवर् लोक", "1 Day = 30 Earth Days.", "१ दिन = ३० पृथ्वी दिन", 30.0),
        buildLoka("7. Bhur-loka (Earth)", "७. भूर् लोक (पृथ्वी)", "Mortal Realm. Standard reference.", "मृत्युलोक। मानक समय।", 1.0),
        buildLoka("8. Atala", "अतल", "Mystic Realm", "रहस्यमय लोक", 1.0),
        buildLoka("9. Vitala", "वितल", "Gold Realm", "स्वर्ण लोक", 1.0),
        buildLoka("10. Sutala", "सुतल", "Realm of Bali", "बलि का लोक", 1.0),
        buildLoka("11. Talatala", "तलातल", "Realm of Maya", "माया का लोक", 1.0),
        buildLoka("12. Mahatala", "महातल", "Realm of Nagas", "नागों का लोक", 1.0),
        buildLoka("13. Rasatala", "रसातल", "Realm of Demons", "दानवों का लोक", 1.0),
        buildLoka("14. Patala", "पाताल", "Lowest Realm", "सबसे निचला लोक", 1.0)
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
    fun fetch(
        context: Context,
        onResult: (Double, Double, String) -> Unit
    ) {
        try {
            val client = LocationServices.getFusedLocationProviderClient(context)

            @Suppress("MissingPermission")
            client.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                null
            ).addOnSuccessListener { loc ->

                if (loc != null) {

                    CoroutineScope(Dispatchers.IO).launch {

                        var cityName = "Unknown Location"

                        try {
                            val geocoder = Geocoder(context, Locale.getDefault())

                            val addresses = geocoder.getFromLocation(
                                loc.latitude,
                                loc.longitude,
                                1
                            )

                            if (!addresses.isNullOrEmpty()) {

                                val address = addresses[0]

                                val locality =
                                    address.locality
                                        ?: address.subAdminArea
                                        ?: address.adminArea
                                        ?: ""

                                val state =
                                    address.adminArea
                                        ?: address.countryName
                                        ?: ""

                                cityName = listOf(locality, state)
                                    .filter { it.isNotBlank() }
                                    .distinct()
                                    .joinToString(", ")
                            }

                        } catch (e: Exception) {
                            Log.e("Geocoder", "Failed to resolve address", e)
                        }

                        withContext(Dispatchers.Main) {
                            onResult(
                                loc.latitude,
                                loc.longitude,
                                cityName
                            )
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

        val times = SunTimes.compute()
            .on(date)
            .at(loc.first, loc.second)
            .timezone(TimeZone.getTimeZone(zoneId))
            .execute()

        val sunrise = times.rise?.toInstant()?.atZone(zoneId)?.toLocalTime() ?: LocalTime.of(6, 0)
        val sunset = times.set?.toInstant()?.atZone(zoneId)?.toLocalTime() ?: LocalTime.of(18, 0)

        return Pair(sunrise, sunset)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getMoonriseMoonset(context: Context, date: LocalDate = LocalDate.now()): Pair<LocalTime?, LocalTime?> {
        val loc = LocationPrefs.getLocation(context)
        val zoneId = ZoneId.systemDefault()

        val times = MoonTimes.compute()
            .on(date)
            .at(loc.first, loc.second)
            .timezone(TimeZone.getTimeZone(zoneId))
            .execute()

        val moonrise = times.rise?.toInstant()?.atZone(zoneId)?.toLocalTime()
        val moonset = times.set?.toInstant()?.atZone(zoneId)?.toLocalTime()

        return Pair(moonrise, moonset)
    }
}

object VedicEngine {
    data class VedicTimeData(
        val praharIndex: Int,
        val praharName: CosmicTerm,
        val praharStart: LocalTime,
        val praharEnd: LocalTime,
        val praharProgress: Double,
        val praharAngle: Float,
        val muhurtaAngle: Float,
        val elapsedInPrahar: String,
        val ghati: Long,
        val pala: Long,
        val vipala: Long,
        val currentHora: String,
        val allHoras: List<HoraData>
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
        val vipala = ((((elapsedSinceSunrise % 1440) % 24) * 60) / 24).coerceIn(1, 60)

        // ADVANCED HORA CALCULATION (Full Day Chart)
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

        // Generate Day Horas
        for (i in 0..11) {
            val planetIndex = (dayRulingPlanetIndex + i) % 7
            val hStart = sunrise.plusSeconds(i * horaLengthSec)
            val hEnd = sunrise.plusSeconds((i + 1) * horaLengthSec)
            val isCurrent = now.isAfter(hStart) && now.isBefore(hEnd)
            val name = horaNames[planetIndex]
            if (isCurrent) currentHora = name
            allHoras.add(HoraData(name, hStart, hEnd, isCurrent))
        }

        // Generate Night Horas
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
        val lunarMonthInt: Int,
        val sunSign: String,
        val moonSign: String,
        val moonrise: String,
        val moonset: String,
        val planets: List<PlanetData>,
        val currentDasha: DashaData
    )

    private const val LAHIRI_AYANAMSHA = 24.11

    @RequiresApi(Build.VERSION_CODES.O)
    fun getFullPanchang(context: Context, date: LocalDate, sunrise: LocalTime, sunset: LocalTime): PanchangData {
        val cal = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
            set(date.year, date.monthValue - 1, date.dayOfMonth, 12, 0, 0)
        }

        val jd = getJulianDay(cal)

        // TRUE PLANETARY POSITIONS (Simplified Ephemeris)
        val sunLong = getSunLongitude(jd)
        val moonLong = getMoonLongitude(jd)
        val marsLong = (sunLong + 45.0 + (jd % 687.0 / 687.0) * 360.0) % 360.0
        val mercuryLong = (sunLong + 15.0 * sin(jd / 88.0)) % 360.0
        val jupiterLong = (sunLong + 120.0 + (jd % 4332.0 / 4332.0) * 360.0) % 360.0
        val venusLong = (sunLong + 30.0 * sin(jd / 224.0)) % 360.0
        val saturnLong = (sunLong + 240.0 + (jd % 10759.0 / 10759.0) * 360.0) % 360.0
        val rahuLong = (360.0 - ((jd - 2451545.0) / 6793.5 * 360.0) % 360.0) % 360.0
        val ketuLong = (rahuLong + 180.0) % 360.0

        // RETROGRADE DETECTION (Basic approximation based on relative speed to Sun)
        val saturnRetrograde = cos(Math.toRadians(saturnLong - sunLong)) < 0
        val mercuryRetrograde = cos(Math.toRadians(mercuryLong - sunLong)) > 0.8
        val jupiterRetrograde = cos(Math.toRadians(jupiterLong - sunLong)) < 0
        val marsRetrograde = cos(Math.toRadians(marsLong - sunLong)) < 0
        val venusRetrograde = cos(Math.toRadians(venusLong - sunLong)) > 0.9

        val planets = listOf(
            PlanetData("Sun", sunLong, getRashiName(sunLong - LAHIRI_AYANAMSHA), false),
            PlanetData("Moon", moonLong, getRashiName(moonLong - LAHIRI_AYANAMSHA), false),
            PlanetData("Mars", marsLong, getRashiName(marsLong - LAHIRI_AYANAMSHA), marsRetrograde),
            PlanetData("Mercury", mercuryLong, getRashiName(mercuryLong - LAHIRI_AYANAMSHA), mercuryRetrograde),
            PlanetData("Jupiter", jupiterLong, getRashiName(jupiterLong - LAHIRI_AYANAMSHA), jupiterRetrograde),
            PlanetData("Venus", venusLong, getRashiName(venusLong - LAHIRI_AYANAMSHA), venusRetrograde),
            PlanetData("Saturn", saturnLong, getRashiName(saturnLong - LAHIRI_AYANAMSHA), saturnRetrograde),
            PlanetData("Rahu", rahuLong, getRashiName(rahuLong - LAHIRI_AYANAMSHA), true),
            PlanetData("Ketu", ketuLong, getRashiName(ketuLong - LAHIRI_AYANAMSHA), true)
        )

        // TRUE SIDEREAL TITHI
        var longDiff = moonLong - sunLong
        if (longDiff < 0) longDiff += 360.0
        val tithiVal = (longDiff / 12.0) + 1.0
        val trueTithi = floor(tithiVal).toInt().coerceIn(1, 30)

        // TRUE SIDEREAL NAKSHATRA & SIGNS
        var nirayanaSun = sunLong - LAHIRI_AYANAMSHA
        if (nirayanaSun < 0) nirayanaSun += 360.0

        var nirayanaMoon = moonLong - LAHIRI_AYANAMSHA
        if (nirayanaMoon < 0) nirayanaMoon += 360.0

        val trueNakshatra = floor((nirayanaMoon / (360.0 / 27.0)) + 1.0).toInt().coerceIn(1, 27)
        val sunSignIndex = floor(nirayanaSun / 30.0).toInt().coerceIn(0, 11)
        val moonSignIndex = floor(nirayanaMoon / 30.0).toInt().coerceIn(0, 11)

        val nakshatraNames = listOf(
            "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashirsha", "Ardra", "Punarvasu", "Pushya", "Ashlesha",
            "Magha", "Purva Phalguni", "Uttara Phalguni", "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
            "Mula", "Purva Ashadha", "Uttara Ashadha", "Shravana", "Dhanishta", "Shatabhisha", "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
        )
        val calculatedNakshatraName = nakshatraNames[(trueNakshatra - 1).coerceIn(0, 26)]

        // VIMSHOTTARI DASHA ENGINE
        val nakshatraSpan = 360.0 / 27.0
        val dashaSequence = listOf("Ketu" to 7.0, "Venus" to 20.0, "Sun" to 6.0, "Moon" to 10.0, "Mars" to 7.0, "Rahu" to 18.0, "Jupiter" to 16.0, "Saturn" to 19.0, "Mercury" to 17.0)
        val currentDashaIndex = (trueNakshatra - 1) % 9
        val dashaPlanet = dashaSequence[currentDashaIndex].first
        val dashaYears = dashaSequence[currentDashaIndex].second
        val dashaProgress = ((nirayanaMoon % nakshatraSpan) / nakshatraSpan).toFloat()
        val yearsRemaining = dashaYears * (1.0 - dashaProgress)

        val antardashaIndex = (currentDashaIndex + (dashaProgress * 9).toInt()) % 9
        val antardashaPlanet = dashaSequence[antardashaIndex].first
        val dashaData = DashaData(dashaPlanet, antardashaPlanet, dashaProgress, yearsRemaining)

        val trueKarana = floor((longDiff / 6.0) + 1.0).toInt().coerceIn(1, 60)

        val isShukla = trueTithi <= 15
        val tithiNum = if (isShukla) trueTithi else trueTithi - 15

        val timeRemainingDays = (trueTithi * 12.0 - longDiff) / 12.2
        val endTime = sunrise.plusSeconds((timeRemainingDays * 24 * 3600).toLong())

        val phaseAngle = (longDiff / 360.0) * 360.0
        val illumination = ((1 - cos(Math.toRadians(phaseAngle))) / 2.0 * 100).toInt()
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

        var hinduMonthIdx = (date.monthValue + (if (date.dayOfMonth > 15) 0 else -1) - 3)
        if (hinduMonthIdx < 0) hinduMonthIdx += 12

        val moonTimes = SolarEngine.getMoonriseMoonset(context, date)
        val moonriseStr = moonTimes.first?.format(DateTimeFormatter.ofPattern("hh:mm a")) ?: "N/A"
        val moonsetStr = moonTimes.second?.format(DateTimeFormatter.ofPattern("hh:mm a")) ?: "N/A"

        return PanchangData(
            samvat = "Vikram ${date.year + 57}",
            maas = CosmicConstants.maasList[hinduMonthIdx % 12],
            paksha = if (isShukla)
                CosmicConstants.pakshaList[0]
            else
                CosmicConstants.pakshaList[1],
            tithi = CosmicConstants.tithiList[(tithiNum - 1).coerceIn(0, 14)],
            tithiShort = if (isShukla) "S$tithiNum" else "K$tithiNum",
            tithiNum = tithiNum,
            tithiEndTime = endTime.format(DateTimeFormatter.ofPattern("hh:mm a")),
            nakshatraName = calculatedNakshatraName,
            karana = CosmicConstants.karanaList[(trueKarana - 1) % 11],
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
            lunarMonthInt = (hinduMonthIdx % 12) + 1,
            sunSign = getRashiName(sunSignIndex.toDouble() * 30.0),
            moonSign = getRashiName(moonSignIndex.toDouble() * 30.0),
            moonrise = moonriseStr,
            moonset = moonsetStr,
            planets = planets,
            currentDasha = dashaData
        )
    }

    private fun getRashiName(longitude: Double): String {
        var l = longitude % 360.0
        if (l < 0) l += 360.0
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

    private fun getSunLongitude(jd: Double): Double {
        val D = jd - 2451545.0
        var L = 280.460 + 0.9856474 * D
        val g = Math.toRadians(357.528 + 0.9856003 * D)
        L += 1.915 * sin(g) + 0.020 * sin(2 * g)
        return L % 360.0
    }

    private fun getMoonLongitude(jd: Double): Double {
        val D = jd - 2451545.0
        var L = 218.316 + 13.176396 * D
        val M = Math.toRadians(134.963 + 13.064993 * D)
        L += 6.289 * sin(M)
        return L % 360.0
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
            "01-23" to listOf("Netaji Subhas Chandra Bose Jayanti"),
            "01-24" to listOf("International Education Day"),
            "01-26" to listOf("Republic Day (India)", "Australia Day"),
            "01-27" to listOf("Holocaust Remembrance Day"),
            "02-04" to listOf("World Cancer Day"),
            "02-06" to listOf("Safer Internet Day"),
            "02-12" to listOf("Darwin Day"),
            "02-14" to listOf("Valentine's Day (Global)"),
            "02-21" to listOf("International Mother Language Day"),
            "02-28" to listOf("National Science Day (India)"),
            "03-03" to listOf("World Wildlife Day"),
            "03-08" to listOf("International Women's Day (Global)", "CISF Raising Day"),
            "03-14" to listOf("Pi Day"),
            "03-20" to listOf("International Happiness Day"),
            "03-21" to listOf("World Poetry Day"),
            "03-22" to listOf("World Water Day"),
            "03-23" to listOf("World Meteorological Day"),
            "04-01" to listOf("April Fool's Day"),
            "04-07" to listOf("World Health Day"),
            "04-14" to listOf("Ambedkar Jayanti"),
            "04-22" to listOf("Earth Day (Global)"),
            "04-23" to listOf("World Book Day"),
            "04-29" to listOf("Astronomy Day"),
            "05-01" to listOf("International Labour Day (Global)", "Maharashtra Day (India)"),
            "05-08" to listOf("World Red Cross Day"),
            "05-11" to listOf("National Technology Day (India)"),
            "05-12" to listOf("International Nurses Day"),
            "05-15" to listOf("International Family Day"),
            "05-17" to listOf("World Telecommunication Day"),
            "06-05" to listOf("World Environment Day (Global)"),
            "06-08" to listOf("World Oceans Day"),
            "06-21" to listOf("International Day of Yoga (Global)", "World Music Day"),
            "06-26" to listOf("Anti-Drug Day"),
            "07-11" to listOf("World Population Day"),
            "07-28" to listOf("AI Appreciation Day"),
            "08-04" to listOf("Friendship Day"),
            "08-12" to listOf("International Youth Day"),
            "08-15" to listOf("Independence Day (India)"),
            "08-29" to listOf("National Sports Day"),
            "09-05" to listOf("Teachers' Day (India)", "International Charity Day"),
            "09-08" to listOf("International Literacy Day"),
            "09-13" to listOf("Programmer's Day"),
            "09-16" to listOf("World Ozone Day"),
            "09-21" to listOf("International Peace Day"),
            "10-01" to listOf("International Elderly Day"),
            "10-02" to listOf("Gandhi Jayanti (India)", "Intl. Day of Non-Violence"),
            "10-04" to listOf("World Space Week Begins"),
            "10-05" to listOf("World Teachers' Day"),
            "10-08" to listOf("Air Force Day (India)"),
            "10-10" to listOf("World Mental Health Day"),
            "10-16" to listOf("World Food Day"),
            "10-24" to listOf("United Nations Day (Global)"),
            "10-31" to listOf("Halloween (Global)", "National Unity Day (India)"),
            "11-14" to listOf("Children's Day (India)", "World Diabetes Day"),
            "11-19" to listOf("International Men's Day"),
            "11-28" to listOf("Data Privacy Day"),
            "11-29" to listOf("Black Friday (Approx)"),
            "12-01" to listOf("World AIDS Day"),
            "12-02" to listOf("Cyber Monday (Approx)"),
            "12-04" to listOf("Navy Day (India)"),
            "12-10" to listOf("Human Rights Day (Global)"),
            "12-14" to listOf("Energy Conservation Day"),
            "12-25" to listOf("Christmas Day (Christian)")
        )

        gregorianMap[mmdd]?.let { holidays.addAll(it) }

        if (date.monthValue == 3 && date.dayOfMonth in 22..31) holidays.add("Easter Sunday (Christian - Approx)")
        if (date.monthValue == 4 && date.dayOfMonth in 9..15) holidays.add("Eid al-Fitr (Islamic - Approx)")
        if (date.monthValue == 6 && date.dayOfMonth in 15..20) holidays.add("Eid al-Adha (Islamic - Approx)")
        if (date.monthValue == 5 && date.dayOfMonth in 20..26) holidays.add("Vesak / Buddha Purnima (Buddhist)")
        if (date.monthValue == 4 && date.dayOfMonth in 13..15) holidays.add("Vaisakhi (Sikh)")
        if (date.monthValue == 4 && date.dayOfMonth in 1..10) holidays.add("Mahavir Jayanti (Jain)")

        if (date.dayOfWeek == DayOfWeek.SUNDAY && date.month == Month.MAY && date.dayOfMonth in 8..14) holidays.add("Mother's Day")
        if (date.dayOfWeek == DayOfWeek.SUNDAY && date.month == Month.JUNE && date.dayOfMonth in 15..21) holidays.add("Father's Day")

        return holidays
    }

    fun getHinduFestivals(hData: ClockHinduEngine.PanchangData): List<String> {
        val festivals = mutableListOf<String>()
        val key = "${hData.maas.en.substringBefore(" ")}-${if(hData.paksha.en.contains("Shukla")) "Shukla" else "Krishna"}-${hData.tithiNum}"

        val hinduMap = mapOf(
            "Chaitra-Shukla-1" to listOf("Gudi Padwa", "Ugadi", "Chaitra Navratri Begins", "Cheti Chand"),
            "Chaitra-Shukla-9" to listOf("Rama Navami"),
            "Chaitra-Shukla-15" to listOf("Hanuman Jayanti"),
            "Vaishakha-Shukla-3" to listOf("Akshaya Tritiya"),
            "Vaishakha-Shukla-15" to listOf("Buddha Purnima"),
            "Jyeshtha-Shukla-10" to listOf("Ganga Dussehra"),
            "Jyeshtha-Shukla-11" to listOf("Nirjala Ekadashi"),
            "Ashadha-Shukla-2" to listOf("Jagannath Rathyatra"),
            "Ashadha-Shukla-15" to listOf("Guru Purnima"),
            "Shravana-Shukla-5" to listOf("Nag Panchami"),
            "Shravana-Shukla-15" to listOf("Raksha Bandhan"),
            "Bhadrapada-Krishna-8" to listOf("Krishna Janmashtami"),
            "Bhadrapada-Shukla-4" to listOf("Ganesh Chaturthi"),
            "Ashvina-Shukla-1" to listOf("Sharad Navratri Begins"),
            "Ashvina-Shukla-8" to listOf("Durga Puja (Ashtami)"),
            "Ashvina-Shukla-9" to listOf("Durga Puja (Navami)"),
            "Ashvina-Shukla-10" to listOf("Dussehra / Vijayadashami"),
            "Kartika-Krishna-4" to listOf("Karwa Chauth"),
            "Kartika-Krishna-15" to listOf("Diwali", "Lakshmi Puja"),
            "Kartika-Shukla-1" to listOf("Govardhan Puja"),
            "Kartika-Shukla-2" to listOf("Bhai Dooj"),
            "Margashirsha-Shukla-11" to listOf("Gita Jayanti", "Mokshada Ekadashi"),
            "Phalguna-Krishna-14" to listOf("Maha Shivaratri"),
            "Phalguna-Shukla-15" to listOf("Holi", "Holika Dahan")
        )

        hinduMap[key]?.let { festivals.addAll(it) }

        val isShukla = hData.paksha.en.contains("Shukla")

        if (hData.tithiNum == 11) {
            val ekadashiName = when(hData.maas.en.substringBefore(" ")) {
                "Chaitra" -> if(isShukla) "Kamada Ekadashi" else "Papmochani Ekadashi"
                "Vaishakha" -> if(isShukla) "Mohini Ekadashi" else "Varuthini Ekadashi"
                "Jyeshtha" -> if(isShukla) "Nirjala Ekadashi" else "Apara Ekadashi"
                "Ashadha" -> if(isShukla) "Devshayani Ekadashi" else "Yogini Ekadashi"
                "Shravana" -> if(isShukla) "Shravana Putrada Ekadashi" else "Kamika Ekadashi"
                "Bhadrapada" -> if(isShukla) "Parsva Ekadashi" else "Aja Ekadashi"
                "Ashvina" -> if(isShukla) "Papankusha Ekadashi" else "Indira Ekadashi"
                "Kartika" -> if(isShukla) "Prabodhini Ekadashi" else "Rama Ekadashi"
                "Margashirsha" -> if(isShukla) "Mokshada Ekadashi" else "Utpanna Ekadashi"
                "Pausha" -> if(isShukla) "Pausha Putrada Ekadashi" else "Saphala Ekadashi"
                "Magha" -> if(isShukla) "Jaya Ekadashi" else "Shattila Ekadashi"
                "Phalguna" -> if(isShukla) "Amalaki Ekadashi" else "Vijaya Ekadashi"
                else -> "Ekadashi Vrat"
            }
            if(!festivals.contains(ekadashiName)) festivals.add(ekadashiName)
        }

        if (hData.tithiNum == 13) festivals.add("Pradosh Vrat")
        if (hData.tithiNum == 4 && !isShukla) festivals.add("Sankashti Chaturthi")
        if (hData.tithiNum == 4 && isShukla && !festivals.contains("Ganesh Chaturthi")) festivals.add("Vinayaka Chaturthi")
        if (hData.tithiNum == 15 && isShukla && festivals.none { it.contains("Purnima") }) festivals.add("Purnima Vrat")
        if (hData.tithiNum == 15 && !isShukla && festivals.none { it.contains("Amavasya") }) festivals.add("Amavasya (Pitru Tarpan)")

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

    // Top Level Tabs (Clock vs Calendar)
    var mainTab by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }

    val hinduData = remember(currentDate, sunrise, sunset) {
        ClockHinduEngine.getFullPanchang(context, currentDate, sunrise, sunset)
    }

    val festivalList = remember(hinduData) {
        HolidayEngine.getHinduFestivals(hinduData)
    }

    val festivalStr = if (festivalList.isEmpty()) null else festivalList.joinToString(", ")

    LaunchedEffect(Unit) {
        updateSunTimes()
        requestLocationUpdate()
        while (true) {
            if (LocalTime.now().hour == 0 && LocalTime.now().minute == 0 && LocalTime.now().second == 0) {
                currentDate = LocalDate.now()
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

            // --- HEADER & LOCATION ---
            item {
                Spacer(Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("COSMIC CHRONOMETER", fontSize = 11.sp, color = theme.secondaryText, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                        Text("ब्रह्मांड कालमापक", fontSize = 10.sp, color = theme.secondaryText, letterSpacing = 1.sp)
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

            // --- TOP LEVEL TABS (TEXT ONLY) ---
            item {
                TabRow(
                    selectedTabIndex = mainTab,
                    containerColor = theme.background,
                    contentColor = theme.accent,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[mainTab]),
                            color = theme.accent
                        )
                    }
                ) {
                    Tab(
                        selected = mainTab == 0,
                        onClick = { mainTab = 0 },
                        text = { Text("COSMIC CLOCK", fontWeight = FontWeight.Bold, color = if(mainTab == 0) theme.accent else theme.secondaryText) }
                    )
                    Tab(
                        selected = mainTab == 1,
                        onClick = { mainTab = 1 },
                        text = { Text("VEDIC CALENDAR", fontWeight = FontWeight.Bold, color = if(mainTab == 1) theme.accent else theme.secondaryText) }
                    )
                }
                Spacer(Modifier.height(24.dp))
            }

            // ==========================================
            // CLOCK TAB (Time, Panchang & Eras)
            // ==========================================
            if (mainTab == 0) {
                item { TickingLiveSection(currentDate, sunrise, sunset, theme) }

                item {
                    Spacer(Modifier.height(32.dp))
                    HorizontalDivider(color = theme.border)
                    Spacer(Modifier.height(24.dp))
                    Text("Complete Vedic Time Hierarchy\nसंपूर्ण वैदिक समय पदानुक्रम", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(16.dp))

                    SectionHeader("Important Muhurtas\nमहत्वपूर्ण मुहूर्त", Icons.Default.AccessTime, theme)
                    ReferenceGridCard(CosmicConstants.muhurtaList, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Prahars\nप्रहर", Icons.Default.Schedule, theme)
                    ReferenceGridCard(CosmicConstants.praharList, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Micro Units (Sukshma Kaal)\nसूक्ष्म काल", Icons.Default.HourglassEmpty, theme)
                    ExpandedMicroUnitsCard(theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("The Yuga Cycle\nचतुर्युग", Icons.Default.AllInclusive, theme)
                    YugaCard(currentDate, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Cosmic Cycles (Kalpa)\nकल्प", Icons.Default.Autorenew, theme)
                    CosmicCycleCard(theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Divine Hierarchy (Mahakaal)\nमहाकाल", Icons.Default.Spa, theme)
                    DivineHierarchyCard(theme)
                    Spacer(Modifier.height(32.dp))
                }
            }
            // ==========================================
            // CALENDAR TAB (Calendars, Astrology & Cosmology)
            // ==========================================
            else {
                item {
                    DailySpiritualCard(hinduData, festivalStr, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Daily Panchang Snapshot\nदैनिक पंचांग सारांश", Icons.Default.AutoAwesome, theme)
                    FullPanchangGrid(sunrise, sunset, hinduData, theme)
                    Spacer(Modifier.height(32.dp))
                    HorizontalDivider(color = theme.border)
                    Spacer(Modifier.height(24.dp))
                }

                item {
                    Text("Cosmic Calendars\nब्रह्मांडीय कैलेंडर", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(16.dp))

                    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
                        Column(Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
                            TabRow(
                                selectedTabIndex = selectedCalTabIndex,
                                containerColor = CalBg,
                                contentColor = if(selectedCalTabIndex == 0) ModernBlue else VedicSaffron,
                                indicator = { tabPositions -> TabRowDefaults.SecondaryIndicator(Modifier.tabIndicatorOffset(tabPositions[selectedCalTabIndex]), color = if(selectedCalTabIndex == 0) ModernBlue else VedicSaffron) }
                            ) {
                                Tab(selected = selectedCalTabIndex == 0, onClick = { selectedCalTabIndex = 0 }, text = { Text("Modern", fontWeight = FontWeight.Bold, color = theme.primaryText) })
                                Tab(selected = selectedCalTabIndex == 1, onClick = { selectedCalTabIndex = 1 }, text = { Text("Vedic", fontWeight = FontWeight.Bold, color = theme.primaryText) })
                            }

                            CalendarHeader(
                                calendarViewDate, selectedCalTabIndex == 1, theme,
                                onTitleClick = { showDatePicker = true },
                                onPrevMonth = { calendarViewDate = calendarViewDate.minusMonths(1) },
                                onNextMonth = { calendarViewDate = calendarViewDate.plusMonths(1) }
                            )

                            WeekdayHeader(theme)

                            if (selectedCalTabIndex == 0) {
                                ModernCalendarGrid(calendarViewDate, selectedCalDate, currentDate, theme) { selectedCalDate = it }
                                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = theme.border)
                                ModernDetailPanel(selectedCalDate, theme)
                            } else {
                                VedicCalendarGrid(calendarViewDate, selectedCalDate, currentDate, theme, context) { selectedCalDate = it }
                                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = theme.border)
                                VedicDetailPanel(selectedCalDate, context, theme)
                            }
                        }
                    }
                    Spacer(Modifier.height(32.dp))
                    HorizontalDivider(color = theme.border)
                    Spacer(Modifier.height(24.dp))
                }

                item {
                    Text("Vedic Astrology\nवैदिक ज्योतिष", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(24.dp))
                    SectionHeader("Live Planetary Positions\nग्रह गोचर", Icons.Default.Public, theme)
                    PlanetPositionCard(hinduData.planets, theme)
                    Spacer(Modifier.height(24.dp))
                }

                item {
                    SectionHeader("Current Vimshottari Dasha\nविंशोत्तरी दशा", Icons.Default.HourglassBottom, theme)
                    DashaCard(hinduData.currentDasha, theme)
                    Spacer(Modifier.height(32.dp))
                    HorizontalDivider(color = theme.border)
                    Spacer(Modifier.height(24.dp))
                }

                // --- CALENDAR REFERENCE GRIDS ---
                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        label = { Text("Search Reference Data...", color = theme.secondaryText) },
                        leadingIcon = { Icon(Icons.Default.Search, null, tint = theme.secondaryText) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = theme.surface, unfocusedContainerColor = theme.surface,
                            focusedTextColor = theme.primaryText, unfocusedTextColor = theme.primaryText
                        )
                    )
                    Spacer(Modifier.height(24.dp))
                }

                val filterText = searchQuery.lowercase()

                item {
                    SectionHeader("Vara (Weekdays)\nवार", Icons.Default.Today, theme)
                    ReferenceGridCard(CosmicConstants.varaList.filter { it.en.lowercase().contains(filterText) || it.hi.contains(filterText) }, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Paksha (Moon Phases)\nपक्ष", Icons.Default.NightsStay, theme)
                    ReferenceGridCard(CosmicConstants.pakshaList.filter { it.en.lowercase().contains(filterText) || it.hi.contains(filterText) }, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("15 Tithis (Lunar Days)\n१५ तिथियाँ", Icons.Default.CalendarToday, theme)
                    ReferenceGridCard(CosmicConstants.tithiList.filter { it.en.lowercase().contains(filterText) || it.hi.contains(filterText) }, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Maas (Lunar Months)\nमास", Icons.Default.DateRange, theme)
                    ReferenceGridCard(CosmicConstants.maasList.filter { it.en.lowercase().contains(filterText) || it.hi.contains(filterText) }, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Ritu (Seasons)\nऋतु", Icons.Default.WbSunny, theme)
                    ReferenceGridCard(CosmicConstants.rituList.filter { it.en.lowercase().contains(filterText) || it.hi.contains(filterText) }, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Samvatsara (60-Year Cycle)\nसंवत्सर (६० वर्षीय चक्र)", Icons.Default.HistoryEdu, theme)
                    ReferenceGridCard(CosmicConstants.samvatsaraList.filter { it.en.lowercase().contains(filterText) || it.hi.contains(filterText) }, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("Ayanas\nअयन", Icons.Default.CompareArrows, theme)
                    ReferenceGridCard(CosmicConstants.ayanaList.filter { it.en.lowercase().contains(filterText) || it.hi.contains(filterText) }, theme)
                    Spacer(Modifier.height(24.dp))

                    SectionHeader("10 Directions (Dasha Disha)\nदश दिशाएँ", Icons.Default.Explore, theme)
                    ReferenceGridCard(CosmicConstants.dishaList.filter { it.en.lowercase().contains(filterText) || it.hi.contains(filterText) }, theme)
                    Spacer(Modifier.height(32.dp))

                    HorizontalDivider(color = theme.border)
                    Spacer(Modifier.height(24.dp))
                    Text("Traditional Puranic Cosmology\nपौराणिक ब्रह्मांड विज्ञान", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = theme.primaryText, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(16.dp))
                }

                items(items = CosmicData.lokas) { loka ->
                    LokaDetailedCard(loka, theme)
                    Spacer(Modifier.height(16.dp))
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

// ==========================================
// TICKING ISOLATION (Solves Recomposition Lag)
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
                Text("Standard Time\nमानक समय", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = theme.secondaryText, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(16.dp))
                ModernClock(time = currentTime, size = 150.dp, theme = theme)
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = currentTime.format(DateTimeFormatter.ofPattern("hh:mm:ss a")), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Vedic Time\nवैदिक समय", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = theme.secondaryText, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(16.dp))
                VedicClock(time = currentTime, praharAngle = vedicTimeData.praharAngle, muhurtaAngle = vedicTimeData.muhurtaAngle, size = 150.dp, theme = theme)
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = vedicTimeData.praharName.en, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
                Text(text = vedicTimeData.praharName.hi, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = theme.secondaryText)
            }
        }
        Spacer(Modifier.height(40.dp))
        LiveVedicDashboard(vedicTimeData, theme)
    }
}

// ==========================================
// UI SUB-COMPONENTS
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

@Composable
fun DashaCard(dasha: DashaData, theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Mahadasha", fontSize = 12.sp, color = theme.secondaryText)
                    Text(dasha.mahadasha, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Antardasha", fontSize = 12.sp, color = theme.secondaryText)
                    Text(dasha.antardasha, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
                }
            }
            Spacer(Modifier.height(16.dp))
            LinearProgressIndicator(progress = { dasha.progress }, modifier = Modifier.fillMaxWidth().height(8.dp), color = VedicSaffron, trackColor = theme.background)
            Spacer(Modifier.height(8.dp))
            Text(String.format("%.1f Years Remaining in Mahadasha", dasha.yearsRemaining), fontSize = 12.sp, color = theme.secondaryText, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarHeader(viewDate: LocalDate, isVedic: Boolean, theme: ModernThemeColors, onTitleClick: () -> Unit, onPrevMonth: () -> Unit, onNextMonth: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable { onTitleClick() }.padding(8.dp)) {
            if (isVedic) {
                val hData = ClockHinduEngine.getFullPanchang(LocalContext.current, viewDate.withDayOfMonth(15), LocalTime.of(6,0), LocalTime.of(18,0))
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
    Row(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
        listOf("S", "M", "T", "W", "T", "F", "S").forEach { day ->
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Text(text = day, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = if (day == "S") Color.Red.copy(alpha = 0.7f) else theme.secondaryText, textAlign = TextAlign.Center)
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
                .background(if (isSelected) ModernBlue else if (isToday) theme.border else Color.Transparent)
                .clickable { onDateClick(date) }
        ) {
            Text(
                text = "${date.dayOfMonth}",
                fontSize = 16.sp,
                fontWeight = if (isSelected || isToday) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) Color.White else if (isToday) ModernBlue else theme.primaryText
            )
            if (holidays.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 6.dp)
                        .size(4.dp)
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
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("${date.dayOfMonth}", fontSize = 36.sp, color = ModernBlue, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(16.dp))
            Column {
                Text(date.dayOfWeek.getDisplayName(java.time.format.TextStyle.FULL, Locale.ENGLISH), fontSize = 18.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
                Text("${date.month.getDisplayName(java.time.format.TextStyle.FULL, Locale.ENGLISH)} ${date.year}", fontSize = 14.sp, color = theme.secondaryText)
            }
        }
        Spacer(Modifier.height(16.dp))
        if (holidays.isEmpty()) {
            Text("No official world holidays on this date.", color = theme.secondaryText, fontStyle = FontStyle.Italic)
        } else {
            Text("Official & Global Events:", fontWeight = FontWeight.Bold, color = theme.primaryText, modifier = Modifier.padding(bottom = 8.dp))
            holidays.forEach { event ->
                EventChip("🌍 $event", ModernHolidayColor)
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun VedicCalendarGrid(viewDate: LocalDate, selectedDate: LocalDate, today: LocalDate, theme: ModernThemeColors, context: Context, onDateClick: (LocalDate) -> Unit) {
    CalendarGridSkeleton(viewDate, selectedDate, today, onDateClick) { date, isSelected, isToday ->
        val hData = ClockHinduEngine.getFullPanchang(context, date, LocalTime.of(6,0), LocalTime.of(18,0))
        val festivals = HolidayEngine.getHinduFestivals(hData)
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(if (isSelected) VedicSaffron else if (isToday) theme.border else Color.Transparent)
                .clickable { onDateClick(date) }
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Text(
                    text = "${date.dayOfMonth}",
                    fontSize = 11.sp,
                    color = if (isSelected) Color.White.copy(0.9f) else theme.secondaryText
                )
                Text(
                    text = hData.tithiShort,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) Color.White else if(festivals.isNotEmpty()) VedicFestivalColor else theme.primaryText
                )
            }
            if (festivals.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 4.dp)
                        .size(4.dp)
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
    val hData = ClockHinduEngine.getFullPanchang(context, date, sunTimes.first, sunTimes.second)
    val festival = HolidayEngine.getHinduFestivals(hData)

    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(hData.tithiShort, fontSize = 36.sp, color = VedicSaffron, fontWeight = FontWeight.Bold)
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
        Spacer(Modifier.height(16.dp))

        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) { LabelValue("Paksha\nपक्ष", "${hData.paksha.en}\n${hData.paksha.hi}", theme) }
            Column(Modifier.weight(1f)) { LabelValue("Nakshatra\nनक्षत्र", "${hData.nakshatraName}", theme) }
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) { LabelValue("Karana\nकरण", "${hData.karana.en}\n${hData.karana.hi}", theme) }
            Column(Modifier.weight(1f)) { LabelValue("Vara\nवार", "${hData.vara.en}\n${hData.vara.hi}", theme) }
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) { LabelValue("Sunrise\nसूर्योदय", sunTimes.first.format(DateTimeFormatter.ofPattern("hh:mm a")), theme) }
            Column(Modifier.weight(1f)) { LabelValue("Sunset\nसूर्यास्त", sunTimes.second.format(DateTimeFormatter.ofPattern("hh:mm a")), theme) }
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) { LabelValue("Moonrise\nचन्द्रोदय", hData.moonrise, theme) }
            Column(Modifier.weight(1f)) { LabelValue("Moonset\nचन्द्रास्त", hData.moonset, theme) }
        }

        Spacer(Modifier.height(16.dp))
        if (festival.isEmpty()) {
            Text("No major Hindu festivals on this tithi.", color = theme.secondaryText, fontStyle = FontStyle.Italic)
        } else {
            Text("Vedic Festivals & Vrats:", fontWeight = FontWeight.Bold, color = theme.primaryText, modifier = Modifier.padding(bottom = 8.dp))
            festival.forEach { evt ->
                EventChip("🕉️ $evt", VedicFestivalColor)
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

    Column(Modifier.fillMaxWidth()) {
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
        Text(label, fontSize = 11.sp, color = theme.secondaryText)
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = theme.primaryText)
    }
}

@Composable
fun EventChip(text: String, color: Color) {
    Surface(color = color.copy(alpha = 0.1f), shape = RoundedCornerShape(8.dp)) {
        Text(text = text, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), color = color, fontWeight = FontWeight.Bold, fontSize = 14.sp)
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
        Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = theme.surface), modifier = Modifier.fillMaxWidth().height(400.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text(text = if (step == 0) "Select Year" else "Select Month ($selectedYear)", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = theme.primaryText, modifier = Modifier.padding(bottom = 16.dp))
                HorizontalDivider(color = theme.border)

                if (step == 0) {
                    LazyVerticalGrid(columns = GridCells.Fixed(4), state = listState, modifier = Modifier.weight(1f)) {
                        items(years) { year ->
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(4.dp).height(40.dp).clip(RoundedCornerShape(8.dp)).background(if (year == selectedYear) ModernBlue else Color.Transparent).clickable { selectedYear = year; step = 1 }) {
                                Text(text = "$year", color = if (year == selectedYear) Color.White else theme.primaryText, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                } else {
                    LazyVerticalGrid(columns = GridCells.Fixed(3), modifier = Modifier.weight(1f)) {
                        items(Month.values()) { month ->
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp).height(50.dp).clip(RoundedCornerShape(8.dp)).border(1.dp, theme.border, RoundedCornerShape(8.dp)).clickable { onDateSelected(LocalDate.of(selectedYear, month, 1)) }) {
                                Text(text = month.getDisplayName(java.time.format.TextStyle.SHORT, Locale.ENGLISH), fontWeight = FontWeight.Bold, color = theme.primaryText)
                            }
                        }
                    }
                }

                if (step == 1) {
                    TextButton(onClick = { step = 0 }, modifier = Modifier.align(Alignment.End)) {
                        Text("Back", color = ModernBlue)
                    }
                }
            }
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
fun ReferenceGridCard(items: List<CosmicTerm>, theme: ModernThemeColors) {
    if (items.isEmpty()) {
        Text("No results found.", color = theme.secondaryText, modifier = Modifier.padding(12.dp))
        return
    }

    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(12.dp)) {
            items.chunked(2).forEach { rowItems ->
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    rowItems.forEach { item ->
                        Box(modifier = Modifier.weight(1f).background(theme.background, RoundedCornerShape(6.dp)).padding(8.dp)) {
                            Column {
                                Text(item.en, style = MaterialTheme.typography.bodySmall, color = theme.primaryText, fontWeight = FontWeight.SemiBold)
                                Text(item.hi, fontSize = 11.sp, color = theme.secondaryText)
                            }
                        }
                    }
                    if (rowItems.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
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

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun VedicClock(time: LocalTime, praharAngle: Float, muhurtaAngle: Float, size: Dp, theme: ModernThemeColors) {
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
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border), shape = RoundedCornerShape(24.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                Column {
                    Text(data.praharName.en.uppercase(), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = theme.primaryText, letterSpacing = 1.sp)
                    Text("${data.praharName.hi} (Prahar ${data.praharIndex})", fontSize = 11.sp, color = theme.secondaryText)
                }
                Text("${(data.praharProgress * 100).toInt()}%", fontSize = 24.sp, fontWeight = FontWeight.Light, color = theme.primaryText)
            }
            Spacer(Modifier.height(12.dp))
            LinearProgressIndicator(progress = { data.praharProgress.toFloat() }, modifier = Modifier.fillMaxWidth().height(8.dp), color = theme.primaryText, trackColor = theme.background)
            Spacer(Modifier.height(8.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(data.praharStart.format(DateTimeFormatter.ofPattern("hh:mm a")), fontSize = 11.sp, color = theme.secondaryText)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Elapsed: ${data.elapsedInPrahar}", fontSize = 11.sp, color = theme.primaryText, fontWeight = FontWeight.Medium)
                    Text("Hora: ${data.currentHora}", fontSize = 10.sp, color = VedicSaffron, fontWeight = FontWeight.Bold)
                }
                Text(data.praharEnd.format(DateTimeFormatter.ofPattern("hh:mm a")), fontSize = 11.sp, color = theme.secondaryText)
            }

            HorizontalDivider(Modifier.padding(vertical = 16.dp), color = theme.border)

            Text("Full Day Hora Sequence", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = theme.secondaryText, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))

            LazyRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(data.allHoras) { hora ->
                    val bgColor = if (hora.isCurrent) VedicSaffron else theme.background
                    val txtColor = if (hora.isCurrent) Color.White else theme.primaryText
                    Box(modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(bgColor).border(1.dp, theme.border, RoundedCornerShape(8.dp)).padding(8.dp)) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(hora.name.substringBefore(" "), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = txtColor)
                            Text(hora.startTime.format(DateTimeFormatter.ofPattern("HH:mm")), fontSize = 10.sp, color = txtColor.copy(alpha=0.7f))
                        }
                    }
                }
            }

            HorizontalDivider(Modifier.padding(vertical = 20.dp), color = theme.border)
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
        CircularProgressIndicator(progress = { value.toFloat() / max.toFloat() }, modifier = Modifier.fillMaxSize(), color = theme.primaryText, trackColor = theme.background, strokeWidth = 4.dp)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("$value", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = theme.primaryText)
            Text(term.en, fontSize = 9.sp, color = theme.secondaryText, letterSpacing = 1.sp, fontWeight = FontWeight.Bold)
            Text(term.hi, fontSize = 8.sp, color = theme.secondaryText)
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
fun ExpandedMicroUnitsCard(theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            MicroUnitRow("Paramanu\nपरमाणु", "26.3 µs", "Base Particle of Time", "Bhagavata Purana", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            MicroUnitRow("Truti\nत्रुटि", "78.9 µs", "3 Paramanus", "Bhagavata Purana", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            MicroUnitRow("Lava\nलव", "0.5 sec", "Wait of 1 teardrop", "Surya Siddhanta", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            MicroUnitRow("Nimesha\nनिमेष", "0.213 sec", "Time to blink an eye", "Vedanga Jyotisha", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            MicroUnitRow("Kashtha\nकाष्ठा", "3.2 sec", "15 Nimeshas", "Vishnu Purana", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            MicroUnitRow("Kala\nकला", "1.6 mins", "30 Kashthas", "Surya Siddhanta", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            MicroUnitRow("Muhurta\nमुहूर्त", "48 mins", "30 Kalas", "Vedanga Jyotisha", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            MicroUnitRow("Ghati\nघटी", "24 mins", "1/60th of a day", "Traditional Panchang", theme)
        }
    }
}

@Composable
fun MicroUnitRow(titleHeader: String, value: String, desc: String, source: String, theme: ModernThemeColors) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(titleHeader, fontWeight = FontWeight.Bold, color = theme.primaryText, fontSize = 13.sp, lineHeight = 16.sp)
            Text(value, fontWeight = FontWeight.Bold, color = theme.primaryText, fontSize = 13.sp)
        }
        Spacer(Modifier.height(4.dp))
        Text(desc, style = MaterialTheme.typography.bodySmall, color = theme.secondaryText)
        Text("Source: $source", style = MaterialTheme.typography.bodySmall, color = VedicSaffron, fontSize = 9.sp)
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun YugaCard(date: LocalDate, theme: ModernThemeColors) {
    val kaliStartYear = -3101
    val elapsedKali = date.year - kaliStartYear
    val remainingKali = 432000 - elapsedKali

    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("1 Mahayuga = 4.32 Million Years\n१ महायुग = ४३.२ लाख वर्ष", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = theme.primaryText, lineHeight = 20.sp)

            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = theme.border)
            YugaRow("Satya Yuga\nसत्य युग", "1,728,000 Yrs", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            YugaRow("Treta Yuga\nत्रेता युग", "1,296,000 Yrs", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            YugaRow("Dwapara\nद्वापर युग", "864,000 Yrs", theme)
            HorizontalDivider(Modifier.padding(vertical = 8.dp), color = theme.border)
            YugaRow("Kali Yuga\nकलि युग", "432,000 Yrs", theme)

            Box(Modifier.fillMaxWidth().padding(top=12.dp).background(theme.border.copy(0.3f), RoundedCornerShape(8.dp)).padding(12.dp)) {
                Column {
                    Text("Current Epoch: Kali Yuga\nवर्तमान युग: कलियुग", fontWeight = FontWeight.Bold, color = VedicSaffron, lineHeight = 16.sp)
                    Spacer(Modifier.height(6.dp))
                    Text("Started: 3102 BCE", fontSize = 12.sp, color = theme.secondaryText)
                    Text("Years Elapsed: $elapsedKali", fontSize = 12.sp, color = theme.primaryText)
                    Text("Years Remaining: $remainingKali", fontSize = 12.sp, color = theme.primaryText)
                }
            }
        }
    }
}

@Composable
fun YugaRow(labelHeader: String, value: String, theme: ModernThemeColors) {
    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(labelHeader, color = theme.primaryText, fontWeight = FontWeight.Bold, fontSize = 13.sp, lineHeight = 16.sp)
        Text(value, color = theme.primaryText, fontWeight = FontWeight.Bold, fontSize = 13.sp)
    }
}

@Composable
fun CosmicCycleCard(theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("1 Kalpa (Day of Brahma)\n१ कल्प (ब्रह्मा का दिन)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = theme.primaryText, lineHeight = 20.sp)
            Spacer(Modifier.height(4.dp))
            Text("4.32 Billion Years", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = theme.primaryText)
            Text("1000 Mahayugas. Universe exists during this day.", fontSize = 12.sp, color = theme.secondaryText)

            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = theme.border)

            Text("Life of Brahma\nब्रह्मा की आयु", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = theme.primaryText, lineHeight = 20.sp)
            Spacer(Modifier.height(4.dp))
            Text("311.04 Trillion Years", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = theme.primaryText)
        }
    }
}

@Composable
fun DivineHierarchyCard(theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border), shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.Spa, null, tint = theme.primaryText, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(16.dp))
                Column {
                    Text("Lord Maha-Vishnu\nभगवान महा-विष्णु", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = theme.primaryText, lineHeight = 20.sp)
                    Spacer(Modifier.height(4.dp))
                    Text("1 Breath = Life of Brahma (311.04 Trillion Yrs)", fontSize = 12.sp, color = theme.secondaryText)
                }
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 20.dp), color = theme.border)
            Row(verticalAlignment = Alignment.Top) {
                Icon(Icons.Default.AllInclusive, null, tint = theme.primaryText, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(16.dp))
                Column {
                    Text("Lord Shiva (Sadashiva)\nभगवान शिव (सदाशिव)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = theme.primaryText, lineHeight = 20.sp)
                    Spacer(Modifier.height(4.dp))
                    Text("Time Dilation Limit: Infinite. Universes appear and disappear in a blink.", fontSize = 12.sp, color = theme.secondaryText)
                }
            }
        }
    }
}

@Composable
fun LokaDetailedCard(loka: LokaScale, theme: ModernThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = theme.surface), border = BorderStroke(1.dp, theme.border)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(loka.nameEn, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = theme.primaryText)
            Text(loka.nameHi, fontSize = 11.sp, color = theme.secondaryText, modifier = Modifier.padding(bottom = 4.dp))
            Text(loka.descEn, fontSize = 12.sp, color = theme.primaryText)
            Text(loka.descHi, fontSize = 10.sp, color = theme.secondaryText)
            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = theme.border)
            loka.forward.forEach { LokaDataRow(it, theme) }
            HorizontalDivider(Modifier.padding(vertical = 4.dp), color = theme.border.copy(0.3f))
            loka.inverse.forEach { LokaDataRow(it, theme) }
        }
    }
}

@Composable
fun LokaDataRow(data: TimeMapping, theme: ModernThemeColors) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(data.fromEn, fontWeight = if(data.isLifeSpan) FontWeight.Bold else FontWeight.Medium, fontSize = 12.sp, color = theme.primaryText)
            Text(data.fromHi, fontSize = 9.sp, color = theme.secondaryText)
        }
        Text(data.toEn, Modifier.weight(1f), fontSize = 12.sp, color = theme.primaryText)
    }
}