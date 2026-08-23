package com.brahmanda.ui.screens.creator

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ====================================================================
// 1. THEME & COLORS (System Theme Aware)
// ====================================================================

data class CreatorThemeColors(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val textMain: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val vishnuBlue: Color,
    val goldenEgg: Color,
    val shlokaColor: Color,
    val saivaColor: Color,
    val warningBg: Color,
    val warningText: Color,
    val divider: Color
)

@Composable
fun getCreatorThemeColors(): CreatorThemeColors {
    val isDark = isSystemInDarkTheme()
    return CreatorThemeColors(
        background = if (isDark) Color(0xFF0F111A) else Color(0xFFF4F6F9),
        surface = if (isDark) Color(0xFF161A25) else Color(0xFFFFFFFF),
        surfaceVariant = if (isDark) Color(0xFF232A3B) else Color(0xFFE9EDF4),
        textMain = if (isDark) Color(0xFFE2E8F0) else Color(0xFF1E293B),
        textSecondary = if (isDark) Color(0xFFA0AEC0) else Color(0xFF4A5568),
        textTertiary = if (isDark) Color(0xFF718096) else Color(0xFF718096),
        vishnuBlue = if (isDark) Color(0xFF64B5F6) else Color(0xFF1565C0),
        goldenEgg = if (isDark) Color(0xFFFFD54F) else Color(0xFFF57F17),
        shlokaColor = if (isDark) Color(0xFFFF8A65) else Color(0xFFBF360C),
        saivaColor = if (isDark) Color(0xFFE57373) else Color(0xFFC62828),
        warningBg = if (isDark) Color(0xFF3E2723) else Color(0xFFFFEBEE),
        warningText = if (isDark) Color(0xFFEF5350) else Color(0xFFD32F2F),
        divider = if (isDark) Color(0xFF2D3748) else Color(0xFFCBD5E1)
    )
}

// ====================================================================
// 2. DATA MODELS
// ====================================================================

enum class CreationPhase {
    PRIMARY,    // Sarga
    SECONDARY,  // Visarga
    MAINTENANCE // Sthiti
}

data class CreationStep(
    val stepNumber: String,
    val phase: CreationPhase,
    val titleEn: String,
    val titleHi: String,
    val shloka: String?,
    val descEn: String,
    val descHi: String,
    val icon: ImageVector,
    val color: Color
)

data class ElementInfo(
    val categoryEn: String, val categoryHi: String,
    val titleEn: String, val titleHi: String,
    val descEn: String, val descHi: String,
    val icon: ImageVector, val color: Color
)

// ====================================================================
// 3. EXTENDED DATA CONTENT (Authentic Purāṇic Sources)
// ====================================================================

private fun getCreationTimeline(colors: CreatorThemeColors) = listOf(
    // --- PHASE 1: SARGA ---
    CreationStep(
        "01", CreationPhase.PRIMARY,
        "The Initial Glance", "ईक्षण (दिव्य दृष्टि)",
        "स ऐक्षत बहु स्यां प्रजायेयेति।",
        "In the boundless spiritual realm, material nature (Prakriti) lies completely dormant, unmanifested, and in a state of absolute equilibrium among the three Gunas (Sattva, Rajas, Tamas). Creation is initiated not by physical action, but by the divine glance (Ikshana) of the Supreme. This transcendental glance impregnates the dormant material energy with the infinite souls (Jivas) waiting for their next cycle and the force of Time (Kala). This disrupts the balance of the Gunas, setting the grand stage for cosmic manifestation.",
        "असीम आध्यात्मिक क्षेत्र में, भौतिक प्रकृति (प्रकृति) पूरी तरह से सुप्त, अव्यक्त और तीन गुणों (सत्व, रजस, तमस) के बीच पूर्ण संतुलन की स्थिति में होती है। सृष्टि की शुरुआत किसी भौतिक क्रिया से नहीं, बल्कि परमात्मा की दिव्य दृष्टि (ईक्षण) से होती है। यह पारलौकिक दृष्टि सुप्त भौतिक ऊर्जा को अपने अगले चक्र की प्रतीक्षा कर रहे अनंत जीवों और समय (काल) की शक्ति से भर देती है। यह गुणों के संतुलन को बाधित करता है, जिससे लौकिक अभिव्यक्ति के लिए मंच तैयार होता है।",
        Icons.Default.Visibility, colors.vishnuBlue
    ),
    CreationStep(
        "02", CreationPhase.PRIMARY,
        "Pradhana to Mahat-Tattva", "प्रधान से महत्तत्त्व का उदय",
        null,
        "As the equilibrium of unmanifested matter is agitated, it transforms into the Mahat-Tattva—the total, undifferentiated sum of all material energy. Within this Mahat-Tattva, the principle of cosmic intelligence (Buddhi) dominates. It is the primordial soup from which all distinct elements will eventually crystallize.",
        "जैसे ही अव्यक्त पदार्थ का संतुलन बिगड़ता है, यह महत्तत्त्व में बदल जाता है- जो सभी भौतिक ऊर्जा का कुल, अविभाजित योग है। इस महत्तत्त्व के भीतर, लौकिक बुद्धि (बुद्धि) का सिद्धांत हावी है। यह वह आदिम सूप है जिससे अंततः सभी विशिष्ट तत्व क्रिस्टलीकृत होंगे।",
        Icons.Default.Cloud, Color(0xFF9C27B0)
    ),
    CreationStep(
        "03", CreationPhase.PRIMARY,
        "Ahankara (False Ego)", "अहंकार (मिथ्या अभिमान)",
        null,
        "From the pure intelligence of the Mahat-Tattva, the concept of Ahankara (False Ego) evolves. Ahankara creates the fundamental feeling of separation from the Supreme. It immediately bifurcates into three distinct modes based on the Gunas: Vaikarika (Sattvic), Taijasa (Rajasic), and Tamasa (Tamasic), which respectively generate the mind, senses, and physical elements.",
        "महत्तत्त्व की शुद्ध बुद्धि से, अहंकार की अवधारणा विकसित होती है। अहंकार परमात्मा से अलगाव की मूल भावना पैदा करता है। यह तुरंत गुणों के आधार पर तीन अलग-अलग तरीकों में विभाजित हो जाता है: वैकारिक (सात्विक), तैजस (राजसिक), और तामस (तामसिक), जो क्रमशः मन, इंद्रियों और भौतिक तत्वों का निर्माण करते हैं।",
        Icons.Default.Face, Color(0xFF607D8B)
    ),
    CreationStep(
        "04", CreationPhase.PRIMARY,
        "Evolution of Elements", "पंचमहाभूतों का विकास",
        null,
        "Under the heavy influence of the Tamasic ego, the subtle sensory perceptions (Tanmatras) and the gross physical elements (Pancha Maha Bhutas) sequentially unfold: Sound generating Ether (Space), Touch generating Air, Form generating Fire, Taste generating Water, and Odor generating Earth. These five elements form the fundamental building blocks of all physical forms.",
        "तामसिक अहंकार के प्रभाव के तहत, सूक्ष्म संवेदी धारणाएं (तन्मात्राएं) और स्थूल भौतिक तत्व (पंच महाभूत) क्रमिक रूप से सामने आते हैं: ध्वनि से आकाश, स्पर्श से वायु, रूप से अग्नि, स्वाद से जल, और गंध से पृथ्वी। ये पांच तत्व सभी भौतिक रूपों के मूलभूत निर्माण खंड बनाते हैं।",
        Icons.Default.Terrain, Color(0xFF388E3C)
    ),
    CreationStep(
        "05", CreationPhase.PRIMARY,
        "Innumerable Brahmāṇḍas", "असंख्य ब्रह्मांडों की उत्पत्ति",
        "अण्डं तु हेमवर्णं तदभवत्।",
        "Purāṇic and Vaiṣṇava theological imagery describes innumerable Brahmāṇḍas (cosmic universes) arising with Kāraṇodakaśāyī Viṣṇu's (Mahā-Viṣṇu's) breathing. As He rests in the Causal Ocean, universes emerge and expand during His exhalation, and dissolve during His inhalation. Each Brahmāṇḍa is a massive sphere enclosed within concentric layers of elements. This is the origin of the vast cosmic manifestation.",
        "पौराणिक और वैष्णव धार्मिक चित्रण में कारणादकशायी विष्णु (महा-विष्णु) की श्वास के साथ असंख्य ब्रह्मांडों की उत्पत्ति का वर्णन है। कारण सागर में विश्राम करते हुए, उनके श्वास छोड़ने पर ब्रह्मांड प्रकट होते हैं और श्वास लेने पर विलीन हो जाते हैं। प्रत्येक ब्रह्मांड तत्वों की संकेंद्रित परतों के भीतर घिरा एक विशाल गोला है। यह विशाल लौकिक अभिव्यक्ति का मूल है।",
        Icons.Default.BlurCircular, colors.goldenEgg
    ),

    // --- PHASE 2: STHITI ---
    CreationStep(
        "06", CreationPhase.MAINTENANCE,
        "Garbhodakaśāyī Viṣṇu", "गर्भोदकशायी विष्णु",
        null,
        "To initiate localized cosmic arrangement within these universes, the second Puruṣa manifestation, Garbhodakaśāyī Viṣṇu, enters each individual Brahmāṇḍa. He fills part of the universe with the Garbhodaka ocean and rests upon the serpent Śeṣa (Ananta). He acts as the primary soul and sustainer of the specific universe.",
        "इन ब्रह्मांडों के भीतर स्थानीयकृत लौकिक व्यवस्था शुरू करने के लिए, द्वितीय पुरुष, गर्भोदकशायी विष्णु, प्रत्येक ब्रह्मांड में प्रवेश करते हैं। वे ब्रह्मांड के एक हिस्से को गर्भोदक सागर से भर देते हैं और शेष (अनंत) सर्प पर विश्राम करते हैं। वे विशिष्ट ब्रह्मांड की प्राथमिक आत्मा और पालनकर्ता के रूप में कार्य करते हैं।",
        Icons.Default.Water, colors.vishnuBlue
    ),
    CreationStep(
        "07", CreationPhase.MAINTENANCE,
        "The Universal Lotus", "नाभि-कमल का उद्भव",
        null,
        "As Garbhodakaśāyī Viṣṇu rests, a singular, magnificent lotus stem sprouts from His navel (Padmanabha). At the top of this stem blooms a radiant lotus flower. This lotus serves as the highest planetary system and the literal and figurative birthplace of Lord Brahmā.",
        "गर्भोदकशायी विष्णु के विश्राम करते समय, उनकी नाभि (पद्मनाभ) से एक शानदार कमल का तना अंकुरित होता है। इस तने के शीर्ष पर एक दीप्तिमान कमल का फूल खिलता है। यह कमल उच्चतम ग्रह प्रणाली और भगवान ब्रह्मा के शाब्दिक और आलंकारिक जन्मस्थान के रूप में कार्य करता है।",
        Icons.Default.Spa, Color(0xFFE91E63)
    ),

    // --- PHASE 3: VISARGA ---
    CreationStep(
        "08", CreationPhase.SECONDARY,
        "Birth of Brahmā", "ब्रह्मा का जन्म",
        "ब्रह्मा देवानां प्रथमः संबभूव।",
        "Seated amidst the petals of the radiant lotus, Lord Brahmā appears. He is the first created being within the universe and its supreme engineer. Initially confused by his origin, he enters profound meditation (Tapa) upon hearing the divine syllables. Pleased by his dedication, the Lord awakens within him the complete Vedic knowledge required for secondary creation.",
        "कमल की पंखुड़ियों के बीच बैठे, भगवान ब्रह्मा प्रकट होते हैं। वे ब्रह्मांड के भीतर पहले निर्मित प्राणी और इसके सर्वोच्च इंजीनियर हैं। शुरू में अपनी उत्पत्ति से भ्रमित होकर, वे दिव्य अक्षरों को सुनकर गहन ध्यान (तप) में प्रवेश करते हैं। उनके समर्पण से प्रसन्न होकर, भगवान उनके भीतर द्वितीयक सृजन के लिए आवश्यक संपूर्ण वैदिक ज्ञान जाग्रत करते हैं।",
        Icons.Default.Person, colors.goldenEgg
    ),
    CreationStep(
        "09", CreationPhase.SECONDARY,
        "Secondary Creation (Visarga)", "विसर्ग और १४ लोक",
        null,
        "Armed with Vedic wisdom, Lord Brahmā begins the 'Visarga' (secondary creation). He creates the planetary systems (Lokas), manifests the progenitors (Prajapatis), initiates the flow of time (Kala), and systematically designs the countless biological forms (Yonis) to house the souls based on their karma.",
        "वैदिक ज्ञान से लैस होकर, भगवान ब्रह्मा 'विसर्ग' (द्वितीयक सृजन) शुरू करते हैं। वे ग्रह प्रणालियों (लोकों) का निर्माण करते हैं, प्रजापतियों को प्रकट करते हैं, समय (काल) का प्रवाह शुरू करते हैं, और आत्माओं को उनके कर्म के आधार पर रखने के लिए अनगिनत जैविक रूपों (योनियों) को व्यवस्थित रूप से डिजाइन करते हैं।",
        Icons.Default.Layers, Color(0xFF9C27B0)
    ),

    // --- PHASE 4: FINAL EXPANSION ---
    CreationStep(
        "10", CreationPhase.MAINTENANCE,
        "Kṣīrodakaśāyī Viṣṇu", "परमात्मा (क्षीरोदकशायी विष्णु)",
        "ईश्वरः सर्वभूतानां हृद्देशेऽर्जुन तिष्ठति।",
        "The third Puruṣa, Kṣīrodakaśāyī Viṣṇu, is associated with the Ocean of Milk. He is present within the universe as the Paramātmā (Supersoul), residing within every single living being. He is intimately associated with the maintenance of the universe and acts as the ultimate witness and guide for all souls.",
        "तृतीय पुरुष, क्षीरोदकशायी विष्णु, क्षीर सागर (दूध का सागर) से जुड़े हैं। वे ब्रह्मांड के भीतर परमात्मा (सुपरसोल) के रूप में मौजूद हैं, जो प्रत्येक जीवित प्राणी के भीतर निवास करते हैं। वे ब्रह्मांड के पालन-पोषण से गहराई से जुड़े हैं और सभी आत्माओं के लिए अंतिम साक्षी और मार्गदर्शक के रूप में कार्य करते हैं।",
        Icons.Default.Favorite, Color(0xFF00BCD4)
    )
)

private fun getDivineElements(colors: CreatorThemeColors) = listOf(
    ElementInfo(
        "Transcendental Matter", "दिव्य तत्व (अप्राकृत / शुद्ध सत्व)",
        "The Spiritual Energy", "अप्राकृत ऊर्जा",
        "The bodies, attire, and weapons of the supreme deities are entirely constructed of 'Aprakrita Tattva' (Transcendental Matter) or 'Suddha Sattva' (Pure Goodness). This divine substance is fundamentally different from the physical elements in our universe. It is completely unmixed with Tamas (ignorance) or Rajas (passion), and is fully conscious, eternal, and blissful.",
        "सर्वोच्च देवताओं के शरीर, वस्त्र और हथियार पूरी तरह से 'अप्राकृत तत्त्व' या 'शुद्ध सत्व' से निर्मित हैं। यह दिव्य पदार्थ हमारे ब्रह्मांड के भौतिक तत्वों से मौलिक रूप से अलग है। यह पूरी तरह से तमस (अज्ञान) या रजस (जुनून) से अछूता है, और पूरी तरह से चेतन, शाश्वत और आनंदमय है।",
        Icons.Default.AutoAwesome, colors.vishnuBlue
    ),
    ElementInfo(
        "The Cosmic Forge", "लौकिक भट्ठी",
        "Forging from Surya's Tejas", "सूर्य के तेज से हथियारों का निर्माण",
        "According to Purāṇic accounts, Vishwakarma placed Surya (the Sun God) upon his divine lathe and shaved off a portion of his blinding cosmic brilliance (Tejas). From this incredibly potent, concentrated solar-spiritual energy, Vishwakarma forged the supreme weapons of the deities, such as Shiva's Trishul and Vishnu's Sudarshana Chakra.",
        "पौराणिक वृत्तांतों के अनुसार, विश्वकर्मा ने सूर्य देव को अपने दिव्य खराद पर रखा और उनके अंधे करने वाले लौकिक तेज (तेज) का एक हिस्सा छील दिया। इस अकल्पनीय शक्तिशाली, केंद्रित सौर-आध्यात्मिक ऊर्जा से, विश्वकर्मा ने देवताओं के सर्वोच्च हथियारों का निर्माण किया, जैसे कि शिव का त्रिशूल और विष्णु का सुदर्शन चक्र।",
        Icons.Default.LocalFireDepartment, colors.goldenEgg
    )
)

// ====================================================================
// 4. MAIN SCREEN COMPOSABLE
// ====================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreationScreen(onBackPress: () -> Unit = {}) {
    val colors = getCreatorThemeColors()
    var selectedTab by remember { mutableIntStateOf(0) }
    val titles = listOf("Chronology", "Puruṣa Manifestations", "Innumerable Brahmāṇḍas", "Sacred Elements")

    Scaffold(
        containerColor = colors.background,
        topBar = {
            TopAppBar(
                title = {
                    Text("Cosmic Genesis", color = colors.textMain, fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    IconButton(onClick = onBackPress) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = colors.textMain)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = colors.surface)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                containerColor = colors.surface,
                contentColor = colors.vishnuBlue,
                edgePadding = 16.dp,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(Modifier.tabIndicatorOffset(tabPositions[selectedTab]), color = colors.vishnuBlue)
                },
                divider = { HorizontalDivider(color = colors.divider) }
            ) {
                titles.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                title,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                                color = if (selectedTab == index) colors.vishnuBlue else colors.textSecondary,
                                fontSize = 13.sp
                            )
                        }
                    )
                }
            }

            when (selectedTab) {
                0 -> ChronologyTab(colors)
                1 -> PurusaManifestationsTab(colors)
                2 -> BrahmandasTab(colors)
                3 -> DivineElementsTab(colors)
            }
        }
    }
}

// ====================================================================
// 5. TAB 1: CHRONOLOGY (TIMELINE)
// ====================================================================

@Composable
fun ChronologyTab(colors: CreatorThemeColors) {
    val timeline = getCreationTimeline(colors)
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 80.dp)) {
        item {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("The Purāṇic Timeline", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = colors.textMain)
                Text("Creation sequence from the primary expansion to localized elements.", fontSize = 14.sp, color = colors.textSecondary, modifier = Modifier.padding(top = 8.dp))
            }
        }

        itemsIndexed(timeline) { index, step ->
            TimelineNodeExpanded(step, index, timeline.size, colors)
        }
    }
}

@Composable
fun TimelineNodeExpanded(step: CreationStep, index: Int, totalCount: Int, colors: CreatorThemeColors) {
    var expanded by remember { mutableStateOf(false) }

    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        Box(modifier = Modifier.width(70.dp).fillMaxHeight(), contentAlignment = Alignment.TopCenter) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val centerX = size.width / 2
                val startY = if (index == 0) 30.dp.toPx() else 0f
                val endY = if (index == totalCount - 1) 30.dp.toPx() else size.height
                drawLine(color = colors.divider, start = Offset(centerX, startY), end = Offset(centerX, endY), strokeWidth = 2.dp.toPx())
            }
            Box(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(colors.surface)
                    .border(2.dp, step.color, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(step.icon, null, tint = step.color, modifier = Modifier.size(20.dp))
            }
        }

        Card(
            modifier = Modifier
                .weight(1f)
                .padding(end = 16.dp, bottom = 16.dp, top = 8.dp)
                .clickable { expanded = !expanded }
                .animateContentSize(),
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            border = BorderStroke(1.dp, colors.divider),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(step.phase.name, style = MaterialTheme.typography.labelSmall, color = step.color, letterSpacing = 1.sp, fontWeight = FontWeight.Bold)
                Text(step.titleEn, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = colors.textMain, modifier = Modifier.padding(top = 4.dp))
                Text(step.titleHi, fontSize = 14.sp, color = colors.textSecondary, modifier = Modifier.padding(bottom = 8.dp))

                if (step.shloka != null) {
                    Text(
                        text = step.shloka, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = colors.shlokaColor, fontStyle = FontStyle.Italic, textAlign = TextAlign.Center,
                        modifier = Modifier.background(colors.shlokaColor.copy(alpha = 0.1f), RoundedCornerShape(4.dp)).padding(8.dp).fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Text(step.descEn, fontSize = 14.sp, color = colors.textMain, lineHeight = 20.sp)

                if (expanded) {
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = colors.divider)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(step.descHi, fontSize = 14.sp, color = colors.textSecondary, lineHeight = 20.sp)
                } else {
                    Text("Tap to read Hindi...", fontSize = 12.sp, color = colors.vishnuBlue, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
                }
            }
        }
    }
}

// ====================================================================
// 6. TAB 2: PURUṢA MANIFESTATIONS
// ====================================================================

@Composable
fun PurusaManifestationsTab(colors: CreatorThemeColors) {
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = colors.warningBg), border = BorderStroke(1.dp, colors.warningText.copy(alpha = 0.5f))) {
                Row(modifier = Modifier.padding(16.dp)) {
                    Icon(Icons.Default.Info, null, tint = colors.warningText)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Theological Warning", fontWeight = FontWeight.Bold, color = colors.warningText)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Different Hindu theological traditions use different doctrinal hierarchies. These should not be artificially merged into one universally accepted hierarchy.", fontSize = 13.sp, color = colors.textMain)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("विभिन्न हिंदू धार्मिक परंपराएं अलग-अलग सैद्धांतिक पदानुक्रमों का उपयोग करती हैं। इन्हें कृत्रिम रूप से एक पदानुक्रम में नहीं मिलाया जाना चाहिए।", fontSize = 12.sp, color = colors.textSecondary)
                    }
                }
            }
        }

        item {
            Text("Puruṣa Manifestations (Vaiṣṇava Framework)", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = colors.vishnuBlue)
        }

        item { PurusaCard(1, "Kāraṇodakaśāyī Viṣṇu", "Mahā-Viṣṇu", "First Puruṣa. Associated with the Causal Ocean and the total material energy. Innumerable Brahmāṇḍas arise in this cosmological process. He is the cause/source of the subsequent Puruṣa manifestations.", "प्रथम पुरुष। कारण सागर और कुल भौतिक ऊर्जा से जुड़े हैं। इस ब्रह्माण्डीय प्रक्रिया में असंख्य ब्रह्मांड उत्पन्न होते हैं। वे बाद के पुरुष अवतारों के कारण/स्रोत हैं।", colors) }

        item {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { Icon(Icons.Default.ArrowDownward, null, tint = colors.divider) }
        }

        item { PurusaCard(2, "Garbhodakaśāyī Viṣṇu", "Second Puruṣa", "Enters each Brahmāṇḍa and is associated with the Garbhodaka ocean. Rests upon Śeṣa/Ananta. A lotus emerges from His navel, and Brahmā appears upon that lotus to carry out cosmic creation within the universe.", "द्वितीय पुरुष। प्रत्येक ब्रह्मांड में प्रवेश करते हैं और गर्भोदक सागर से जुड़े हैं। शेष/अनंत पर विश्राम करते हैं। उनकी नाभि से एक कमल निकलता है, और उस कमल पर ब्रह्मा लौकिक सृजन के लिए प्रकट होते हैं।", colors) }

        item {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { Icon(Icons.Default.ArrowDownward, null, tint = colors.divider) }
        }

        item { PurusaCard(3, "Kṣīrodakaśāyī Viṣṇu", "Third Puruṣa", "Associated with the Ocean of Milk. Present within the universe as Paramātmā (Supersoul). Present within every living being and associated with the maintenance of the universe.", "तृतीय पुरुष। क्षीर सागर (दूध का सागर) से जुड़े हैं। ब्रह्मांड के भीतर परमात्मा के रूप में मौजूद हैं। प्रत्येक जीवित प्राणी के भीतर मौजूद हैं और ब्रह्मांड के पालन-पोषण से जुड़े हैं।", colors) }

        item { Spacer(Modifier.height(16.dp)) }
        item { HorizontalDivider(color = colors.divider) }
        item { Spacer(Modifier.height(16.dp)) }

        item {
            Text("Śaiva Theological Tradition", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = colors.saivaColor)
        }

        item {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.saivaColor.copy(alpha = 0.5f))) {
                Column(Modifier.padding(16.dp)) {
                    Text("Sadāśiva", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = colors.saivaColor)
                    Spacer(Modifier.height(8.dp))
                    Text("A supreme form/aspect of Śiva. Described as transcendent and associated with the ultimate reality. His five-faced form appears in Śaiva textual and iconographic descriptions. His exact theological position differs according to the Śaiva/Vaiṣṇava tradition being followed.", color = colors.textMain, fontSize = 14.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("शिव का एक सर्वोच्च रूप/पहलू। पारलौकिक और परम सत्य से जुड़े रूप में वर्णित। उनका पंचमुखी रूप शैव पाठ्य विवरणों में दिखाई देता है। उनकी सटीक धार्मिक स्थिति पालन की जाने वाली परंपरा के अनुसार भिन्न होती है।", color = colors.textSecondary, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun PurusaCard(num: Int, title: String, subtitle: String, descEn: String, descHi: String, colors: CreatorThemeColors) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.vishnuBlue.copy(alpha = 0.5f))) {
        Row(Modifier.padding(16.dp)) {
            Surface(shape = CircleShape, color = colors.surfaceVariant, modifier = Modifier.size(36.dp), border = BorderStroke(1.dp, colors.vishnuBlue)) {
                Box(contentAlignment = Alignment.Center) { Text("$num", fontWeight = FontWeight.Bold, color = colors.vishnuBlue) }
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = colors.textMain)
                Text(subtitle, color = colors.goldenEgg, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(8.dp))
                Text(descEn, color = colors.textMain, fontSize = 14.sp, lineHeight = 20.sp)
                Spacer(Modifier.height(8.dp))
                Text(descHi, color = colors.textSecondary, fontSize = 13.sp, lineHeight = 18.sp)
            }
        }
    }
}

// ====================================================================
// 7. TAB 3: INNUMERABLE BRAHMANDAS
// ====================================================================

@Composable
fun BrahmandasTab(colors: CreatorThemeColors) {
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Box(
                modifier = Modifier.fillMaxWidth().height(180.dp).clip(RoundedCornerShape(16.dp)).background(Brush.radialGradient(listOf(Color(0xFF1A237E), Color.Black))),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    repeat(20) {
                        drawCircle(
                            color = Color.White.copy(alpha = 0.3f),
                            radius = (Math.random() * 30 + 5).toFloat(),
                            center = Offset((Math.random() * size.width).toFloat(), (Math.random() * size.height).toFloat()),
                            style = Stroke(width = 2f)
                        )
                    }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Innumerable Brahmāṇḍas", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Purāṇic Cosmology", color = colors.goldenEgg, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.divider)) {
                Column(Modifier.padding(16.dp)) {
                    Text("The Cosmic Universes", fontWeight = FontWeight.Bold, color = colors.vishnuBlue, fontSize = 18.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Purāṇic texts describe innumerable Brahmāṇḍas (cosmic universes). Each Brahmāṇḍa is described as having its own Brahmā and its own cosmic arrangement. Purāṇic literature also describes Brahmās with different numbers of heads in certain narratives. No scriptural mathematical formula establishes that the size of a universe determines the number of Brahmā's heads.", color = colors.textMain, fontSize = 14.sp, lineHeight = 20.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("पौराणिक ग्रंथों में असंख्य ब्रह्मांडों का वर्णन है। प्रत्येक ब्रह्मांड का अपना ब्रह्मा और अपनी लौकिक व्यवस्था वर्णित है। पौराणिक साहित्य कुछ कथाओं में विभिन्न संख्या में सिर वाले ब्रह्मा का भी वर्णन करता है। कोई भी शास्त्रीय गणितीय सूत्र यह स्थापित नहीं करता है कि ब्रह्मांड का आकार ब्रह्मा के सिरों की संख्या निर्धारित करता है।", color = colors.textSecondary, fontSize = 13.sp, lineHeight = 18.sp)
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = colors.surfaceVariant), border = BorderStroke(1.dp, colors.divider)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("TEXTUAL BASIS", fontWeight = FontWeight.Bold, color = colors.textSecondary, fontSize = 12.sp)
                        Spacer(Modifier.height(4.dp))
                        Text("• Śrīmad Bhāgavata Purāṇa\n• Brahmāṇḍa Purāṇa\n• Other Purāṇic cosmological passages", color = colors.textMain, fontSize = 13.sp)
                    }
                }
                Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = colors.surfaceVariant), border = BorderStroke(1.dp, colors.divider)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("STATUS", fontWeight = FontWeight.Bold, color = colors.textSecondary, fontSize = 12.sp)
                        Spacer(Modifier.height(4.dp))
                        Text("Innumerable Brahmāṇḍas:\nTRADITIONAL CONCEPT\n\n'Multiverse':\nMODERN COMPARISON", color = colors.textMain, fontSize = 13.sp)
                    }
                }
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = colors.surface), border = BorderStroke(1.dp, colors.divider)) {
                Row(Modifier.padding(16.dp)) {
                    Icon(Icons.Default.Block, null, tint = colors.textSecondary)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("MODERN CONCEPT — NOT SCRIPTURAL", fontWeight = FontWeight.Bold, color = colors.textSecondary, fontSize = 12.sp)
                        Text("OMNIVERSE", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 18.sp)
                        Spacer(Modifier.height(4.dp))
                        Text("A modern hypothetical term sometimes used for a collection of multiple multiverses. No direct Vedic/Purāṇic textual identification of an 'omniverse' has been established.", color = colors.textMain, fontSize = 14.sp)
                        Spacer(Modifier.height(4.dp))
                        Text("एक आधुनिक काल्पनिक शब्द जिसका उपयोग कभी-कभी कई मल्टीवर्स के संग्रह के लिए किया जाता है। 'ऑम्निवर्स' की कोई प्रत्यक्ष वैदिक/पौराणिक पहचान स्थापित नहीं हुई है।", color = colors.textSecondary, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}

// ====================================================================
// 8. TAB 4: DIVINE ELEMENTS
// ====================================================================

@Composable
fun DivineElementsTab(colors: CreatorThemeColors) {
    val divineElementsList = getDivineElements(colors)
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                Text("Cosmic & Divine Matter", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = colors.textMain)
                Text("Aprakrita Tattva vs Physical Elements", fontSize = 14.sp, color = colors.textSecondary, modifier = Modifier.padding(top = 4.dp))
            }
        }

        itemsIndexed(divineElementsList) { _, info ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                border = BorderStroke(1.dp, colors.divider)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(shape = RoundedCornerShape(12.dp), color = info.color.copy(alpha = 0.1f), modifier = Modifier.size(50.dp)) {
                            Box(contentAlignment = Alignment.Center) { Icon(info.icon, null, tint = info.color, modifier = Modifier.size(28.dp)) }
                        }
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text(info.categoryEn.uppercase(), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = info.color, letterSpacing = 1.sp)
                            Text(info.titleEn, fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 18.sp)
                            Text(info.titleHi, color = colors.textSecondary, fontSize = 14.sp)
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(info.descEn, style = MaterialTheme.typography.bodyMedium, color = colors.textMain, lineHeight = 20.sp)
                    Spacer(Modifier.height(8.dp))
                    Text(info.descHi, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary, lineHeight = 20.sp)
                }
            }
        }
    }
}