package com.brahmanda.ui.screens.dhyan

import androidx.activity.compose.BackHandler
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ==========================================
// THEME & COLORS (System Theme Aware)
// ==========================================

data class DhyanThemeColors(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val textMain: Color,
    val textSecondary: Color,
    val primaryIcon: Color,
    val divider: Color,
    val warningBg: Color,
    val warningText: Color
)

@Composable
fun getDhyanThemeColors(): DhyanThemeColors {
    val isDark = isSystemInDarkTheme()
    return DhyanThemeColors(
        background = if (isDark) Color(0xFF121212) else Color(0xFFFAFAFA),
        surface = if (isDark) Color(0xFF1E1E1E) else Color(0xFFFFFFFF),
        surfaceVariant = if (isDark) Color(0xFF2C2C2C) else Color(0xFFE3F2FD),
        textMain = if (isDark) Color(0xFFE0E0E0) else Color(0xFF212121),
        textSecondary = if (isDark) Color(0xFFAAAAAA) else Color(0xFF757575),
        primaryIcon = if (isDark) Color(0xFF64B5F6) else Color(0xFF1565C0),
        divider = if (isDark) Color(0xFF333333) else Color(0xFFEEEEEE),
        warningBg = if (isDark) Color(0xFF3E2723) else Color(0xFFFFEBEE),
        warningText = if (isDark) Color(0xFFEF5350) else Color(0xFFD32F2F)
    )
}

// ==========================================
// MAIN SCREEN
// ==========================================

@Composable
fun DhyanScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val colors = getDhyanThemeColors()

    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Overview & States", "Indriyas & Prāṇa", "Patañjali's Limbs", "Meditation Flow", "Subtle Body & Siddhis")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        // --- Header ---
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 0.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable { onBack() }
                    .padding(8.dp),
                tint = colors.textMain
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = "Dhyāna & Wisdom",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textMain
                )
                Text(
                    text = "Traditional Yoga & Vedānta",
                    fontSize = 12.sp,
                    color = colors.textSecondary
                )
            }
        }

        // --- Tabs ---
        ScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            edgePadding = 16.dp,
            containerColor = colors.background,
            contentColor = colors.textMain,
            divider = { HorizontalDivider(color = colors.divider) },
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                    color = colors.primaryIcon
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                    text = {
                        Text(
                            text = title,
                            fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 14.sp,
                            color = if (selectedTabIndex == index) colors.primaryIcon else colors.textSecondary
                        )
                    }
                )
            }
        }

        // --- Content Body ---
        Box(modifier = Modifier.fillMaxSize().background(colors.background)) {
            when (selectedTabIndex) {
                0 -> OverviewTab(colors)
                1 -> IndriyaPranaTab(colors)
                2 -> AshtangaTab(colors)
                3 -> MeditationFlowTab(colors)
                4 -> SubtleBodyTab(colors)
            }
        }
    }
}

// ==========================================
// TAB 1: OVERVIEW & 4 STATES
// ==========================================

data class OverviewModel(val title: String, val engDesc: String, val hindiDesc: String, val icon: ImageVector)

@Composable
fun OverviewTab(colors: DhyanThemeColors) {
    val statesList = listOf(
        OverviewModel(
            "1. Jāgrat (Waking State)",
            "The waking state where the senses are active and the mind engages with external objects. Here, consciousness is directed outward towards the physical world.",
            "जाग्रत अवस्था जहाँ इंद्रियां सक्रिय होती हैं और मन बाहरी वस्तुओं से जुड़ता है। यहाँ चेतना भौतिक दुनिया की ओर बाहर की ओर निर्देशित होती है।",
            Icons.Default.WbSunny
        ),
        OverviewModel(
            "2. Svapna (Dream State)",
            "The dream state where external sensory activity is withdrawn, but the mind remains active, experiencing internally generated content and past impressions.",
            "स्वप्न अवस्था जहाँ बाहरी संवेदी गतिविधि वापस ले ली जाती है, लेकिन मन सक्रिय रहता है, जो आंतरिक रूप से उत्पन्न सामग्री और पिछले संस्कारों का अनुभव करता है।",
            Icons.Default.NightsStay
        ),
        OverviewModel(
            "3. Suṣupti (Deep Sleep)",
            "The state of dreamless deep sleep where both mental and sensory activities completely subside. The consciousness rests in a state of deep ignorance and peace.",
            "स्वप्नहीन गहरी नींद की अवस्था जहाँ मानसिक और संवेदी दोनों गतिविधियाँ पूरी तरह से शांत हो जाती हैं। चेतना अज्ञान और गहरी शांति की स्थिति में विश्राम करती है।",
            Icons.Default.Bedtime
        ),
        OverviewModel(
            "4. Turīya (The Fourth)",
            "Described in the Māṇḍūkya Upaniṣad, Turīya is not a 'state' like the other three, but the underlying pure consciousness (Ātman) that witnesses waking, dreaming, and deep sleep.",
            "माण्डूक्य उपनिषद में वर्णित, 'तुरीय' अन्य तीन की तरह कोई 'अवस्था' नहीं है, बल्कि वह अंतर्निहित शुद्ध चेतना (आत्मा) है जो जाग्रत, स्वप्न और गहरी नींद का साक्षी है।",
            Icons.Default.AllInclusive
        )
    )

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {
        item {
            Text("The 4 States of Consciousness", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = colors.textMain)
            Text("According to the Māṇḍūkya Upaniṣad", fontSize = 14.sp, color = colors.textSecondary)
        }

        items(statesList) { state ->
            Card(colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.divider), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(state.icon, null, tint = colors.primaryIcon)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(state.title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = colors.textMain)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(state.engDesc, fontSize = 14.sp, lineHeight = 20.sp, color = colors.textMain)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(state.hindiDesc, fontSize = 14.sp, lineHeight = 20.sp, color = colors.textSecondary)
                }
            }
        }
    }
}

// ==========================================
// TAB 2: INDRIYAS & PRĀṆA
// ==========================================

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun IndriyaPranaTab(colors: DhyanThemeColors) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {

        // Chariot Analogy
        item {
            Card(colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.primaryIcon.copy(alpha = 0.5f))) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.DirectionsCar, null, tint = colors.primaryIcon)
                        Spacer(Modifier.width(8.dp))
                        Text("The Chariot Analogy (Kaṭha Upaniṣad)", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = colors.textMain)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("The Kaṭha Upaniṣad perfectly describes the human condition:\n• Body = Chariot\n• Ātman = Master / Passenger\n• Buddhi (Intellect) = Charioteer\n• Manas (Mind) = Reins\n• Indriyas (Senses) = Horses\n• Sense Objects = Roads", fontSize = 14.sp, color = colors.textMain, lineHeight = 20.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("कठोपनिषद मानव स्थिति का सटीक वर्णन करता है:\n• शरीर = रथ\n• आत्मा = रथी / स्वामी\n• बुद्धि = सारथी\n• मन = लगाम\n• इंद्रियां = घोड़े\n• विषय = मार्ग", fontSize = 14.sp, color = colors.textSecondary, lineHeight = 20.sp)
                }
            }
        }

        // Clarification on Indriyas
        item {
            Text("Indriyas: Faculties of Experience", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = colors.textMain)
            Text("Indriyas are the faculties of sensory/action experience. The physical organs are merely their instruments (Golakas), not identical with the indriyas themselves.", fontSize = 14.sp, color = colors.textSecondary)
        }

        // Jnanendriyas & Karmendriyas
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.divider)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Jñānendriyas", fontWeight = FontWeight.Bold, color = colors.primaryIcon)
                        Text("(Faculties of Knowledge)", fontSize = 12.sp, color = colors.textSecondary)
                        Spacer(Modifier.height(8.dp))
                        Text("• Śrotra (Hearing)\n• Tvak (Touch)\n• Cakṣus (Sight)\n• Jihvā (Taste)\n• Ghrāṇa (Smell)", fontSize = 13.sp, color = colors.textMain, lineHeight = 20.sp)
                    }
                }
                Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.divider)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Karmendriyas", fontWeight = FontWeight.Bold, color = Color(0xFFD32F2F))
                        Text("(Faculties of Action)", fontSize = 12.sp, color = colors.textSecondary)
                        Spacer(Modifier.height(8.dp))
                        Text("• Vāk (Speech)\n• Pāṇi (Grasping)\n• Pāda (Movement)\n• Pāyu (Excretion)\n• Upastha (Reproduction)", fontSize = 13.sp, color = colors.textMain, lineHeight = 20.sp)
                    }
                }
            }
        }

        // The 5 Pranas
        item {
            Card(colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.divider)) {
                Column(Modifier.padding(16.dp)) {
                    Text("The 5 Principal Prāṇas", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = colors.textMain)
                    Text("Traditional subtle physiological concepts (not modern anatomical organs).", fontSize = 12.sp, color = colors.textSecondary)
                    Spacer(Modifier.height(12.dp))

                    val pranas = listOf(
                        "Prāṇa" to "Respiration / Intake-related functions",
                        "Apāna" to "Downward / Eliminative functions",
                        "Samāna" to "Digestive / Assimilative functions",
                        "Udāna" to "Upward-moving functions",
                        "Vyāna" to "Pervasive / Distributive functions"
                    )
                    pranas.forEach { (name, desc) ->
                        Row(Modifier.padding(vertical = 4.dp)) {
                            Text(name, fontWeight = FontWeight.Bold, color = colors.primaryIcon, modifier = Modifier.width(80.dp))
                            Text("— $desc", color = colors.textMain, fontSize = 14.sp)
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// TAB 3: ASHTANGA YOGA (Patañjali 2.29)
// ==========================================

@Composable
fun AshtangaTab(colors: DhyanThemeColors) {
    val limbs = listOf(
        "1. Yama" to "Ethical Restraints (Non-violence, Truthfulness, etc.)",
        "2. Niyama" to "Personal Observances (Purity, Contentment, etc.)",
        "3. Āsana" to "Steady and comfortable posture",
        "4. Prāṇāyāma" to "Regulation of the breath/vital energy",
        "5. Pratyāhāra" to "Withdrawal of senses from external objects",
        "6. Dhāraṇā" to "Fixing/binding the mind to a chosen locus",
        "7. Dhyāna" to "Continuous flow of attention toward that object",
        "8. Samādhi" to "Deep absorption in the object of meditation"
    )

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {
        item {
            Text("Pātañjala Yoga Tradition", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = colors.textMain)
            Text("Yoga Sūtras 2.29: The Eight Limbs of Yoga", fontSize = 14.sp, color = colors.textSecondary)
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.divider)) {
                Column(Modifier.padding(16.dp)) {
                    limbs.forEach { (title, desc) ->
                        Column(Modifier.padding(vertical = 6.dp)) {
                            Text(title, fontWeight = FontWeight.Bold, color = colors.primaryIcon, fontSize = 16.sp)
                            Text(desc, color = colors.textMain, fontSize = 14.sp)
                        }
                        if (title != limbs.last().first) HorizontalDivider(color = colors.divider, modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = colors.surfaceVariant), border = BorderStroke(1.dp, colors.primaryIcon.copy(alpha = 0.5f))) {
                Column(Modifier.padding(16.dp)) {
                    Text("Beginner Practice Guide", fontWeight = FontWeight.Bold, color = colors.primaryIcon, fontSize = 18.sp)
                    Spacer(Modifier.height(8.dp))
                    val steps = listOf(
                        "1. Sit comfortably (Āsana).",
                        "2. Keep the body steady but relaxed.",
                        "3. Observe natural breathing (Prāṇāyāma preparation).",
                        "4. Reduce attachment to sensory distractions (Pratyāhāra).",
                        "5. Bring attention to the breath/mantra (Dhāraṇā).",
                        "6. When attention wanders, gently return it.",
                        "7. Continue without forcing, aiming for continuous flow (Dhyāna)."
                    )
                    steps.forEach { step ->
                        Text(step, color = colors.textMain, fontSize = 14.sp, modifier = Modifier.padding(vertical = 2.dp))
                    }
                }
            }
        }
    }
}

// ==========================================
// TAB 4: MEDITATION FLOW & CLARIFICATIONS
// ==========================================

@Composable
fun MeditationFlowTab(colors: DhyanThemeColors) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {

        item {
            Text("The Progression of Awareness", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = colors.textMain)
            Text("How concentration deepens into absorption.", fontSize = 14.sp, color = colors.textSecondary)
        }

        val flows = listOf(
            "Pratyāhāra" to Pair(
                "Withdrawal of the senses from their objects. Mind no longer constantly runs toward sense objects.",
                "इंद्रियों को उनके विषयों से हटाना। मन अब लगातार इंद्रिय विषयों की ओर नहीं दौड़ता।"
            ),
            "Dhāraṇā" to Pair(
                "Fixing or binding the mind to a chosen locus or object (effort).",
                "मन को किसी चुने हुए स्थान या वस्तु पर स्थिर करना या बांधना (प्रयास)।"
            ),
            "Dhyāna" to Pair(
                "Continuous, unbroken flow of attention toward that object.",
                "उस वस्तु की ओर ध्यान का निरंतर, अटूट प्रवाह।"
            ),
            "Samādhi" to Pair(
                "Deep absorption in the object of meditation. The object alone shines forth.",
                "ध्यान के विषय में गहरी तल्लीनता। केवल विषय ही चमकता है, स्वयं का स्वरूप शून्य सा हो जाता है।"
            )
        )

        items(flows) { (title, descs) ->
            Card(colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.divider), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = colors.primaryIcon)
                    Spacer(Modifier.height(8.dp))
                    Text(descs.first, color = colors.textMain, fontSize = 14.sp)
                    Spacer(Modifier.height(4.dp))
                    Text(descs.second, color = colors.textSecondary, fontSize = 14.sp)
                }
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = colors.warningBg), border = BorderStroke(1.dp, colors.warningText.copy(alpha = 0.5f))) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Warning, null, tint = colors.warningText)
                        Spacer(Modifier.width(8.dp))
                        Text("Important Clarification on Samādhi", fontWeight = FontWeight.Bold, color = colors.warningText)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("Patañjali defines Samādhi as deep meditative absorption. It does NOT mean 'the soul leaves the body'. \n\nFurthermore, according to Vedānta, the Ātman (Self) is all-pervading (Sarvagata) and is not a physical object that 'travels' from one location to another. It is the witness. Any movement described in texts refers to the subtle body (Liṅga Śarīra).", color = colors.textMain, fontSize = 14.sp, lineHeight = 20.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("पतंजलि समाधि को गहरे ध्यान की तल्लीनता के रूप में परिभाषित करते हैं। इसका अर्थ यह नहीं है कि 'आत्मा शरीर छोड़ देती है'। वेदांत के अनुसार, आत्मा सर्वव्यापी है और कोई भौतिक वस्तु नहीं है जो 'यात्रा' करती है। ग्रंथों में वर्णित कोई भी गति सूक्ष्म शरीर (लिंग शरीर) को संदर्भित करती है।", color = colors.textSecondary, fontSize = 14.sp, lineHeight = 20.sp)
                }
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.divider)) {
                Column(Modifier.padding(16.dp)) {
                    Text("Sahaja Samādhi (Later Traditions)", fontWeight = FontWeight.Bold, color = colors.textMain)
                    Spacer(Modifier.height(4.dp))
                    Text("Concepts like 'Sahaja Samādhi' and 'Jīvanmukti' (liberation while living) are prominently discussed in later Yogic and Advaita Vedānta traditions. Terminology and interpretation vary significantly by lineage.", fontSize = 14.sp, color = colors.textSecondary)
                }
            }
        }
    }
}

// ==========================================
// TAB 5: SUBTLE BODY & SIDDHIS
// ==========================================

data class SubtleClaim(val topic: String, val classif: String, val desc: String)

@Composable
fun SubtleBodyTab(colors: DhyanThemeColors) {
    val claims = listOf(
        SubtleClaim("Nāḍīs (Iḍā, Piṅgalā, Suṣumṇā)", "Subtle-body tradition", "Energy channels belonging to yogic subtle-body traditions. They are NOT established anatomical physical nerves."),
        SubtleClaim("Chakras", "Yogic/Tantric subtle-body system", "Traditional subtle energy centers. Different traditions describe different numbers and locations. They are not anatomical organs identified by modern medicine."),
        SubtleClaim("Kuṇḍalinī", "Later Yoga/Tantric tradition", "A concept regarding latent spiritual power/consciousness. It is not a scientifically measured physical energy at the base of the spine."),
        SubtleClaim("Siddhis", "Traditional yogic claims", "Extraordinary capacities (like extreme lightness or heaviness) mentioned in texts, presented as traditional religious claims, not established physical phenomena."),
        SubtleClaim("Parakāya-praveśa", "Traditional extraordinary claim", "The yogic account of entering another body. This is a Siddhi claim, not a normal meditation procedure."),
        SubtleClaim("Astral Travel", "Later/varied spiritual interpretation", "Some traditions contain accounts of subtle-body movement. However, science does not establish or verify 'removing the soul to travel the universe and return'.")
    )

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {
        item {
            Text("Ātman, Prāṇa, Subtle Body & Siddhis", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = colors.textMain)
            Text("Traditional Claims vs. Anatomical Facts", fontSize = 14.sp, color = colors.textSecondary)
        }

        items(claims) { claim ->
            Card(colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.divider), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(claim.topic, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = colors.primaryIcon)
                    Surface(color = colors.surfaceVariant, shape = RoundedCornerShape(4.dp), modifier = Modifier.padding(vertical = 4.dp)) {
                        Text(claim.classif, fontSize = 11.sp, color = colors.textMain, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(claim.desc, color = colors.textMain, fontSize = 14.sp, lineHeight = 20.sp)
                }
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = colors.warningBg), border = BorderStroke(1.dp, colors.warningText.copy(alpha = 0.5f))) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Visibility, null, tint = colors.warningText)
                        Spacer(Modifier.width(8.dp))
                        Text("The 'Third Eye' (Ājñā)", fontWeight = FontWeight.Bold, color = colors.warningText)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("Ājñā / 'third-eye' symbolism is associated with inner awareness, concentration, and spiritual insight in particular yogic/tantric traditions. It does NOT mean a new physical eye opens to literally see other dimensions.", color = colors.textMain, fontSize = 14.sp)
                }
            }
        }
    }
}