package com.brahmanda.ui.screens.kalpa

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import java.text.NumberFormat
import java.util.Locale
import com.brahmanda.R


// =====================================================
// 1. THEME & COLORS (Light Cosmic Theme)
// =====================================================

private val MainBg = Color.White
private val SurfaceBg = Color(0xFFF8F9FA)      // Very light gray for contrast
private val TimeGold = Color(0xFFF57F17)       // Darker Gold for visibility on white
private val NebulaPurple = Color(0xFF6200EA)   // Deep Purple
private val StarBlue = Color(0xFF0277BD)       // Strong Blue
private val TextBlack = Color(0xFF212121)
private val TextGray = Color(0xFF757575)

// =====================================================
// 2. DATA MODELS
// =====================================================

enum class TimeScale { MICRO, MACRO, DIVINE }

data class TimeEntry(
    val id: Int,
    val titleEn: String,
    val titleHi: String,
    val scale: TimeScale,
    val durationEn: String,
    val durationHi: String,
    val detailsEn: String,
    val detailsHi: String,
    val icon: ImageVector
)

// =====================================================
// 3. REPOSITORY (TIME UNITS - MICRO TO MACRO)
// =====================================================

private val timeList = listOf(

    // --- 1. YUGA CYCLE ---
    TimeEntry(
        id = 1,
        titleEn = "Chatur-Yuga (Maha-Yuga)",
        titleHi = "चतुर्युग (महायुग)",
        scale = TimeScale.DIVINE,
        durationEn = "4.32 Million Human Years",
        durationHi = "४३.२ लाख मानव वर्ष",
        icon = Icons.Default.Timelapse,
        detailsEn = """
            • A Maha-Yuga is the fundamental cycle of cosmic history, consisting of four ages: Satya, Treta, Dvapara, and Kali.
            • These four ages rotate just like the four seasons, each bringing a decline in righteousness (Dharma).
            • The ratio of the Yugas is 4:3:2:1. As time progresses, the lifespan, memory, and physical strength of humans decrease.
            • In Satya Yuga, Dharma stands on four legs (Austery, Cleanliness, Mercy, Truth). In Kali, only Truth remains, standing on one leg.
            • One cycle of these four Yugas takes 4,320,000 human years.
            • There are 1,000 such Maha-Yugas in a single day of Brahma (Kalpa).
            • We are currently in the 28th Kali Yuga of the 7th Manvantara of the current day of Brahma.
            • The transition between Yugas is marked by 'Sandhyas' (twilight periods) where civilization resets.
            • At the end of a Maha-Yuga, there is no total destruction, but often a partial reset of civilization.
            • It represents the cyclical nature of time; history repeats itself eternally.
        """.trimIndent(),
        detailsHi = """
            • महायुग ब्रह्मांडीय इतिहास का मूल चक्र है, जिसमें चार युग होते हैं: सत्य, त्रेता, द्वापर और कलि।
            • ये चार युग चार ऋतुओं की तरह घूमते हैं, जिनमें से प्रत्येक में धर्म (नेकी) में गिरावट आती है।
            • युगों का अनुपात ४:३:२:१ है। जैसे-जैसे समय बीतता है, मनुष्यों की आयु, स्मृति और शारीरिक शक्ति कम होती जाती है।
            • सत्य युग में धर्म चार पैरों (तपस्या, पवित्रता, दया, सत्य) पर खड़ा होता है। कलियुग में केवल सत्य ही शेष रहता है, जो एक पैर पर खड़ा होता है।
            • इन चार युगों का एक चक्र ४३,२०,००० मानव वर्षों का होता है।
            • ब्रह्मा के एक दिन (कल्प) में ऐसे १,००० महायुग होते हैं।
            • हम वर्तमान में ब्रह्मा के वर्तमान दिन के ७वें मन्वंतर के २८वें कलियुग में हैं।
            • युगों के बीच के संक्रमण को 'संध्या' (गोधूलि काल) द्वारा चिह्नित किया जाता है जहाँ सभ्यता रीसेट होती है।
            • महायुग के अंत में, कोई पूर्ण विनाश नहीं होता है, लेकिन अक्सर सभ्यता का आंशिक रीसेट होता है।
            • यह समय की चक्रीय प्रकृति का प्रतिनिधित्व करता है; इतिहास अनंत काल तक खुद को दोहराता है।
        """.trimIndent()
    ),

    // --- 2. SATYA YUGA ---
    TimeEntry(
        id = 2,
        titleEn = "Satya Yuga (Golden Age)",
        titleHi = "सत्य युग",
        scale = TimeScale.DIVINE,
        durationEn = "1,728,000 Years",
        durationHi = "१७,२८,००० वर्ष",
        icon = Icons.Default.BrightnessHigh,
        detailsEn = """
            • Satya Yuga (also called Krita Yuga) is the age of truth and perfection.
            • The average human lifespan in this era is 100,000 years.
            • Humans in this age are self-satisfied, merciful, friendly to all, and peaceful. They are mostly Yogis.
            • There is no envy, hatred, or vanity. Dharma stands on all four legs.
            • The prescribed spiritual practice (Yuga-Dharma) is intense meditation (Dhyana) on Lord Vishnu.
            • It is described as the 'Golden Age' where the earth produces abundantly without hard labor.
            • Notable Avatars: Matsya, Kurma, Varaha, and Narasimha appeared during the Satya Yugas of past cycles.
            • The color associated with the Lord in this Yuga is White (Shukla).
            • Mental communication (telepathy) is common, and there is no need for written language.
            • Towards the end of this Yuga, pride enters the mind, leading to the next age.
        """.trimIndent(),
        detailsHi = """
            • सत्य युग (जिसे कृत युग भी कहा जाता है) सत्य और पूर्णता का युग है।
            • इस युग में औसत मानव जीवन काल १,००,००० वर्ष है।
            • इस युग के मनुष्य आत्म-संतुष्ट, दयालु, सभी के प्रति मित्रवत और शांत होते हैं। वे अधिकतर योगी होते हैं।
            • कोई ईर्ष्या, घृणा या अहंकार नहीं है। धर्म चारों चरणों पर खड़ा रहता है।
            • निर्धारित आध्यात्मिक अभ्यास (युग-धर्म) भगवान विष्णु का गहन ध्यान (ध्यान) है।
            • इसे 'स्वर्ण युग' के रूप में वर्णित किया गया है जहाँ पृथ्वी बिना कड़ी मेहनत के प्रचुर मात्रा में उत्पादन करती है।
            • उल्लेखनीय अवतार: मत्स्य, कूर्म, वराह और नरसिंह पिछले चक्रों के सत्य युगों के दौरान प्रकट हुए।
            • इस युग में भगवान से जुड़ा रंग सफेद (शुक्ल) है।
            • मानसिक संचार (टेलीपैथी) आम है, और लिखित भाषा की कोई आवश्यकता नहीं है।
            • इस युग के अंत की ओर, मन में गर्व प्रवेश करता है, जो अगले युग की ओर ले जाता है।
        """.trimIndent()
    ),

    // --- 3. TRETA YUGA ---
    TimeEntry(
        id = 3,
        titleEn = "Treta Yuga (Silver Age)",
        titleHi = "त्रेता युग",
        scale = TimeScale.DIVINE,
        durationEn = "1,296,000 Years",
        durationHi = "१२,९६,००० वर्ष",
        icon = Icons.Default.LocalFireDepartment,
        detailsEn = """
            • In Treta Yuga, virtue diminishes by one quarter. Dharma stands on three legs (Truth, Mercy, Cleanliness).
            • The average human lifespan decreases to 10,000 years.
            • People become more passionate and ritualistic. The primary spiritual process is elaborate Fire Sacrifices (Yajna).
            • The social structure of Varna (Caste) and Ashrama becomes strictly defined.
            • The Lord appears in a Reddish color (Rakta).
            • The most famous Avatar of this age is Lord Rama, who established the ideal kingdom (Rama Rajya).
            • Lord Vamana and Parashurama also appeared in this era.
            • Vice begins to creep in; theft, lying, and violence appear for the first time.
            • Kings rule with great power but strictly follow the advice of the Sages (Brahmins).
            • It is the age of great rituals, where gold and ghee are used abundantly in worship.
        """.trimIndent(),
        detailsHi = """
            • त्रेता युग में पुण्य एक चौथाई कम हो जाता है। धर्म तीन चरणों (सत्य, दया, पवित्रता) पर खड़ा होता है।
            • औसत मानव जीवन काल घटकर १०,००० वर्ष रह जाता है।
            • लोग अधिक भावुक और कर्मकांडी हो जाते हैं। प्राथमिक आध्यात्मिक प्रक्रिया विस्तृत अग्नि यज्ञ है।
            • वर्ण (जाति) और आश्रम की सामाजिक संरचना सख्ती से परिभाषित हो जाती है।
            • भगवान लाल रंग (रक्त) में प्रकट होते हैं।
            • इस युग के सबसे प्रसिद्ध अवतार भगवान राम हैं, जिन्होंने आदर्श राज्य (राम राज्य) की स्थापना की।
            • भगवान वामन और परशुराम भी इसी युग में प्रकट हुए थे।
            • बुराई रेंगने लगती है; चोरी, झूठ और हिंसा पहली बार दिखाई देती है।
            • राजा बड़ी शक्ति के साथ शासन करते हैं लेकिन ऋषियों (ब्राह्मणों) की सलाह का सख्ती से पालन करते हैं।
            • यह महान अनुष्ठानों का युग है, जहाँ पूजा में सोने और घी का प्रचुर मात्रा में उपयोग किया जाता है।
        """.trimIndent()
    ),

    // --- 4. DVAPARA YUGA ---
    TimeEntry(
        id = 4,
        titleEn = "Dvapara Yuga (Bronze Age)",
        titleHi = "द्वापर युग",
        scale = TimeScale.DIVINE,
        durationEn = "864,000 Years",
        durationHi = "८,६४,००० वर्ष",
        icon = Icons.Default.TempleHindu,
        detailsEn = """
            • In Dvapara Yuga, virtue and religion are halved. Dharma stands on two legs (Truth and Mercy).
            • The average human lifespan reduces to 1,000 years.
            • Disease, desire, and dissatisfaction increase significantly among the population.
            • The prescribed spiritual path is Temple Worship (Archana) and deity worship.
            • The Vedas are divided into four parts by Vyasadeva to make them easier to understand.
            • The Lord appears in a dark blue/blackish color (Shyama).
            • Lord Krishna and Balarama appeared at the very end of this Yuga.
            • The great Mahabharata war took place, marking the transition into Kali Yuga.
            • People are noble but ambitious; great empires rise and fall through complex politics.
            • The knowledge of the Vedas begins to fade, requiring written texts for the first time.
        """.trimIndent(),
        detailsHi = """
            • द्वापर युग में पुण्य और धर्म आधे रह जाते हैं। धर्म दो चरणों (सत्य और दया) पर खड़ा होता है।
            • औसत मानव जीवन काल घटकर १,००० वर्ष रह जाता है।
            • जनसंख्या के बीच बीमारी, इच्छा और असंतोष काफी बढ़ जाता है।
            • निर्धारित आध्यात्मिक मार्ग मंदिर पूजा (अर्चना) और मूर्ति पूजा है।
            • वेदों को समझने में आसान बनाने के लिए व्यासदेव द्वारा चार भागों में विभाजित किया गया है।
            • भगवान गहरे नीले/काले रंग (श्याम) में प्रकट होते हैं।
            • भगवान कृष्ण और बलराम इस युग के बिल्कुल अंत में प्रकट हुए।
            • महान महाभारत युद्ध हुआ, जो कलियुग में संक्रमण को चिह्नित करता है।
            • लोग महान हैं लेकिन महत्वाकांक्षी हैं; जटिल राजनीति के माध्यम से महान साम्राज्य बनते और बिगड़ते हैं।
            • वेदों का ज्ञान लुप्त होने लगता है, जिससे पहली बार लिखित ग्रंथों की आवश्यकता होती है।
        """.trimIndent()
    ),

    // --- 5. KALI YUGA ---
    TimeEntry(
        id = 5,
        titleEn = "Kali Yuga (Iron Age)",
        titleHi = "कलियुग (वर्तमान)",
        scale = TimeScale.DIVINE,
        durationEn = "432,000 Years (5,126 passed)",
        durationHi = "४,३२,००० वर्ष (५,१२६ बीत चुके)",
        icon = Icons.Default.Warning,
        detailsEn = """
            • We are currently in Kali Yuga, the age of quarrel and hypocrisy.
            • Dharma stands on only one leg: Truth (Satya), which is also rapidly declining.
            • The maximum human lifespan is 100 years, but decreases constantly.
            • Qualities like memory, mercy, strength, and duration of life diminish day by day.
            • It is an age of godlessness, where rulers are like thieves and people are addicted to vices.
            • However, it has one great virtue: Salvation is attained simply by chanting the Holy Names (Sankirtana).
            • "What was achieved by meditation in Satya, sacrifices in Treta, and worship in Dvapara, is achieved by Chanting in Kali."
            • At the end of this Yuga, Lord Kalki will appear to destroy the miscreants and usher in a new Satya Yuga.
            • Climate becomes harsh, food loses nutrition, and relationships become purely based on physical attraction.
            • We have passed only about 5,000 years of this 432,000-year cycle.
        """.trimIndent(),
        detailsHi = """
            • हम वर्तमान में कलियुग में हैं, जो झगड़े और पाखंड का युग है।
            • धर्म केवल एक पैर पर खड़ा है: सत्य, जो भी तेजी से घट रहा है।
            • अधिकतम मानव जीवन काल १०० वर्ष है, लेकिन लगातार घट रहा है।
            • स्मृति, दया, शक्ति और जीवन की अवधि जैसे गुण दिन-ब-दिन कम होते जाते हैं।
            • यह नास्तिकता का युग है, जहाँ शासक चोरों की तरह हैं और लोग बुराइयों के आदी हैं।
            • हालाँकि, इसका एक बड़ा गुण है: केवल पवित्र नामों (संकीर्तन) का जाप करने से मोक्ष प्राप्त होता है।
            • "जो सत्य में ध्यान, त्रेता में यज्ञ और द्वापर में पूजा से प्राप्त होता था, वह कलि में कीर्तन से प्राप्त होता है।"
            • इस युग के अंत में, भगवान कल्कि दुष्टों का विनाश करने और नए सत्य युग की शुरुआत करने के लिए प्रकट होंगे।
            • जलवायु कठोर हो जाती है, भोजन अपना पोषण खो देता है, और रिश्ते पूरी तरह से शारीरिक आकर्षण पर आधारित हो जाते हैं।
            • हमने इस ४,३२,००० साल के चक्र के केवल ५,००० साल ही बिताए हैं।
        """.trimIndent()
    ),

    // --- 6. KALPA (DAY OF BRAHMA) ---
    TimeEntry(
        id = 6,
        titleEn = "Kalpa (Day of Brahma)",
        titleHi = "कल्प (ब्रह्मा का दिन)",
        scale = TimeScale.MACRO,
        durationEn = "4.32 Billion Years",
        durationHi = "४.३२ अरब वर्ष",
        icon = Icons.Default.WbSunny,
        detailsEn = """
            • A Kalpa corresponds to exactly one day (12 hours) in the life of Lord Brahma.
            • 1 Kalpa = 1,000 Maha-Yugas = 14 Manvantaras (with junction periods).
            • At the beginning of a Kalpa, Brahma wakes up and starts creation (Srishti).
            • During the Kalpa, the universe is active, and life flourishes across 14 planetary systems.
            • At the end of the Kalpa (Brahma's evening), there is a partial devastation called 'Naimittika Pralaya'.
            • The three lower worlds (Bhur, Bhuvar, Svar) are destroyed by fire and water, and Brahma sleeps.
            • We are currently in the 'Shveta-Varaha Kalpa' (The Kalpa of the White Boar).
            • A Kalpa is a mind-boggling duration of time, yet it is just a tick of the clock for Maha-Vishnu.
            • During Brahma's night (equal length), no life exists in the material form; souls remain suspended.
            • This cycle repeats every day for Brahma's 100 years.
        """.trimIndent(),
        detailsHi = """
            • एक कल्प भगवान ब्रह्मा के जीवन के ठीक एक दिन (१२ घंटे) के बराबर होता है।
            • १ कल्प = १,००० महायुग = १४ मन्वंतर (संधि काल सहित)।
            • कल्प की शुरुआत में, ब्रह्मा जागते हैं और सृष्टि (सृष्टि) शुरू करते हैं।
            • कल्प के दौरान, ब्रह्मांड सक्रिय रहता है, और १४ ग्रह प्रणालियों में जीवन पनपता है।
            • कल्प के अंत (ब्रह्मा की शाम) में, 'नैमित्तिक प्रलय' नामक आंशिक विनाश होता है।
            • नीचे के तीन लोक (भूर, भुवर, स्वर) आग और पानी से नष्ट हो जाते हैं, और ब्रह्मा सो जाते हैं।
            • हम वर्तमान में 'श्वेत-वराह कल्प' (सफेद वराह का कल्प) में हैं।
            • एक कल्प समय की एक आश्चर्यजनक अवधि है, फिर भी यह महा-विष्णु के लिए घड़ी की बस एक टिक है।
            • ब्रह्मा की रात (समान लंबाई) के दौरान, भौतिक रूप में कोई जीवन मौजूद नहीं होता है; आत्माएं निलंबित रहती हैं।
            • यह चक्र ब्रह्मा के १०० वर्षों तक हर दिन दोहराता है।
        """.trimIndent()
    ),

    // --- 7. MAHA-KALPA (LIFESPAN) ---
    TimeEntry(
        id = 7,
        titleEn = "Maha-Kalpa (Brahma's Life)",
        titleHi = "महाकल्प (ब्रह्मा की आयु)",
        scale = TimeScale.MACRO,
        durationEn = "311.04 Trillion Years",
        durationHi = "३११.०४ खरब वर्ष",
        icon = Icons.Default.AllInclusive,
        detailsEn = """
            • This is the total lifespan of Lord Brahma, calculated as 100 'Brahma Years'.
            • 360 Brahma Days + 360 Brahma Nights = 1 Brahma Year.
            • 100 such years constitute the life of the universe.
            • In Earth years, this equals 311 Trillion, 40 Billion Years.
            • Currently, Brahma is 50 years old and is in the first day of his 51st year.
            • At the end of this Maha-Kalpa, the entire material universe dissolves completely (Prakritika Pralaya).
            • All elements (Earth, Water, Fire, etc.) merge back into the body of Maha-Vishnu.
            • Even Brahma attains liberation or merges into the Lord at this point.
            • For Maha-Vishnu, this entire duration is just one exhalation and inhalation of His breath.
            • This emphasizes the insignificance of material time compared to eternity.
        """.trimIndent(),
        detailsHi = """
            • यह भगवान ब्रह्मा का कुल जीवनकाल है, जिसे १०० 'ब्रह्मा वर्षों' के रूप में गिना जाता है।
            • ३६० ब्रह्मा दिन + ३६० ब्रह्मा रातें = १ ब्रह्मा वर्ष।
            • ऐसे १०० वर्ष ब्रह्मांड का जीवन बनाते हैं।
            • पृथ्वी के वर्षों में, यह ३११ खरब, ४० अरब वर्षों के बराबर है।
            • वर्तमान में, ब्रह्मा ५० वर्ष के हैं और अपने ५१वें वर्ष के पहले दिन में हैं।
            • इस महाकल्प के अंत में, पूरा भौतिक ब्रह्मांड पूरी तरह से विलीन हो जाता है (प्राकृत प्रलय)।
            • सभी तत्व (पृथ्वी, जल, अग्नि, आदि) महा-विष्णु के शरीर में वापस मिल जाते हैं।
            • इस बिंदु पर ब्रह्मा भी मोक्ष प्राप्त करते हैं या भगवान में विलीन हो जाते हैं।
            • महा-विष्णु के लिए, यह पूरी अवधि उनकी सांस का केवल एक साँस छोड़ना और लेना है।
            • यह अनंत काल की तुलना में भौतिक समय की तुच्छता पर जोर देता है।
        """.trimIndent()
    )
)

// =====================================================
// 4. UI SCREEN
// =====================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KalpaScreen(navController: NavController? = null) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "The Cosmic Time",
                            fontWeight = FontWeight.Bold,
                            color = TextBlack
                        )
                        Text(
                            "Kaala Chakra (The Wheel of Time)",
                            style = MaterialTheme.typography.labelSmall,
                            color = NebulaPurple
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MainBg,
                    titleContentColor = TextBlack
                )
            )
        },
        containerColor = MainBg
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                TopBannerImage()
            }
            // Header
            item { IntroHeaderCard() }

            // Cosmic GPS
            item { CosmicPositionCard() }

            // Time Units List
            items(timeList) { time ->
                ExpandableTimeCard(time)
            }

            // Footer
            item {
                Spacer(Modifier.height(30.dp))
                Text(
                    "Kaalo 'smi loka-kshaya-krit pravriddho",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = NebulaPurple,
                    fontStyle = FontStyle.Italic,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    "\"Time I am, the great destroyer of the worlds.\"\n(Bhagavad Gita 11.32)",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = TextGray,
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(Modifier.height(30.dp))
            }
        }
    }
}

// =====================================================
// 5. COMPONENT WIDGETS
// =====================================================

@Composable
fun IntroHeaderCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE0E0E0))
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.White, SurfaceBg)
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.HourglassEmpty,
                        contentDescription = null,
                        tint = NebulaPurple,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = "Vedic Relativity",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = TextBlack
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Time is not absolute. It is relative to the observer. A blink of an eye for Lord Brahma is millions of years for humans.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextBlack.copy(alpha = 0.8f),
                    lineHeight = 20.sp
                )
                // Integrating visual aid for the cyclical nature of time
                //
                Spacer(Modifier.height(8.dp))
                Divider(color = Color.LightGray.copy(alpha = 0.5f))
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "समय निरपेक्ष नहीं है। यह सापेक्ष है। ब्रह्मा जी की एक पलक झपकना मनुष्यों के लिए लाखों वर्ष है।",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextGray,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
fun CosmicPositionCard() {
    Card(
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, NebulaPurple.copy(alpha = 0.2f)),
        colors = CardDefaults.cardColors(containerColor = SurfaceBg),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                "Current Cosmic Coordinates",
                style = MaterialTheme.typography.labelMedium,
                color = NebulaPurple,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(12.dp))

            PositionRow("Kalpa", "Shveta-Varaha (White Boar)", "श्वेत-वराह")
            PositionRow("Manvantara", "7th (Vaivasvata)", "७वां (वैवस्वत)")
            PositionRow("Maha-Yuga", "28th Cycle", "२८वां चक्र")
            PositionRow("Yuga", "Kali Yuga (1st Quarter)", "कलियुग (प्रथम चरण)")
        }
    }
}

@Composable
fun TopBannerImage() {
    val isImageExpanded = remember { mutableStateOf(false) }

    if (isImageExpanded.value) {
        Dialog(
            onDismissRequest = { isImageExpanded.value = false },
            properties = DialogProperties(
                usePlatformDefaultWidth = false, // Ensures true full-screen
                dismissOnBackPress = true,
                dismissOnClickOutside = true
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.9f))
                    .clickable { isImageExpanded.value = false }, // Close on background tap
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable._5kq0j5sksrmr0cw1pfrvezn38),
                    contentDescription = "Tridev Expanded",
                    modifier = Modifier
                        .fillMaxWidth()
                        // Empty clickable to prevent taps on the image itself from closing the dialog
                        .clickable { },
                    contentScale = ContentScale.Fit
                )

                // Close button at top right
                IconButton(
                    onClick = { isImageExpanded.value = false },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp)
                        .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close full screen image",
                        tint = Color.White
                    )
                }
            }
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp)
            .clickable { isImageExpanded.value = true }, // Triggers full screen
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Image(
            painter = painterResource(R.drawable._5kq0j5sksrmr0cw1pfrvezn38),
            contentDescription = "Tridev",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}


@Composable
fun PositionRow(label: String, valEn: String, valHi: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = TextGray, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
        Column(horizontalAlignment = Alignment.End) {
            Text(valEn, color = TextBlack, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
            Text(valHi, color = TimeGold, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun ExpandableTimeCard(time: TimeEntry) {
    var expanded by remember { mutableStateOf(false) }

    // Dynamic Color based on Scale
    val accentColor = when (time.scale) {
        TimeScale.MICRO -> Color(0xFF2E7D32) // Green
        TimeScale.DIVINE -> StarBlue
        TimeScale.MACRO -> NebulaPurple
    }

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
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, if (expanded) accentColor else Color.LightGray.copy(0.4f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            // --- HEADER ---
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Icon Box
                    Surface(
                        shape = CircleShape,
                        color = accentColor.copy(alpha = 0.1f),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(time.icon, null, tint = accentColor, modifier = Modifier.size(24.dp))
                        }
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(
                            text = time.titleEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextBlack
                        )
                        Text(
                            text = time.titleHi,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextGray
                        )
                    }
                }
                Icon(
                    if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = TextGray
                )
            }

            // --- DURATION CHIP (Always Visible) ---
            Spacer(Modifier.height(12.dp))
            Surface(
                color = accentColor.copy(alpha = 0.1f),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    text = "⏳ ${time.durationEn}",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = accentColor,
                    fontWeight = FontWeight.Bold
                )
            }

            // --- EXPANDED CONTENT ---
            if (expanded) {
                Spacer(Modifier.height(16.dp))
                Divider(color = Color.LightGray.copy(alpha = 0.5f))
                Spacer(Modifier.height(16.dp))

                // English Details
                Text(
                    text = "Details & Significance:",
                    style = MaterialTheme.typography.labelMedium,
                    color = NebulaPurple,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = time.detailsEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextBlack.copy(alpha = 0.8f),
                    lineHeight = 22.sp
                )

                Spacer(Modifier.height(16.dp))

                // Hindi Details
                Text(
                    text = "विवरण और महत्व:",
                    style = MaterialTheme.typography.labelMedium,
                    color = NebulaPurple,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = time.detailsHi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextGray,
                    lineHeight = 22.sp
                )
            } else {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Tap to explore the scale of time...",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextGray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}