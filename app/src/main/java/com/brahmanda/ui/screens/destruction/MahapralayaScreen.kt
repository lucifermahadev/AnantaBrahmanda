package com.brahmanda.ui.screens.destruction

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.brahmanda.R

// ====================================================================
// 1. THEME & COLORS
// ====================================================================

private object DestructionColors {
    val WhiteBackground = Color(0xFFFFFFFF)
    val OffWhite = Color(0xFFFAFAFA)
    val DeepRed = Color(0xFFB71C1C)         // Rudra / Fire
    val EmberOrange = Color(0xFFE65100)     // Samvartaka Suns
    val AshGrey = Color(0xFF616161)         // Bhasma
    val OceanBlue = Color(0xFF0D47A1)       // Ekarnava Ocean
    val CosmicBlack = Color(0xFF121212)     // Black Hole / Void
    val TextDark = Color(0xFF212121)
    val TextLight = Color(0xFF757575)
    val GoldTruth = Color(0xFFF9A825)
}

// ====================================================================
// 2. DATA MODELS
// ====================================================================

data class DestructionInfo(
    val titleEn: String, val titleHi: String,
    val descEn: String, val descHi: String,
    val icon: ImageVector,
    val accentColor: Color
)

data class PralayaType(
    val typeEn: String, val typeHi: String,
    val timing: String,
    val mechanism: String,
    val descriptionEn: String, val descriptionHi: String
)

data class ScientificParallel(
    val concept: String,
    val physicsTerm: String,
    val explanationEn: String,
    val explanationHi: String
)

// ====================================================================
// 3. ENCYCLOPEDIC DATA REPOSITORY
// ====================================================================

// --- A. Core Concept ---
private val coreConcept = DestructionInfo(
    "Meaning of Mahapralaya", "महाप्रलय का अर्थ",
    "Pralaya comes from 'Pra' (Complete) and 'Laya' (Dissolution). It is not permanent destruction but a rhythmic pause (Cosmic Sleep) in the eternal cycle of existence, where the manifest universe merges back into the unmanifest Prakriti.",
    "प्रलय शब्द 'प्र' (पूर्ण) और 'लय' (विलीन) से बना है। यह स्थायी विनाश नहीं है, बल्कि अस्तित्व के अनंत चक्र में एक लयबद्ध विराम (ब्रह्मांडीय निद्रा) है, जहाँ व्यक्त ब्रह्मांड वापस अव्यक्त प्रकृति में समा जाता है।",
    Icons.Default.Dangerous,
    DestructionColors.DeepRed
)

// --- B. The 4 Types of Destruction ---
private val pralayaTypes = listOf(
    PralayaType(
        "Nitya Pralaya", "नित्य प्रलय (निरंतर)",
        "Every Micro-Second", "Atomic Flux & Death",
        "Continuous destruction happening at every moment. Cells die, thoughts dissolve, and atoms flux continuously. Creation and destruction are simultaneous in the 'Now'. Every night when we sleep, we enter a micro-pralaya.",
        "यह हर पल होने वाला निरंतर विनाश है। कोशिकाएं मरती हैं, विचार विलीन होते हैं और परमाणु लगातार बदलते हैं। यह सिद्ध करता है कि 'सृष्टि' और 'विनाश' वर्तमान में एक साथ हो रहे हैं। हर रात हमारी नींद एक सूक्ष्म-प्रलय है।"
    ),
    PralayaType(
        "Naimittika Pralaya", "नैमित्तिक प्रलय",
        "End of Brahma's Day", "Fire & Flood (Kalpagni)",
        "Occurs every 4.32 Billion years (One Kalpa). The three planetary systems (Bhuh, Bhuvah, Svah) are burnt to ashes by the 7 Samvartaka Suns, followed by torrential rains forming the Cosmic Ocean (Ekarnava). Lord Brahma sleeps, and life remains dormant.",
        "हर 4.32 अरब वर्षों (एक कल्प) में होता है। 7 संवर्तक सूर्यों द्वारा तीनों लोक जलकर राख हो जाते हैं, जिसके बाद मूसलाधार बारिश से ब्रह्मांडीय सागर (एकार्णव) बनता है। ब्रह्मा सो जाते हैं, और जीवन सुप्त रहता है।"
    ),
    PralayaType(
        "Prakritika Pralaya", "प्राकृत प्रलय (महाप्रलय)",
        "End of Brahma's Life", "Elemental Involution",
        "After 100 Cosmic Years (311.04 Trillion human years), Lord Brahma’s lifespan ends, and he merges back into Maha-Vishnu. The universe dissolves in reverse order (Involution): Earth dissolves into Water, Water is absorbed by Fire, Fire merges into Air, Air into Space. Space dissolves into Ego (Ahamkara), Ego into Cosmic Intelligence (Mahat), and Mahat back into Unmanifest Nature (Mula Prakriti). Finally, all rests in the supreme consciousness of Vishnu until the next cycle.",
        "100 दिव्य वर्षों (311.04 खरब मानव वर्ष) के बाद, ब्रह्मा जी का जीवनकाल समाप्त हो जाता है और वे महा-विष्णु में विलीन हो जाते हैं। ब्रह्मांड उल्टे क्रम में घुल जाता है: पृथ्वी जल में, जल अग्नि में, अग्नि वायु में, वायु आकाश में विलीन हो जाती है। आकाश अहंकार में, अहंकार महत में और महत अव्यक्त प्रकृति (मूल प्रकृति) में समा जाता है। अंततः अगले चक्र तक सब कुछ भगवान विष्णु में विश्राम करता है।"
    ),
    PralayaType(
        "Atyantika Pralaya", "आत्यन्तिक प्रलय (मोक्ष)",
        "Moment of Realization", "Spiritual Liberation",
        "The ultimate and permanent destruction of the 'False Ego' (Ahamkara) and ignorance (Avidya). When an individual soul realizes its true divine nature, the material universe ceases to exist as a bondage for that soul. They attain Moksha.",
        "'मिथ्या अहंकार' और अज्ञान (अविद्या) का अंतिम और स्थायी विनाश। जब कोई आत्मा अपने सच्चे दिव्य स्वभाव को जान लेती है, तो भौतिक संसार का बंधन हमेशा के लिए समाप्त हो जाता है और वे मोक्ष प्राप्त करते हैं।"
    )
)

// --- C. SHIVA & DEITIES ROLE ---
private val deitiesRole = listOf(
    DestructionInfo(
        "Shiva: The Transformer", "शिव: महाकाल",
        "Lord Shiva is the 'Laya-Karaka' (Agent of Dissolution). He destroys out of sheer compassion to grant rest to tired, entangled souls trapped in the material web. He smears 'Bhasma' (Ash) on his body to signify that all material forms eventually reduce to ash.",
        "भगवान शिव 'लय-कारक' हैं। वे भौतिक जाल में फंसी थकी हुई आत्माओं को विश्राम देने के लिए करुणावश विनाश करते हैं। वे अपने शरीर पर 'भस्म' लगाते हैं, जो यह दर्शाता है कि अंततः सभी भौतिक रूप राख में बदल जाते हैं।",
        Icons.Default.Person, DestructionColors.AshGrey
    ),
    DestructionInfo(
        "The Third Eye (Kalagni)", "तीसरा नेत्र (कालाग्नि)",
        "When universal destruction begins, Shiva opens His Third Eye, unleashing 'Kalagni' (The Fire of Time). This cosmic fire instantaneously vaporizes the oceans, shatters planets, and burns the entire material manifestation into subatomic ash.",
        "जब विनाश शुरू होता है, तो शिव अपना तीसरा नेत्र खोलते हैं, जिससे 'कालाग्नि' (समय की अग्नि) निकलती है। यह लौकिक अग्नि महासागरों को वाष्पित कर देती है, ग्रहों को चकनाचूर कर देती है और पूरे संसार को जलाकर राख कर देती है।",
        Icons.Default.Visibility, DestructionColors.EmberOrange
    ),
    DestructionInfo(
        "Rudra Tandava", "रुद्र तांडव",
        "Shiva performs the terrifying 'Mahatandava' (Dance of Destruction). The furious rhythm of his feet shatters the gravitational and atomic bonds of galaxies, collapsing stars and pulling kinetic energy back into the static void.",
        "शिव भयानक 'महातांडव' करते हैं। उनके पैरों की उग्र लय आकाशगंगाओं के गुरुत्वाकर्षण और परमाणु बंधनों को तोड़ देती है, तारों को नष्ट कर देती है और ऊर्जा को वापस शून्य में खींच लेती है।",
        Icons.Default.Cyclone, DestructionColors.DeepRed
    ),
    DestructionInfo(
        "Maha-Vishnu: The Ultimate Void", "महा-विष्णु: परम आश्रय",
        "At the absolute end (Prakritika Pralaya), Maha-Vishnu inhales. Countless universes, which were exhaled from His pores during creation, are sucked back into His colossal cosmic body, returning the cosmos to a state of singularity.",
        "पूर्ण अंत (प्राकृत प्रलय) में, महा-विष्णु श्वास अंदर लेते हैं। अनगिनत ब्रह्मांड, जो सृष्टि के दौरान उनके रोमछिद्रों से बाहर निकले थे, वापस उनके लौकिक शरीर में खिंच जाते हैं, जिससे ब्रह्मांड वापस विलक्षणता (Singularity) की स्थिति में आ जाता है।",
        Icons.Default.AllInclusive, DestructionColors.CosmicBlack
    )
)

// --- D. SCIENTIFIC PARALLELS (SPACE & ASTRONOMY) ---
private val scienceList = listOf(
    ScientificParallel(
        "Supernova Explosion", "सुपरनोवा (तारे का विस्फोट)",
        "The explosive death of a massive star. It releases immense energy and scatters heavy elements back into the universe to form new planets and life, perfectly mirroring the cycle of Srishti (Creation) arising from Pralaya (Destruction).",
        "एक विशाल तारे की विस्फोटक मृत्यु। यह अपार ऊर्जा छोड़ता है और नए ग्रहों और जीवन को बनाने के लिए ब्रह्मांड में भारी तत्वों को वापस बिखेरता है, जो प्रलय से सृष्टि के चक्र को पूरी तरह से दर्शाता है।"
    ),
    ScientificParallel(
        "Black Hole & Singularity", "ब्लैक होल और विलक्षणता",
        "When a massive star completely collapses under its own gravity, it forms a Black Hole. At its core lies the 'Singularity'—a point of infinite density where all laws of physics, space, and time break down. This is the exact scientific equivalent of absolute 'Laya' (dissolution into the unmanifest).",
        "जब एक विशाल तारा अपने ही गुरुत्वाकर्षण के कारण पूरी तरह से ढह जाता है, तो वह ब्लैक होल बनाता है। इसके केंद्र में 'विलक्षणता' (Singularity) होती है - अनंत घनत्व का एक बिंदु जहाँ भौतिकी, समय और अंतरिक्ष के सभी नियम टूट जाते हैं। यह 'लय' (अव्यक्त में विलीन होना) का सटीक वैज्ञानिक रूप है।"
    ),
    ScientificParallel(
        "Neutron Star", "न्यूट्रॉन तारा",
        "After a star explodes, its core can collapse into a Neutron Star. It is so dense that a single sugar-cube-sized piece weighs billions of tons. It represents the extreme concentration and crushing of physical matter before ultimate annihilation.",
        "तारे के विस्फोट के बाद, उसका कोर न्यूट्रॉन तारे में बदल सकता है। यह इतना सघन होता है कि चीनी के टुकड़े के बराबर आकार का वजन अरबों टन होता है। यह अंतिम विनाश से पहले भौतिक पदार्थ के अत्यधिक संकुचन का प्रतिनिधित्व करता है।"
    ),
    ScientificParallel(
        "Samvartaka Suns & Red Giants", "संवर्तक सूर्य / लाल दानव तारा",
        "Hindu texts state that 7 blazing suns will burn the Earth. Scientifically, our Sun will eventually expand into a 'Red Giant', becoming massively huge and hot enough to literally engulf and vaporize Mercury, Venus, and Earth.",
        "शास्त्रों में कहा गया है कि 7 तपते सूर्य पृथ्वी को जला देंगे। वैज्ञानिक रूप से, हमारा सूर्य अंततः एक 'लाल दानव' (Red Giant) में विस्तारित होगा, जो इतना विशाल और गर्म हो जाएगा कि वह बुध, शुक्र और पृथ्वी को निगल कर वाष्पित कर देगा।"
    ),
    ScientificParallel(
        "The Big Crunch", "महा-संकुचन (Big Crunch)",
        "A cosmological theory for the end of the universe where the expansion of space reverses. Gravity pulls all galaxies, stars, and planets back into a single, infinitely dense point. This perfectly mirrors the 'Prakritika Pralaya' where the universe shrinks back into Maha-Vishnu.",
        "ब्रह्मांड के अंत के लिए एक ब्रह्माण्ड संबंधी सिद्धांत जहां अंतरिक्ष का विस्तार उल्टा हो जाता है। गुरुत्वाकर्षण सभी आकाशगंगाओं, तारों और ग्रहों को वापस एक ही अनंत सघन बिंदु में खींच लेता है। यह 'प्राकृत प्रलय' को पूरी तरह से दर्शाता है जहां ब्रह्मांड वापस महा-विष्णु में सिकुड़ जाता है।"
    ),
    ScientificParallel(
        "Entropy & Heat Death", "एन्ट्रॉपी / ऊष्मा मृत्यु",
        "The Second Law of Thermodynamics states that the universe is moving toward maximum chaos (Entropy). Eventually, all stars will burn out, energy will evenly disperse, and the universe will become a dark, cold, motionless void—parallel to the Cosmic Sleep of Brahma.",
        "थर्मोडायनामिक्स का दूसरा नियम कहता है कि ब्रह्मांड अधिकतम अराजकता (एन्ट्रॉपी) की ओर बढ़ रहा है। अंततः, सभी तारे बुझ जाएंगे, ऊर्जा समान रूप से फैल जाएगी, और ब्रह्मांड एक अंधेरा, ठंडा, गतिहीन शून्य बन जाएगा—जो ब्रह्मा की ब्रह्मांडीय निद्रा (Cosmic Sleep) के समान है।"
    )
)

// ====================================================================
// 4. MAIN SCREEN COMPOSABLE
// ====================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MahapralayaScreen(onBackPress: () -> Unit = {}) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Concept", "Types", "Shiva & Vishnu", "Space Science")

    Scaffold(
        containerColor = DestructionColors.WhiteBackground,
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                "Mahapralaya",
                                fontWeight = FontWeight.Bold,
                                color = DestructionColors.DeepRed,
                                letterSpacing = 1.sp
                            )
                            Text(
                                "The Great Cosmic Dissolution",
                                style = MaterialTheme.typography.labelSmall,
                                color = DestructionColors.TextLight
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackPress) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = DestructionColors.TextDark)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = DestructionColors.WhiteBackground)
                )

                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = DestructionColors.WhiteBackground,
                    edgePadding = 16.dp,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            color = DestructionColors.DeepRed
                        )
                    }
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = {
                                Text(
                                    title,
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                                    color = if (selectedTab == index) DestructionColors.DeepRed else DestructionColors.TextLight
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
                        item { HeroCard() }
                        item { InfoCard(coreConcept) }
                        item { CycleDiagram() }
                    }
                    1 -> { // Types
                        items(pralayaTypes) { TypeCard(it) }
                    }
                    2 -> { // Deities
                        item { ShivaIntroCard() }
                        items(deitiesRole) { InfoCard(it) }
                    }
                    3 -> { // Science
                        item { ScienceTable(scienceList) }
                        item { RebirthNote() }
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
fun HeroCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DestructionColors.DeepRed),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Default.AllInclusive, null, tint = Color.White, modifier = Modifier.size(48.dp))
            Spacer(Modifier.height(16.dp))
            Text("Pra + Laya", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text("The Absolute Reabsorption of the Cosmos", color = Color.White.copy(0.8f))
        }
    }
}

@Composable
fun ShivaIntroCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        colors = CardDefaults.cardColors(containerColor = DestructionColors.CosmicBlack),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.LocalFireDepartment, null, tint = DestructionColors.EmberOrange, modifier = Modifier.size(32.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text("Har Har Mahadev", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("The Supreme Lords of Dissolution", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun InfoCard(info: DestructionInfo) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = DestructionColors.OffWhite),
        border = BorderStroke(1.dp, Color.LightGray.copy(0.5f)),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = info.accentColor.copy(alpha = 0.1f),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(info.icon, null, tint = info.accentColor, modifier = Modifier.size(24.dp))
                    }
                }
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(info.titleHi, fontWeight = FontWeight.Bold, color = DestructionColors.TextDark, fontSize = 16.sp)
                    Text(info.titleEn, color = DestructionColors.TextLight, fontSize = 12.sp)
                }
                Icon(
                    if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    null, tint = DestructionColors.TextLight
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(info.descHi, style = MaterialTheme.typography.bodyMedium, color = DestructionColors.TextDark, lineHeight = 24.sp)

            if(expanded) {
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = Color.LightGray.copy(0.5f))
                Spacer(Modifier.height(12.dp))
                Text(info.descEn, style = MaterialTheme.typography.bodySmall, color = DestructionColors.TextLight, lineHeight = 20.sp)
            } else {
                Text("Tap for English", fontSize = 11.sp, color = info.accentColor, modifier = Modifier.padding(top = 12.dp))
            }
        }
    }
}

@Composable
fun TypeCard(type: PralayaType) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = DestructionColors.OffWhite),
        border = BorderStroke(1.dp, Color.LightGray.copy(0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(type.typeEn, color = DestructionColors.DeepRed, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(type.typeHi, color = DestructionColors.TextDark, style = MaterialTheme.typography.titleMedium)
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(color = DestructionColors.DeepRed.copy(0.1f), shape = RoundedCornerShape(4.dp)) {
                    Text(type.mechanism, color = DestructionColors.DeepRed, fontSize = 10.sp, modifier = Modifier.padding(6.dp, 4.dp))
                }
                Surface(color = DestructionColors.TextLight.copy(0.1f), shape = RoundedCornerShape(4.dp)) {
                    Text(type.timing, color = DestructionColors.TextDark, fontSize = 10.sp, modifier = Modifier.padding(6.dp, 4.dp))
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(type.descriptionHi, color = DestructionColors.TextDark, fontSize = 14.sp, lineHeight = 22.sp)

            if(expanded) {
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = Color.LightGray.copy(0.5f))
                Spacer(Modifier.height(12.dp))
                Text(type.descriptionEn, color = DestructionColors.TextLight, fontSize = 13.sp, lineHeight = 20.sp)
            } else {
                Text("Tap for English", fontSize = 10.sp, color = DestructionColors.DeepRed, modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}

@Composable
fun ScienceTable(items: List<ScientificParallel>) {
    Card(
        colors = CardDefaults.cardColors(containerColor = DestructionColors.OffWhite),
        border = BorderStroke(1.dp, Color.LightGray)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Science, null, tint = DestructionColors.OceanBlue)
                Spacer(Modifier.width(8.dp))
                Text("Space Science & Astronomy", color = DestructionColors.OceanBlue, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
            Spacer(Modifier.height(16.dp))
            items.forEachIndexed { index, it ->
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text(it.concept, color = DestructionColors.TextDark, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Surface(color = DestructionColors.OceanBlue.copy(alpha = 0.1f), shape = RoundedCornerShape(4.dp)) {
                            Text(it.physicsTerm, color = DestructionColors.OceanBlue, fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.padding(6.dp, 2.dp))
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(it.explanationHi, color = DestructionColors.TextDark, fontSize = 13.sp, lineHeight = 20.sp)
                    Spacer(Modifier.height(4.dp))
                    Text(it.explanationEn, color = DestructionColors.TextLight, fontSize = 12.sp, lineHeight = 18.sp)
                }
                if (index < items.size - 1) {
                    HorizontalDivider(color = Color.LightGray.copy(0.5f), modifier = Modifier.padding(vertical = 12.dp))
                }
            }
        }
    }
}

@Composable
fun CycleDiagram() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
        colors = CardDefaults.cardColors(containerColor = DestructionColors.OffWhite),
        border = BorderStroke(1.dp, Color.LightGray.copy(0.5f))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CycleStep("Srishti", "Creation", DestructionColors.OceanBlue)
            Icon(Icons.Default.ArrowForward, null, tint = DestructionColors.TextLight, modifier = Modifier.size(16.dp))
            CycleStep("Sthiti", "Preserve", DestructionColors.GoldTruth)
            Icon(Icons.Default.ArrowForward, null, tint = DestructionColors.TextLight, modifier = Modifier.size(16.dp))
            CycleStep("Pralaya", "Destroy", DestructionColors.DeepRed)
        }
    }
}

@Composable
fun CycleStep(hi: String, en: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(hi, color = color, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(en, color = DestructionColors.TextLight, fontSize = 10.sp)
    }
}

@Composable
fun RebirthNote() {
    Card(
        colors = CardDefaults.cardColors(containerColor = DestructionColors.GoldTruth.copy(0.1f)),
        border = BorderStroke(1.dp, DestructionColors.GoldTruth)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, null, tint = DestructionColors.GoldTruth)
                Spacer(Modifier.width(8.dp))
                Text("Core Philosophy", color = DestructionColors.GoldTruth, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(8.dp))
            Text(
                "Nothing is truly destroyed in the cosmos. Energy and matter merely transform. Mahapralaya is simply the restful pause between two cosmic breaths of the Supreme Lord.",
                color = DestructionColors.TextDark,
                fontSize = 13.sp,
                lineHeight = 20.sp
            )
        }
    }
}