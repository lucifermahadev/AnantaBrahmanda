package com.brahmanda.ui.screens.hell

import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ==========================================
// 1. DATA MODEL
// ==========================================

data class NarakaEntry(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val sinEn: String,
    val sinHi: String,
    val punishmentEn: String,
    val punishmentHi: String,
    val severity: Int // 1 to 5
)

// ==========================================
// 2. THE UI SCREEN
// ==========================================

data class ThemeColors(
    val background: Color,
    val surface: Color,
    val primaryRed: Color,
    val textMain: Color,
    val textSecondary: Color,
    val fireOrange: Color,
    val borderLight: Color,
    val cardTint: Color
)

@Composable
fun getNarakThemeColors(): ThemeColors {
    val isDark = isSystemInDarkTheme()
    return ThemeColors(
        background = if (isDark) Color(0xFF121212) else Color(0xFFFAFAFA),
        surface = if (isDark) Color(0xFF1E1E1E) else Color(0xFFFFFFFF),
        primaryRed = if (isDark) Color(0xFFEF5350) else Color(0xFFB71C1C),
        textMain = if (isDark) Color(0xFFEEEEEE) else Color(0xFF212121),
        textSecondary = if (isDark) Color(0xFFAAAAAA) else Color(0xFF757575),
        fireOrange = if (isDark) Color(0xFFFF7043) else Color(0xFFFF5722),
        borderLight = if (isDark) Color(0xFF333333) else Color(0xFFFFEBEE),
        cardTint = if (isDark) Color(0xFF2C1C1C) else Color(0xFFFEF2F2)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NarakScreen() {
    val colors = getNarakThemeColors()
    var selectedNaraka by remember { mutableStateOf<NarakaEntry?>(null) }
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Cosmology & Karma", "Bhāgavata Purāṇa", "Viṣṇu Purāṇa", "Garuda Purāṇa", "Sources")

    BackHandler(enabled = selectedNaraka != null) {
        selectedNaraka = null
    }

    Scaffold(
        containerColor = colors.background,
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = "Narakas in the Purāṇic Tradition",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = colors.primaryRed
                            )
                            Text(
                                text = "Different texts give different enumerations",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textSecondary
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { if (selectedNaraka != null) selectedNaraka = null }) {
                            Icon(
                                imageVector = if (selectedNaraka != null) Icons.Default.ArrowBack else Icons.Default.Gavel,
                                contentDescription = "Back",
                                tint = colors.primaryRed
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = colors.surface,
                        titleContentColor = colors.primaryRed
                    )
                )

                if (selectedNaraka == null) {
                    ScrollableTabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = colors.surface,
                        edgePadding = 16.dp,
                        indicator = { tabPositions ->
                            TabRowDefaults.SecondaryIndicator(
                                Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                                color = colors.primaryRed
                            )
                        },
                        divider = { HorizontalDivider(color = colors.borderLight) }
                    ) {
                        tabs.forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                text = {
                                    Text(
                                        title,
                                        fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                                        color = if (selectedTab == index) colors.primaryRed else colors.textSecondary
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(colors.background)
        ) {
            AnimatedContent(
                targetState = selectedNaraka,
                label = "HellTransition",
                transitionSpec = {
                    fadeIn() + slideInHorizontally { it } togetherWith fadeOut() + slideOutHorizontally { -it }
                }
            ) { naraka ->
                if (naraka != null) {
                    NarakaDetailView(naraka, colors)
                } else {
                    Crossfade(targetState = selectedTab, label = "TabTransition") { tab ->
                        when (tab) {
                            0 -> CosmologyTab(colors)
                            1 -> NarakaList(onItemClick = { selectedNaraka = it }, colors = colors)
                            2 -> VishnuPuranaTab(colors)
                            3 -> GarudaPuranaTab(colors)
                            4 -> SourcesTab(colors)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CosmologyTab(colors: ThemeColors) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ConceptCard(
                title = "Vedic and Purāṇic Development",
                icon = Icons.Default.HistoryEdu,
                colors = colors,
                content = "Early Vedic literature contains references to post-mortem destinations and punishment, but the elaborate descriptions of Naraka, its divisions, punishments and karmic causes are developed much more fully in later Hindu literature, especially the Purāṇas."
            )
        }
        item {
            ConceptCard(
                title = "Yama — Lord/Judge of the Realm of the Dead",
                icon = Icons.Default.Balance,
                colors = colors,
                content = "In Purāṇic literature, Yama is associated with death, judgment and the consequences of actions. The dead person is described as reaching Yama's domain, where the consequences of their deeds are considered and appropriate destinations or punishments are assigned."
            )
        }
        item {
            ConceptCard(
                title = "Citragupta",
                icon = Icons.Default.MenuBook,
                colors = colors,
                content = "Purāṇic traditions describe Citragupta as an associate of Yama involved in recording or presenting the deeds of beings for judgment."
            )
        }
        item {
            ConceptCard(
                title = "Karma and Naraka",
                icon = Icons.Default.Autorenew,
                colors = colors,
                content = "Naraka is associated with the consequences of sinful or harmful actions. Different texts describe particular Narakas and punishments for particular deeds. The descriptions emphasize moral causation rather than random punishment. Purāṇic texts describe different consequences corresponding to different types and degrees of wrongdoing. The exact association varies between texts."
            )
        }
        item {
            ConceptCard(
                title = "Temporary State, Not Eternal",
                icon = Icons.Default.HourglassEmpty,
                colors = colors,
                content = "Naraka is generally presented as a temporary karmic state rather than eternal damnation. After the consequences of karma are experienced, the jīva continues according to the karmic process and may obtain another birth."
            )
        }
        item {
            ConceptCard(
                title = "Naraka vs. Pātāla",
                icon = Icons.Default.Public,
                colors = colors,
                content = "Naraka and Pātāla are not simply synonymous. Purāṇic cosmology describes Pātāla as a category of subterranean/lower realms (often inhabited by Nagas, Daityas, etc.), while Naraka refers specifically to realms associated with karmic punishment."
            )
        }
        item {
            ConceptCard(
                title = "Vaitaraṇī — वैतरणी",
                icon = Icons.Default.Waves,
                colors = colors,
                content = "A dreadful river associated with Naraka in Purāṇic descriptions. Different texts give different descriptions of its nature and the beings who encounter it."
            )
        }
    }
}

@Composable
fun VishnuPuranaTab(colors: ThemeColors) {
    LazyColumn(contentPadding = PaddingValues(16.dp)) {
        item {
            Text(
                "Viṣṇu Purāṇa (Book II, Chapter VI)",
                color = colors.primaryRed,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "The Viṣṇu Purāṇa provides a different enumeration of Narakas compared to the Bhāgavata Purāṇa. The principal names mentioned include:",
                color = colors.textMain,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(16.dp))
        }

        val vpNames = listOf(
            "Raurava", "Śūkara", "Rodha", "Tāla", "Viśasana", "Mahājvāla", "Taptakumbha",
            "Lavaṇa", "Vimohana", "Rudhirāndha", "Vaitaraṇī", "Krimīśa", "Krimibhojana",
            "Asipatravana", "Kṛṣṇa", "Lālābhakṣa", "Dāruṇa", "Pūyavāha", "Pāpa", "Vahnijvāla",
            "Adhośiras", "Sandansa", "Kālasūtra", "Tamas", "Avīci", "Śvabhojana", "Apratiṣṭha", "Avīci (Another)"
        )

        itemsIndexed(vpNames) { index, name ->
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                border = BorderStroke(1.dp, colors.borderLight),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(colors.cardTint),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("${index + 1}", color = colors.primaryRed, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.width(16.dp))
                    Text(name, color = colors.textMain, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun GarudaPuranaTab(colors: ThemeColors) {
    val journeySteps = listOf(
        "Death",
        "Preta state / post-mortem transition",
        "Journey toward Yama's domain",
        "Judgment according to karma",
        "Naraka / other destination",
        "Experience of karmic result",
        "Subsequent rebirth"
    )

    LazyColumn(contentPadding = PaddingValues(16.dp)) {
        item {
            Text(
                "After Death — Garuda Purāṇa Tradition",
                color = colors.primaryRed,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "The Garuda Purāṇa gives detailed descriptions of the post-mortem journey and Narakas. Note that specific details may vary across different Hindu traditions.",
                color = colors.textSecondary,
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(Modifier.height(24.dp))
        }

        itemsIndexed(journeySteps) { index, step ->
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(colors.primaryRed)
                    )
                    if (index < journeySteps.size - 1) {
                        Box(
                            modifier = Modifier
                                .width(2.dp)
                                .height(48.dp)
                                .background(colors.primaryRed.copy(alpha = 0.5f))
                        )
                    }
                }
                Spacer(Modifier.width(16.dp))
                Text(
                    step,
                    color = colors.textMain,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(top = -2.dp)
                )
            }
        }
    }
}

@Composable
fun SourcesTab(colors: ThemeColors) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                border = BorderStroke(1.dp, colors.borderLight),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Primary Scriptural Sources", color = colors.primaryRed, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.height(16.dp))

                    SourceItem("Śrīmad Bhāgavata Purāṇa", "5.26 — Explains 28 principal Narakas and their respective karmic punishments.", colors)
                    SourceItem("Viṣṇu Purāṇa", "Book II, Chapter VI — Provides its own enumeration and description of Narakas.", colors)
                    SourceItem("Garuda Purāṇa", "Preta Kalpa sections — Details the post-mortem journey and Narakas.", colors)
                    SourceItem("Agni Purāṇa", "Chapter 371 — Contains descriptions of Naraka and the roles of Yama and Citragupta.", colors)
                    SourceItem("Śiva Purāṇa", "Includes Naraka descriptions and its own classifications.", colors)
                    SourceItem("Skanda Purāṇa", "Contains multiple Naraka accounts; some passages explicitly give different numbers and lists.", colors)
                }
            }
        }
    }
}

@Composable
fun SourceItem(title: String, desc: String, colors: ThemeColors) {
    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text(title, color = colors.textMain, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(desc, color = colors.textSecondary, fontSize = 14.sp)
    }
}

@Composable
fun ConceptCard(title: String, icon: ImageVector, colors: ThemeColors, content: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        border = BorderStroke(1.dp, colors.borderLight)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(colors.cardTint),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = colors.primaryRed)
                }
                Spacer(Modifier.width(16.dp))
                Text(title, color = colors.primaryRed, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Spacer(Modifier.height(12.dp))
            Text(content, color = colors.textMain, lineHeight = 22.sp, fontSize = 14.sp)
        }
    }
}

@Composable
fun NarakaList(onItemClick: (NarakaEntry) -> Unit, colors: ThemeColors) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = colors.cardTint),
                border = BorderStroke(1.dp, colors.borderLight),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("28 Narakas", color = colors.primaryRed, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(
                            "According to Śrīmad Bhāgavata Purāṇa (5.26)",
                            color = colors.textMain,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }

        items(NarakData.allNarakas) { naraka ->
            NarakaItemCard(naraka, colors, onClick = { onItemClick(naraka) })
        }
    }
}

@Composable
fun NarakaItemCard(naraka: NarakaEntry, colors: ThemeColors, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .shadow(2.dp, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, colors.borderLight)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(colors.cardTint),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${naraka.id}",
                    color = colors.primaryRed,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = naraka.nameEn,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = colors.textMain
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.LocalFireDepartment,
                    contentDescription = null,
                    tint = if(naraka.severity >= 4) colors.fireOrange else Color.Gray.copy(alpha=0.3f),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = colors.textSecondary.copy(alpha = 0.5f))
            }
        }
    }
}

@Composable
fun NarakaDetailView(naraka: NarakaEntry, colors: ThemeColors) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.WarningAmber,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = colors.primaryRed
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = naraka.nameEn.uppercase(),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = colors.textMain,
            textAlign = TextAlign.Center
        )
        if (naraka.nameHi.isNotEmpty()) {
            Text(
                text = naraka.nameHi,
                style = MaterialTheme.typography.titleLarge,
                color = colors.primaryRed,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        SeverityMeter(naraka.severity, colors)
        Spacer(modifier = Modifier.height(24.dp))

        DetailedSectionCard(
            title = "KARMIC CAUSE",
            subtitle = "The Action (Paap)",
            icon = Icons.Default.Gavel,
            contentEn = naraka.sinEn,
            contentHi = naraka.sinHi,
            color = colors.textMain,
            colors = colors
        )

        Spacer(modifier = Modifier.height(16.dp))

        DetailedSectionCard(
            title = "THE CONSEQUENCE",
            subtitle = "The Reaction (Dand)",
            icon = Icons.Default.LocalFireDepartment,
            contentEn = naraka.punishmentEn,
            contentHi = naraka.punishmentHi,
            color = colors.primaryRed,
            colors = colors
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun SeverityMeter(level: Int, colors: ThemeColors) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("PUNISHMENT SEVERITY", fontSize = 10.sp, color = colors.textSecondary, fontWeight = FontWeight.Bold)
        Row(
            modifier = Modifier.padding(top = 4.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(5) { index ->
                Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = null,
                    tint = if (index < level) colors.fireOrange else colors.textSecondary.copy(alpha = 0.3f),
                    modifier = Modifier
                        .size(24.dp)
                        .padding(horizontal = 2.dp)
                )
            }
        }
    }
}

@Composable
fun DetailedSectionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    contentEn: String,
    contentHi: String,
    color: Color,
    colors: ThemeColors
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, colors.borderLight)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(color.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = color)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = color)
                    Text(subtitle, fontSize = 12.sp, color = colors.textSecondary)
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = colors.borderLight)

            Text(
                text = contentEn,
                style = MaterialTheme.typography.bodyLarge,
                color = colors.textMain,
                fontWeight = FontWeight.Medium,
                lineHeight = 22.sp
            )

            if(contentHi.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = contentHi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textSecondary,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

// ==========================================
// 3. DATA SOURCE (Śrīmad Bhāgavata Purāṇa 5.26)
// ==========================================

object NarakData {
    val allNarakas = listOf(
        NarakaEntry(
            1, "Tāmisra", "तामिस्र",
            "Stealing another's wealth, wife, or children.",
            "दूसरों का धन, पत्नी या बच्चों का अपहरण करना।",
            "Bound with heavy ropes and cast into pitch darkness. Subjected to severe beating until fainting.",
            "अंधकार में भारी रस्सियों से बांधकर पीटा जाता है।",
            4
        ),
        NarakaEntry(
            2, "Andhatāmisra", "अंधतामिस्र",
            "Deceiving a trusting person, especially regarding their spouse.",
            "भरोसा करने वाले को धोखा देना।",
            "Loses eyesight completely and suffers intense physical agony resembling a tree cut at its roots.",
            "दृष्टिहीन होकर तीव्र पीड़ा सहता है।",
            5
        ),
        NarakaEntry(
            3, "Raurava", "रौरव",
            "Caring only for one's own body and harming other living beings to feed oneself.",
            "स्वार्थ में दूसरों को कष्ट देकर अपना पोषण करना।",
            "Fierce beasts called 'Rurus' inflict torment corresponding to the pain the sinner caused others.",
            "रुरु नामक जीव पापी को भयंकर कष्ट देते हैं।",
            5
        ),
        NarakaEntry(
            4, "Mahāraurava", "महारौरव",
            "Extreme selfishness, strictly maintaining one's own body at the expense of others.",
            "अत्यधिक स्वार्थ, दूसरों की कीमत पर खुद को बचाना।",
            "Flesh-eating creatures known as Kravyādas continuously attack and tear the flesh.",
            "क्रव्याद नामक जीव शरीर का मांस नोचते हैं।",
            5
        ),
        NarakaEntry(
            5, "Kumbhīpāka", "कुम्भीपाक",
            "Killing innocent animals or birds and cooking them for one's own pleasure.",
            "निर्दोष जानवरों को मार कर पकाना।",
            "Boiled continuously in huge vessels of boiling oil for periods corresponding to the animal's hairs.",
            "उबलते हुए तेल के बड़े बर्तनों में पकाया जाता है।",
            5
        ),
        NarakaEntry(
            6, "Kālasūtra", "कालसूत्र",
            "Disrespecting parents, elders, or betraying spiritual duties.",
            "माता-पिता या गुरुओं का अनादर करना।",
            "Placed on scorching copper sheets heated by fire below and the blazing sun above.",
            "तपते तांबे की चादर पर रखा जाता है।",
            4
        ),
        NarakaEntry(
            7, "Asi-patravana", "असिपत्रवन",
            "Deviating from accepted religious duties and spreading false doctrines.",
            "धार्मिक कर्तव्यों से भटकना।",
            "Chased through a forest with leaves like sharp swords, resulting in continuous cuts.",
            "तलवार जैसे पत्तों वाले जंगल में दौड़ाया जाता है।",
            4
        ),
        NarakaEntry(
            8, "Sūkaramukha", "सूकरमुख",
            "Oppressive rulers or judges who punish the innocent unjustly.",
            "निर्दोषों को अन्यायपूर्ण सजा देने वाले शासक।",
            "Crushed continuously like sugarcane in a machine.",
            "गन्ने की तरह मशीन में कुचला जाता है।",
            4
        ),
        NarakaEntry(
            9, "Andhakūpa", "अंधकूप",
            "Maliciously harming defenseless creatures or insects.",
            "रक्षाहीन जीवों को नुकसान पहुंचाना।",
            "Thrown into a dark well filled with beasts, snakes, and biting insects.",
            "जानवरों और सांपों से भरे अंधेरे कुएं में फेंका जाता है।",
            3
        ),
        NarakaEntry(
            10, "Kṛmibhojana / Kṛmibhakṣa", "कृमिभोजन",
            "Eating food without sharing it with guests or offering it respectfully.",
            "अतिथियों के साथ भोजन साझा न करना।",
            "Thrown into a lake of filth where they are transformed into worms and eat each other.",
            "गंदगी की झील में कीड़ों द्वारा खाया जाता है।",
            2
        ),
        NarakaEntry(
            11, "Saṁdamaśa", "संदंश",
            "Stealing property or gold from those in need.",
            "जरूरतमंदों से संपत्ति या सोना चुराना।",
            "Skin and flesh are torn away repeatedly using red-hot iron tongs.",
            "लाल-गर्म लोहे के चिमटे से मांस नोचा जाता है।",
            4
        ),
        NarakaEntry(
            12, "Taptasūrmi", "तप्तसूर्मि",
            "Engaging in illicit intercourse.",
            "अवैध संबंधों में शामिल होना।",
            "Forced to embrace a red-hot iron statue shaped like a human.",
            "तपती हुई लोहे की मूर्ति को गले लगाने के लिए मजबूर।",
            4
        ),
        NarakaEntry(
            13, "Vajrakaṇṭaka-śālmalī", "वज्रकंटक-शाल्मली",
            "Engaging in unnatural or purely lustful acts.",
            "कामुकता और अनैतिक कार्य।",
            "Forced to embrace a silk-cotton tree with thorns as hard as thunderbolts.",
            "वज्र जैसे कांटों वाले पेड़ को गले लगाना।",
            4
        ),
        NarakaEntry(
            14, "Vaitaraṇī", "वैतरणी",
            "Abusing power or hoarding wealth without charity.",
            "शक्ति का दुरुपयोग या बिना दान धन जमा करना।",
            "Drowning in a terrifying river filled with blood, pus, and ferocious aquatic creatures.",
            "खून और मवाद से भरी खौफनाक नदी में डूबना।",
            5
        ),
        NarakaEntry(
            15, "Pūyoda", "पूयोद",
            "Living an impure life devoid of cleanliness or rules.",
            "अशुद्ध और नियमों के बिना जीवन जीना।",
            "Thrown into an ocean of pus, excrement, and bodily fluids, forced to consume it.",
            "मवाद और गंदगी के समुद्र में फेंक कर वही खिलाया जाता है।",
            2
        ),
        NarakaEntry(
            16, "Prāṇarodha", "प्राणरोध",
            "Hunting and killing animals purely for sport.",
            "खेल के लिए जानवरों का शिकार करना।",
            "Subjected to being the target, continuously pierced by arrows.",
            "तीरों से लगातार छेदा जाता है।",
            3
        ),
        NarakaEntry(
            17, "Viśasana", "विशसन",
            "Profiting from unnecessary slaughter or pretending to perform sacrifice.",
            "पाखंडी अनुष्ठानों में हत्या करना।",
            "Whipped continuously and cut into pieces.",
            "कोड़े मार कर टुकड़े-टुकड़े किया जाता है।",
            4
        ),
        NarakaEntry(
            18, "Lālābhakṣa", "लालाभक्ष",
            "Coercing others into unnatural acts out of extreme lust.",
            "अत्यधिक कामवासना में मजबूर करना।",
            "Forced to float in a river of semen and saliva, consuming the filth.",
            "वीर्य और लार की नदी में तैरने और पीने को मजबूर।",
            3
        ),
        NarakaEntry(
            19, "Sārameyādana", "सारमेयादन",
            "Massacring innocents or destroying communities.",
            "निर्दोषों का नरसंहार या विनाश करना।",
            "Attacked and torn apart by 720 ferocious dogs, the sons of Saramā.",
            "सरमा के ७२० खूंखार कुत्तों द्वारा नोचा जाना।",
            5
        ),
        NarakaEntry(
            20, "Avīci", "अवीचि",
            "Giving false witness, lying under oath, or deceiving in trade.",
            "झूठी गवाही या शपथ तोड़ना।",
            "Thrown continuously from a high mountain onto rocks where waves of stone shatter them.",
            "पहाड़ की चोटी से चट्टानों पर फेंका जाना।",
            4
        ),
        NarakaEntry(
            21, "Ayahpāna", "अयःपान",
            "Drinking intoxicants despite taking religious vows against it.",
            "मदिरापान करना (विशेषकर व्रत लेने के बाद)।",
            "Forced to drink molten iron which burns the internal organs.",
            "पिघला हुआ लोहा पीने के लिए मजबूर किया जाता है।",
            4
        ),
        NarakaEntry(
            22, "Kṣārakardama", "क्षारकर्दम",
            "Displaying arrogance and disrespecting those worthy of honor.",
            "सम्माननीय लोगों का अपमान और घमंड।",
            "Dragged upside down through alkaline, burning mud.",
            "क्षारीय और जलते कीचड़ में उल्टा घसीटा जाता है।",
            3
        ),
        NarakaEntry(
            23, "Rakṣogaṇa-bhojana", "रक्षोगण-भोजन",
            "Performing human sacrifice or engaging in cannibalism.",
            "मानव बलि या नरभक्षण।",
            "Surrounded by Rakshasas who slice and eat the sinner alive.",
            "राक्षसों द्वारा काटा और जिंदा खाया जाता है।",
            5
        ),
        NarakaEntry(
            24, "Śūlaprota", "शूलप्रोत",
            "Betraying a trusting person or causing treachery.",
            "भरोसा करने वाले को धोखा देना।",
            "Impaled on sharp tridents and pecked at by terrifying birds.",
            "तेज त्रिशूलों पर टांग कर पक्षियों द्वारा नोचा जाना।",
            4
        ),
        NarakaEntry(
            25, "Dandasūka", "दंदशूक",
            "Being cruel, oppressive, and inflicting suffering like a venomous snake.",
            "सांप की तरह दूसरों को दुख देना।",
            "Swallowed alive by massive serpents with multiple heads.",
            "विशाल सांपों द्वारा जिंदा निगल लिया जाना।",
            5
        ),
        NarakaEntry(
            26, "Avaṭa-nirodhana", "अवट-निरोधन",
            "Imprisoning living beings in dark confinement.",
            "जीवों को अंधेरे में कैद करना।",
            "Thrown into a deep, dark hole filled with poisonous smoke.",
            "जहरीले धुएं से भरे गहरे, अंधेरे गड्ढे में फेंकना।",
            3
        ),
        NarakaEntry(
            27, "Paryāvartana", "पर्यावर्तन",
            "Denying hospitality and angrily turning away guests.",
            "मेहमानों का आतिथ्य न करना।",
            "Eyes and flesh pecked mercilessly by crows and vultures.",
            "कौवों और गिद्धों द्वारा बेरहमी से आंखें और मांस नोचा जाना।",
            3
        ),
        NarakaEntry(
            28, "Sūcīmukha", "सूचीमुख",
            "Extreme miserliness, hoarding wealth without spending on basic needs.",
            "अत्यधिक कंजूसी, धन जमा करना।",
            "The body is pierced and stitched all over with giant thread-like needles.",
            "पूरे शरीर को विशाल सुइयों से छेदा और सिला जाता है।",
            3
        )
    )
}