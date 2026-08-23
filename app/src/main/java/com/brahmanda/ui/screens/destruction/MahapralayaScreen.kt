package com.brahmanda.ui.screens.destruction

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ====================================================================
// 1. THEME & COLORS (System Theme Aware)
// ====================================================================

data class DestructionThemeColors(
    val background: Color,
    val cardBackground: Color,
    val textMain: Color,
    val textSecondary: Color,
    val divider: Color,
    val deepRed: Color = Color(0xFFB71C1C),
    val emberOrange: Color = Color(0xFFE65100),
    val ashGrey: Color = Color(0xFF757575),
    val oceanBlue: Color = Color(0xFF0D47A1),
    val cosmicBlack: Color = Color(0xFF121212),
    val goldTruth: Color = Color(0xFFF9A825)
)

@Composable
fun getDestructionColors(): DestructionThemeColors {
    val isDark = isSystemInDarkTheme()
    return DestructionThemeColors(
        background = if (isDark) Color(0xFF121212) else Color(0xFFFFFFFF),
        cardBackground = if (isDark) Color(0xFF1E1E1E) else Color(0xFFFAFAFA),
        textMain = if (isDark) Color(0xFFE0E0E0) else Color(0xFF212121),
        textSecondary = if (isDark) Color(0xFFAAAAAA) else Color(0xFF757575),
        divider = if (isDark) Color(0xFF333333) else Color.LightGray.copy(0.5f),
        oceanBlue = if (isDark) Color(0xFF64B5F6) else Color(0xFF0D47A1),
        deepRed = if (isDark) Color(0xFFE57373) else Color(0xFFB71C1C)
    )
}

// ====================================================================
// 2. DATA MODELS
// ====================================================================

data class DestructionInfo(
    val titleEn: String, val titleHi: String,
    val descEn: String, val descHi: String,
    val icon: ImageVector,
    val accentColor: (DestructionThemeColors) -> Color
)

data class PralayaType(
    val typeEn: String, val typeHi: String,
    val timing: String,
    val mechanism: String,
    val descriptionEn: String, val descriptionHi: String
)

enum class ScienceStatus(val label: String, val color: Color) {
    ESTABLISHED("Strongly Established", Color(0xFF43A047)),
    INFERENCE("Strong Inference", Color(0xFFFDD835)),
    HYPOTHETICAL("Hypothetical", Color(0xFFE53935)),
    CLARIFICATION("Cosmic Analogy / Clarification", Color(0xFF8E24AA))
}

data class ScientificParallel(
    val concept: String,
    val status: ScienceStatus,
    val explanationEn: String,
    val explanationHi: String
)

data class TimelineEvent(
    val event: String,
    val isFinal: Boolean = false
)

// ====================================================================
// 3. ENCYCLOPEDIC DATA REPOSITORY
// ====================================================================

private val coreConcept = DestructionInfo(
    "Meaning of Mahapralaya", "महाप्रलय का अर्थ",
    "Pralaya comes from 'Pra' (Complete) and 'Laya' (Dissolution). It is not permanent destruction but a rhythmic pause (Cosmic Sleep) in the eternal cycle of existence, where the manifest universe merges back into the unmanifest Prakriti.",
    "प्रलय शब्द 'प्र' (पूर्ण) और 'लय' (विलीन) से बना है। यह स्थायी विनाश नहीं है, बल्कि अस्तित्व के अनंत चक्र में एक लयबद्ध विराम (ब्रह्मांडीय निद्रा) है, जहाँ व्यक्त ब्रह्मांड वापस अव्यक्त प्रकृति में समा जाता है।",
    Icons.Default.Dangerous,
    { it.deepRed }
)

private val jivaConcept = DestructionInfo(
    "Jīva During Pralaya", "प्रलय के दौरान जीव",
    "The cosmic dissolution does not represent the annihilation of the individual self (Jīva). In the non-liberated condition, karmic continuity remains relevant to subsequent manifestation. Ātyantika Pralaya, by contrast, is liberation from saṃsāra.",
    "लौकिक प्रलय व्यक्तिगत आत्मा (जीव) का विनाश नहीं है। अमुक्त अवस्था में, कर्मों की निरंतरता अगली सृष्टि के लिए प्रासंगिक रहती है। इसके विपरीत, आत्यन्तिक प्रलय संसार से पूर्ण मुक्ति है।",
    Icons.Default.SelfImprovement,
    { it.goldTruth }
)

private val pralayaTypes = listOf(
    PralayaType(
        "Nitya Pralaya", "नित्य प्रलय",
        "Continuous Dissolution", "Perpetual Disappearance",
        "The continual dissolution of beings: those that are born eventually perish. The Viṣṇu Purāṇa describes this as the perpetual disappearance of all that is born.",
        "प्राणियों का निरंतर विघटन: जो जन्म लेते हैं वे अंततः नष्ट हो जाते हैं। विष्णु पुराण इसे जन्म लेने वाली सभी चीजों के निरंतर गायब होने के रूप में वर्णित करता है।"
    ),
    PralayaType(
        "Naimittika Pralaya", "नैमित्तिक प्रलय",
        "End of Brahmā's Day", "Fire, Wind & Flood",
        "Occurs at the end of Brahmā's day. Some Purāṇic descriptions portray multiple blazing Suns and an immense cosmic fire during dissolution. The Bhāgavata Purāṇa explicitly describes Nārāyaṇa lying on Ananta during the Naimittika dissolution and absorbing the universe including Brahmā.",
        "यह ब्रह्मा के दिन के अंत में होता है। कुछ पुराणों में विघटन के दौरान कई तपते सूर्यों और विशाल ब्रह्मांडीय अग्नि का वर्णन है। भागवत पुराण स्पष्ट रूप से नारायण का नैमित्तिक प्रलय के दौरान अनंत पर शयन करने और ब्रह्मा सहित ब्रह्मांड को समाहित करने का वर्णन करता है।"
    ),
    PralayaType(
        "Prākṛtika Pralaya", "प्राकृत प्रलय (महाप्रलय)",
        "End of Brahmā's Lifespan", "Elemental Involution",
        "Occurs after the completion of Brahmā's two parārdhas. The universe dissolves into its underlying principles. Earth loses its distinguishing quality of fragrance, after which it becomes unmanifest. The Bhāgavata Purāṇa gives a detailed dissolution sequence involving the mahābhūtas, tanmātras, ahaṅkāra, mahat, and Prakṛti.",
        "ब्रह्मा के परार्ध पूरे होने के बाद होता है। ब्रह्मांड अपने मूल सिद्धांतों में विलीन हो जाता है। पृथ्वी अपनी विशिष्ट गंध खो देती है, जिसके बाद वह अव्यक्त हो जाती है। भागवत पुराण महाभूतों, तन्मात्राओं, अहंकार, महत और प्रकृति से जुड़े विस्तृत विलय क्रम का वर्णन करता है।"
    ),
    PralayaType(
        "Ātyantika Pralaya", "आत्यन्तिक प्रलय",
        "Spiritual Realization", "Liberation (Moksha)",
        "Ātyantika Pralaya is the complete cessation of saṃsāric bondage through spiritual realization. It concerns liberation rather than the physical destruction of the universe. The Viṣṇu Purāṇa describes this as resulting from spiritual knowledge, with the liberated person no longer returning.",
        "आत्यन्तिक प्रलय आध्यात्मिक बोध के माध्यम से सांसारिक बंधन की पूर्ण समाप्ति है। यह ब्रह्मांड के भौतिक विनाश के बजाय मुक्ति से संबंधित है। विष्णु पुराण इसे आध्यात्मिक ज्ञान के परिणाम के रूप में वर्णित करता है।"
    )
)

private val deitiesRole = listOf(
    DestructionInfo(
        "Rudra / Śiva: Dissolution", "रुद्र / शिव: विलय",
        "In Hindu traditions, Rudra/Śiva is strongly associated with dissolution and transformation. The exact theological role and descriptions differ among texts and traditions. The concept should not be translated into literal modern physics such as gravitational or atomic destruction.",
        "हिंदू परंपराओं में, रुद्र/शिव का विलय और परिवर्तन से गहरा संबंध है। सटीक भूमिका और विवरण ग्रंथों में भिन्न होते हैं। इस अवधारणा को गुरुत्वाकर्षण या परमाणु विनाश जैसी आधुनिक भौतिकी में अनुवादित नहीं किया जाना चाहिए।",
        Icons.Default.Person, { it.ashGrey }
    ),
    DestructionInfo(
        "Mahā-Viṣṇu: Unmanifest Causal Condition", "महा-विष्णु: अव्यक्त कारण स्थिति",
        "In Vaiṣṇava cosmology, the manifested universes ultimately return to their unmanifest causal condition under the Supreme Lord. The cosmic imagery describes universes emanating from and returning to the Supreme without equating this to modern concepts like a black-hole singularity.",
        "वैष्णव ब्रह्मांड विज्ञान में, प्रकट ब्रह्मांड अंततः परमेश्वर के अधीन अपनी अव्यक्त कारण स्थिति में लौट आते हैं। लौकिक कल्पना ब्रह्मांडों के भगवान से उत्पन्न होने और उनमें लौटने का वर्णन करती है, इसे विलक्षणता (singularity) जैसी आधुनिक अवधारणाओं से नहीं जोड़ा जाना चाहिए।",
        Icons.Default.AllInclusive, { it.cosmicBlack }
    )
)

private val scienceList = listOf(
    ScientificParallel(
        "Age & Expansion of the Universe", ScienceStatus.ESTABLISHED,
        "The universe is approximately 13.8 billion years old and has been expanding since its early hot, dense state. Space itself is expanding on cosmological scales. Cosmic microwave background radiation exists.",
        "ब्रह्मांड लगभग 13.8 अरब वर्ष पुराना है और अंतरिक्ष का लगातार विस्तार हो रहा है।"
    ),
    ScientificParallel(
        "Future of the Sun", ScienceStatus.ESTABLISHED,
        "In roughly 5 billion years, the Sun is expected to expand into a red giant. Earth's future will be severely affected. This is the future of our solar system, not the end of the universe.",
        "लगभग 5 अरब वर्षों में, सूर्य एक लाल दानव (Red Giant) बन जाएगा, जो पृथ्वी को प्रभावित करेगा। यह सौर मंडल का भविष्य है, संपूर्ण ब्रह्मांड का अंत नहीं।"
    ),
    ScientificParallel(
        "Black Holes", ScienceStatus.CLARIFICATION,
        "Regions of spacetime from which light cannot escape. They are astrophysical objects formed from collapsing stars and are not scientifically equivalent to Hindu Pralaya.",
        "अंतरिक्ष के ऐसे क्षेत्र जहां से प्रकाश नहीं बच सकता। ये खगोलीय पिंड हैं और हिंदू प्रलय के वैज्ञानिक समकक्ष नहीं हैं।"
    ),
    ScientificParallel(
        "Neutron Stars", ScienceStatus.CLARIFICATION,
        "Extremely dense stellar remnants. They demonstrate the extreme states matter can reach under gravity, but they have no established connection to the ultimate fate of the universe.",
        "अत्यंत सघन तारे के अवशेष, जिनका ब्रह्मांड के अंतिम भाग्य से कोई स्थापित संबंध नहीं है।"
    ),
    ScientificParallel(
        "Supernova", ScienceStatus.CLARIFICATION,
        "The explosive death of certain stars that distributes heavy elements into space. It can be viewed as an interesting analogy to cycles of transformation, but it is not evidence for Pralaya.",
        "विशिष्ट तारों की विस्फोटक मृत्यु जो अंतरिक्ष में भारी तत्वों को बिखेरती है। यह परिवर्तन का एक खगोलीय उदाहरण है, प्रलय का नहीं।"
    ),
    ScientificParallel(
        "Heat Death / Maximum-Entropy", ScienceStatus.INFERENCE,
        "If expansion continues, stars will exhaust fuel and usable energy will become scarce. The universe would approach a state of very high entropy where little energy remains to drive processes.",
        "यदि विस्तार जारी रहता है, तो उपयोगी ऊर्जा समाप्त हो जाएगी और ब्रह्मांड उच्च एन्ट्रॉपी (अव्यवस्था) की स्थिति में पहुंच जाएगा।"
    ),
    ScientificParallel(
        "Dark Energy & Accelerated Expansion", ScienceStatus.INFERENCE,
        "Observations indicate that cosmic expansion is accelerating, commonly attributed to dark energy, though its physical nature remains unknown.",
        "अवलोकन बताते हैं कि ब्रह्मांडीय विस्तार तेज हो रहा है, जिसे डार्क एनर्जी के कारण माना जाता है।"
    ),
    ScientificParallel(
        "Big Crunch", ScienceStatus.HYPOTHETICAL,
        "A theoretical scenario in which cosmic expansion eventually reverses and the universe contracts. Current observations do not establish that a Big Crunch will occur.",
        "एक सैद्धांतिक परिदृश्य जिसमें ब्रह्मांड का विस्तार अंततः उलट जाता है और यह सिकुड़ने लगता है। वर्तमान अवलोकन इसकी पुष्टि नहीं करते।"
    ),
    ScientificParallel(
        "Big Rip", ScienceStatus.HYPOTHETICAL,
        "A hypothetical scenario where accelerated expansion becomes so extreme that gravitationally bound structures (galaxies, planets, atoms) are torn apart.",
        "एक काल्पनिक परिदृश्य जहां त्वरित विस्तार इतना चरम हो जाता है कि आकाशगंगाएँ और ग्रह टूट जाते हैं।"
    ),
    ScientificParallel(
        "Vacuum Decay", ScienceStatus.HYPOTHETICAL,
        "Some theories allow our universe to exist in a metastable vacuum state. A transition to a lower-energy vacuum could fundamentally alter the laws of physics. (No evidence this is imminent).",
        "एक सैद्धांतिक संभावना कि ब्रह्मांड निचले ऊर्जा वाले शून्य (vacuum) में परिवर्तित हो सकता है, जिससे भौतिकी के नियम पूरी तरह बदल जाएंगे।"
    )
)

private val naimittikaSequence = listOf(
    TimelineEvent("Brahmā's day ends"),
    TimelineEvent("Destructive heat/fire"),
    TimelineEvent("Worlds affected"),
    TimelineEvent("Cosmic winds"),
    TimelineEvent("Torrential rain/flood"),
    TimelineEvent("Brahmā enters cosmic sleep"),
    TimelineEvent("New day → manifestation resumes", true)
)

private val prakritikaSequence = listOf(
    TimelineEvent("Brahmā's lifespan ends"),
    TimelineEvent("Universal dissolution"),
    TimelineEvent("Gross elements lose their distinguishing qualities"),
    TimelineEvent("Elements dissolve into subtler principles"),
    TimelineEvent("Ahaṅkāra / Mahat / Prakṛti"),
    TimelineEvent("Unmanifest state", true)
)

// ====================================================================
// 4. MAIN SCREEN COMPOSABLE
// ====================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MahapralayaScreen(onBackPress: () -> Unit = {}) {
    val colors = getDestructionColors()
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Concept", "Types & Stages", "Deities", "Space Science")

    Scaffold(
        containerColor = colors.background,
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                "Mahāpralaya",
                                fontWeight = FontWeight.Bold,
                                color = colors.deepRed,
                                letterSpacing = 1.sp
                            )
                            Text(
                                "The Great Cosmic Dissolution",
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.textSecondary
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackPress) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = colors.textMain)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = colors.background)
                )

                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = colors.background,
                    edgePadding = 16.dp,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            color = colors.deepRed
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
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                                    color = if (selectedTab == index) colors.deepRed else colors.textSecondary
                                )
                            }
                        )
                    }
                }
            }
        }
    ) { padding ->
        Crossfade(
            targetState = selectedTab,
            animationSpec = tween(500),
            modifier = Modifier.padding(padding),
            label = "Tabs"
        ) { index ->
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                when (index) {
                    0 -> { // Concept
                        item { HeroCard(colors) }
                        item { InfoCard(coreConcept, colors) }
                        item { InfoCard(jivaConcept, colors) }
                        item { CosmicTimeScale(colors) }
                        item { ScripturalSourcesCard(colors) }
                    }
                    1 -> { // Types & Stages
                        items(pralayaTypes) { TypeCard(it, colors) }
                        item { Text("Naimittika Dissolution Sequence (Bhāgavata Purāṇa)", color = colors.textMain, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp)) }
                        item { InteractiveTimeline(naimittikaSequence, colors) }
                        item { Text("Prākṛtika Dissolution Sequence (Bhāgavata Purāṇa)", color = colors.textMain, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp)) }
                        item { InteractiveTimeline(prakritikaSequence, colors) }
                    }
                    2 -> { // Deities
                        item { ShivaIntroCard(colors) }
                        items(deitiesRole) { InfoCard(it, colors) }
                    }
                    3 -> { // Science
                        item { ScienceIntro(colors) }
                        items(scienceList) { ScienceItem(it, colors) }
                    }
                }
                item { Spacer(Modifier.height(50.dp)) }
            }
        }
    }
}

// ====================================================================
// 5. UI COMPONENTS
// ====================================================================

@Composable
fun HeroCard(colors: DestructionThemeColors) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colors.deepRed),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Default.AllInclusive, null, tint = Color.White, modifier = Modifier.size(48.dp))
            Spacer(Modifier.height(16.dp))
            Text("Pra + Laya", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text("Cosmic Rest and Reabsorption", color = Color.White.copy(0.8f))
        }
    }
}

@Composable
fun ShivaIntroCard(colors: DestructionThemeColors) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        colors = CardDefaults.cardColors(containerColor = colors.cosmicBlack),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Waves, null, tint = colors.oceanBlue, modifier = Modifier.size(32.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text("Agents of Transformation", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Thematic roles in cosmic cycles", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun InfoCard(info: DestructionInfo, colors: DestructionThemeColors) {
    var expanded by remember { mutableStateOf(false) }
    val accent = info.accentColor(colors)

    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        border = BorderStroke(1.dp, colors.divider),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = accent.copy(alpha = 0.1f),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(info.icon, null, tint = accent, modifier = Modifier.size(24.dp))
                    }
                }
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(info.titleEn, fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 16.sp)
                    Text(info.titleHi, color = colors.textSecondary, fontSize = 12.sp)
                }
                Icon(
                    if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    null, tint = colors.textSecondary
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(info.descEn, style = MaterialTheme.typography.bodyMedium, color = colors.textMain, lineHeight = 24.sp)

            if(expanded) {
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = colors.divider)
                Spacer(Modifier.height(12.dp))
                Text(info.descHi, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary, lineHeight = 20.sp)
            } else {
                Text("Tap for Hindi Translation", fontSize = 11.sp, color = accent, modifier = Modifier.padding(top = 12.dp))
            }
        }
    }
}

@Composable
fun TypeCard(type: PralayaType, colors: DestructionThemeColors) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        border = BorderStroke(1.dp, colors.divider)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(type.typeEn, color = colors.deepRed, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(type.typeHi, color = colors.textMain, style = MaterialTheme.typography.titleMedium)
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(color = colors.deepRed.copy(0.1f), shape = RoundedCornerShape(4.dp)) {
                    Text(type.mechanism, color = colors.deepRed, fontSize = 10.sp, modifier = Modifier.padding(6.dp, 4.dp))
                }
                Surface(color = colors.textSecondary.copy(0.1f), shape = RoundedCornerShape(4.dp)) {
                    Text(type.timing, color = colors.textMain, fontSize = 10.sp, modifier = Modifier.padding(6.dp, 4.dp))
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(type.descriptionEn, color = colors.textMain, fontSize = 14.sp, lineHeight = 22.sp)

            if(expanded) {
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = colors.divider)
                Spacer(Modifier.height(12.dp))
                Text(type.descriptionHi, color = colors.textSecondary, fontSize = 13.sp, lineHeight = 20.sp)
            } else {
                Text("Tap for Hindi", fontSize = 10.sp, color = colors.deepRed, modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}

@Composable
fun InteractiveTimeline(events: List<TimelineEvent>, colors: DestructionThemeColors) {
    Card(
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        border = BorderStroke(1.dp, colors.divider),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            events.forEachIndexed { index, event ->
                Row(modifier = Modifier.fillMaxWidth()) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (event.isFinal) colors.deepRed else colors.oceanBlue,
                            modifier = Modifier.size(12.dp)
                        ) {}
                        if (index != events.size - 1) {
                            Box(
                                modifier = Modifier
                                    .width(2.dp)
                                    .height(30.dp)
                                    .background(colors.divider)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = event.event,
                        color = colors.textMain,
                        fontSize = 14.sp,
                        fontWeight = if (event.isFinal) FontWeight.Bold else FontWeight.Normal,
                        modifier = Modifier.padding(bottom = if (index != events.size - 1) 16.dp else 0.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CosmicTimeScale(colors: DestructionThemeColors) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        border = BorderStroke(1.dp, colors.divider)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AccessTime, null, tint = colors.oceanBlue)
                Spacer(Modifier.width(8.dp))
                Text("Traditional Purāṇic Timescale", color = colors.oceanBlue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Text(
                "Not a measurement established by modern astronomy.",
                color = colors.textSecondary,
                fontSize = 11.sp,
                modifier = Modifier.padding(bottom = 12.dp, top = 4.dp)
            )
            val times = listOf(
                "1 Mahāyuga" to "4.32 Million Years",
                "1,000 Mahāyugas (1 Kalpa)" to "4.32 Billion Years",
                "Brahmā's Night" to "4.32 Billion Years",
                "1 Brahmā Day + Night" to "8.64 Billion Years",
                "Brahmā's Lifetime (100 Yrs)" to "311.04 Trillion Years"
            )
            times.forEach { (unit, span) ->
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(unit, color = colors.textMain, fontSize = 13.sp)
                    Text(span, color = colors.deepRed, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
                HorizontalDivider(color = colors.divider.copy(alpha = 0.3f))
            }
        }
    }
}

@Composable
fun ScripturalSourcesCard(colors: DestructionThemeColors) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        border = BorderStroke(1.dp, colors.divider)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Primary Hindu Sources", color = colors.textMain, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(Modifier.height(8.dp))

            Text("Śrīmad Bhāgavata Purāṇa", fontWeight = FontWeight.Bold, color = colors.oceanBlue, fontSize = 14.sp)
            Text("• 3.11 — Cosmic Time", color = colors.textSecondary, fontSize = 13.sp)
            Text("• 12.4 — Four types of annihilation & Prākṛtika dissolution", color = colors.textSecondary, fontSize = 13.sp)

            Spacer(Modifier.height(8.dp))
            Text("Viṣṇu Purāṇa", fontWeight = FontWeight.Bold, color = colors.oceanBlue, fontSize = 14.sp)
            Text("• Book 1, Chapter 7 — Four Pralayas", color = colors.textSecondary, fontSize = 13.sp)

            Spacer(Modifier.height(8.dp))
            Text("Tradition-Dependent Sources", fontWeight = FontWeight.Bold, color = colors.oceanBlue, fontSize = 14.sp)
            Text("• Śaiva & Vaiṣṇava Purāṇic literature", color = colors.textSecondary, fontSize = 13.sp)
        }
    }
}

@Composable
fun ScienceIntro(colors: DestructionThemeColors) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        border = BorderStroke(1.dp, colors.divider)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("What Science Actually Knows", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Scientific concepts evaluate empirical data and model the physical universe. They provide analogies but are distinct from scriptural cosmology.",
                color = colors.textSecondary,
                fontSize = 13.sp
            )
        }
    }
}

@Composable
fun ScienceItem(item: ScientificParallel, colors: DestructionThemeColors) {
    Card(
        colors = CardDefaults.cardColors(containerColor = colors.cardBackground),
        border = BorderStroke(1.dp, colors.divider),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(item.concept, color = colors.textMain, fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.weight(1f))
                Surface(color = item.status.color.copy(alpha = 0.15f), shape = RoundedCornerShape(4.dp)) {
                    Text(item.status.label, color = item.status.color, fontWeight = FontWeight.Bold, fontSize = 10.sp, modifier = Modifier.padding(6.dp, 4.dp))
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(item.explanationEn, color = colors.textSecondary, fontSize = 13.sp, lineHeight = 20.sp)
            Spacer(Modifier.height(8.dp))
            Text(item.explanationHi, color = colors.textSecondary.copy(alpha = 0.7f), fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}