package com.brahmanda.ui.screens.hell

import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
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

// Light/Red Hell Theme Colors
val PaperWhite = Color(0xFFFAFAFA)      // Main Background
val SurfaceWhite = Color(0xFFFFFFFF)    // Card Background
val BloodRed = Color(0xFFB71C1C)        // Primary Accent
val DarkText = Color(0xFF212121)        // Primary Text
val GreyText = Color(0xFF757575)        // Secondary Text
val FireOrange = Color(0xFFFF5722)      // Severity/Icons
val BorderRed = Color(0xFFFFEBEE)       // Light borders

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NarakScreen() {
    // Navigation State
    var selectedNaraka by remember { mutableStateOf<NarakaEntry?>(null) }

    // Handle Hardware Back Button
    BackHandler(enabled = selectedNaraka != null) {
        selectedNaraka = null
    }

    Scaffold(
        containerColor = PaperWhite,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "The 28 Narakas",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = BloodRed
                        )
                        Text(
                            text = "Garuda Purana • Judgement",
                            style = MaterialTheme.typography.bodySmall,
                            color = GreyText
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { if (selectedNaraka != null) selectedNaraka = null }) {
                        Icon(
                            imageVector = if (selectedNaraka != null) Icons.Default.ArrowBack else Icons.Default.Gavel,
                            contentDescription = "Back",
                            tint = BloodRed
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SurfaceWhite,
                    titleContentColor = BloodRed
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(PaperWhite)
        ) {
            AnimatedContent(
                targetState = selectedNaraka,
                label = "HellTransition",
                transitionSpec = {
                    fadeIn() + slideInHorizontally { it } togetherWith fadeOut() + slideOutHorizontally { -it }
                }
            ) { naraka ->
                if (naraka == null) {
                    NarakaList(onItemClick = { selectedNaraka = it })
                } else {
                    NarakaDetailView(naraka)
                }
            }
        }
    }
}

@Composable
fun NarakaList(onItemClick: (NarakaEntry) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // --- INTRO CARD ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF2F2)), // Very light red
                border = BorderStroke(1.dp, Color(0xFFEF9A9A)),
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(BloodRed),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Balance, null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("The Cosmic Court", color = BloodRed, fontWeight = FontWeight.Bold)
                        Text(
                            "Karmic Retribution overseen by Yama & Chitragupta.",
                            color = DarkText,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }

        items(NarakData.allNarakas) { naraka ->
            NarakaItemCard(naraka, onClick = { onItemClick(naraka) })
        }
    }
}

@Composable
fun NarakaItemCard(naraka: NarakaEntry, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .shadow(4.dp, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, BorderRed)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // ID Badge
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFFEBEE)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${naraka.id}",
                    color = BloodRed,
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
                    color = DarkText
                )
                Text(
                    text = naraka.nameHi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = BloodRed
                )
            }

            // Severity Flame
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.LocalFireDepartment,
                    contentDescription = null,
                    tint = if(naraka.severity >= 4) FireOrange else Color.Gray.copy(alpha=0.3f),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
            }
        }
    }
}

@Composable
fun NarakaDetailView(naraka: NarakaEntry) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- HEADER ---
        Icon(
            imageVector = Icons.Default.WarningAmber,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = BloodRed
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = naraka.nameEn.uppercase(),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = DarkText,
            textAlign = TextAlign.Center
        )
        Text(
            text = naraka.nameHi,
            style = MaterialTheme.typography.titleLarge,
            color = BloodRed,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Severity Meter
        SeverityMeter(naraka.severity)

        Spacer(modifier = Modifier.height(24.dp))

        // --- THE VERDICT CARDS ---

        // 1. THE SIN
        DetailedSectionCard(
            title = "THE SIN (PAAP)",
            subtitle = "The Cause / कारण",
            icon = Icons.Default.Gavel,
            contentEn = naraka.sinEn,
            contentHi = naraka.sinHi,
            color = DarkText
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 2. THE PUNISHMENT
        DetailedSectionCard(
            title = "THE PENALTY (DAND)",
            subtitle = "The Effect / परिणाम",
            icon = Icons.Default.LocalFireDepartment,
            contentEn = naraka.punishmentEn,
            contentHi = naraka.punishmentHi,
            color = BloodRed
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun SeverityMeter(level: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("TORTURE SEVERITY", fontSize = 10.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
        Row(
            modifier = Modifier.padding(top = 4.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(5) { index ->
                Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = null,
                    tint = if (index < level) FireOrange else Color.LightGray.copy(alpha = 0.4f),
                    modifier = Modifier.size(24.dp).padding(horizontal = 2.dp)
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
    color: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth().shadow(6.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp)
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
                    Text(subtitle, fontSize = 12.sp, color = Color.Gray)
                }
            }

            Divider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFFEEEEEE))

            Text(
                text = contentEn,
                style = MaterialTheme.typography.bodyLarge,
                color = DarkText,
                fontWeight = FontWeight.Medium,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = contentHi,
                style = MaterialTheme.typography.bodyMedium,
                color = GreyText,
                lineHeight = 20.sp
            )
        }
    }
}

// ==========================================
// 3. DATA SOURCE
// ==========================================

object NarakData {
    val allNarakas = listOf(
        NarakaEntry(
            id = 1,
            nameEn = "Tāmisra (Darkness)",
            nameHi = "तामिस्र",
            sinEn = "1. Stealing another's wealth or jewels.\n2. Kidnapping children or women.\n3. Committing fraud and corruption.\n4. Taking away someone's livelihood.\n5. Greedily acquiring what is not yours.",
            sinHi = "१. दूसरों का धन या रत्न चोरी करना।\n२. बच्चों या महिलाओं का अपहरण करना।\n३. धोखाधड़ी और भ्रष्टाचार करना।\n४. किसी की आजीविका छीन लेना।\n५. लालच में वह हड़पना जो आपका नहीं है।",
            punishmentEn = "1. The soul falls into total pitch darkness.\n2. Bound with heavy ropes by Yamadutas.\n3. Beaten continuously until it faints.\n4. Denied any food or water.\n5. Represents the utter loss of freedom.",
            punishmentHi = "१. आत्मा घोर अंधकार में गिर जाती है।\n२. यमदूतों द्वारा भारी रस्सियों से बांधा जाता है।\n३. बेहोश होने तक लगातार पीटा जाता है।\n४. भोजन या पानी नहीं दिया जाता।\n५. यह स्वतंत्रता के पूर्ण विनाश का प्रतीक है।",
            severity = 3
        ),
        NarakaEntry(
            id = 2,
            nameEn = "Andhatāmisra",
            nameHi = "अंधतामिस्र",
            sinEn = "1. Deceiving a trusting spouse.\n2. Abandoning helpless parents.\n3. Betraying intimate trust.\n4. Enjoying another's wife/husband.\n5. Leaving dependents to starve.",
            sinHi = "१. विश्वास करने वाले जीवनसाथी को धोखा देना।\n२. बेसहारा माता-पिता को छोड़ देना।\n३. घनिष्ठ विश्वास का घात करना।\n४. पराई स्त्री/पुरुष का भोग करना।\n५. आश्रितों को भूखा मरने के लिए छोड़ना।",
            punishmentEn = "1. The soul loses its eyesight completely.\n2. Suffers intense physical agony.\n3. Falls into a deep, unseen pit.\n4. Suffers like a tree cut at the roots.\n5. Symbolizes total ignorance and betrayal.",
            punishmentHi = "१. आत्मा अपनी आंखों की रोशनी पूरी तरह खो देती है।\n२. तीव्र शारीरिक पीड़ा सहती है।\n३. एक गहरे, अनदेखे गड्ढे में गिरती है।\n४. जड़ से काटे गए पेड़ की तरह तड़पती है।\n५. यह पूर्ण अज्ञान और विश्वासघात का प्रतीक है।",
            severity = 4
        ),
        NarakaEntry(
            id = 3,
            nameEn = "Raurava (Fearful)",
            nameHi = "रौरव",
            sinEn = "1. Caring only for one's own body.\n2. Harming others to feed oneself.\n3. Extreme selfishness and sadism.\n4. Treating others as objects.\n5. Increasing body fat while others starve.",
            sinHi = "१. केवल अपने शरीर और स्वार्थ की चिंता करना।\n२. अपना पेट भरने के लिए दूसरों को चोट पहुँचाना।\n३. अत्यधिक स्वार्थ और क्रूरता।\n४. दूसरों को वस्तु समझना।\n५. दूसरों के भूखे रहने पर भी अपना शरीर बढ़ाना।",
            punishmentEn = "1. Fierce beasts called 'Rurus' appear.\n2. They look like savage serpents.\n3. They bite and torment the sinner.\n4. The pain inflicted returns tenfold.\n5. There is no escape from their jaws.",
            punishmentHi = "१. 'रुरु' नामक भयंकर जीव प्रकट होते हैं।\n२. वे जंगली सांपों की तरह दिखते हैं।\n३. वे पापी को काटते और सताते हैं।\n४. दिया गया दर्द दस गुना होकर लौटता है।\n५. उनके जबड़ों से बचने का कोई रास्ता नहीं है।",
            severity = 5
        ),
        NarakaEntry(
            id = 4,
            nameEn = "Mahāraurava",
            nameHi = "महारौरव",
            sinEn = "1. Destroying others' property maliciously.\n2. Ruining someone's livelihood.\n3. Preventing others from success.\n4. Cruelty towards the helpless.\n5. Burning down homes or farms.",
            sinHi = "१. द्वेषपूर्ण तरीके से दूसरों की संपत्ति नष्ट करना।\n२. किसी की आजीविका बर्बाद करना।\n३. दूसरों को सफल होने से रोकना।\n४. असहायों के प्रति क्रूरता दिखाना।\n५. घर या खेत जला देना।",
            punishmentEn = "1. Flesh-eating demons (Kravyadas) attack.\n2. They tear the flesh from the body.\n3. The sinner is eaten alive repeatedly.\n4. Intense heat burns the wounds.\n5. The suffering is endless and severe.",
            punishmentHi = "१. मांस खाने वाले राक्षस (क्रव्यद) हमला करते हैं।\n२. वे शरीर से मांस नोच लेते हैं।\n३. पापी को बार-बार जिंदा खाया जाता है।\n४. तेज गर्मी घावों को जलाती है।\n५. पीड़ा अनंत और गंभीर होती है।",
            severity = 5
        ),
        NarakaEntry(
            id = 5,
            nameEn = "Kumbhīpāka",
            nameHi = "कुम्भीपाक",
            sinEn = "1. Killing innocent animals for pleasure.\n2. Cooking birds or beasts alive.\n3. Hunting for sport rather than need.\n4. Brutal slaughter of livestock.\n5. Eating meat obtained by torture.",
            sinHi = "१. मजे के लिए निर्दोष जानवरों को मारना।\n२. पक्षियों या जानवरों को जिंदा पकाना।\n३. जरूरत के बजाय खेल के लिए शिकार करना।\n४. पशुओं की निर्मम हत्या करना।\n५. यातना देकर प्राप्त मांस खाना।",
            punishmentEn = "1. Thrown into large vessels of oil.\n2. The oil is boiled continuously.\n3. Fried like food in a pan.\n4. Duration equals hairs on the killed beast.\n5. Skin burns and peels off repeatedly.",
            punishmentHi = "१. तेल के बड़े बर्तनों में फेंका जाता है।\n२. तेल को लगातार उबाला जाता है।\n३. कड़ाही में भोजन की तरह तला जाता है।\n४. अवधि मारे गए जानवर के बालों के बराबर होती है।\n५. त्वचा जलती है और बार-बार छिलती है।",
            severity = 5
        ),
        NarakaEntry(
            id = 6,
            nameEn = "Kālasūtra",
            nameHi = "कालसूत्र",
            sinEn = "1. Disrespecting parents and elders.\n2. Betraying the principles of Dharma.\n3. Misusing religious positions for gain.\n4. Insulting spiritual teachers.\n5. Neglecting duties towards family.",
            sinHi = "१. माता-पिता और बुजुर्गों का अपमान करना।\n२. धर्म के सिद्धांतों के साथ विश्वासघात करना।\n३. लाभ के लिए धार्मिक पदों का दुरुपयोग करना।\n४. आध्यात्मिक गुरुओं का अपमान करना।\n५. परिवार के प्रति कर्तव्यों की उपेक्षा करना।",
            punishmentEn = "1. Made to run on burning copper sheets.\n2. The sun burns scorchingly from above.\n3. Fire burns from below the feet.\n4. There is no shade or rest.\n5. The body dries up from heat.",
            punishmentHi = "१. जलते हुए तांबे की चादरों पर दौड़ाया जाता है।\n२. ऊपर से सूरज झुलसाने वाली गर्मी देता है।\n३. पैरों के नीचे से आग जलती है।\n४. कोई छाया या आराम नहीं मिलता।\n५. गर्मी से शरीर सूख जाता है।",
            severity = 3
        ),
        NarakaEntry(
            id = 7,
            nameEn = "Asipatravana",
            nameHi = "असिपत्रवन",
            sinEn = "1. Giving false witness in court.\n2. Deviating from the path of Vedas.\n3. Committing injustice as a judge.\n4. Spreading false doctrines.\n5. Betraying a sacred oath.",
            sinHi = "१. अदालत में झूठी गवाही देना।\n२. वेदों के मार्ग से भटकना।\n३. न्यायाधीश के रूप में अन्याय करना।\n४. झूठे सिद्धांतों का प्रचार करना।\n५. पवित्र शपथ का उल्लंघन करना।",
            punishmentEn = "1. Chased through a sharp forest.\n2. Leaves are like sharp swords.\n3. Body is cut with every step.\n4. Dogs chase and bite the sinner.\n5. Wounds bleed continuously.",
            punishmentHi = "१. एक नुकीले जंगल में दौड़ाया जाता है।\n२. पत्ते तेज तलवारों की तरह होते हैं।\n३. हर कदम पर शरीर कटता है।\n४. कुत्ते पापी का पीछा करते और काटते हैं।\n५. घावों से लगातार खून बहता है।",
            severity = 4
        ),
        NarakaEntry(
            id = 8,
            nameEn = "Sūkaramukha",
            nameHi = "सूकरमुख",
            sinEn = "1. Rulers who oppress their subjects.\n2. Punishing the innocent unjustly.\n3. Abusing administrative power.\n4. Ignoring the pleas of the poor.\n5. Ruling by fear and terror.",
            sinHi = "१. शासक जो अपनी प्रजा पर अत्याचार करते हैं।\n२. निर्दोषों को अन्यायपूर्ण तरीके से दंडित करना।\n३. प्रशासनिक शक्ति का दुरुपयोग करना।\n४. गरीबों की विनती को नजरअंदाज करना।\n५. डर और आतंक से शासन करना।",
            punishmentEn = "1. Crushed continuously in a machine.\n2. Flattened like sugarcane juice.\n3. Screams in agony under pressure.\n4. Beaten by clubs simultaneously.\n5. Reversal of role: oppressor becomes victim.",
            punishmentHi = "१. मशीन में लगातार कुचला जाता है।\n२. गन्ने के रस की तरह चपटा किया जाता है।\n३. दबाव में दर्द से चिल्लाता है।\n४. एक साथ लाठियों से पीटा जाता है।\n५. भूमिका उलट जाती है: अत्याचारी पीड़ित बन जाता है।",
            severity = 4
        ),
        NarakaEntry(
            id = 9,
            nameEn = "Andhakūpa",
            nameHi = "अंधकूप",
            sinEn = "1. Maliciously killing insects or bugs.\n2. Harming defenseless creatures.\n3. Treachery against friends.\n4. Refusing to help the sick.\n5. Cruelty to pets or stray animals.",
            sinHi = "१. कीड़े-मकोड़ों को द्वेषपूर्ण तरीके से मारना।\n२. रक्षाहीन जीवों को नुकसान पहुँचाना।\n३. मित्रों के साथ विश्वासघात करना।\n४. बीमारों की मदद करने से इनकार करना।\n५. पालतू या आवारा जानवरों के प्रति क्रूरता।",
            punishmentEn = "1. Thrown into a deep, dark well.\n2. Well is filled with lions and snakes.\n3. Scorpions and bugs bite incessantly.\n4. No light and no escape.\n5. Constant fear of the unseen.",
            punishmentHi = "१. एक गहरे, अंधेरे कुएं में फेंका जाता है।\n२. कुआं शेरों और सांपों से भरा होता है।\n३. बिच्छू और कीड़े लगातार काटते हैं।\n४. न रोशनी है और न ही भागने का रास्ता।\n५. अनदेखे का लगातार डर बना रहता है।",
            severity = 3
        ),
        NarakaEntry(
            id = 10,
            nameEn = "Krimiśa",
            nameHi = "कृमिश",
            sinEn = "1. Using harsh and abusive language.\n2. Causing mental trauma to others.\n3. Spreading hatred through speech.\n4. Slandering good people.\n5. Taking credit for others' work.",
            sinHi = "१. कठोर और अपमानजनक भाषा का प्रयोग करना।\n२. दूसरों को मानसिक आघात पहुँचाना।\n३. वाणी के माध्यम से नफरत फैलाना।\n४. अच्छे लोगों की निंदा करना।\n५. दूसरों के काम का श्रेय लेना।",
            punishmentEn = "1. Thrown into a pit full of worms.\n2. Worms enter the body openings.\n3. They eat the body from within.\n4. The sinner cannot brush them off.\n5. Symbolizes the rot of bad speech.",
            punishmentHi = "१. कीड़ों से भरे गड्ढे में फेंक दिया जाता है।\n२. कीड़े शरीर के छिद्रों में प्रवेश करते हैं।\n३. वे शरीर को अंदर से खाते हैं।\n४. पापी उन्हें झाड़ नहीं सकता।\n५. यह बुरी वाणी की सड़न का प्रतीक है।",
            severity = 2
        ),
        NarakaEntry(
            id = 11,
            nameEn = "Krimibhojana",
            nameHi = "कृमिभोजन",
            sinEn = "1. Eating without sharing with guests.\n2. Gluttony and selfishness in food.\n3. Letting others starve while eating.\n4. Stealing food from the hungry.\n5. Eating before offering to God.",
            sinHi = "१. मेहमानों के साथ भोजन साझा किए बिना खाना।\n२. खाने में पेटूपन और स्वार्थ दिखाना।\n३. खाते समय दूसरों को भूखा रखना।\n४. भूखे का खाना चुराना।\n५. भगवान को भोग लगाने से पहले खाना।",
            punishmentEn = "1. Reborn as a worm in filth.\n2. Swims in a lake of excreta.\n3. Forced to eat other worms.\n4. Consumes vomit and decay.\n5. Perpetual hunger and disgust.",
            punishmentHi = "१. गंदगी में कीड़े के रूप में पुनर्जन्म।\n२. मलमूत्र की झील में तैरता है।\n३. अन्य कीड़ों को खाने के लिए मजबूर।\n४. उल्टी और सड़ी हुई चीजें खाता है।\n५. निरंतर भूख और घृणा।",
            severity = 2
        ),
        NarakaEntry(
            id = 12,
            nameEn = "Śālmalī",
            nameHi = "शाल्मली",
            sinEn = "1. Committing adultery (men or women).\n2. Cheating on one's lawful partner.\n3. Pretending to be spiritual while sinning.\n4. Breaking marriage vows.\n5. Lustful behavior towards others.",
            sinHi = "१. व्यभिचार करना (पुरुष या महिला)।\n२. अपने वैध साथी को धोखा देना।\n३. पाप करते हुए आध्यात्मिक होने का नाटक करना।\n४. विवाह के वचनों को तोड़ना।\n५. दूसरों के प्रति कामुक व्यवहार।",
            punishmentEn = "1. Forced to embrace hot iron statues.\n2. The statue burns the skin.\n3. Whipped by thorny branches.\n4. The thorns tear the flesh.\n5. Beaten by Yamadutas for lust.",
            punishmentHi = "१. लाल-गर्म लोहे की मूर्तियों को गले लगाने को मजबूर।\n२. मूर्ति त्वचा को जला देती है।\n३. कांटेदार शाखाओं से पीटा जाता है।\n४. कांटे मांस को फाड़ देते हैं।\n५. कामुकता के लिए यमदूतों द्वारा पिटाई।",
            severity = 4
        ),
        NarakaEntry(
            id = 13,
            nameEn = "Vaitaraṇī",
            nameHi = "वैतरणी",
            sinEn = "1. Hoarding wealth without charity.\n2. Abusing official power/position.\n3. Denying help to the needy.\n4. Exploiting the poor for riches.\n5. Extreme attachment to money.",
            sinHi = "१. बिना दान दिए धन जमा करना।\n२. आधिकारिक शक्ति/पद का दुरुपयोग करना।\n३. जरूरतमंदों को मदद देने से इनकार करना।\n४. धन के लिए गरीबों का शोषण करना।\n५. पैसे के प्रति अत्यधिक मोह।",
            punishmentEn = "1. Drowning in a river of filth.\n2. Filled with blood, pus, and hair.\n3. Crocodiles and birds attack.\n4. Burning heat from the river.\n5. Cannot swim, cannot die.",
            punishmentHi = "१. गंदगी की नदी में डूबना।\n२. खून, मवाद और बालों से भरी हुई।\n३. मगरमच्छ और पक्षी हमला करते हैं।\n४. नदी से जलती हुई गर्मी।\n५. न तैर सकते हैं, न मर सकते हैं।",
            severity = 5
        ),
        NarakaEntry(
            id = 14,
            nameEn = "Pūyoda",
            nameHi = "पूयोद",
            sinEn = "1. Living an unclean and filthy life.\n2. Hypocrisy and shamelessness.\n3. Disrespecting body's sanctity.\n4. Maintaining bad hygiene willfully.\n5. Engaging in foul habits.",
            sinHi = "१. अपवित्र और गंदा जीवन जीना।\n२. पाखंड और बेशर्मी।\n३. शरीर की पवित्रता का अनादर करना।\n४. जानबूझकर गंदगी में रहना।\n५. गंदी आदतों में लिप्त होना।",
            punishmentEn = "1. Thrown into an ocean of pus.\n2. Surrounded by mucus and spit.\n3. Forced to eat the filth.\n4. Nausea and suffocation.\n5. Stones thrown from the banks.",
            punishmentHi = "१. मवाद के समुद्र में फेंका जाता है।\n२. बलगम और थूक से घिरा हुआ।\n३. गंदगी खाने को मजबूर।\n४. मतली और घुटन।\n५. किनारों से पत्थर फेंके जाते हैं।",
            severity = 2
        ),
        NarakaEntry(
            id = 15,
            nameEn = "Prāṇarodha",
            nameHi = "प्राणरोध",
            sinEn = "1. Hunting animals for sport.\n2. Killing just for the thrill.\n3. Inflicting pain unnecessarily.\n4. Trapping animals cruelly.\n5. Disrespecting life forms.",
            sinHi = "१. खेल के लिए जानवरों का शिकार करना।\n२. केवल रोमांच के लिए मारना।\n३. अनावश्यक दर्द देना।\n४. जानवरों को क्रूरता से फंसाना।\n५. जीवन के रूपों का अनादर करना।",
            punishmentEn = "1. The soul becomes the target.\n2. Yamadutas shoot arrows at it.\n3. Pierced by thousands of arrows.\n4. Cannot run or hide.\n5. Reliving the fear of the prey.",
            punishmentHi = "१. आत्मा स्वयं निशाना बन जाती है।\n२. यमदूत उस पर तीर चलाते हैं।\n३. हजारों तीरों से छेदा जाता है।\n४. न भाग सकते हैं, न छिप सकते हैं।\n५. शिकार के डर को फिर से जीना।",
            severity = 3
        ),
        NarakaEntry(
            id = 16,
            nameEn = "Viśasana (Slaughter)",
            nameHi = "विशसन",
            sinEn = "1. Manufacturing weapons for criminals.\n2. Profiting from unjust wars.\n3. Killing animals for rituals not sanctioned.\n4. Enjoying the slaughter of others.\n5. Selling tools of torture.",
            sinHi = "१. अपराधियों के लिए हथियार बनाना।\n२. अन्यायपूर्ण युद्धों से लाभ कमाना।\n३. बिना विधि के अनुष्ठानों में जानवरों को मारना।\n४. दूसरों की हत्या का आनंद लेना।\n५. यातना के उपकरण बेचना।",
            punishmentEn = "1. Whipped continuously with leather straps.\n2. Body is cut into pieces.\n3. Limbs are severed and regrown.\n4. Bound to a pillar and slashed.\n5. Pain is excruciating but death denies relief.",
            punishmentHi = "१. चमड़े के पट्टों से लगातार कोड़े मारे जाते हैं।\n२. शरीर के टुकड़े-टुकड़े कर दिए जाते हैं।\n३. अंग कटते हैं और फिर से उग आते हैं।\n४. खंभे से बांधकर चीरा जाता है।\n५. दर्द असहनीय होता है पर मृत्यु नहीं आती।",
            severity = 4
        ),
        NarakaEntry(
            id = 17,
            nameEn = "Lālābhakṣa",
            nameHi = "लालाभक्ष",
            sinEn = "1. Coercing a spouse for unnatural acts.\n2. Lust without love or Dharma.\n3. Treating partners merely as objects.\n4. Sexual perversion and violence.\n5. Forcing intimacy against will.",
            sinHi = "१. जीवनसाथी को अप्राकृतिक कार्यों के लिए मजबूर करना।\n२. प्रेम या धर्म के बिना केवल कामवासना।\n३. भागीदारों को केवल वस्तु समझना।\n४. यौन विकृति और हिंसा।\n५. इच्छा के विरुद्ध संबंध बनाना।",
            punishmentEn = "1. Floating in a river of semen.\n2. Forced to drink saliva and fluids.\n3. Overwhelmed by shame and disgust.\n4. Cannot vomit or escape.\n5. The fluid burns the throat like acid.",
            punishmentHi = "१. वीर्य की नदी में तैरना पड़ता है।\n२. लार और शारीरिक तरल पीने को मजबूर।\n३. शर्म और घृणा से भरा हुआ।\n४. न उल्टी कर सकते हैं, न भाग सकते हैं।\n५. यह तरल गले को तेजाब की तरह जलाता है।",
            severity = 3
        ),
        NarakaEntry(
            id = 18,
            nameEn = "Sārameyādana",
            nameHi = "सारमेयादन",
            sinEn = "1. Poisoning food or water sources.\n2. Setting fire to houses or villages.\n3. Looting the vulnerable during chaos.\n4. Massacring innocent people.\n5. Treacherous destruction of property.",
            sinHi = "१. भोजन या पानी के स्रोतों में जहर मिलाना।\n२. घरों या गांवों में आग लगाना।\n३. अराजकता के दौरान कमजोरों को लूटना।\n४. निर्दोष लोगों का नरसंहार करना।\n५. संपत्ति का विनाश करना।",
            punishmentEn = "1. 720 ferocious dogs attack.\n2. They are the sons of Sarama.\n3. They tear the flesh from bone.\n4. The sinner runs but cannot hide.\n5. The dogs have teeth harder than steel.",
            punishmentHi = "१. ७२० खूंखार कुत्ते हमला करते हैं।\n२. वे सरमा के पुत्र माने जाते हैं।\n३. वे हड्डियों से मांस नोच लेते हैं।\n४. पापी भागता है पर छिप नहीं सकता।\n५. कुत्तों के दांत स्टील से भी सख्त होते हैं।",
            severity = 5
        ),
        NarakaEntry(
            id = 19,
            nameEn = "Avīci (Hopeless)",
            nameHi = "अवीचि",
            sinEn = "1. Lying under a sacred oath.\n2. Performing false charity for fame.\n3. Hypocrisy in business or life.\n4. Cheating those who trust you.\n5. Bearing false witness against innocents.",
            sinHi = "१. पवित्र शपथ लेकर झूठ बोलना।\n२. प्रसिद्धि के लिए झूठा दान करना।\n३. व्यापार या जीवन में पाखंड।\n४. भरोसा करने वालों को धोखा देना।\n५. निर्दोषों के खिलाफ झूठी गवाही देना।",
            punishmentEn = "1. Thrown from a high mountain peak.\n2. Body shatters on rocks below.\n3. Consciousness remains fully intact.\n4. Dust enters eyes and lungs.\n5. The fall repeats for eternity.",
            punishmentHi = "१. ऊंचे पहाड़ की चोटी से फेंका जाता है।\n२. नीचे चट्टानों पर शरीर चकनाचूर हो जाता है।\n३. चेतना पूरी तरह बनी रहती है।\n४. धूल आंखों और फेफड़ों में भर जाती है।\n५. यह गिरना अनंत काल तक चलता है।",
            severity = 5
        ),
        NarakaEntry(
            id = 20,
            nameEn = "Ayahpāna",
            nameHi = "अयःपान",
            sinEn = "1. Addiction to alcohol or drugs.\n2. Losing control of senses willfully.\n3. Neglecting duties due to intoxication.\n4. Forcing others to drink alcohol.\n5. Brahmins or leaders consuming liquor.",
            sinHi = "१. शराब या नशीली दवाओं की लत।\n२. जानबूझकर इंद्रियों का नियंत्रण खोना।\n३. नशे के कारण कर्तव्यों की उपेक्षा।\n४. दूसरों को शराब पीने के लिए मजबूर करना।\n५. ब्राह्मणों या नेताओं द्वारा मदिरापान।",
            punishmentEn = "1. Yamadutas bring molten iron.\n2. It is forced into the mouth.\n3. It burns the tongue and throat.\n4. The stomach bursts open from heat.\n5. The pain is internal and external.",
            punishmentHi = "१. यमदूत पिघला हुआ लोहा लाते हैं।\n२. इसे जबरदस्ती मुंह में डाला जाता है।\n३. यह जीभ और गले को जला देता है।\n४. गर्मी से पेट फट जाता है।\n५. दर्द आंतरिक और बाहरी दोनों होता है।",
            severity = 4
        ),
        NarakaEntry(
            id = 21,
            nameEn = "Kṣārakardama",
            nameHi = "क्षारकर्दम",
            sinEn = "1. Extreme arrogance (Ahankara).\n2. Insulting guests or saints.\n3. Disrespecting those worthy of honor.\n4. Thinking oneself superior to all.\n5. Rudeness to the pious.",
            sinHi = "१. अत्यधिक अहंकार (घमंड)।\n२. अतिथियों या संतों का अपमान करना।\n३. सम्मान के योग्य लोगों का अनादर।\n४. खुद को सबसे श्रेष्ठ समझना।\n५. धार्मिक लोगों के प्रति असभ्यता।",
            punishmentEn = "1. Hung upside down by the feet.\n2. Head dragged in alkaline mud.\n3. The mud burns skin like acid.\n4. Skin dissolves slowly.\n5. Constant humiliation and pain.",
            punishmentHi = "१. पैरों से उल्टा लटकाया जाता है।\n२. सिर को क्षारीय कीचड़ में घसीटा जाता है।\n३. कीचड़ त्वचा को तेजाब की तरह जलाता है।\n४. त्वचा धीरे-धीरे गल जाती है।\n५. निरंतर अपमान और पीड़ा।",
            severity = 3
        ),
        NarakaEntry(
            id = 22,
            nameEn = "Rakṣogaṇa-bhojana",
            nameHi = "रक्षोगण-भोजन",
            sinEn = "1. Performing human sacrifice.\n2. Cannibalism (eating human flesh).\n3. Murdering for dark rituals.\n4. Tampering with nature's laws.\n5. Worshipping dark entities via violence.",
            sinHi = "१. नरबलि (मानव बलिदान) देना।\n२. नरभक्षण (मानव मांस खाना)।\n३. काले अनुष्ठानों के लिए हत्या करना।\n४. प्रकृति के नियमों से खिलवाड़।\n५. हिंसा के माध्यम से बुरी शक्तियों की पूजा।",
            punishmentEn = "1. Surrounded by Rakshasas (demons).\n2. They cut the sinner like vegetables.\n3. The sinner is cooked and eaten.\n4. They scream while being chewed.\n5. The cycle of death repeats.",
            punishmentHi = "१. राक्षसों द्वारा घेरा जाता है।\n२. वे पापी को सब्जियों की तरह काटते हैं।\n३. पापी को पकाया और खाया जाता है।\n४. चबाए जाते समय वे चिल्लाते हैं।\n५. मृत्यु का चक्र दोहराता रहता है।",
            severity = 5
        ),
        NarakaEntry(
            id = 23,
            nameEn = "Śūlaprota",
            nameHi = "शूलप्रोत",
            sinEn = "1. Betraying someone who trusts you.\n2. Plotting against a friend.\n3. Political treachery and deceit.\n4. Stabbing someone in the back.\n5. Using deceit to kill innocent.",
            sinHi = "१. भरोसा करने वाले को धोखा देना।\n२. मित्र के विरुद्ध षड्यंत्र रचना।\n३. राजनीतिक विश्वासघात और छल।\n४. पीठ में छुरा घोंपना।\n५. निर्दोष को मारने के लिए छल का प्रयोग।",
            punishmentEn = "1. Impaled on a sharp trident (Shula).\n2. Lifted high into the air.\n3. Birds peck at the eyes.\n4. Intense thirst and hunger.\n5. The spear pierces vital organs.",
            punishmentHi = "१. एक तेज त्रिशूल (शूल) पर टांगा जाता है।\n२. हवा में ऊंचा उठाया जाता है।\n३. पक्षी आंखों में चोंच मारते हैं।\n४. तीव्र प्यास और भूख लगती है।\n५. भाला महत्वपूर्ण अंगों को छेदता है।",
            severity = 4
        ),
        NarakaEntry(
            id = 24,
            nameEn = "Dandaśūka",
            nameHi = "दंदशूक",
            sinEn = "1. Cruelty towards others like a snake.\n2. Harming people with poisonous words.\n3. Sadistic oppression of the weak.\n4. Venomous behavior and anger.\n5. Striking others without provocation.",
            sinHi = "१. सांप की तरह दूसरों के प्रति क्रूरता।\n२. जहरीले शब्दों से लोगों को चोट पहुँचाना।\n३. कमजोरों का दुखद उत्पीड़न।\n४. जहरीला व्यवहार और क्रोध।\n५. बिना उकसावे के दूसरों को मारना।",
            punishmentEn = "1. Thrown into a pit of snakes.\n2. Snakes have 5 or 7 heads.\n3. They swallow the sinner alive.\n4. Digestion inside the snake burns.\n5. Crushed by massive coils.",
            punishmentHi = "१. सांपों के गड्ढे में फेंका जाता है।\n२. सांपों के ५ या ७ सिर होते हैं।\n३. वे पापी को जिंदा निगल जाते हैं।\n४. सांप के अंदर पाचन से जलन होती है।\n५. भारी कुंडली में कुचला जाता है।",
            severity = 5
        ),
        NarakaEntry(
            id = 25,
            nameEn = "Avata-nirodhana",
            nameHi = "अवट-निरोधन",
            sinEn = "1. Imprisoning people in dark rooms.\n2. Kidnapping and solitary confinement.\n3. Suffocating others intentionally.\n4. Blocking ventilation or air.\n5. Cruelty to prisoners of war.",
            sinHi = "१. लोगों को अंधेरे कमरों में कैद करना।\n२. अपहरण और एकांत कारावास।\n३. जानबूझकर दूसरों का दम घोंटना।\n४. हवा या वेंटिलेशन को रोकना।\n५. युद्धबंदियों के प्रति क्रूरता।",
            punishmentEn = "1. Thrown into a deep, dark hole.\n2. Filled with poisonous smoke.\n3. Constant coughing and choking.\n4. Eyes burn from the toxic fumes.\n5. Total darkness and suffocation.",
            punishmentHi = "१. एक गहरे, अंधेरे छेद में फेंका जाता है।\n२. जहरीले धुएं से भरा हुआ।\n३. लगातार खांसी और दम घुटता है।\n४. जहरीले धुएं से आंखें जलती हैं।\n५. पूर्ण अंधकार और घुटन।",
            severity = 3
        ),
        NarakaEntry(
            id = 26,
            nameEn = "Paryāvartana",
            nameHi = "पर्यावर्तन",
            sinEn = "1. Turning away a hungry guest.\n2. Eating while a guest waits outside.\n3. Insulting the spirit of hospitality.\n4. Being cruel to visitors.\n5. Gluttony while refusing to share.",
            sinHi = "१. भूखे मेहमान को वापस लौटाना।\n२. मेहमान के इंतजार करते समय खाना।\n३. आतिथ्य की भावना का अपमान करना।\n४. आगंतुकों के प्रति क्रूर होना।\n५. साझा करने से इनकार करते हुए पेटूपन।",
            punishmentEn = "1. Eyes are pecked out by crows.\n2. Vultures tear at the face.\n3. Constant hunger pangs.\n4. Food is visible but unreachable.\n5. Piercing pain in the eye sockets.",
            punishmentHi = "१. कौवे आंखें निकाल लेते हैं।\n२. गिद्ध चेहरे को नोचते हैं।\n३. लगातार भूख की पीड़ा।\n४. भोजन दिखता है पर पहुंच से दूर होता है।\n५. आंखों के गड्ढों में चुभने वाला दर्द।",
            severity = 2
        ),
        NarakaEntry(
            id = 27,
            nameEn = "Sūcīmukha",
            nameHi = "सूचीमुख",
            sinEn = "1. Extreme miserliness (greed).\n2. Refusing to spend on family needs.\n3. Hoarding money suspiciously.\n4. Breaking financial trust.\n5. Being stingy with necessary charity.",
            sinHi = "१. अत्यधिक कंजूसी (लालच)।\n२. परिवार की जरूरतों पर खर्च न करना।\n३. संदिग्ध रूप से पैसा जमा करना।\n४. वित्तीय विश्वास को तोड़ना।\n५. आवश्यक दान में कंजूसी करना।",
            punishmentEn = "1. Body stitched with threads.\n2. Giant needles pierce the skin.\n3. Sewn like a piece of cloth.\n4. Every prick causes agony.\n5. Fingers are pierced with needles.",
            punishmentHi = "१. शरीर को धागों से सिला जाता है।\n२. विशाल सुइयां त्वचा को छेदती हैं।\n३. कपड़े के टुकड़े की तरह सिला जाता है।\n४. हर चुभन पीड़ा देती है।\n५. उंगलियों को सुइयों से छेदा जाता है।",
            severity = 3
        ),
        NarakaEntry(
            id = 28,
            nameEn = "Bhramaṇa",
            nameHi = "भ्रमण",
            sinEn = "1. Creating confusion in society.\n2. Spreading misinformation and chaos.\n3. Mental manipulation of others.\n4. Making people wander aimlessly.\n5. Distracting others from Dharma.",
            sinHi = "१. समाज में भ्रम पैदा करना।\n२. गलत सूचना और अराजकता फैलाना।\n३. दूसरों का मानसिक हेरफेर।\n४. लोगों को लक्ष्यहीन भटकाना।\n५. दूसरों को धर्म से विमुख करना।",
            punishmentEn = "1. Bound to a spinning wheel.\n2. Spun at high speeds continuously.\n3. Extreme dizziness and nausea.\n4. Vomiting continuously from motion.\n5. Thrown off and bound again.",
            punishmentHi = "१. एक घूमने वाले पहिये से बांधा जाता है।\n२. लगातार तेज गति से घुमाया जाता है।\n३. अत्यधिक चक्कर और मतली।\n४. गति के कारण लगातार उल्टी।\n५. फेंक दिया जाता है और फिर बांधा जाता है।",
            severity = 3
        )
    )
}