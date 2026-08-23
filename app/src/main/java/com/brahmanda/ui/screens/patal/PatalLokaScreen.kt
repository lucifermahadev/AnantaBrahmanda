package com.brahmanda.ui.screens.patal

import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// =====================================================
// 1. THEME & COLORS
// =====================================================

data class PatalaThemeColors(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val textMain: Color,
    val textSecondary: Color,
    val accentGold: Color,
    val divider: Color,
    val warningRed: Color
)

@Composable
fun getPatalaThemeColors(): PatalaThemeColors {
    val isDark = isSystemInDarkTheme()
    return PatalaThemeColors(
        background = if (isDark) Color(0xFF101010) else Color(0xFFF4F6F8),
        surface = if (isDark) Color(0xFF1E1E1E) else Color(0xFFFFFFFF),
        surfaceVariant = if (isDark) Color(0xFF2C2C2C) else Color(0xFFE9ECEF),
        textMain = if (isDark) Color(0xFFE0E0E0) else Color(0xFF212529),
        textSecondary = if (isDark) Color(0xFFAAAAAA) else Color(0xFF6C757D),
        accentGold = if (isDark) Color(0xFFFFD54F) else Color(0xFFD4AF37), // Hataka Gold
        divider = if (isDark) Color(0xFF333333) else Color(0xFFDEE2E6),
        warningRed = if (isDark) Color(0xFFEF5350) else Color(0xFFD32F2F)
    )
}

// =====================================================
// 2. DATA MODELS
// =====================================================

data class PatalaEntry(
    val level: Int,
    val nameEn: String,
    val nameHi: String,
    val ruler: String,
    val population: String,
    val detailsEn: String,
    val detailsHi: String,
    val source: String,
    val icon: ImageVector,
    val accentColor: Color
)

data class SukhEntry(
    val title: String,
    val desc: String,
    val icon: ImageVector
)

data class BeingEntry(
    val name: String,
    val subtitle: String,
    val description: String
)

// =====================================================
// 3. REPOSITORY (AUTHENTIC BHAGAVATA PURANA DATA)
// =====================================================

private val patalaList = listOf(
    PatalaEntry(
        level = 1,
        nameEn = "Atala", nameHi = "अतल",
        ruler = "Bala (Son of Maya Dānava)",
        population = "Svairiṇīs, Kāmiṇīs, Puṁścalīs",
        source = "Bhāgavata Purāṇa 5.24.16",
        icon = Icons.Default.SelfImprovement,
        accentColor = Color(0xFFAB47BC), // Purple
        detailsEn = "Atala is described as the realm of Bala, son of the great architect Maya. The Bhāgavata Purāṇa emphasizes extraordinary sensual enjoyment and intoxicating experiences here. Bala possesses a powerful yawn from which three kinds of women arise (svairiṇīs, kāmiṇīs, and puṁścalīs). They offer an intoxicating beverage called hāṭaka, which produces intense sensual pleasure and a false sense of supreme power.",
        detailsHi = "अतल मय दानव के पुत्र 'बल' का लोक है। भागवत पुराण यहाँ असाधारण कामुक सुख और नशीले अनुभवों पर जोर देता है। बल की जम्हाई से तीन प्रकार की स्त्रियां (स्वैरिणी, कामिनी और पुंश्चली) उत्पन्न होती हैं। वे 'हाटक' नामक एक नशीला पेय प्रदान करती हैं, जो अत्यधिक कामुक आनंद और सर्वोच्च शक्ति का झूठा अहसास पैदा करता है।"
    ),
    PatalaEntry(
        level = 2,
        nameEn = "Vitala", nameHi = "वितल",
        ruler = "Lord Hara (Śiva form)",
        population = "Śiva's associates",
        source = "Bhāgavata Purāṇa 5.24.17",
        icon = Icons.Default.Toll,
        accentColor = Color(0xFFFFCA28), // Gold
        detailsEn = "Vitala is described as a lower planetary system associated with Hara (a form of Lord Śiva). It is here that an extraordinary golden wealth called Hāṭaka is produced from the interaction of sacred waters and the vital fire associated with Hara. The inhabitants deeply enjoy this extraordinary golden wealth and create magnificent ornaments from it.",
        detailsHi = "वितल भगवान शिव के 'हर' स्वरूप से जुड़ा लोक है। यहाँ हर से जुड़ी पवित्र जल और अग्नि की अंतःक्रिया से 'हाटक' नामक एक असाधारण स्वर्ण उत्पन्न होता है। यहाँ के निवासी इस स्वर्ण का अत्यधिक आनंद लेते हैं और इससे शानदार आभूषण बनाते हैं।"
    ),
    PatalaEntry(
        level = 3,
        nameEn = "Sutala", nameHi = "सुतल",
        ruler = "Mahārāja Bali",
        population = "Pious Asuras",
        source = "Bhāgavata Purāṇa 5.24.18",
        icon = Icons.Default.Shield,
        accentColor = Color(0xFF42A5F5), // Divine Blue
        detailsEn = "Sutala is the extraordinarily prosperous realm granted to Mahārāja Bali by Lord Vāmana (Trivikrama). The text describes Bali's realm as possessing remarkable wealth, opulence, and enjoyment—surpassing even that of Indra. Most importantly, Lord Viṣṇu Himself acts as the guardian of this realm, protecting Bali and granting him supreme divine grace.",
        detailsHi = "सुतल वह असाधारण समृद्ध लोक है जो भगवान वामन (त्रिविक्रम) द्वारा महाराजा बलि को प्रदान किया गया था। यह लोक इंद्र के स्वर्ग से भी अधिक वैभवशाली है। सबसे महत्वपूर्ण बात यह है कि स्वयं भगवान विष्णु इस लोक के रक्षक के रूप में कार्य करते हैं, बलि की रक्षा करते हैं और उन्हें परम कृपा प्रदान करते हैं।"
    ),
    PatalaEntry(
        level = 4,
        nameEn = "Talātala", nameHi = "तलातल",
        ruler = "Maya Dānava",
        population = "Dānavas",
        source = "Bhāgavata Purāṇa 5.24.28",
        icon = Icons.Default.Architecture,
        accentColor = Color(0xFFEC407A), // Pinkish
        detailsEn = "Talātala is described as the realm of Maya Dānava, the great architect of the Asuras. Lord Śiva's protection is said to have been granted to Maya after the destruction of his three cities (Tripura). Here, Maya oversees extraordinary architectural opulence, unburdened by fear, protected by Śiva's immense grace.",
        detailsHi = "तलातल असुरों के महान वास्तुकार मय दानव का लोक है। त्रिपुरा के विनाश के बाद भगवान शिव ने मय को सुरक्षा और यह लोक प्रदान किया था। यहाँ मय बिना किसी भय के, शिव की अपार कृपा से सुरक्षित रहकर असाधारण वास्तुकला और वैभव का आनंद लेते हैं।"
    ),
    PatalaEntry(
        level = 5,
        nameEn = "Mahātala", nameHi = "महातल",
        ruler = "Nāga Kings",
        population = "Nāgas (Krodhavaśa, Takṣaka, Kāliya)",
        source = "Bhāgavata Purāṇa 5.24.29",
        icon = Icons.Default.AllInclusive,
        accentColor = Color(0xFF66BB6A), // Emerald Green
        detailsEn = "Mahātala is inhabited by powerful serpent beings (Nāgas), including prominent lineages like Krodhavaśa, Takṣaka, Kāliya, and Suṣeṇa. The text describes these serpents living with their wives, children, and friends in a state of extraordinary material prosperity and familial enjoyment, though they remain somewhat fearful of Garuḍa.",
        detailsHi = "महातल शक्तिशाली सर्प प्राणियों (नागों) का निवास स्थान है, जिनमें क्रोधवश, तक्षक, कालिया और सुषेण प्रमुख हैं। ये सर्प अपनी पत्नियों, बच्चों और मित्रों के साथ असाधारण भौतिक समृद्धि और पारिवारिक आनंद की स्थिति में रहते हैं, यद्यपि वे गरुड़ से कुछ भयभीत रहते हैं।"
    ),
    PatalaEntry(
        level = 6,
        nameEn = "Rasātala", nameHi = "रसातल",
        ruler = "Daityas and Dānavas",
        population = "Paṇis, Nivātakavacas, Kāleyas",
        source = "Bhāgavata Purāṇa 5.24.30",
        icon = Icons.Default.Hardware,
        accentColor = Color(0xFFFF7043), // Orange/Rust
        detailsEn = "Rasātala is inhabited by powerful Daityas, Dānavas, and other Asura groups such as the Paṇis, Nivātakavacas, Kāleyas, and Hiraṇyapuravāsins. They are extremely powerful and live in opulent conditions, but they constantly live in fear of Lord Hari's Sudarśana cakra and His divine carrier, Garuḍa.",
        detailsHi = "रसातल शक्तिशाली दैत्यों, दानवों और अन्य असुर समूहों जैसे पणियों, निवातकवचों और कालेयों का निवास है। वे अत्यंत शक्तिशाली हैं और भव्य परिस्थितियों में रहते हैं, लेकिन वे लगातार भगवान हरि के सुदर्शन चक्र और गरुड़ के भय में जीते हैं।"
    ),
    PatalaEntry(
        level = 7,
        nameEn = "Pātāla", nameHi = "पाताल",
        ruler = "Vāsuki and Nāga Lords",
        population = "Nāgas (Śaṅkha, Kulika, Mahāśaṅkha)",
        source = "Bhāgavata Purāṇa 5.24.31",
        icon = Icons.Default.Diamond,
        accentColor = Color(0xFF26C6DA), // Cyan/Gem
        detailsEn = "Pātāla is the lowest of the planetary systems, inhabited by master Nāgas like Vāsuki, Śaṅkha, Kulika, Śveta, and Dhanañjaya. It is an extraordinarily opulent realm characterized by magnificent residences, extraordinary material pleasures, and beautiful surroundings. The entire realm is brilliantly illuminated by the precious glowing jewels on the hoods of these great serpents.",
        detailsHi = "पाताल ग्रहों की प्रणालियों में सबसे निचला है, जहाँ वासुकि, शंख, कुलिक और श्वेत जैसे नाग रहते हैं। यह भव्य आवासों, असाधारण भौतिक सुखों और सुंदर परिवेश की विशेषता वाला एक अत्यंत समृद्ध लोक है। यह पूरा क्षेत्र इन महान सर्पों के फनों पर लगी कीमती चमकती मणियों से रोशन रहता है।"
    )
)

private val sukhList = listOf(
    SukhEntry("Magnificent Residences", "Palaces, temples, and houses constructed with precious gems.", Icons.Default.AccountBalance),
    SukhEntry("Nāga Jewels", "Glowing gems on serpent hoods that illuminate the realms without the sun.", Icons.Default.Flare),
    SukhEntry("Beautiful Gardens", "Lush gardens surpassing earthly beauty with divine trees and lakes.", Icons.Default.Park),
    SukhEntry("Sensual Pleasures", "Intense sensory enjoyment, beautiful companions, and fine clothing.", Icons.Default.Favorite),
    SukhEntry("Hāṭaka Gold", "Extraordinary golden ornaments born from the mystical Vitala realm.", Icons.Default.Toll),
    SukhEntry("Longevity & Health", "Freedom from ordinary diseases, rapid aging, and mundane earthly fatigue.", Icons.Default.Spa)
)

private val beingsList = listOf(
    BeingEntry("Mahārāja Bali", "The Devotee King (Sutala)", "Bali offered his entire kingdom to Lord Vāmana (Viṣṇu). As a result, the Lord granted him the realm of Sutala—which is wealthier than Indra's heaven—and personally serves as Bali's protector and doorkeeper."),
    BeingEntry("Maya Dānava", "The Great Architect (Talātala)", "A highly skilled architect associated with the lower planetary systems. He creates magnificent, illusion-like palaces and cities. He is protected by Lord Śiva."),
    BeingEntry("Nāga Kings", "Rulers of Pātāla & Mahātala", "Vāsuki, Takṣaka, Kāliya, and others rule the lowest realms. They possess extraordinary wealth, live in opulent societies, and wear brilliant jewels on their hoods that provide cosmic illumination."),
    BeingEntry("Ananta Śeṣa", "The Divine Support", "Described in Bhāgavata Purāṇa 5.25. Below Pātāla exists the thousand-headed divine serpent, Ananta (Śeṣa). He serves as the supporting base of the planetary systems and is deeply associated with Lord Viṣṇu.")
)

// =====================================================
// 4. MAIN UI SCREEN COMPOSABLE
// =====================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatalLokaScreen(navController: NavController? = null) {
    val colors = getPatalaThemeColors()
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("The 7 Lokas", "Sukh (Pleasures)", "Key Beings", "Sources")

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                "Pātāla-loka — पाताल लोक",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleLarge,
                                color = colors.textMain
                            )
                            Text(
                                "Lowest of the Seven Lower Planetary Systems",
                                style = MaterialTheme.typography.labelMedium,
                                color = colors.accentGold
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { navController?.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = colors.accentGold)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = colors.surface
                    )
                )
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = colors.surface,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            color = colors.accentGold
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
                                    color = if (selectedTab == index) colors.accentGold else colors.textSecondary
                                )
                            }
                        )
                    }
                }
            }
        },
        containerColor = colors.background
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Crossfade(targetState = selectedTab, label = "TabTransition") { tab ->
                when (tab) {
                    0 -> LokasHierarchyTab(colors)
                    1 -> SukhTab(colors)
                    2 -> KeyBeingsTab(colors)
                    3 -> SourcesTab(colors)
                }
            }
        }
    }
}

// =====================================================
// 5. TAB COMPOSABLES
// =====================================================

@Composable
fun LokasHierarchyTab(colors: PatalaThemeColors) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Essential Distinctions
        item {
            WarningCard(
                title = "Pātāla ≠ Naraka",
                message = "Pātāla and Naraka are fundamentally different. \n\n• Pātāla refers to the lower planetary systems inhabited by Nāgas, Asuras, and others, characterized by extraordinary material wealth and pleasures.\n\n• Naraka refers specifically to realms of karmic punishment.",
                icon = Icons.Default.Info,
                color = colors.accentGold,
                bgColor = colors.surfaceVariant
            )
        }

        item {
            Text(
                "Hierarchy of the Lower Planets",
                color = colors.textSecondary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
            )
        }

        // The 7 Worlds
        items(patalaList) { loka ->
            ExpandablePatalCard(loka, colors)
        }

        // Footer (Sesha Naga)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.surfaceVariant),
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                border = BorderStroke(1.dp, colors.divider)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.ArrowDownward, null, tint = colors.textSecondary)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Ananta Śeṣa",
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.textMain,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Below Pātāla is the realm of the thousand-headed divine serpent, Ananta, the supporting base of the planetary systems.",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun SukhTab(colors: PatalaThemeColors) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "The Purāṇic Pātāla is described not as a dark misery, but as an extraordinarily opulent lower planetary realm, illuminated by precious jewels and filled with material pleasures.",
                color = colors.textMain,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        items(sukhList.chunked(2)) { rowItems ->
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
                rowItems.forEach { sukh ->
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = colors.surface),
                        border = BorderStroke(1.dp, colors.divider)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Icon(sukh.icon, contentDescription = null, tint = colors.accentGold, modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(sukh.title, fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 14.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(sukh.desc, color = colors.textSecondary, fontSize = 12.sp, lineHeight = 16.sp)
                        }
                    }
                }
                // Handle odd number of items
                if (rowItems.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }

        item {
            WarningCard(
                title = "Still Saṃsāra",
                message = "Even extraordinarily pleasurable realms such as Pātāla remain part of the conditioned cosmos. Material pleasure, no matter how immense, should not be confused with Mokṣa (liberation).",
                icon = Icons.Default.Warning,
                color = colors.warningRed,
                bgColor = colors.surfaceVariant
            )
        }
    }
}

@Composable
fun KeyBeingsTab(colors: PatalaThemeColors) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(beingsList) { being ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                border = BorderStroke(1.dp, colors.divider)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(being.name, fontWeight = FontWeight.Bold, color = colors.accentGold, fontSize = 18.sp)
                    Text(being.subtitle, color = colors.textMain, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(being.description, color = colors.textSecondary, fontSize = 14.sp, lineHeight = 20.sp)
                }
            }
        }
    }
}

@Composable
fun SourcesTab(colors: PatalaThemeColors) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                border = BorderStroke(1.dp, colors.divider),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Primary Scriptural Source", color = colors.accentGold, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(Modifier.height(16.dp))

                    Text("Śrīmad Bhāgavata Purāṇa", fontWeight = FontWeight.Bold, color = colors.textMain, fontSize = 15.sp)
                    Text("• Canto 5, Chapter 24: Describes the subterranean heavenly planets (Bila-svarga), Bali Mahārāja, Maya Dānava, and the various Nāga and Asura realms.", color = colors.textSecondary, fontSize = 13.sp, modifier = Modifier.padding(top = 4.dp))
                    Text("• Canto 5, Chapter 25: Describes the glories of Lord Ananta (Śeṣa) below the lower planetary systems.", color = colors.textSecondary, fontSize = 13.sp, modifier = Modifier.padding(top = 4.dp))

                    Spacer(Modifier.height(24.dp))

                    Text("Cross-References", color = colors.accentGold, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("• Viṣṇu Purāṇa\n• Vāyu Purāṇa\n• Brahmāṇḍa Purāṇa", color = colors.textSecondary, fontSize = 14.sp, lineHeight = 22.sp)
                }
            }
        }
    }
}

// =====================================================
// 6. HELPER COMPONENTS
// =====================================================

@Composable
fun ExpandablePatalCard(loka: PatalaEntry, colors: PatalaThemeColors) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
            .shadow(2.dp, RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        border = BorderStroke(1.dp, if(expanded) loka.accentColor else colors.divider),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = CircleShape,
                        color = loka.accentColor.copy(alpha = 0.1f),
                        contentColor = loka.accentColor,
                        modifier = Modifier.size(42.dp),
                        border = BorderStroke(2.dp, loka.accentColor.copy(0.5f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(text = "${loka.level}", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                        }
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(loka.nameEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = colors.textMain)
                        Text(loka.nameHi, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
                    }
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = colors.textSecondary
                )
            }

            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(loka.icon, null, tint = loka.accentColor, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(8.dp))
                Text("Ruler/Associated: ${loka.ruler}", style = MaterialTheme.typography.labelMedium, color = colors.textMain)
            }

            if (expanded) {
                Spacer(Modifier.height(16.dp))
                HorizontalDivider(color = colors.divider)
                Spacer(Modifier.height(16.dp))

                InfoChip("Inhabitants", loka.population, colors.accentGold, colors)
                Spacer(Modifier.height(12.dp))

                Text(loka.source, style = MaterialTheme.typography.labelSmall, color = colors.textSecondary, fontStyle = FontStyle.Italic)
                Spacer(Modifier.height(8.dp))

                Text("Description:", style = MaterialTheme.typography.labelMedium, color = colors.accentGold, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(loka.detailsEn, style = MaterialTheme.typography.bodyMedium, color = colors.textMain, lineHeight = 22.sp)

                Spacer(Modifier.height(16.dp))

                Text("विवरण:", style = MaterialTheme.typography.labelMedium, color = colors.accentGold, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(loka.detailsHi, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary, lineHeight = 22.sp)
            }
        }
    }
}

@Composable
fun InfoChip(label: String, value: String, tint: Color, colors: PatalaThemeColors) {
    Surface(
        color = colors.surfaceVariant,
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(1.dp, colors.divider)
    ) {
        Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
            Text("$label: ", color = tint, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
            Text(value, color = colors.textMain, style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
fun WarningCard(title: String, message: String, icon: ImageVector, color: Color, bgColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        border = BorderStroke(1.dp, color.copy(alpha = 0.5f))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp).padding(top = 2.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, color = color, style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(8.dp))
                Text(message, color = Color.Gray, style = MaterialTheme.typography.bodySmall, lineHeight = 20.sp)
            }
        }
    }
}