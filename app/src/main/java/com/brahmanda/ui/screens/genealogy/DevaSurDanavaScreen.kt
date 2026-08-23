package com.brahmanda.ui.screens.genealogy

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

// ====================================================================
// 1. THEME & COLORS (System Theme Aware)
// ====================================================================

data class GenealogyThemeColors(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val textMain: Color,
    val textSecondary: Color,
    val accentGold: Color,
    val divider: Color
)

@Composable
fun getGenealogyThemeColors(): GenealogyThemeColors {
    val isDark = isSystemInDarkTheme()
    return GenealogyThemeColors(
        background = if (isDark) Color(0xFF0F1218) else Color(0xFFF4F6F9),
        surface = if (isDark) Color(0xFF1A1F2C) else Color(0xFFFFFFFF),
        surfaceVariant = if (isDark) Color(0xFF252D3F) else Color(0xFFE2E8F0),
        textMain = if (isDark) Color(0xFFE2E8F0) else Color(0xFF1E293B),
        textSecondary = if (isDark) Color(0xFFA0AEC0) else Color(0xFF4A5568),
        accentGold = if (isDark) Color(0xFFF6AD55) else Color(0xFFD97706),
        divider = if (isDark) Color(0xFF2D3748) else Color(0xFFCBD5E1)
    )
}

// ====================================================================
// 2. DATA MODELS
// ====================================================================

data class CosmicEntity(
    val category: String,
    val categoryHi: String,
    val nameEn: String,
    val nameHi: String,
    val lineageEn: String,
    val lineageHi: String,
    val descriptionEn: String,
    val descriptionHi: String,
    val figuresEn: String,
    val figuresHi: String,
    val sourceType: String,
    val certainty: String,
    val icon: ImageVector,
    val color: Color
)

// ====================================================================
// 3. DATA REPOSITORY (Authentic Textual Genealogy)
// ====================================================================

val cosmologicalBeingsList = listOf(

    // --- ASURA TRADITIONS ---
    CosmicEntity(
        category = "Asura Traditions", categoryHi = "असुर परंपराएं",
        nameEn = "Asura (Broad Category)", nameHi = "असुर (व्यापक वर्ग)",
        lineageEn = "Various lineages across texts.", lineageHi = "विभिन्न ग्रंथों में अलग-अलग वंश।",
        descriptionEn = "Asura is a broad class/term whose meaning changes across Vedic and later Purāṇic literature. In the oldest Vedic texts, it can be an epithet associated with powerful divine beings. In later Purāṇic mythology, it commonly denotes powerful anti-Deva beings. It should not be simply translated as 'evil demon'.",
        descriptionHi = "असुर एक व्यापक वर्ग/शब्द है जिसका अर्थ वैदिक और बाद के पौराणिक साहित्य में बदलता है। सबसे पुराने वैदिक ग्रंथों में, यह शक्तिशाली दिव्य प्राणियों से जुड़ी एक उपाधि हो सकती है। बाद की पौराणिक कथाओं में, यह आमतौर पर शक्तिशाली देव-विरोधी प्राणियों को दर्शाता है। इसका अर्थ केवल 'दुष्ट राक्षस' नहीं है।",
        figuresEn = "Encompasses Daityas, Dānavas, and other branches.", figuresHi = "इसमें दैत्य, दानव और अन्य शाखाएं शामिल हैं।",
        sourceType = "Veda, Purāṇa", certainty = "Text-Dependent",
        icon = Icons.Default.AllInclusive, color = Color(0xFFD32F2F)
    ),
    CosmicEntity(
        category = "Asura Traditions", categoryHi = "असुर परंपराएं",
        nameEn = "Daitya", nameHi = "दैत्य",
        lineageEn = "Prajāpati Kaśyapa + Diti", lineageHi = "प्रजापति कश्यप + दिति",
        descriptionEn = "A specific lineage within the Asura tradition, descending from Diti. It is crucial to note that Prahlāda and Bali are Daityas. Portraying them simply as 'evil demons' is inaccurate, as Prahlāda is a supreme devotee of Viṣṇu, and Bali is central to the Vāmana narrative.",
        descriptionHi = "असुर परंपरा के भीतर एक विशिष्ट वंश, जो दिति से उत्पन्न हुआ है। यह ध्यान रखना महत्वपूर्ण है कि प्रह्लाद और बलि दैत्य हैं। उन्हें केवल 'दुष्ट राक्षसों' के रूप में चित्रित करना गलत है, क्योंकि प्रह्लाद विष्णु के सर्वोच्च भक्त हैं, और बलि वामन कथा के केंद्र में हैं।",
        figuresEn = "Hiraṇyakaśipu, Hiraṇyākṣa, Prahlāda, Virocana, Bali (Mahābali), Bāṇa, Andhaka.", figuresHi = "हिरण्यकशिपु, हिरण्याक्ष, प्रह्लाद, विरोचन, बलि (महाबली), बाणासुर, अंधक।",
        sourceType = "Purāṇa, Itihāsa", certainty = "Directly Attested",
        icon = Icons.Default.Group, color = Color(0xFFC2185B)
    ),
    CosmicEntity(
        category = "Asura Traditions", categoryHi = "असुर परंपराएं",
        nameEn = "Dānava", nameHi = "दानव",
        lineageEn = "Prajāpati Kaśyapa + Danu", lineageHi = "प्रजापति कश्यप + दनु",
        descriptionEn = "Another distinct lineage of Asuras descending from Danu. Daitya and Dānava are separate genealogical branches. Maya Dānava, a prominent figure, was the great architect associated with the three cities of Tripura (Note: Tripurāri is Śiva, not Maya).",
        descriptionHi = "दनु से उत्पन्न असुरों का एक और अलग वंश। दैत्य और दानव अलग-अलग वंशावली शाखाएं हैं। मय दानव एक प्रमुख व्यक्ति थे, जो त्रिपुरा के तीन शहरों से जुड़े महान वास्तुकार थे (नोट: त्रिपुरारी शिव हैं, मय नहीं)।",
        figuresEn = "Maya Dānava, Vipracitti, Puloma, Kālaka, Śambara, Namuci, Vṛṣaparvan.", figuresHi = "मय दानव, विप्रचित्ति, पुलोमा, कालक, शम्बर, नमुचि, वृषपर्वन्।",
        sourceType = "Purāṇa, Itihāsa", certainty = "Directly Attested",
        icon = Icons.Default.Architecture, color = Color(0xFF7B1FA2)
    ),

    // --- RAKSHASA & YAKSHA ---
    CosmicEntity(
        category = "Distinct Lineages", categoryHi = "विशिष्ट वंशावलियां",
        nameEn = "Rākṣasa", nameHi = "राक्षस",
        lineageEn = "Pulastya -> Viśravas -> Rākṣasa branches", lineageHi = "पुलस्त्य -> विश्रवा -> राक्षस शाखाएं",
        descriptionEn = "A distinct class of beings appearing in Vedic, epic, and Purāṇic literature. Rākṣasa is not simply another word for Asura. Vibhīṣaṇa is a Rākṣasa by birth but is portrayed as righteous and devoted to Rāma, establishing that Rākṣasa does not automatically equal evil.",
        descriptionHi = "वैदिक, महाकाव्य और पौराणिक साहित्य में दिखाई देने वाले प्राणियों का एक विशिष्ट वर्ग। राक्षस केवल असुर का दूसरा शब्द नहीं है। विभीषण जन्म से एक राक्षस हैं लेकिन उन्हें धार्मिक और राम के प्रति समर्पित रूप में चित्रित किया गया है, जो यह स्थापित करता है कि राक्षस का अर्थ स्वचालित रूप से दुष्ट नहीं है।",
        figuresEn = "Rāvaṇa, Kumbhakarṇa, Vibhīṣaṇa, Indrajit, Prahasta, Mārīca, Khara, Dūṣaṇa, Tāṭakā.", figuresHi = "रावण, कुंभकर्ण, विभीषण, इंद्रजीत, प्रहस्त, मारीच, खर, दूषण, ताड़का।",
        sourceType = "Itihāsa (Rāmāyaṇa), Purāṇa", certainty = "Directly Attested",
        icon = Icons.Default.VisibilityOff, color = Color(0xFFE64A19)
    ),
    CosmicEntity(
        category = "Distinct Lineages", categoryHi = "विशिष्ट वंशावलियां",
        nameEn = "Yakṣa", nameHi = "यक्ष",
        lineageEn = "Pulastya -> Viśravas -> Kubera (varies)", lineageHi = "पुलस्त्य -> विश्रवा -> कुबेर (ग्रंथानुसार)",
        descriptionEn = "A separate class traditionally associated with wealth, forests, nature, hidden treasures, and particular sacred places. While they share genealogical roots with Rākṣasas (through Viśravas), they are distinct.",
        descriptionHi = "एक अलग वर्ग जो पारंपरिक रूप से धन, जंगलों, प्रकृति, छिपे हुए खजाने और विशेष पवित्र स्थानों से जुड़ा है। यद्यपि वे (विश्रवा के माध्यम से) राक्षसों के साथ वंशावली की जड़ें साझा करते हैं, वे अलग हैं।",
        figuresEn = "Kubera (Vaiśravaṇa), Maṇibhadra, Pūrṇabhadra, Guhyaka groups.", figuresHi = "कुबेर (वैश्रवण), मणिभद्र, पूर्णभद्र, गुह्यक समूह।",
        sourceType = "Purāṇa, Itihāsa", certainty = "Directly Attested",
        icon = Icons.Default.Forest, color = Color(0xFF388E3C)
    ),

    // --- NAGAS & SPIRITUAL ENTITIES ---
    CosmicEntity(
        category = "Nāgas & Spirits", categoryHi = "नाग और आत्माएं",
        nameEn = "Nāga", nameHi = "नाग",
        lineageEn = "Prajāpati Kaśyapa + Kadrū", lineageHi = "प्रजापति कश्यप + कद्रू",
        descriptionEn = "Serpentine/serpent-associated beings frequently linked to subterranean or aquatic realms and sacred locations. Pātāla is the lowest of the seven lower regions where Nāgas are prominently associated. Important: Vāsuki is a principal king, but does not solely 'rule all of Pātāla'.",
        descriptionHi = "सर्पिल/सर्प-जुड़े प्राणी जो अक्सर भूमिगत या जलीय लोकों और पवित्र स्थानों से जुड़े होते हैं। पाताल सात निचले क्षेत्रों में सबसे निचला है जहां नाग प्रमुख रूप से जुड़े हुए हैं। महत्वपूर्ण: वासुकि एक प्रमुख राजा हैं, लेकिन अकेले 'पूरे पाताल पर शासन' नहीं करते हैं।",
        figuresEn = "Śeṣa (Ananta), Vāsuki, Takṣaka, Karkoṭaka, Padma, Mahāpadma, Kulika, Śaṅkha.", figuresHi = "शेष (अनंत), वासुकि, तक्षक, कर्कोटक, पद्म, महापद्म, कुलिक, शंख।",
        sourceType = "Purāṇa, Itihāsa", certainty = "Directly Attested",
        icon = Icons.Default.Waves, color = Color(0xFF00796B)
    ),
    CosmicEntity(
        category = "Nāgas & Spirits", categoryHi = "नाग और आत्माएं",
        nameEn = "Piśāca", nameHi = "पिशाच",
        lineageEn = "Varies across texts", lineageHi = "ग्रंथों में भिन्नता है",
        descriptionEn = "A separate class associated with wilderness, darkness, death-associated environments, and frightening spaces. Unlike Yakṣas (who have Kubera), there isn't a universally standardized 'king of all Piśācas'.",
        descriptionHi = "जंगल, अंधेरे, मृत्यु से जुड़े वातावरण और डरावने स्थानों से जुड़ा एक अलग वर्ग। यक्षों (जिनके पास कुबेर हैं) के विपरीत, 'सभी पिशाचों का राजा' जैसा कोई सार्वभौमिक रूप से मानकीकृत व्यक्ति नहीं है।",
        figuresEn = "Various Piśāca beings.", figuresHi = "विभिन्न पिशाच प्राणी।",
        sourceType = "Purāṇa, Later Tradition", certainty = "Text-Dependent",
        icon = Icons.Default.NightsStay, color = Color(0xFF616161)
    ),
    CosmicEntity(
        category = "Nāgas & Spirits", categoryHi = "नाग और आत्माएं",
        nameEn = "Bhūta", nameHi = "भूत",
        lineageEn = "Concept / Spirit Category", lineageHi = "अवधारणा / आत्मा श्रेणी",
        descriptionEn = "Bhūta literally has broad meanings such as 'being/entity' and 'that which has become'. In later religious usage, it refers to spirits or ghost-like beings. It is a broad category/term, not a single biological race or tribe equivalent to Daitya.",
        descriptionHi = "भूत के शाब्दिक रूप से व्यापक अर्थ हैं जैसे 'प्राणी/इकाई' और 'जो बन गया है'। बाद के धार्मिक उपयोग में, यह आत्माओं या भूत-जैसे प्राणियों को संदर्भित करता है। यह एक व्यापक श्रेणी/शब्द है, दैत्य के बराबर एक भी जैविक जाति या जनजाति नहीं है।",
        figuresEn = "Spirit/being category.", figuresHi = "आत्मा/प्राणी श्रेणी।",
        sourceType = "Purāṇa, Later Tradition", certainty = "Interpretive",
        icon = Icons.Default.Cloud, color = Color(0xFF757575)
    ),
    CosmicEntity(
        category = "Nāgas & Spirits", categoryHi = "नाग और आत्माएं",
        nameEn = "Preta", nameHi = "प्रेत",
        lineageEn = "Departed/Deceased State", lineageHi = "दिवंगत/मृत अवस्था",
        descriptionEn = "Preta is generally associated with the deceased/departed state, particularly in post-death rituals and later Hindu religious literature. It is not a permanent species or tribe.",
        descriptionHi = "प्रेत आम तौर पर मृतक/दिवंगत अवस्था से जुड़ा होता है, विशेष रूप से मृत्यु के बाद के अनुष्ठानों और बाद के हिंदू धार्मिक साहित्य में। यह कोई स्थायी प्रजाति या जनजाति नहीं है।",
        figuresEn = "The departed/deceased state.", figuresHi = "दिवंगत/मृत अवस्था।",
        sourceType = "Purāṇa, Dharmaśāstra", certainty = "Directly Attested",
        icon = Icons.Default.PersonOutline, color = Color(0xFF9E9E9E)
    ),

    // --- CELESTIAL BEINGS ---
    CosmicEntity(
        category = "Celestial Entities", categoryHi = "खगोलीय संस्थाएं",
        nameEn = "Gandharva", nameHi = "गन्धर्व",
        lineageEn = "Prajāpati Kaśyapa + Ariṣṭā / Muni (Varies)", lineageHi = "प्रजापति कश्यप + अरिष्टा / मुनि (ग्रंथानुसार)",
        descriptionEn = "A separate class of celestial musicians. Traditional roles include music, song, and an association with Soma in Vedic literature. They should not be merged with Yakṣas or Rākṣasas.",
        descriptionHi = "दिव्य संगीतकारों का एक अलग वर्ग। पारंपरिक भूमिकाओं में वैदिक साहित्य में संगीत, गीत और सोम के साथ जुड़ाव शामिल है। उन्हें यक्ष या राक्षसों के साथ नहीं मिलाया जाना चाहिए।",
        figuresEn = "Viśvāvasu, Tumburu, Hāhā, Hūhū, Citraratha.", figuresHi = "विश्वावसु, तुम्बुरु, हाहा, हूहू, चित्ररथ।",
        sourceType = "Veda, Itihāsa, Purāṇa", certainty = "Directly Attested",
        icon = Icons.Default.MusicNote, color = Color(0xFFF06292)
    ),
    CosmicEntity(
        category = "Celestial Entities", categoryHi = "खगोलीय संस्थाएं",
        nameEn = "Kinnara / Kiṃpuruṣa", nameHi = "किन्नर / किंपुरुष",
        lineageEn = "Varies depending on text", lineageHi = "ग्रंथ के आधार पर भिन्न",
        descriptionEn = "Groups appearing in epic/Purāṇic cosmological descriptions. Depending on the text and tradition, they are described differently. Important distinction: Kinnara ≠ Gandharva ≠ Yakṣa ≠ Rākṣasa.",
        descriptionHi = "महाकाव्य/पौराणिक ब्रह्मांड संबंधी विवरणों में दिखाई देने वाले समूह। पाठ और परंपरा के आधार पर, उनका वर्णन अलग-अलग तरीके से किया गया है। महत्वपूर्ण अंतर: किन्नर ≠ गंधर्व ≠ यक्ष ≠ राक्षस।",
        figuresEn = "Various celestial beings.", figuresHi = "विभिन्न खगोलीय प्राणी।",
        sourceType = "Purāṇa, Itihāsa", certainty = "Text-Dependent",
        icon = Icons.Default.Face, color = Color(0xFF8D6E63)
    ),
    CosmicEntity(
        category = "Celestial Entities", categoryHi = "खगोलीय संस्थाएं",
        nameEn = "Siddha", nameHi = "सिद्ध",
        lineageEn = "Spiritual Adeptness / Attainment", lineageHi = "आध्यात्मिक निपुणता / उपलब्धि",
        descriptionEn = "Siddhas are not simply a 'race of demons'. The term generally refers to perfected/adept beings or spiritually accomplished beings in different contexts. They belong under spiritual/extraordinary beings.",
        descriptionHi = "सिद्ध केवल 'राक्षसों की जाति' नहीं हैं। यह शब्द आम तौर पर विभिन्न संदर्भों में पूर्ण/निपुण प्राणियों या आध्यात्मिक रूप से सिद्ध प्राणियों को संदर्भित करता है। वे आध्यात्मिक/असाधारण प्राणियों के अंतर्गत आते हैं।",
        figuresEn = "Perfected beings / spiritually accomplished adepts.", figuresHi = "पूर्ण प्राणी / आध्यात्मिक रूप से सिद्ध निपुण।",
        sourceType = "Purāṇa, Later Tradition", certainty = "Directly Attested",
        icon = Icons.Default.SelfImprovement, color = Color(0xFFFFB300)
    ),
    CosmicEntity(
        category = "Celestial Entities", categoryHi = "खगोलीय संस्थाएं",
        nameEn = "Cāraṇa", nameHi = "चारण",
        lineageEn = "Celestial Origin", lineageHi = "खगोलीय उत्पत्ति",
        descriptionEn = "Another class of celestial beings appearing in epic/Purāṇic cosmology. They are associated with praise, sacred recitation, and celestial realms. They are distinct from Gandharvas.",
        descriptionHi = "महाकाव्य/पौराणिक ब्रह्मांड विज्ञान में दिखाई देने वाले दिव्य प्राणियों का एक और वर्ग। वे स्तुति, पवित्र पाठ और खगोलीय लोकों से जुड़े हैं। वे गंधर्वों से अलग हैं।",
        figuresEn = "Celestial bards and reciters.", figuresHi = "खगोलीय चारण और पाठ करने वाले।",
        sourceType = "Purāṇa, Itihāsa", certainty = "Directly Attested",
        icon = Icons.Default.RecordVoiceOver, color = Color(0xFFBA68C8)
    )
)

// ====================================================================
// 4. MAIN SCREEN UI
// ====================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenealogyScreen(onBackClick: () -> Unit = {}) {
    val colors = getGenealogyThemeColors()

    BackHandler { onBackClick() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Indian Cosmological Beings", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 20.sp)
                        Text("Traditional Lineages & Categories", style = MaterialTheme.typography.labelMedium, color = colors.accentGold)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = colors.textMain)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = colors.surface)
            )
        },
        containerColor = colors.background
    ) { paddingValues ->
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize().padding(paddingValues)
        ) {

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = colors.surfaceVariant),
                    border = BorderStroke(1.dp, colors.accentGold.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Info, null, tint = colors.accentGold)
                            Spacer(Modifier.width(8.dp))
                            Text("Traditional Framework", fontWeight = FontWeight.Bold, color = colors.accentGold, fontSize = 16.sp)
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "This genealogical breakdown relies exclusively on authentic Vedic, Purāṇic, and Itihāsa texts. It explicitly removes modern misinterpretations (e.g., Asura = evil demon, Maya = Tripurāri, or mixing spiritual lineages with biological evolution).",
                            color = colors.textMain, fontSize = 14.sp, lineHeight = 20.sp
                        )
                    }
                }
            }

            // Group by category to display headers
            val groupedEntities = cosmologicalBeingsList.groupBy { it.category to it.categoryHi }

            groupedEntities.forEach { (categoryPair, entities) ->
                item {
                    Column(modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)) {
                        Text(categoryPair.first, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = colors.textMain)
                        Text(categoryPair.second, fontSize = 14.sp, color = colors.textSecondary)
                        HorizontalDivider(modifier = Modifier.padding(top = 8.dp), color = colors.divider)
                    }
                }

                items(entities) { entity ->
                    ExpandableCosmicEntityCard(entity, colors)
                }
            }
        }
    }
}

// ====================================================================
// 5. COMPONENT WIDGETS
// ====================================================================

@Composable
private fun ExpandableCosmicEntityCard(data: CosmicEntity, colors: GenealogyThemeColors) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow))
            .shadow(2.dp, RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        border = BorderStroke(1.dp, if(expanded) data.color.copy(alpha = 0.5f) else colors.divider)
    ) {
        Column(Modifier.padding(16.dp)) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = data.color.copy(alpha = 0.15f),
                    modifier = Modifier.size(44.dp),
                    border = BorderStroke(1.dp, data.color.copy(0.3f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(data.icon, contentDescription = null, tint = data.color, modifier = Modifier.size(22.dp))
                    }
                }
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text(data.nameEn, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = colors.textMain)
                    Text(data.nameHi, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
                }
                Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = colors.textSecondary)
            }

            // Expanded Content
            if (expanded) {
                Spacer(Modifier.height(16.dp))

                // Textual Status Chips
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    StatusChip("Source", data.sourceType, colors)
                    StatusChip("Certainty", data.certainty, colors)
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = colors.divider)

                // Lineage
                Text("Lineage / Parentage:", fontWeight = FontWeight.Bold, color = data.color, fontSize = 13.sp)
                Text(data.lineageEn, fontSize = 14.sp, color = colors.textMain, modifier = Modifier.padding(bottom = 2.dp))
                Text(data.lineageHi, fontSize = 13.sp, color = colors.textSecondary, modifier = Modifier.padding(bottom = 12.dp))

                // Description
                Text("Description:", fontWeight = FontWeight.Bold, color = data.color, fontSize = 13.sp)
                Text(data.descriptionEn, style = MaterialTheme.typography.bodyMedium, color = colors.textMain, lineHeight = 20.sp, modifier = Modifier.padding(bottom = 2.dp))
                Text(data.descriptionHi, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary, lineHeight = 20.sp, modifier = Modifier.padding(bottom = 12.dp))

                // Famous Figures
                Text("Major Figures / Notes:", fontWeight = FontWeight.Bold, color = data.color, fontSize = 13.sp)
                Text(data.figuresEn, fontSize = 14.sp, color = colors.textMain, modifier = Modifier.padding(bottom = 2.dp))
                Text(data.figuresHi, fontSize = 13.sp, color = colors.textSecondary)
            }
        }
    }
}

@Composable
private fun StatusChip(label: String, value: String, colors: GenealogyThemeColors) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = colors.surfaceVariant,
        border = BorderStroke(1.dp, colors.divider)
    ) {
        Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("$label: ", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = colors.accentGold)
            Text(value, fontSize = 11.sp, color = colors.textMain)
        }
    }
}