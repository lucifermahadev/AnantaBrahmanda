package com.brahmanda.ui.screens.dhyan

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- Main Screen ---
@Composable
fun DhyanScreen(
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    // Tab State
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Overview", "Indriyas", "Levels", "Cultivation", "Chakras")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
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
                tint = Color.Black
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = "Dhyāna & Wisdom",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
                Text(
                    text = "Yogic Science & Anatomy",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        // --- Tabs ---
        ScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            edgePadding = 16.dp,
            containerColor = Color.White,
            contentColor = Color.Black,
            divider = { HorizontalDivider(color = Color(0xFFEEEEEE)) },
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                    color = Color.Black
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
                            fontSize = 14.sp
                        )
                    }
                )
            }
        }

        // --- Content Body ---
        Box(modifier = Modifier.fillMaxSize().background(Color(0xFFFAFAFA))) {
            when (selectedTabIndex) {
                0 -> OverviewTab()
                1 -> IndriyaTab()
                2 -> DhyanLevelsTab()
                3 -> CultivationTab()
                4 -> ChakraSafetyTab()
            }
        }
    }
}
// ==========================================
// TAB 1: OVERVIEW (Detailed Principles)
// ==========================================

data class OverviewModel(
    val icon: ImageVector,
    val title: String,
    val engDesc: String,
    val hindiDesc: String
)

@Composable
fun OverviewTab() {
    val overviewList = remember {
        listOf(
            OverviewModel(
                icon = Icons.Outlined.LocalFireDepartment,
                title = "Stable Awareness (Sthirata)",
                engDesc = "Dhyana is not merely thinking about something; it is the unbroken flow of awareness towards a single object, described in the scriptures as 'Taila-dharavat' (like a continuous stream of oil). Unlike a dripping tap where there are gaps between drops, true meditation has no gaps between moments of focus. It is the state where the knower, the knowing, and the known begin to merge into one. It requires a firm posture (Asana) and a regulated breath to minimize physical distractions. It is the stillness found amidst the chaos of the mind, where the mental waves (Vrittis) finally settle down like a calm lake.",
                hindiDesc = "ध्यान केवल किसी चीज़ के बारे में सोचना नहीं है; यह एक ही विषय की ओर चेतना का अटूट प्रवाह है, जिसे शास्त्रों में 'तैल-धारावत' (तेल की निरंतर धारा की तरह) वर्णित किया गया है। टपकते नल के विपरीत जहां बूंदों के बीच अंतराल होता है, सच्चे ध्यान में फोकस के क्षणों के बीच कोई अंतराल नहीं होता है। यह वह अवस्था है जहाँ ज्ञाता, ज्ञान और ज्ञेय का विलय होने लगता है। शारीरिक विक्षेपों को कम करने के लिए इसके लिए एक दृढ़ मुद्रा (आसन) और एक नियमित श्वास की आवश्यकता होती है। यह मन की अराजकता के बीच पाई जाने वाली शांति है, जहां मानसिक तरंगें (वृत्तियां) अंततः एक शांत झील की तरह स्थिर हो जाती हैं।"
            ),
            OverviewModel(
                icon = Icons.Default.SelfImprovement,
                title = "Effortless Attention (Sahaj)",
                engDesc = "The transition from Dharana (Concentration) to Dhyana (Meditation) is marked by the cessation of effort. In concentration, you fight to keep the mind focused; in meditation, the mind stays focused naturally. It is similar to how a musician struggles to learn notes initially, but later plays the melody effortlessly. The struggle involves friction, but meditation is frictionless flow. You do not 'do' meditation; you fall into it. The mind stops struggling and starts surrendering to the object of devotion. It is a state of 'passive alertness' where you are awake but relaxed.",
                hindiDesc = "धारणा (एकाग्रता) से ध्यान में संक्रमण प्रयास की समाप्ति द्वारा चिह्नित किया जाता है। एकाग्रता में, आप मन को केंद्रित रखने के लिए संघर्ष करते हैं; ध्यान में, मन स्वाभाविक रूप से केंद्रित रहता है। यह उसी तरह है जैसे एक संगीतकार शुरू में सुर सीखने के लिए संघर्ष करता है, लेकिन बाद में आसानी से धुन बजाता है। संघर्ष में घर्षण होता है, लेकिन ध्यान घर्षण रहित प्रवाह है। आप ध्यान 'करते' नहीं हैं; आप उसमें गिर जाते हैं। मन संघर्ष करना बंद कर देता है और भक्ति की वस्तु के प्रति समर्पण करना शुरू कर देता है। यह 'निष्क्रिय सतर्कता' की स्थिति है जहाँ आप जाग रहे हैं लेकिन तनावमुक्त हैं।"
            ),
            OverviewModel(
                icon = Icons.Default.Visibility,
                title = "Witness State (Sakshi Bhav)",
                engDesc = "In Dhyana, you cultivate the capacity to observe your thoughts without getting entangled in them. This is called Sakshi Bhav (The Witness Attitude). Imagine sitting on a riverbank watching the water flow; you are aware of the water, but you are not drowning in it. Similarly, thoughts, emotions, and sensations appear like clouds in the sky, but the sky (your awareness) remains untouched. You stop judging your thoughts as 'good' or 'bad' and simply let them pass. This detachment breaks the cycle of reactive karma and brings immense mental peace.",
                hindiDesc = "ध्यान में, आप अपने विचारों में उलझे बिना उन्हें देखने की क्षमता विकसित करते हैं। इसे साक्षी भाव कहते हैं। कल्पना कीजिए कि आप नदी के किनारे बैठे हैं और पानी को बहता हुआ देख रहे हैं; आप पानी के प्रति सचेत हैं, लेकिन आप उसमें डूब नहीं रहे हैं। इसी तरह, विचार, भावनाएं और संवेदनाएं आकाश में बादलों की तरह दिखाई देती हैं, लेकिन आकाश (आपकी चेतना) अछूता रहता है। आप अपने विचारों को 'अच्छा' या 'बुरा' आंकना बंद कर देते हैं और बस उन्हें गुजरने देते हैं। यह वैराग्य प्रतिक्रियाशील कर्म के चक्र को तोड़ता है और अपार मानसिक शांति लाता है।"
            ),
            OverviewModel(
                icon = Icons.Default.Psychology,
                title = "Mental Clarity (Viveka)",
                engDesc = "Regular practice of Dhyana acts like a cleaning mechanism for the subconscious mind. Just as dust settles on a mirror preventing a clear reflection, accumulated stress and impressions (Samskaras) cloud our judgment. Meditation wipes this dust away, restoring the mind's ability to see reality as it is. Confusion is replaced by intuition, and reactivity is replaced by responsiveness. You begin to see the difference between the eternal (Sat) and the temporary (Asat). This clarity helps in making better life decisions and solving complex problems with a calm mind.",
                hindiDesc = "ध्यान का नियमित अभ्यास अवचेतन मन के लिए सफाई तंत्र की तरह काम करता है। जिस तरह दर्पण पर धूल जम जाने से स्पष्ट प्रतिबिंब नहीं दिखता, उसी तरह तनाव और संस्कार हमारे निर्णय को धूमिल कर देते हैं। ध्यान इस धूल को मिटा देता है, जिससे वास्तविकता को वैसे ही देखने की मन की क्षमता बहाल हो जाती है। भ्रम की जगह अंतर्ज्ञान ले लेता है, और प्रतिक्रियाशीलता की जगह समझदारी ले लेती है। आप शाश्वत (सत) और अस्थायी (असत) के बीच का अंतर देखना शुरू करते हैं। यह स्पष्टता जीवन के बेहतर निर्णय लेने और शांत मन से जटिल समस्याओं को हल करने में मदद करती है।"
            ),
            OverviewModel(
                icon = Icons.Default.Balance,
                title = "Inner Stability (Samatvam)",
                engDesc = "The ultimate gift of Dhyana is equanimity, or 'Samatvam', which the Bhagavad Gita defines as true Yoga. It is the ability to remain balanced in pleasure and pain, success and failure, praise and criticism. External circumstances will always change like the weather, but the internal state of the meditator remains stable like a mountain. This does not mean becoming an emotionless robot, but rather having emotions that do not overpower your core stability. You become the master of your mind rather than its slave. This stability becomes your fortress against the ups and downs of life.",
                hindiDesc = "ध्यान का अंतिम उपहार समभाव या 'समत्वम' है, जिसे भगवद गीता सच्चे योग के रूप में परिभाषित करती है। यह सुख और दुख, सफलता और विफलता, प्रशंसा और आलोचना में संतुलित रहने की क्षमता है। बाहरी परिस्थितियां हमेशा मौसम की तरह बदलती रहेंगी, लेकिन ध्याता की आंतरिक स्थिति पहाड़ की तरह स्थिर रहती है। इसका मतलब भावनाहीन रोबोट बनना नहीं है, बल्कि ऐसी भावनाएं रखना है जो आपकी मूल स्थिरता पर हावी न हों। आप अपने मन के गुलाम के बजाय उसके स्वामी बन जाते हैं। यह स्थिरता जीवन के उतार-चढ़ाव के खिलाफ आपका किला बन जाती है।"
            )
        )
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                Text(
                    "Core Principles of Dhyana",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF37474F)
                )
                Text(
                    "Understanding the essence of meditation.",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }

        items(overviewList) { item ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp),
                border = BorderStroke(1.dp, Color(0xFFEEEEEE)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Header Row
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFE3F2FD),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(item.icon, contentDescription = null, tint = Color(0xFF1565C0))
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = item.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = Color(0xFF263238)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // English Text
                    Text(
                        text = item.engDesc,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                    Spacer(modifier = Modifier.height(12.dp))

                    // Hindi Text
                    Text(
                        text = item.hindiDesc,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        color = Color.DarkGray
                    )
                }
            }
        }

        // Footer Quote
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1)),
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "\"Yogash chitta vritti nirodhah\"",
                        fontWeight = FontWeight.Bold,
                        fontStyle = FontStyle.Italic,
                        color = Color(0xFF00695C)
                    )
                    Text(
                        "Yoga is the cessation of the fluctuations of the mind.",
                        fontSize = 12.sp,
                        color = Color(0xFF004D40)
                    )
                }
            }
        }
    }
}
// ==========================================
// TAB 2: INDRIYAS (The Tools of Experience)
// ==========================================

data class IndriyaSectionModel(
    val title: String,
    val icon: ImageVector,
    val color: Color,
    val engDesc: String,
    val hindiDesc: String,
    val subItems: List<String> = emptyList()
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun IndriyaTab() {
    val indriyaSections = listOf(
        IndriyaSectionModel(
            title = "The Chariot Analogy (Kathopanishad)",
            icon = Icons.Default.DirectionsCar, // Using Car as modern Chariot
            color = Color(0xFF5D4037), // Brown/Earthy
            engDesc = "The Indriyas are not just physical organs (like eyes or ears) but the subtle powers (Shaktis) behind them that allow the soul to interact with the material world. The physical eye is merely the 'Golaka' (socket), but the power of sight is the Indriya. In the famous Kathopanishad analogy, the body is the Chariot, the Self (Atman) is the passenger/owner, the Intellect (Buddhi) is the Charioteer, the Mind (Manas) represents the Reins, and the Indriyas are the Horses. If the horses are uncontrolled, they drag the chariot off the road into the ditch of suffering. Yoga is the art of giving the reins to the Intellect.",
            hindiDesc = "इंद्रियां केवल भौतिक अंग (जैसे आंख या कान) नहीं हैं, बल्कि उनके पीछे की सूक्ष्म शक्तियां हैं जो आत्मा को भौतिक दुनिया का अनुभव करने की अनुमति देती हैं। भौतिक आंख केवल 'गोलक' है, लेकिन देखने की शक्ति इंद्रिय है। प्रसिद्ध कठोपनिषद सादृश्य में, शरीर रथ है, आत्मा यात्री/मालिक है, बुद्धि सारथी है, मन लगाम है, और इंद्रियां घोड़े हैं। यदि घोड़ों को नियंत्रित नहीं किया जाता है, तो वे रथ को सड़क से खींचकर दुख की खाई में ले जाते हैं। योग बुद्धि को लगाम सौंपने की कला है।"
        ),
        IndriyaSectionModel(
            title = "1️⃣ Gyanendriyas (Sense Organs)",
            icon = Icons.Default.Visibility,
            color = Color(0xFF1976D2), // Blue
            engDesc = "These are the five input channels through which the outer world enters our inner consciousness. They correspond to the five subtle elements (Tanmatras). Ears (Space/Sound) are for hearing. Skin (Air/Touch) is for feeling. Eyes (Fire/Sight) are for seeing form. Tongue (Water/Taste) is for flavor. Nose (Earth/Smell) is for scent. A yogi learns to withdraw them (Pratyahara) just as a tortoise withdraws its limbs into its shell. Without control, even one uncontrolled sense can destroy a person, just as a moth is destroyed by its attraction to visual light (fire) or an elephant is trapped by the sense of touch.",
            hindiDesc = "ये पांच इनपुट चैनल हैं जिनके माध्यम से बाहरी दुनिया हमारी आंतरिक चेतना में प्रवेश करती है। वे पांच सूक्ष्म तत्वों (तन्मात्र) के अनुरूप हैं। कान (आकाश/ध्वनि) सुनने के लिए हैं। त्वचा (वायु/स्पर्श) महसूस करने के लिए है। आंखें (अग्नि/दृष्टि) रूप देखने के लिए हैं। जीभ (जल/स्वाद) स्वाद के लिए है। नाक (पृथ्वी/गंध) गंध के लिए है। एक योगी उन्हें वापस लेना (प्रत्याहार) सीखता है जैसे कछुआ अपने अंगों को अपने खोल में वापस ले लेता है। नियंत्रण के बिना, एक भी अनियंत्रित इंद्रिय व्यक्ति को नष्ट कर सकती है, जैसे पतंगा प्रकाश (आग्नि) के आकर्षण से नष्ट हो जाता है।",
            subItems = listOf("👁️ Chakshu (Eyes)", "👂 Shrotra (Ears)", "👃 Ghrāṇa (Nose)", "👅 Jihvā (Tongue)", "✋ Tvak (Skin)")
        ),
        IndriyaSectionModel(
            title = "2️⃣ Karmendriyas (Action Organs)",
            icon = Icons.Default.PanTool,
            color = Color(0xFFC62828), // Red
            engDesc = "While Gyanendriyas take information in, Karmendriyas send energy out. They are the tools of interaction and creation. Vak (Speech) is considered the most powerful because it can bless or curse and creates vibration. Pani (Hands) represent the power to grasp and give. Pada (Feet) represent movement and progress. Payu (Excretion) removes waste, essential for health. Upastha (Reproduction) allows for the continuation of species. In Yoga, controlling the Karmendriyas (through Yama/Niyama) is often the first step. If the hands perform bad actions, the mind will inevitably be agitated by guilt.",
            hindiDesc = "जबकि ज्ञानेंद्रियां जानकारी अंदर लेती हैं, कर्मेंद्रियां ऊर्जा बाहर भेजती हैं। वे बातचीत और सृजन के उपकरण हैं। वाक (वाणी) को सबसे शक्तिशाली माना जाता है क्योंकि यह आशीर्वाद या श्राप दे सकता है और कंपन पैदा करता है। पानी (हाथ) पकड़ने और देने की शक्ति का प्रतिनिधित्व करते हैं। पाद (पैर) गति और प्रगति का प्रतिनिधित्व करते हैं। पायु (उत्सर्जन) अपशिष्ट को हटाता है, जो स्वास्थ्य के लिए आवश्यक है। उपस्थ (प्रजनन) प्रजातियों की निरंतरता की अनुमति देता है। योग में, कर्मेंद्रियों (यम/नियम के माध्यम से) को नियंत्रित करना अक्सर पहला कदम होता है। यदि हाथ बुरे कर्म करते हैं, तो मन अशांत होगा।",
            subItems = listOf("👄 Vāk (Speech)", "✋ Pāṇi (Hands)", "🚶 Pāda (Feet)", "🩸 Pāyu (Excretion)", "🧬 Upastha (Reproduction)")
        ),
        IndriyaSectionModel(
            title = "3️⃣ Antahkaran (Inner Instrument)",
            icon = Icons.Default.Psychology,
            color = Color(0xFF7B1FA2), // Purple
            engDesc = "This is the internal machinery of experience, distinct from the outer senses. It consists of four distinct functions: 1. Manas (The doubting mind): It acts as the sensory switchboard, constantly wavering and asking 'Shall I do this or that?'. 2. Buddhi (The Intellect): The decisive faculty that judges right from wrong and makes the final decision. 3. Chitta (Memory): The storehouse of past impressions (Samskaras) and emotional patterns. 4. Ahamkara (Ego): The sense of 'I-ness' that claims ownership of actions ('I did this'). Spiritual evolution happens when the Buddhi controls the Manas.",
            hindiDesc = "यह अनुभव की आंतरिक मशीनरी है, जो बाहरी इंद्रियों से अलग है। इसके चार विशिष्ट कार्य हैं: १. मन (संदेह करने वाला मन): यह संवेदी स्विचबोर्ड के रूप में कार्य करता है, लगातार डगमगाता है और पूछता है 'क्या मैं यह करूँ या वह?'। २. बुद्धि: वह निर्णायक शक्ति जो सही और गलत का न्याय करती है और अंतिम निर्णय लेती है। ३. चित्त (स्मृति): पिछले संस्कारों और भावनात्मक पैटर्न का भंडार। ४. अहंकार: 'मैं-पन' की भावना जो कार्यों के स्वामित्व का दावा करती है ('मैंने यह किया')। आध्यात्मिक विकास तब होता है जब बुद्धि मन को नियंत्रित करती है।"
        )
    )

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // Introduction Header
        item {
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                Text(
                    "Indriyas: Tools of Experience",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF37474F)
                )
                Text(
                    "How consciousness interacts with matter.",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }

        // Main Sections
        items(indriyaSections) { section ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp),
                border = BorderStroke(1.dp, section.color.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Title Row
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(section.icon, contentDescription = null, tint = section.color)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = section.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = section.color
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // English Description
                    Text(
                        text = section.engDesc,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                    Spacer(modifier = Modifier.height(12.dp))

                    // Hindi Description
                    Text(
                        text = section.hindiDesc,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        color = Color.DarkGray
                    )

                    // Sub-items (Chips/List) if they exist
                    if (section.subItems.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            section.subItems.forEach { subItem ->
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = section.color.copy(alpha = 0.1f),
                                    border = BorderStroke(1.dp, section.color.copy(alpha = 0.2f))
                                ) {
                                    Text(
                                        text = subItem,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = section.color
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Why is Mind Chanchal? (Footer)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "🧠 Why is the Mind Chanchal (Restless)?",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD32F2F),
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "The mind follows the senses like a chariot following wild horses. Because the senses are constantly bombarded by stimulation (over-information, reels, noise), the mind never rests. Combined with 'Raga-Dvesha' (Likes and Dislikes) and old 'Samskaras' (habits), the mind oscillates forever. The only solution given by Krishna in the Gita is 'Abhyasa' (Practice) and 'Vairagya' (Detachment).",
                        fontSize = 13.sp,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "मन जंगली घोड़ों का पीछा करने वाले रथ की तरह इंद्रियों का अनुसरण करता है। चूंकि इंद्रियां लगातार उत्तेजना (अत्यधिक जानकारी, रील्स, शोर) से घिरी रहती हैं, इसलिए मन कभी आराम नहीं करता है। 'राग-द्वेष' (पसंद और नापसंद) और पुराने 'संस्कारों' (आदतों) के साथ मिलकर, मन हमेशा डोलता रहता है। गीता में कृष्ण द्वारा दिया गया एकमात्र समाधान 'अभ्यास' और 'वैराग्य' है।",
                        fontSize = 13.sp,
                        color = Color.DarkGray
                    )
                }
            }
        }
    }
}

// Helper for FlowRow (if using older Compose version, replace with Column/Row logic or import Accompanist)
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlowRow(
    modifier: Modifier = Modifier,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    content: @Composable FlowRowScope.() -> Unit
) {
    androidx.compose.foundation.layout.FlowRow(
        modifier = modifier,
        horizontalArrangement = horizontalArrangement,
        verticalArrangement = verticalArrangement,
        content = content
    )
}
// ==========================================
// TAB 3: LEVELS (The Yogic Ladder)
// ==========================================

data class DhyanLevelModel(
    val title: String,
    val color: Color,
    val englishDesc: String,
    val hindiDesc: String
)

@Composable
fun DhyanLevelsTab() {
    val levels = listOf(
        DhyanLevelModel(
            "Level 0: Pratyāhāra (Withdrawal)",
            Color(0xFF4CAF50), // Green (Start)
            "Pratyahara is the bridge between the external world and the internal spirit. It literally means 'gathering towards'. Just as a tortoise withdraws its limbs into its shell upon sensing danger, the yogi withdraws the senses (sight, sound, touch) from their objects. It is not suppressing the senses, but detaching from them. Without this, meditation is impossible because the mind is constantly bombarded by sensory inputs. It is the mastery over the Indriyas. You are not fighting the noise; you are simply closing the windows of the mind to look inside. It is the transition from 'looking out' to 'looking in'.",
            "प्रत्याहार बाहरी दुनिया और आंतरिक आत्मा के बीच का सेतु है। इसका शाब्दिक अर्थ है 'प्रति+आहार' यानी इंद्रियों को उनके भोजन (विषयों) से दूर करना। जैसे कछुआ खतरा महसूस होने पर अपने अंगों को खोल में समेट लेता है, वैसे ही योगी इंद्रियों को अंतर्मुखी करता है। यह इंद्रियों का दमन नहीं, बल्कि उनसे वैराग्य है। इसके बिना ध्यान असंभव है क्योंकि मन लगातार बाहरी शोर से विचलित होता रहता है। यह मन की खिड़कियां बंद करने जैसा है ताकि आप भीतर देख सकें। यह 'बाहर देखने' से 'भीतर देखने' का संक्रमण है।"
        ),
        DhyanLevelModel(
            "Level 1: Dhāraṇā (Concentration)",
            Color(0xFFFFC107), // Yellow (Effort)
            "Dharana is the act of binding the mind to a single place, known as 'Desha-bandha'. This is often mistaken for meditation, but it is actually the *effort* to meditate. Here, the mind wanders constantly, and you must bring it back again and again to the object of focus (breath, mantra, or a flame). It is like training a wild puppy to sit; it runs away, and you gently bring it back. There is duality here: the person trying to focus and the object of focus. It requires willpower and discipline. Friction exists here because the mind resists being tamed.",
            "धारणा का अर्थ है मन को किसी एक स्थान या वस्तु पर बांधना, जिसे 'देश-बंध' कहते हैं। इसे अक्सर ध्यान समझ लिया जाता है, लेकिन वास्तव में यह ध्यान करने का 'प्रयास' है। यहाँ मन लगातार भटकता है, और आपको इसे बार-बार खींचकर केंद्र (श्वास, मंत्र, या ज्योति) पर लाना पड़ता है। यह एक जंगली पिल्ले को प्रशिक्षित करने जैसा है; वह भागता है, और आप उसे वापस लाते हैं। यहाँ द्वैत है: ध्यान करने वाला और ध्यान का विषय। इसमें इच्छाशक्ति और अनुशासन की आवश्यकता होती है। यहाँ घर्षण होता है क्योंकि मन वश में होने का विरोध करता है।"
        ),
        DhyanLevelModel(
            "Level 2: Dhyāna (Meditation)",
            Color(0xFFFF9800), // Orange (Flow)
            "When Dharana becomes effortless and continuous, it transforms into Dhyana. The scriptures describe this as 'Taila-dharavat'—like the flow of oil from one vessel to another, smooth and unbroken. There is no more fighting with the mind. You are no longer 'trying' to focus; you are simply 'in' focus. The observer and the object remain, but the distraction disappears. The body is often forgotten, and time seems to distort (an hour feels like minutes). It is a state of flow where the mind becomes quiet, vast, and laser-focused on the divine.",
            "जब धारणा प्रयास रहित और निरंतर हो जाती है, तो वह ध्यान में बदल जाती है। शास्त्र इसे 'तैल-धारावत' कहते हैं—जैसे तेल एक बर्तन से दूसरे बर्तन में बिना टूटे गिरता है। अब मन से कोई लड़ाई नहीं है। आप ध्यान केंद्रित करने की 'कोशिश' नहीं कर रहे हैं; आप बस ध्यान 'में' हैं। द्रष्टा और दृश्य रहते हैं, लेकिन भटकाव गायब हो जाता है। शरीर का भान अक्सर मिट जाता है, और समय का अनुभव बदल जाता है (एक घंटा मिनटों जैसा लगता है)। यह प्रवाह की अवस्था है जहाँ मन शांत, विशाल और परमात्मा पर एकाग्र हो जाता है।"
        ),
        DhyanLevelModel(
            "Level 3: Savikalpa Samādhi (Absorption)",
            Color(0xFF2196F3), // Blue (Depth)
            "In this stage, the meditator merges with the object of meditation. You are so absorbed that you lose awareness of your surroundings completely. However, a subtle seed (Vikalpa) of ego remains—you still know 'I am meditating' and 'I am feeling bliss'. It is a state of supreme ecstasy (Ananda) and clarity. The difference between the knower, the known, and the knowing blurs but doesn't vanish entirely. It is temporary; when you come out of it, you return to your normal personality, though purified and calmer.",
            "इस अवस्था में, ध्याता ध्यान की वस्तु के साथ विलीन हो जाता है। आप इतने तल्लीन हो जाते हैं कि आपको अपने परिवेश का पूरी तरह से विस्मरण हो जाता है। हालाँकि, अहंकार का एक सूक्ष्म बीज (विकल्प) शेष रहता है—आप अभी भी जानते हैं कि 'मैं ध्यान कर रहा हूँ' और 'मैं आनंद महसूस कर रहा हूँ'। यह परम आनंद और स्पष्टता की स्थिति है। ज्ञाता, ज्ञान और ज्ञेय के बीच का अंतर धुंधला हो जाता है लेकिन पूरी तरह से गायब नहीं होता है। यह अस्थायी है; जब आप इससे बाहर आते हैं, तो आप अपने सामान्य व्यक्तित्व में लौट आते हैं, हालांकि पहले से अधिक शांत होकर।"
        ),
        DhyanLevelModel(
            "Level 4: Nirvikalpa Samādhi (No-Mind)",
            Color(0xFF9C27B0), // Purple (Mystic)
            "This is the state of objectless absorption. There are no thoughts, no images, no mantra, and no 'I' sense. The drop has fallen into the ocean; who is there to say 'I exist'? It is not sleep, nor unconsciousness; it is super-consciousness. The mind stops completely (Chitta Vritti Nirodha). Karma and Samskaras (mental patterns) are burned here. There is no experience of bliss because there is no one left to experience it—only pure Existence-Consciousness (Sat-Chit). Words fail to describe this state as it is beyond the intellect.",
            "यह निर्विषय समाधि की अवस्था है। यहाँ न विचार हैं, न चित्र, न मंत्र, और न ही 'मैं' का भाव। बूंद समुद्र में गिर गई है; अब कौन कहेगा कि 'मेरा अस्तित्व है'? यह नींद नहीं है, न ही बेहोशी; यह अति-चेतना है। मन पूरी तरह रुक जाता है (चित्त वृत्ति निरोध)। कर्म और संस्कार यहाँ जल जाते हैं। यहाँ आनंद का अनुभव नहीं होता क्योंकि अनुभव करने वाला कोई नहीं बचता—केवल शुद्ध अस्तित्व-चेतना (सत-चित) शेष रहती है। शब्द इस स्थिति का वर्णन करने में विफल हैं क्योंकि यह बुद्धि से परे है।"
        ),
        DhyanLevelModel(
            "Level 5: Sahaja Samādhi (Natural State)",
            Color.Black, // Black/Void (Absolute)
            "This is the pinnacle of Yoga. Unlike other Samadhis which require closed eyes and seclusion, Sahaja Samadhi is permanent and natural. The yogi retains the realization of the Self while walking, talking, eating, or working. The 'I' is dead forever, replaced by universal consciousness. There is no going in or coming out of meditation; life itself becomes meditation. This is the state of a Jivanmukta (liberated while alive). The internal silence is so deafening that the noise of the marketplace cannot disturb it. You become the witness of the drama of life.",
            "यह योग का शिखर है। अन्य समाधियों के विपरीत जिनके लिए बंद आँखों और एकांत की आवश्यकता होती है, सहज समाधि स्थायी और स्वाभाविक है। योगी चलते, बोलते, खाते या काम करते समय भी आत्म-साक्षात्कार बनाए रखता है। 'मैं' हमेशा के लिए मर जाता है, और उसकी जगह सार्वभौमिक चेतना ले लेती है। ध्यान में जाने या बाहर आने जैसा कुछ नहीं है; जीवन ही ध्यान बन जाता है। यह जीवन्मुक्त (जीवित रहते हुए मुक्त) की अवस्था है। आंतरिक सन्नाटा इतना गहरा होता है कि बाजार का शोर भी उसे भंग नहीं कर सकता। आप जीवन के नाटक के साक्षी बन जाते हैं।"
        )
    )

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                Text(
                    "The Ladder of Awareness",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF37474F)
                )
                Text(
                    "From effort to effortlessness.",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    fontStyle = FontStyle.Italic
                )
            }
        }

        items(levels) { level ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, level.color.copy(alpha = 0.5f)),
                elevation = CardDefaults.cardElevation(2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(16.dp)) {
                    // Timeline/Dot indicator
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.width(20.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .clip(CircleShape)
                                .background(level.color)
                        )
                        // Vertical line visual
                        Box(
                            modifier = Modifier
                                .width(2.dp)
                                .height(180.dp) // Approximate height to stretch
                                .background(level.color.copy(alpha = 0.2f))
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = level.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = level.color
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = level.englishDesc,
                            fontSize = 14.sp,
                            color = Color.Black,
                            lineHeight = 20.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = level.hindiDesc,
                            fontSize = 14.sp,
                            color = Color.DarkGray,
                            lineHeight = 20.sp
                        )
                    }
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "🧩 One-Line Essence / सार",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF57F17),
                        fontSize = 16.sp
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color(0xFFF9A825))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Dhāraṇā", fontWeight = FontWeight.SemiBold)
                        Text("Effort (प्रयास)", color = Color.Gray)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Dhyāna", fontWeight = FontWeight.SemiBold)
                        Text("Flow (प्रवाह)", color = Color.Gray)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Samādhi", fontWeight = FontWeight.SemiBold)
                        Text("Disappearance (लय)", color = Color.Gray)
                    }
                }
            }
        }
    }
}
// ==========================================
// TAB 4: ASHTANGA YOGA (The Eight-Limbed Path)
// ==========================================

data class AshtangaModel(
    val number: String,
    val title: String,
    val sanskritTitle: String,
    val category: String, // "Bahiranga" (External) or "Antaranga" (Internal)
    val color: Color,
    val engDesc: String,
    val hindiDesc: String
)

@Composable
fun CultivationTab() {
    val ashtangaList = listOf(
        AshtangaModel(
            "1", "Yama", "यम (Social Discipline)", "Bahiranga (External)",
            Color(0xFFD32F2F),
            "Yama is the first limb and represents the moral restraints required for a yogi to live in society. It consists of five vows: Ahimsa (Non-violence), Satya (Truthfulness), Asteya (Non-stealing), Brahmacharya (Control of senses/energy), and Aparigraha (Non-hoarding). Without Yama, a yogi is like a leaking vessel; no matter how much energy you cultivate through meditation, it leaks out through bad behavior, lies, or violence. It ensures that the aspirant's mind is not agitated by guilt or conflict with others. It is the foundation of character building.",
            "यम पहला अंग है और यह समाज में रहने के लिए एक योगी के लिए आवश्यक नैतिक संयम का प्रतिनिधित्व करता है। इसमें पांच व्रत शामिल हैं: अहिंसा, सत्य, अस्तेय (चोरी न करना), ब्रह्मचर्य (इंद्रियों/ऊर्जा का नियंत्रण), और अपरिग्रह (संग्रह न करना)। यम के बिना, योगी एक लीक करने वाले बर्तन की तरह है; चाहे आप ध्यान के माध्यम से कितनी भी ऊर्जा पैदा करें, वह बुरे व्यवहार, झूठ या हिंसा के माध्यम से लीक हो जाती है। यह सुनिश्चित करता है कि साधक का मन अपराधबोध या दूसरों के साथ संघर्ष से उत्तेजित न हो। यह चरित्र निर्माण की नींव है।"
        ),
        AshtangaModel(
            "2", "Niyama", "नियम (Personal Discipline)", "Bahiranga (External)",
            Color(0xFFC2185B),
            "While Yama manages your relationship with the world, Niyama manages your relationship with yourself. It includes Saucha (Cleanliness of body and mind), Santosha (Contentment with what you have), Tapas (Austerity and discipline), Svadhyaya (Self-study/Scriptures), and Ishvara Pranidhana (Surrender to the Divine). Niyama creates the internal environment necessary for spiritual growth. For example, without Santosha, the mind is always hungry for more, making meditation impossible. It turns the body into a temple fit for the divine presence.",
            "जबकि यम दुनिया के साथ आपके संबंधों का प्रबंधन करता है, नियम आपके साथ आपके संबंधों का प्रबंधन करता है। इसमें शौच (शरीर और मन की पवित्रता), संतोष (जो आपके पास है उसमें संतुष्टि), तप (तपस्या और अनुशासन), स्वाध्याय (आत्म-अध्ययन/शास्त्र), और ईश्वर प्रणिधान (परमात्मा के प्रति समर्पण) शामिल हैं। नियम आध्यात्मिक विकास के लिए आवश्यक आंतरिक वातावरण बनाता है। उदाहरण के लिए, संतोष के बिना, मन हमेशा अधिक के लिए भूखा रहता है, जिससे ध्यान असंभव हो जाता है। यह शरीर को दैवीय उपस्थिति के लिए उपयुक्त मंदिर में बदल देता है।"
        ),
        AshtangaModel(
            "3", "Asana", "आसन (Posture)", "Bahiranga (External)",
            Color(0xFF7B1FA2),
            "Asana is not just physical exercise or gymnastics; Patanjali defines it as 'Sthiram Sukham Asanam' (Posture that is steady and comfortable). The goal is not to have a six-pack but to prepare the physical body to sit still for hours in meditation without pain or distraction. Every knot in the body corresponds to a knot in the mind. By untying physical stiffness through Asana, we release mental blockages. It balances the nervous system and the Prana flow, making the vehicle (body) ready for the high-voltage energy of Kundalini.",
            "आसन केवल शारीरिक व्यायाम या जिमनास्टिक नहीं है; पतंजलि इसे 'स्थिरम सुखम आसनम' (मुद्रा जो स्थिर और आरामदायक हो) के रूप में परिभाषित करते हैं। लक्ष्य सिक्स-पैक बनाना नहीं है, बल्कि भौतिक शरीर को बिना दर्द या भटकाव के घंटों ध्यान में बैठने के लिए तैयार करना है। शरीर की हर गांठ मन की एक गांठ से जुड़ी होती है। आसन के माध्यम से शारीरिक कठोरता को खोलकर, हम मानसिक अवरोधों को दूर करते हैं। यह तंत्रिका तंत्र और प्राण प्रवाह को संतुलित करता है, जिससे वाहन (शरीर) कुंडलिनी की उच्च-वोल्टेज ऊर्जा के लिए तैयार हो जाता है।"
        ),
        AshtangaModel(
            "4", "Pranayama", "प्राणायाम (Breath Control)", "Bahiranga (External)",
            Color(0xFF512DA8),
            "Pranayama is the bridge between the body and the mind. 'Prana' means vital energy, and 'Ayama' means extension or control. The mind is like a kite, and the breath is the string; if you control the string, you control the kite. When the breath is irregular, the mind is wavering; when the breath is still, the mind is still. Techniques like Nadi Shodhana cleanse the energy channels (Nadis), removing blockages that prevent higher consciousness. It is the friction that ignites the internal fire (Agni) needed for purification.",
            "प्राणायाम शरीर और मन के बीच का सेतु है। 'प्राण' का अर्थ है महत्वपूर्ण ऊर्जा, और 'आयाम' का अर्थ है विस्तार या नियंत्रण। मन पतंग की तरह है, और सांस धागा है; यदि आप धागे को नियंत्रित करते हैं, तो आप पतंग को नियंत्रित करते हैं। जब सांस अनियमित होती है, तो मन डगमगाता है; जब सांस स्थिर होती है, तो मन स्थिर होता है। नाड़ी शोधन जैसी तकनीकें ऊर्जा चैनलों (नाड़ियों) को शुद्ध करती हैं, उन रुकावटों को दूर करती हैं जो उच्च चेतना को रोकती हैं। यह वह घर्षण है जो शुद्धि के लिए आवश्यक आंतरिक अग्नि को प्रज्वलित करता है।"
        ),
        AshtangaModel(
            "5", "Pratyahara", "प्रत्याहार (Withdrawal of Senses)", "Transition Bridge",
            Color(0xFF303F9F),
            "Pratyahara marks the shift from external yoga to internal yoga. It means withdrawing the senses from their external objects, much like a tortoise withdraws its limbs into its shell. In our modern world, we are constantly bombarded by sensory inputs (phones, noise, visuals). Pratyahara is the ability to disconnect from this noise at will. Without this, the energy flows outward and is wasted. When perfected, the yogi can hear sound but not be disturbed by it, see things but not react to them. It conserves the energy needed for deep focus.",
            "प्रत्याहार बाहरी योग से आंतरिक योग में बदलाव का प्रतीक है। इसका अर्थ है इंद्रियों को उनकी बाहरी वस्तुओं से हटाना, ठीक वैसे ही जैसे कछुआ अपने अंगों को अपने खोल में वापस ले लेता है। हमारी आधुनिक दुनिया में, हम लगातार संवेदी इनपुट (फोन, शोर, दृश्य) से घिरे रहते हैं। प्रत्याहार अपनी मर्जी से इस शोर से अलग होने की क्षमता है। इसके बिना, ऊर्जा बाहर की ओर बहती है और बर्बाद हो जाती है। जब यह सिद्ध हो जाता है, तो योगी ध्वनि सुन सकता है लेकिन उससे परेशान नहीं होता, चीजें देख सकता है लेकिन उन पर प्रतिक्रिया नहीं करता। यह गहरे ध्यान के लिए आवश्यक ऊर्जा को संरक्षित करता है।"
        ),
        AshtangaModel(
            "6", "Dharana", "धारणा (Concentration)", "Antaranga (Internal)",
            Color(0xFF1976D2),
            "Dharana is the binding of the mind to a single place, object, or sound (Desha-bandha). It is the stage of 'Effort'. The mind naturally wants to run everywhere; Dharana is the discipline of bringing it back again and again to the focal point (e.g., the breath, a flame, or a mantra). It is unidirectional focus. Think of it as a flashlight: normally, light is scattered (bulb), but in Dharana, you focus it into a beam. This intense concentration generates mental heat (Tapas) that burns away distracting thoughts.",
            "धारणा मन को एक ही स्थान, वस्तु या ध्वनि (देश-बंध) से बांधना है। यह 'प्रयास' का चरण है। मन स्वाभाविक रूप से हर जगह भागना चाहता है; धारणा इसे बार-बार केंद्र बिंदु (जैसे, श्वास, लौ, या मंत्र) पर वापस लाने का अनुशासन है। यह एकदिशीय फोकस है। इसे एक टॉर्च के रूप में सोचें: आम तौर पर, प्रकाश बिखरा हुआ होता है (बल्ब), लेकिन धारणा में, आप इसे एक बीम में केंद्रित करते हैं। यह तीव्र एकाग्रता मानसिक गर्मी (तप) उत्पन्न करती है जो विचलित करने वाले विचारों को जला देती है।"
        ),
        AshtangaModel(
            "7", "Dhyana", "ध्यान (Meditation)", "Antaranga (Internal)",
            Color(0xFF0288D1),
            "Dhyana is the state where the flow of concentration becomes effortless and unbroken. If Dharana is like individual drops of water falling, Dhyana is like the continuous flow of oil ('Taila-dharavat'). There is no more struggle to focus; the mind is simply absorbed in the object. The duality of 'I am trying to meditate' disappears, and only the observation remains. The body is often forgotten in this stage. It is a state of deep peace and expanded awareness, where the chattering mind is finally silenced.",
            "ध्यान वह अवस्था है जहाँ एकाग्रता का प्रवाह सहज और अखंड हो जाता है। यदि धारणा पानी की अलग-अलग बूंदों के गिरने जैसी है, तो ध्यान तेल के निरंतर प्रवाह ('तैल-धारावत') जैसा है। ध्यान केंद्रित करने के लिए अब कोई संघर्ष नहीं है; मन बस वस्तु में लीन है। 'मैं ध्यान करने की कोशिश कर रहा हूँ' का द्वंद्व गायब हो जाता है, और केवल अवलोकन रह जाता है। इस अवस्था में शरीर अक्सर विस्मृत हो जाता है। यह गहरी शांति और विस्तृत चेतना की स्थिति है, जहाँ बकबक करने वाला मन आखिरकार शांत हो जाता है।"
        ),
        AshtangaModel(
            "8", "Samadhi", "समाधि (Absorption)", "Antaranga (Internal)",
            Color(0xFF0097A7),
            "Samadhi is the pinnacle of the yogic path, where the meditator, the act of meditation, and the object of meditation merge into one (Unity). The ego ('I-ness') dissolves completely. It is not sleep or unconsciousness, but a state of hyper-consciousness where truth is perceived directly without the filter of the mind. In this state, the seed of Karma is burned, and the soul realizes its true nature (Sat-Chit-Ananda). It is the return of the drop to the ocean. The journey ends here.",
            "समाधि योग पथ का शिखर है, जहाँ ध्याता, ध्यान की क्रिया और ध्यान की वस्तु एक (एकता) में विलीन हो जाती हैं। अहंकार ('मैं-पन') पूरी तरह से विलीन हो जाता है। यह नींद या बेहोशी नहीं है, बल्कि अति-चेतना की स्थिति है जहाँ सत्य को मन के फिल्टर के बिना सीधे देखा जाता है। इस अवस्था में, कर्म का बीज जल जाता है, और आत्मा अपने वास्तविक स्वरूप (सत-चित-आनंद) को महसूस करती है। यह बूंद की समुद्र में वापसी है। यात्रा यहाँ समाप्त होती है।"
        )
    )

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // --- Header Section ---
        item {
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                Text(
                    "Ashtāṅga Yoga (The 8 Limbs)",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF37474F)
                )
                Text(
                    "The Systematic Path by Sage Patanjali",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    fontStyle = FontStyle.Italic
                )
            }
        }

        // --- The 8 Limbs List ---
        items(ashtangaList) { item ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp),
                border = BorderStroke(1.dp, item.color.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(16.dp)) {
                    // Number Circle
                    Surface(
                        shape = CircleShape,
                        color = item.color,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = item.number,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        // Title Row
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = item.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = item.color
                            )
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = item.color.copy(alpha = 0.1f)
                            ) {
                                Text(
                                    text = item.category,
                                    fontSize = 10.sp,
                                    color = item.color,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Text(
                            text = item.sanskritTitle,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Gray
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = item.engDesc,
                            fontSize = 14.sp,
                            lineHeight = 20.sp,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = item.hindiDesc,
                            fontSize = 14.sp,
                            lineHeight = 20.sp,
                            color = Color.DarkGray
                        )
                    }
                }
            }
        }

        // --- Summary Card ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Black),
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "🧠 The Essence (सार)",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "1-5 (Bahiranga) prepare the vehicle (Body/Mind).",
                        color = Color.LightGray,
                        fontSize = 13.sp
                    )
                    Text(
                        "6-8 (Antaranga) is the actual journey of the soul.",
                        color = Color(0xFFFFC107),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "There are no shortcuts. Skipping Yama/Niyama makes the later stages dangerous.",
                        color = Color.LightGray,
                        fontSize = 13.sp,
                        fontStyle = FontStyle.Italic
                    )
                }
            }
        }
    }
}
// ==========================================
// TAB 5: CHAKRA SAFETY (Detailed Guidelines)
// ==========================================

data class ChakraSafetyModel(
    val name: String,
    val hindiName: String,
    val englishDesc: String,
    val hindiDesc: String
)

@Composable
fun ChakraSafetyTab() {
    val chakraSafetyList = listOf(
        ChakraSafetyModel(
            "1️⃣ Mūlādhāra (Root)",
            "मूलाधार (जड़)",
            "Safety for the Root Chakra lies in 'Grounding'. Do not attempt to visualize energy shooting upwards if you are financially unstable, fearful, or struggle with anxiety. The goal here is not power, but stability. If the foundation shakes, the entire spiritual tower collapses. A safe practice involves walking barefoot on grass (Earthing), eating root vegetables, and maintaining a strict daily routine. Avoid intense fasting or sleep deprivation, as these unbalance the root. Focus on the affirmation 'I am safe'. Without a strong root, high spiritual experiences can lead to dissociation or psychosis.",
            "मूलाधार चक्र के लिए सुरक्षा 'अर्थिंग' या जमीन से जुड़ने में निहित है। यदि आप आर्थिक रूप से अस्थिर हैं, भयभीत हैं, या चिंता से संघर्ष कर रहे हैं, तो ऊर्जा को ऊपर की ओर ले जाने की कल्पना न करें। यहाँ लक्ष्य शक्ति नहीं, बल्कि स्थिरता है। यदि नींव हिलती है, तो पूरी आध्यात्मिक मीनार ढह जाती है। सुरक्षित अभ्यास में घास पर नंगे पैर चलना, कंद-मूल सब्जियां खाना और एक सख्त दिनचर्या बनाए रखना शामिल है। तीव्र उपवास या नींद की कमी से बचें, क्योंकि ये जड़ को असंतुलित करते हैं। 'मैं सुरक्षित हूं' प्रतिज्ञा पर ध्यान दें। मजबूत जड़ के बिना, उच्च आध्यात्मिक अनुभव वास्तविकता से अलगाव या मनोविकृति का कारण बन सकते हैं।"
        ),
        ChakraSafetyModel(
            "2️⃣ Svādhiṣṭhāna (Sacral)",
            "स्वाधिष्ठान (त्रिक)",
            "This is the seat of the subconscious mind, creativity, and suppressed desires. The danger here involves getting trapped in sexual fantasies or overwhelming guilt. Safe practice requires channeling this fluid energy into creative expression like painting, dancing, or writing, rather than repression. Do not practice aggressive breath retention (Kumbhaka) focused here without a Guru, as it can dangerously amplify lust or anger. The element is Water; learn to flow rather than fight your emotions. Healing past trauma and guilt is the key to safety here. A balanced sacral chakra allows you to enjoy life's pleasures without addiction.",
            "यह अवचेतन मन, रचनात्मकता और दबी हुई इच्छाओं का स्थान है। यहाँ खतरा यौन कल्पनाओं या अत्यधिक अपराधबोध में फंसने का है। सुरक्षित अभ्यास के लिए इस तरल ऊर्जा को दमन के बजाय पेंटिंग, नृत्य या लेखन जैसी रचनात्मक अभिव्यक्ति में प्रसारित करने की आवश्यकता होती है। गुरु के बिना यहाँ केंद्रित आक्रामक श्वास प्रतिधारण (कुंभक) का अभ्यास न करें, क्योंकि यह कामुकता या क्रोध को खतरनाक रूप से बढ़ा सकता है। तत्व जल है; अपनी भावनाओं से लड़ने के बजाय बहना सीखें। पिछले आघात और अपराधबोध को ठीक करना यहाँ सुरक्षा की कुंजी है। एक संतुलित स्वाधिष्ठान आपको व्यसन के बिना जीवन के सुखों का आनंद लेने की अनुमति देता है।"
        ),
        ChakraSafetyModel(
            "3️⃣ Maṇipūra (Navel)",
            "मणिपुर (नाभि)",
            "The Manipura is the Fire Center (Agni) governing digestion and the ego. Unsafe practice leads to arrogance, acidity, aggression, and a controlling nature. To practice safely, one must cultivate discipline (Tapas) and Karma Yoga (selfless work) to burn the ego's impurities. Avoid extremely spicy foods and heated arguments while working on this chakra. Focus on building 'quiet confidence' rather than dominance over others. If you feel heat rising uncontrollably in the body, stop immediately and drink cool water. The goal is to gain the power to change oneself, not to force one's will upon others.",
            "मणिपुर अग्नि केंद्र है जो पाचन और अहंकार को नियंत्रित करता है। असुरक्षित अभ्यास से अहंकार, अम्लता, आक्रामकता और दूसरों को नियंत्रित करने का स्वभाव पैदा होता है। सुरक्षित रूप से अभ्यास करने के लिए, अहंकार की अशुद्धियों को जलाने के लिए अनुशासन (तप) और कर्म योग (निस्वार्थ सेवा) विकसित करना चाहिए। इस चक्र पर काम करते समय अत्यधिक मसालेदार भोजन और तीखी बहस से बचें। दूसरों पर प्रभुत्व के बजाय 'शांत आत्मविश्वास' बनाने पर ध्यान दें। यदि आपको शरीर में अनियंत्रित रूप से गर्मी बढ़ती हुई महसूस हो, तो तुरंत रुकें और ठंडा पानी पिएं। लक्ष्य खुद को बदलने की शक्ति प्राप्त करना है, दूसरों पर अपनी इच्छा थोपना नहीं।"
        ),
        ChakraSafetyModel(
            "4️⃣ Anāhata (Heart)",
            "अनाहत (हृदय)",
            "The Heart Chakra is the bridge between the lower instincts and higher consciousness. The danger here is excessive emotionality, attachment, or 'caretaker burnout'. Safe practice involves practicing forgiveness and gratitude daily. Do not force feelings of universal love; instead, work on letting go of grief and hatred. Pranayama should be gentle, rhythmic, and never forced. If you feel chest pain, palpitations, or intense sadness, consult a doctor and stop the practice. True safety comes from realizing the divine resides in all beings, but you must maintain healthy boundaries to protect your energy.",
            "हृदय चक्र निचली प्रवृत्ति और उच्च चेतना के बीच का पुल है। यहाँ खतरा अत्यधिक भावुकता, आसक्ति, या दूसरों का ख्याल रखते-रखते खुद को थका देने का है। सुरक्षित अभ्यास में प्रतिदिन क्षमा और कृतज्ञता का अभ्यास करना शामिल है। सार्वभौमिक प्रेम की भावनाओं को जबरदस्ती न थोपें; इसके बजाय, दुःख और घृणा को छोड़ने पर काम करें। प्राणायाम कोमल, लयबद्ध होना चाहिए, और कभी भी जबरदस्ती नहीं होना चाहिए। यदि आपको सीने में दर्द, घबराहट या तीव्र उदासी महसूस हो, तो डॉक्टर से सलाह लें और अभ्यास रोक दें। सच्ची सुरक्षा यह महसूस करने से आती है कि परमात्मा सभी प्राणियों में निवास करता है, लेकिन अपनी ऊर्जा की रक्षा के लिए आपको स्वस्थ सीमाएं बनाए रखनी चाहिए।"
        ),
        ChakraSafetyModel(
            "5️⃣ Viśuddha (Throat)",
            "विशुद्ध (कंठ)",
            "Visuddha is the center of truth and purification. Blockages here manifest as thyroid issues, fear of speaking, or habitual lying. Safe practice involves chanting mantras (Japa), singing, and speaking only the truth. Avoid shouting, harsh speech, or gossip, as these damage the subtle nadis of the throat. The danger lies in 'spiritual ego'—preaching wisdom you have not yet realized yourself. Listen more than you speak. When purified, this chakra acts like a filter, neutralizing the 'poison' of negativity from the environment, much like Lord Shiva holding the Halahala poison in his throat.",
            "विशुद्ध सत्य और शुद्धि का केंद्र है। यहाँ रुकावटें थायराइड की समस्याओं, बोलने के डर या आदतन झूठ बोलने के रूप में प्रकट होती हैं। सुरक्षित अभ्यास में मंत्रों का जाप (जप), गायन और केवल सत्य बोलना शामिल है। चिल्लाने, कठोर भाषण या गपशप से बचें, क्योंकि ये गले की सूक्ष्म नाड़ियों को नुकसान पहुँचाते हैं। खतरा 'आध्यात्मिक अहंकार' में है—उस ज्ञान का उपदेश देना जिसे आपने अभी तक खुद महसूस नहीं किया है। बोलने से ज्यादा सुनें। जब यह शुद्ध हो जाता है, तो यह चक्र एक फिल्टर की तरह कार्य करता है, जो पर्यावरण से नकारात्मकता के 'विष' को बेअसर करता है, जैसे भगवान शिव अपने गले में हलाहल विष धारण करते हैं।"
        ),
        ChakraSafetyModel(
            "6️⃣ Ājñā (Brow)",
            "आज्ञा (भौं)",
            "The Third Eye is the seat of intuition and command. DANGER: Do not concentrate forcefully on this point without a Guru; it can lead to severe headaches, migraines, insomnia, or hallucinations. Safe practice involves 'Witness Consciousness' (Sakshi Bhav)—simply watching thoughts come and go without attachment. Do not seek psychic powers (Siddhis) or clairvoyance, as these are distractions. Focus on clarity of mind. If pressure builds up in the head, rub the forehead and shift focus to the tip of the nose. This center commands the lower chakras; mental clarity solves physical problems.",
            "तीसरी आंख अंतर्ज्ञान और आदेश का स्थान है। खतरा: गुरु के बिना इस बिंदु पर जबरदस्ती ध्यान केंद्रित न करें; इससे गंभीर सिरदर्द, माइग्रेन, अनिद्रा या मतिभ्रम हो सकता है। सुरक्षित अभ्यास में 'साक्षी भाव' शामिल है—बस विचारों को बिना किसी लगाव के आते और जाते देखना। मानसिक शक्तियों (सिद्धियों) या दूरदर्शिता की तलाश न करें, क्योंकि ये केवल भटकाव हैं। मन की स्पष्टता पर ध्यान दें। यदि सिर में दबाव बनता है, तो माथे को रगड़ें और ध्यान को नाक की नोक पर ले जाएं। यह केंद्र निचले चक्रों को आदेश देता है; मानसिक स्पष्टता शारीरिक समस्याओं को हल करती है।"
        ),
        ChakraSafetyModel(
            "7️⃣ Sahasrāra (Crown)",
            "सहस्रार (शीर्ष)",
            "Sahasrara is the door to the infinite. There is no 'doing' here, only surrender. Never try to force this open through visualization; it opens by grace when the other chakras are balanced. Trying to push energy here prematurely can cause dissociation, loss of identity, or a mental breakdown. The only safe practice is silence and prayer. Let go of the desire to achieve anything or be special. It is the realm of pure being. When the fruit is ripe, it falls; similarly, when the nervous system is ready, enlightenment happens naturally. Be a hollow bamboo and let the divine play its tune.",
            "सहस्रार अनंत का द्वार है। यहाँ कोई 'करना' नहीं है, केवल समर्पण है। विज़ुअलाइज़ेशन के माध्यम से इसे जबरदस्ती खोलने की कोशिश कभी न करें; जब अन्य चक्र संतुलित होते हैं तो यह कृपा से खुलता है। समय से पहले यहाँ ऊर्जा को धकेलने की कोशिश करने से अलगाव, पहचान की हानि या मानसिक संतुलन बिगड़ सकता है। एकमात्र सुरक्षित अभ्यास मौन और प्रार्थना है। कुछ भी हासिल करने या विशेष बनने की इच्छा को छोड़ दें। यह शुद्ध अस्तित्व का क्षेत्र है। जब फल पक जाता है, तो वह गिर जाता है; इसी तरह, जब तंत्रिका तंत्र तैयार होता है, तो आत्मज्ञान स्वाभाविक रूप से होता है। एक खोखली बांसुरी बनें और परमात्मा को अपनी धुन बजाने दें।"
        )
    )

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // --- SECTION 1: WARNING CARD ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
                border = BorderStroke(1.dp, Color.Red.copy(alpha = 0.5f)),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = Color.Red)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "WARNING: Can One Do It Alone?",
                            fontWeight = FontWeight.Bold,
                            color = Color.Red,
                            fontSize = 18.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Attempting to force the Kundalini energy upward without the guidance of a realized Guru is like playing with high-voltage electricity without insulation. The nervous system must be prepared through years of ethical living (Yama/Niyama) and physical purification (Hatha Yoga). Premature awakening can lead to 'Kundalini Syndrome,' characterized by tremors, burning sensations, psychosis, and detachment from reality. It is strictly advised to avoid aggressive breath retention (Kumbhaka) or intense visualization of fire in the spine if doing self-practice.",
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = Color.Red.copy(alpha = 0.2f))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "एक सिद्ध गुरु के मार्गदर्शन के बिना कुंडलिनी ऊर्जा को ऊपर की ओर ले जाने का प्रयास करना बिना इन्सुलेशन के हाई-वोल्टेज बिजली के साथ खेलने जैसा है। तंत्रिका तंत्र को वर्षों के नैतिक जीवन (यम/नियम) और शारीरिक शुद्धि (हठ योग) के माध्यम से तैयार किया जाना चाहिए। समय से पहले जागृति 'कुंडलिनी सिंड्रोम' का कारण बन सकती है, जिसमें कंपन, जलन, मनोविकृति और वास्तविकता से अलगाव शामिल है। यदि स्वयं अभ्यास कर रहे हैं तो आक्रामक सांस प्रतिधारण (कुंभक) या रीढ़ में आग की तीव्र कल्पना से बचने की सख्त सलाह दी जाती है।",
                        fontSize = 14.sp,
                        color = Color.DarkGray
                    )
                }
            }
        }

        item {
            Text(
                "Safe Practice Guide (Traditional)",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color(0xFF2E7D32),
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        // --- SECTION 2: CHAKRA LIST ---
        items(chakraSafetyList) { chakra ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp),
                border = BorderStroke(0.5.dp, Color.LightGray)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = chakra.name,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF1565C0)
                    )
                    Text(
                        text = chakra.hindiName,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = chakra.englishDesc,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = chakra.hindiDesc,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        color = Color.DarkGray
                    )
                }
            }
        }

        // --- SECTION 3: SEQUENCE CARD ---
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                border = BorderStroke(1.dp, Color(0xFF1565C0).copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🧘 The Real Sequence / असली क्रम",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1565C0),
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "The authentic spiritual path follows a strict sequence: Character (Yamas/Niyamas) → Body (Asana) → Breath (Pranayama) → Senses (Pratyahara) → Concentration (Dharana) → Meditation (Dhyana) → Absorption (Samadhi). Skipping the foundation of character and rushing to energy practices is dangerous. It builds a 'spiritual ego' where one feels superior to others. The goal is not to become a god-like figure with superpowers, but to become a humble, loving, and peaceful human being.",
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "प्रामाणिक आध्यात्मिक मार्ग एक सख्त क्रम का पालन करता है: चरित्र (यम/नियम) → शरीर (आसन) → श्वास (प्राणायाम) → इंद्रियां (प्रत्याहार) → एकाग्रता (धारणा) → ध्यान (ध्यान) → समाधि। चरित्र की नींव को छोड़ना और ऊर्जा प्रथाओं की ओर भागना खतरनाक है। यह एक 'आध्यात्मिक अहंकार' बनाता है जहां कोई दूसरों से श्रेष्ठ महसूस करता है। लक्ष्य महाशक्तियों के साथ भगवान जैसा आंकड़ा बनना नहीं है, बल्कि एक विनम्र, प्यार करने वाला और शांतिपूर्ण इंसान बनना है।",
                        fontSize = 14.sp,
                        color = Color.DarkGray
                    )
                }
            }
        }
    }
}

data class DhyanPoint(val icon: ImageVector, val title: String, val description: String)