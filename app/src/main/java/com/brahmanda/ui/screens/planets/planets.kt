package com.brahmanda.ui.screens.planets

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ==========================================
// THEME & COLORS (System Theme Aware)
// ==========================================

data class PlanetsThemeColors(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val textMain: Color,
    val textSecondary: Color,
    val accentScience: Color,
    val accentVedic: Color,
    val divider: Color
)

@Composable
fun getPlanetsThemeColors(): PlanetsThemeColors {
    val isDark = isSystemInDarkTheme()
    return PlanetsThemeColors(
        background = if (isDark) Color(0xFF0A0E17) else Color(0xFFF4F6F9),
        surface = if (isDark) Color(0xFF151A28) else Color(0xFFFFFFFF),
        surfaceVariant = if (isDark) Color(0xFF222B3E) else Color(0xFFE9EDF4),
        textMain = if (isDark) Color(0xFFE2E8F0) else Color(0xFF1E293B),
        textSecondary = if (isDark) Color(0xFFA0AEC0) else Color(0xFF4A5568),
        accentScience = if (isDark) Color(0xFF00B5D8) else Color(0xFF00838F), // Cyan
        accentVedic = if (isDark) Color(0xFFF6AD55) else Color(0xFFD97706),   // Orange/Gold
        divider = if (isDark) Color(0xFF2D3748) else Color(0xFFE2E8F0)
    )
}

// ==========================================
// DATA MODELS
// ==========================================

data class CelestialObject(
    val nameEn: String,
    val nameHi: String,
    val type: String,
    val specsEn: String,
    val specsHi: String,
    val descEn: String,
    val descHi: String,
    val icon: ImageVector,
    val iconTint: Color
)

// ==========================================
// REPOSITORIES: MODERN ASTRONOMY
// ==========================================

val modernAstronomyData = listOf(
    CelestialObject(
        "Sun", "सूर्य", "Star",
        "Center of the Solar System", "सौर मंडल का केंद्र",
        "The Sun is a G-type main-sequence star. It contains 99.8% of the mass in the Solar System. It drives Earth's weather, ocean currents, seasons, and climate.",
        "सूर्य एक जी-प्रकार का मुख्य अनुक्रम तारा है। सौर मंडल का 99.8% द्रव्यमान इसी में है। यह पृथ्वी के मौसम, महासागरीय धाराओं, ऋतुओं और जलवायु को नियंत्रित करता है।",
        Icons.Default.WbSunny, Color(0xFFFFC107)
    ),
    CelestialObject(
        "Mercury ☿", "बुध", "Terrestrial / Rocky Planet (1st)",
        "Dist: ~57.9M km | Dia: ~4,879 km | Year: ~88 Earth days | Moons: 0",
        "दूरी: ~5.79 करोड़ किमी | व्यास: ~4,879 किमी | वर्ष: ~88 दिन | चंद्रमा: 0",
        "Mercury is the smallest major planet and the closest to the Sun. It has a heavily cratered surface and experiences extreme temperature fluctuations.",
        "बुध सबसे छोटा प्रमुख ग्रह है और सूर्य के सबसे करीब है। इसकी सतह पर बहुत सारे क्रेटर हैं और यहाँ अत्यधिक तापमान में उतार-चढ़ाव होता है।",
        Icons.Default.Circle, Color(0xFF9E9E9E)
    ),
    CelestialObject(
        "Venus ♀", "शुक्र", "Terrestrial / Rocky Planet (2nd)",
        "Dist: ~108.2M km | Dia: ~12,104 km | Year: ~224.7 Earth days | Moons: 0",
        "दूरी: ~10.82 करोड़ किमी | व्यास: ~12,104 किमी | वर्ष: ~224.7 दिन | चंद्रमा: 0",
        "Venus has an extremely dense CO₂-rich atmosphere and a powerful runaway greenhouse effect, making its surface the hottest of all the planets.",
        "शुक्र का वायुमंडल अत्यंत सघन और कार्बन डाइऑक्साइड (CO₂) से भरपूर है, जिसके शक्तिशाली ग्रीनहाउस प्रभाव के कारण इसकी सतह सभी ग्रहों में सबसे गर्म है।",
        Icons.Default.Circle, Color(0xFFFFB74D)
    ),
    CelestialObject(
        "Earth 🌍", "पृथ्वी", "Terrestrial / Rocky Planet (3rd)",
        "Dist: ~149.6M km | Dia: ~12,742 km | Year: ~365.25 days | Moons: 1",
        "दूरी: ~14.96 करोड़ किमी | व्यास: ~12,742 किमी | वर्ष: ~365.25 दिन | चंद्रमा: 1",
        "Earth is currently the only world known to support life, featuring liquid water oceans, an oxygen-rich atmosphere, and active plate tectonics.",
        "वर्तमान में पृथ्वी एकमात्र ऐसा ज्ञात ग्रह है जहाँ जीवन है। इसमें तरल पानी के महासागर, ऑक्सीजन युक्त वायुमंडल और सक्रिय टेक्टोनिक प्लेट्स हैं।",
        Icons.Default.Public, Color(0xFF4FC3F7)
    ),
    CelestialObject(
        "Mars 🔴", "मंगल", "Terrestrial / Rocky Planet (4th)",
        "Dist: ~227.9M km | Dia: ~6,779 km | Year: ~687 Earth days | Moons: 2 (Phobos, Deimos)",
        "दूरी: ~22.79 करोड़ किमी | व्यास: ~6,779 किमी | वर्ष: ~687 दिन | चंद्रमा: 2 (फोबोस, डीमोस)",
        "Known as the Red Planet due to iron oxide on its surface. Mars preserves evidence of ancient rivers, lakes, and possibly longer-lived habitable environments in its past.",
        "सतह पर आयरन ऑक्साइड के कारण इसे लाल ग्रह कहा जाता है। मंगल पर प्राचीन नदियों, झीलों और अतीत में रहने योग्य वातावरण के प्रमाण सुरक्षित हैं।",
        Icons.Default.Circle, Color(0xFFE64A19)
    ),
    CelestialObject(
        "Ceres", "सीरीज़", "Official Dwarf Planet (Asteroid Belt)",
        "Between Mars & Jupiter | Dia: ~940 km | Moons: 0",
        "मंगल और बृहस्पति के बीच | व्यास: ~940 किमी | चंद्रमा: 0",
        "Ceres is the largest object in the asteroid belt and the only officially recognized dwarf planet in the inner Solar System. It was visited by NASA's Dawn spacecraft.",
        "सीरीज़ क्षुद्रग्रह बेल्ट की सबसे बड़ी वस्तु है और आंतरिक सौर मंडल का एकमात्र आधिकारिक रूप से मान्यता प्राप्त बौना ग्रह (Dwarf Planet) है। नासा के डॉन (Dawn) अंतरिक्ष यान ने इसका दौरा किया था।",
        Icons.Default.TripOrigin, Color(0xFFBCAAA4)
    ),
    CelestialObject(
        "Jupiter ♃", "बृहस्पति", "Gas Giant (5th)",
        "Dist: ~778M km | Dia: ~139,820 km | Year: ~11.86 Earth yrs | Moons: Many",
        "दूरी: ~77.8 करोड़ किमी | व्यास: ~1,39,820 किमी | वर्ष: ~11.86 पृथ्वी वर्ष | चंद्रमा: कई",
        "Jupiter is the largest planet in the Solar System. It features the Great Red Spot, a powerful magnetic field, faint rings, and major moons including Io, Europa, Ganymede, and Callisto.",
        "बृहस्पति सौर मंडल का सबसे बड़ा ग्रह है। इसमें ग्रेट रेड स्पॉट, एक शक्तिशाली चुंबकीय क्षेत्र, धुंधले छल्ले और आयो, यूरोपा, गेनीमेड व कैलिस्टो जैसे प्रमुख चंद्रमा हैं।",
        Icons.Default.Circle, Color(0xFFFFCC80)
    ),
    CelestialObject(
        "Saturn ♄", "शनि", "Gas Giant (6th)",
        "Dist: ~1.43B km | Dia: ~116,460 km | Year: ~29.45 Earth yrs | Moons: Many",
        "दूरी: ~1.43 अरब किमी | व्यास: ~1,16,460 किमी | वर्ष: ~29.45 पृथ्वी वर्ष | चंद्रमा: कई",
        "Famous for its spectacular ring system primarily composed of water ice mixed with rock. Key moons include Titan (with a dense atmosphere) and Enceladus.",
        "यह मुख्य रूप से पानी की बर्फ और चट्टानों से बने अपने शानदार छल्लों के लिए प्रसिद्ध है। इसके प्रमुख चंद्रमाओं में टाइटन (घने वायुमंडल के साथ) और एन्सेलाडस शामिल हैं।",
        Icons.Default.Circle, Color(0xFFFFE082)
    ),
    CelestialObject(
        "Uranus ♅", "अरुण", "Ice Giant (7th)",
        "Dist: ~2.87B km | Dia: ~50,724 km | Year: ~84 Earth yrs | Moons: Many",
        "दूरी: ~2.87 अरब किमी | व्यास: ~50,724 किमी | वर्ष: ~84 पृथ्वी वर्ष | चंद्रमा: कई",
        "Uranus has an extreme axial tilt of roughly 98°, causing it to rotate almost on its side. This gives it highly unusual seasonal geometry.",
        "अरुण (यूरेनस) का अक्षीय झुकाव लगभग 98° है, जिसके कारण यह लगभग अपनी करवट पर घूमता है। इससे इसकी मौसमी ज्यामिति बेहद असामान्य हो जाती है।",
        Icons.Default.Circle, Color(0xFF80DEEA)
    ),
    CelestialObject(
        "Neptune ♆", "वरुण", "Ice Giant (8th)",
        "Dist: ~4.50B km | Dia: ~49,244 km | Year: ~164.8 Earth yrs | Moons: Many",
        "दूरी: ~4.50 अरब किमी | व्यास: ~49,244 किमी | वर्ष: ~164.8 पृथ्वी वर्ष | चंद्रमा: कई",
        "The farthest officially recognized planet from the Sun. Neptune has extremely fast atmospheric winds and features the large moon Triton.",
        "सूर्य से सबसे दूर का आधिकारिक रूप से मान्यता प्राप्त ग्रह। वरुण (नेप्च्यून) में अत्यंत तेज़ वायुमंडलीय हवाएँ चलती हैं और इसका एक बड़ा चंद्रमा ट्राइटन है।",
        Icons.Default.Circle, Color(0xFF3949AB)
    ),
    CelestialObject(
        "Pluto", "प्लूटो", "Official Dwarf Planet (Kuiper Belt)",
        "Dia: ~2,377 km | Year: ~248 Earth yrs | Moons: 5 (Largest: Charon)",
        "व्यास: ~2,377 किमी | वर्ष: ~248 पृथ्वी वर्ष | चंद्रमा: 5 (सबसे बड़ा: शेरोन)",
        "Formerly the ninth planet, reclassified in 2006. NASA's New Horizons spacecraft revealed a dynamic world with complex geology and a thin atmosphere.",
        "पहले नौवां ग्रह था, 2006 में इसे बौना ग्रह (Dwarf planet) घोषित किया गया। नासा के न्यू होराइजंस ने इसके जटिल भूविज्ञान और पतले वायुमंडल का खुलासा किया।",
        Icons.Default.TripOrigin, Color(0xFFBDBDBD)
    ),
    CelestialObject(
        "Haumea", "हउमेया", "Official Dwarf Planet (Kuiper Belt)",
        "Shape: Highly elongated | Rotation: Extremely rapid | Moons: 2",
        "आकार: अत्यधिक अंडाकार | घूर्णन: अत्यंत तीव्र | चंद्रमा: 2",
        "Haumea is unusual because of its very rapid rotation, which contributes to its highly elongated shape. It also has a ring system.",
        "हउमेया अपने बहुत तेज़ घूर्णन के कारण असामान्य है, जो इसके अत्यधिक लम्बे/अंडाकार आकार का कारण है। इसमें छल्लों (rings) की एक प्रणाली भी है।",
        Icons.Default.TripOrigin, Color(0xFFCFD8DC)
    ),
    CelestialObject(
        "Makemake", "माकेमाके", "Official Dwarf Planet (Kuiper Belt)",
        "Dia: ~1,430 km | Moons: 1 known",
        "व्यास: ~1,430 किमी | चंद्रमा: 1 ज्ञात",
        "One of the major icy worlds of the Kuiper Belt. It has a very thin, possibly seasonal volatile atmosphere.",
        "कुइपर बेल्ट के प्रमुख बर्फीले दुनियाओं में से एक। इसका वायुमंडल बहुत पतला और संभवतः मौसमी है।",
        Icons.Default.TripOrigin, Color(0xFFD7CCC8)
    ),
    CelestialObject(
        "Eris", "एरिस", "Official Dwarf Planet (Scattered Disk)",
        "Dia: ~2,326 km | Year: ~558 Earth yrs | Moon: Dysnomia",
        "व्यास: ~2,326 किमी | वर्ष: ~558 पृथ्वी वर्ष | चंद्रमा: डिस्नोमिया",
        "Eris is massive and its discovery helped trigger the debate that led to Pluto's 2006 reclassification by the IAU.",
        "एरिस अत्यधिक विशाल है और इसकी खोज ने ही उस बहस को जन्म दिया जिसके कारण 2006 में IAU द्वारा प्लूटो का पुनर्वर्गीकरण किया गया।",
        Icons.Default.TripOrigin, Color(0xFFEEEEEE)
    )
)

// ==========================================
// REPOSITORIES: VEDIC NAVAGRAHA
// ==========================================

val navagrahaData = listOf(
    CelestialObject(
        "Sūrya (सूर्य)", "सूर्य (Sun)", "Graha (Luminary)",
        "Rides a 7-horsed chariot | Cosmic Order | Illumination",
        "७ घोड़ों वाले रथ की सवारी | ब्रह्मांडीय व्यवस्था | प्रकाश",
        "Sūrya is the divine/cosmic personification of the Sun. In Vedic tradition, he represents illumination, time, and cosmic order (Rta). While modern astronomy classifies the Sun as a star, Sūrya holds the central 'Graha' position in Jyotiṣa.",
        "सूर्य देव सूर्य के दिव्य और लौकिक अवतार हैं। वैदिक परंपरा में, वे प्रकाश, समय और ब्रह्मांडीय व्यवस्था (ऋत) का प्रतिनिधित्व करते हैं। आधुनिक विज्ञान सूर्य को एक तारा मानता है, लेकिन ज्योतिष में सूर्य का केंद्रीय 'ग्रह' स्थान है।",
        Icons.Default.WbSunny, Color(0xFFFF9800)
    ),
    CelestialObject(
        "Candra / Soma (चन्द्र)", "चंद्रमा (Moon)", "Graha (Luminary)",
        "Lunar Deity | Time / Calendar | Lunar Phases",
        "चंद्र देवता | समय / पंचांग | चंद्र कलाएं",
        "Candra is the lunar deity. Soma has a complex Vedic identity associated with the sacred plant and mind. The Moon governs time, the traditional calendar, and interacts deeply with the Nakṣatras.",
        "चंद्र चंद्र देवता हैं। सोम की वैदिक पहचान पवित्र पौधे और मन से जुड़ी है। चंद्रमा समय, पारंपरिक पंचांग को नियंत्रित करता है और नक्षत्रों के साथ गहराई से जुड़ा है।",
        Icons.Default.Brightness3, Color(0xFFE0E0E0)
    ),
    CelestialObject(
        "Maṅgala (मङ्गल)", "मंगल (Mars)", "Graha",
        "Reddish Appearance | Warfare | Courage | Strength",
        "लाल रंग | युद्ध | साहस | शक्ति",
        "Maṅgala corresponds to Mars. Traditional astrology associates it with warfare, strength, and raw energy. These are astrological interpretations, not scientific properties.",
        "मंगल ग्रह का लाल रंग है। पारंपरिक ज्योतिष इसे युद्ध, शक्ति, साहस और ऊर्जा से जोड़ता है। ये ज्योतिषीय मान्यताएं हैं, वैज्ञानिक गुण नहीं।",
        Icons.Default.Circle, Color(0xFFD32F2F)
    ),
    CelestialObject(
        "Budha (बुध)", "बुध (Mercury)", "Graha",
        "Intelligence | Communication | Reasoning | Speech",
        "बुद्धि | संचार | तर्क | वाणी",
        "Budha is Mercury, representing intelligence and communication. (Important: Do not confuse 'Budha' (Mercury) with 'Buddha' the historical awakened sage; they are completely different words).",
        "बुध ग्रह बुद्धि और संचार का प्रतिनिधित्व करता है। (महत्वपूर्ण: 'बुध' ग्रह और 'बुद्ध' (गौतम बुद्ध) के बीच भ्रमित न हों; ये दोनों पूरी तरह से अलग शब्द हैं)।",
        Icons.Default.Circle, Color(0xFF81C784)
    ),
    CelestialObject(
        "Bṛhaspati / Guru (बृहस्पति)", "बृहस्पति (Jupiter)", "Graha",
        "Priestly Role | Sacred Speech | Wisdom | Expansion",
        "पुजारी की भूमिका | पवित्र वाणी | ज्ञान | विस्तार",
        "Bṛhaspati is an important Vedic deity associated with sacred speech and the preceptor of the Devas. Later Hindu astrology identifies him with the planet Jupiter (Guru), symbolizing wisdom.",
        "बृहस्पति एक महत्वपूर्ण वैदिक देवता हैं जो पवित्र वाणी और देवताओं के गुरु से जुड़े हैं। बाद का हिंदू ज्योतिष उन्हें बृहस्पति ग्रह (गुरु) के रूप में पहचानता है, जो ज्ञान का प्रतीक है।",
        Icons.Default.Circle, Color(0xFFFFD54F)
    ),
    CelestialObject(
        "Śukra (शुक्र)", "शुक्र (Venus)", "Graha",
        "Beauty | Art | Preceptor of Asuras (Śukrācārya)",
        "सौंदर्य | कला | असुरों के गुरु (शुक्राचार्य)",
        "Śukra corresponds to Venus. Distinction is necessary: Śukra is the astronomical planet Venus, while Śukrācārya is the mythological/divine teacher figure of the Asuras.",
        "शुक्र ग्रह वीनस (Venus) है। यहाँ अंतर समझना आवश्यक है: 'शुक्र' खगोलीय ग्रह है, जबकि 'शुक्राचार्य' असुरों के पौराणिक/दैवीय शिक्षक हैं।",
        Icons.Default.Circle, Color(0xFFF48FB1)
    ),
    CelestialObject(
        "Śani (शनि)", "शनि (Saturn)", "Graha",
        "Discipline | Karma | Hardship | Justice | Endurance",
        "अनुशासन | कर्म | कठिनाई | न्याय | सहनशीलता",
        "Śani is Saturn. Jyotiṣa associates Śani with karma, discipline, delay, and retribution. He is the strict judge delivering the fruits of one's actions.",
        "शनि सैटर्न (Saturn) है। ज्योतिष शनि को कर्म, अनुशासन, देरी और न्याय से जोड़ता है। वह एक सख्त न्यायाधीश है जो व्यक्ति के कर्मों का फल देता है।",
        Icons.Default.Circle, Color(0xFF5D4037)
    ),
    CelestialObject(
        "Rāhu (राहु)", "राहु", "Shadow Graha (Ascending Node)",
        "Ascending Lunar Node | Eclipses | Obsession",
        "आरोही चंद्र नोड (उत्तरी नोड) | ग्रहण | जुनून",
        "Rāhu is NOT a physical planet. In modern astronomy, it corresponds to the ascending lunar node. Traditionally, it is a shadow entity (Chhaya Graha) responsible for eclipses.",
        "राहु कोई भौतिक ग्रह नहीं है। आधुनिक खगोल विज्ञान में, यह आरोही चंद्र नोड (Ascending Node) है। पारंपरिक रूप से यह ग्रहण के लिए जिम्मेदार एक छाया ग्रह (छाया इकाई) है।",
        Icons.Default.Adjust, Color(0xFF424242)
    ),
    CelestialObject(
        "Ketu (केतु)", "केतु", "Shadow Graha (Descending Node)",
        "Descending Lunar Node | Spirituality | Liberation",
        "अवरोही चंद्र नोड (दक्षिणी नोड) | आध्यात्मिकता | मोक्ष",
        "Like Rāhu, Ketu is NOT a physical planet. It corresponds to the descending lunar node in astronomy. In tradition, it represents detachment and spirituality.",
        "राहु की तरह, केतु भी भौतिक ग्रह नहीं है। खगोल विज्ञान में यह अवरोही चंद्र नोड (Descending Node) है। परंपरा में, यह वैराग्य और आध्यात्मिकता का प्रतिनिधित्व करता है।",
        Icons.Default.Adjust, Color(0xFF757575)
    )
)

// ==========================================
// MAIN SCREEN COMPOSABLE
// ==========================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanetsScreen(onBackClick: () -> Unit = {}) {
    val colors = getPlanetsThemeColors()
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Modern Astronomy", "Hindu Cosmology")

    BackHandler { onBackClick() }

    Scaffold(
        containerColor = colors.background,
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                "Cosmic Structure",
                                fontWeight = FontWeight.Bold,
                                color = colors.textMain,
                                fontSize = 20.sp
                            )
                            Text(
                                "Solar System & Navagraha",
                                color = colors.textSecondary,
                                fontSize = 14.sp
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = colors.textMain)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = colors.surface)
                )
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = colors.surface,
                    contentColor = colors.textMain,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            color = if (selectedTab == 0) colors.accentScience else colors.accentVedic
                        )
                    },
                    divider = { HorizontalDivider(color = colors.divider) }
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = {
                                Text(
                                    title,
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selectedTab == index) {
                                        if (index == 0) colors.accentScience else colors.accentVedic
                                    } else colors.textSecondary
                                )
                            }
                        )
                    }
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedTab) {
                0 -> ModernAstronomyTab(colors)
                1 -> VedicCosmologyTab(colors)
            }
        }
    }
}

// ==========================================
// TAB 1: MODERN ASTRONOMY
// ==========================================

@Composable
fun ModernAstronomyTab(colors: PlanetsThemeColors) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // --- SOLAR SYSTEM OVERVIEW ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.surfaceVariant),
                border = BorderStroke(1.dp, colors.accentScience.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Public, null, tint = colors.accentScience)
                        Spacer(Modifier.width(8.dp))
                        Text("The Solar System Structure", fontWeight = FontWeight.Bold, color = colors.accentScience, fontSize = 18.sp)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "The IAU defines a planet as a body that orbits the Sun, is massive enough to be nearly round, and has cleared its orbital neighborhood. The official count is 1 Star, 8 Planets, and 5 officially recognized Dwarf Planets.",
                        color = colors.textMain, fontSize = 14.sp, lineHeight = 20.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "अंतर्राष्ट्रीय खगोलीय संघ (IAU) के अनुसार, आधिकारिक गणना 1 तारा (सूर्य), 8 ग्रह और 5 आधिकारिक रूप से मान्यता प्राप्त बौने ग्रह (Dwarf Planets) है।",
                        color = colors.textSecondary, fontSize = 14.sp, lineHeight = 20.sp
                    )
                }
            }
        }

        // --- SUN, PLANETS & DWARF PLANETS LIST ---
        item {
            Text("Star, 8 Planets & 5 Dwarf Planets", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 18.sp)
            Text("(In order of average distance from the Sun)", color = colors.textSecondary, fontSize = 12.sp)
        }

        items(modernAstronomyData) { obj ->
            ExpandableCelestialCard(obj, colors, colors.accentScience)
        }

        // --- DWARF PLANET CANDIDATES ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                border = BorderStroke(1.dp, colors.divider),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("🟡 Dwarf Planet Candidates", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 16.sp)
                    Spacer(Modifier.height(4.dp))
                    Text("Important candidate objects exist that are NOT yet officially recognized as dwarf planets by the IAU:", color = colors.textSecondary, fontSize = 14.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("• Gonggong\n• Quaoar\n• Sedna\n• Orcus\n• Salacia\n• Varda, Ixion, Varuna, etc.", color = colors.textMain, fontSize = 14.sp, lineHeight = 20.sp)
                }
            }
        }

        // --- MOONS & OTHER REGIONS ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                border = BorderStroke(1.dp, colors.divider),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("🌙 Natural Satellites (Moons)", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 16.sp)
                    Text("Moons orbit planets, not the sun directly. Key moons include Earth's Moon, Mars's Phobos/Deimos, Jupiter's Io/Europa/Ganymede/Callisto, and Saturn's Titan/Enceladus.", color = colors.textSecondary, fontSize = 14.sp, modifier = Modifier.padding(top=4.dp))

                    Spacer(Modifier.height(16.dp))
                    HorizontalDivider(color = colors.divider)
                    Spacer(Modifier.height(16.dp))

                    Text("☄️ Major Regions", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 16.sp)
                    Spacer(Modifier.height(4.dp))
                    Text("• Asteroid Belt (Between Mars & Jupiter)\n• Kuiper Belt (Beyond Neptune)\n• Scattered Disk (Eris's region)\n• Oort Cloud (Vast outer reservoir of icy bodies)", color = colors.textMain, fontSize = 14.sp, lineHeight = 20.sp)
                }
            }
        }
    }
}

// ==========================================
// TAB 2: VEDIC COSMOLOGY
// ==========================================

@Composable
fun VedicCosmologyTab(colors: PlanetsThemeColors) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // --- WARNING/CLARIFICATION ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.surfaceVariant),
                border = BorderStroke(1.dp, colors.accentVedic.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Warning, null, tint = colors.accentVedic)
                        Spacer(Modifier.width(8.dp))
                        Text("Important Concept: Graha ≠ Planet", fontWeight = FontWeight.Bold, color = colors.accentVedic, fontSize = 18.sp)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "In traditional Indian astronomy and astrology (Jyotiṣa), 'Graha' refers to a cosmic influencer or 'seizer'. It includes the Sun (a star), the Moon (a satellite), five visible planets, and two shadow entities (lunar nodes: Rāhu & Ketu). Do not equate the Navagraha system exactly to modern scientific planetary definitions.",
                        color = colors.textMain, fontSize = 14.sp, lineHeight = 20.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "पारंपरिक भारतीय ज्योतिष में, 'ग्रह' का अर्थ 'पकड़ने वाला' या ब्रह्मांडीय प्रभावकारक है। इसमें सूर्य (एक तारा), चंद्रमा (एक उपग्रह), 5 दृश्य ग्रह, और 2 छाया ग्रह (राहु और केतु) शामिल हैं।",
                        color = colors.textSecondary, fontSize = 14.sp, lineHeight = 20.sp
                    )
                }
            }
        }

        // --- NAVAGRAHA LIST ---
        item {
            Text("Navagraha (The 9 Cosmic Influencers)", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 18.sp)
        }

        items(navagrahaData) { obj ->
            ExpandableCelestialCard(obj, colors, colors.accentVedic)
        }

        // --- NAKSHATRAS ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                border = BorderStroke(1.dp, colors.divider),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("⭐ Nakṣatras (Lunar Mansions)", fontWeight = FontWeight.Bold, color = colors.accentVedic, fontSize = 18.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("These are not planets; they are 27 (sometimes 28 with Abhijit) stellar divisions or star clusters along the ecliptic used in the traditional lunar system.", color = colors.textMain, fontSize = 14.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Aśvinī, Bharaṇī, Kṛttikā, Rohiṇī, Mṛgaśīrṣa, Ārdrā, Punarvasu, Puṣya, Āśleṣā, Maghā, Pūrvaphalgunī, Uttaraphalgunī, Hasta, Citrā, Svātī, Viśākhā, Anurādhā, Jyeṣṭhā, Mūla, Pūrvāṣāḍhā, Uttarāṣāḍhā, Śravaṇa, Dhaniṣṭhā, Śatabhiṣaj, Pūrvabhādrapadā, Uttarabhādrapadā, Revatī.", color = colors.textSecondary, fontSize = 13.sp, lineHeight = 20.sp, fontStyle = FontStyle.Italic)
                }
            }
        }

        // --- LOKAS ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                border = BorderStroke(1.dp, colors.divider),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("🌌 Lokas (Realms / Worlds)", fontWeight = FontWeight.Bold, color = colors.accentVedic, fontSize = 18.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Lokas are cosmic realms or dimensions described in Purāṇic cosmology. They are NOT planets in the physical sense.", color = colors.textMain, fontSize = 14.sp)

                    Spacer(Modifier.height(12.dp))
                    Text("Higher Realms (Urdhva Loka):", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 14.sp)
                    Text("Satya Loka, Tapa Loka, Jana Loka, Mahar Loka, Svar Loka (Svarga), Bhuvar Loka, Bhū Loka.", color = colors.textSecondary, fontSize = 13.sp)

                    Spacer(Modifier.height(12.dp))
                    Text("Lower Realms (Adho Loka):", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 14.sp)
                    Text("Atala, Vitala, Sutala, Rasātala, Talātala, Mahātala, Pātāla.", color = colors.textSecondary, fontSize = 13.sp)
                }
            }
        }
    }
}

// ==========================================
// REUSABLE UI COMPONENTS
// ==========================================

@Composable
fun ExpandableCelestialCard(obj: CelestialObject, colors: PlanetsThemeColors, accentTint: Color) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow))
            .shadow(2.dp, RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, if (expanded) accentTint.copy(alpha = 0.5f) else colors.divider)
    ) {
        Column(Modifier.padding(16.dp)) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = obj.iconTint.copy(alpha = 0.15f),
                    modifier = Modifier.size(40.dp),
                    border = BorderStroke(1.dp, obj.iconTint.copy(alpha = 0.3f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(obj.icon, contentDescription = null, tint = obj.iconTint, modifier = Modifier.size(20.dp))
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(obj.nameEn, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = colors.textMain)
                    Text(obj.nameHi, fontSize = 14.sp, color = colors.textSecondary)
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = colors.textSecondary
                )
            }

            // Always visible Type/Specs
            Spacer(Modifier.height(12.dp))
            Surface(color = colors.surfaceVariant, shape = RoundedCornerShape(4.dp)) {
                Text(obj.type, color = accentTint, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
            }

            // Expanded details
            if (expanded) {
                Spacer(Modifier.height(12.dp))
                Text(obj.specsEn, fontSize = 12.sp, color = colors.textSecondary, fontWeight = FontWeight.Medium)
                Text(obj.specsHi, fontSize = 11.sp, color = colors.textSecondary)

                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = colors.divider)
                Spacer(Modifier.height(12.dp))

                Text(obj.descEn, fontSize = 14.sp, color = colors.textMain, lineHeight = 20.sp)
                Spacer(Modifier.height(8.dp))
                Text(obj.descHi, fontSize = 14.sp, color = colors.textSecondary, lineHeight = 20.sp)
            }
        }
    }
}