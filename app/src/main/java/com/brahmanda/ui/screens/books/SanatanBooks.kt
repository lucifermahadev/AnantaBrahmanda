package com.brahmanda.ui.screens.books

import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ==========================================
// 1. DATA MODEL
// ==========================================

data class ScriptureNode(
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String,
    val detailsEn: String = "",
    val detailsHi: String = "",
    val children: List<ScriptureNode> = emptyList()
) {
    val isLeaf: Boolean get() = children.isEmpty()
}

// ==========================================
// 2. THE UI SCREEN (Merged)
// ==========================================

// Custom Colors (White Theme)
val BookPaperWhite = Color(0xFFFAFAFA)
val BookSurfaceWhite = Color(0xFFFFFFFF)
val SaffronAccent = Color(0xFFFF6F00) // Deep Saffron for text/icons
val SaffronLightBg = Color(0xFFFFF3E0) // Very light for highlights
val TextDark = Color(0xFF212121)
val TextGrey = Color(0xFF616161)
val DividerColor = Color(0xFFEEEEEE)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SanatanBooksScreen() {
    // Navigation State
    var navigationStack by remember { mutableStateOf(listOf(SanatanLibraryData.root)) }
    var selectedBook by remember { mutableStateOf<ScriptureNode?>(null) }

    // Handle Hardware Back Button
    BackHandler(enabled = navigationStack.size > 1 || selectedBook != null) {
        if (selectedBook != null) {
            selectedBook = null
        } else {
            navigationStack = navigationStack.dropLast(1)
        }
    }

    Scaffold(
        containerColor = BookPaperWhite,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (selectedBook != null) selectedBook!!.titleEn else navigationStack.last().titleEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = SaffronAccent
                        )
                        if (selectedBook == null) {
                            Text(
                                text = navigationStack.last().titleHi,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextGrey
                            )
                        }
                    }
                },
                navigationIcon = {
                    if (navigationStack.size > 1 || selectedBook != null) {
                        IconButton(onClick = {
                            if (selectedBook != null) selectedBook = null
                            else navigationStack = navigationStack.dropLast(1)
                        }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = SaffronAccent)
                        }
                    } else {
                        Icon(Icons.Default.MenuBook, contentDescription = "Home", tint = SaffronAccent, modifier = Modifier.padding(start = 12.dp))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BookSurfaceWhite,
                    titleContentColor = SaffronAccent
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(BookPaperWhite)
        ) {
            AnimatedContent(targetState = selectedBook, label = "Transition") { book ->
                if (book != null) {
                    BookDetailView(book)
                } else {
                    BookListView(
                        currentNode = navigationStack.last(),
                        onItemClick = { node ->
                            if (node.isLeaf) {
                                selectedBook = node
                            } else {
                                navigationStack = navigationStack + node
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun BookListView(currentNode: ScriptureNode, onItemClick: (ScriptureNode) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Optional: Show description of current category if exists
        if (currentNode.detailsEn.isNotEmpty()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SaffronLightBg),
                    border = BorderStroke(1.dp, SaffronAccent.copy(alpha = 0.2f)),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = currentNode.detailsEn, style = MaterialTheme.typography.bodyMedium, color = TextDark)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = currentNode.detailsHi, style = MaterialTheme.typography.bodyMedium, color = TextGrey)
                    }
                }
            }
        }

        items(currentNode.children) { node ->
            ScriptureCard(node, onClick = { onItemClick(node) })
        }
    }
}

@Composable
fun ScriptureCard(node: ScriptureNode, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .shadow(4.dp, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = BookSurfaceWhite),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, DividerColor)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        if (node.isLeaf) SaffronLightBg else Color(0xFFF5F5F5),
                        shape = RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (node.isLeaf) Icons.Default.AutoStories else Icons.Default.Folder,
                    contentDescription = null,
                    tint = if (node.isLeaf) SaffronAccent else TextGrey
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = node.titleEn,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
                Text(
                    text = node.titleHi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SaffronAccent,
                    fontWeight = FontWeight.SemiBold
                )
                if (node.summaryEn.isNotEmpty()) {
                    Text(
                        text = node.summaryEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextGrey,
                        maxLines = 1
                    )
                }
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
        }
    }
}

@Composable
fun BookDetailView(book: ScriptureNode) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Icon Header
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(SaffronLightBg, shape = RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.SelfImprovement,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = SaffronAccent
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Titles
        Text(
            text = book.titleEn,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
            color = TextDark
        )
        Text(
            text = book.titleHi,
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
            color = SaffronAccent
        )

        Spacer(modifier = Modifier.height(24.dp))

        // English Section
        DetailSection(
            title = "Description (English)",
            content = book.detailsEn,
            borderColor = Color(0xFFE3F2FD),
            bgColor = Color(0xFFF1F8E9) // Very light green/white mix
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Hindi Section
        DetailSection(
            title = "हिन्दी वर्णन",
            content = book.detailsHi,
            borderColor = SaffronAccent.copy(alpha = 0.3f),
            bgColor = SaffronLightBg.copy(alpha = 0.5f)
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun DetailSection(title: String, content: String, borderColor: Color, bgColor: Color) {
    Card(
        colors = CardDefaults.cardColors(containerColor = BookSurfaceWhite),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(12.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = TextGrey
            )
            Divider(modifier = Modifier.padding(vertical = 8.dp), color = DividerColor)
            Text(
                text = content,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 24.sp,
                color = TextDark
            )
        }
    }
}

// ==========================================
// 3. COMPLETE DATA SOURCE
// ==========================================
object SanatanLibraryData {
    val root = ScriptureNode(
        titleEn = "Sanatan Scriptural Universe",
        titleHi = "सनातन शास्त्र ब्रह्मांड",
        summaryEn = "The Eternal Wisdom: Shruti, Smriti & Darshana",
        children = listOf(
            // ==================================================================================
            // SECTION I: SHRUTI (THE REVEALED TEXTS)
            // ==================================================================================
            ScriptureNode(
                titleEn = "I. SHRUTI (Revealed)",
                titleHi = "१. श्रुति (दैवीय)",
                summaryEn = "Vedas & Upanishads - The Highest Authority",
                detailsEn = "Shruti means 'that which is heard'. It is the most authoritative, eternal, and apaurūṣeya (not man-made) canon of Hinduism. It includes the four Vedas and their philosophical culmination, the Upanishads.",
                detailsHi = "श्रुति का अर्थ है 'जो सुना गया'। यह हिंदू धर्म का सर्वोच्च, शाश्वत और अपौरुषेय (मानव निर्मित नहीं) प्रमाण है। इसमें चार वेद और उनका दार्शनिक निष्कर्ष, उपनिषद शामिल हैं।",
                children = listOf(
                    // --- A. THE FOUR VEDAS ---
                    ScriptureNode(
                        titleEn = "A. The Four Vedas",
                        titleHi = "क. चार वेद",
                        summaryEn = "Rig, Yaju, Sama, Atharva",
                        children = listOf(
                            ScriptureNode(
                                titleEn = "1. Rigveda",
                                titleHi = "१. ऋग्वेद",
                                summaryEn = "The Book of Mantra & Praise",
                                detailsEn = """
                                    1. The Rigveda is the oldest known Vedic Sanskrit text and the foundation of Sanatan Dharma.
                                    2. It consists of 1,028 hymns (Suktas) organized into 10 books (Mandalas). 
                                    3. Dedicated to deities like Agni (Fire), Indra (King of Gods), Varuna, and Surya.
                                    4. Contains the famous Gayatri Mantra and the Purusha Sukta (Cosmic Man).
                                    5. Focuses on the praise of nature and the cosmic order (Rita) through poetic hymns.
                                """.trimIndent(),
                                detailsHi = """
                                    १. ऋग्वेद सबसे प्राचीन वैदिक संस्कृत ग्रंथ है और सनातन धर्म की नींव है।
                                    २. इसमें १०२८ सूक्त हैं जो १० मंडलों में व्यवस्थित हैं।
                                    ३. यह अग्नि, इंद्र, वरुण और सूर्य जैसे देवताओं को समर्पित है।
                                    ४. इसमें प्रसिद्ध गायत्री मंत्र और पुरुष सूक्त (ब्रह्मांडीय पुरुष) शामिल हैं।
                                    ५. यह काव्यात्मक मंत्रों के माध्यम से प्रकृति और ब्रह्मांडीय व्यवस्था (ऋत) की स्तुति करता है।
                                """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "2. Yajurveda",
                                titleHi = "२. यजुर्वेद",
                                summaryEn = "The Book of Ritual & Sacrifice",
                                detailsEn = """
                                    1. The Veda of prose mantras, serving as a guidebook for priests performing yajnas (sacrifices).
                                    2. Divided into Shukla (White/Clear) Yajurveda and Krishna (Black/Unclear) Yajurveda.
                                    3. Focuses on the correct performance of rituals to connect the individual with the divine.
                                    4. Provides specific formulas to be chanted while performing physical actions in worship.
                                    5. Bridges the gap between the spiritual hymns of Rigveda and practical application.
                                """.trimIndent(),
                                detailsHi = """
                                    १. गद्य मंत्रों का वेद, जो यज्ञ करने वाले पुरोहितों के लिए एक मार्गदर्शिका है।
                                    २. यह शुक्ल (श्वेत) और कृष्ण (काला) यजुर्वेद में विभाजित है।
                                    ३. यह अनुष्ठानों के सही निष्पादन पर केंद्रित है ताकि व्यक्ति ईश्वर से जुड़ सके।
                                    ४. यह पूजा में शारीरिक क्रियाओं के साथ बोले जाने वाले विशिष्ट सूत्र प्रदान करता है।
                                    ५. यह ऋग्वेद के आध्यात्मिक मंत्रों और उनके व्यावहारिक उपयोग के बीच का सेतु है।
                                """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "3. Samaveda",
                                titleHi = "३. सामवेद",
                                summaryEn = "The Book of Song & Melody",
                                detailsEn = """
                                    1. The Veda of melodies (Saman), considered the origin of Indian Classical music.
                                    2. Consists mostly of Rigvedic verses set to musical notation for singing.
                                    3. Sung by Udgatri priests during Soma sacrifices to please the deities.
                                    4. Lord Krishna in the Gita says, 'Among the Vedas, I am the Samaveda.'
                                    5. Emphasizes the devotional and aesthetic aspect of spiritual practice through sound.
                                """.trimIndent(),
                                detailsHi = """
                                    १. धुनों (साम) का वेद, जिसे भारतीय शास्त्रीय संगीत का उद्गम माना जाता है।
                                    २. इसमें मुख्य रूप से ऋग्वेद के मंत्र हैं जिन्हें गाने के लिए संगीतमय रूप दिया गया है।
                                    ३. उद्गाता पुरोहित सोम यज्ञों के दौरान देवताओं को प्रसन्न करने के लिए इनका गायन करते हैं।
                                    ४. भगवद्गीता में भगवान कृष्ण कहते हैं, 'वेदों में मैं सामवेद हूँ।'
                                    ५. यह ध्वनि के माध्यम से आध्यात्मिक साधना के भक्ति और सौंदर्य पक्ष पर जोर देता है।
                                """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "4. Atharvaveda",
                                titleHi = "४. अथर्ववेद",
                                summaryEn = "The Book of Spell & Daily Life",
                                detailsEn = """
                                    1. Deals with the practical needs of daily life, healing, and societal well-being.
                                    2. Contains charms/spells for curing diseases, longevity, and removing obstacles.
                                    3. Focuses more on the householder's life than on grand sacrifices.
                                    4. It is the primary source of Ayurveda (medicine) and ancient psychological practices.
                                    5. Compiled by sages Atharvan and Angiras; includes philosophical ideas on Time (Kala).
                                """.trimIndent(),
                                detailsHi = """
                                    १. दैनिक जीवन की व्यावहारिक आवश्यकताओं, चिकित्सा और सामाजिक कल्याण से संबंधित है।
                                    २. इसमें रोगों के इलाज, लंबी आयु और बाधाओं को दूर करने के लिए मंत्र और उपाय हैं।
                                    ३. यह बड़े यज्ञों के बजाय गृहस्थ जीवन पर अधिक केंद्रित है।
                                    ४. यह आयुर्वेद (चिकित्सा) और प्राचीन मनोवैज्ञानिक प्रथाओं का मुख्य स्रोत है।
                                    ५. ऋषि अथर्वन और अंगिरा द्वारा संकलित; इसमें काल (समय) पर दार्शनिक विचार भी हैं।
                                """.trimIndent()
                            )
                        )
                    ),

                    // --- B. THE 108 UPANISHADS (MUKTIKA CANON) ---
                    ScriptureNode(
                        titleEn = "B. The 108 Upanishads",
                        titleHi = "ख. १०८ उपनिषद (मुक्तिका)",
                        summaryEn = "Complete Classification by Theme",
                        detailsEn = "The Muktika Upanishad lists 108 key texts, categorized by their focus and Vedic affiliation.",
                        detailsHi = "मुक्तिका उपनिषद १०८ मुख्य ग्रंथों को सूचीबद्ध करता है, जो उनके विषय और वैदिक संबंध के अनुसार वर्गीकृत हैं।",
                        children = listOf(
                            // 1. MUKHYA (PRINCIPAL)
                            ScriptureNode(
                                titleEn = "1. Mukhya (Principal - 10)",
                                titleHi = "१. मुख्य (प्रमुख - १०)",
                                summaryEn = "The Foundation of Vedanta",
                                detailsEn = "These 10 are the most ancient and authoritative Upanishads. Adi Shankaracharya wrote commentaries (Bhashyas) on them, establishing the philosophy of Advaita Vedanta.",
                                detailsHi = "ये १० उपनिषद सबसे प्राचीन और प्रामाणिक माने जाते हैं। आदि शंकराचार्य ने इन पर भाष्य लिखा है, जिससे अद्वैत वेदांत दर्शन की स्थापना हुई।",
                                children = listOf(
                                    ScriptureNode(
                                        titleEn = "Isha Upanishad",
                                        titleHi = "ईश उपनिषद",
                                        summaryEn = "The Lord Inhabits All",
                                        detailsEn = """
                1. One of the shortest but most profound texts, found in the Shukla Yajurveda.
                2. Starts with the thunderous declaration: 'Ishavasyam Idam Sarvam' (God inhabits everything).
                3. Teaches the concept of 'Tena Tyaktena Bhunjitha' (Enjoy through renunciation).
                4. Reconciles the path of Action (Karma) and Knowledge (Vidya/Jnana).
                5. Warns against the darkness of ignorance and the blinding pride of dry knowledge.
                6. Reveals the nature of the Supreme Purusha who exists within the Sun and the Self.
                7. Ends with a prayer to Agni to lead the soul on the righteous path after death.
                8. It bridges the gap between worldly duties and spiritual liberation.
            """.trimIndent(),
                                        detailsHi = """
                १. शुक्ल यजुर्वेद का यह उपनिषद सबसे छोटा होते हुए भी अत्यंत गहरा है।
                २. इसका आरंभ 'ईशावास्यमिदं सर्वं' (ईश्वर कण-कण में व्याप्त है) के उद्घोष से होता है।
                ३. यह 'तेन त्यक्तेन भुञ्जीथा' (त्यागपूर्वक भोग करो) का महान संदेश देता है।
                ४. यह कर्म (अविद्या) और ज्ञान (विद्या) के बीच अद्भुत समन्वय स्थापित करता है।
                ५. यह केवल कर्मकांड और केवल शुष्क ज्ञान, दोनों के खतरों से सावधान करता है।
                ६. इसमें सूर्य और आत्मा के भीतर स्थित परम पुरुष की एकता का वर्णन है।
                ७. अंत में यह अग्नि देव से प्रार्थना करता है कि मृत्यु के बाद जीवात्मा को सन्मार्ग पर ले जाएं।
                ८. यह सांसारिक कर्तव्यों और मोक्ष के बीच का सेतु है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Kena Upanishad",
                                        titleHi = "केन उपनिषद",
                                        summaryEn = "Who is the Mover?",
                                        detailsEn = """
                1. Derives its name from the word 'Kena' meaning 'By Whom?'. Belonging to Samaveda.
                2. Opens with the question: 'By whom directed does the mind light on its objects?'
                3. Declares Brahman as the 'Ear of the ear, Mind of the mind, Speech of speech'.
                4. States that Brahman cannot be worshipped as an object; It is the Subject/Witness.
                5. Contains the famous allegory of the Devas (Agni, Vayu, Indra) and the Yaksha (Brahman).
                6. Shows that even the gods have no power without the energy of Brahman.
                7. Teaches that spiritual truth is realized like a flash of lightning (Pratibodha).
                8. Uma Haimavati (Goddess of Wisdom) appears to teach Indra about the Supreme.
            """.trimIndent(),
                                        detailsHi = """
                १. इसका नाम 'केन' शब्द से पड़ा है जिसका अर्थ है 'किसके द्वारा?'। यह सामवेद से है।
                २. यह प्रश्न पूछता है: 'किसकी प्रेरणा से मन अपने विषयों की ओर दौड़ता है?'
                ३. यह ब्रह्म को 'कान का कान, मन का मन और वाणी की वाणी' घोषित करता है।
                ४. यह सिखाता है कि ब्रह्म कोई पूजनीय वस्तु नहीं, बल्कि स्वयं दृष्टा या साक्षी है।
                ५. इसमें देवताओं (अग्नि, वायु, इंद्र) और यक्ष (ब्रह्म) की प्रसिद्ध कथा है।
                ६. यह दर्शाता है कि ब्रह्म की शक्ति के बिना देवताओं का भी कोई अस्तित्व नहीं है।
                ७. ब्रह्म ज्ञान बिजली की चमक की तरह क्षणिक बोध (प्रतिबोध) के रूप में होता है।
                ८. अंत में देवी उमा हैमवती प्रकट होकर इंद्र को ब्रह्म का ज्ञान देती हैं।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Katha Upanishad",
                                        titleHi = "कठ उपनिषद",
                                        summaryEn = "Death & Immortality",
                                        detailsEn = """
                1. A poetic masterpiece from the Krishna Yajurveda, featuring Nachiketa and Yama (Death).
                2. Nachiketa, a young boy, goes to the abode of Death to seek the Truth.
                3. Yama offers three boons; Nachiketa rejects worldly pleasures for Self-Knowledge.
                4. Discusses 'Shreya' (The Good/Spiritual) vs. 'Preya' (The Pleasant/Worldly).
                5. Presents the 'Chariot Analogy': Body is the chariot, Intellect the driver, Mind the reins.
                6. Defines the Atman as 'smaller than the smallest, greater than the greatest'.
                7. Explains the eternal nature of OM and the imperishable Soul.
                8. Contains the famous call to action: 'Utthishta Jagrata' (Arise! Awake!).
            """.trimIndent(),
                                        detailsHi = """
                १. कृष्ण यजुर्वेद का यह ग्रंथ नचिकेता और यमराज के संवाद के लिए प्रसिद्ध है।
                २. बालक नचिकेता सत्य की खोज में मृत्यु के देवता यम के द्वार पर जाता है।
                ३. यम तीन वरदान देते हैं; नचिकेता भोग-विलास ठुकरा कर आत्म-ज्ञान मांगता है।
                ४. इसमें 'श्रेय' (कल्याणकारी) और 'प्रेय' (प्रिय लगने वाले) मार्ग का भेद बताया गया है।
                ५. 'रथ रूपक': शरीर रथ है, बुद्धि सारथी है, और मन लगाम है।
                ६. आत्मा को 'अणोरणीयान् महतो महीयान्' (सूक्ष्म से सूक्ष्म, महान से महान) बताया गया है।
                ७. यह ॐ और अविनाशी आत्मा के स्वरूप का वर्णन करता है।
                ८. इसका प्रसिद्ध उद्घोष है: 'उत्तिष्ठ जाग्रत' (उठो! जागो! और लक्ष्य प्राप्ति तक मत रुको)।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Prashna Upanishad",
                                        titleHi = "प्रश्न उपनिषद",
                                        summaryEn = "The Six Questions",
                                        detailsEn = """
                1. Belonging to the Atharvaveda, it is structured as a dialogue with Sage Pippalada.
                2. Six students ask six fundamental questions about life and reality.
                3. Q1: Origin of beings? (Answer: Combination of Prana and Rayi/Matter).
                4. Q2: Which powers support the body? (Answer: Prana is the chief support).
                5. Q3: Origin of Prana itself? (Answer: From the Self, like a shadow).
                6. Q4: Who sleeps and dreams? (Answer: The mind; the Self is the witness).
                7. Q5: Benefit of meditating on OM? (Answer: Attainment of the Supreme Brahma-loka).
                8. Q6: The Purusha with 16 parts? (Answer: The Self creates the 16 Kalas of life).
            """.trimIndent(),
                                        detailsHi = """
                १. अथर्ववेद का यह उपनिषद महर्षि पिप्पलाद के साथ प्रश्नोत्तरी के रूप में है।
                २. छह जिज्ञासु शिष्य जीवन और ब्रह्मांड के बारे में छह प्रश्न पूछते हैं।
                ३. प्रश्न १: प्रजा की उत्पत्ति कैसे हुई? (उत्तर: प्राण और रयि के संयोग से)।
                ४. प्रश्न २: शरीर को कौन धारण करता है? (उत्तर: प्राण ही मुख्य आधार है)।
                ५. प्रश्न ३: प्राण कहां से उत्पन्न होता है? (उत्तर: आत्मा से, जैसे छाया)।
                ६. प्रश्न ४: कौन सोता है और कौन सपने देखता है? (उत्तर: मन; आत्मा साक्षी है)।
                ७. प्रश्न ५: ॐ के ध्यान का फल? (उत्तर: परम ब्रह्म-लोक की प्राप्ति)।
                ८. प्रश्न ६: सोलह कलाओं वाला पुरुष कौन है? (उत्तर: वह आत्मा शरीर के भीतर ही है)।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Mundaka Upanishad",
                                        titleHi = "मुण्डक उपनिषद",
                                        summaryEn = "Higher vs Lower Knowledge",
                                        detailsEn = """
                1. The name implies 'Shaved Head', suggesting a text for monks (Sannyasis).
                2. Distinguishes between 'Apara Vidya' (lower knowledge/sciences) and 'Para Vidya' (spiritual truth).
                3. Uses the analogy of the Spider spinning and withdrawing its web to explain Creation.
                4. Famous Metaphor: Two birds on a tree—one eats the fruit (Soul), the other watches (God).
                5. Describes the universe emerging from the Imperishable like sparks from a fire.
                6. It is the source of India's national motto: 'Satyameva Jayate' (Truth Alone Triumphs).
                7. Emphasizes that the Self cannot be reached by weaklings or intellect alone.
                8. Teaches the unity of the individual river merging into the ocean of Brahman.
            """.trimIndent(),
                                        detailsHi = """
                १. 'मुण्डक' का अर्थ है मुंडा हुआ सिर, जो संन्यासियों के लिए इसके महत्व को दर्शाता है।
                २. यह 'अपरा विद्या' (वेद/विज्ञान) और 'परा विद्या' (ब्रह्म ज्ञान) में भेद करता है।
                ३. मकड़ी द्वारा जाला बनाने और समेटने के उदाहरण से सृष्टि रचना समझाई गई है।
                ४. प्रसिद्ध दृष्टांत: एक वृक्ष पर दो पक्षी—एक फल खाता है (जीव), दूसरा केवल देखता है (ईश्वर)।
                ५. जैसे आग से चिंगारियां निकलती हैं, वैसे ही अक्षर ब्रह्म से सृष्टि निकलती है।
                ६. भारत का राष्ट्रीय आदर्श वाक्य 'सत्यमेव जयते' इसी उपनिषद से लिया गया है।
                ७. यह बताता है कि बलहीन व्यक्ति या केवल बुद्धि से आत्मा को नहीं पाया जा सकता।
                ८. जैसे नदियां समुद्र में मिलती हैं, वैसे ही ज्ञानी ब्रह्म में लीन हो जाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Mandukya Upanishad",
                                        titleHi = "माण्डूक्य उपनिषद",
                                        summaryEn = "OM and Consciousness",
                                        detailsEn = """
                1. The shortest Upanishad (only 12 verses) but considered the essence of Vedanta.
                2. Analyzes the syllable OM (A-U-M) as the sound of the entire universe.
                3. Explains the 4 States of Consciousness:
                4. (A) Jagrat: Waking state, outwardly cognitive (Vaishvanara).
                5. (U) Swapna: Dreaming state, inwardly cognitive (Taijasa).
                6. (M) Sushupti: Deep sleep state, mass of bliss (Prajna).
                7. Turiya: The Fourth state, beyond duality, the Silence, the true Self.
                8. Contains the Mahavakya: 'Ayam Atma Brahma' (This Self is Brahman).
            """.trimIndent(),
                                        detailsHi = """
                १. यह सबसे छोटा (केवल १२ मंत्र) है, लेकिन इसे वेदांत का सार माना जाता है।
                २. यह ॐ (अ-उ-म) अक्षर का विश्लेषण करता है, जो संपूर्ण ब्रह्मांड का प्रतीक है।
                ३. इसमें चेतना की ४ अवस्थाओं का वर्णन है:
                ४. (अ) जाग्रत: बाहरी दुनिया का अनुभव करने वाला (वैश्वानर)।
                ५. (उ) स्वप्न: आंतरिक दुनिया का अनुभव करने वाला (तैजस)।
                ६. (म) सुषुप्ति: गहरी नींद, आनंद का पुंज (प्राज्ञ)।
                ७. तुरीय: चौथी अवस्था, जो अद्वैत, शांत और वास्तविक आत्मा है।
                ८. इसमें महावाक्य है: 'अयम् आत्मा ब्रह्म' (यह आत्मा ही ब्रह्म है)।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Taittiriya Upanishad",
                                        titleHi = "तैत्तिरीय उपनिषद",
                                        summaryEn = "Five Layers of Self",
                                        detailsEn = """
                1. Famous for its structural analysis of the human being and graduation instructions.
                2. Introduces the 'Pancha Kosha' (Five Sheaths) covering the Atman:
                3. Annamaya (Food), Pranamaya (Life), Manomaya (Mind), Vijnanamaya (Intellect), Anandamaya (Bliss).
                4. Contains the Shikshavalli: Instructions to students ending their studies.
                5. Famous commands: 'Satyam Vada' (Speak Truth), 'Dharmam Chara' (Practice Dharma).
                6. Describes the calculus of Bliss (Ananda), multiplying human joy to Brahman's joy.
                7. Identifies food as a manifestation of Brahman (Annam Brahma).
                8. Explains the connection between the teacher, the student, and knowledge.
            """.trimIndent(),
                                        detailsHi = """
                १. यह मानव संरचना के विश्लेषण और शिक्षा दीक्षांत समारोह के लिए प्रसिद्ध है।
                २. यह आत्मा को ढकने वाले 'पंच कोश' का परिचय देता है:
                ३. अन्नमय (शरीर), प्राणमय (ऊर्जा), मनोमय (मन), विज्ञानमय (बुद्धि), आनंदमय (आत्मा)।
                ४. शिक्षावल्ली: गुरुकुल से विदा होते शिष्यों के लिए अंतिम उपदेश।
                ५. प्रसिद्ध आदेश: 'सत्यं वद' (सत्य बोलो), 'धर्मं चर' (धर्म का आचरण करो)।
                ६. इसमें आनंद की मीमांसा (गणना) है, जो मनुष्य के सुख से ब्रह्म के आनंद तक जाती है।
                ७. यह अन्न (भोजन) को ब्रह्म का रूप मानता है ('अन्नं ब्रह्म').
                ८. यह गुरु, शिष्य और विद्या के बीच के संबंध (संधि) को समझाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Aitareya Upanishad",
                                        titleHi = "ऐतरेय उपनिषद",
                                        summaryEn = "Creation and Consciousness",
                                        detailsEn = """
                1. Belonging to the Rigveda, it focuses on the creation of the universe.
                2. Describes how the Self (Atman) alone existed in the beginning.
                3. The Self created the worlds and then the guardians (deities) for them.
                4. Explains how the deities entered the human body (Fire became speech, Sun became sight).
                5. Describes the three births of man: Procreation, Birth, and Liberation.
                6. Asks the question: 'Who is this Self we worship?'
                7. Concludes that everything is guided by Consciousness (Prajna).
                8. Contains the Mahavakya: 'Prajnanam Brahma' (Consciousness is Brahman).
            """.trimIndent(),
                                        detailsHi = """
                १. ऋग्वेद का यह उपनिषद ब्रह्मांड की उत्पत्ति पर केंद्रित है।
                २. बताता है कि प्रारंभ में केवल एक आत्मा (परमात्मा) का अस्तित्व था।
                ३. परमात्मा ने लोकों की रचना की और फिर उनके रक्षक (देवताओं) को बनाया।
                ४. वर्णन करता है कि देवता मानव शरीर में कैसे प्रवेश किए (अग्नि वाणी बनी, सूर्य दृष्टि)।
                ५. मनुष्य के तीन जन्मों का वर्णन: गर्भाधान, जन्म और मोक्ष।
                ६. प्रश्न पूछता है: 'वह आत्मा कौन है जिसकी हम उपासना करते हैं?'
                ७. निष्कर्ष: सब कुछ प्रज्ञान (चेतना) द्वारा संचालित है।
                ८. इसमें महावाक्य है: 'प्रज्ञानं ब्रह्म' (शुद्ध चेतना ही ब्रह्म है)।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Chandogya Upanishad",
                                        titleHi = "छान्दोग्य उपनिषद",
                                        summaryEn = "You Are That",
                                        detailsEn = """
                1. One of the oldest and largest Upanishads, part of the Samaveda.
                2. Begins with the meditation on Udgitha (the syllable OM).
                3. Contains the dialogue between Sage Uddalaka and his son Shvetaketu.
                4. Uses the analogy of clay/pot and gold/ornament to explain Reality.
                5. Delivers the most famous Mahavakya: 'Tat Tvam Asi' (That Thou Art).
                6. Story of Satyakama Jabala: Defined Brahminhood by truthfulness, not birth.
                7. Explains the 'Madhu Vidya' (Honey Doctrine) and the heart as the seat of the soul.
                8. Discusses the infinite (Bhuma) as the only source of true happiness.
            """.trimIndent(),
                                        detailsHi = """
                १. सामवेद का यह उपनिषद सबसे पुराने और विशाल ग्रंथों में से एक है।
                २. इसकी शुरुआत उद्गीथ (ॐ) के ध्यान से होती है।
                ३. इसमें ऋषि उद्दालक और उनके पुत्र श्वेतकेतु का प्रसिद्ध संवाद है।
                ४. मिट्टी/घड़े और सोने/आभूषण के उदाहरण से वास्तविकता समझाई गई है।
                ५. सबसे प्रसिद्ध महावाक्य देता है: 'तत्त्वमसि' (वह ब्रह्म तुम हो)।
                ६. सत्यकाम जाबाल की कथा: ब्राह्मणत्व जन्म से नहीं, सत्य बोलने से होता है।
                ७. 'मधु विद्या' और हृदय को आत्मा का स्थान बताने वाला वर्णन।
                ७. यह बताता है कि 'भ्रमा' (विराट/अनंत) में ही सुख है, अल्प में नहीं।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Brihadaranyaka Upanishad",
                                        titleHi = "बृहदारण्यक उपनिषद",
                                        summaryEn = "I Am Brahman",
                                        detailsEn = """
                1. The 'Great Forest' Upanishad; the largest and perhaps supreme text.
                2. Contains the legendary debates of Sage Yajnavalkya in King Janaka's court.
                3. Dialogue with Maitreyi: 'A husband is not loved for his sake, but for the Self's sake.'
                4. Introduces the method of 'Neti Neti' (Not this, Not this) to define Brahman.
                5. Contains the Mahavakya: 'Aham Brahmasmi' (I am Brahman/the Infinite).
                6. Contains the prayer: 'Asato Ma Sadgamaya' (Lead me from untruth to truth).
                7. Describes the Antaryamin (Inner Ruler) within all beings.
                8. Teaches the virtues of Damyata (Control), Datta (Charity), and Dayadhvam (Compassion).
            """.trimIndent(),
                                        detailsHi = """
                १. 'वृहद अरण्य' (विशाल वन) उपनिषद; यह सबसे बड़ा और सर्वोच्च ग्रंथ माना जाता है।
                २. इसमें राजा जनक की सभा में ऋषि याज्ञवल्क्य के प्रसिद्ध शास्त्रार्थ हैं।
                ३. मैत्रेयी संवाद: 'पति, पति के लिए प्रिय नहीं होता, बल्कि आत्मा के लिए प्रिय होता है।'
                ४. ब्रह्म को समझाने के लिए 'नेति नेति' (यह नहीं, यह नहीं) की विधि अपनाता है।
                ५. इसमें महावाक्य है: 'अहं ब्रह्मास्मि' (मैं ही ब्रह्म हूँ)।
                ६. प्रसिद्ध प्रार्थना: 'असतो मा सद्गमय' (मुझे असत्य से सत्य की ओर ले चलो)।
                ७. यह सभी प्राणियों के भीतर स्थित 'अंतर्यामी' का वर्णन करता है।
                ८. यह तीन गुणों की शिक्षा देता है: दम (संयम), दान और दया।
            """.trimIndent()
                                    )
                                )
                            ),
                            // 2. SAMANYA (GENERAL)
                            ScriptureNode(
                                titleEn = "2. Samanya (General Vedanta - 21)",
                                titleHi = "२. सामान्य (वेदांत - २१)",
                                summaryEn = "Pure Philosophy & Metaphysics",
                                detailsEn = "These 21 Upanishads are classified as 'General' because they deal with pure duality/non-duality and metaphysics without being exclusively affiliated with a specific deity like Vishnu, Shiva, or Shakti.",
                                detailsHi = "ये २१ उपनिषद 'सामान्य' श्रेणी में आते हैं क्योंकि ये किसी विशिष्ट देवता (विष्णु, शिव या शक्ति) तक सीमित न होकर शुद्ध दर्शन और तत्वमीमांसा की चर्चा करते हैं।",
                                children = listOf(
                                    ScriptureNode(
                                        titleEn = "Shvetashvatara Upanishad",
                                        titleHi = "श्वेताश्वतर उपनिषद",
                                        summaryEn = "Nature of Brahman & Maya",
                                        detailsEn = """
                1. Belonging to Krishna Yajurveda, taught by Sage Shvetashvatara.
                2. Uniquely blends theism (devotion) with monism (oneness).
                3. Identifies the Supreme Reality as Rudra/Shiva, the Lord of Mountains.
                4. Introduces the concept of 'Maya' as the magical power of God (Prakriti).
                5. Describes the soul (Jiva) and God (Ishvara) as two birds on the same tree.
                6. Emphasizes Yoga and meditation to see the hidden fire within.
                7. States: 'By knowing Him who is the ruler of all, one becomes immortal.'
                8. Famous for explicitly mentioning 'Bhakti' (Devotion) to the Guru and God.
            """.trimIndent(),
                                        detailsHi = """
                १. कृष्ण यजुर्वेद का यह ग्रंथ ऋषि श्वेताश्वतर द्वारा रचित है।
                २. यह भक्ति (सगुण) और अद्वैत (निर्गुण) का अनूठा संगम है।
                ३. यह परम सत्य को 'रुद्र/शिव' के रूप में पहचानता है जो पर्वतों के स्वामी हैं।
                ४. यह 'माया' को ईश्वर की जादुई शक्ति (प्रकृति) के रूप में प्रस्तुत करता है।
                ५. जीव और ईश्वर को एक ही वृक्ष पर बैठे दो पक्षियों के रूप में वर्णित करता है।
                ६. भीतर छिपी अग्नि (आत्मा) को देखने के लिए योग और ध्यान पर जोर देता है।
                ७. कथन: 'उस शासक को जानकर ही मनुष्य अमर हो जाता है।'
                ८. यह 'भक्ति' शब्द का स्पष्ट उल्लेख करने वाले प्राचीनतम ग्रंथों में से एक है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Kaushitaki Upanishad",
                                        titleHi = "कौषीतकि उपनिषद",
                                        summaryEn = "Prana is Brahman",
                                        detailsEn = """
                1. A profound Rigvedic text focusing on the Life Force (Prana).
                2. Describes the two paths after death: Devayana (Gods) and Pitryana (Fathers).
                3. Contains the dialogue between King Pratardana and Lord Indra.
                4. Indra declares: 'I am Prana, the conscious Self. Meditate on me as Life.'
                5. Explains that speech, sight, and mind are subservient to Prana.
                6. Discusses the reincarnation cycle based on one's Karma and knowledge.
                7. Rejects mere external rituals in favor of internal meditation.
                8. Teaches that the Knower (Subject) cannot be known as an Object.
            """.trimIndent(),
                                        detailsHi = """
                १. ऋग्वेद का यह ग्रंथ 'प्राण' (जीवन शक्ति) की महिमा पर केंद्रित है।
                २. मृत्यु के बाद के दो मार्गों का वर्णन: देवयान (प्रकाश) और पितृयान (अंधकार)।
                ३. इसमें राजा प्रतर्दन और देवराज इंद्र के बीच का संवाद है।
                ४. इंद्र घोषणा करते हैं: 'मैं ही प्राण हूँ, मुझे ही जीवन और अमृत मानकर पूजो।'
                ५. समझाता है कि वाणी, दृष्टि और मन प्राण के अधीन हैं।
                ६. कर्म और ज्ञान के आधार पर पुनर्जन्म चक्र की व्याख्या करता है।
                ७. यह केवल बाहरी कर्मकांडों को खारिज कर आंतरिक ध्यान पर जोर देता है।
                ८. यह सिखाता है कि 'जानने वाले' (ज्ञाता) को वस्तु की तरह जाना नहीं जा सकता।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Maitrayani Upanishad",
                                        titleHi = "मैत्रायणी उपनिषद",
                                        summaryEn = "Yoga and Renunciation",
                                        detailsEn = """
                1. A dialogue between King Brihadratha and Sage Shakayana.
                2. Starts with a pessimistic view of the body as a bag of filth and decay.
                3. Teaches the six-limbed (Shadanga) Yoga to transcend the body.
                4. Explains how the pure Atman enters the body and becomes trapped by Gunas.
                5. Distinguishes between the Elemental Self (Bhutatman) and the True Self.
                6. Mentions the mind as the cause of bondage and liberation (Mana eva manushyanam).
                7. Describes the transformation of the mind through meditation on OM.
                8. Concludes with the realization that 'I am That'.
            """.trimIndent(),
                                        detailsHi = """
                १. राजा बृहद्रथ और ऋषि शाकायन के बीच का संवाद।
                २. इसकी शुरुआत शरीर को मल-मूत्र और विनाश का घर बताने वाले वैराग्य से होती है।
                ३. शरीर से परे जाने के लिए 'षडंग योग' (छह अंगों वाला योग) सिखाता है।
                ४. समझाता है कि शुद्ध आत्मा शरीर में प्रवेश कर गुणों में कैसे फंस जाती है।
                ५. 'भूतात्मा' (शरीर भाव) और 'सत्यात्मा' (वास्तविक स्वरूप) में भेद करता है।
                ६. प्रसिद्ध श्लोक: 'मन ही मनुष्यों के बंधन और मोक्ष का कारण है।'
                ७. ॐ के ध्यान द्वारा मन के रूपांतरण का वर्णन करता है।
                ८. इसका समापन 'सोऽहं' (वह मैं हूँ) की अनुभूति के साथ होता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Subala Upanishad",
                                        titleHi = "सुबाल उपनिषद",
                                        summaryEn = "Origin of the Universe",
                                        detailsEn = """
                1. A dialogue between Sage Subala and Brahma, the Creator.
                2. Describes the creation of the universe from Nothingness (Asat).
                3. Details the anatomy of the universe and the human body (Nadis).
                4. Explains the process of Pralaya (Dissolution) where Earth dissolves into Water, etc.
                5. Describes the 'Antaryamin' (Inner Ruler) who dwells in all beings but is unknown to them.
                6. 'He is the Seer not seen, the Hearer not heard.'
                7. Discusses the Dahara (heart-space) where the soul resides.
                8. Teaches total detachment as the means to realizing the Inner Ruler.
            """.trimIndent(),
                                        detailsHi = """
                १. ऋषि सुबाल और ब्रह्मा (रचयिता) के बीच का संवाद।
                २. यह 'असत्' (शून्य) से ब्रह्मांड की उत्पत्ति का वर्णन करता है।
                ३. ब्रह्मांड और मानव शरीर (नाड़ियों) की संरचना का विवरण देता है।
                ४. प्रलय की प्रक्रिया समझाता है: पृथ्वी जल में, जल अग्नि में विलीन होता है।
                ५. 'अंतर्यामी' का वर्णन: जो सभी प्राणियों में रहता है पर वे उसे नहीं जानते।
                ६. 'वह बिना देखा गया द्रष्टा है, और बिना सुना गया श्रोता है।'
                ७. हृदय-आकाश (दहर) की चर्चा जहां आत्मा निवास करती है।
                ८. अंतर्यामी को जानने के लिए पूर्ण वैराग्य का उपदेश देता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Mantrika Upanishad",
                                        titleHi = "मन्त्रिक उपनिषद",
                                        summaryEn = "Power of Sound",
                                        detailsEn = """
                1. Focuses on the mystical nature of the Hamsa mantra ('So-Ham').
                2. Explains the relationship between the Soul (Jiva) and the Universe (Jagat).
                3. Describes the different states of the soul using the metaphor of a Swan.
                4. Identifies the body as a house with pillars (bones) and thatch (skin).
                5. Teaches that the Soul is distinct from the 24 elements of Prakriti.
                6. 'One who knows the Mantra knows the essence of the Vedas.'
                7. Describes the invisible thread (Sutra) that holds the universe together.
                8. Meditating on the 'Unstruck Sound' (Anahata) leads to liberation.
            """.trimIndent(),
                                        detailsHi = """
                १. यह 'हंस मंत्र' (सोऽहं) की रहस्यमयी प्रकृति पर केंद्रित है।
                २. जीव (आत्मा) और जगत (संसार) के बीच के संबंध को समझाता है।
                ३. हंस (स्वान) के रूपक का उपयोग करके आत्मा की अवस्थाओं का वर्णन करता है।
                ४. शरीर को हड्डियों के खंभे और त्वचा की छत वाला घर बताता है।
                ५. सिखाता है कि आत्मा प्रकृति के २४ तत्वों से बिल्कुल अलग है।
                ६. 'जो मंत्र को जानता है, वह वेदों के सार को जानता है।'
                ७. उस अदृश्य सूत्र (धागे) का वर्णन करता है जो ब्रह्मांड को थामे हुए है।
                ८. 'अनाहत नाद' (बिना बजाया हुआ शब्द) पर ध्यान करने से मोक्ष मिलता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Sarvasara Upanishad",
                                        titleHi = "सर्वसार उपनिषद",
                                        summaryEn = "Glossary of Vedanta",
                                        detailsEn = """
                1. Acts as a philosophical dictionary defining key Vedantic terms.
                2. Asks questions like: What is Bondage? What is Moksha? What is Avidya?
                3. Defines 'Deha' (Body) as the field of enjoyment and suffering.
                4. Defines 'Jiva' as the consciousness falsely identifying with the body.
                5. Defines 'Maya' as the beginningless ignorance causing duality.
                6. Defines 'Brahman' as the Witness, eternal and pure.
                7. Explains the five states: Waking, Dreaming, Deep Sleep, Turiya, and Turiyatita.
                8. Essential for beginners to understand the terminology of the Upanishads.
            """.trimIndent(),
                                        detailsHi = """
                १. यह वेदांत के मुख्य शब्दों को परिभाषित करने वाले शब्दकोश जैसा है।
                २. प्रश्न पूछता है: बंधन क्या है? मोक्ष क्या है? अविद्या क्या है?
                ३. 'देह' को सुख और दुख भोगने का क्षेत्र परिभाषित करता है।
                ४. 'जीव' वह चेतना है जो गलती से शरीर को 'मैं' मान लेती है।
                ५. 'माया' को अनादि अज्ञान बताया है जो द्वैत पैदा करता है।
                ६. 'ब्रह्म' को साक्षी, नित्य और शुद्ध बताया गया है।
                ७. पांच अवस्थाओं (जाग्रत, स्वप्न, सुषुप्ति, तुरीय, तुर्यातीत) को समझाता है।
                ८. उपनिषदों की शब्दावली समझने के लिए यह अत्यंत आवश्यक ग्रंथ है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Niralamba Upanishad",
                                        titleHi = "निरालम्ब उपनिषद",
                                        summaryEn = "Independent Reality",
                                        detailsEn = """
                1. Meaning 'Supportless', implying Brahman stands alone without support.
                2. A series of radical questions challenging established norms.
                3. 'Who is Vishnu? Who is Shiva?' Answer: Aspects of the One Self.
                4. 'What is Caste (Varna)?' Answer: The body has no caste, only the Self exists.
                5. 'What is Hell/Heaven?' Answer: Sat-Chit-Ananda is heaven, worldly attachment is hell.
                6. Destroys the dependence on rituals, karma, and external gods.
                7. Declares that ignorance is the only impurity and knowledge the only purity.
                8. Teaches that the realized soul depends on nothing but his own Self.
            """.trimIndent(),
                                        detailsHi = """
                १. 'निरालम्ब' का अर्थ है 'बिना आधार के', यानी ब्रह्म अपने आप में पूर्ण है।
                २. यह स्थापित मान्यताओं को चुनौती देने वाले क्रांतिकारी प्रश्न पूछता है।
                ३. 'विष्णु कौन? शिव कौन?' उत्तर: सब एक ही आत्मा के रूप हैं।
                ४. 'जाति क्या है?' उत्तर: शरीर की कोई जाति नहीं, केवल आत्मा सत्य है।
                ५. 'स्वर्ग/नरक क्या है?' उत्तर: सच्चिदानंद स्वर्ग है, संसार में आसक्ति नरक है।
                ६. यह कर्मकांड और बाहरी देवताओं पर निर्भरता को नष्ट करता है।
                ७. घोषणा करता है कि अज्ञान ही एकमात्र अशुद्धि है और ज्ञान ही पवित्रता है।
                ८. सिखाता है कि ज्ञानी व्यक्ति किसी पर निर्भर नहीं रहता, केवल आत्मा पर।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Shukarahasya Upanishad",
                                        titleHi = "शुकराहास्य उपनिषद",
                                        summaryEn = "Secret of Sage Shuka",
                                        detailsEn = """
                1. Describes the secret teaching given by Lord Shiva to Sage Shuka (son of Vyasa).
                2. Focuses on the four Mahavakyas (Great Sayings) of the Vedas.
                3. 'Prajnanam Brahma' (Rigveda), 'Aham Brahmasmi' (Yajurveda).
                4. 'Tat Tvam Asi' (Samaveda), 'Ayam Atma Brahma' (Atharvaveda).
                5. Explains that repeating the Pranava (OM) is the essence of worship.
                6. Discusses the six limbs of OM and their relation to liberation.
                7. Teaches that the Jiva is merely a reflection of Brahman in the mind.
                8. By realizing the Mahavakyas, one merges into the Absolute instantly.
            """.trimIndent(),
                                        detailsHi = """
                १. भगवान शिव द्वारा ऋषि शुकदेव (व्यास के पुत्र) को दिए गए गुप्त उपदेश का वर्णन।
                २. यह वेदों के चार महावाक्यों पर केंद्रित है।
                ३. 'प्रज्ञानं ब्रह्म' (ऋग्वेद), 'अहं ब्रह्मास्मि' (यजुर्वेद)।
                ४. 'तत्त्वमसि' (सामवेद), 'अयम् आत्मा ब्रह्म' (अथर्ववेद)।
                ५. यह बताता है कि प्रणव (ॐ) का जप ही पूजा का सार है।
                ६. ॐ के छह अंगों और मोक्ष से उनके संबंध की चर्चा करता है।
                ७. सिखाता है कि जीव केवल मन में ब्रह्म का प्रतिबिंब है।
                ८. महावाक्यों को अनुभव करके व्यक्ति तत्काल परब्रह्म में लीन हो जाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Vajrasuchika Upanishad",
                                        titleHi = "वज्रसूचिका उपनिषद",
                                        summaryEn = "The Diamond Needle",
                                        detailsEn = """
                1. A critical text dealing with social philosophy and caste.
                2. 'Vajrasuchika' means a needle hard as a diamond that pierces ignorance.
                3. Asks 'Who is a Brahmin?' Is it the body? Life? Knowledge? Karma?
                4. Argues: The body involves all castes; Knowledge is found in all.
                5. Concludes: A Brahmin is ONE who has realized the Supreme Brahman.
                6. Rejects birth or lineage as the basis for spiritual status.
                7. Emphasizes virtues like lack of desire, peace, and self-control.
                8. Declares that anyone who knows the Self is a true Brahmin.
            """.trimIndent(),
                                        detailsHi = """
                १. यह सामाजिक दर्शन और जाति व्यवस्था पर प्रहार करने वाला तीक्ष्ण ग्रंथ है।
                २. 'वज्रसूचिका' का अर्थ है हीरे जैसी कठोर सुई जो अज्ञान को भेद देती है।
                ३. प्रश्न: 'ब्राह्मण कौन है?' क्या शरीर? जीव? ज्ञान? या कर्म?
                ४. तर्क: शरीर तो सबका समान है; ज्ञान शूद्रों में भी हो सकता है।
                ५. निष्कर्ष: ब्राह्मण वही है जिसने परब्रह्म (ईश्वर) का साक्षात्कार किया हो।
                ६. यह जन्म या वंश को श्रेष्ठता का आधार मानने से इंकार करता है।
                ७. यह काम-क्रोध रहित, शांत और संयमित होने को ब्राह्मण का लक्षण बताता है।
                ८. घोषणा करता है कि आत्म-ज्ञानी व्यक्ति ही सच्चा ब्राह्मण है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Atmaprabodha Upanishad",
                                        titleHi = "आत्मप्रबोध उपनिषद",
                                        summaryEn = "Awakening of the Self",
                                        detailsEn = """
                1. Focuses on meditating on the difference between the Body and the Soul.
                2. Uses the analogy of the Pot and the Space inside the Pot (Ghatakasha).
                3. Teaches that the Soul is the witness, untouched by the body's actions.
                4. Describes the chanting of OM as the bow and the Soul as the arrow.
                5. The target is Brahman; one must strike it with undistracted attention.
                6. Warns against the illusion of 'Mine' and 'I' related to the physical form.
                7. States that even a moment of realization destroys heaps of past Karma.
                8. 'I am not the doer, I am not the enjoyer, I am pure Consciousness.'
            """.trimIndent(),
                                        detailsHi = """
                १. शरीर और आत्मा के बीच के भेद पर ध्यान केंद्रित करता है।
                २. घड़े और उसके भीतर के आकाश (घटाकाश) के उदाहरण का उपयोग करता है।
                ३. सिखाता है कि आत्मा साक्षी है, शरीर के कार्यों से अछूती है।
                ४. ॐ को धनुष और आत्मा को तीर बताने वाला प्रसिद्ध रूपक।
                ५. लक्ष्य ब्रह्म है; उसे एकाग्र मन से भेदना चाहिए।
                ६. शरीर से जुड़े 'मैं' और 'मेरा' के भ्रम के खिलाफ चेतावनी देता है।
                ७. बताता है कि एक क्षण का ज्ञान भी पापों के पहाड़ को भस्म कर देता है।
                ८. 'मैं कर्ता नहीं, मैं भोक्ता नहीं, मैं शुद्ध चेतना हूँ।'
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Skanda Upanishad",
                                        titleHi = "स्कन्द उपनिषद",
                                        summaryEn = "Wisdom of Kartikeya",
                                        detailsEn = """
                1. A dialogue featuring Skanda (Lord Kartikeya/Murugan).
                2. Teaches the absolute unity between Lord Vishnu and Lord Shiva.
                3. Famous verse: 'Shiva is Vishnu, and Vishnu is Shiva' (Shivasya Hridayam Vishnuh).
                4. Describes the body as a temple and the Jiva as the eternal Shiva.
                5. Recommends dropping the waste of 'Nirmalya' (ignorance/ego).
                6. Defines true worship as the realization of non-duality (Abheda).
                7. States that the Self is self-luminous and needs no other light.
                8. Ends with the assertion that the realized soul is the Supreme Brahman.
            """.trimIndent(),
                                        detailsHi = """
                १. भगवान स्कंद (कार्तिकेय/मुरुगन) द्वारा दिया गया ज्ञान।
                २. यह भगवान विष्णु और भगवान शिव के बीच पूर्ण एकता सिखाता है।
                ३. प्रसिद्ध श्लोक: 'शिव ही विष्णु हैं, और विष्णु ही शिव हैं।'
                ४. शरीर को मंदिर और जीव को सनातन शिव के रूप में वर्णित करता है।
                ५. 'निर्माल्य' (अज्ञान/अहंकार) के कचरे को त्यागने की सलाह देता है।
                ६. सच्ची पूजा को अद्वैत (भेदभाव रहित) की अनुभूति बताता है।
                ७. कहता है कि आत्मा स्वयं प्रकाशमान है, उसे किसी और प्रकाश की आवश्यकता नहीं।
                ८. निष्कर्ष: आत्म-ज्ञानी ही साक्षात परब्रह्म है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Mahanarayana Upanishad",
                                        titleHi = "महानारायण उपनिषद",
                                        summaryEn = "The Cosmic Person",
                                        detailsEn = """
                1. A major text used in daily prayers (Sandhyavandanam).
                2. Extols Narayana as the Supreme Cosmic Purusha.
                3. Describes the 'Dahar Akasha' (Space in the Heart) where God resides.
                4. Contains the famous mantras like 'Narayana Sukta' and 'Durga Sukta'.
                5. Equates all deities (Brahma, Shiva, Indra, Time) with Narayana.
                6. Discusses the path of Renunciation (Nyasa) as superior to rituals.
                7. Beautifully describes the flame of life burning in the heart lotus.
                8. 'Whatever is seen or heard in this universe, Narayana pervades it all.'
            """.trimIndent(),
                                        detailsHi = """
                १. दैनिक प्रार्थनाओं (संध्यावंदन) में उपयोग किया जाने वाला प्रमुख ग्रंथ।
                २. नारायण को सर्वोच्च ब्रह्मांडीय पुरुष के रूप में महिमामंडित करता है।
                ३. हृदय-आकाश (दहर) का वर्णन करता है जहां ईश्वर निवास करते हैं।
                ४. इसमें 'नारायण सूक्त' और 'दुर्गा सूक्त' जैसे प्रसिद्ध मंत्र शामिल हैं।
                ५. सभी देवताओं (ब्रह्मा, शिव, इंद्र, काल) को नारायण का रूप बताता है।
                ६. कर्मकांड से श्रेष्ठ 'न्यास' (त्याग) के मार्ग पर चर्चा करता है।
                ७. हृदय कमल में जलने वाली जीवन ज्योति का सुंदर वर्णन।
                ८. 'इस ब्रह्मांड में जो कुछ भी देखा या सुना जाता है, नारायण उन सब में व्याप्त हैं।'
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Paingala Upanishad",
                                        titleHi = "पैंगल उपनिषद",
                                        summaryEn = "Dialogue on Creation",
                                        detailsEn = """
                1. A dialogue between Sage Paingala and the great Yajnavalkya.
                2. Detailed explanation of 'Panchikaranam' (Quintuplication of elements).
                3. Explains how the gross universe is built from subtle elements.
                4. Describes the four states of the Soul and the three Gunas.
                5. Defines the famous analogy of the reflection of the sun in water jars.
                6. Just as many suns appear in many pots, one Soul appears as many Jivas.
                7. Discusses the nature of Moksha: Burning the seed of rebirth.
                8. 'The Guru is the pilot, knowledge is the boat, the Self is the shore.'
            """.trimIndent(),
                                        detailsHi = """
                १. ऋषि पैंगल और महान याज्ञवल्क्य के बीच का संवाद।
                २. 'पंचीकरण' (तत्वों का मिश्रण) की विस्तृत व्याख्या।
                ३. समझाता है कि सूक्ष्म तत्वों से स्थूल ब्रह्मांड कैसे बनता है।
                ४. आत्मा की चार अवस्थाओं और तीन गुणों का वर्णन करता है।
                ५. पानी के घड़ों में सूर्य के प्रतिबिंब का प्रसिद्ध उदाहरण।
                ६. जैसे कई घड़ों में कई सूर्य दिखते हैं, वैसे ही एक आत्मा कई जीव दिखती है।
                ७. मोक्ष का स्वरूप: पुनर्जन्म के बीज को जला देना।
                ८. 'गुरु नाविक है, ज्ञान नाव है, और आत्मा ही वह किनारा है।'
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Bhikshuka Upanishad",
                                        titleHi = "भिक्षुक उपनिषद",
                                        summaryEn = "Types of Monks",
                                        detailsEn = """
                1. Classifies spiritual seekers (Mendicants) into four categories.
                2. Kutichaka: Lives in a hut, eats food from family, wears tuft/thread.
                3. Bahudaka: Wanders, begs from select houses, wears tuft/thread.
                4. Hamsa: Wanders freely, stays one night in a village, performs penance.
                5. Paramahamsa: The highest stage; no tuft, no thread, no rules.
                6. Paramahamsas are like Samvartaka or Dattatreya (Avadhutas).
                7. They see gold and mud as equal and are beyond social norms.
                8. Their only clothing is the directions (Digambara) or a loincloth.
            """.trimIndent(),
                                        detailsHi = """
                १. आध्यात्मिक साधकों (भिक्षुओं) को चार श्रेणियों में वर्गीकृत करता है।
                २. कुटीचक: कुटिया में रहता है, परिवार से भोजन लेता है, शिखा-सूत्र पहनता है।
                ३. बहूदक: भ्रमण करता है, चयनित घरों से भिक्षा लेता है, शिखा-सूत्र रखता है।
                ४. हंस: मुक्त रूप से घूमता है, एक गांव में एक रात, तपस्या करता है।
                ५. परमहंस: सर्वोच्च अवस्था; न शिखा, न सूत्र, न कोई नियम।
                ६. परमहंस संवर्तक या दत्तात्रेय (अवधूत) की तरह होते हैं।
                ७. वे सोने और मिट्टी को एक समान देखते हैं और सामाजिक नियमों से परे हैं।
                ८. दिशाएं ही उनके वस्त्र हैं (दिगंबर) या केवल कोपीन पहनते हैं।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Shariraka Upanishad",
                                        titleHi = "शारीरक उपनिषद",
                                        summaryEn = "Nature of the Body",
                                        detailsEn = """
                1. Analyzes the composition of the physical body (Sharira).
                2. Elements: Earth (bones/flesh), Water (blood), Fire (hunger), Air (breath), Space.
                3. Associates sense organs (Jnanendriyas) with the elements.
                4. Lists the three Doshas: Vata, Pitta, Kapha.
                5. Explains the Gunas: Sattva (peace), Rajas (passion), Tamas (dullness).
                6. Describes how the Jiva becomes bound by identifying with this mixture.
                7. Unlike other texts focusing on Spirit, this focuses on Matter analysis.
                8. Teaches discrimination between the composite body and the pure Self.
            """.trimIndent(),
                                        detailsHi = """
                १. भौतिक शरीर (शरीर) की संरचना का विश्लेषण करता है।
                २. तत्व: पृथ्वी (हड्डियां/मांस), जल (रक्त), अग्नि (भूख), वायु (श्वास), आकाश।
                ३. ज्ञानेंद्रियों को तत्वों के साथ जोड़ता है।
                ४. तीन दोषों को सूचीबद्ध करता है: वात, पित्त, कफ।
                ५. गुणों की व्याख्या: सत्व (शांति), रजस (आवेश), तमस (जड़ता)।
                ६. बताता है कि जीव इस मिश्रण के साथ पहचान करके कैसे बंध जाता है।
                ७. यह आत्मा के बजाय पदार्थ (शरीर) के विश्लेषण पर केंद्रित है।
                ८. शरीर और शुद्ध आत्मा के बीच विवेक (भेद) करना सिखाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Ekakshara Upanishad",
                                        titleHi = "एकाक्षर उपनिषद",
                                        summaryEn = "The One Syllable",
                                        detailsEn = """
                1. Meditates on the 'One Syllable' (Ekakshara) which is the Supreme.
                2. Usually refers to OM, but also the undifferentiated Absolute.
                3. Describes the Supreme as the womb of the universe (Hiranyagarbha).
                4. He is the past, present, and future; the unaging Ancient One.
                5. Describes the cosmos as His body: Sky is the head, Earth the feet.
                6. He is the fire that consumes the world and the rain that nourishes it.
                7. Teaches that ignorance creates duality, while knowledge reveals Oneness.
                8. A poetic hymn to the immanence and transcendence of God.
            """.trimIndent(),
                                        detailsHi = """
                १. 'एकाक्षर' (एक अक्षर) पर ध्यान, जो सर्वोच्च है।
                २. यह आमतौर पर ॐ को संदर्भित करता है, लेकिन निराकार ब्रह्म को भी।
                ३. परमात्मा को ब्रह्मांड का गर्भ (हिरण्यगर्भ) बताता है।
                ४. वह भूत, वर्तमान और भविष्य है; वह कभी न बूढ़ा होने वाला पुरातन पुरुष है।
                ५. ब्रह्मांड उसका शरीर है: आकाश सिर है, पृथ्वी पैर है।
                ६. वह प्रलय की अग्नि है और जीवन देने वाली वर्षा भी।
                ७. सिखाता है कि अज्ञान द्वैत पैदा करता है, जबकि ज्ञान एकता दिखाता है।
                ८. ईश्वर की सर्वव्यापकता का एक सुंदर काव्यात्मक वर्णन।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Surya Upanishad",
                                        titleHi = "सूर्य उपनिषद",
                                        summaryEn = "The Sun as Brahman",
                                        detailsEn = """
                1. A text from the Atharvaveda dedicated to Surya (The Sun).
                2. Declares: 'Aditya is Brahman' (The Sun is the Absolute).
                3. States that all beings emerge from the Sun and dissolve into Him.
                4. Describes the Sun as the soul of the moving and unmoving world.
                5. Contains the 'Surya Gayatri' mantra along with Beeja mantras.
                6. Mentions the Golden Person (Hiranmaya Purusha) seen within the Solar orb.
                7. Prescribes Sun worship for health, intellect, and longevity.
                8. Ends with the fruit of reciting this Vidya: Freedom from sins.
            """.trimIndent(),
                                        detailsHi = """
                १. अथर्ववेद का ग्रंथ जो भगवान सूर्य को समर्पित है।
                २. घोषणा: 'आदित्य ही ब्रह्म है' (सूर्य ही परम सत्य है)।
                ३. बताता है कि सभी प्राणी सूर्य से उत्पन्न होते हैं और उसी में विलीन होते हैं।
                ४. सूर्य को जगत की आत्मा (सूर्य आत्मा जगतस्तस्युषश्च) बताता है।
                ५. इसमें बीज मंत्रों के साथ 'सूर्य गायत्री' मंत्र शामिल है।
                ६. सौर मंडल के भीतर दिखने वाले 'हिरण्मय पुरुष' (स्वर्ण पुरुष) का वर्णन।
                ७. स्वास्थ्य, बुद्धि और लंबी आयु के लिए सूर्य उपासना का विधान।
                ८. फलश्रुति: इस विद्या का पाठ पापों से मुक्ति दिलाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Akshi Upanishad",
                                        titleHi = "अक्षि उपनिषद",
                                        summaryEn = "Wisdom of the Eye",
                                        detailsEn = """
                1. 'Akshi' means Eye. Included in the Krishna Yajurveda.
                2. Part 1 focuses on Chakshushmati Vidya (Science of Vision/Sun worship).
                3. Used for curing eye diseases and gaining spiritual insight.
                4. Part 2 focuses on Brahma-Vidya (Knowledge of the Self).
                5. Describes the seven stages of Yoga (Sapta Bhumika).
                6. Stages range from 'Good desire' (Subheccha) to 'Transcendence' (Turyaga).
                7. Teaches the dissolution of the mind (Manonasha).
                8. Explains how the wise live in the world like a lotus leaf in water.
            """.trimIndent(),
                                        detailsHi = """
                १. 'अक्षि' का अर्थ है नेत्र। यह कृष्ण यजुर्वेद का हिस्सा है।
                २. भाग १: चाक्षुष्मती विद्या (नेत्र रोग निवारण और सूर्य उपासना) पर केंद्रित।
                ३. इसका उपयोग दृष्टि दोष ठीक करने और दिव्य दृष्टि पाने के लिए होता है।
                ४. भाग २: ब्रह्म-विद्या (आत्म-ज्ञान) पर केंद्रित है।
                ५. ज्ञान की सात भूमिकाओं (सप्त भूमिका) का वर्णन करता है।
                ६. शुभेच्छा (अच्छी इच्छा) से लेकर तुर्यगा (समाधि) तक के चरण।
                ७. मनोनाश (मन के लय) की प्रक्रिया सिखाता है।
                ८. बताता है कि ज्ञानी संसार में जल में कमल पत्र की तरह कैसे रहता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Adhyatma Upanishad",
                                        titleHi = "अध्यात्म उपनिषद",
                                        summaryEn = "The Inner Self",
                                        detailsEn = """
                1. Focuses on the 'Adhyatma' - that which pertains to the Self.
                2. Teaches the unborn, immortal nature of the Spirit using the Sky analogy.
                3. Just as pot-space merges into infinite space, the soul merges into Brahman.
                4. Strongly advocates for the destruction of 'Adhyasa' (Superimposition).
                5. Superimposition is mistaking the body for the Self.
                6. Describes the state of Samadhi where no duality exists.
                7. 'I am without form, without change, I am pure Bliss.'
                8. Teaches that Prarabdha Karma affects the body, but not the realized Soul.
            """.trimIndent(),
                                        detailsHi = """
                १. 'अध्यात्म' पर केंद्रित - वह जो आत्मा से संबंधित है।
                २. आकाश के उदाहरण से आत्मा की अजन्मा और अमर प्रकृति को समझाता है।
                ३. जैसे घड़े का आकाश महाकाश में मिलता है, वैसे ही आत्मा ब्रह्म में मिलती है।
                ४. 'अध्यास' (भ्रम/आरोपण) के विनाश की वकालत करता है।
                ५. शरीर को 'मैं' मानना ही सबसे बड़ा अध्यास है।
                ६. समाधि की अवस्था का वर्णन जहां कोई द्वैत नहीं रहता।
                ७. 'मैं निराकार हूँ, विकार रहित हूँ, मैं शुद्ध आनंद हूँ।'
                ८. सिखाता है कि प्रारब्ध कर्म शरीर को प्रभावित करता है, ज्ञानी आत्मा को नहीं।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Savitri Upanishad",
                                        titleHi = "सावित्री उपनिषद",
                                        summaryEn = "Secret of Gayatri",
                                        detailsEn = """
                1. Explores the deeper meaning of the Gayatri Mantra and Savitri.
                2. Distinction: 'Savitr' is the Creator (Sun), 'Savitri' is the Creative Power.
                3. Pairs elements: Earth is Savitri, Fire is Savitr; Water is Savitri, Varuna is Savitr.
                4. Identifies the two as inseparable energy and matter.
                5. Explains the mystical geography of the mantra (Bhur, Bhuvah, Svah).
                6. Describes the attainment of 'Savitri-Vidya' leading to immortality.
                7. It is a Tantric/Yogic exposition of the Vedic solar power.
                8. Teaches that realizing the unity of Energy and Source is liberation.
            """.trimIndent(),
                                        detailsHi = """
                १. गायत्री मंत्र और सावित्री के गहरे अर्थ की खोज करता है।
                २. भेद: 'सवितृ' रचयिता (पुरुष/सूर्य) है, 'सावित्री' शक्ति (प्रकृति) है।
                ३. जोड़े: पृथ्वी सावित्री है, अग्नि सवितृ है; जल सावित्री है, वरुण सवितृ है।
                ४. यह दोनों को अविभाज्य ऊर्जा और स्रोत के रूप में पहचानता है।
                ५. व्याहृतियों (भूर, भुवः, स्वः) के रहस्यमय भूगोल को समझाता है।
                ६. 'सावित्री-विद्या' की प्राप्ति से अमरता का वर्णन।
                ७. यह वैदिक सौर ऊर्जा का तांत्रिक/योगिक विवरण है।
                ८. शक्ति और शक्तिमान की एकता को जानना ही मुक्ति है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Atma Upanishad",
                                        titleHi = "आत्मा उपनिषद",
                                        summaryEn = "Nature of the Soul",
                                        detailsEn = """
                1. A direct discourse on the properties of the Atman.
                2. Distinguishes between three types of self-concepts:
                3. Bahyatman (Outer self/Body): Flesh, skin, bones.
                4. Antaratman (Inner self/Mind): Psychology, intellect, ego.
                5. Paramatman (Supreme Self): The Witness, formless, eternal.
                6. Describes the Paramatman as free from old age, death, and sorrow.
                7. He is not born, he does not die, he is the light of lights.
                8. Teaches us to discard the first two selves and identify with the Third.
            """.trimIndent(),
                                        detailsHi = """
                १. आत्मा के गुणों पर सीधा उपदेश।
                २. स्वयं (Self) की तीन अवधारणाओं में अंतर करता है:
                ३. बाह्यात्मा (शरीर): मांस, त्वचा, हड्डियां।
                ४. अंतरात्मा (मन): मनोविज्ञान, बुद्धि, अहंकार।
                ५. परमात्मा (सर्वोच्च आत्मा): साक्षी, निराकार, शाश्वत।
                ६. परमात्मा को बुढ़ापे, मृत्यु और दुख से मुक्त बताया गया है।
                ७. न वह जन्म लेता है, न मरता है; वह ज्योतियों की ज्योति है।
                ८. पहले दो को त्यागकर तीसरे (परमात्मा) के साथ पहचान करने का उपदेश।
            """.trimIndent()
                                    )
                                )
                            ),
                            // 3. SANNYASA (RENUNCIATION)
                            ScriptureNode(
                                titleEn = "3. Sannyasa (Renunciation - 19)",
                                titleHi = "३. संन्यास (त्याग - १९)",
                                summaryEn = "Monastic Life & Asceticism",
                                detailsEn = "These Upanishads describe the path of the Sannyasi (Monk), detailing the rules of renunciation, the rejection of social norms (caste/rituals), and the state of the Avadhuta (Liberated Soul).",
                                detailsHi = "ये उपनिषद संन्यासी के मार्ग का वर्णन करते हैं, जिसमें त्याग के नियम, सामाजिक मानदंडों (जाति/कर्मकांड) का अस्वीकरण और अवधूत (मुक्त आत्मा) की अवस्था का विवरण है।",
                                children = listOf(
                                    ScriptureNode(
                                        titleEn = "Brahma Upanishad",
                                        titleHi = "ब्रह्मा उपनिषद",
                                        summaryEn = "The Four States",
                                        detailsEn = """
                1. Taught by Sage Pippalada to Shaunaka regarding the nature of the body and soul.
                2. Divides the Self into four quarters (Chatushpat) correlated with the four states of consciousness.
                3. Declares that the true Sannyasi gives up the external Shikha (tuft) and Sutra (thread).
                4. The true 'Sacred Thread' is the realization of the supreme Brahman.
                5. The true 'Tuft' (Shikha) is the flame of knowledge (Jnana).
                6. Describes the Atman as the inner controller of all gods and beings.
                7. Teaches that one should live in the world detached, like the moon in water.
                8. Emphasizes that rituals are for the ignorant; knowledge is for the wise.
            """.trimIndent(),
                                        detailsHi = """
                १. ऋषि पिप्पलाद द्वारा शौनक को शरीर और आत्मा के स्वरूप पर दिया गया उपदेश।
                २. आत्मा को चार चरणों (चतुष्पाद) में विभाजित करता है जो चेतना की चार अवस्थाओं से जुड़े हैं।
                ३. घोषणा करता है कि सच्चा संन्यासी बाहरी शिखा (चोटी) और सूत्र (जनेऊ) त्याग देता है।
                ४. सच्चा 'यज्ञोपवीत' (जनेऊ) परम ब्रह्म का साक्षात्कार है।
                ५. सच्ची 'शिखा' ज्ञान की ज्योति है, न कि बालों का गुच्छा।
                ६. आत्मा को सभी देवताओं और प्राणियों का आंतरिक नियंत्रक बताता है।
                ७. सिखाता है कि संसार में वैसे ही निर्लिप्त रहो जैसे पानी में चंद्रमा का प्रतिबिंब।
                ८. कर्मकांड अज्ञानी के लिए हैं; ज्ञान ही बुद्धिमान का मार्ग है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Jabala Upanishad",
                                        titleHi = "जाबाल उपनिषद",
                                        summaryEn = "Renunciation Anytime",
                                        detailsEn = """
                1. Famous dialogue between Yajnavalkya and Brihaspati regarding the Kurukshetra of the soul.
                2. Identifies 'Avimukta' (Varanasi/Kashi) as the space between the eyebrows (Ajna Chakra).
                3. Introduces the radical concept of 'Vidwat Sannyasa' (Renunciation of the Wise).
                4. States one can renounce the very day detachment arises, regardless of age or stage.
                5. 'Let him renounce from Brahmacharya, or Grihastha, or Vanaprastha.'
                6. Describes the sacred ash (Bhasma) bath to purify the body.
                7. The Sannyasi is one who wanders naked or clothed, seeing Brahman in all.
                8. Describes the Paramahamsa as one who has no signs, no caste, and no dharma.
            """.trimIndent(),
                                        detailsHi = """
                १. याज्ञवल्क्य और बृहस्पति के बीच आत्मा के कुरुक्षेत्र (अविमुक्त) पर प्रसिद्ध संवाद।
                २. 'अविमुक्त' (काशी) को भौंहों के बीच के स्थान (आज्ञा चक्र) के रूप में पहचानता है।
                ३. 'विद्वत संन्यास' (ज्ञानियों का संन्यास) की क्रांतिकारी अवधारणा प्रस्तुत करता है।
                ४. कहता है: 'जिस दिन वैराग्य हो, उसी दिन संन्यास ले लेना चाहिए', चाहे कोई भी आश्रम हो।
                ५. 'चाहे ब्रह्मचर्य से, गृहस्थ से या वानप्रस्थ से, सीधे संन्यास लिया जा सकता है।'
                ६. शरीर शुद्धि के लिए भस्म स्नान (भस्म धारण) का वर्णन करता है।
                ७. संन्यासी वह है जो नग्न या वस्त्रधारी हो, पर सबमें ब्रह्म को देखता है।
                ८. परमहंस वह है जिसका कोई चिन्ह, जाति या धर्म नहीं होता।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Aruni Upanishad",
                                        titleHi = "आरुणि उपनिषद",
                                        summaryEn = "Abandoning Rituals",
                                        detailsEn = """
                1. Sage Aruni goes to Prajapati asking, 'How can I stop the rituals completely?'
                2. Prajapati instructs him to abandon sons, brothers, friends, and the sacred thread.
                3. The Sannyasi should give up the Vedic mantras (Swaha, Svadha) and fire sacrifices.
                4. His only staff (Danda) should be the staff of knowledge; the wooden staff is symbolic.
                5. He should eat like medicine, just to sustain life, without craving taste.
                6. He should sleep on the ground and live without a fixed home.
                7. His bath is in the waters of Truth (Satya), not just river water.
                8. Teaches total internal renunciation over mere external wandering.
            """.trimIndent(),
                                        detailsHi = """
                १. ऋषि आरुणि प्रजापति से पूछते हैं, 'मैं कर्मकांडों को पूरी तरह कैसे त्याग सकता हूँ?'
                २. प्रजापति उन्हें पुत्र, भाई, मित्र और यज्ञोपवीत को त्यागने का निर्देश देते हैं।
                ३. संन्यासी को वैदिक मंत्रों (स्वाहा, स्वधा) और अग्नि यज्ञों को छोड़ देना चाहिए।
                ४. उसका असली दंड 'ज्ञान दंड' होना चाहिए; लकड़ी का दंड केवल प्रतीक है।
                ५. उसे भोजन औषधि की तरह करना चाहिए, केवल प्राण रक्षा के लिए, स्वाद के लिए नहीं।
                ६. उसे जमीन पर सोना चाहिए और बिना किसी निश्चित घर के रहना चाहिए।
                ७. उसका स्नान 'सत्य' के जल में है, केवल नदी के पानी में नहीं।
                ८. यह केवल बाहरी भटकाव के बजाय पूर्ण आंतरिक त्याग की शिक्षा देता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Paramahamsa Upanishad",
                                        titleHi = "परमहंस उपनिषद",
                                        summaryEn = "The Supreme Swan",
                                        detailsEn = """
                1. Narada asks the Lord about the path of the Paramahamsa yogis.
                2. The Lord replies that such yogis are rare; even one is the glory of the Vedas.
                3. A Paramahamsa has no staff, no tuft, no thread, and no covering.
                4. He is neither cold nor hot, neither happy nor sad, neither respectful nor disrespectful.
                5. He sees gold and mud with an equal eye.
                6. He has no caste, no family, and no religious duties.
                7. He does not fear society, nor does society fear him.
                8. His only garment is knowledge; he is the visible form of Brahman.
            """.trimIndent(),
                                        detailsHi = """
                १. नारद भगवान से परमहंस योगियों के मार्ग के बारे में पूछते हैं।
                २. भगवान कहते हैं कि ऐसे योगी दुर्लभ हैं; एक भी हो तो वह वेदों की महिमा है।
                ३. परमहंस का न दंड है, न शिखा, न सूत्र, और न ही कोई आवरण।
                ४. वह न सर्दी-गर्मी मानता है, न सुख-दुख, न मान-अपमान।
                ५. वह सोने और मिट्टी को एक समान दृष्टि से देखता है।
                ६. उसकी कोई जाति, परिवार या धार्मिक कर्तव्य नहीं होते।
                ७. न वह समाज से डरता है, न समाज उससे डरता है।
                ८. ज्ञान ही उसका एकमात्र वस्त्र है; वह ब्रह्म का प्रत्यक्ष रूप है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Maitreyi Upanishad",
                                        titleHi = "मैत्रेयी उपनिषद",
                                        summaryEn = "Dialogue on Truth",
                                        detailsEn = """
                1. A dialogue between King Brihadratha and Lord Shakayana (teaching Maitreyi's wisdom).
                2. Describes the body as a temple: Skin is the wall, flesh is the plaster, bones are beams.
                3. The Soul (Atman) is the deity installed in this temple.
                4. Condemns attachment to the body which is a pot of impurities.
                5. 'My mind is my temple, my body is the shrine, Truth is the idol.'
                6. Describes the path of abandoning the ego ('I-ness').
                7. States that one who sees duality is trapped in Samsara.
                8. Liberation is remaining established in the supreme, non-dual silence.
            """.trimIndent(),
                                        detailsHi = """
                १. राजा बृहद्रथ और भगवान शाकायन (मैत्रेयी विद्या) के बीच का संवाद।
                २. शरीर को एक मंदिर बताता है: त्वचा दीवार है, मांस प्लास्टर है, हड्डियां बीम हैं।
                ३. आत्मा इस मंदिर में प्रतिष्ठित देवता है।
                ४. शरीर के प्रति आसक्ति की निंदा करता है जो मल-मूत्र का पात्र है।
                ५. 'मेरा मन मंदिर है, शरीर देवालय है, और सत्य ही मूर्ति है।'
                ६. अहंकार ('मैं-पन') को त्यागने के मार्ग का वर्णन करता है।
                ७. बताता है कि जो द्वैत (भेद) देखता है, वह संसार में फंसा रहता है।
                ८. मोक्ष सर्वोच्च, अद्वैत मौन में स्थित रहना है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Nirvana Upanishad",
                                        titleHi = "निर्वाण उपनिषद",
                                        summaryEn = "The Sutras of Liberation",
                                        detailsEn = """
                1. Written in a Sutra (aphorism) style, describing the state of a liberated sage.
                2. 'Paramahamsa is the sage. The sky is his belief. Truth is his lifestyle.'
                3. 'Compassion is his play. Bliss is his food. Silence is his staff.'
                4. He has no mantra, no meditation, no worship, for he is the Goal itself.
                5. His monastery (Matha) is the void of consciousness.
                6. He fears no one and is attached to nothing.
                7. Describes the destruction of the 'knot of the heart' (Hridaya Granthi).
                8. It is a poetic description of absolute freedom (Kaivalya).
            """.trimIndent(),
                                        detailsHi = """
                १. यह सूत्र शैली में लिखा गया है, जो मुक्त ऋषि की अवस्था का वर्णन करता है।
                २. 'परमहंस ऋषि है। आकाश उसका विश्वास है। सत्य उसकी जीवनशैली है।'
                ३. 'करुणा उसका खेल है। आनंद उसका भोजन है। मौन उसका दंड (सहारा) है।'
                ४. उसका न कोई मंत्र है, न ध्यान, न पूजा, क्योंकि वह स्वयं लक्ष्य है।
                ५. उसका मठ (आश्रम) चेतना का शून्य है।
                ६. वह किसी से नहीं डरता और किसी चीज से नहीं जुड़ता।
                ७. 'हृदय की गांठ' (हृदय ग्रंथि) के विनाश का वर्णन करता है।
                ८. यह पूर्ण स्वतंत्रता (कैवल्य) का काव्यात्मक वर्णन है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Naradaparivrajaka Upanishad",
                                        titleHi = "नारदपरिव्राजक उपनिषद",
                                        summaryEn = "Rules of Wandering",
                                        detailsEn = """
                1. A comprehensive manual on the life of a Parivrajaka (Wandering Monk).
                2. Narrated by Narada, it details the stages: Vairagya -> Sannyasa.
                3. Describes the rituals for entering Sannyasa (shaving head, offering rituals to fire).
                4. Details the behavior: He should move like a worm (carefully), rest like a snake.
                5. He should not stay in one place for more than 3 nights (except in rainy season/Chaturmas).
                6. Classifies monks into six types based on their level of detachment.
                7. Discusses the 'Omkara' meditation as the boat to cross Samsara.
                8. Emphasizes that a monk must be kind to all beings and endure all insults.
            """.trimIndent(),
                                        detailsHi = """
                १. परिव्राजक (घुमक्कड़ साधु) के जीवन पर एक विस्तृत नियमावली।
                २. नारद द्वारा वर्णित, यह चरणों का विवरण देता है: वैराग्य -> संन्यास।
                ३. संन्यास प्रवेश के संस्कारों (मुंडन, अग्नि को आहुति) का वर्णन करता है।
                ४. व्यवहार: उसे कीड़े की तरह (सावधानी से) चलना चाहिए, सांप की तरह आराम करना चाहिए।
                ५. उसे एक जगह ३ रात से ज्यादा नहीं रुकना चाहिए (चातुर्मास को छोड़कर)।
                ६. वैराग्य के स्तर के आधार पर भिक्षुओं को छह प्रकारों में वर्गीकृत करता है।
                ७. संसार पार करने के लिए 'ओंकार' ध्यान को नाव बताता है।
                ८. जोर देता है कि साधु को सभी प्राणियों पर दया करनी चाहिए और अपमान सहना चाहिए।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Bhikshuka Upanishad",
                                        titleHi = "भिक्षुक उपनिषद",
                                        summaryEn = "Types of Monks",
                                        detailsEn = """
                1. Provides a clear classification of the four types of mendicants.
                2. Kutichaka: Lives in a hut near family, eats alms from them, wears thread/tuft.
                3. Bahudaka: Wanders to holy places, begs from virtuous families, wears thread/tuft.
                4. Hamsa: Wanders freely, stays only one night in a village, performs penance.
                5. Paramahamsa: The highest stage; breaks the thread, cuts the tuft, abandons all rules.
                6. Describes the Paramahamsa as one who sees the universe as his own Self.
                7. He may appear like a madman, a child, or a ghost (Unmatta, Bala, Pishacha).
                8. He has transcended the duality of clean/unclean and edible/inedible.
            """.trimIndent(),
                                        detailsHi = """
                १. भिक्षुओं के चार प्रकारों का स्पष्ट वर्गीकरण प्रदान करता है।
                २. कुटीचक: परिवार के पास कुटिया में रहता है, उनसे भिक्षा लेता है, शिखा-सूत्र पहनता है।
                ३. बहूदक: तीर्थों में घूमता है, सदाचारी परिवारों से भिक्षा मांगता है।
                ४. हंस: मुक्त रूप से घूमता है, गांव में केवल एक रात रुकता है, तपस्या करता है।
                ५. परमहंस: सर्वोच्च अवस्था; सूत्र तोड़ देता है, शिखा काट देता है, सभी नियम त्याग देता है।
                ६. परमहंस वह है जो ब्रह्मांड को अपनी आत्मा के रूप में देखता है।
                ७. वह पागल, बच्चे या पिशाच (उन्मत्त, बाल, पिशाच) की तरह दिख सकता है।
                ८. वह शुद्ध/अशुद्ध और खाद्य/अखाद्य के द्वैत से परे है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Turiyatita Avadhuta Upanishad",
                                        titleHi = "तुर्यातीत अवधूत उपनिषद",
                                        summaryEn = "Beyond the Fourth State",
                                        detailsEn = """
                1. Describes the state of the 'Turiyatita' - one who has gone even beyond the Turiya state.
                2. The Avadhuta is described as 'Great Vulture' (Mahakhaga) soaring in the sky of Brahman.
                3. He considers his body as a corpse even while living.
                4. He acts without any sense of doership or ego.
                5. He does not study scriptures, chant mantras, or perform meditation.
                6. He eats whatever comes to him by chance, like a cow or a python (Ajagara vritti).
                7. He realizes 'I am He' (Soham) without a break.
                8. This text is a guide to the ultimate state of non-dual existence.
            """.trimIndent(),
                                        detailsHi = """
                १. 'तुर्यातीत' की अवस्था का वर्णन - जो तुरीय अवस्था से भी आगे निकल गया है।
                २. अवधूत को ब्रह्म के आकाश में उड़ने वाला 'महाखग' (महान पक्षी) कहा गया है।
                ३. वह जीवित रहते हुए भी अपने शरीर को शव (लाश) मानता है।
                ४. वह बिना किसी कर्तापन या अहंकार के कार्य करता है।
                ५. वह न शास्त्र पढ़ता है, न मंत्र जपता है, न ध्यान करता है।
                ६. वह जो भी संयोग से मिल जाए, खाता है (अजगर वृत्ति)।
                ७. वह निरंतर 'सोऽहं' (मैं वही हूँ) का अनुभव करता है।
                ८. यह ग्रंथ अद्वैत अस्तित्व की परम अवस्था का मार्गदर्शक है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Sannyasa Upanishad",
                                        titleHi = "संन्यास उपनिषद",
                                        summaryEn = "Rituals of Renunciation",
                                        detailsEn = """
                1. A technical manual detailing the rites of passage into Sannyasa.
                2. Explains who is qualified to renounce (those with detachment).
                3. Describes the 'Savitri-pravesha' rite: merging the fire of rituals into the inner fire.
                4. The monk declares 'Abhayam Sarva Bhutebhyah' (Safety to all beings from me).
                5. Details the behavior regarding food, begging, and sleeping.
                6. Lists the disqualifications (e.g., severe illness, crimes) for formal monkhood.
                7. Describes the six accessories: Staff, Water pot, Sling, Bowl, Cloth, and Patch.
                8. Concludes that the ultimate sign of a monk is Jnana (Wisdom), not the staff.
            """.trimIndent(),
                                        detailsHi = """
                १. संन्यास प्रवेश के संस्कारों का विस्तृत तकनीकी विवरण।
                २. बताता है कि संन्यास के लिए कौन योग्य है (जिसे वैराग्य हो)।
                ३. 'सावित्री-प्रवेश' संस्कार: बाहरी अग्नि को आंतरिक प्राण अग्नि में विलीन करना।
                ४. भिक्षु घोषणा करता है: 'मुझसे सभी प्राणियों को अभय (सुरक्षा) मिले।'
                ५. भोजन, भिक्षा और सोने के नियमों का विवरण देता है।
                ६. औपचारिक संन्यास के लिए अयोग्यताओं (जैसे गंभीर बीमारी, अपराध) को सूचीबद्ध करता है।
                ७. छह सामान बताता है: दंड, कमंडल, झोली, पात्र, वस्त्र और कोपीन।
                ८. निष्कर्ष: संन्यासी का अंतिम चिन्ह ज्ञान है, लकड़ी का दंड नहीं।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Paramahamsaparivrajaka Upanishad",
                                        titleHi = "परमहंसपरिव्राजक उपनिषद",
                                        summaryEn = "The Wandering Supreme Monk",
                                        detailsEn = """
                1. A dialogue between Lord Narayana and Brahma about the highest class of monks.
                2. Describes the symbolic meaning of the staff (Danda): It represents control of Body, Mind, and Speech.
                3. Explains that the Paramahamsa burns his ignorance in the fire of Brahman.
                4. He wears the 'Internal Sutra' (Thread of Consciousness) rather than a cotton thread.
                5. He has cut the 'Internal Shikha' (Tuft of Ego) rather than just hair.
                6. He is described as the teacher of the world (Jagadguru) by his mere existence.
                7. He leaves his body in a sacred place or by the river, merging into light.
                8. Detailed identification of the Pranava (OM) with the Paramahamsa.
            """.trimIndent(),
                                        detailsHi = """
                १. भगवान नारायण और ब्रह्मा के बीच भिक्षुओं की सर्वोच्च श्रेणी पर संवाद।
                २. दंड (छड़ी) का प्रतीकात्मक अर्थ: शरीर, मन और वाणी का नियंत्रण (त्रिदंड)।
                ३. समझाता है कि परमहंस अपने अज्ञान को ब्रह्म की अग्नि में जला देता है।
                ४. वह सूती धागे के बजाय 'आंतरिक सूत्र' (चेतना का धागा) पहनता है।
                ५. उसने केवल बाल नहीं, बल्कि 'आंतरिक शिखा' (अहंकार) को काट दिया है।
                ६. उसे अपने अस्तित्व मात्र से जगतगुरु कहा गया है।
                ७. वह पवित्र स्थान या नदी किनारे देह त्यागकर ज्योति में विलीन हो जाता है।
                ८. प्रणव (ॐ) और परमहंस की पहचान का विस्तृत वर्णन।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Kundika Upanishad",
                                        titleHi = "कुण्डिका उपनिषद",
                                        summaryEn = "Lifestyle of the Renunciate",
                                        detailsEn = """
                1. Derives its name from 'Kundika' (Water Pot), a symbol of the monk.
                2. Describes the initial stages of Vanaprastha (forest dweller) leading to Sannyasa.
                3. Even in the forest, one must eventually give up the fire worship.
                4. Describes the wandering lifestyle: Avoiding cities, living in temples or under trees.
                5. The monk should look at the ground while walking to avoid harming insects (Ahimsa).
                6. He should meditate on the inner Self while walking or sitting.
                7. Describes the merging of the elements of the body into the cosmic elements at death.
                8. Emphasizes purity of thought over mere external cleanliness.
            """.trimIndent(),
                                        detailsHi = """
                १. इसका नाम 'कुंडिका' (कमंडल) से पड़ा है, जो साधु का प्रतीक है।
                २. वानप्रस्थ (वनवासी) से संन्यास की ओर बढ़ने के चरणों का वर्णन करता है।
                ३. वन में भी अंततः अग्नि पूजा का त्याग करना आवश्यक है।
                ४. भ्रमण जीवनशैली: शहरों से बचना, मंदिरों या पेड़ों के नीचे रहना।
                ५. साधु को चलते समय जमीन पर देखना चाहिए ताकि कीड़ों को नुकसान न हो (अहिंसा)।
                ६. चलते या बैठते समय उसे आंतरिक आत्मा का ध्यान करना चाहिए।
                ७. मृत्यु के समय शरीर के तत्वों का ब्रह्मांडीय तत्वों में विलीन होने का वर्णन।
                ८. केवल बाहरी सफाई के बजाय विचारों की शुद्धता पर जोर देता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Parabrahma Upanishad",
                                        titleHi = "परब्रह्म उपनिषद",
                                        summaryEn = "The Supreme Reality",
                                        detailsEn = """
                1. A deep mystical text explaining the symbolism of the sacred thread (Yajnopavita) and tuft (Shikha).
                2. Saunaka asks Pippalada about the internal signs of a knower of Brahman.
                3. The text declares that the true Sutra (Thread) is the one that links all beings like beads.
                4. The true Shikha (Tuft) is the pinnacle of knowledge (Jnana-Shikha).
                5. One who possesses this Knowledge-Thread and Knowledge-Tuft is the true Brahmin.
                6. External signs are only for those who have not realized the inner truth.
                7. Describes the 'Turiyatita' state as the abode of Parabrahma.
                8. Integrating the external symbols into the internal consciousness is true yoga.
            """.trimIndent(),
                                        detailsHi = """
                १. यज्ञोपवीत (जनेऊ) और शिखा (चोटी) के प्रतीकात्मक अर्थ को समझाने वाला गूढ़ ग्रंथ।
                २. शौनक पिप्पलाद से ब्रह्म-ज्ञानी के आंतरिक लक्षणों के बारे में पूछते हैं।
                ३. घोषणा: सच्चा 'सूत्र' वह है जो सभी प्राणियों को मनकों की तरह जोड़ता है।
                ४. सच्ची 'शिखा' ज्ञान का शिखर (ज्ञान-शिखा) है।
                ५. जिसके पास यह ज्ञान-सूत्र और ज्ञान-शिखा है, वही सच्चा ब्राह्मण है।
                ६. बाहरी चिन्ह केवल उनके लिए हैं जिन्होंने आंतरिक सत्य को नहीं जाना।
                ७. 'तुर्यातीत' अवस्था को परब्रह्म का निवास स्थान बताता है।
                ८. बाहरी प्रतीकों को आंतरिक चेतना में समाहित करना ही सच्चा योग है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Avadhuta Upanishad",
                                        titleHi = "अवधूत उपनिषद",
                                        summaryEn = "Nature of the Liberated",
                                        detailsEn = """
                1. A dialogue between Dattatreya (the First Avadhuta) and Sankriti.
                2. Dattatreya defines the 'Avadhuta' as one who has shaken off (dhuta) worldly ties.
                3. He is called 'Akshara' (Imperishable) and 'Varenya' (Most Excellent).
                4. The Avadhuta transcends caste, stage of life (Ashrama), and social duties.
                5. He does not care for praise or blame, believing 'I am the world'.
                6. Famous declaration: 'There is no scriptural injunction for the one moving in the path of the Beyond.'
                7. He realizes: 'I did not perform action in the past, nor do I perform now.'
                8. Concludes with the chant: 'Dhanyoham, Dhanyoham' (Blessed am I, Blessed am I).
            """.trimIndent(),
                                        detailsHi = """
                १. दत्तात्रेय (प्रथम अवधूत) और सांकृति के बीच का संवाद।
                २. दत्तात्रेय 'अवधूत' उसे कहते हैं जिसने सांसारिक बंधनों को झाड़ (धूत) दिया है।
                ३. उसे 'अक्षर' (अविनाशी) और 'वरेण्य' (श्रेष्ठ) कहा गया है।
                ४. अवधूत जाति, आश्रम और सामाजिक कर्तव्यों से परे होता है।
                ५. वह स्तुति या निंदा की परवाह नहीं करता, यह मानते हुए कि 'मैं ही संसार हूँ'।
                ६. उद्घोष: 'जो परब्रह्म के मार्ग पर चलता है, उसके लिए कोई शास्त्र विधि नहीं है।'
                ७. वह अनुभव करता है: 'न मैंने पहले कर्म किया, न अब करता हूँ।'
                ८. समापन गीत: 'धन्योहं, धन्योहं' (मैं धन्य हूँ, मैं धन्य हूँ)।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Katharudra Upanishad",
                                        titleHi = "कठरुद्र उपनिषद",
                                        summaryEn = "Vows of Renunciation",
                                        detailsEn = """
                1. Often linked to the Krishna Yajurveda, emphasizing the vows taken by a Sannyasi.
                2. Describes the procedure of fasting and rituals before taking the vows.
                3. The aspirant must declare: 'Everyone is my friend, I am a friend to all.'
                4. He must give up his children, wealth, and desire for heavenly worlds.
                5. Discusses the importance of studying the Vedanta scriptures after renunciation.
                6. Even a Sannyasi must maintain cleanliness (Saucha) and discipline.
                7. Teaches that the staff and water pot are necessary tools for the body's sustenance.
                8. The ultimate goal is realizing the non-difference between Jiva and Shiva (Rudra).
            """.trimIndent(),
                                        detailsHi = """
                १. कृष्ण यजुर्वेद से जुड़ा, संन्यासी द्वारा लिए जाने वाले व्रतों पर जोर देता है।
                २. व्रत लेने से पहले उपवास और अनुष्ठानों की प्रक्रिया का वर्णन करता है।
                ३. साधक को घोषणा करनी चाहिए: 'सब मेरे मित्र हैं, मैं सबका मित्र हूँ।'
                ४. उसे संतान, धन और स्वर्ग की इच्छा का त्याग करना चाहिए।
                ५. संन्यास के बाद वेदांत शास्त्रों के अध्ययन के महत्व पर चर्चा करता है।
                ६. संन्यासी को भी शौच (पवित्रता) और अनुशासन बनाए रखना चाहिए।
                ७. बताता है कि दंड और कमंडल शरीर निर्वाह के लिए आवश्यक उपकरण हैं।
                ८. अंतिम लक्ष्य जीव और शिव (रुद्र) के बीच अभेद (एकता) को जानना है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Varaha Upanishad",
                                        titleHi = "वाराह उपनिषद",
                                        summaryEn = "Jivanmukti and Tattvas",
                                        detailsEn = """
                1. A dialogue between Lord Varaha (Boar Avatar of Vishnu) and Sage Ribhu.
                2. Details the 96 Tattvas (Principles) of existence (Samkhya philosophy).
                3. Describes the characteristics of a 'Jivanmukta' (Liberated while living).
                4. A Jivanmukta is one who is active in the world but asleep to its illusions.
                5. He is like a person listening to a story but thinking of something else (detached).
                6. Teaches the two types of Samadhi: Sabda (Sound) and Nirvikalpa (Formless).
                7. Emphasizes 'He who knows the 96 Tattvas is released, whether he has a tuft or not.'
                8. Integrates the path of Knowledge (Jnana) with the path of Yoga.
            """.trimIndent(),
                                        detailsHi = """
                १. भगवान वाराह (विष्णु अवतार) और ऋषि रिभु के बीच का संवाद।
                २. अस्तित्व के ९६ तत्वों (सांख्य दर्शन) का विस्तृत विवरण देता है।
                ३. 'जीवनमुक्त' (जीवित रहते हुए मुक्त) के लक्षणों का वर्णन करता है।
                ४. जीवनमुक्त वह है जो दुनिया में सक्रिय है लेकिन उसके भ्रम के प्रति सोया हुआ है।
                ५. वह उस व्यक्ति की तरह है जो कहानी सुन रहा है लेकिन जिसका मन कहीं और (ईश्वर में) है।
                ६. समाधि के दो प्रकार सिखाता है: शब्द (ध्वनि) और निर्विकल्प (निराकार)।
                ७. जोर देता है: 'जो ९६ तत्वों को जानता है वह मुक्त है, चाहे शिखा हो या न हो।'
                ८. यह ज्ञान मार्ग और योग मार्ग का एकीकरण करता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Yajnavalkya Upanishad",
                                        titleHi = "याज्ञवल्क्य उपनिषद",
                                        summaryEn = "Duties of the Monk",
                                        detailsEn = """
                1. King Janaka asks Sage Yajnavalkya about the Dharma of Sannyasa.
                2. Yajnavalkya explains that Sannyasa is the final goal of the first three ashramas.
                3. Describes the specific belongings a monk may keep (patchwork cloth, staff).
                4. The monk performs no external fire sacrifices; his breath is the sacrifice.
                5. He should eat food like medicine, without praising or criticizing its taste.
                6. He should wander alone, seeing the Self in all beings.
                7. Describes the death of a Sannyasi: No cremation needed, he is buried or put in water.
                8. His soul merges directly into Brahman, as he has no Karma left to burn.
            """.trimIndent(),
                                        detailsHi = """
                १. राजा जनक ऋषि याज्ञवल्क्य से संन्यास धर्म के बारे में पूछते हैं।
                २. याज्ञवल्क्य समझाते हैं कि संन्यास पहले तीन आश्रमों का अंतिम लक्ष्य है।
                ३. भिक्षु जो सामान रख सकता है (गुदड़ी, दंड) उसका विवरण देता है।
                ४. भिक्षु बाहरी अग्नि यज्ञ नहीं करता; उसकी श्वास ही यज्ञ है।
                ५. उसे भोजन औषधि की तरह करना चाहिए, स्वाद की निंदा या प्रशंसा किए बिना।
                ६. उसे अकेले घूमना चाहिए और सभी प्राणियों में आत्मा को देखना चाहिए।
                ७. संन्यासी की मृत्यु: दाह संस्कार नहीं होता, उसे समाधि दी जाती है या जल प्रवाह किया जाता है।
                ८. उसकी आत्मा सीधे ब्रह्म में विलीन हो जाती है, क्योंकि जलाने के लिए कोई कर्म शेष नहीं है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Shatyayani Upanishad",
                                        titleHi = "शात्यायनी उपनिषद",
                                        summaryEn = "Mindset of the Monk",
                                        detailsEn = """
                1. Focuses on the internal state and psychology of the true Sannyasi.
                2. Says: 'The mind alone is the cause of bondage and liberation.'
                3. The monk uses his body only to exhaust his Prarabdha Karma.
                4. He walks on the path of knowledge, using virtues as his sandals.
                5. He wears the skin of dispassion (Vairagya) and holds the staff of wisdom.
                6. He should practice the four disciplines: Shama, Dama, Uparati, Titiksha.
                7. Declares that a monk who still craves sensory pleasures falls into hell.
                8. True Sannyasa is the renunciation of the 'I-thought' (Ahamkara).
            """.trimIndent(),
                                        detailsHi = """
                १. सच्चे संन्यासी की आंतरिक अवस्था और मनोविज्ञान पर केंद्रित है।
                २. कहता है: 'मन ही बंधन और मोक्ष का एकमात्र कारण है।'
                ३. साधु अपने शरीर का उपयोग केवल प्रारब्ध कर्म को समाप्त करने के लिए करता है।
                ४. वह ज्ञान के मार्ग पर चलता है, गुणों को अपनी खड़ाऊँ (चप्पल) बनाता है।
                ५. वह वैराग्य की खाल पहनता है और ज्ञान का दंड पकड़ता है।
                ६. उसे चार साधनों का अभ्यास करना चाहिए: शम, दम, उपरति, तितिक्षा।
                ७. घोषणा करता है कि जो साधु अभी भी भोगों की लालसा करता है, वह गिर जाता है।
                ८. सच्चा संन्यास 'मैं-भाव' (अहंकार) का त्याग है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Maitreya Upanishad",
                                        titleHi = "मैत्रेय उपनिषद",
                                        summaryEn = "The Secret of Shiva",
                                        detailsEn = """
                1. King Brihadratha asks Sage Shakayanya about the nature of the Self.
                2. The Sage imparts the teaching originally given by Lord Maitreya (Shiva) to Kailasa.
                3. Defines the body as a temple and the Jiva as Shiva (Deho Devalayo Proktah).
                4. Describes the method of washing away impurities with the water of knowledge.
                5. 'I am the Doer, I am the Enjoyer, I am the Speaker' - realizing this as Shiva.
                6. Rejects the idea of identifying with the caste or ashrama of the body.
                7. Describes the state of 'Paripurna' (Total Fullness) where no desire exists.
                8. Ends with the realization: 'I am Brahman, I am not the Samsarin (worldly soul).'
            """.trimIndent(),
                                        detailsHi = """
                १. राजा बृहद्रथ ऋषि शाकायन्य से आत्मा के स्वरूप के बारे में पूछते हैं।
                २. ऋषि वह ज्ञान देते हैं जो मूल रूप से भगवान मैत्रेय (शिव) ने दिया था।
                ३. शरीर को देवालय और जीव को ही शिव (देहो देवालयो प्रोक्तः) परिभाषित करता है।
                ४. ज्ञान के जल से अशुद्धियों को धोने की विधि का वर्णन करता है।
                ५. 'मैं कर्ता हूँ, मैं भोक्ता हूँ, मैं वक्ता हूँ' - इसे शिव रूप में जानना।
                ६. शरीर की जाति या आश्रम के साथ पहचान करने के विचार को खारिज करता है।
                ७. 'परिपूर्ण' अवस्था का वर्णन करता है जहां कोई इच्छा शेष नहीं रहती।
                ८. अंत में अनुभूति: 'मैं ब्रह्म हूँ, मैं संसारी (सांसारिक जीव) नहीं हूँ।'
            """.trimIndent()
                                    )
                                )
                            ),
                            // 4. SHAIVA (SHIVA)
                            ScriptureNode(
                                titleEn = "4. Shaiva (Shiva - 14)",
                                titleHi = "४. शैव (शिव - १४)",
                                summaryEn = "Worship, Symbols & Non-dualism of Shiva",
                                detailsEn = "These 14 Upanishads belong to the Shaiva tradition. They establish Lord Shiva as the Para-Brahman (Supreme Reality), explain the significance of sacred ash (Bhasma) and Rudraksha, and detail the path of the Pasupata vow.",
                                detailsHi = "ये १४ उपनिषद शैव परंपरा के हैं। ये भगवान शिव को परब्रह्म (सर्वोच्च सत्य) के रूप में स्थापित करते हैं, भस्म और रुद्राक्ष के महत्व को समझाते हैं, और पाशुपत व्रत के मार्ग का विवरण देते हैं।",
                                children = listOf(
                                    ScriptureNode(
                                        titleEn = "Kaivalya Upanishad",
                                        titleHi = "कैवल्य उपनिषद",
                                        summaryEn = "The State of Solitude",
                                        detailsEn = """
                1. A profound text from the Atharvaveda, where Ashvalayana seeks knowledge from Brahma.
                2. Teaches that the ultimate can be reached through Faith, Devotion, and Meditation.
                3. Describes Shiva as the three-eyed, blue-throated, and serene Lord.
                4. Identifies the Self (Atman) with Shiva—'I am without hands and feet, yet I possess unthinkable power.'
                5. Teaches the 'Arani' meditation: Mind is the lower wood, OM is the upper wood; knowledge is the fire.
                6. Reveals that Shiva is the creator, the preserver, and the destroyer of all worlds.
                7. He is the past, present, and future, the eternal witness of the three states of consciousness.
                8. Concludes that by realizing one's unity with Shiva, one attains Kaivalya (absolute liberation).
            """.trimIndent(),
                                        detailsHi = """
                १. अथर्ववेद का एक गहरा ग्रंथ, जहाँ ऋषि आश्वलायन ब्रह्मा जी से ज्ञान मांगते हैं।
                २. सिखाता है कि श्रद्धा, भक्ति और ध्यान के माध्यम से ही परम पद पाया जा सकता है।
                ३. शिव को त्रिनेत्र, नीलकंठ और शांत स्वरूप भगवान के रूप में वर्णित करता है।
                ४. आत्मा की शिव के साथ पहचान: 'मैं बिना हाथ-पैर का हूँ, फिर भी अचिंत्य शक्ति रखता हूँ।'
                ५. 'अरणी' ध्यान: मन नीचे की लकड़ी है, ॐ ऊपर की; और ज्ञान वह अग्नि है जो प्रकट होती है।
                ६. प्रकट करता है कि शिव ही सभी लोकों के रचयिता, पालनहार और संहारक हैं।
                ७. वह भूत, वर्तमान और भविष्य है, और चेतना की तीनों अवस्थाओं का नित्य साक्षी है।
                ८. निष्कर्ष: शिव के साथ अपनी एकता का अनुभव करने से 'कैवल्य' (मोक्ष) की प्राप्ति होती है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Atharvashikha Upanishad",
                                        titleHi = "अथर्वशिखा उपनिषद",
                                        summaryEn = "The Crest of the Atharva",
                                        detailsEn = """
                1. Focuses on the meditation of the syllable OM as the supreme weapon.
                2. Explains the four parts of OM (A, U, M, and the half-syllable/Bindu).
                3. Identifies the half-syllable with the fourth state (Turiya) and Lord Shiva.
                4. Declares Shiva as 'Ishana'—the ruler of the universe who is beyond Brahma, Vishnu, and Rudra.
                5. Everything that exists emerges from Shiva and finally merges back into Him.
                6. Describes Shiva as the highest goal of the Atharvaveda's peaks (shikhas).
                7. Chanting the mantra leads to the destruction of the darkness of ignorance.
                8. Teaches that even the Trinity is subject to the single underlying reality of Shiva.
            """.trimIndent(),
                                        detailsHi = """
                १. ॐ अक्षर के ध्यान पर केंद्रित है, जिसे सर्वोच्च अस्त्र बताया गया है।
                २. ॐ के चार भागों (अ, उ, म और अर्धमात्रा/बिंदु) की व्याख्या करता है।
                ३. अर्धमात्रा की पहचान चौथी अवस्था (तुरीय) और भगवान शिव के साथ करता है।
                ४. शिव को 'ईशान' घोषित करता है—जो ब्रह्मा, विष्णु और रुद्र से भी परे ब्रह्मांड का शासक है।
                ५. जो कुछ भी अस्तित्व में है वह शिव से निकलता है और अंततः उन्हीं में विलीन हो जाता है।
                ६. शिव को अथर्ववेद के शिखर (शिखा) का सर्वोच्च लक्ष्य बताया गया है।
                ७. इस मंत्र के जप से अज्ञान का अंधकार नष्ट हो जाता है।
                ८. सिखाता है कि त्रिदेव भी शिव की अंतर्निहित वास्तविकता के अधीन हैं।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Atharvashiras Upanishad",
                                        titleHi = "अथर्वशिरस Upanishad",
                                        summaryEn = "The Head of the Atharva",
                                        detailsEn = """
                1. Describes the appearance of Shiva before the Devas when they asked, 'Who are you?'
                2. Shiva declares: 'I alone was in the beginning, I alone am now, and I alone shall be.'
                3. Introduces the famous 'Pasupata Vow' (Pasupata Vrata) to liberate the 'Pasu' (bound soul).
                4. Explains the process of smearing the body with ash (Bhasma) while reciting specific mantras.
                5. Ash is identified as Fire, Water, Earth, and everything—symbolizing the end of matter.
                6. Defines Shiva as the 'Pashupati' who releases all beings from the ropes of Samsara.
                7. Praises Shiva through multiple names: Rudra, Ishana, Bhagavan, and Maheshvara.
                8. Teaches that the realization of Shiva is the end of all suffering.
            """.trimIndent(),
                                        detailsHi = """
                १. देवताओं के पूछने पर ('आप कौन हैं?') शिव के उनके सामने प्रकट होने का वर्णन।
                २. शिव कहते हैं: 'मैं ही प्रारंभ में था, मैं ही अब हूँ, और मैं ही भविष्य में रहूँगा।'
                ३. 'पशु' (बंधित आत्मा) को मुक्त करने के लिए प्रसिद्ध 'पाशुपत व्रत' का परिचय देता है।
                ४. विशिष्ट मंत्रों के साथ शरीर पर भस्म मलने की प्रक्रिया को समझाता है।
                ५. भस्म को अग्नि, जल, पृथ्वी और सब कुछ माना गया है—जो पदार्थ के अंत का प्रतीक है।
                ६. शिव को 'पशुपति' के रूप में परिभाषित करता है जो सभी को संसार के पाश (रस्सियों) से मुक्त करते हैं।
                ७. शिव की स्तुति कई नामों से करता है: रुद्र, ईशान, भगवान और महेश्वर।
                ८. सिखाता है कि शिव का साक्षात्कार ही सभी दुखों का अंत है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Brihajjabala Upanishad",
                                        titleHi = "बृहज्जाबाल उपनिषद",
                                        summaryEn = "The Great Science of Holy Ash",
                                        detailsEn = """
                1. A large and technical text entirely dedicated to the preparation and use of Bhasma (Holy Ash).
                2. Narrates a dialogue between Sage Bhusunda and Kalagnirudra (Shiva).
                3. Categorizes ash into five types: Vibhuti, Bhasita, Bhasma, Kshara, and Raksha.
                4. Describes the specific cows whose dung is used to create the sacred ash.
                5. Details the 'Tripundra' (three horizontal lines) mark on the forehead and its meaning.
                6. Each line represents a Veda, a Guna, a state of consciousness, and a god.
                7. Wearing Bhasma is said to be equivalent to bathing in all holy rivers.
                8. It is the essential external sign for a Shaiva yogi seeking internal purity.
            """.trimIndent(),
                                        detailsHi = """
                १. भस्म की तैयारी और उपयोग को समर्पित एक विशाल और तकनीकी ग्रंथ।
                २. ऋषि भुशुण्ड और कालाग्निरुद्र (शिव) के बीच संवाद का वर्णन।
                ३. भस्म को पांच प्रकारों में वर्गीकृत करता है: विभूति, भासित, भस्म, क्षार और रक्षा।
                ४. उन विशिष्ट गायों का वर्णन करता है जिनके गोबर से पवित्र भस्म बनाई जाती है।
                ५. माथे पर 'त्रिपुंड' (तीन आड़ी रेखाओं) के तिलक और उसके अर्थ का विवरण।
                ६. प्रत्येक रेखा एक वेद, एक गुण, चेतना की एक अवस्था और एक देवता का प्रतिनिधित्व करती है।
                ७. भस्म धारण करना सभी पवित्र नदियों में स्नान करने के समान बताया गया है।
                ८. यह आंतरिक शुद्धि चाहने वाले शैव योगी के लिए आवश्यक बाहरी चिन्ह है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Kalagnirudra Upanishad",
                                        titleHi = "कालाग्निरुद्र उपनिषद",
                                        summaryEn = "The Fire of Time",
                                        detailsEn = """
                1. Short and potent text explaining the secrets of the Tripundra (three lines of ash).
                2. Sanatkumara asks Kalagnirudra about the rules and significance of the ash mark.
                3. The three lines represent the three fires: Garhapatya, Dakshina, and Ahavaniya.
                4. They also represent the three Vedas and the three Gunas (Sattva, Rajas, Tamas).
                5. Explains that the lines should be drawn from the middle of the forehead to the ends.
                6. Wearing the mark destroys the 'Pasa' (fetters) that bind the human soul to animality.
                7. It identifies the seeker with Rudra, the destroyer of the ego.
                8. Chanting this Upanishad is said to grant the fruit of studying all the Vedas.
            """.trimIndent(),
                                        detailsHi = """
                १. त्रिपुंड (भस्म की तीन रेखाओं) के रहस्यों को समझाने वाला संक्षिप्त और शक्तिशाली ग्रंथ।
                २. सनत्कुमार कालाग्निरुद्र से भस्म तिलक के नियमों और महत्व के बारे में पूछते हैं।
                ३. तीन रेखाएं तीन अग्नियों का प्रतिनिधित्व करती हैं: गार्हपत्य, दक्षिणा और आहवनीय।
                ४. वे तीन वेदों और तीन गुणों (सत्व, रजस, तमस) का भी प्रतिनिधित्व करती हैं।
                ५. समझाता है कि रेखाएं माथे के बीच से अंत तक खींची जानी चाहिए।
                ६. यह तिलक उन 'पाशों' (बंधनों) को नष्ट करता है जो मनुष्य को पशुता से बांधते हैं।
                ७. यह साधक की पहचान अहंकार के विनाशक रुद्र के साथ कराता है।
                ८. इस उपनिषद का पाठ करने से सभी वेदों के अध्ययन का फल मिलता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Dakshinamurti Upanishad",
                                        titleHi = "दक्षिणामूर्ति उपनिषद",
                                        summaryEn = "The Silent Teacher",
                                        detailsEn = """
                1. Describes the form of Shiva as the primordial teacher sitting under a Banyan tree.
                2. Dakshinamurti teaches through silence (Mauna-vyakhya) rather than words.
                3. Explains the 'Chin-Mudra' (joining of thumb and index finger) as the unity of Self and God.
                4. Shiva faces South (Dakshina), representing the overcoming of death (Yama).
                5. Teaches the meditation on the light within the heart that illuminates all senses.
                6. He is the guru who removes the darkness of the students' doubts without speaking.
                7. Describes the Supreme Knowledge as the recognition of the undivided Consciousness.
                8. One who knows Dakshinamurti becomes a master of all wisdom and arts.
            """.trimIndent(),
                                        detailsHi = """
                १. वटवृक्ष के नीचे बैठे आदि गुरु के रूप में शिव के स्वरूप का वर्णन।
                २. दक्षिणामूर्ति शब्दों के बजाय मौन (मौन-व्याख्या) के माध्यम से शिक्षा देते हैं।
                ३. 'चिन्मुद्रा' (अंगूठे और तर्जनी का मिलन) को जीव और ईश्वर की एकता बताता है।
                ४. शिव दक्षिण की ओर मुख करते हैं, जो मृत्यु (यम) पर विजय का प्रतीक है।
                ५. हृदय के भीतर के उस प्रकाश के ध्यान की शिक्षा देता है जो सभी इंद्रियों को प्रकाशित करता है।
                ६. वह ऐसे गुरु हैं जो बिना बोले शिष्यों के संदेहों के अंधकार को दूर करते हैं।
                ७. सर्वोच्च ज्ञान को अविभाजित चेतना की पहचान के रूप में वर्णित करता है।
                ८. जो दक्षिणामूर्ति को जानता है, वह समस्त विद्याओं और कलाओं का स्वामी बन जाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Sharabha Upanishad",
                                        titleHi = "शरभ उपनिषद",
                                        summaryEn = "The Fierce Avatar",
                                        detailsEn = """
                1. Describes the fierce form of Shiva known as Sharabha (a mythical 8-legged bird-lion).
                2. Sharabha manifested to calm the Narasimha avatar of Vishnu after the death of Hiranyakashipu.
                3. Explains the power of Shiva to subdue even the most powerful incarnations for cosmic balance.
                4. Describes Shiva as the creator of Brahma and the savior of Vishnu from various crises.
                5. Teaches that Shiva is the source of all Shakti (power) in the universe.
                6. Emphasizes that meditation on this fierce form removes all fear and enemies.
                7. It is a text that focuses on the supreme sovereignty of Shiva over all deities.
                8. Identifies the essence of Sharabha with the eternal, indestructible Brahman.
            """.trimIndent(),
                                        detailsHi = """
                १. शिव के शरभ (एक पौराणिक ८ पैरों वाला पक्षी-शेर) रूप का वर्णन।
                २. हिरण्यकशिपु के वध के बाद विष्णु के नरसिंह अवतार को शांत करने के लिए शरभ प्रकट हुए थे।
                ३. ब्रह्मांडीय संतुलन के लिए सबसे शक्तिशाली अवतारों को भी वश में करने की शिव की शक्ति।
                ४. शिव को ब्रह्मा के रचयिता और विभिन्न संकटों से विष्णु के उद्धारकर्ता के रूप में वर्णित करता है।
                ५. सिखाता है कि शिव ही ब्रह्मांड में समस्त शक्ति के स्रोत हैं।
                ६. जोर देता है कि इस उग्र रूप का ध्यान करने से सभी भय और शत्रुओं का नाश होता है।
                ७. यह ग्रंथ सभी देवताओं पर शिव की सर्वोच्च संप्रभुता पर केंद्रित है।
                ८. शरभ के सार की पहचान शाश्वत, अविनाशी ब्रह्म के साथ करता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Akshamala Upanishad",
                                        titleHi = "अक्षमालिका उपनिषद",
                                        summaryEn = "The Science of the Rosary",
                                        detailsEn = """
                1. Focuses on the preparation, consecration, and use of the japa rosary (Mala).
                2. Describes a dialogue between Prajapati and Guha (Lord Skanda).
                3. Details the 50 letters of the Sanskrit alphabet assigned to the beads.
                4. Explains the materials for beads: Rudraksha, Crystals, Pearls, or Gold.
                5. Describes the 'Meru' (head bead) and why it should not be crossed during chanting.
                6. The rosary is seen as a tool to focus the scattered energy of the mind.
                7. Each bead is a deity, and the thread is the supreme Consciousness.
                8. Chanting with the Akshamala leads to the realization of the Sound-Brahman (Nada-Brahman).
            """.trimIndent(),
                                        detailsHi = """
                १. जप माला की तैयारी, प्रतिष्ठा और उपयोग पर केंद्रित है।
                २. प्रजापति और गुह (भगवान स्कंद) के बीच संवाद का वर्णन।
                ३. मनकों पर अंकित संस्कृत वर्णमाला के ५० अक्षरों का विवरण देता है।
                ४. मनकों के लिए सामग्री: रुद्राक्ष, स्फटिक, मोती या सोना।
                ५. 'मेरु' (मुख्य मनका) का वर्णन और जप के दौरान इसे क्यों नहीं लांघा जाना चाहिए।
                ६. माला को मन की बिखरी हुई ऊर्जा को केंद्रित करने का एक उपकरण माना गया है।
                ७. प्रत्येक मनका एक देवता है, और धागा सर्वोच्च चेतना है।
                ८. अक्षमालिका के साथ जप करने से शब्द-ब्रह्म (नाद-ब्रह्म) का साक्षात्कार होता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Rudrakshajabala Upanishad",
                                        titleHi = "रुद्राक्षजाबाल उपनिषद",
                                        summaryEn = "The Secret of Rudraksha",
                                        detailsEn = """
                1. Explains the origin of Rudraksha from the tears of Lord Shiva's eyes.
                2. Shiva's eyes were closed for 1000 years in meditation; tears fell and became seeds.
                3. Categorizes Rudrakshas based on their 'faces' (Mukhis) from 1 to 14.
                4. Describes the specific benefits and presiding deities for each Mukhi.
                5. Wearing Rudraksha on the head, neck, arms, and heart purifies all sins.
                6. Explains the color symbolism: White (Brahmin), Red (Kshatriya), Yellow (Vaishya), Black (Shudra).
                7. Teaches that even an animal wearing Rudraksha attains a higher birth.
                8. Rudraksha is the most sacred jewelry for a yogi, protecting against negative energies.
            """.trimIndent(),
                                        detailsHi = """
                १. भगवान शिव की आंखों के आंसुओं से रुद्राक्ष की उत्पत्ति की व्याख्या करता है।
                २. शिव की आंखें १००० वर्षों तक ध्यान में बंद थीं; आंसू गिरे और बीज बन गए।
                ३. १ से १४ तक 'मुख' (मुखी) के आधार पर रुद्राक्षों का वर्गीकरण करता है।
                ४. प्रत्येक मुखी के लिए विशिष्ट लाभ और अधिष्ठाता देवताओं का वर्णन।
                ५. सिर, गर्दन, हाथ और हृदय पर रुद्राक्ष धारण करने से सभी पाप धुल जाते हैं।
                ६. रंग प्रतीकात्मकता: सफेद (ब्राह्मण), लाल (क्षत्रिय), पीला (वैश्य), काला (शूद्र)।
                ७. सिखाता है कि रुद्राक्ष धारण करने वाला पशु भी उच्च जन्म प्राप्त करता है।
                ८. रुद्राक्ष एक योगी के लिए सबसे पवित्र आभूषण है, जो नकारात्मक ऊर्जा से रक्षा करता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Bhasmajabala Upanishad",
                                        titleHi = "भस्मजाबाल उपनिषद",
                                        summaryEn = "The Daily Ash Ritual",
                                        detailsEn = """
                1. Provides instructions on how a devotee should perform the ash ritual every day.
                2. Details the collection of dried cow dung and its incineration to form Bhasma.
                3. The devotee should take a bath and apply ash while facing East or North.
                4. Details the parts of the body where ash must be applied (forehead, throat, chest, etc.).
                5. Applying ash is described as an offering of one's limited self to the cosmic fire.
                6. It warns against the misuse of ash and emphasizes faith (Shraddha).
                7. Bhasma is called 'Vibhuti' because it grants prosperity and 'Bhasma' because it eats sins.
                8. Identifies the ash-clad yogi with the eternal, unattached form of Shiva.
            """.trimIndent(),
                                        detailsHi = """
                १. भक्त को प्रतिदिन भस्म अनुष्ठान कैसे करना चाहिए, इस पर निर्देश।
                २. सूखे गोबर के संग्रह और भस्म बनाने के लिए उसे जलाने का विवरण।
                ३. भक्त को स्नान करके पूर्व या उत्तर की ओर मुख करके भस्म लगानी चाहिए।
                ४. शरीर के उन अंगों का विवरण जहाँ भस्म लगानी चाहिए (माथा, गला, छाती आदि)।
                ५. भस्म लगाना अपने सीमित 'स्व' को ब्रह्मांडीय अग्नि में आहुति देने के रूप में वर्णित है।
                ६. भस्म के दुरुपयोग के प्रति चेतावनी देता है और श्रद्धा पर जोर देता है।
                ७. भस्म को 'विभूति' कहा जाता है क्योंकि यह समृद्धि देती है और 'भस्म' क्योंकि यह पापों को खा जाती है।
                ८. भस्मधारी योगी की पहचान शिव के शाश्वत, अनासक्त स्वरूप के साथ करता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Ganapati Upanishad",
                                        titleHi = "गणपति उपनिषद",
                                        summaryEn = "Ganesha as the Absolute",
                                        detailsEn = """
                1. Although focused on Ganesha, it is part of the Shaiva canon as Ganesha is Shiva's son.
                2. Contains the 'Ganesha Atharvashirsa', the most popular hymn to Lord Ganesha.
                3. Identifies Ganesha with the Tattvas: 'You are the Earth, Water, Fire, Air, and Sky.'
                4. Declares Ganesha as the visible form of the Brahman and the ruler of the Muladhara chakra.
                5. Explains the Beeja mantra 'Gam' and the method of meditating on the elephant-faced Lord.
                6. Teaches that Ganesha is the remover of obstacles (Vighnaharta) on the spiritual path.
                7. He is the personification of 'Om', the sound from which the world emerges.
                8. Chanting this grants success in all undertakings and the realization of Truth.
            """.trimIndent(),
                                        detailsHi = """
                १. हालांकि गणेश पर केंद्रित है, पर यह शैव परंपरा का हिस्सा है क्योंकि गणेश शिवपुत्र हैं।
                २. इसमें 'गणेश अथर्वशीर्ष' शामिल है, जो भगवान गणेश की सबसे लोकप्रिय स्तुति है।
                ३. गणेश की पहचान तत्वों से: 'आप ही पृथ्वी, जल, अग्नि, वायु और आकाश हैं।'
                ४. गणेश को ब्रह्म का प्रत्यक्ष रूप और मूलाधार चक्र का स्वामी घोषित करता है।
                ५. बीज मंत्र 'गं' और हाथी के मुख वाले भगवान के ध्यान की विधि की व्याख्या।
                ६. सिखाता है कि गणेश आध्यात्मिक मार्ग की बाधाओं को दूर करने वाले (विघ्नहर्ता) हैं।
                ७. वह 'ॐ' का साक्षात रूप हैं, वह ध्वनि जिससे जगत उत्पन्न होता है।
                ८. इसका पाठ करने से सभी कार्यों में सफलता और सत्य का साक्षात्कार होता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Panchabrahma Upanishad",
                                        titleHi = "पञ्चब्रह्म उपनिषद",
                                        summaryEn = "The Five Forms of Shiva",
                                        detailsEn = """
                1. Describes the five faces or aspects of Lord Shiva: Sadyojata, Vamadeva, Aghora, Tatpurusha, and Ishana.
                2. Sadyojata (West) represents the Earth and the power of creation.
                3. Vamadeva (North) represents Water and the power of preservation.
                4. Aghora (South) represents Fire and the power of dissolution/absorption.
                5. Tatpurusha (East) represents Air and the power of obscuration (Maya).
                6. Ishana (Upward) represents Ether and the power of Grace (Anugraha).
                7. Teaches that the entire universe is a manifestation of these five divine energies.
                8. Realizing Shiva through these five forms leads to total union with the Absolute.
            """.trimIndent(),
                                        detailsHi = """
                १. भगवान शिव के पांच मुखों या रूपों का वर्णन: सद्योजात, वामदेव, अघोर, तत्पुरुष और ईशान।
                २. सद्योजात (पश्चिम) पृथ्वी और सृजन की शक्ति का प्रतिनिधित्व करता है।
                ३. वामदेव (उत्तर) जल और पालन की शक्ति का प्रतिनिधित्व करता है।
                ४. अघोर (दक्षिण) अग्नि और संहार/विलय की शक्ति का प्रतिनिधित्व करता है।
                ५. तत्पुरुष (पूर्व) वायु और तिरोधान (माया) की शक्ति का प्रतिनिधित्व करता है।
                ६. ईशान (ऊपर) आकाश और अनुग्रह (कृपा) की शक्ति का प्रतिनिधित्व करता है।
                ७. सिखाता है कि संपूर्ण ब्रह्मांड इन पांच दिव्य ऊर्जाओं की अभिव्यक्ति है।
                ८. इन पांच रूपों के माध्यम से शिव को जानने से परब्रह्म के साथ पूर्ण मिलन होता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Jabali Upanishad",
                                        titleHi = "जाबालि उपनिषद",
                                        summaryEn = "The Soul and the Lord",
                                        detailsEn = """
                1. A dialogue where Sage Pippalada asks Sage Jabali about the nature of Truth.
                2. Defines 'Pasu' (Animal/Soul) as the being bound by the ropes of ego and world.
                3. Defines 'Pati' (Lord) as Shiva, who is the master of all Pasus.
                4. Explains that as long as the soul identifies with the body, it remains a Pasu.
                5. The smearing of ash (Bhasma) symbolizes the burning of the soul's animality.
                6. Describes the path of knowledge (Vidya) as the only way to break the Pasupata chains.
                7. Emphasizes the importance of the guru's grace in realizing one's Shiva-nature.
                8. Ends with the declaration that the Jiva is fundamentally one with Shiva.
            """.trimIndent(),
                                        detailsHi = """
                १. एक संवाद जहाँ ऋषि पिप्पलाद ऋषि जाबालि से सत्य के स्वरूप के बारे में पूछते हैं।
                २. 'पशु' (जीव/आत्मा) को अहंकार और संसार की रस्सियों से बंधा हुआ प्राणी बताया गया है।
                ३. 'पति' (स्वामी) शिव हैं, जो सभी पशुओं के मालिक हैं।
                ४. समझाता है कि जब तक आत्मा शरीर के साथ पहचान रखती है, वह 'पशु' बनी रहती है।
                ५. भस्म मलना आत्मा की पशुता (अज्ञान) को जलाने का प्रतीक है।
                ६. पाशुपत जंजीरों को तोड़ने का एकमात्र तरीका ज्ञान मार्ग (विद्या) बताया गया है।
                ७. अपने शिव-स्वरूप को पहचानने में गुरु की कृपा के महत्व पर जोर देता है।
                ८. इस घोषणा के साथ समाप्त होता है कि जीव मौलिक रूप से शिव के साथ एक है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Neelarudra Upanishad",
                                        titleHi = "नीलरुद्र उपनिषद",
                                        summaryEn = "The Blue-Necked Rudra",
                                        detailsEn = """
                1. A rare and mystical text from the Atharvaveda celebrating Rudra's Neelkanth form.
                2. Describes the cosmic sacrifice where Rudra consumed the poison to save the world.
                3. The blue neck represents the holding of the world's suffering without being affected.
                4. Praises Rudra as the thousands-eyed one who pervades all space.
                5. Teaches that Rudra resides in the lightning, the rain, and the thunder.
                6. He is the one who strikes the wicked and protects the righteous.
                7. Meditation on the blue-necked form is said to grant protection from all diseases.
                8. Identifies the blue throat as the symbol of infinite compassion and cosmic balance.
            """.trimIndent(),
                                        detailsHi = """
                १. अथर्ववेद का एक दुर्लभ ग्रंथ जो रुद्र के 'नीलकंठ' स्वरूप का गुणगान करता है।
                २. उस ब्रह्मांडीय यज्ञ का वर्णन जहाँ रुद्र ने जगत की रक्षा के लिए विष का पान किया था।
                ३. नीला कंठ बिना प्रभावित हुए जगत के दुखों को धारण करने का प्रतीक है।
                ४. रुद्र की स्तुति सहस्र-नेत्रों वाले के रूप में करता है जो समस्त आकाश में व्याप्त है।
                ५. सिखाता है कि रुद्र बिजली, वर्षा और गर्जना में निवास करते हैं।
                ६. वह वही हैं जो दुष्टों को दंड देते हैं और धर्मियों की रक्षा करते हैं।
                ७. नीलकंठ स्वरूप के ध्यान से सभी रोगों से सुरक्षा मिलने की बात कही गई है।
                ८. नीले कंठ को असीम करुणा और ब्रह्मांडीय संतुलन के प्रतीक के रूप में पहचानता है।
            """.trimIndent()
                                    )
                                )
                            ),
                            // 5. SHAKTA (GODDESS)
                            ScriptureNode(
                                titleEn = "5. Shakta (Goddess - 8)",
                                titleHi = "५. शाक्त (देवी - ८)",
                                summaryEn = "Divine Feminine & Primordial Power",
                                detailsEn = "These 8 Upanishads belong to the Shakta tradition. They identify the Divine Mother (Devi/Shakti) as the Supreme Brahman, the source of all energy, creation, and liberation. They detail the secrets of Sri Vidya and Yantra meditation.",
                                detailsHi = "ये ८ उपनिषद शाक्त परंपरा के हैं। ये दिव्य माँ (देवी/शक्ति) को परम ब्रह्म, समस्त ऊर्जा, सृष्टि और मुक्ति के स्रोत के रूप में पहचानते हैं। इनमें श्री विद्या और यंत्र ध्यान के रहस्यों का विवरण है।",
                                children = listOf(
                                    ScriptureNode(
                                        titleEn = "Tripuratapini Upanishad",
                                        titleHi = "त्रिपुरतापिनी उपनिषद",
                                        summaryEn = "The Triple Goddess",
                                        detailsEn = """
                1. A major Shakta text exploring the secrets of Tripura Sundari, the Goddess of the three cities.
                2. Explains the meaning of the 'Hadi' and 'Kadi' traditions of Sri Vidya.
                3. Describes the Goddess as the union of Shiva and Shakti, transcending all dualities.
                4. Details the meditation on the three planes of existence: physical, astral, and causal.
                5. Discusses the significance of the 15-lettered Panchadashi Mantra.
                6. Reveals how the Goddess creates the universe through her three powers: Will, Knowledge, and Action.
                7. Teaches that the Srichakra (Yantra) is a map of the entire cosmos and the human body.
                8. Realizing the Goddess leads to the dissolution of the ego into the ocean of bliss.
            """.trimIndent(),
                                        detailsHi = """
                १. तीन पुरों (नगरों) की देवी, त्रिपुरा सुंदरी के रहस्यों की खोज करने वाला प्रमुख शाक्त ग्रंथ।
                २. श्री विद्या की 'हादि' और 'कादि' परंपराओं के अर्थ की व्याख्या करता है।
                ३. देवी को शिव और शक्ति के मिलन के रूप में वर्णित करता है, जो सभी द्वैतों से परे हैं।
                ४. अस्तित्व के तीन स्तरों: भौतिक, सूक्ष्म और कारण लोकों पर ध्यान का विवरण देता है।
                ५. १५ अक्षरों वाले प्रसिद्ध 'पंचदशी मंत्र' के महत्व पर चर्चा करता है।
                ६. प्रकट करता है कि देवी अपनी तीन शक्तियों: इच्छा, ज्ञान और क्रिया द्वारा ब्रह्मांड की रचना करती हैं।
                ७. सिखाता है कि श्रीचक्र (यंत्र) संपूर्ण ब्रह्मांड और मानव शरीर का एक नक्शा है।
                ८. देवी का साक्षात्कार अहंकार को आनंद के सागर में विलीन कर देता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Tripura Upanishad",
                                        titleHi = "त्रिपुरा उपनिषद",
                                        summaryEn = "The Essence of Sri Vidya",
                                        detailsEn = """
                1. Focuses on the worship of the Goddess through the mystical Sri Yantra.
                2. Describes the three 'Purus' (cities) as the states of Waking, Dreaming, and Sleeping.
                3. The Goddess Tripura resides as the Fourth (Turiya) state, watching over the three.
                4. Explains the symbolic meaning of the weapons held by the Goddess: Bow, Arrows, Noose, and Goad.
                5. The Bow is the mind, the Arrows are the senses, the Noose is attachment, the Goad is anger.
                6. Teaches the internal worship (Antar-yaga) where the practitioner identifies with the Deity.
                7. Discusses the 16 vowels of the Sanskrit alphabet as the powers of the Moon (Nityas).
                8. Identifies the Bindu (center point) of the Yantra as the pure Consciousness.
            """.trimIndent(),
                                        detailsHi = """
                १. रहस्यमयी श्री यंत्र के माध्यम से देवी की उपासना पर केंद्रित ग्रंथ।
                २. तीन 'पुरों' (नगरों) को जाग्रत, स्वप्न और सुषुप्ति अवस्थाओं के रूप में वर्णित करता है।
                ३. देवी त्रिपुरा चौथी (तुरीय) अवस्था के रूप में निवास करती हैं, जो तीनों की देखरेख करती हैं।
                ४. देवी द्वारा धारण किए गए अस्त्रों का प्रतीकात्मक अर्थ: धनुष, बाण, पाश और अंकुश।
                ५. धनुष मन है, बाण इंद्रियां हैं, पाश आसक्ति है और अंकुश क्रोध है।
                ६. आंतरिक पूजा (अंतर-याग) सिखाता है जहाँ साधक स्वयं की पहचान देवी के साथ करता है।
                ७. संस्कृत वर्णमाला के १६ स्वरों को चंद्रमा की शक्तियों (नित्याओं) के रूप में चर्चा करता है।
                ८. यंत्र के बिंदु (केंद्र बिंदु) को शुद्ध चेतना के रूप में पहचानता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Sarasvatirahasya Upanishad",
                                        titleHi = "सरस्वतीरहस्य उपनिषद",
                                        summaryEn = "The Secret of Wisdom",
                                        detailsEn = """
                1. Dedicated to the secret knowledge of Saraswati, the Goddess of Wisdom and Speech.
                2. Contains the 'Saraswati Ashtottara Sata Namavali' (108 names) and their meanings.
                3. Describes the Goddess as the white-clad power that illuminates the intellect (Buddhi).
                4. Explains that all Vedas and sciences emerge from the 'Vak' (Primordial Sound) of Saraswati.
                5. Teaches the meditation on the Goddess sitting on a white lotus, holding a book and a Veena.
                6. Reveals that Saraswati is the Kundalini energy that moves from the root to the throat.
                7. Practicing this Vidya grants eloquence, memory, and ultimate self-realization.
                8. Ends with the declaration that she is the power of Brahman that removes all dullness.
            """.trimIndent(),
                                        detailsHi = """
                १. ज्ञान और वाणी की देवी सरस्वती के गुप्त ज्ञान को समर्पित ग्रंथ।
                २. इसमें 'सरस्वती अष्टोत्तर शत नामावली' (१०८ नाम) और उनके अर्थ शामिल हैं।
                ३. देवी को श्वेत वस्त्र धारण करने वाली शक्ति के रूप में वर्णित करता है जो बुद्धि को प्रकाशित करती हैं।
                ४. समझाता है कि सभी वेद और विज्ञान सरस्वती की 'वाक्' (आदि ध्वनि) से उत्पन्न होते हैं।
                ५. सफेद कमल पर विराजमान, हाथ में पुस्तक और वीणा लिए देवी के ध्यान की शिक्षा देता है।
                ६. प्रकट करता है कि सरस्वती ही वह कुंडली शक्ति है जो मूलाधार से कंठ तक गति करती है।
                ७. इस विद्या का अभ्यास वाकसिद्धि, स्मृति और अंतिम आत्म-साक्षात्कार प्रदान करता है।
                ८. इस घोषणा के साथ समाप्त होता है कि वह ब्रह्म की वह शक्ति है जो सभी जड़ता को दूर करती है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Saubhagyalakshmi Upanishad",
                                        titleHi = "सौभाग्यलक्ष्मी उपनिषद",
                                        summaryEn = "Fortune and Yoga",
                                        detailsEn = """
                1. Combines the worship of Lakshmi (Goddess of Fortune) with the practice of Hatha Yoga.
                2. Describes Lakshmi not just as physical wealth, but as 'Saubhagya' (Divine Grace).
                3. Explains the meditation on the heart center as the seat of the Golden Goddess.
                4. Details the 9 wheels (Chakras) of the body and their presiding Shakti deities.
                5. Discusses the purification of the 72,000 Nadis to attain the vision of Lakshmi.
                6. Teaches that the ultimate wealth is the realization of the Atman.
                7. Links the abundance of the external world with the richness of the internal spirit.
                8. One who master this Vidya attains both worldly prosperity and spiritual liberation.
            """.trimIndent(),
                                        detailsHi = """
                १. लक्ष्मी (भाग्य की देवी) की पूजा को हठयोग के अभ्यास के साथ जोड़ता है।
                २. लक्ष्मी को न केवल भौतिक धन, बल्कि 'सौभाग्य' (दिव्य कृपा) के रूप में वर्णित करता है।
                ३. हृदय केंद्र पर स्वर्ण देवी के निवास स्थान के रूप में ध्यान की व्याख्या करता है।
                ४. शरीर के ९ चक्रों और उनकी अधिष्ठात्री शक्ति देवियों का विवरण देता है।
                ५. लक्ष्मी के दर्शन पाने के लिए ७२,००० नाड़ियों की शुद्धि पर चर्चा करता है।
                ६. सिखाता है कि वास्तविक धन आत्मा का साक्षात्कार ही है।
                ७. बाहरी दुनिया की प्रचुरता को आंतरिक आत्मा की समृद्धि के साथ जोड़ता है।
                ८. जो इस विद्या में निपुण होता है, वह सांसारिक समृद्धि और आध्यात्मिक मुक्ति दोनों प्राप्त करता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Bhavana Upanishad",
                                        titleHi = "भावना उपनिषद",
                                        summaryEn = "Contemplation on the Body",
                                        detailsEn = """
                1. A technical Shakta text that maps the Srichakra Yantra onto the human body.
                2. 'Bhavana' means internal contemplation or feeling.
                3. Explains that the body is the Yantra, and the sense organs are the attendant deities.
                4. The nine layers of the Srichakra represent the nine openings and layers of the human form.
                5. The master (Guru) is the power that activates the connection between the two.
                6. Identifies the central Bindu with the pure 'I-Consciousness' (Aham-Tattva).
                7. Teaches that external rituals are only preparations for this deep internal contemplation.
                8. By this practice, the distance between the worshipper and the Goddess disappears.
            """.trimIndent(),
                                        detailsHi = """
                १. एक तकनीकी शाक्त ग्रंथ जो श्रीचक्र यंत्र को मानव शरीर पर चित्रित करता है।
                २. 'भावना' का अर्थ है आंतरिक चिंतन या गहन अनुभूति।
                ३. समझाता है कि शरीर ही यंत्र है, और इंद्रियां सहायक देवियां हैं।
                ४. श्रीचक्र की नौ परतें मानव शरीर के नौ द्वारों और परतों का प्रतिनिधित्व करती हैं।
                ५. गुरु वह शक्ति है जो इन दोनों के बीच के संबंध को सक्रिय करती है।
                ६. केंद्रीय बिंदु को शुद्ध 'अहं-चेतना' (मैं-तत्व) के साथ पहचानता है।
                ७. सिखाता है कि बाहरी अनुष्ठान केवल इस गहरे आंतरिक चिंतन की तैयारी हैं।
                ८. इस अभ्यास से उपासक और देवी के बीच की दूरी समाप्त हो जाती है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Bahvricha Upanishad",
                                        titleHi = "बह्वृच उपनिषद",
                                        summaryEn = "Devi as the Source",
                                        detailsEn = """
                1. A Rigvedic Shakta text declaring that Devi alone existed before the creation.
                2. She is the 'Mula-Prakriti' (Root Nature) from which Brahma, Vishnu, and Shiva emerge.
                3. Describes her as the 'Para-Shakti' who is both with form and without form.
                4. Explains that the entire universe is a vibration of her conscious energy.
                5. She is the soul of all beings and the power behind every action.
                6. Teaches that the realization 'I am She' (Sa-Aham) is the ultimate secret.
                7. Discusses her presence in the Rig, Yajur, and Sama Vedas as the underlying truth.
                8. Concludes that the Goddess is the absolute Brahman, beyond space and time.
            """.trimIndent(),
                                        detailsHi = """
                १. ऋग्वेद का शाक्त ग्रंथ जो घोषित करता है कि सृष्टि से पहले केवल देवी का अस्तित्व था।
                २. वह 'मूल-प्रकृति' हैं जिससे ब्रह्मा, विष्णु और शिव उत्पन्न होते हैं।
                ३. उन्हें 'परा-शक्ति' के रूप में वर्णित करता है जो सगुण और निर्गुण दोनों हैं।
                ४. समझाता है कि संपूर्ण ब्रह्मांड उनकी सचेतन ऊर्जा का एक स्पंदन (vibration) है।
                ५. वह सभी प्राणियों की आत्मा और हर कार्य के पीछे की शक्ति हैं।
                ६. सिखाता है कि 'वह मैं हूँ' (सा-अहं) की अनुभूति ही अंतिम रहस्य है।
                ७. ऋक्, यजुष् और साम वेदों में अंतर्निहित सत्य के रूप में उनकी उपस्थिति की चर्चा करता है।
                ८. निष्कर्ष निकालता है कि देवी ही पूर्ण ब्रह्म हैं, जो देश और काल से परे हैं।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Devi Upanishad",
                                        titleHi = "देवी उपनिषद",
                                        summaryEn = "The Glory of the Mother",
                                        detailsEn = """
                1. Part of the Atharvaveda, where the gods approach the Goddess and ask, 'Who are you?'
                2. Devi replies: 'I am the form of Brahman. From me emerges the world of Prakriti and Purusha.'
                3. She identifies herself as the void and the non-void, the joy and the non-joy.
                4. She is the knowledge and the ignorance, the born and the unborn.
                5. Contains the 'Devi Gayatri' mantra and the 'Navarna Mantra' essence.
                6. Describes her as the power that enables Vishnu to preserve and Shiva to destroy.
                7. Teaches that worshipping her grants protection from all fears and planetary afflictions.
                8. One who meditates on her as the heart-space attains the supreme state of peace.
            """.trimIndent(),
                                        detailsHi = """
                १. अथर्ववेद का भाग, जहाँ देवता देवी के पास जाकर पूछते हैं, 'आप कौन हैं?'
                २. देवी उत्तर देती हैं: 'मैं ब्रह्म का स्वरूप हूँ। मुझसे ही प्रकृति और पुरुष का जगत निकलता है।'
                ३. वह स्वयं को शून्य और अशून्य, आनंद और अन-आनंद के रूप में पहचानती हैं।
                ४. वह ज्ञान और अज्ञान हैं, जन्मी और अजन्मी हैं।
                ५. इसमें 'देवी गायत्री' मंत्र और 'नवार्ण मंत्र' का सार शामिल है।
                ६. उन्हें उस शक्ति के रूप में वर्णित करता है जो विष्णु को पालन और शिव को संहार करने में समर्थ बनाती है।
                ७. सिखाता है कि उनकी पूजा सभी भयों और ग्रह दोषों से सुरक्षा प्रदान करती है।
                ८. जो उन्हें हृदय-आकाश के रूप में ध्याता है, वह शांति की परम अवस्था को प्राप्त करता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Sita Upanishad",
                                        titleHi = "सीता उपनिषद",
                                        summaryEn = "The Power of Rama",
                                        detailsEn = """
                1. Describes Sita not just as Rama's wife, but as the Primordial Shakti (Mula-Prakriti).
                2. She is the power of Will (Iccha), Knowledge (Jnana), and Action (Kriya) of the Lord.
                3. Explains that Sita is the 'Yoga-Maya' who makes the world appear real.
                4. Describes her three forms: the power of the word, the power of matter, and the power of light.
                5. She resides in the furrow of the earth and the heart of the devotee.
                6. Teaches that through Sita, one reaches the supreme state of Rama (Brahman).
                7. Discusses the symbolic meaning of the 'Lakshmana' as the individual soul and 'Rama' as the supreme.
                8. Worshipping Sita leads to the balance of the material and spiritual life.
            """.trimIndent(),
                                        detailsHi = """
                १. सीता को केवल राम की पत्नी के रूप में नहीं, बल्कि आदि शक्ति (मूल-प्रकृति) के रूप में वर्णित करता है।
                २. वह भगवान की इच्छा, ज्ञान और क्रिया शक्ति हैं।
                ३. समझाता है कि सीता ही वह 'योग-माया' हैं जो जगत को वास्तविक रूप में दिखाती हैं।
                ४. उनके तीन रूपों का वर्णन: वाणी की शक्ति, पदार्थ की शक्ति और प्रकाश की शक्ति।
                ५. वह पृथ्वी की रेखा (हल की रेखा) और भक्त के हृदय में निवास करती हैं।
                ६. सिखाता है कि सीता के माध्यम से ही राम (ब्रह्म) की परम अवस्था तक पहुँचा जा सकता है।
                ७. 'लक्ष्मण' को जीवात्मा और 'राम' को परमात्मा के रूप में प्रतीकात्मक अर्थ की चर्चा करता है।
                ८. सीता की उपासना भौतिक और आध्यात्मिक जीवन के संतुलन की ओर ले जाती है।
            """.trimIndent()
                                    )
                                )
                            ),
                            // 6. VAISHNAVA (VISHNU)
                            ScriptureNode(
                                titleEn = "6. Vaishnava (Vishnu - 14)",
                                titleHi = "६. वैष्णव (विष्णु - १४)",
                                summaryEn = "Devotion to the Sustainer & His Avatars",
                                detailsEn = "These 14 Upanishads belong to the Vaishnava tradition. They establish Lord Vishnu as the Supreme Brahman, the sustainer of the cosmic order. They detail the worship of various avatars like Rama, Krishna, Narasimha, and Hayagriva, focusing on Bhakti (devotion) and Prapatti (surrender).",
                                detailsHi = "ये १४ उपनिषद वैष्णव परंपरा के हैं। ये भगवान विष्णु को परब्रह्म, ब्रह्मांडीय व्यवस्था के पालनहार के रूप में स्थापित करते हैं। इनमें राम, कृष्ण, नरसिंह और हयग्रीव जैसे विभिन्न अवतारों की उपासना का विवरण है, जो भक्ति और प्रपत्ति (शरणागति) पर केंद्रित है।",
                                children = listOf(
                                    ScriptureNode(
                                        titleEn = "Narayana Upanishad",
                                        titleHi = "नारायण उपनिषद",
                                        summaryEn = "The Supreme Sustainer",
                                        detailsEn = """
                1. A fundamental text from the Krishna Yajurveda that identifies Narayana as the source of all.
                2. Describes how Brahma, Shiva, Indra, and all elements (Earth, Water, etc.) emerge from Narayana.
                3. Proclaims that everything that was, is, and will be is solely the manifestation of Narayana.
                4. Explains the mystical power of the eight-syllabled mantra: 'Om Namo Narayanaya'.
                5. Declares that chanting this mantra grants the practitioner a long life, wealth, and spiritual freedom.
                6. Reveals that the heart of the devotee is the 'Vaikuntha' where the Lord resides.
                7. Teaches that Narayana is the witness within (Antaryamin) who guides all living entities.
                8. Chanting this Upanishad is said to remove the fear of birth and death instantly.
            """.trimIndent(),
                                        detailsHi = """
                १. कृष्ण यजुर्वेद का एक मौलिक ग्रंथ जो नारायण को सभी का स्रोत बताता है।
                २. वर्णन करता है कि कैसे ब्रह्मा, शिव, इंद्र और सभी तत्व नारायण से ही उत्पन्न होते हैं।
                ३. उद्घोष करता है कि जो कुछ भी था, है और होगा, वह केवल नारायण की ही अभिव्यक्ति है।
                ४. अष्टाक्षर मंत्र: 'ॐ नमो नारायणाय' की रहस्यमयी शक्ति की व्याख्या करता है।
                ५. घोषणा करता है कि इस मंत्र का जप साधक को लंबी आयु, धन और आध्यात्मिक स्वतंत्रता प्रदान करता है।
                ६. प्रकट करता है कि भक्त का हृदय ही वह 'वैकुंठ' है जहाँ भगवान निवास करते हैं।
                ७. सिखाता है कि नारायण वह अंतर्यामी साक्षी हैं जो सभी जीवों का मार्गदर्शन करते हैं।
                ८. इस उपनिषद के पाठ से जन्म और मृत्यु का भय तत्काल समाप्त हो जाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Nrisimhatapini Upanishad",
                                        titleHi = "नृसिंहतापिनी उपनिषद",
                                        summaryEn = "The Secret of the Lion Avatar",
                                        detailsEn = """
                1. One of the most important Vaishnava texts, split into Purva (Early) and Uttara (Later) sections.
                2. Focuses on the 'Anustubh Mantra Raja'—the supreme mantra of Lord Narasimha.
                3. Describes the fierce form of Narasimha as the protector of the soul from the clutches of ignorance.
                4. Explains that the universe is created, sustained, and dissolved by the power of the Narasimha mantra.
                5. Details the meditation on the Sudarshana Chakra as the weapon that cuts the ego.
                6. Discusses the four states of consciousness (Waking to Turiya) through the lens of Narasimha's power.
                7. Teaches that the 'Great Lion' is actually the inner Self who destroys the 'demon' within.
                8. Worshipping this form grants absolute victory over all internal and external enemies.
            """.trimIndent(),
                                        detailsHi = """
                १. सबसे महत्वपूर्ण वैष्णव ग्रंथों में से एक, जो पूर्व और उत्तर भागों में विभाजित है।
                २. यह 'अनुष्टुप मंत्र राज'—भगवान नरसिंह के सर्वोच्च मंत्र पर केंद्रित है।
                ३. नरसिंह के उग्र स्वरूप को अज्ञान के चंगुल से आत्मा के रक्षक के रूप में वर्णित करता है।
                ४. समझाता है कि ब्रह्मांड की रचना, पालन और संहार नरसिंह मंत्र की शक्ति से ही होता है।
                ५. सुदर्शन चक्र के ध्यान का विवरण देता है, जो अहंकार को काटने वाला अस्त्र है।
                ६. नरसिंह की शक्ति के माध्यम से चेतना की चार अवस्थाओं (जाग्रत से तुरीय) की चर्चा करता है।
                ७. सिखाता है कि वह 'महासिंह' वास्तव में अंतरात्मा है जो भीतर के 'असुर' का नाश करती है।
                ८. इस स्वरूप की उपासना आंतरिक और बाहरी सभी शत्रुओं पर पूर्ण विजय प्रदान करती है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Mahanarayana Upanishad",
                                        titleHi = "महानारायण उपनिषद",
                                        summaryEn = "The Cosmic Narayana",
                                        detailsEn = """
                1. A massive collection of Vedic hymns used in the Yajurvedic Sandhyavandanam rituals.
                2. Contains the 'Narayana Suktam' which describes the Lord as the thousands-headed cosmic person.
                3. Identifies the blue flame within the heart (Dahara-vidya) as the presence of Narayana.
                4. Describes the path of Archiradi-marga (the path of light) taken by the soul after death.
                5. Equates Narayana with the Sun, the Fire, the Air, and the Eternal Time.
                6. Details various prayers for social welfare, health, and protection from sins.
                7. Recommends the internal sacrifice (Antaryaga) where one's own ego is the offering.
                8. Proclaims that Narayana is both the efficient and the material cause of the universe.
            """.trimIndent(),
                                        detailsHi = """
                १. यजुर्वेदीय संध्यावंदन अनुष्ठानों में उपयोग किए जाने वाले वैदिक भजनों का विशाल संग्रह।
                २. इसमें 'नारायण सूक्तम' शामिल है जो भगवान को सहस्र-शीर्ष वाले विराट पुरुष के रूप में वर्णित करता है।
                ३. हृदय के भीतर की नीली लौ (दहर-विद्या) को नारायण की उपस्थिति के रूप में पहचानता है।
                ४. मृत्यु के बाद जीवात्मा द्वारा लिए जाने वाले अर्चिरादि-मार्ग (प्रकाश का मार्ग) का वर्णन करता है।
                ५. नारायण को सूर्य, अग्नि, वायु और शाश्वत काल (समय) के समान बताता है।
                ६. सामाजिक कल्याण, स्वास्थ्य और पापों से सुरक्षा के लिए विभिन्न प्रार्थनाओं का विवरण।
                ७. आंतरिक यज्ञ (अंतर्याग) की सलाह देता है जहाँ स्वयं का अहंकार ही आहुति है।
                ८. उद्घोष करता है कि नारायण ब्रह्मांड के निमित्त और उपादान दोनों ही कारण हैं।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Ramatapini Upanishad",
                                        titleHi = "रामतापिनी उपनिषद",
                                        summaryEn = "The Science of Rama",
                                        detailsEn = """
                1. Dedicated to Lord Rama as the supreme Brahman who bestows bliss.
                2. Explains the meaning of the name 'Rama': 'He in whom the Yogis delight'.
                3. Details the Rama-yantra and the method of meditating on the Rama-mantra.
                4. Describes the marriage of Rama and Sita as the union of the Soul and the Power of Maya.
                5. Identifies the city of Ayodhya as the spiritual heart center (Ajna/Anahata).
                6. Discusses the significance of the letters 'R' and 'Ma' as the solar and lunar energies.
                7. States that Rama is the 'Taraka' (Savior) who takes the seeker across the ocean of Samsara.
                8. Teaches that worshipping Rama is equivalent to worshipping the entire universe.
            """.trimIndent(),
                                        detailsHi = """
                १. भगवान राम को समर्पित, जो आनंद प्रदान करने वाले साक्षात परब्रह्म हैं।
                २. 'राम' नाम के अर्थ की व्याख्या: 'वह जिसमें योगी रमण करते हैं'।
                ३. राम-यंत्र और राम-मंत्र के ध्यान की विधि का विस्तृत विवरण।
                ४. राम और सीता के विवाह को आत्मा और माया की शक्ति के मिलन के रूप में वर्णित करता है।
                ५. अयोध्या नगरी को आध्यात्मिक हृदय केंद्र (आज्ञा/अनाहत) के रूप में पहचानता है।
                ६. 'र' और 'म' अक्षरों के महत्व की सौर और चंद्र ऊर्जा के रूप में चर्चा करता है।
                ७. बताता है कि राम ही वह 'तारक' हैं जो साधक को संसार सागर से पार ले जाते हैं।
                ८. सिखाता है कि राम की उपासना संपूर्ण ब्रह्मांड की उपासना के समान है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Ramarahasya Upanishad",
                                        titleHi = "रामरहस्य उपनिषद",
                                        summaryEn = "The Esoteric Secret of Rama",
                                        detailsEn = """
                1. A mystical text where Hanuman asks Lord Rama about the secrets of liberation.
                2. Rama reveals that he is the soul of all and the underlying reality of the Vedas.
                3. Explains the significance of the Hanuman-chalisa-like devotion in attaining Rama.
                4. Describes the esoteric meaning of Rama's brothers: Bharata (Mind), Lakshmana (Service), Shatrughna (Control).
                5. Details the Rama-kavacha (spiritual armor) for protection from negative influences.
                6. Teaches that the realization of Rama is the end of the illusion of 'mine and thine'.
                7. Discusses the different types of Rama mantras and their specific vibrations.
                8. One who knows the secret of Rama is liberated from the cycles of millions of births.
            """.trimIndent(),
                                        detailsHi = """
                १. एक रहस्यमयी ग्रंथ जहाँ हनुमान जी भगवान राम से मुक्ति के रहस्यों के बारे में पूछते हैं।
                २. राम प्रकट करते हैं कि वे सबकी आत्मा हैं और वेदों की अंतर्निहित वास्तविकता हैं।
                ३. राम की प्राप्ति में हनुमान जैसी अनन्य भक्ति के महत्व को समझाता है।
                ४. राम के भाइयों का गूढ़ अर्थ: भरत (मन), लक्ष्मण (सेवा), शत्रुघ्न (इंद्रिय दमन)।
                ५. नकारात्मक प्रभावों से सुरक्षा के लिए राम-कवच (आध्यात्मिक कवच) का विवरण।
                ६. सिखाता है कि राम का साक्षात्कार ही 'मेरा और तेरा' के भ्रम का अंत है।
                ७. विभिन्न प्रकार के राम मंत्रों और उनके विशिष्ट स्पंदनों (vibrations) की चर्चा।
                ८. जो राम के रहस्य को जानता है, वह करोड़ों जन्मों के चक्रों से मुक्त हो जाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Gopalatapini Upanishad",
                                        titleHi = "गोपालतापिनी उपनिषद",
                                        summaryEn = "The Secret of Krishna",
                                        detailsEn = """
                1. The foremost scripture for Krishna devotees, exploring the mystery of Gopal (The Shepherd).
                2. Explains the five-syllabled mantra: 'Klim Krishnaya Govindaya Gopi-jana-vallabhaya Swaha'.
                3. Describes Krishna as the 'Sat-Chit-Ananda' (Existence-Knowledge-Bliss) embodied.
                4. Explains the meaning of 'Gopala': One who protects the cows (Vedas/Senses).
                5. Identifies Mathura as the center of the spiritual universe and the soul's home.
                6. Discusses the flute of Krishna as the call of the Divine attracting the souls.
                7. Teaches the path of 'Para-Bhakti'—the highest love where no desire remains.
                8. Declares that Krishna is the supreme light that resides in the heart of the wise.
            """.trimIndent(),
                                        detailsHi = """
                १. कृष्ण भक्तों के लिए सर्वप्रमुख उपनिषद, जो गोपाल (ग्वाले) के रहस्य की खोज करता है।
                २. पंचपदी मंत्र की व्याख्या: 'क्लीं कृष्णाय गोविंदाय गोपीजनवल्लभाय स्वाहा'।
                ३. कृष्ण को साक्षात 'सच्चिदानंद' (अस्तित्व-ज्ञान-आनंद) के स्वरूप में वर्णित करता है।
                ४. 'गोपाल' शब्द का अर्थ: वह जो गायों (वेदों/इंद्रियों) की रक्षा करता है।
                ५. मथुरा को आध्यात्मिक ब्रह्मांड के केंद्र और आत्मा के घर के रूप में पहचानता है।
                ६. कृष्ण की बांसुरी को दिव्य पुकार के रूप में वर्णित करता है जो आत्माओं को आकर्षित करती है।
                ७. 'परा-भक्ति' के मार्ग की शिक्षा—वह सर्वोच्च प्रेम जहाँ कोई इच्छा शेष नहीं रहती।
                ८. घोषणा करता है कि कृष्ण वह परम ज्योति हैं जो ज्ञानियों के हृदय में निवास करती हैं।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Krishna Upanishad",
                                        titleHi = "कृष्ण उपनिषद",
                                        summaryEn = "The Eternal Play",
                                        detailsEn = """
                1. Describes the birth of Lord Krishna as a cosmic event to restore Dharma.
                2. Explains the deeper meaning of Krishna's life in Vraja as a spiritual allegory.
                3. The Gopis represent the Vedic hymns, and the trees of Vrindavan are the Sages.
                4. The cows are the various paths of knowledge, and the forest is the field of life.
                5. Teaches that everything in Krishna's life has a specific symbolic purpose.
                6. Discusses the Rasa-Lila as the dance of the supreme soul with individual souls.
                7. Explains that Krishna is the only male (Purusha) and all other beings are female (Prakriti).
                8. Worshipping Krishna through love is described as the easiest path to Moksha in Kali Yuga.
            """.trimIndent(),
                                        detailsHi = """
                १. धर्म की स्थापना के लिए भगवान कृष्ण के जन्म को एक ब्रह्मांडीय घटना के रूप में वर्णित करता है।
                २. ब्रज में कृष्ण के जीवन के गहरे अर्थ को एक आध्यात्मिक रूपक के रूप में समझाता है।
                ३. गोपियाँ वेदों की ऋचाओं का प्रतिनिधित्व करती हैं, और वृंदावन के वृक्ष ऋषिगण हैं।
                ४. गायें ज्ञान के विभिन्न मार्ग हैं, और वन जीवन का क्षेत्र है।
                ५. सिखाता है कि कृष्ण के जीवन की हर घटना का एक विशिष्ट प्रतीकात्मक उद्देश्य है।
                ६. रासलीला को परमात्मा के साथ जीवात्माओं के मिलन के नृत्य के रूप में वर्णित करता है।
                ७. समझाता है कि केवल कृष्ण ही पुरुष हैं और बाकी सभी प्राणी प्रकृति (स्त्री) स्वरूप हैं।
                ८. कलियुग में प्रेम के माध्यम से कृष्ण की उपासना को मोक्ष का सबसे आसान मार्ग बताया गया है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Hayagriva Upanishad",
                                        titleHi = "हयग्रीव उपनिषद",
                                        summaryEn = "The Avatar of Knowledge",
                                        detailsEn = """
                1. Dedicated to Hayagriva, the horse-headed avatar of Vishnu who recovered the Vedas.
                2. Hayagriva is worshipped as the Lord of Speech (Vagisvara) and Wisdom.
                3. Contains the powerful Hayagriva mantras for enhancing memory and intelligence.
                4. Describes the form of the Lord as white as the moon, holding a book and a rosary.
                5. Explains that all knowledge, both secular and spiritual, flows from Hayagriva.
                6. Teaches that by meditating on Him, one gains the ability to interpret the scriptures correctly.
                7. Reciting this Upanishad is said to remove the darkness of dullness from the mind.
                8. Identifies the Lord with the primordial sound (Pranava) that predates creation.
            """.trimIndent(),
                                        detailsHi = """
                १. हयग्रीव को समर्पित, विष्णु के अश्व-मुख अवतार जिन्होंने वेदों को पुनः प्राप्त किया था।
                २. हयग्रीव की उपासना वाणी के स्वामी (वागीश्वर) और बुद्धि के देवता के रूप में की जाती है।
                ३. स्मृति और बुद्धि को बढ़ाने के लिए शक्तिशाली हयग्रीव मंत्रों को शामिल करता है।
                ४. भगवान के स्वरूप को चंद्रमा के समान श्वेत, हाथ में पुस्तक और माला लिए वर्णित करता है।
                ५. समझाता है कि सभी ज्ञान, चाहे वह लौकिक हो या आध्यात्मिक, हयग्रीव से ही निकलता है।
                ६. सिखाता है कि उनका ध्यान करने से शास्त्रों की सही व्याख्या करने की शक्ति प्राप्त होती है।
                ७. इस उपनिषद के पाठ से मन की जड़ता का अंधकार दूर होने की बात कही गई है।
                ८. भगवान की पहचान उस आदि ध्वनि (प्रणव) से करता है जो सृष्टि से भी प्राचीन है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Dattatreya Upanishad",
                                        titleHi = "दत्तात्रेय उपनिषद",
                                        summaryEn = "The Avatar of the Trinity",
                                        detailsEn = """
                1. Focuses on Lord Dattatreya, who embodies Brahma, Vishnu, and Shiva in one form.
                2. Describes Dattatreya as the eternal Avadhuta (the liberated wanderer).
                3. Explains the meaning of the name: 'Datta' (Given) by the Trinity to Sage Atri.
                4. Details the tantric and yogic methods of meditating on Dattatreya.
                5. Discusses the 24 gurus of Dattatreya from nature (e.g., Earth, Water, Moth).
                6. Teaches that the seeker should learn wisdom from every object in the universe.
                7. Explains that Dattatreya resides in the space beyond the five elements.
                8. Chanting the Dattatreya mantra removes the obstacles of the ego and grants Siddhis.
            """.trimIndent(),
                                        detailsHi = """
                १. भगवान दत्तात्रेय पर केंद्रित, जो एक ही रूप में ब्रह्मा, विष्णु और शिव को धारण करते हैं।
                २. दत्तात्रेय को शाश्वत अवधूत (मुक्त घुमक्कड़) के रूप में वर्णित करता है।
                ३. नाम का अर्थ: त्रिदेवों द्वारा ऋषि अत्रि को 'दत्त' (दिया गया)।
                ४. दत्तात्रेय पर ध्यान लगाने की तांत्रिक और योगिक विधियों का विवरण।
                ५. प्रकृति से दत्तात्रेय के २४ गुरुओं (जैसे पृथ्वी, जल, पतंगा) की चर्चा करता है।
                ६. सिखाता है कि साधक को ब्रह्मांड की हर वस्तु से ज्ञान प्राप्त करना चाहिए।
                ७. समझाता है कि दत्तात्रेय पांच तत्वों से परे शून्य आकाश में निवास करते हैं।
                ८. दत्तात्रेय मंत्र के जप से अहंकार की बाधाएं दूर होती हैं और सिद्धियां प्राप्त होती हैं।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Garuda Upanishad",
                                        titleHi = "गरुड़ उपनिषद",
                                        summaryEn = "The Power of the Vehicle",
                                        detailsEn = """
                1. A mystical text dealing with the power of Garuda, the eagle vehicle of Vishnu.
                2. Historically used as a 'Mantra-Shastra' to cure snake bites and poisonings.
                3. Describes Garuda as the embodiment of the Vedas—the 'Bird of the Vedas'.
                4. Contains specific seed-mantras (Beeja) to harness the solar energy of Garuda.
                5. Teaches that Garuda represents the speed of thought and the soaring of the soul.
                6. Discusses the relationship between Garuda and the serpents (representing sins/desires).
                7. Worshipping Garuda grants protection from all types of planetary and poisonous threats.
                8. Identifies the wings of Garuda as the expansion of the spiritual intellect.
            """.trimIndent(),
                                        detailsHi = """
                १. विष्णु के गरुड़ वाहन की शक्ति से संबंधित एक रहस्यमयी ग्रंथ।
                २. ऐतिहासिक रूप से सांप के काटने और जहर के इलाज के लिए 'मंत्र-शास्त्र' के रूप में उपयोग किया जाता था।
                ३. गरुड़ को वेदों के साक्षात रूप—'वेद-पक्षी' के रूप में वर्णित करता है।
                ४. गरुड़ की सौर ऊर्जा का उपयोग करने के लिए विशिष्ट बीज-मंत्रों को शामिल करता है।
                ५. सिखाता है कि गरुड़ विचार की गति और आत्मा की उड़ान का प्रतिनिधित्व करते हैं।
                ६. गरुड़ और सर्पों (जो पापों/इच्छाओं का प्रतीक हैं) के बीच के संबंध की चर्चा करता है।
                ७. गरुड़ की उपासना सभी प्रकार के ग्रह दोषों और विषैले खतरों से सुरक्षा प्रदान करती है।
                ८. गरुड़ के पंखों की पहचान आध्यात्मिक बुद्धि के विस्तार के रूप में करता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Kalisantarana Upanishad",
                                        titleHi = "कलिसन्तरण उपनिषद",
                                        summaryEn = "Crossing the Kali Yuga",
                                        detailsEn = """
                1. A very popular text where Narada asks Brahma for a way to cross the ocean of Kali Yuga.
                2. Brahma reveals the Mahamantra: 'Hare Rama Hare Rama Rama Rama Hare Hare...'.
                3. States that there is no other path superior to this in the present age of darkness.
                4. The mantra has sixteen names which represent the sixteen 'Kalas' (parts) of the soul.
                5. By chanting these names, the layer of ignorance covering the soul is destroyed.
                6. There are no strict rules for chanting this; it can be done anywhere, anytime.
                7. Teaches that pure devotion (Bhakti) is more effective than dry knowledge in this age.
                8. Reciting this mantra with faith grants the same merit as performing all Vedic rituals.
            """.trimIndent(),
                                        detailsHi = """
                १. एक अत्यंत लोकप्रिय ग्रंथ जहाँ नारद ब्रह्मा जी से कलियुग के सागर को पार करने का उपाय पूछते हैं।
                २. ब्रह्मा जी महामंत्र प्रकट करते हैं: 'हरे राम हरे राम राम राम हरे हरे...'।
                ३. बताता है कि अंधकार के इस वर्तमान युग में इससे श्रेष्ठ अन्य कोई मार्ग नहीं है।
                ४. इस मंत्र में सोलह नाम हैं जो आत्मा की सोलह 'कलाओं' का प्रतिनिधित्व करते हैं।
                ५. इन नामों के जप से आत्मा को ढकने वाली अज्ञान की परत नष्ट हो जाती है।
                ६. इसके जप के लिए कोई कड़े नियम नहीं हैं; इसे कहीं भी, कभी भी किया जा सकता है।
                ७. सिखाता है कि इस युग में शुष्क ज्ञान की तुलना में शुद्ध भक्ति अधिक प्रभावी है।
                ८. श्रद्धा के साथ इस मंत्र का पाठ करने से सभी वैदिक अनुष्ठानों के समान पुण्य प्राप्त होता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Vasudeva Upanishad",
                                        titleHi = "वासुदेव उपनिषद",
                                        summaryEn = "Meditation on the Inner Lord",
                                        detailsEn = """
                1. Focuses on Vasudeva (The all-pervasive Lord) as the ultimate refuge.
                2. Explains the ritual and meaning of applying the 'Urdhva Pundra' (Vaishnava tilak).
                3. The tilak is described as a mark of the Lord's footprint on the body of the devotee.
                4. Teaches that by marking the body, the devotee becomes a moving temple of Vishnu.
                5. Details the meditation on the Lord residing in the lotus of the heart.
                6. Explains that the name 'Vasudeva' means 'He who dwells in everything'.
                7. Discusses the purification of the mind through constant remembrance (Smaranam).
                8. One who meditates on Vasudeva realizes that the world is but a play of His energy.
            """.trimIndent(),
                                        detailsHi = """
                १. वासुदेव (सर्वव्यापी भगवान) को अंतिम शरणस्थल के रूप में केंद्रित करता है।
                २. 'ऊर्ध्व पुंड्र' (वैष्णव तिलक) लगाने की विधि और उसके अर्थ की व्याख्या करता है।
                ३. तिलक को भक्त के शरीर पर भगवान के पद-चिन्ह के रूप में वर्णित किया गया है।
                ४. सिखाता है कि शरीर पर तिलक लगाने से भक्त विष्णु का चलता-फिरता मंदिर बन जाता है।
                ५. हृदय कमल में निवास करने वाले भगवान के ध्यान का विवरण।
                ६. 'वासुदेव' नाम का अर्थ समझाता है: 'वह जो हर चीज में बसता है'।
                ७. निरंतर स्मरण (स्मरणम) के माध्यम से मन की शुद्धि पर चर्चा करता है।
                ८. जो वासुदेव का ध्यान करता है, वह जान लेता है कि संसार उनकी ऊर्जा का ही खेल है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Avyakta Upanishad",
                                        titleHi = "अव्यक्त उपनिषद",
                                        summaryEn = "The Unmanifest Origin",
                                        detailsEn = """
                1. A mystical text describing the beginning of creation from the 'Avyakta' (Unmanifest).
                2. Vishnu is presented as the supreme person who wakes up from cosmic sleep.
                3. Describes the dialogue between Brahma and the Supreme Being about creation.
                4. Explains the process of manifestation of the elements from the primordial sound.
                5. Teaches that the visible world is a temporary reflection of the eternal Vishnu.
                6. Details the meditation on the formless (Nirguna) aspect of the Lord.
                7. Discusses how to transcend the qualities (Gunas) of nature to reach the origin.
                8. Realizing the Avyakta-Vishnu is the final stage of spiritual awakening.
            """.trimIndent(),
                                        detailsHi = """
                १. 'अव्यक्त' से सृष्टि के प्रारंभ का वर्णन करने वाला एक रहस्यमयी ग्रंथ।
                २. विष्णु को उस सर्वोच्च पुरुष के रूप में प्रस्तुत किया गया है जो ब्रह्मांडीय निद्रा से जागता है।
                ३. सृष्टि के बारे में ब्रह्मा और सर्वोच्च सत्ता के बीच संवाद का वर्णन।
                ४. आदि ध्वनि से तत्वों के प्रकट होने की प्रक्रिया को समझाता है।
                ५. सिखाता है कि दृश्य जगत शाश्वत विष्णु का एक अस्थायी प्रतिबिंब है।
                ६. भगवान के निराकार (निर्गुण) स्वरूप पर ध्यान लगाने का विवरण।
                ७. मूल तक पहुँचने के लिए प्रकृति के गुणों (गुणों) से परे जाने की चर्चा।
                ८. अव्यक्त-विष्णु का साक्षात्कार आध्यात्मिक जागृति का अंतिम चरण है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Tarasara Upanishad",
                                        titleHi = "तारसार उपनिषद",
                                        summaryEn = "The Saving Essence",
                                        detailsEn = """
                1. Focuses on the 'Taraka Mantra' (The crossing mantra) as the essence of all Vedas.
                2. Describes the eight-syllabled mantra of Narayana as the bridge to cross the world.
                3. Explains the significance of each letter in the mantra as representing the eight directions.
                4. Identifies the spiritual heart as the landing place for the soul's boat.
                5. Teaches that Lord Rama is the saving essence (Sara) who is none other than Narayana.
                6. Discusses the attainment of the 'Sayujya' (complete union) with the divine.
                7. Reciting this Upanishad removes the obstacles in the path of attaining the Lord's abode.
                8. It is the core teaching of the Vaishnava path to eternal peace.
            """.trimIndent(),
                                        detailsHi = """
                १. 'तारक मंत्र' (पार ले जाने वाला मंत्र) पर सभी वेदों के सार के रूप में केंद्रित है।
                २. नारायण के अष्टाक्षर मंत्र को संसार पार करने के लिए सेतु (पुल) बताता है।
                ३. मंत्र के प्रत्येक अक्षर के महत्व की आठ दिशाओं के रूप में व्याख्या करता है।
                ४. आध्यात्मिक हृदय को आत्मा की नाव के उतरने के स्थान (घाट) के रूप में पहचानता है।
                ५. सिखाता है कि भगवान राम ही वह तारक सार हैं जो स्वयं नारायण ही हैं।
                ६. ईश्वर के साथ 'सायुज्य' (पूर्ण मिलन) की प्राप्ति पर चर्चा करता है।
                ७. इस उपनिषद का पाठ करने से भगवद-धाम की प्राप्ति के मार्ग की बाधाएं दूर होती हैं।
                ८. यह शाश्वत शांति के लिए वैष्णव मार्ग की मुख्य शिक्षा है।
            """.trimIndent()
                                    )
                                )
                            ),
                            // 7. YOGA (PRACTICE)
                            ScriptureNode(
                                titleEn = "7. Yoga (Practice - 20)",
                                titleHi = "७. योग (साधना - २०)",
                                summaryEn = "Kundalini, Hatha Yoga & Breath Mastery",
                                detailsEn = "These 20 Upanishads constitute the 'Yoga' canon. They provide technical instructions on Asana, Pranayama, Mudra, and Bandha. They explain the esoteric anatomy of the body (Chakras and Nadis) and the process of raising the Kundalini energy to attain Samadhi.",
                                detailsHi = "ये २० उपनिषद 'योग' संप्रदाय के हैं। ये आसन, प्राणायाम, मुद्रा और बंध पर तकनीकी निर्देश प्रदान करते हैं। ये शरीर की सूक्ष्म संरचना (चक्र और नाड़ियाँ) और समाधि प्राप्त करने के लिए कुंडली शक्ति को जाग्रत करने की प्रक्रिया को समझाते हैं।",
                                children = listOf(
                                    ScriptureNode(
                                        titleEn = "Hamsa Upanishad",
                                        titleHi = "हंस उपनिषद",
                                        summaryEn = "The Breath of the Soul",
                                        detailsEn = """
                1. Focuses on the 'Hamsa' mantra, the natural sound of breathing (Ham-Sa).
                2. Describes the 'Ajapa Gayatri'—the prayer that happens automatically with every breath.
                3. Explains the 8-petalled lotus in the heart and the effects of the soul residing in each petal.
                4. Details the 10 types of internal 'Nada' (sounds) heard during deep meditation.
                5. The sound of the bell, drum, and flute eventually leads to the Unstruck Sound (Anahata).
                6. Describes the Hamsa as the swan of consciousness swimming in the lake of the mind.
                7. Teaches that realizing the Hamsa leads to the recognition of 'Soham' (I am That).
                8. It is the core text for understanding the relationship between Prana and Consciousness.
            """.trimIndent(),
                                        detailsHi = """
                १. 'हंस' मंत्र पर केंद्रित है, जो श्वास की प्राकृतिक ध्वनि (हं-स) है।
                २. 'अजपा गायत्री' का वर्णन करता है—वह प्रार्थना जो हर श्वास के साथ स्वतः होती है।
                ३. हृदय के ८-पंखुड़ियों वाले कमल और प्रत्येक पंखुड़ी में आत्मा के निवास के प्रभाव को समझाता है।
                ४. गहरे ध्यान के दौरान सुनाई देने वाले १० प्रकार के आंतरिक 'नाद' (ध्वनियों) का विवरण देता है।
                ५. घंटी, मृदंग और बांसुरी की ध्वनि अंततः अनाहत नाद की ओर ले जाती है।
                ६. हंस को चेतना के प्रतीक के रूप में वर्णित करता है जो मन के मानसरोवर में तैरता है।
                ७. सिखाता है कि हंस को जानने से 'सोऽहं' (वह मैं हूँ) का बोध होता है।
                ८. यह प्राण और चेतना के बीच के संबंध को समझने का मुख्य ग्रंथ है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Amritabindu Upanishad",
                                        titleHi = "अमृतबिन्दु उपनिषद",
                                        summaryEn = "The Drop of Immortality",
                                        detailsEn = """
                1. Famous for the declaration: 'The mind alone is the cause of bondage and liberation.'
                2. Categorizes the mind into two: Pure (desireless) and Impure (driven by desire).
                3. Teaches the technique of 'Manonmani'—the state where the mind dissolves into Brahman.
                4. Uses the analogy of the jar and space: when the jar breaks, space remains one.
                5. Explains that the practice of meditation on the formless is superior to formal rituals.
                6. Recommends the chanting of OM to reach the 'A-matra' (measureless) state.
                7. Emphasizes that once Truth is realized, scriptures are like husks to be discarded.
                8. Describes the nectar (Amrita) that flows when the mind is perfectly stilled.
            """.trimIndent(),
                                        detailsHi = """
                १. प्रसिद्ध घोषणा: 'मन ही मनुष्यों के बंधन और मोक्ष का एकमात्र कारण है।'
                २. मन को दो भागों में वर्गीकृत करता है: शुद्ध (कामना रहित) और अशुद्ध (कामना युक्त)।
                ३. 'मनोन्मनी' तकनीक सिखाता है—वह अवस्था जहाँ मन ब्रह्म में विलीन हो जाता है।
                ४. घड़े और आकाश का उदाहरण देता है: घड़ा टूटने पर भी आकाश एक ही रहता है।
                ५. सिखाता है कि निराकार का ध्यान औपचारिक कर्मकांडों से श्रेष्ठ है।
                ६. 'अमात्र' (मापन रहित) अवस्था तक पहुँचने के लिए ॐ के जप की सलाह देता है।
                ७. जोर देता है कि सत्य जान लेने के बाद शास्त्र भूसे की तरह त्यागने योग्य हैं।
                ८. उस अमृत का वर्णन करता है जो मन के पूर्ण स्थिर होने पर प्रवाहित होता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Amritanada Upanishad",
                                        titleHi = "अमृतनाद उपनिषद",
                                        summaryEn = "The Sound of Nectar",
                                        detailsEn = """
                1. Details the six-fold path of Yoga (Shadanga Yoga) which differs from Patanjali's eight-fold path.
                2. The six limbs are: Pratyahara, Dhyana, Pranayama, Dharana, Tarka, and Samadhi.
                3. Emphasizes 'Tarka' (Right Reasoning) as an essential limb for spiritual progress.
                4. Describes the chariot of OM: the letters A, U, M are the wheels, and Brahman is the driver.
                5. Provides specific duration and methods for the practice of breath control.
                6. Explains how to visualize the supreme light within the 'Suṣumṇā' nadi.
                7. Teaches the 'Bindu' meditation as the point of entry into the infinite.
                8. The goal is to reach the 'Nishkala' (partless) state beyond all sounds and forms.
            """.trimIndent(),
                                        detailsHi = """
                १. योग के छह अंगों (षडंग योग) का विवरण देता है जो पतंजलि के आठ अंगों से भिन्न हैं।
                २. छह अंग हैं: प्रत्याहार, ध्यान, प्राणायाम, धारणा, तर्क और समाधि।
                ३. आध्यात्मिक प्रगति के लिए 'तर्क' (सही विचार) को एक आवश्यक अंग बताता है।
                ४. ॐ के रथ का वर्णन: अ, उ, म पहिए हैं और ब्रह्म सारथी है।
                ५. श्वास नियंत्रण (प्राणायाम) के अभ्यास के लिए विशिष्ट समय और विधियां प्रदान करता है।
                ६. सुषुम्णा नाड़ी के भीतर परम ज्योति की कल्पना कैसे करें, यह समझाता है।
                ७. अनंत में प्रवेश के बिंदु के रूप में 'बिंदु' ध्यान की शिक्षा देता है।
                ८. लक्ष्य सभी ध्वनियों और रूपों से परे 'निष्कळ' (अविभाज्य) अवस्था तक पहुँचना है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Kshurika Upanishad",
                                        titleHi = "क्षुरिका उपनिषद",
                                        summaryEn = "The Razor's Edge",
                                        detailsEn = """
                1. 'Kshurika' means razor; the text acts as a sharp blade to cut through ignorance.
                2. Focuses on the use of Dharana (concentration) to sever the soul's ties to the body.
                3. Details the 72,000 nadis and identifies the critical junctions (Marmas) to be mastered.
                4. Describes the 'Yogic Fire' that is kindled in the navel to purify the nerves.
                5. Explains the process of withdrawing Prana from the toes to the head using the mind.
                6. The mind is compared to a sharpened knife that cuts the knots of worldly attachment.
                7. Discusses the silent repetition of the internal mantra as a tool for stabilization.
                8. A successful practitioner leaves the physical shell like a bird leaving a tree.
            """.trimIndent(),
                                        detailsHi = """
                १. 'क्षुरिका' का अर्थ है उस्तरा; यह ग्रंथ अज्ञान को काटने के लिए तेज धार की तरह कार्य करता है।
                २. शरीर के साथ आत्मा के बंधनों को काटने के लिए धारणा (एकाग्रता) पर केंद्रित है।
                ३. ७२,००० नाड़ियों का विवरण देता है और उन मुख्य संधियों (मर्म) को पहचानता है जिन्हें जीतना है।
                ४. नाभि में प्रज्वलित होने वाली 'योग-अग्नि' का वर्णन करता है जो नाड़ियों को शुद्ध करती है।
                ५. मन का उपयोग करके प्राण को पैर के अंगूठे से सिर तक खींचने की प्रक्रिया समझाता है।
                ६. मन की तुलना एक तेज चाकू से की गई है जो सांसारिक मोह की गांठों को काट देता है।
                ७. स्थिरता के लिए एक उपकरण के रूप में आंतरिक मंत्र के मौन जप की चर्चा करता है।
                ८. एक सफल साधक भौतिक शरीर को वैसे ही छोड़ देता है जैसे पक्षी वृक्ष को छोड़ता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Tejobindu Upanishad",
                                        titleHi = "तेजोबिन्दु उपनिषद",
                                        summaryEn = "The Point of Light",
                                        detailsEn = """
                1. Focuses on the 'Tejobindu'—the luminous point that represents the seed of the universe.
                2. Describes the 15 limbs of Yoga, expanding significantly on the traditional systems.
                3. Includes concepts like 'Mula Bandha' and 'Drithi' (steadfastness) as spiritual limbs.
                4. Advocates for the realization that 'I am Brahman' (Aham Brahmasmi) through constant reflection.
                5. Details the 'Akhandakara Vritti'—the continuous thought-wave of the infinite.
                6. Rejects the identification with the body, senses, and even the intellect as false.
                7. Describes the Supreme Void (Sunya) which is actually the fullness of Consciousness.
                8. Teaches that the vision of the Tejobindu leads to the end of the perception of duality.
            """.trimIndent(),
                                        detailsHi = """
                १. 'तेजोबिंदु' पर केंद्रित है—वह प्रकाशमान बिंदु जो ब्रह्मांड के बीज का प्रतिनिधित्व करता है।
                २. योग के १५ अंगों का वर्णन करता है, जो पारंपरिक प्रणालियों का विस्तार है।
                ३. 'मूल बंध' और 'धृति' (दृढ़ता) जैसे संकल्पों को आध्यात्मिक अंगों के रूप में शामिल करता है।
                ४. निरंतर चिंतन के माध्यम से 'अहं ब्रह्मास्मि' के साक्षात्कार की वकालत करता है।
                ५. 'अखंडाकार वृत्ति'—अनंत के निरंतर विचार-प्रवाह का विवरण देता है।
                ६. शरीर, इंद्रियों और यहाँ तक कि बुद्धि के साथ पहचान को मिथ्या मानकर खारिज करता है।
                ७. उस परम शून्य (शून्य) का वर्णन करता है जो वास्तव में चेतना की पूर्णता है।
                ८. सिखाता है कि तेजोबिंदु का दर्शन द्वैत के बोध को समाप्त कर देता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Nadabindu Upanishad",
                                        titleHi = "नादबिन्दु उपनिषद",
                                        summaryEn = "The Sound of the Bindu",
                                        detailsEn = """
                1. Explores the science of Sound (Nada Yoga) as the easiest path to Samadhi.
                2. Describes the syllable OM as a bird (Hamsa): A is the right wing, U the left, M the tail.
                3. Teaches the practice of closing the ears (Shanmukhi Mudra) to hear the internal sounds.
                4. Details the progression of sounds: Ocean -> Cloud -> Kettle-drum -> Flute -> Lute.
                5. The mind is compared to a bee that, once attracted to the honey of Nada, forgets the world.
                6. The internal sound acts as a snare that captures the deer of the mind.
                7. Focuses on the 'Anahata Nada' that vibrates in the Suṣumṇā channel.
                8. When the sound dissolves into the Silence (Brahman), the state of Laya is reached.
            """.trimIndent(),
                                        detailsHi = """
                १. समाधि के सबसे आसान मार्ग के रूप में ध्वनि विज्ञान (नाद योग) की खोज करता है।
                २. ॐ अक्षर को हंस पक्षी के रूप में वर्णित करता है: अ दायां पंख है, उ बायां, म पूंछ।
                ३. आंतरिक ध्वनियों को सुनने के लिए कान बंद करने (षण्मुखी मुद्रा) का अभ्यास सिखाता है।
                ४. ध्वनियों के क्रम का विवरण: समुद्र -> बादल -> भेरी -> बांसुरी -> वीणा।
                ५. मन की तुलना एक मधुमक्खी से की गई है, जो नाद के शहद की ओर आकर्षित होने पर संसार को भूल जाती है।
                ६. आंतरिक ध्वनि उस फंदे की तरह कार्य करती है जो मन रूपी हिरण को पकड़ लेता है।
                ७. सुषुम्णा नाड़ी में गूंजने वाले 'अनाहत नाद' पर ध्यान केंद्रित करता है।
                ८. जब ध्वनि मौन (ब्रह्म) में विलीन हो जाती है, तो लय की अवस्था प्राप्त होती है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Dhyanabindu Upanishad",
                                        titleHi = "ध्यानबिन्दु उपनिषद",
                                        summaryEn = "Meditation on the Point",
                                        detailsEn = """
                1. Emphasizes that even sins as large as mountains are destroyed by meditation.
                2. Focuses on the 'Bindu' (dot) above the OM, identifying it as the supreme goal.
                3. Describes the four stages of OM and their relation to the states of consciousness.
                4. Details the three Bandhas: Mula Bandha, Uddiyana Bandha, and Jalandhara Bandha.
                5. Explains that the Kundalini, like a serpent, guards the door to the supreme.
                6. Teaches the meditation on the self-luminous Atman residing in the heart.
                7. Links the practice of Yoga with the realization of the Vedic Mahavakyas.
                8. One who masters this meditation becomes a Jivanmukta (liberated while living).
            """.trimIndent(),
                                        detailsHi = """
                १. इस बात पर जोर देता है कि पहाड़ों के समान बड़े पाप भी ध्यान से नष्ट हो जाते हैं।
                २. ॐ के ऊपर स्थित 'बिंदु' पर ध्यान केंद्रित करता है, उसे सर्वोच्च लक्ष्य बताता है।
                ३. ॐ के चार चरणों और चेतना की अवस्थाओं से उनके संबंध का वर्णन करता है।
                ४. तीन बंधों का विवरण: मूल बंध, उड्डियान बंध और जालंधर बंध।
                ५. समझाता है कि कुंडली, एक सर्प की तरह, परम पद के द्वार की रक्षा करती है।
                ६. हृदय में निवास करने वाली स्व-प्रकाशित आत्मा के ध्यान की शिक्षा देता है।
                ७. योग के अभ्यास को वैदिक महावाक्यों के साक्षात्कार के साथ जोड़ता है।
                ८. जो इस ध्यान में निपुण हो जाता है, वह जीवनमुक्त बन जाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Brahmavidya Upanishad",
                                        titleHi = "ब्रह्मविद्या उपनिषद",
                                        summaryEn = "Knowledge of the Absolute",
                                        detailsEn = """
                1. Teaches the secret science of realizing Brahman through the practice of Yoga.
                2. Describes the three-fold structure of the OM mantra in relation to the body.
                3. Identifies the Gunas (Sattva, Rajas, Tamas) with different levels of the sound.
                4. Details the meditation on the 'Hridaya Akasha' (Space in the Heart).
                5. Explains how the breath (Prana) can be used as a vehicle for the mind.
                6. Discusses the purification of the mind as the essential prerequisite for Brahma-Vidya.
                7. Reveals that the seeker is none other than the Brahman they seek.
                8. Chanting this Upanishad removes the illusion of the material world.
            """.trimIndent(),
                                        detailsHi = """
                १. योग के अभ्यास के माध्यम से ब्रह्म को जानने के गुप्त विज्ञान की शिक्षा देता है।
                २. शरीर के संबंध में ॐ मंत्र की त्रिगुण संरचना का वर्णन करता है।
                ३. सत्व, रजस और तमस गुणों को ध्वनि के विभिन्न स्तरों के साथ जोड़ता है।
                ४. 'हृदय आकाश' (हृदय के भीतर का शून्य) पर ध्यान का विवरण देता है।
                ५. समझाता है कि श्वास (प्राण) को मन के वाहन के रूप में कैसे उपयोग किया जा सकता है।
                ६. ब्रह्म-विद्या के लिए अनिवार्य शर्त के रूप में मन की शुद्धि पर चर्चा करता है।
                ७. प्रकट करता है कि साधक वही ब्रह्म है जिसे वह खोज रहा है।
                ८. इस उपनिषद का पाठ भौतिक जगत के भ्रम को दूर कर देता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Yogatattva Upanishad",
                                        titleHi = "योगतत्व उपनिषद",
                                        summaryEn = "The Principles of Yoga",
                                        detailsEn = """
                1. A comprehensive text categorizing Yoga into four types: Mantra, Laya, Hatha, and Raja Yoga.
                2. Describes the 'Laya Yoga' as the dissolution of the mind into the object of meditation.
                3. Details the prerequisites for Yoga: food habits, moderate living, and discipline.
                4. Lists the obstacles (Vighnas) on the path, such as laziness, talkativeness, and over-eating.
                5. Explains the process of conquering the five elements (Pancha Bhoota) through meditation.
                6. Details the specific Siddhis (powers) attained at each level of mastery.
                7. Warns the practitioner not to be distracted by these powers but to aim for Moksha.
                8. Identifies the final state as 'Kaivalya'—the absolute independence of the Spirit.
            """.trimIndent(),
                                        detailsHi = """
                १. योग को चार प्रकारों में वर्गीकृत करने वाला ग्रंथ: मंत्र, लय, हठ और राजयोग।
                २. 'लय योग' का वर्णन मन के ध्यान की वस्तु में विलीन होने के रूप में करता है।
                ३. योग के लिए पूर्व-शर्तें: खान-पान की आदतें, संयमित जीवन और अनुशासन।
                ४. मार्ग की बाधाओं (विघ्न) को सूचीबद्ध करता है, जैसे आलस्य, बड़बोलापन और अधिक भोजन।
                ५. ध्यान के माध्यम से पांच तत्वों (पंचभूत) को जीतने की प्रक्रिया समझाता है।
                ६. निपुणता के प्रत्येक स्तर पर प्राप्त होने वाली विशिष्ट सिद्धियों का विवरण देता है।
                ७. साधक को चेतावनी देता है कि इन शक्तियों से विचलित न हों बल्कि मोक्ष का लक्ष्य रखें।
                ८. अंतिम अवस्था को 'कैवल्य' के रूप में पहचानता है—आत्मा की पूर्ण स्वतंत्रता।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Trishikhibrahmana Upanishad",
                                        titleHi = "त्रिशिखिब्राह्मण उपनिषद",
                                        summaryEn = "The Three Peaks of Wisdom",
                                        detailsEn = """
                1. A dialogue between a Brahmin with three tufts (Trishikha) and Lord Surya.
                2. Explains the entire manifestation of the universe as a vibration of Consciousness.
                3. Details the eight limbs of Yoga, aligning them with internal spiritual states.
                4. Describes the 10 main Nadis and the flow of the 10 types of Prana.
                5. Teaches that 'Yama' is not just social rules but detachment from the body.
                6. 'Niyama' is identified as the continuous attachment to the Supreme Truth.
                7. Discusses the importance of a stable posture (Asana) to stabilize the intellect.
                8. Concludes that the realization of Shiva is the peak of all Yogic practices.
            """.trimIndent(),
                                        detailsHi = """
                १. तीन शिखाओं वाले एक ब्राह्मण (त्रिशिख) और भगवान सूर्य के बीच का संवाद।
                २. ब्रह्मांड की संपूर्ण अभिव्यक्ति को चेतना के स्पंदन के रूप में समझाता है।
                ३. योग के आठ अंगों का विवरण देता है, उन्हें आंतरिक आध्यात्मिक अवस्थाओं से जोड़ता है।
                ४. १० मुख्य नाड़ियों और १० प्रकार के प्राणों के प्रवाह का वर्णन करता है।
                ५. सिखाता है कि 'यम' केवल सामाजिक नियम नहीं बल्कि शरीर से वैराग्य है।
                ६. 'नियम' की पहचान परम सत्य के साथ निरंतर जुड़े रहने के रूप में की गई है।
                ७. बुद्धि को स्थिर करने के लिए स्थिर मुद्रा (आसन) के महत्व पर चर्चा करता है।
                ८. निष्कर्ष निकालता है कि शिव का साक्षात्कार ही सभी योगिक अभ्यासों का शिखर है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Yogachudamani Upanishad",
                                        titleHi = "योगचूडामणि उपनिषद",
                                        summaryEn = "The Crown Jewel of Yoga",
                                        detailsEn = """
                1. Focuses on the esoteric 'Chudamani'—the crown jewel of wisdom attained via Kundalini Yoga.
                2. Describes the six Chakras in great detail: petals, colors, and presiding deities.
                3. Explains the power of the 'Pranava' (OM) as the thread that connects all energy centers.
                4. Details the awakening of the 'Kandal' (root) where the sleeping energy resides.
                5. Teaches the 'Khechari Mudra'—the technique of turning the tongue back to taste nectar.
                6. Describes the union of the 'Prana' and 'Apana' in the central Sushumna canal.
                7. Explains that the body is a microcosm containing the sun, moon, and stars.
                8. Realizing the inner light results in the destruction of the darkness of mortality.
            """.trimIndent(),
                                        detailsHi = """
                १. रहस्यमयी 'चूड़ामणि' पर केंद्रित है—कुंडलिनी योग द्वारा प्राप्त ज्ञान का शिरोमणि।
                २. छह चक्रों का विस्तार से वर्णन करता है: पंखुड़ियाँ, रंग और अधिष्ठाता देवता।
                ३. 'प्रणव' (ॐ) की शक्ति को उस सूत्र के रूप में समझाता है जो सभी ऊर्जा केंद्रों को जोड़ता है।
                ४. उस 'कंद' (मूल) के जाग्रत होने का विवरण देता है जहाँ सुप्त ऊर्जा निवास करती है।
                ५. 'खेचरी मुद्रा' सिखाता है—अमृत चखने के लिए जीभ को पीछे की ओर मोड़ने की तकनीक।
                ६. केंद्रीय सुषुम्णा नाड़ी में 'प्राण' और 'अपान' के मिलन का वर्णन करता है।
                ७. समझाता है कि शरीर एक सूक्ष्म जगत है जिसमें सूर्य, चंद्रमा और तारे समाहित हैं।
                ८. आंतरिक ज्योति का साक्षात्कार मृत्यु के अंधकार का विनाश कर देता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Mandalabrahmana Upanishad",
                                        titleHi = "मण्डलब्राह्मण उपनिषद",
                                        summaryEn = "The Science of Light",
                                        detailsEn = """
                1. A dialogue between Sage Yajnavalkya and Surya (the Sun God) on Raja Yoga.
                2. Details the 'Shambhavi Mudra'—meditating with eyes open but vision focused within.
                3. Describes the three types of 'Lakshya' (aims): internal, external, and middle.
                4. Explains the vision of the 'Five Suns' and the luminous sphere of Brahman.
                5. Discusses the 'Unmani' state where the mind becomes one with the sky of consciousness.
                6. Teaches how to overcome the five defects: lust, anger, breath, fear, and sleep.
                7. Describes the state of 'Amanaska'—the mind-less state where duality ends.
                8. The practitioner becomes like a lamp in a windless place, steady and radiant.
            """.trimIndent(),
                                        detailsHi = """
                १. राजयोग पर ऋषि याज्ञवल्क्य और सूर्य (सूर्य देव) के बीच का संवाद।
                २. 'शांभवी मुद्रा' का विवरण—आंखें खुली रखकर लेकिन दृष्टि भीतर केंद्रित करके ध्यान करना।
                ३. तीन प्रकार के 'लक्ष्य' का वर्णन करता है: आंतरिक, बाहरी और मध्य।
                ४. 'पांच सूर्यों' के दर्शन और ब्रह्म के प्रकाशमान मंडल की व्याख्या करता है।
                ५. 'उन्मनी' अवस्था की चर्चा करता है जहाँ मन चेतना के आकाश के साथ एक हो जाता है।
                ६. पांच दोषों: काम, क्रोध, श्वास, भय और निद्रा पर विजय पाने की विधि सिखाता है।
                ७. 'अमनस्क' अवस्था का वर्णन—वह मन-रहित अवस्था जहाँ द्वैत समाप्त हो जाता है।
                ८. साधक हवा रहित स्थान में रखे दीपक की तरह स्थिर और देदीप्यमान हो जाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Sandilya Upanishad",
                                        titleHi = "शाण्डिल्य उपनिषद",
                                        summaryEn = "The Path of Devotion & Yoga",
                                        detailsEn = """
                1. Taught by Sage Sandilya, focusing on the integration of ethics and breath.
                2. Details the 10 Yamas (restraints) and 10 Niyamas (observances) for a yogi.
                3. Explains the science of 'Nadi Shuddhi' (purification of the psychic channels).
                4. Provides specific instructions on the posture and timing for Pranayama.
                5. Describes the 'Kundalini-shakti' as the base of all mantras and sciences.
                6. Teaches the visualization of the 'Atma-linga' in the space of the heart.
                7. Discusses the three types of 'Pranayama': Recaka (exhale), Puraka (inhale), Kumbhaka (hold).
                8. Final realization is the identity of the soul with the blissful Brahman.
            """.trimIndent(),
                                        detailsHi = """
                १. ऋषि शाण्डिल्य द्वारा सिखाया गया, जो नैतिकता और श्वास के एकीकरण पर केंद्रित है।
                २. एक योगी के लिए १० यम (संयम) और १० नियम (अनुष्ठान) का विवरण देता है।
                ३. 'नाड़ी शुद्धि' (सूक्ष्म मार्गों की सफाई) के विज्ञान को समझाता है।
                ४. प्राणायाम के लिए मुद्रा और समय पर विशिष्ट निर्देश प्रदान करता है।
                ५. 'कुंडलिनी-शक्ति' को सभी मंत्रों और विज्ञानों के आधार के रूप में वर्णित करता है।
                ६. हृदय के आकाश में 'आत्म-लिंग' की कल्पना करने की शिक्षा देता है।
                ७. तीन प्रकार के 'प्राणायाम' की चर्चा: रेचक (छोड़ना), पूरक (भरना), कुंभक (रोकना)।
                ८. अंतिम साक्षात्कार जीवात्मा की आनंदमय ब्रह्म के साथ एकता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Yogashikha Upanishad",
                                        titleHi = "योगशिखा उपनिषद",
                                        summaryEn = "The Crest of Yoga",
                                        detailsEn = """
                1. A large and technical Upanishad explaining the structure of the subtle body.
                2. States that the body is the fruit of karma and can be transformed by Yoga.
                3. Describes the 'Mula-kanda' as a sprout from which all nadis emerge.
                4. Explains how the Kundalini travels through the six lotuses to reach the Sahasrara.
                5. Teaches the union of the 'Bindu' (male energy) and 'Rajas' (female energy) within.
                6. Mentions that knowledge alone without Yoga is dry and does not lead to liberation.
                7. Details the 'Mahamudra' and 'Mahabandha' for physical and mental health.
                8. Describes the fire of Yoga that burns away all disease and physical limitations.
            """.trimIndent(),
                                        detailsHi = """
                १. सूक्ष्म शरीर की संरचना की व्याख्या करने वाला एक विशाल और तकनीकी उपनिषद।
                २. बताता है कि शरीर कर्म का फल है और इसे योग द्वारा रूपांतरित किया जा सकता है।
                ३. 'मूल-कंद' का वर्णन एक अंकुर के रूप में करता है जिससे सभी नाड़ियाँ निकलती हैं।
                ४. समझाता है कि कुंडली सहस्रार तक पहुँचने के लिए छह कमलों के माध्यम से कैसे यात्रा करती है।
                ५. भीतर 'बिंदु' (पुरुष ऊर्जा) और 'रजस' (स्त्री ऊर्जा) के मिलन की शिक्षा देता है।
                ६. उल्लेख करता है कि योग के बिना केवल ज्ञान शुष्क है और मोक्ष की ओर नहीं ले जाता।
                ७. शारीरिक और मानसिक स्वास्थ्य के लिए 'महामुद्रा' और 'महाबंध' का विवरण देता है।
                ८. योग की उस अग्नि का वर्णन करता है जो सभी रोगों और शारीरिक सीमाओं को जला देती है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Pashupatabrahma Upanishad",
                                        titleHi = "पाशुपतब्रह्म उपनिषद",
                                        summaryEn = "The Yoga of Lord Shiva",
                                        detailsEn = """
                1. Combines Shaiva philosophy with the practice of Hatha and Raja Yoga.
                2. Describes the 'Pasupata' weapon as the power of consciousness that cuts duality.
                3. Teaches the meditation on the three horizontal lines of ash as the three states.
                4. Explains the internal Hamsa meditation as the way to realize Shiva.
                5. Details the 'Shanmukhi Mudra' and its relation to internal Nada.
                6. Discusses the light seen in the heart as the form of the supreme Pashupati.
                7. Emphasizes that the true 'Sacrifice' (Yajna) is the offering of the self to Shiva.
                8. One who attains this state becomes free from the bonds of 'Pasa' (animality).
            """.trimIndent(),
                                        detailsHi = """
                १. शैव दर्शन को हठ और राजयोग के अभ्यास के साथ जोड़ता है।
                २. 'पाशुपत' अस्त्र को चेतना की उस शक्ति के रूप में वर्णित करता है जो द्वैत को काटती है।
                ३. भस्म की तीन रेखाओं (त्रिपुंड) पर तीन अवस्थाओं के रूप में ध्यान करना सिखाता है।
                ४. शिव के साक्षात्कार के मार्ग के रूप में आंतरिक हंस ध्यान की व्याख्या करता है।
                ५. 'षण्मुखी मुद्रा' और आंतरिक नाद से इसके संबंध का विवरण देता है।
                ६. हृदय में दिखने वाले प्रकाश की चर्चा परम पशुपति के स्वरूप के रूप में करता है।
                ७. जोर देता है कि सच्चा 'यज्ञ' स्वयं को शिव को अर्पित करना है।
                ८. जो इस अवस्था को प्राप्त करता है, वह 'पाश' (पशुता) के बंधनों से मुक्त हो जाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Mahavakya Upanishad",
                                        titleHi = "महावाक्य उपनिषद",
                                        summaryEn = "The Great Declarations",
                                        detailsEn = """
                1. Focuses on the realization of the four Mahavakyas through Yogic experience.
                2. Explains that the objective world is just a vibration of the subjective Self.
                3. Teaches the meditation on 'Prajnanam Brahma' (Consciousness is Brahman).
                4. Details how to internalize the phrase 'Aham Brahmasmi' (I am Brahman).
                5. Uses the metaphor of the ocean and the wave to explain the relationship.
                6. Recommends the dissolution of the mind into the meaning of the words.
                7. Describes the state of 'Advaita' (non-duality) as the ultimate peace.
                8. Knowledge is described not as learning, but as becoming the truth.
            """.trimIndent(),
                                        detailsHi = """
                १. योगिक अनुभव के माध्यम से चार महावाक्यों के साक्षात्कार पर केंद्रित है।
                २. समझाता है कि बाहरी संसार केवल आंतरिक आत्मा का एक स्पंदन है।
                ३. 'प्रज्ञानं ब्रह्म' (शुद्ध चेतना ही ब्रह्म है) पर ध्यान की शिक्षा देता है।
                ४. 'अहं ब्रह्मास्मि' (मैं ही ब्रह्म हूँ) वाक्य को आत्मसात करने की विधि बताता है।
                ५. संबंध को समझाने के लिए समुद्र और लहर के रूपक का उपयोग करता है।
                ६. शब्दों के अर्थ में मन को विलीन करने की सलाह देता है।
                ७. 'अद्वैत' (भेद रहित) की अवस्था को परम शांति के रूप में वर्णित करता है।
                ८. ज्ञान को सीखने के रूप में नहीं, बल्कि स्वयं सत्य बन जाने के रूप में वर्णित किया गया है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Varaha Upanishad",
                                        titleHi = "वाराह उपनिषद",
                                        summaryEn = "96 Tattvas & Jivanmukti",
                                        detailsEn = """
                1. A dialogue where Lord Varaha (Vishnu) teaches Sage Ribhu the 96 principles of existence.
                2. Details the physical, subtle, and causal bodies in relation to these Tattvas.
                3. Describes the 'Jivanmukta' as one who is liberated while still inhabiting the body.
                4. Explains that for the wise, the body is like a shadow that does not affect them.
                5. Teaches the seven stages of wisdom (Sapta Bhumika) to reach the absolute.
                6. Details the 'Mahamantra' and its role in purifying the heart.
                7. Rejects all social markers like caste and age for the seeker of Truth.
                8. The final stage is becoming the silent witness, identical with the infinite.
            """.trimIndent(),
                                        detailsHi = """
                १. एक संवाद जहाँ भगवान वाराह (विष्णु) ऋषि रिभु को अस्तित्व के ९६ तत्वों की शिक्षा देते हैं।
                २. इन तत्वों के संबंध में स्थूल, सूक्ष्म और कारण शरीरों का विवरण देता है।
                ३. 'जीवनमुक्त' का वर्णन उस व्यक्ति के रूप में करता है जो शरीर में रहते हुए भी मुक्त है।
                ४. समझाता है कि ज्ञानी के लिए शरीर एक छाया की तरह है जो उन्हें प्रभावित नहीं करता।
                ५. परम पद तक पहुँचने के लिए ज्ञान की सात भूमिकाओं (सप्त भूमिका) की शिक्षा देता है।
                ६. 'महामंत्र' और हृदय को शुद्ध करने में इसकी भूमिका का विवरण देता है।
                ७. सत्य के साधक के लिए जाति और आयु जैसे सभी सामाजिक चिन्हों को खारिज करता है।
                ८. अंतिम चरण मौन साक्षी बनना है, जो अनंत के साथ एक है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Advayataraka Upanishad",
                                        titleHi = "अद्वयतारक उपनिषद",
                                        summaryEn = "The Non-Dual Savior",
                                        detailsEn = """
                1. Focuses on the 'Taraka Yoga' (the yoga that takes one across).
                2. Describes the Shambhavi Mudra as the key to seeing the internal light.
                3. Details the perception of the 'Bindu' and the 'Internal Sun' during meditation.
                4. Explains the two types of Taraka: with form and without form.
                5. Describes the 'Sushumna' as the highway to the supreme abode.
                6. Details the three types of 'Lakshya' (visions) heard and seen within the body.
                7. The goal is to see the 'Tejas' (light) that is beyond the five elements.
                8. Realizing this light leads to the immediate destruction of all past Karma.
            """.trimIndent(),
                                        detailsHi = """
                १. 'तारक योग' (वह योग जो पार ले जाता है) पर केंद्रित है।
                २. आंतरिक ज्योति को देखने के लिए शांभवी मुद्रा को मुख्य कुंजी बताता है।
                ३. ध्यान के दौरान 'बिंदु' और 'आंतरिक सूर्य' के बोध का विवरण देता है।
                ४. तारक के दो प्रकारों की व्याख्या करता है: सगुण और निर्गुण।
                ५. 'सुषुम्णा' को परम धाम तक जाने वाले राजमार्ग के रूप में वर्णित करता है।
                ६. शरीर के भीतर सुनी और देखी जाने वाली तीन प्रकार की 'लक्ष्य' (दृष्टि) का विवरण।
                ७. लक्ष्य उस 'तेज' (प्रकाश) को देखना है जो पांच तत्वों से परे है।
                ८. इस ज्योति को जानने से सभी संचित कर्मों का तत्काल विनाश हो जाता है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Darshana Upanishad",
                                        titleHi = "दर्शन उपनिषद",
                                        summaryEn = "The Vision of Yoga",
                                        detailsEn = """
                1. Details the traditional eight limbs of Yoga in a systematic way.
                2. Explains the Yamas and Niyamas as the foundation for physical health.
                3. Describes various Asanas (postures) like Swastikasana and Padmasana.
                4. Details the location and significance of the 72,000 Nadis and 10 Pranas.
                5. Explains the 'Pranayama' as the fire that purifies the nervous system.
                6. Describes 'Dharana' as the concentration of the mind on the different Tattvas.
                7. Teaches the meditation on Lord Vishnu as the heart-residing supreme.
                8. Concludes that 'Darshana' is the direct vision of the Self as Brahman.
            """.trimIndent(),
                                        detailsHi = """
                १. योग के पारंपरिक आठ अंगों का व्यवस्थित तरीके से विवरण देता है।
                २. यम और नियम को शारीरिक स्वास्थ्य की नींव के रूप में समझाता है।
                ३. स्वास्तिकासन और पद्मासन जैसे विभिन्न आसनों का वर्णन करता है।
                ४. ७२,००० नाड़ियों और १० प्राणों के स्थान और महत्व का विवरण देता है।
                ५. 'प्राणायाम' को उस अग्नि के रूप में समझाता है जो तंत्रिका तंत्र को शुद्ध करती है।
                ६. 'धारणा' को विभिन्न तत्वों पर मन की एकाग्रता के रूप में वर्णित करता है।
                ७. हृदय में निवास करने वाले सर्वोच्च विष्णु पर ध्यान की शिक्षा देता है।
                ८. निष्कर्ष निकालता है कि 'दर्शन' आत्मा का ब्रह्म के रूप में प्रत्यक्ष साक्षात्कार है।
            """.trimIndent()
                                    ),
                                    ScriptureNode(
                                        titleEn = "Yogakundali Upanishad",
                                        titleHi = "योगकुण्डलि उपनिषद",
                                        summaryEn = "The Power of Kundalini",
                                        detailsEn = """
                1. Focuses entirely on the awakening and movement of the Kundalini energy.
                2. Lists two causes for the movement of the mind: Prana and Vasanas (desires).
                3. Explains how to master the breath to still the mind effectively.
                4. Details the 'Kumbhaka' (breath holding) techniques and the use of Bandhas.
                5. Describes the process of piercing the three 'Granthis' (knots) of the heart.
                6. Explains the 'Khechari Vidya' for attaining control over time and death.
                7. Details the union of the Kundalini with the Supreme Shiva in the Sahasrara.
                8. Realizing this union results in the attainment of eternal bliss and Siddhis.
            """.trimIndent(),
                                        detailsHi = """
                १. पूरी तरह से कुंडली शक्ति के जागरण और उसकी गति पर केंद्रित है।
                २. मन की गति के दो कारण बताता है: प्राण और वासनाएं (इच्छाएं)।
                ३. मन को प्रभावी ढंग से स्थिर करने के लिए श्वास पर नियंत्रण कैसे पाएं, यह समझाता है।
                ४. 'कुंभक' (श्वास रोकना) तकनीकों और बंधों के उपयोग का विवरण देता है।
                ५. हृदय की तीन 'ग्रंथियों' (गांठों) को भेदने की प्रक्रिया का वर्णन करता है।
                ६. काल और मृत्यु पर नियंत्रण पाने के लिए 'खेचरी विद्या' की व्याख्या करता है।
                ७. सहस्रार में परम शिव के साथ कुंडली के मिलन का विवरण देता है।
                ८. इस मिलन का साक्षात्कार शाश्वत आनंद और सिद्धियों की प्राप्ति कराता है।
            """.trimIndent()
                                    )
                                )
                            )
                        )
                    )
                )
            ),

            // ==================================================================================
            // SECTION II: SMRITI (REMEMBERED TEXTS)
            // ==================================================================================
            ScriptureNode(
                titleEn = "II. SMRITI (Remembered)",
                titleHi = "२. स्मृति (स्मरण)",
                summaryEn = "Epics, Puranas, Law & Vedangas",
                detailsEn = "Smriti texts are composed by sages and are adaptable to time and place. They explain the Vedic truths through stories, laws, and auxiliary sciences.",
                detailsHi = "स्मृति ग्रंथ ऋषियों द्वारा रचित हैं और समय व स्थान के अनुसार अनुकूलनीय हैं। ये कहानियों और नियमों के माध्यम से वैदिक सत्य समझाते हैं।",
                children = listOf(
                    // --- A. ITIHASA (EPICS) ---
                    ScriptureNode(
                        titleEn = "A. Itihasa (Epics)",
                        titleHi = "क. इतिहास (महाकाव्य)",
                        summaryEn = "Chronicles of Divine Incarnations",
                        children = listOf(
                            ScriptureNode(
                                titleEn = "1. Ramayana",
                                titleHi = "१. रामायण",
                                summaryEn = "The Journey of the Ideal Man",
                                detailsEn = """
                1. Composed by Adi Kavi Valmiki, containing 24,000 verses organized into seven books (Kandas).
                2. Every 1,000th verse starts with a letter from the 24-syllable Gayatri Mantra.
                3. Depicts the life of Lord Rama, the 'Maryada Purushottam' (The Supreme Man of Honor).
                4. Narrates the divine journey from the birth in Ayodhya to the victory in Lanka.
                5. Illustrates the perfect execution of Dharma in various roles: son, brother, husband, and king.
                6. Sita Devi exemplifies the highest standard of purity, sacrifice, and feminine strength.
                7. Hanuman's character represents the pinnacle of selfless service and unshakable devotion.
                8. The Sundara Kanda is considered the heart of the epic, symbolizing hope and spiritual victory.
                9. Explores the battle against Ravana as the destruction of ego and the triumph of righteousness.
                10. It serves as a foundational text for ethical living and the establishment of 'Ram-Rajya'.
            """.trimIndent(),
                                detailsHi = """
                १. आदि कवि वाल्मीकि द्वारा रचित, जिसमें सात कांडों में व्यवस्थित २४,००० श्लोक शामिल हैं।
                २. इसके प्रत्येक १०००वें श्लोक का पहला अक्षर २४ अक्षरों वाले गायत्री मंत्र से प्रेरित है।
                ३. यह भगवान राम के जीवन का वर्णन करता है, जिन्हें 'मर्यादा पुरुषोत्तम' के रूप में पूजा जाता है।
                ४. अयोध्या में जन्म से लेकर लंका में विजय तक की दिव्य यात्रा का सजीव चित्रण करता है।
                ५. विभिन्न भूमिकाओं में धर्म के आदर्श पालन को दर्शाता है: पुत्र, भाई, पति और एक राजा।
                ६. माता सीता पवित्रता, त्याग और स्त्री शक्ति के उच्चतम आदर्श का उदाहरण प्रस्तुत करती हैं।
                ७. हनुमान जी का चरित्र निस्वार्थ सेवा और अटूट भक्ति के चरमोत्कर्ष का प्रतिनिधित्व करता है।
                ८. सुंदरकांड को महाकाव्य का हृदय माना जाता है, जो आशा और आध्यात्मिक विजय का प्रतीक है।
                ९. रावण के विरुद्ध युद्ध को अहंकार के विनाश और धर्म की स्थापना के रूप में समझाया गया है।
                १०. यह नैतिक जीवन और 'राम-राज्य' की स्थापना के लिए एक आधारभूत मार्गदर्शक ग्रंथ है।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "2. Mahabharata",
                                titleHi = "२. महाभारत",
                                summaryEn = "The Encyclopedia of Life and Dharma",
                                detailsEn = """
                1. Authored by Sage Vyasa, it is the world's longest epic with over 100,000 verses in 18 Parvas.
                2. It chronicles the dynastic struggle between the Pandavas (Dharma) and Kauravas (Adharma).
                3. Known as the 'Fifth Veda' (Panchama Veda) as it makes Vedic truths accessible to all.
                4. Contains the 'Bhagavad Gita' in the Bhishma Parva, the ultimate guide to self-realization.
                5. Features Lord Krishna as the divine diplomat, guide, and the Supreme Personality of Godhead.
                6. Explores complex moral dilemmas where characters must choose between duty and personal gain.
                7. Includes the 'Yaksha Prashna' and 'Shanti Parva', containing profound wisdom on ethics and law.
                8. Details the Kurukshetra War, a cosmic reset marking the transition from Dvapara to Kali Yuga.
                9. It covers the four goals of human life: Dharma (Ethics), Artha (Wealth), Kama (Desire), and Moksha (Liberation).
                10. It is famously said: 'What is found here may be found elsewhere, but what is not here is nowhere.'
            """.trimIndent(),
                                detailsHi = """
                १. महर्षि व्यास द्वारा रचित, १८ पर्वों में १ लाख से अधिक श्लोकों के साथ यह विश्व का सबसे बड़ा महाकाव्य है।
                २. यह पांडवों (धर्म) और कौरवों (अधर्म) के बीच वंशावली और सत्ता के संघर्ष का वृत्तांत है।
                ३. इसे 'पंचम वेद' कहा जाता है क्योंकि यह वैदिक सत्यों को कहानियों के माध्यम से जन-जन तक पहुँचाता है।
                ४. इसमें भीष्म पर्व के भीतर 'श्रीमद्भगवद्गीता' है, जो आत्म-साक्षात्कार का सर्वोपरि मार्गदर्शक है।
                ५. भगवान कृष्ण को दिव्य कूटनीतिज्ञ, मार्गदर्शक और परम पुरुषोत्तम के रूप में प्रस्तुत करता है।
                ६. यह जटिल नैतिक दुविधाओं का वर्णन करता है जहाँ पात्रों को कर्तव्य और स्वार्थ के बीच चुनना पड़ता है।
                ७. इसमें 'यक्ष प्रश्न' और 'शांति पर्व' जैसे खंड हैं, जिनमें नीति और धर्म पर अगाध ज्ञान है।
                ८. कुरुक्षेत्र युद्ध का विवरण देता है, जो द्वापर से कलियुग में संक्रमण का एक ब्रह्मांडीय संकेत था।
                ९. यह मानव जीवन के चार लक्ष्यों: धर्म, अर्थ, काम और मोक्ष की विस्तृत व्याख्या करता है।
                १०. इसके बारे में प्रसिद्ध है: 'जो यहाँ है वह अन्यत्र मिल सकता है, जो यहाँ नहीं वह कहीं नहीं है।'
            """.trimIndent()
                            )
                        )
                    ),

                    // --- B. MAHAPURANAS (THE 18 GREAT PURANAS) ---
                    ScriptureNode(
                        titleEn = "B. Mahapuranas (18)",
                        titleHi = "ख. महापुराण (१८)",
                        summaryEn = "Ancient Chronicles of the Divine",
                        detailsEn = "The Mahapuranas are 18 massive texts traditionally attributed to Sage Vyasa. They are classified into three groups: Sattva (Vishnu-centric), Rajas (Brahma-centric), and Tamas (Shiva-centric), serving as the pillars of popular Sanatan Dharma.",
                        detailsHi = "महापुराण १८ विशाल ग्रंथ हैं जो पारंपरिक रूप से महर्षि व्यास द्वारा रचित माने जाते हैं। इन्हें तीन समूहों में वर्गीकृत किया गया है: सात्विक (विष्णु-केंद्रित), राजसिक (ब्रह्मा-केंद्रित) और तामसिक (शिव-केंद्रित), जो सनातन धर्म के स्तंभ हैं।",
                        children = listOf(
                            // 1. VISHNU PURANA
                            ScriptureNode(
                                titleEn = "1. Vishnu Purana",
                                titleHi = "१. विष्णु पुराण",
                                summaryEn = "The Gem of Puranas",
                                detailsEn = """
                1. Presented as a dialogue between Sage Parashara and his disciple Maitreya.
                2. Consists of 23,000 verses and is highly regarded for its systematic structure.
                3. Explains the 'Pancha-Lakshana' (five characteristics) of a Purana perfectly.
                4. Details the creation of the universe and the various time cycles (Manvantaras).
                5. Contains the famous story of Bhakta Prahlada and the Narasimha avatar.
                6. Describes the lineage of legendary kings from the Solar and Lunar dynasties.
                7. Provides a detailed biography of Lord Krishna’s childhood and his departure.
                8. Includes geographical descriptions of the world and the seven cosmic islands.
                9. Explains the duties of the four Varnas and the four Ashramas (stages of life).
                10. It is considered a foundational text for Vaishnavism and Vedic cosmology.
            """.trimIndent(),
                                detailsHi = """
                १. यह महर्षि पराशर और उनके शिष्य मैत्रेय के बीच एक संवाद के रूप में प्रस्तुत है।
                २. इसमें २३,००० श्लोक हैं और अपनी व्यवस्थित संरचना के लिए इसका बहुत सम्मान है।
                ३. यह पुराण के 'पंच-लक्षण' (पांच विशेषताओं) को पूरी तरह से स्पष्ट करता है।
                ४. ब्रह्मांड की रचना और विभिन्न काल चक्रों (मन्वंतरों) की विस्तृत व्याख्या करता है।
                ५. इसमें भक्त प्रह्लाद और भगवान नरसिंह अवतार की प्रसिद्ध कथा शामिल है।
                ६. सूर्य और चंद्र राजवंशों के प्रसिद्ध राजाओं की वंशावली का विवरण देता है।
                ७. भगवान कृष्ण के बचपन और उनके स्वधाम गमन का विस्तृत वर्णन प्रदान करता है।
                ८. विश्व के भौगोलिक वर्णन और सात ब्रह्मांडीय द्वीपों (सप्त द्वीप) का उल्लेख है।
                ९. चार वर्णों और जीवन के चार आश्रमों के कर्तव्यों की व्याख्या करता है।
                १०. इसे वैष्णववाद और वैदिक ब्रह्मांड विज्ञान के लिए एक आधारभूत ग्रंथ माना जाता है।
            """.trimIndent()
                            ),

                            // 2. BHAGAVATA PURANA
                            ScriptureNode(
                                titleEn = "2. Bhagavata Purana",
                                titleHi = "२. भागवत पुराण",
                                summaryEn = "The Ecstasy of Devotion",
                                detailsEn = """
                1. Narrated by Sage Shukadeva to King Parikshit as he awaited his death.
                2. Known as 'Srimad Bhagavatam', it consists of 18,000 verses in 12 Cantos (Skandas).
                3. Focuses primarily on 'Para Bhakti'—supreme devotion to Lord Vishnu/Krishna.
                4. Details the 24 avatars of Vishnu, including lesser-known ones like Rishabha and Kapila.
                5. The 10th Canto is entirely dedicated to the life and pastimes of Lord Krishna.
                6. Introduces the concept of 'Navadha Bhakti' (nine forms of devotional service).
                7. Contains profound philosophical debates, including the Uddhava Gita.
                8. Explains the four Yugas and the symptoms of the current Kali Yuga.
                9. Describes the spiritual process of surrendering the ego to the Divine.
                10. It is the most popular and influential Purana in the world today.
            """.trimIndent(),
                                detailsHi = """
                १. ऋषि शुकदेव द्वारा राजा परीक्षित को सुनाया गया जब वे अपनी मृत्यु की प्रतीक्षा कर रहे थे।
                २. इसे 'श्रीमद्भागवतम्' के नाम से जाना जाता है, जिसमें १२ स्कंधों में १८,००० श्लोक हैं।
                ३. यह मुख्य रूप से 'परा भक्ति'—भगवान विष्णु/कृष्ण के प्रति सर्वोच्च भक्ति पर केंद्रित है।
                ४. विष्णु के २४ अवतारों का विवरण देता है, जिनमें ऋषभदेव और कपिल जैसे अवतार भी शामिल हैं।
                ५. इसका १०वाँ स्कंध पूरी तरह से भगवान कृष्ण के जीवन और उनकी लीलाओं को समर्पित है।
                ६. 'नवधा भक्ति' (भक्ति सेवा के नौ रूपों) की अवधारणा प्रस्तुत करता है।
                ७. इसमें उद्धव गीता सहित अत्यंत गहरे दार्शनिक संवाद और तर्क शामिल हैं।
                ८. चार युगों और वर्तमान कलियुग के लक्षणों की विस्तार से व्याख्या करता है।
                ९. ईश्वर के प्रति अहंकार के पूर्ण समर्पण की आध्यात्मिक प्रक्रिया का वर्णन करता है।
                १०. यह आज के समय में दुनिया का सबसे लोकप्रिय और प्रभावशाली पुराण माना जाता है।
            """.trimIndent()
                            ),

                            // 3. NARADA PURANA
                            ScriptureNode(
                                titleEn = "3. Narada Purana",
                                titleHi = "३. नारद पुराण",
                                summaryEn = "The Compendium of Dharma",
                                detailsEn = """
                1. Attributed to the celestial sage Narada, emphasizing the glory of devotion.
                2. Contains 25,000 verses divided into two parts (Purva and Uttara Bhaga).
                3. Acts as a summary or encyclopedia for all the other 18 Mahapuranas.
                4. Focuses heavily on Vratas (vows), Tirthas (pilgrimage), and ritual worship.
                5. Describes the significance of various holy places like Kashi and Mathura.
                6. Contains chapters on grammar, prosody, and the calculation of stars (astronomy).
                7. Explains the laws of Karma and the consequences of good and bad deeds.
                8. Includes the famous 'Narada Bhakti Sutra' principles of divine love.
                9. Details the procedure for formal deity installation and temple rituals.
                10. It is a bridge connecting the complexity of Vedas with simple devotional practice.
            """.trimIndent(),
                                detailsHi = """
                १. देवर्षि नारद को समर्पित, जो भक्ति की महिमा पर विशेष जोर देता है।
                २. इसमें २५,००० श्लोक हैं जो दो भागों (पूर्व और उत्तर भाग) में विभाजित हैं।
                ३. यह अन्य सभी १८ महापुराणों के सार या विश्वकोश के रूप में कार्य करता है।
                ४. व्रतों, तीर्थयात्राओं और कर्मकांडीय पूजा विधियों पर भारी ध्यान केंद्रित करता है।
                ५. काशी और मथुरा जैसे विभिन्न पवित्र स्थानों के आध्यात्मिक महत्व का वर्णन करता है।
                ६. इसमें व्याकरण, छंदशास्त्र और नक्षत्रों की गणना (खगोल विज्ञान) पर अध्याय हैं।
                ७. कर्म के नियमों और अच्छे-बुरे कार्यों के परिणामों की विस्तृत व्याख्या करता है।
                ८. इसमें ईश्वरीय प्रेम के सिद्धांतों वाले प्रसिद्ध 'नारद भक्ति सूत्र' का सार शामिल है।
                ९. औपचारिक मूर्ति स्थापना और मंदिर के अनुष्ठानों की प्रक्रिया का विवरण देता है।
                १०. यह वेदों की जटिलता को सरल भक्ति साधना से जोड़ने वाला एक सेतु है।
            """.trimIndent()
                            ),

                            // 4. GARUDA PURANA
                            ScriptureNode(
                                titleEn = "4. Garuda Purana",
                                titleHi = "४. गरुड़ पुराण",
                                summaryEn = "Life After Death",
                                detailsEn = """
                1. A dialogue between Lord Vishnu and Garuda, the king of birds.
                2. Famous for the 'Preta Kalpa', which describes the journey of the soul after death.
                3. Details the anatomy of the human body and the process of dying.
                4. Describes the path to Yamapuri and the various hells (Narakas) for sinners.
                5. Provides instructions on funeral rites (Antyesti) and the importance of Shraddha.
                6. Contains chapters on gemology, astrology, and the properties of medicinal herbs.
                7. Explains the significance of charity and the types of gifts to be given to monks.
                8. Details the Yoga practices for attaining liberation from the cycle of rebirth.
                9. Describes the thousand names of Vishnu (Vishnu Sahasranama) and their power.
                10. Traditionally recited during the mourning period to grant peace to the departed soul.
            """.trimIndent(),
                                detailsHi = """
                १. भगवान विष्णु और पक्षियों के राजा गरुड़ के बीच का एक संवाद।
                २. 'प्रेत कल्प' के लिए प्रसिद्ध, जो मृत्यु के बाद आत्मा की यात्रा का वर्णन करता है।
                ३. मानव शरीर की संरचना और मृत्यु की प्रक्रिया का विस्तार से विवरण देता है।
                ४. यमपुरी के मार्ग और पापियों के लिए विभिन्न नरकों का सजीव चित्रण करता है।
                ५. अंत्येष्टि संस्कारों और श्राद्ध के महत्व पर विस्तृत निर्देश प्रदान करता है।
                ६. इसमें रत्न विज्ञान, ज्योतिष और औषधीय जड़ी-बूटियों के गुणों पर अध्याय हैं।
                ७. दान के महत्व और संन्यासियों को दिए जाने वाले उपहारों के प्रकारों की व्याख्या करता है।
                ८. पुनर्जन्म के चक्र से मुक्ति पाने के लिए योग अभ्यासों का विवरण देता है।
                ९. विष्णु के एक हजार नामों (विष्णु सहस्रनाम) और उनकी शक्ति का वर्णन करता है।
                १०. पारंपरिक रूप से शोक की अवधि के दौरान मृत आत्मा की शांति के लिए इसका पाठ किया जाता है।
            """.trimIndent()
                            ),

                            // 5. PADMA PURANA
                            ScriptureNode(
                                titleEn = "5. Padma Purana",
                                titleHi = "५. पद्म पुराण",
                                summaryEn = "The Lotus of Creation",
                                detailsEn = """
                1. One of the largest Puranas, consisting of 55,000 verses in five major Khandas.
                2. Its name comes from the 'Padma' (Lotus) in which Brahma was born.
                3. Focuses on the glory of Pushkar and the sacred rivers of India.
                4. Contains the 'Srimad Bhagavad Gita Mahatmya' (The glory of the Gita).
                5. Details the stories of Lord Rama in the 'Patala Khanda' in great depth.
                6. Describes the geography of Earth, the underworlds, and the heavens.
                7. Includes the famous story of Shakuntala and the lineage of King Bharata.
                8. Categorizes everything into Sattva, Rajas, and Tamas qualities.
                9. Provides detailed rules for the worship of Shiva and Vishnu together.
                10. Known for its emphasis on pilgrimage and the purification of the mind.
            """.trimIndent(),
                                detailsHi = """
                १. सबसे बड़े पुराणों में से एक, जिसमें पांच खंडों में ५५,००० श्लोक शामिल हैं।
                २. इसका नाम उस 'पद्म' (कमल) से आया है जिसमें ब्रह्मा जी का जन्म हुआ था।
                ३. पुष्कर और भारत की पवित्र नदियों की महिमा पर विशेष ध्यान केंद्रित करता है।
                ४. इसमें 'श्रीमद्भगवद्गीता महात्म्य' (गीता की महिमा का वर्णन) शामिल है।
                ५. 'पाताल खंड' में भगवान राम की कथाओं का अत्यंत गहराई से वर्णन करता है।
                ६. पृथ्वी के भूगोल, पाताल लोकों और स्वर्ग लोकों का विवरण प्रदान करता है।
                ७. इसमें शकुंतला की प्रसिद्ध कथा और राजा भरत के वंश का वर्णन है।
                ८. सभी वस्तुओं और देवताओं को सत्व, रजस और तमस गुणों में वर्गीकृत करता है।
                ९. शिव और विष्णु की संयुक्त रूप से पूजा करने के विस्तृत नियम प्रदान करता है।
                १०. यह तीर्थयात्रा और मन की शुद्धि पर अपने जोर के लिए जाना जाता है।
            """.trimIndent()
                            ),

                            // 6. VARAHA PURANA
                            ScriptureNode(
                                titleEn = "6. Varaha Purana",
                                titleHi = "६. वाराह पुराण",
                                summaryEn = "The Boar Avatar's Wisdom",
                                detailsEn = """
                1. Narrated by Lord Vishnu in his Varaha (Boar) incarnation to Bhoomi Devi (Earth).
                2. Primarily describes the recovery of Earth from the bottom of the cosmic ocean.
                3. Details the various Vratas and holy baths (Snana) dedicated to the Lord.
                4. Contains many legends regarding the origin of holy shrines and temples.
                5. Explains the complex rituals and prayers for the purification of the soul.
                6. Discusses the geographical locations of sacred pilgrimage sites across India.
                7. Emphasizes the equality and shared glory of the various forms of Vishnu.
                8. Provides ethical guidelines for rulers and common people to maintain Dharma.
                9. Describes the manifestation of various goddesses as powers of Vishnu.
                10. Focuses on the protection of nature and the sacredness of the planet Earth.
            """.trimIndent(),
                                detailsHi = """
                १. भगवान विष्णु द्वारा अपने वाराह अवतार में भू-देवी (पृथ्वी) को सुनाया गया।
                २. मुख्य रूप से ब्रह्मांडीय सागर के तल से पृथ्वी के उद्धार का वर्णन करता है।
                ३. भगवान को समर्पित विभिन्न व्रतों और पवित्र स्नान (स्नान) का विवरण देता है।
                ४. पवित्र तीर्थों और मंदिरों की उत्पत्ति के संबंध में कई कथाएं शामिल हैं।
                ५. आत्मा की शुद्धि के लिए जटिल अनुष्ठानों और प्रार्थनाओं की व्याख्या करता है।
                ६. पूरे भारत में स्थित पवित्र तीर्थ स्थलों की भौगोलिक स्थितियों पर चर्चा करता है।
                ७. विष्णु के विभिन्न रूपों की समानता और उनकी साझा महिमा पर जोर देता है।
                ८. धर्म की रक्षा के लिए शासकों और आम लोगों के लिए नैतिक दिशा-निर्देश देता है।
                ९. विष्णु की शक्तियों के रूप में विभिन्न देवियों के प्रकट होने का वर्णन है।
                १०. यह प्रकृति के संरक्षण और पृथ्वी ग्रह की पवित्रता पर केंद्रित है।
            """.trimIndent()
                            ),

                            // 7. BRAHMA PURANA
                            ScriptureNode(
                                titleEn = "7. Brahma Purana",
                                titleHi = "७. ब्रह्म पुराण",
                                summaryEn = "The First Chronicle",
                                detailsEn = """
                1. Also known as the 'Adi Purana' as it is traditionally listed first.
                2. Narrated by Brahma to the sages on the banks of the Gautami river.
                3. Focuses extensively on the creation (Srishti) and expansion of the world.
                4. Devotes many chapters to the glory of the Sun God and the Konark temple.
                5. Details the geography of Orissa (Utkala) and the greatness of Lord Jagannath.
                6. Contains the stories of Lord Rama and Krishna as universal legends.
                7. Describes the duties of women, the virtues of a wife, and household ethics.
                8. Explains the process of Pralaya (Cosmic Dissolution) in great detail.
                9. Describes the different types of hell and the path to heaven.
                10. It is a comprehensive text covering cosmology, mythology, and law.
            """.trimIndent(),
                                detailsHi = """
                १. इसे 'आदि पुराण' के रूप में भी जाना जाता है क्योंकि यह सूची में प्रथम है।
                २. गौतमी नदी के तट पर ब्रह्मा जी द्वारा ऋषियों को सुनाया गया था।
                ३. मुख्य रूप से सृष्टि की रचना (सृष्टि) और संसार के विस्तार पर केंद्रित है।
                ४. सूर्य देव की महिमा और कोणार्क मंदिर के महत्व को कई अध्याय समर्पित हैं।
                ५. ओड़िशा (उत्कल) के भूगोल और भगवान जगन्नाथ की महानता का विवरण देता है।
                ६. भगवान राम और कृष्ण की कथाओं को वैश्विक किंवदंतियों के रूप में शामिल करता है।
                ७. महिलाओं के कर्तव्यों, पत्नी के गुणों और पारिवारिक नैतिकता का वर्णन करता है।
                ८. प्रलय (ब्रह्मांडीय विनाश) की प्रक्रिया की विस्तार से व्याख्या करता है।
                ९. विभिन्न प्रकार के नरकों और स्वर्ग के मार्ग का सजीव वर्णन करता है।
                १०. यह ब्रह्मांड विज्ञान, पौराणिक कथाओं और नीतिशास्त्र का एक व्यापक ग्रंथ है।
            """.trimIndent()
                            ),

                            // 8. BRAHMANDA PURANA
                            ScriptureNode(
                                titleEn = "8. Brahmanda Purana",
                                titleHi = "८. ब्रह्मांड पुराण",
                                summaryEn = "The Cosmic Egg",
                                detailsEn = """
                1. One of the oldest Puranas, focused on the 'Brahmanda' (the Cosmic Egg).
                2. Narrated by Sage Lomaharshana to the sages in the Naimisha forest.
                3. Contains the highly popular 'Lalita Sahasranamam' (1000 names of the Mother).
                4. Includes the 'Adhyatma Ramayana', a spiritual version of Rama's story.
                5. Explains the division of the Vedas and the propagation of ancient knowledge.
                6. Describes the geography of the universe, including the seven heavens and hells.
                7. Details the lineage of the early Rishis and the ancient Solar kings.
                8. Discusses the history of various Yugas and the transition of cosmic ages.
                9. Includes the famous legend of Parashurama and his battle with the Kartavirya.
                10. It is scientifically significant for its descriptions of world geography.
            """.trimIndent(),
                                detailsHi = """
                १. सबसे पुराने पुराणों में से एक, जो 'ब्रह्मांड' (ब्रह्मांडीय अंडे) पर केंद्रित है।
                २. नैमिषारण्य वन में ऋषि लोमहर्षण द्वारा अन्य ऋषियों को सुनाया गया था।
                ३. इसमें अत्यंत लोकप्रिय 'ललिता सहस्रनाम' (माता के १००० नाम) शामिल हैं।
                ४. इसमें 'अध्यात्म रामायण' शामिल है, जो राम की कथा का आध्यात्मिक संस्करण है।
                ५. वेदों के विभाजन और प्राचीन ज्ञान के प्रचार-प्रसार की व्याख्या करता है।
                ६. सात स्वर्गों और नरकों सहित ब्रह्मांड के भूगोल का विस्तृत वर्णन करता है।
                ७. प्रारंभिक ऋषियों और प्राचीन सूर्यवंशी राजाओं की वंशावली का विवरण देता है।
                ८. विभिन्न युगों के इतिहास और ब्रह्मांडीय युगों के परिवर्तन पर चर्चा करता है।
                ९. इसमें परशुराम की प्रसिद्ध कथा और कार्तवीर्य के साथ उनके युद्ध का वर्णन है।
                १०. विश्व भूगोल के अपने सटीक वर्णनों के कारण यह वैज्ञानिक रूप से महत्वपूर्ण है।
            """.trimIndent()
                            ),

                            // 9. BRAHMAVAIVARTA PURANA
                            ScriptureNode(
                                titleEn = "9. Brahmavaivarta Purana",
                                titleHi = "९. ब्रह्मवैवर्त पुराण",
                                summaryEn = "The Evolution of Brahman",
                                detailsEn = """
                1. Focuses on the 'Goloka'—the supreme abode of Lord Krishna.
                2. Divided into four parts: Brahma, Prakriti, Ganesha, and Krishna Khandas.
                3. Identifies Krishna as the absolute reality and Radha as his eternal energy.
                4. Describes the creation of the universe through the transformation of Brahman.
                5. Explains the birth of Lord Ganesha and why he has an elephant head.
                6. Details the nature of the five major goddesses: Radha, Durga, Lakshmi, Saraswati, Savitri.
                7. Contains elaborate descriptions of the romantic and divine pastimes in Vraja.
                8. Discuses the concept of Maya and how it deludes the living entities.
                9. Provides many medicinal remedies and rules for a healthy lifestyle.
                10. It is a key text for the Nimbarka and Gaudiya Vaishnava traditions.
            """.trimIndent(),
                                detailsHi = """
                १. भगवान कृष्ण के सर्वोच्च निवास स्थान 'गोलोक' पर केंद्रित है।
                २. चार खंडों में विभाजित है: ब्रह्म, प्रकृति, गणेश और कृष्ण खंड।
                ३. कृष्ण को पूर्ण सत्य और राधा को उनकी शाश्वत शक्ति के रूप में पहचानता है।
                ४. ब्रह्म के रूपांतरण के माध्यम से ब्रह्मांड की रचना का वर्णन करता है।
                ५. भगवान गणेश के जन्म और उनके हाथी के सिर होने के रहस्य की व्याख्या करता है।
                ६. पांच प्रमुख देवियों: राधा, दुर्गा, लक्ष्मी, सरस्वती, सावित्री के स्वरूप का विवरण है।
                ७. ब्रज में होने वाली मधुर और दिव्य लीलाओं का विस्तृत वर्णन शामिल है।
                ८. माया की अवधारणा और यह जीवों को कैसे भ्रमित करती है, इस पर चर्चा करता है।
                ९. स्वस्थ जीवनशैली के लिए कई औषधीय उपचार और नियम प्रदान करता है।
                १०. यह निम्बार्क और गौड़ीय वैष्णव परंपराओं के लिए एक अत्यंत महत्वपूर्ण ग्रंथ है।
            """.trimIndent()
                            ),

                            // 10. MARKANDEYA PURANA
                            ScriptureNode(
                                titleEn = "10. Markandeya Purana",
                                titleHi = "१०. मार्कंडेय पुराण",
                                summaryEn = "The Triumph of the Mother",
                                detailsEn = """
                1. Named after Sage Markandeya, who attained immortality through Shiva's grace.
                2. Starts with Jaimini asking four questions to the wise birds about life.
                3. Contains the world-renowned 'Devi Mahatmya' or 'Durga Saptashati'.
                4. Describes the battle between Goddess Durga and the demon Mahishasura.
                5. Explains the cyclic destruction of the world and the role of the Goddess.
                6. Details the various Manvantaras and the origins of human society.
                7. Discusses the importance of truth, non-violence, and moral conduct.
                8. Describes the birth of the Sun God and the power of solar radiation.
                9. Explains the relationship between the soul, the mind, and the physical body.
                10. It is the primary scripture for the worship of Shakti (The Divine Mother).
            """.trimIndent(),
                                detailsHi = """
                १. ऋषि मार्कंडेय के नाम पर, जिन्होंने शिव की कृपा से अमरत्व प्राप्त किया था।
                २. जैमिनी द्वारा ज्ञानी पक्षियों से जीवन के बारे में चार प्रश्न पूछने से प्रारंभ होता है।
                ३. इसमें विश्व प्रसिद्ध 'देवी माहात्म्य' या 'दुर्गा सप्तशती' शामिल है।
                ४. देवी दुर्गा और महिषासुर राक्षस के बीच हुए युद्ध का सजीव वर्णन करता है।
                ५. संसार के चक्रीय विनाश और उसमें देवी की भूमिका की व्याख्या करता है।
                ६. विभिन्न मन्वंतरों और मानव समाज की उत्पत्ति का विवरण प्रदान करता है।
                ७. सत्य, अहिंसा और नैतिक आचरण के महत्व पर गहराई से चर्चा करता है।
                ८. सूर्य देव के जन्म और सौर विकिरण की शक्ति का वैज्ञानिक वर्णन करता है।
                ९. आत्मा, मन और भौतिक शरीर के बीच के जटिल संबंधों को समझाता है।
                १०. यह शक्ति (दिव्य माँ) की उपासना के लिए सबसे प्रमुख और पवित्र ग्रंथ है।
            """.trimIndent()
                            ),

                            // 11. BHAVISHYA PURANA
                            ScriptureNode(
                                titleEn = "11. Bhavishya Purana",
                                titleHi = "११. भविष्य पुराण",
                                summaryEn = "Prophecies of the Future",
                                detailsEn = """
                1. Focuses on 'Bhavishya' (The Future) as predicted by Brahma to the sages.
                2. Contains remarkably detailed prophecies about world history and rulers.
                3. Describes the arrival of various foreign religions and historical figures.
                4. Details the worship of the Sun (Surya) and the building of solar temples.
                5. Explains the characteristics of the Kali Yuga and the degradation of morality.
                6. Includes rules for architecture (Vastu) and the planting of sacred groves.
                7. Contains rituals for seeking protection from various planetary afflictions.
                8. Describes the significance of festivals and the merit of giving alms.
                9. Discusses the arrival of the Kalki avatar at the end of the current age.
                10. It is often cited in discussions regarding the accuracy of ancient prophecies.
            """.trimIndent(),
                                detailsHi = """
                १. ब्रह्मा जी द्वारा ऋषियों को बताई गई 'भविष्य' की घटनाओं पर केंद्रित है।
                २. इसमें विश्व इतिहास और शासकों के बारे में आश्चर्यजनक भविष्यवाणियां हैं।
                ३. विभिन्न विदेशी धर्मों और ऐतिहासिक हस्तियों के आगमन का वर्णन करता है।
                ४. सूर्य की उपासना और सूर्य मंदिरों के निर्माण के नियमों का विवरण देता है।
                ५. कलियुग के लक्षणों और नैतिकता के पतन की विस्तार से व्याख्या करता है।
                ६. इसमें वास्तुकला (वास्तु) और पवित्र उद्यानों को लगाने के नियम शामिल हैं।
                ७. विभिन्न ग्रहों के दोषों से सुरक्षा पाने के अनुष्ठानों का वर्णन है।
                ८. त्योहारों के महत्व और दान देने से मिलने वाले पुण्य की चर्चा करता है।
                ९. वर्तमान युग के अंत में कल्कि अवतार के आगमन का विवरण देता है।
                १०. प्राचीन भविष्यवाणियों की सटीकता की चर्चाओं में इसे अक्सर उद्धृत किया जाता है।
            """.trimIndent()
                            ),

                            // 12. VAMANA PURANA
                            ScriptureNode(
                                titleEn = "12. Vamana Purana",
                                titleHi = "१२. वामन पुराण",
                                summaryEn = "The Dwarf Avatar's Kingdom",
                                detailsEn = """
                1. Named after the Vamana (Dwarf) incarnation of Lord Vishnu.
                2. Focuses primarily on the story of King Bali and the three steps of Vamana.
                3. Uniquely establishes the non-difference between Shiva and Vishnu.
                4. Describes the history of Kurukshetra and its sacredness as a land of Dharma.
                5. Details the legends of the various holy rivers, especially the Ganges.
                6. Describes the marriage of Parvati and Shiva and the birth of Kartikeya.
                7. Explains the process of attaining liberation through simple devotion.
                8. Includes chapters on the importance of fasting and observing Vratas.
                9. Describes the battle between the gods and the demons for cosmic control.
                10. It is revered for its peaceful and unifying theological perspective.
            """.trimIndent(),
                                detailsHi = """
                १. भगवान विष्णु के वामन (बौने) अवतार के नाम पर इसका नाम रखा गया है।
                २. मुख्य रूप से राजा बलि की कथा और वामन के तीन पगों के रहस्य पर केंद्रित है।
                ३. शिव और विष्णु के बीच अभेद (कोई अंतर नहीं) को विशिष्ट रूप से स्थापित करता है।
                ४. कुरुक्षेत्र के इतिहास और धर्म की भूमि के रूप में इसकी पवित्रता का वर्णन है।
                ५. विभिन्न पवित्र नदियों, विशेष रूप से गंगा की उत्पत्ति की कथाएं देता है।
                ६. माता पार्वती और शिव के विवाह तथा कार्तिकेय के जन्म का वर्णन करता है।
                ७. सरल भक्ति के माध्यम से मोक्ष प्राप्त करने की प्रक्रिया को समझाता है।
                ८. उपवास के महत्व और विभिन्न व्रतों के पालन पर विशेष अध्याय शामिल हैं।
                ९. ब्रह्मांडीय नियंत्रण के लिए देवताओं और असुरों के बीच युद्ध का वर्णन है।
                १०. यह अपने शांतिपूर्ण और एकीकृत धार्मिक दृष्टिकोण के लिए पूजनीय है।
            """.trimIndent()
                            ),

                            // 13. SHIVA PURANA
                            ScriptureNode(
                                titleEn = "13. Shiva Purana",
                                titleHi = "१३. शिव पुराण",
                                summaryEn = "The Glory of the Great God",
                                detailsEn = """
                1. Dedicated entirely to the legends and philosophy of Lord Shiva.
                2. Explains the significance of the Shivalingam as the symbol of Brahman.
                3. Describes the twelve Jyotirlingas and the merit of visiting them.
                4. Narrates the stories of Shiva's marriage to Sati and later Parvati.
                5. Details the birth of Lord Ganesha and Kartikeya (Skanda).
                6. Explains the power of the Panchakshari Mantra: 'Namah Shivaya'.
                7. Discusses the esoteric meaning of Rudraksha, Bhasma, and the Bel leaf.
                8. Describes Shiva's Tandava dance as the rhythm of cosmic creation/dissolution.
                9. Teaches the path of asceticism and meditation to attain union with Shiva.
                10. It is the primary authority for Shaivite theology and practices.
            """.trimIndent(),
                                detailsHi = """
                १. पूरी तरह से भगवान शिव की कथाओं और उनके दर्शन को समर्पित है।
                २. ब्रह्म के प्रतीक के रूप में शिवलिंग के आध्यात्मिक महत्व की व्याख्या करता है।
                ३. बारह ज्योतिर्लिंगों और उनके दर्शन से मिलने वाले पुण्य का वर्णन करता है।
                ४. शिव के सती और बाद में पार्वती के साथ विवाह की कथाओं का वर्णन है।
                ५. भगवान गणेश और कार्तिकेय (स्कंद) के जन्म का विस्तृत विवरण देता है।
                ६. पंचाक्षरी मंत्र: 'नमः शिवाय' की अद्भुत शक्ति और प्रभाव को समझाता है।
                ७. रुद्राक्ष, भस्म और बेलपत्र के गूढ़ आध्यात्मिक अर्थों पर चर्चा करता है।
                ८. शिव के तांडव नृत्य को ब्रह्मांडीय सृजन और विनाश की लय के रूप में बताता है।
                ९. शिव के साथ एकाकार होने के लिए वैराग्य और ध्यान के मार्ग की शिक्षा देता है।
                १०. यह शैव धर्मशास्त्र और साधना पद्धतियों के लिए सर्वोच्च ग्रंथ माना जाता है।
            """.trimIndent()
                            ),

                            // 14. LINGA PURANA
                            ScriptureNode(
                                titleEn = "14. Linga Purana",
                                titleHi = "१४. लिंग पुराण",
                                summaryEn = "The Pillar of Fire",
                                detailsEn = """
                1. Focuses on the manifestation of Shiva as the 'Linga' (Pillar of Fire).
                2. Describes the origin of the universe from the formless Absolute.
                3. Details the 28 incarnations of Lord Shiva, including Lakulisha.
                4. Explains the method of Yoga and the control of the mind through breath.
                5. Discusses the five faces of Shiva and their relationship with the elements.
                6. Includes the 'Lingaashtakam' and other powerful hymns to Mahadeva.
                7. Explains the rules for daily worship (Puja) and meditation in the heart.
                8. Describes the process of initiation (Diksha) into the Shaiva fold.
                9. Details the geometry of the various types of Shivalingas.
                10. Emphasizes that Shiva is the soul of all beings and the only Savior.
            """.trimIndent(),
                                detailsHi = """
                १. 'लिंग' (अग्नि स्तंभ) के रूप में शिव के प्रकट होने पर केंद्रित है।
                २. निराकार परब्रह्म से ब्रह्मांड की उत्पत्ति का विस्तृत वर्णन करता है।
                ३. भगवान शिव के २८ अवतारों का विवरण देता है, जिसमें लकुलीश भी शामिल हैं।
                ४. योग की पद्धति और श्वास के माध्यम से मन के नियंत्रण की व्याख्या करता है।
                ५. शिव के पांच मुखों और तत्वों के साथ उनके संबंध पर चर्चा करता है।
                ६. इसमें 'लिंगाष्टकम' और महादेव की अन्य शक्तिशाली स्तुतियाँ शामिल हैं।
                ७. दैनिक पूजा (पूजा) और हृदय में ध्यान लगाने के नियमों की व्याख्या करता है।
                ८. शैव मत में दीक्षा (दीक्षा) लेने की पवित्र प्रक्रिया का वर्णन करता है।
                ९. विभिन्न प्रकार के शिवलिंगों की वास्तुकला और ज्यामिति का विवरण देता है।
                १०. जोर देता है कि शिव ही सभी प्राणियों की आत्मा और एकमात्र उद्धारक हैं।
            """.trimIndent()
                            ),

                            // 15. SKANDA PURANA
                            ScriptureNode(
                                titleEn = "15. Skanda Purana",
                                titleHi = "१५. स्कंद पुराण",
                                summaryEn = "The Largest Encyclopedia",
                                detailsEn = """
                1. The largest of all Puranas, containing 81,000 verses in seven parts.
                2. Named after Skanda (Kartikeya), the commander of the divine army.
                3. Acts as a comprehensive guide to all pilgrimage sites (Tirthas) in India.
                4. Contains the famous 'Satyanarayan Vrata' story and rituals.
                5. Includes the 'Kashi Khanda', which details the glory of the city of Varanasi.
                6. Describes the legends of Lord Shiva’s victory over various demons.
                7. Details the origin of the 12 Jyotirlingas and the 18 Maha Shakti Peethas.
                8. Contains geographical details of mountains, forests, and oceans.
                9. Explains the importance of ethical conduct and the preservation of culture.
                10. It is a vital source for understanding ancient Indian history and geography.
            """.trimIndent(),
                                detailsHi = """
                १. सभी पुराणों में सबसे बड़ा, जिसमें सात खंडों में ८१,००० श्लोक शामिल हैं।
                २. इसका नाम स्कंद (कार्तिकेय) के नाम पर है, जो देवताओं के सेनापति हैं।
                ३. यह भारत के सभी तीर्थ स्थलों (तीर्थों) के लिए एक व्यापक मार्गदर्शिका है।
                ४. इसमें प्रसिद्ध 'सत्यनारायण व्रत' की कथा और उसके अनुष्ठान शामिल हैं।
                ५. इसमें 'काशी खंड' है, जो वाराणसी नगरी की महिमा का विस्तार से वर्णन करता है।
                ६. विभिन्न राक्षसों पर भगवान शिव की विजय की गाथाओं का वर्णन करता है।
                ७. १२ ज्योतिर्लिंगों और १८ महाशक्ति पीठों की उत्पत्ति का विवरण देता है।
                ८. इसमें पर्वतों, वनों और समुद्रों के भौगोलिक विवरण विस्तार से दिए गए हैं।
                ९. नैतिक आचरण के महत्व और संस्कृति के संरक्षण की व्याख्या करता है।
                १०. यह प्राचीन भारतीय इतिहास और भूगोल को समझने का एक महत्वपूर्ण स्रोत है।
            """.trimIndent()
                            ),

                            // 16. AGNI PURANA
                            ScriptureNode(
                                titleEn = "16. Agni Purana",
                                titleHi = "१६. अग्नि पुराण",
                                summaryEn = "The Encyclopedic Light",
                                detailsEn = """
                1. Narrated by Agni (The Fire God) to Sage Vasishtha.
                2. Truly encyclopedic, covering subjects like medicine, archery, and law.
                3. Contains the 'Dhanurveda' (the science of warfare and weapons).
                4. Details the rules of Sanskrit grammar, prosody, and lexicography.
                5. Explains the principles of Ayurveda and the treatment of various diseases.
                6. Includes chapters on architecture (Vastu-shastra) and temple construction.
                7. Describes the science of politics, governance, and judicial systems.
                8. Contains procedures for the worship of all major deities (Ganesha, Devi, etc.).
                9. Explains the zodiac signs, planetary movements, and astrology.
                10. It is considered an essential reference for ancient Indian secular sciences.
            """.trimIndent(),
                                detailsHi = """
                १. अग्नि देव द्वारा महर्षि वशिष्ठ को सुनाया गया एक अद्भुत ग्रंथ।
                २. वास्तव में विश्वकोश जैसा, जिसमें चिकित्सा, धनुर्विद्या और कानून जैसे विषय हैं।
                ३. इसमें 'धनुर्वेद' (युद्ध कला और शस्त्रों का विज्ञान) शामिल है।
                ४. संस्कृत व्याकरण, छंदशास्त्र और शब्दकोश निर्माण के नियमों का विवरण देता है।
                ५. आयुर्वेद के सिद्धांतों और विभिन्न रोगों के उपचार की व्याख्या करता है।
                ६. इसमें वास्तुकला (वास्तु-शास्त्र) और मंदिर निर्माण पर विशेष अध्याय हैं।
                ७. राजनीति विज्ञान, शासन व्यवस्था और न्यायिक प्रणालियों का वर्णन करता है।
                ८. सभी प्रमुख देवताओं (गणेश, देवी आदि) की पूजा की विधियाँ इसमें हैं।
                ९. राशियों, ग्रहों की गति और ज्योतिष शास्त्र की विस्तार से व्याख्या करता है।
                १०. इसे प्राचीन भारतीय लौकिक विज्ञानों के लिए एक अनिवार्य संदर्भ माना जाता है।
            """.trimIndent()
                            ),

                            // 17. MATSYA PURANA
                            ScriptureNode(
                                titleEn = "17. Matsya Purana",
                                titleHi = "१७. मत्स्य पुराण",
                                summaryEn = "The First Avatar's Tale",
                                detailsEn = """
                1. Narrated by Lord Vishnu in his Matsya (Fish) incarnation to King Manu.
                2. Describes the Great Deluge (Pralaya) and the survival of Manu's boat.
                3. Contains detailed instructions on Vastu Shastra (architecture) and painting.
                4. Details the genealogy of various dynasties, including the Puranic kings.
                5. Explains the iconography of deities and the rules for making idols.
                6. Discusses the significance of various festivals and lunar days (Tithis).
                7. Describes the geography of India and the distribution of various tribes.
                8. Includes chapters on the duties of a king and the administration of justice.
                9. Describes the significance of the Solar and Lunar eclipses.
                10. It is a key source for understanding the ancient history of human civilization.
            """.trimIndent(),
                                detailsHi = """
                १. भगवान विष्णु द्वारा अपने मत्स्य (मछली) अवतार में राजा मनु को सुनाया गया।
                २. महाप्रलय और मनु की नाव के बचने की रोमांचक कथा का वर्णन करता है।
                ३. वास्तु शास्त्र (भवन निर्माण) और चित्रकला पर विस्तृत निर्देश प्रदान करता है।
                ४. पौराणिक राजाओं सहित विभिन्न राजवंशों की वंशावली का विवरण देता है।
                ५. देवताओं की मूर्तिकला और मूर्तियों को बनाने के नियमों की व्याख्या करता है।
                ६. विभिन्न त्योहारों और तिथियों के धार्मिक महत्व पर चर्चा करता है।
                ७. भारत के भूगोल और विभिन्न जनजातियों के वितरण का सजीव वर्णन करता है।
                ८. राजा के कर्तव्यों और न्याय के प्रशासन पर विशेष अध्याय शामिल हैं।
                ९. सूर्य और चंद्र ग्रहण के वैज्ञानिक और आध्यात्मिक महत्व की व्याख्या करता है।
                १०. यह मानव सभ्यता के प्राचीन इतिहास को समझने का एक महत्वपूर्ण स्रोत है।
            """.trimIndent()
                            ),

                            // 18. KURMA PURANA
                            ScriptureNode(
                                titleEn = "18. Kurma Purana",
                                titleHi = "१८. कूर्म पुराण",
                                summaryEn = "The Tortoise Avatar's Dialogue",
                                detailsEn = """
                1. Narrated by Lord Vishnu in his Kuruma (Tortoise) incarnation during Churning of Ocean.
                2. Contains the 'Ishvara Gita', a dialogue between Shiva and the Sages.
                3. Focuses on the synthesis of Shiva and Vishnu as two aspects of One Truth.
                4. Details the geography of the Earth, the oceans, and the mountain ranges.
                5. Explains the process of Pralaya and the re-creation of the world.
                6. Describes the virtues of the Brahminical lifestyle and the duties of monks.
                7. Discusses the various forms of Shakti and her role in liberation.
                8. Contains detailed chapters on the importance of Yoga and meditation.
                9. Explains the significance of holy places like Prayag and Varanasi.
                10. It is valued for its philosophical depth and focus on spiritual practice.
            """.trimIndent(),
                                detailsHi = """
                १. समुद्र मंथन के दौरान भगवान विष्णु द्वारा कूर्म (कछुआ) अवतार में सुनाया गया।
                २. इसमें 'ईश्वर गीता' शामिल है, जो शिव और ऋषियों के बीच का संवाद है।
                ३. शिव और विष्णु को एक ही सत्य के दो पहलुओं के रूप में संश्लेषित करता है।
                ४. पृथ्वी के भूगोल, समुद्रों और पर्वत श्रृंखलाओं का विस्तृत विवरण देता है।
                ५. प्रलय की प्रक्रिया और संसार के पुनर्गठन की वैज्ञानिक व्याख्या करता है।
                ६. ब्राह्मणवादी जीवनशैली के गुणों और संन्यासियों के कर्तव्यों का वर्णन है।
                ७. शक्ति के विभिन्न रूपों और मुक्ति में उनकी भूमिका पर चर्चा करता है।
                ८. योग और ध्यान के महत्व पर विस्तृत और व्यावहारिक अध्याय शामिल हैं।
                ९. प्रयाग और वाराणसी जैसे पवित्र स्थानों के आध्यात्मिक महत्व को समझाता है।
                १०. यह अपनी दार्शनिक गहराई और आध्यात्मिक साधना पर ध्यान के लिए मूल्यवान है।
            """.trimIndent()
                            )
                        )
                    ),
                    // --- C. VEDANGA (LIMBS OF VEDA) ---
                    // --- C. VEDANGA (LIMBS OF VEDA) ---
                    ScriptureNode(
                        titleEn = "C. Vedanga (Limbs of Veda)",
                        titleHi = "ग. वेदांग (वेदों के अंग)",
                        summaryEn = "Six Auxiliary Sciences for Vedic Mastery",
                        detailsEn = "The Vedangas are six auxiliary disciplines traditionally associated with the study and understanding of the Vedas. They provide the necessary tools for the correct pronunciation, preservation, and practical application of the sacred hymns.",
                        detailsHi = "वेदांग छह सहायक विषय हैं जो पारंपरिक रूप से वेदों के अध्ययन और समझ से जुड़े हैं। वे पवित्र सूक्तों के सही उच्चारण, संरक्षण और व्यावहारिक अनुप्रयोग के लिए आवश्यक उपकरण प्रदान करते हैं।",
                        children = listOf(

                            ScriptureNode(
                                titleEn = "1. Shiksha (Phonetics)",
                                titleHi = "१. शिक्षा (ध्वनि विज्ञान)",
                                summaryEn = "The Science of Proper Articulation",
                                detailsEn = """
                1. Shiksha is the science of proper articulation and pronunciation of Vedic Sanskrit sounds.
                2. It is considered the 'Nose' of the Veda Purusha, vital for the spiritual breath of mantras.
                3. The 'Paniniya Shiksha' is the most authoritative text guiding this discipline.
                4. It focuses on six key factors: Varna (Letters), Svara (Accents), and Matra (Quantity/Duration).
                5. It also details Bala (Force of articulation), Sama (Evenness), and Santana (Continuity).
                6. Correct accentuation (Udatta, Anudatta, Svarita) is crucial as errors can alter the mantra's meaning.
                7. It describes the eight points of sound origin within the human body (Ashta Sthanani).
                8. Shiksha ensures that the Vedic oral tradition remains pure and unchanged over millennia.
                9. Chanting requires mastery of the vocal organs to produce the exact resonance for ritual success.
                10. It teaches students to avoid errors like dragging, muttering, or nasalizing sacred syllables.
            """.trimIndent(),
                                detailsHi = """
                १. शिक्षा वेदों के उच्चारण और वर्णों के सही स्वरूप को जानने का शुद्ध विज्ञान है।
                २. इसे वेद पुरुष की 'नासिका' माना गया है, जो मंत्रों के आध्यात्मिक प्राण के लिए अनिवार्य है।
                ३. 'पाणिनीय शिक्षा' इस विषय का सबसे प्रामाणिक और आधारभूत ग्रंथ माना जाता है।
                ४. यह मुख्य रूप से छह कारकों पर केंद्रित है: वर्ण, स्वर (उदात्त, अनुदात्त, स्वरित) और मात्रा।
                ५. इसमें बल (उच्चारण का प्रयास), साम (मधुरता) और संतान (निरंतरता) का विस्तृत वर्णन है।
                ६. वेदों में स्वर का अत्यंत महत्व है, क्योंकि गलत स्वर से मंत्र का अर्थ और फल बदल सकता है।
                ७. यह शरीर के भीतर ध्वनि के आठ उत्पत्ति स्थानों (अष्ट स्थानानि) का सूक्ष्म विवरण देता है।
                ८. शिक्षा यह सुनिश्चित करती है कि वैदिक मौखिक परंपरा हजारों वर्षों तक अपरिवर्तित और शुद्ध रहे।
                ९. मंत्र गान के लिए स्वर यंत्रों पर पूर्ण नियंत्रण आवश्यक है ताकि अनुष्ठान की सिद्धि हो सके।
                १०. यह विद्यार्थियों को अक्षरों को खींचने या बुदबुदाने जैसी सामान्य त्रुटियों से बचना सिखाती है।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "2. Chandas (Meter)",
                                titleHi = "२. छंद (पद्य रचना)",
                                summaryEn = "The Science of Poetic Meters",
                                detailsEn = """
                1. Chandas is the science of poetic meters and the structural rhythm of Vedic hymns.
                2. It is called the 'Feet' of the Veda Purusha, providing the foundation for Vedic movement.
                3. Pingala's 'Chanda-Sutra' is the most fundamental text defining the rules of prosody.
                4. It categorizes hymns based on the number of syllables (Aksharas) and feet (Padas).
                5. Major Vedic meters include Gayatri (24 syllables), Trishtubh (44), and Anushtubh (32).
                6. Chandas ensures the mathematical and structural integrity of the sacred Vedic texts.
                7. Every Vedic Sukta begins by identifying its specific Meter along with its Rishi and Deity.
                8. It helps the reciter maintain the correct tempo, melody, and emotional flow during a Yajna.
                9. The science of Chandas is the root from which all later Indian poetry and music emerged.
                10. It defines the specific cadence required for the Udgatri priests to sing the Samaveda.
            """.trimIndent(),
                                detailsHi = """
                १. छंद शास्त्र वेदों की पद्य रचना और उनके सूक्तों की संरचनात्मक लय का विज्ञान है।
                २. इसे वेद पुरुष के 'पाद' (पैर) कहा गया है, जो वेदों को गति और आधार प्रदान करते हैं।
                ३. पिंगल मुनि का 'छंद-सूत्र' इस विद्या का सबसे प्राचीन और प्रामाणिक ग्रंथ माना जाता है।
                ४. यह अक्षरों की संख्या और चरणों (पाद) के आधार पर मंत्रों का सटीक वर्गीकरण करता है।
                ५. प्रमुख वैदिक छंदों में गायत्री (२४ अक्षर), त्रिष्टुप (४४) और अनुष्टुप (३२) प्रसिद्ध हैं।
                ६. छंद शास्त्र वेदों की गणितीय शुद्धता और उनकी संरचनात्मक अखंडता को सुरक्षित रखता है।
                ७. प्रत्येक सूक्त के आरंभ में उसके छंद का उल्लेख करना अनिवार्य शास्त्रीय परंपरा है।
                ८. यह पाठ करने वाले को यज्ञ के दौरान सही गति, लय और भाव बनाए रखने में मदद करता है।
                ९. छंद शास्त्र ही वह मूल है जिससे बाद में संपूर्ण भारतीय काव्य कला का विकास हुआ।
                १०. सामवेद के मधुर गायन के लिए छंदों के नियमों का ज्ञान होना अत्यंत आवश्यक है।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "3. Vyakarana (Grammar)",
                                titleHi = "३. व्याकरण",
                                summaryEn = "The Science of Linguistic Analysis",
                                detailsEn = """
                1. Vyakarana is the science of grammar and deep linguistic analysis of the Sanskrit language.
                2. It is considered the 'Mouth' of the Veda Purusha, the primary organ of expression.
                3. Panini's 'Ashtadhyayi' is the world's most sophisticated and foundational text of grammar.
                4. It explains the formation of words (Pada) from verbal roots (Dhatu) and suffixes (Pratyaya).
                5. It covers the complex rules of Sandhi (joining of sounds) and Samasa (compound words).
                6. Vyakarana provides the precision required to interpret the Vedas without any ambiguity.
                7. Scholars like Katyayana and Patanjali expanded these rules through the 'Mahabhashya'.
                8. It treats language as a living organism with deep logical and mathematical structures.
                9. Knowledge of grammar is essential to understand subtle philosophical shifts in Vedic verses.
                10. It is often called the 'Supreme Science' among Vedangas due to its intellectual rigor.
            """.trimIndent(),
                                detailsHi = """
                १. व्याकरण संस्कृत भाषा के व्याकरण और भाषाई विश्लेषण का अत्यंत गहरा विज्ञान है।
                २. इसे वेद पुरुष का 'मुख' माना गया है, जो ज्ञान की अभिव्यक्ति का मुख्य माध्यम है।
                ३. महर्षि पाणिनी की 'अष्टाध्यायी' व्याकरण का विश्व का सबसे उन्नत और आधारभूत ग्रंथ है।
                ४. यह धातुओं (मूल) और प्रत्ययों के माध्यम से शब्दों के निर्माण की वैज्ञानिक प्रक्रिया समझाता है।
                ५. इसमें संधि के नियमों और समासों (यौगिक शब्दों) के निर्माण का विस्तृत वर्णन मिलता है।
                ६. व्याकरण वेदों की व्याख्या में किसी भी प्रकार के संदेह या अस्पष्टता को दूर करने की शक्ति देता है।
                ७. कात्यायन और पतंजलि जैसे महान विद्वानों ने 'महाभाष्य' के माध्यम से इसे और विस्तार दिया।
                ८. यह भाषा को एक तार्किक और गणितीय तंत्र के रूप में देखता है जो पूर्णतः व्यवस्थित है।
                ९. वैदिक ऋचाओं के सूक्ष्म दार्शनिक अर्थों को समझने के लिए व्याकरण का ज्ञान अनिवार्य है।
                १०. अपनी बौद्धिक श्रेष्ठता के कारण इसे वेदांगों में 'प्रधान विद्या' या श्रेष्ठ शास्त्र कहा जाता है।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "4. Nirukta (Etymology)",
                                titleHi = "४. निरुक्त (व्युत्पत्ति)",
                                summaryEn = "The Science of Word Meaning",
                                detailsEn = """
                1. Nirukta is the science of etymology, explaining the derivation and meaning of Vedic words.
                2. It is called the 'Ears' of the Veda Purusha, helping to hear the hidden meanings.
                3. Yaska's 'Nirukta' is the only surviving and most famous text in this specialized field.
                4. It serves as a precursor to modern linguistics, focusing on why a specific word is used.
                5. It provides definitions for obscure and difficult terms found in the 'Nighantu' (glossary).
                6. Nirukta argues that all nouns are derived from verbal roots, showing language's dynamic nature.
                7. It is essential for decoding the symbolic and allegorical language used in the Rigveda.
                8. It explains the nature of the deities and the logic behind their specific names.
                9. Yaska stated that without Nirukta, the mere mechanical chanting of Vedas is hollow.
                10. It provides the logical key to interpret poetic metaphors into profound philosophical truths.
            """.trimIndent(),
                                detailsHi = """
                १. निरुक्त व्युत्पत्ति का विज्ञान है, जो वैदिक शब्दों के मूल अर्थ और उनकी उत्पत्ति की व्याख्या करता है।
                २. इसे वेद पुरुष के 'श्रोत्र' (कान) कहा जाता है, जो शब्दों के छिपे हुए भावों को सुनने में मदद करते हैं।
                ३. महर्षि यास्क का 'निरुक्त' इस क्षेत्र का सबसे प्रसिद्ध, प्राचीन और एकमात्र उपलब्ध ग्रंथ है।
                ४. यह आधुनिक भाषा विज्ञान का अग्रदूत है, जो शब्दों के चयन के पीछे के 'क्यों' को समझाता है।
                ५. यह 'निघण्टु' (वैदिक शब्दकोश) में दिए गए अत्यंत कठिन शब्दों की तार्किक व्याख्या करता है।
                ६. निरुक्त के अनुसार सभी संज्ञाएं क्रियाओं (धातुओं) से बनी हैं, जो भाषा की जीवंतता का प्रमाण है।
                ७. यह ऋग्वेद में प्रयुक्त प्रतीकात्मक और आलंकारिक भाषा के रहस्यों को खोलने में मदद करता है।
                ८. इसमें देवताओं के वास्तविक स्वरूप और उनके विशिष्ट नामों के पीछे के कारणों पर चर्चा की गई है।
                ९. यास्क के अनुसार निरुक्त के बिना वेदों का केवल रटना वैसे ही है जैसे बिना प्रकाश के देखना।
                १०. यह काव्यात्मक रूपकों को गहरे दार्शनिक सत्यों में बदलने की तार्किक कुंजी प्रदान करता है।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "5. Jyotisha (Astronomy)",
                                titleHi = "५. ज्योतिष (खगोल विज्ञान)",
                                summaryEn = "The Science of Cosmic Timekeeping",
                                detailsEn = """
                1. Jyotisha is the science of astronomy used to determine auspicious moments for rituals.
                2. It is described as the 'Eyes' of the Veda Purusha, providing a vision of cosmic order.
                3. Lagadha's 'Vedanga Jyotisha' is the oldest text available for this mathematical discipline.
                4. It tracks the movements of the Sun, Moon, and planets against the 27 Nakshatras.
                5. It is used to calculate the Tithis (Lunar days) and Pakshas (Fortnights) for the calendar.
                6. Identifying Solstices (Ayanas) and Equinoxes is a key function of Vedic astronomy.
                7. It ensures that Yajnas are performed at the exact auspicious cosmic moment for maximum merit.
                8. It focuses on precise astronomical calculations rather than modern predictive astrology.
                9. It explains the deep relationship between the macrocosm (universe) and microcosm (rituals).
                10. Without Jyotisha, the Vedic system of seasonal rites and festivals would lose its timing.
            """.trimIndent(),
                                detailsHi = """
                १. ज्योतिष खगोल विज्ञान और काल-गणना का शास्त्र है, जो यज्ञों का सही समय तय करता है।
                २. इसे वेद पुरुष की 'चक्षु' (आंखें) कहा गया है, जो ब्रह्मांडीय विधान को देखने में समर्थ बनाती हैं।
                ३. लगध मुनि का 'वेदांग ज्योतिष' इस गणितीय विद्या का सबसे प्राचीन और उपलब्ध ग्रंथ है।
                ४. यह २७ नक्षत्रों के सापेक्ष सूर्य, चंद्रमा और ग्रहों की गति का सूक्ष्म अवलोकन करता है।
                ५. इसका उपयोग पंचांग की तिथियों, नक्षत्रों और पक्षों की सटीक गणना के लिए किया जाता है।
                ६. अयन (उत्तरायण-दक्षिणायन) और विषुव (संक्रांति) की पहचान करना ज्योतिष का मुख्य कार्य है।
                ७. यह सुनिश्चित करता है कि यज्ञ और अनुष्ठान ब्रह्मांड के सबसे शुभ मुहूर्त में ही संपन्न हों।
                ८. वैदिक ज्योतिष का मुख्य केंद्र खगोलीय गणित है, न कि केवल भविष्यवाणियां करना।
                ९. यह विशाल ब्रह्मांड (समष्टि) और व्यक्ति के अनुष्ठानों (व्यष्टि) के बीच के संबंध को स्पष्ट करता है।
                १०. ज्योतिष के बिना ऋतु-यज्ञों, उत्सवों और संस्कारों का वैदिक कैलेंडर पूरी तरह अस्त-व्यस्त हो जाएगा।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "6. Kalpa (Ritual Procedure)",
                                titleHi = "६. कल्प (अनुष्ठान विधि)",
                                summaryEn = "The Science of Ceremonial Application",
                                detailsEn = """
                1. Kalpa is the science of ritual procedures and the practical application of the Vedas.
                2. It is called the 'Arms' of the Veda Purusha, representing the divine power of action.
                3. It is divided into four types of Sutras: Shrauta, Grihya, Dharma, and Shulba.
                4. Shrauta Sutras deal with large public sacrifices and the complex layout of fire altars.
                5. Grihya Sutras detail domestic rituals and the 16 life-cycle sacraments (Samskaras).
                6. Dharma Sutras explain the ethical, social, and legal duties of an individual in society.
                7. Shulba Sutras contain ancient geometry used for the precise construction of Vedic altars.
                8. Kalpa provides the manual for converting theoretical Vedic knowledge into lived experience.
                9. It outlines the specific roles and gestures for the four types of Vedic priests.
                10. It serves as the bridge connecting high Vedic wisdom with daily human conduct and ethics.
            """.trimIndent(),
                                detailsHi = """
                १. कल्प अनुष्ठानों की सूक्ष्म प्रक्रियाओं और वेदों के व्यावहारिक विनियोग का महान विज्ञान है।
                २. इसे वेद पुरुष के 'हस्त' (हाथ) कहा गया है, जो धर्म सम्मत कर्म और क्रिया के प्रतीक हैं।
                ३. इसे चार मुख्य सूत्रों में बांटा गया है: श्रौत, गृह्य, धर्म और शुल्ब सूत्र।
                ४. श्रौत सूत्र बड़े सार्वजनिक यज्ञों और अग्नि-चयन की जटिल विधियों का विस्तार से वर्णन करते हैं।
                ५. गृह्य सूत्र घरेलू अनुष्ठानों और जन्म से मृत्यु तक के १६ संस्कारों का संपूर्ण विवरण देते हैं।
                ६. धर्म सूत्र समाज में व्यक्ति के नैतिक, सामाजिक और कानूनी कर्तव्यों (धर्म) की व्याख्या करते हैं।
                ७. शुल्ब सूत्र प्राचीन भारतीय ज्यामिति के ग्रंथ हैं, जिनका उपयोग यज्ञ-वेदियों के निर्माण में होता है।
                ८. कल्प शास्त्र वैदिक ज्ञान को वास्तविक जीवन के क्रियात्मक अनुभव में बदलने की मार्गदर्शिका है।
                ९. यह यज्ञ के दौरान चारों प्रकार के ऋत्विजों की विशिष्ट भूमिकाओं और मुद्राओं को रेखांकित करता है।
                १०. यह वह पवित्र सेतु है जो वेदों के गूढ़ ज्ञान को मनुष्य के दैनिक आचरण और नैतिकता से जोड़ता है।
            """.trimIndent()
                            )
                        )
                    ),

                    // --- D. UPAVEDA (APPLIED KNOWLEDGE) ---
                    ScriptureNode(
                        titleEn = "D. Upaveda (Applied Sciences)",
                        titleHi = "घ. उपवेद (अनुप्रयुक्त विज्ञान)",
                        summaryEn = "Practical Technical Knowledge & Secular Sciences",
                        detailsEn = "Upavedas are four applied sciences derived from or associated with the four main Vedas. They cover practical fields like medicine, military strategy, arts, and socio-economics, showing the holistic nature of Vedic wisdom.",
                        detailsHi = "उपवेद चार अनुप्रयुक्त विज्ञान हैं जो चार मुख्य वेदों से व्युत्पन्न या उनसे संबंधित हैं। वे चिकित्सा, सैन्य रणनीति, कला और सामाजिक-अर्थशास्त्र जैसे व्यावहारिक क्षेत्रों को कवर करते हैं, जो वैदिक ज्ञान की समग्र प्रकृति को दर्शाते हैं।",
                        children = listOf(
                            ScriptureNode(
                                titleEn = "1. Ayurveda (Life Science)",
                                titleHi = "१. आयुर्वेद (जीवन विज्ञान)",
                                summaryEn = "Medicine & Longevity",
                                detailsEn = """
                1. Known as the 'Science of Longevity,' primarily associated with the Rigveda or Atharvaveda.
                2. Focuses on the holistic balance of Body, Mind, and Spirit for perfect health.
                3. Introduces the 'Tridosha' theory: Vata (Air), Pitta (Fire), and Kapha (Water/Earth).
                4. Emphasizes 'Dinacharya' (daily routine) and 'Ritucharya' (seasonal living) for prevention.
                5. Details the use of thousands of herbs and minerals in systematic pharmacology.
                6. Covers eight branches (Ashtanga), including internal medicine and surgery (Shalya).
                7. Identifies 'Agni' (digestive fire) as the root cause of health and immunity.
                8. Teaches that food is the primary medicine when eaten according to one's constitution.
                9. Provides profound methods for detoxification (Panchakarma) and rejuvenation (Rasayana).
                10. The ultimate goal is physical health to enable the soul to pursue spiritual liberation.
            """.trimIndent(),
                                detailsHi = """
                १. 'दीर्घायु के विज्ञान' के रूप में प्रसिद्ध, जो मुख्य रूप से ऋग्वेद या अथर्ववेद से संबंधित है।
                २. पूर्ण स्वास्थ्य के लिए शरीर, मन और आत्मा के समग्र संतुलन पर केंद्रित है।
                ३. 'त्रिदोष' सिद्धांत का परिचय देता है: वात (वायु), पित्त (अग्नि), और कफ (जल/पृथ्वी)।
                ४. रोग निवारण के लिए 'दिनचर्या' और 'ऋतुचर्या' (मौसमी जीवन) पर जोर देता है।
                ५. व्यवस्थित औषध विज्ञान में हजारों जड़ी-बूटियों और खनिजों के उपयोग का विवरण देता है।
                ६. इसमें आठ अंग (अष्टांग) शामिल हैं, जिनमें काय-चिकित्सा और शल्य-चिकित्सा (शल्य) प्रसिद्ध हैं।
                ७. 'अग्नि' (पाचन शक्ति) को स्वास्थ्य और रोग प्रतिरोधक क्षमता का मूल कारण बताता है।
                ८. सिखाता है कि जब प्रकृति के अनुसार खाया जाए, तो भोजन ही प्राथमिक औषधि है।
                ९. विषहरण (पंचकर्म) और कायाकल्प (रसायन) के लिए गहन विधियां प्रदान करता है।
                १०. इसका अंतिम लक्ष्य स्वास्थ्य है ताकि आत्मा आध्यात्मिक मुक्ति के मार्ग पर चल सके।
            """.trimIndent()
                            ),

                            ScriptureNode(
                                titleEn = "2. Dhanurveda (Military Science)",
                                titleHi = "२. धनुर्वेद (युद्ध कला)",
                                summaryEn = "Archery & Warfare",
                                detailsEn = """
                1. The Veda of Military Science and Archery, fundamentally linked to the Yajurveda.
                2. Covers the entire spectrum of warfare, from hand-to-hand combat to divine weaponry (Astras).
                3. Divides weapons into four classes: thrown (Mukta), non-thrown, and mantra-empowered.
                4. Details the construction of the bow (Dhanus), arrows, swords, and protective armor.
                5. Teaches 'Vyuhas' (battle formations) such as the Padma Vyuha and Chakra Vyuha.
                6. Emphasizes 'Kshatriya Dharma'—the ethical code of conduct for a righteous warrior.
                7. Describes the training and management of elephants, horses, and chariots in combat.
                8. Focuses on physical mastery (Sthana), mental concentration, and spiritual discipline.
                9. Explains the laws of war, ensuring the protection of civilians and non-combatants.
                10. Asserts that military power's primary purpose is the protection of the righteous and peace.
            """.trimIndent(),
                                detailsHi = """
                १. युद्ध विज्ञान और धनुर्विद्या का वेद, जो मौलिक रूप से यजुर्वेद से जुड़ा है।
                २. मल्ल युद्ध से लेकर दिव्य अस्त्रों तक, युद्ध के संपूर्ण विस्तार को कवर करता है।
                ३. हथियारों को चार वर्गों में विभाजित करता है: मुक्त (फेंके जाने वाले), अमुक्त और मंत्र-शक्ति वाले।
                ४. धनुष, बाण, तलवार और सुरक्षात्मक कवच (कवच) के निर्माण का विवरण देता है।
                ५. पद्म व्यूह और चक्र व्यूह जैसी जटिल युद्ध रचनाओं (व्यूह) की शिक्षा देता है।
                ६. 'क्षत्रिय धर्म'—एक न्यायप्रिय योद्धा के लिए नैतिक आचरण संहिता पर जोर देता है।
                ७. युद्ध में हाथियों, घोड़ों और रथों के प्रशिक्षण और प्रबंधन का वर्णन करता है।
                ८. शारीरिक दक्षता (स्थान), मानसिक एकाग्रता और आध्यात्मिक अनुशासन पर केंद्रित है।
                ९. युद्ध के नियमों की व्याख्या करता है, जिससे नागरिकों और गैर-योद्धाओं की सुरक्षा सुनिश्चित हो।
                १०. यह दावा करता है कि सैन्य शक्ति का प्राथमिक उद्देश्य सज्जनों की रक्षा और शांति स्थापना है।
            """.trimIndent()
                            ),

                            ScriptureNode(
                                titleEn = "3. Gandharvaveda (Aesthetics)",
                                titleHi = "३. गंधर्ववेद (सौंदर्यशास्त्र)",
                                summaryEn = "Music, Dance & Emotion",
                                detailsEn = """
                1. The Veda of Music and Aesthetics, traditionally associated with the Samaveda.
                2. Explores the science of sound (Nada) and its profound impact on human consciousness.
                3. Details the seven notes (Saptaswara) and their deep connection to the natural world.
                4. Defines 'Ragas' as melodic structures that evoke specific emotions (Rasas) in the listener.
                5. Covers the art of vocal performance, instrumental music, and rhythmic dance (Tala).
                6. Teaches that music is a form of 'Yoga' (Nada Yoga) that leads directly to the Divine.
                7. Describes the 'Veena' and other instruments as tools for spiritual and physical healing.
                8. Discusses the relationship between seasons, times of day, and specific musical notes.
                9. Identifies the primary purpose of art as the elevation of the soul to a state of bliss.
                10. Provides the foundational rules for Indian classical dance, drama, and spiritual poetry.
            """.trimIndent(),
                                detailsHi = """
                १. संगीत और सौंदर्यशास्त्र का वेद, जो पारंपरिक रूप से सामवेद से जुड़ा है।
                २. ध्वनि (नाद) के विज्ञान और मानव चेतना पर इसके गहरे प्रभाव की खोज करता है।
                ३. सात स्वरों (सप्तस्वर) और प्राकृतिक जगत के साथ उनके गहरे संबंध का विवरण देता है।
                ४. 'रागों' को ऐसी मधुर संरचनाओं के रूप में परिभाषित करता है जो विशिष्ट भाव (रस) पैदा करती हैं।
                ५. गायन, वादन और लयबद्ध नृत्य (ताल) की सूक्ष्म कला को कवर करता है।
                ६. सिखाता है कि संगीत 'योग' (नाद योग) का एक रूप है जो सीधे ईश्वर की ओर ले जाता है।
                ७. 'वीणा' और अन्य वाद्यों को आध्यात्मिक और शारीरिक उपचार के उपकरण के रूप में वर्णित करता है।
                ८. ऋतुओं, दिन के समय और विशिष्ट संगीत स्वरों के बीच के संबंध पर चर्चा करता है।
                ९. कला के प्राथमिक उद्देश्य को आत्मा को उच्च आनंद की स्थिति तक पहुँचाना बताता है।
                १०. भारतीय शास्त्रीय नृत्य, नाटक और आध्यात्मिक कविता के लिए आधारभूत नियम प्रदान करता है।
            """.trimIndent()
                            ),

                            ScriptureNode(
                                titleEn = "4. Arthashastra (Polity)",
                                titleHi = "४. अर्थशास्त्र (राजव्यवस्था)",
                                summaryEn = "Economics & Governance",
                                detailsEn = """
                1. The Veda of Prosperity and Polity, associated with the Atharvaveda.
                2. Covers the extensive science of governance, diplomacy, and civil administration.
                3. Details economic principles including taxation, trade, agriculture, and mining.
                4. Explains the 'Saptanga' theory—the seven essential limbs of a stable state.
                5. Provides strategies for international relations and the 'Mandala' theory of neighbors.
                6. Discusses the judicial system, punishment (Danda), and protection of citizen rights.
                7. Focuses on the duty of the King (Rajadharma) to ensure public welfare (Yogakshema).
                8. Includes technical knowledge on espionage, city planning, and disaster management.
                9. Teaches that material prosperity (Artha) must always be guided by ethical laws (Dharma).
                10. Serves as a manual for creating a balanced society where individuals can thrive in peace.
            """.trimIndent(),
                                detailsHi = """
                १. समृद्धि और राजनीति का वेद, जो अथर्ववेद से संबंधित है।
                २. शासन, कूटनीति और नागरिक प्रशासन के विस्तृत विज्ञान को कवर करता है।
                ३. कराधान, व्यापार, कृषि और खनन सहित आर्थिक सिद्धांतों का विवरण देता है।
                ४. 'सप्तांग' सिद्धांत—एक स्थिर राज्य के सात आवश्यक अंगों की व्याख्या करता है।
                ५. अंतरराष्ट्रीय संबंधों और पड़ोसियों के 'मंडल' सिद्धांत के लिए रणनीतियां प्रदान करता है।
                ६. न्यायिक प्रणाली, दंड (दंड), और नागरिकों के अधिकारों की सुरक्षा पर चर्चा करता है।
                ७. सभी के सार्वजनिक कल्याण (योगक्षेम) सुनिश्चित करने के लिए राजा के कर्तव्य (राजधर्म) पर केंद्रित है।
                ८. जासूसी, नगर नियोजन और आपदा प्रबंधन पर तकनीकी ज्ञान शामिल है।
                ९. सिखाता है कि भौतिक समृद्धि (अर्थ) हमेशा नैतिक नियमों (धर्म) द्वारा निर्देशित होनी चाहिए।
                १०. एक संतुलित समाज के निर्माण के लिए मार्गदर्शिका है जहाँ व्यक्ति शांति से फल-फूल सकें।
            """.trimIndent()
                            )

                        )
                    ),

                    // --- E. DHARMASHASTRA (LAW) ---
                    ScriptureNode(
                        titleEn = "E. Dharmashastra (Law Codes)",
                        titleHi = "ङ. धर्मशास्त्र (कानून संहिता)",
                        summaryEn = "Social, Ethical, and Legal Frameworks",
                        detailsEn = "The Dharmashastras are ancient Sanskrit texts that prescribe the rules of conduct (Dharma) for individuals, families, and society. They cover civil and criminal law, governance, social classes (Varnas), and the four stages of life (Ashramas), aiming to maintain cosmic and social order.",
                        detailsHi = "धर्मशास्त्र प्राचीन संस्कृत ग्रंथ हैं जो व्यक्तियों, परिवारों और समाज के लिए आचरण के नियम (धर्म) निर्धारित करते हैं। इनमें ब्रह्मांडीय और सामाजिक व्यवस्था बनाए रखने के उद्देश्य से नागरिक और आपराधिक कानून, शासन, सामाजिक वर्ण और जीवन के चार आश्रमों के नियमों का वर्णन है।",
                        children = listOf(
                            ScriptureNode(
                                titleEn = "Manusmriti",
                                titleHi = "मनुस्मृति",
                                summaryEn = "The Laws of Manu",
                                detailsEn = """
                1. The most influential and earliest Dharmashastra, attributed to Manu, the progenitor of humanity.
                2. Outlines the duties of the four Varnas (classes) and the four Ashramas (life stages).
                3. Detailed sections on Rajadharma (the duties of a king) and the administration of justice.
                4. Covers civil and criminal law, including inheritance, property rights, and contract law.
                5. Discusses the origins of the world and the classification of various living beings.
                6. Emphasizes the importance of 'Achara' (customary conduct) and 'Prayaschitta' (atonement).
                7. Details dietary laws, rules for marriage, and domestic rituals for householders.
                8. Explains the concept of 'Karma' and its influence on future births based on conduct.
                9. Provides a framework for moral philosophy, focusing on truth, non-violence, and self-control.
                10. Historically served as a fundamental reference for social and legal systems across ancient India.
            """.trimIndent(),
                                detailsHi = """
                १. मानवता के पूर्वज मनु को समर्पित, यह सबसे प्रभावशाली और प्रारंभिक धर्मशास्त्र है।
                २. इसमें चार वर्णों और चार आश्रमों (जीवन के चरणों) के कर्तव्यों की विस्तृत रूपरेखा दी गई है।
                ३. राजधर्म (एक राजा के कर्तव्य) और न्याय के प्रशासन पर इसमें महत्वपूर्ण खंड हैं।
                ४. यह उत्तराधिकार, संपत्ति के अधिकार और अनुबंध कानून सहित नागरिक और आपराधिक कानूनों को कवर करता है।
                ५. इसमें सृष्टि की उत्पत्ति और विभिन्न जीवित प्राणियों के वर्गीकरण की चर्चा की गई है।
                ६. यह 'आचार' (पारंपरिक आचरण) और 'प्रायश्चित' (पाप मुक्ति के उपाय) के महत्व पर जोर देता है।
                ७. इसमें आहार संबंधी नियम, विवाह के नियम और गृहस्थों के लिए घरेलू अनुष्ठानों का विवरण है।
                ८. यह 'कर्म' की अवधारणा और आचरण के आधार पर भविष्य के जन्मों पर इसके प्रभाव को समझाता है।
                ९. सत्य, अहिंसा और आत्म-नियंत्रण पर केंद्रित नैतिक दर्शन के लिए एक ढांचा प्रदान करता है।
                १०. ऐतिहासिक रूप से यह प्राचीन भारत में सामाजिक और कानूनी प्रणालियों के लिए एक आधारभूत संदर्भ रहा है।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "Yajnavalkya Smriti",
                                titleHi = "याज्ञवल्क्य स्मृति",
                                summaryEn = "The Systematic Legal Code",
                                detailsEn = """
                1. A highly systematic and logically structured legal text attributed to Sage Yajnavalkya.
                2. Composed of three major sections: Achara (conduct), Vyavahara (law), and Prayaschitta (atonement).
                3. Noted for its more liberal and progressive views on inheritance compared to earlier codes.
                4. Focuses deeply on the law of evidence, judicial procedure, and the duties of judges.
                5. Includes advanced concepts of corporate law and the regulation of guilds and associations.
                6. The 'Mitakshara' commentary on this text is a primary basis for modern Hindu Law.
                7. Details the rights of women in property and the concept of 'Stridhana' (woman's wealth).
                8. Explains the various sources of law, giving importance to the King's edicts and local customs.
                9. Discusses medicine, anatomy, and yoga as part of a holistic view of human welfare.
                10. Widely respected for its concise style and comprehensive coverage of civil and procedural law.
            """.trimIndent(),
                                detailsHi = """
                १. ऋषि याज्ञवल्क्य को समर्पित एक अत्यधिक व्यवस्थित और तार्किक रूप से संरचित कानूनी ग्रंथ।
                २. यह तीन प्रमुख खंडों में विभाजित है: आचार (आचरण), व्यवहार (कानून), और प्रायश्चित (शुद्धि)।
                ३. प्रारंभिक संहिताओं की तुलना में उत्तराधिकार पर इसके अधिक उदार और प्रगतिशील विचारों के लिए प्रसिद्ध है।
                ४. यह साक्ष्य के कानून, न्यायिक प्रक्रिया और न्यायाधीशों के कर्तव्यों पर गहराई से ध्यान केंद्रित करता है।
                ५. इसमें कॉर्पोरेट कानून और संघों व व्यापारिक श्रेणियों के नियमन की उन्नत अवधारणाएं शामिल हैं।
                ६. इस ग्रंथ पर लिखी गई 'मिताक्षरा' व्याख्या आधुनिक हिंदू कानून का एक प्राथमिक आधार है।
                ७. यह संपत्ति में महिलाओं के अधिकारों और 'स्त्रीधन' की अवधारणा का विस्तृत विवरण देता है।
                ८. यह कानून के विभिन्न स्रोतों की व्याख्या करता है, जिसमें राजा के आदेशों और स्थानीय प्रथाओं को महत्व दिया गया है।
                ९. मानव कल्याण के समग्र दृष्टिकोण के हिस्से के रूप में चिकित्सा, शरीर रचना विज्ञान और योग पर चर्चा करता है।
                १०. अपनी संक्षिप्त शैली और नागरिक व प्रक्रियात्मक कानून के व्यापक कवरेज के लिए व्यापक रूप से सम्मानित है।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "Narada Smriti",
                                titleHi = "नारद स्मृति",
                                summaryEn = "The Juridical Text",
                                detailsEn = """
                1. Unique among Smritis for focusing almost exclusively on 'Vyavahara' (civil and criminal law).
                2. Largely omits social conduct (Achara) and atonement (Prayaschitta) to focus on legal administration.
                3. Outlines 18 primary titles of law, including recovery of debt, labor disputes, and theft.
                4. Provides a detailed hierarchy of courts and the qualifications of legal practitioners.
                5. Defines various types of valid and invalid evidence, including documents, witnesses, and possession.
                6. Introduces the concept of 'Ordeal' (divine tests) as a last resort in judicial proceedings.
                7. Discusses the legal validity of contracts and the rules governing partnership in business.
                8. Offers specific regulations regarding the ownership of land and boundary disputes.
                9. Covers family law, including the rules of marriage and the status of children born out of wedlock.
                10. Considered an essential text for understanding the purely legalistic aspects of ancient Indian society.
            """.trimIndent(),
                                detailsHi = """
                १. लगभग विशेष रूप से 'व्यवहार' (नागरिक और आपराधिक कानून) पर ध्यान केंद्रित करने के लिए स्मृतियों में अद्वितीय।
                २. कानूनी प्रशासन पर ध्यान केंद्रित करने के लिए सामाजिक आचरण और प्रायश्चित को काफी हद तक छोड़ देता है।
                ३. कानून के १८ प्राथमिक शीर्षकों की रूपरेखा देता है, जिसमें ऋण की वसूली, श्रम विवाद और चोरी शामिल हैं।
                ४. अदालतों के विस्तृत पदानुक्रम और कानूनी विशेषज्ञों की योग्यताओं का विवरण प्रदान करता है।
                ५. दस्तावेजों, गवाहों और कब्जे सहित विभिन्न प्रकार के वैध और अवैध साक्ष्यों को परिभाषित करता है।
                ६. न्यायिक कार्यवाही में अंतिम उपाय के रूप में 'दिव्य परीक्षा' (अग्नि परीक्षा आदि) की अवधारणा पेश करता है।
                ७. अनुबंधों की कानूनी वैधता और व्यवसाय में साझेदारी को नियंत्रित करने वाले नियमों पर चर्चा करता है।
                ८. भूमि के स्वामित्व और सीमा विवादों के संबंध में विशिष्ट नियम प्रदान करता है।
                ९. पारिवारिक कानून को कवर करता है, जिसमें विवाह के नियम और बच्चों की कानूनी स्थिति शामिल है।
                १०. प्राचीन भारतीय समाज के विशुद्ध रूप से कानूनी पहलुओं को समझने के लिए एक अनिवार्य ग्रंथ माना जाता है।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "Parashara Smriti",
                                titleHi = "पराशर स्मृति",
                                summaryEn = "The Law for the Current Age",
                                detailsEn = """
                1. Traditionally considered the most relevant and authoritative legal code for the 'Kali Yuga'.
                2. Acknowledges that laws must adapt to the changing spiritual and moral capacities of humanity.
                3. Primarily focuses on 'Prayaschitta' (atonement) and rituals for purification from sins.
                4. Emphasizes the householder's duties and the importance of hospitality and charity.
                5. Provides more lenient regulations for social interactions and dietary habits in this age.
                6. Discusses agricultural practices and the ethical treatment of livestock as a form of Dharma.
                7. Details the duties of the four castes specifically tailored for the constraints of the present era.
                8. Includes guidance on the moral conduct of women and the importance of family stability.
                9. Teaches that in Kali Yuga, simple acts of devotion and names of God are highly effective.
                10. Recognized for its realistic and compassionate approach to human frailties and social challenges.
            """.trimIndent(),
                                detailsHi = """
                १. पारंपरिक रूप से 'कलियुग' के लिए सबसे प्रासंगिक और आधिकारिक कानून संहिता मानी जाती है।
                २. स्वीकार करता है कि मानवता की बदलती आध्यात्मिक और नैतिक क्षमताओं के अनुसार कानूनों को अनुकूल होना चाहिए।
                ३. मुख्य रूप से 'प्रायश्चित' और पापों से शुद्धि के अनुष्ठानों पर ध्यान केंद्रित करता है।
                ४. गृहस्थ के कर्तव्यों और अतिथि सत्कार व दान के महत्व पर जोर देता है।
                ५. वर्तमान युग में सामाजिक संपर्क और खान-पान की आदतों के लिए अधिक उदार नियम प्रदान करता है।
                ६. धर्म के एक रूप के रूप में कृषि पद्धतियों और पशुधन के साथ नैतिक व्यवहार की चर्चा करता है।
                ७. वर्तमान युग की बाधाओं के अनुरूप विशेष रूप से तैयार किए गए चार वर्णों के कर्तव्यों का विवरण देता है।
                ८. महिलाओं के नैतिक आचरण और पारिवारिक स्थिरता के महत्व पर मार्गदर्शन शामिल है।
                ९. सिखाता है कि कलियुग में भक्ति के सरल कार्य और ईश्वर का नाम अत्यंत प्रभावशाली हैं।
                १०. मानवीय कमजोरियों और सामाजिक चुनौतियों के प्रति अपने यथार्थवादी और दयालु दृष्टिकोण के लिए पहचाना जाता है।
            """.trimIndent()
                            )
                        )
                    ),

                    // --- F. UPAPURANAS & AGAMAS ---
                    ScriptureNode(
                        titleEn = "F. Other Texts (Upapuranas/Agama)",
                        titleHi = "च. अन्य ग्रंथ (उपपुराण/आगम)",
                        summaryEn = "Sectarian Traditions and Practical Manuals",
                        detailsEn = "While the 18 Mahapuranas are universal, the Upapuranas and Agamas provide focused wisdom for specific deities and practical instructions for temple construction, ritual worship, and esoteric meditation.",
                        detailsHi = "जहाँ १८ महापुराण सार्वभौमिक हैं, वहीं उपपुराण और आगम विशिष्ट देवी-देवताओं के लिए केंद्रित ज्ञान और मंदिर निर्माण, कर्मकांडीय पूजा और गूढ़ ध्यान के व्यावहारिक निर्देश प्रदान करते हैं।",
                        children = listOf(
                            ScriptureNode(
                                titleEn = "Devi Bhagavata Purana",
                                titleHi = "देवी भागवत पुराण",
                                summaryEn = "The Glory of the Divine Mother",
                                detailsEn = """
                1. A major Shakta Purana dedicated to the worship of Adi Parashakti as the supreme Brahman.
                2. Establishes the Divine Mother as the source from which Brahma, Vishnu, and Shiva emerge.
                3. Narrates the detailed exploits of Goddess Durga, including the defeat of Mahishasura.
                4. Explains the mystical meaning of the Navaratri festival and the significance of the nine forms.
                5. Details the geography of the cosmic islands and the residence of the Goddess in Manidvipa.
                6. Discusses the philosophy of Bhakti, Yoga, and Karma from a Shakta perspective.
                7. Contains the 'Devi Gita', a profound philosophical discourse given by the Goddess herself.
                8. Explains the significance of Beeja mantras and the process of Yantra worship.
                9. Describes the evolution of the universe from the creative energy (Shakti) of the Mother.
                10. Celebrated as the ultimate authority for practitioners and devotees of the Shakta path.
            """.trimIndent(),
                                detailsHi = """
                १. एक प्रमुख शाक्त पुराण जो आदि पराशक्ति को परम ब्रह्म के रूप में स्थापित करता है।
                २. देवी को उस मूल स्रोत के रूप में वर्णित करता है जिससे ब्रह्मा, विष्णु और शिव उत्पन्न होते हैं।
                ३. महिषासुर वध सहित भगवती दुर्गा के दिव्य चरित्रों और लीलाओं का विस्तृत वर्णन करता है।
                ४. नवरात्रि उत्सव के रहस्यमयी अर्थ और देवी के नौ रूपों के महत्व की व्याख्या करता है।
                ५. ब्रह्मांडीय द्वीपों के भूगोल और 'मणिद्वीप' में देवी के निवास का विवरण देता है।
                ६. शाक्त दृष्टिकोण से भक्ति, योग और कर्म के दार्शनिक पहलुओं पर चर्चा करता है।
                ७. इसमें 'देवी गीता' शामिल है, जो स्वयं भगवती द्वारा दिया गया एक गहन दार्शनिक उपदेश है।
                ८. बीज मंत्रों के महत्व और यंत्र पूजा की सूक्ष्म प्रक्रिया को समझाता है।
                ९. माता की सृजनात्मक ऊर्जा (शक्ति) से ब्रह्मांड के विकास और संहार का वर्णन करता है।
                १०. शाक्त मार्ग के साधकों और भक्तों के लिए इसे सर्वोच्च प्रमाण और ग्रंथ माना जाता है।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "Ganesha Purana",
                                titleHi = "गणेश पुराण",
                                summaryEn = "The Wisdom of the Elephant-Headed Lord",
                                detailsEn = """
                1. Focuses on the legends, worship, and supreme divinity of Lord Ganesha as the Absolute.
                2. Divided into two main sections: Upasanakhanda (worship) and Kridakhanda (divine play).
                3. Describes the eight main incarnations of Ganesha taken to destroy various demonic forces.
                4. Explains that Ganesha is the 'Omkara' and the first deity to be worshipped in any ritual.
                5. Details the 'Ganesha Sahasranama' (1000 names) and the deep meaning behind each attribute.
                6. Narrates stories of his immense wisdom, the loss of his head, and his family life.
                7. Discusses the methods of Ganesha Chaturthi worship and the merit of specific vows (Vratas).
                8. Identifies Ganesha as the ruler of the Muladhara chakra in the human subtle body.
                9. Teaches the path of devotion as a primary means to remove all internal and external obstacles.
                10. Proclaims that meditation on Ganesha's form leads to the realization of pure consciousness.
            """.trimIndent(),
                                detailsHi = """
                १. भगवान गणेश की कथाओं, पूजा और उनकी सर्वोच्च दिव्यता पर केंद्रित प्रमुख ग्रंथ।
                २. दो मुख्य भागों में विभाजित है: उपासनाखंड (पूजा विधि) और क्रीडाखंड (दिव्य लीलाएं)।
                ३. विभिन्न आसुरी शक्तियों के विनाश के लिए गणेश द्वारा लिए गए आठ मुख्य अवतारों का वर्णन।
                ४. समझाता है कि गणेश ही साक्षात 'ओंकार' हैं और किसी भी कार्य में पूजनीय प्रथम देवता हैं।
                ५. 'गणेश सहस्रनाम' और उनके प्रत्येक नाम के पीछे छिपे गूढ़ अर्थ का विवरण देता है।
                ६. उनकी अपार बुद्धि, मस्तक विच्छेदन के रहस्य और उनके पारिवारिक जीवन की कथाएं।
                ७. गणेश चतुर्थी पूजा की सटीक विधि और विशिष्ट व्रतों से मिलने वाले पुण्यों की चर्चा।
                ८. मानव सूक्ष्म शरीर में गणेश को मूलाधार चक्र के अधिष्ठाता के रूप में पहचानता है।
                ९. सभी आंतरिक और बाहरी बाधाओं को दूर करने के लिए भक्ति के मार्ग को सर्वोत्तम बताता है।
                १०. उद्घोष करता है कि गणेश के स्वरूप का ध्यान शुद्ध चेतना और सत्य के साक्षात्कार की ओर ले जाता है।
            """.trimIndent()
                            ),

                            ScriptureNode(
                                titleEn = "Shaiva Agamas",
                                titleHi = "शैव आगम",
                                summaryEn = "Rituals and Philosophy of Shiva",
                                detailsEn = """
                1. A collection of 28 fundamental texts (Mula Agamas) guiding the Shaiva tradition.
                2. Divided into four padas: Vidya (knowledge), Yoga, Kriya (ritual), and Charya (conduct).
                3. Details the technical rules for building Shiva temples based on sacred geometry and Vastu.
                4. Explains the process of icon-making (Shilpa Shastra) and deity installation (Pratishtha).
                5. Provides precise instructions for daily worship, seasonal festivals, and priestly conduct.
                6. Details the philosophy of Shaiva Siddhanta: Pati (Lord), Pashu (Soul), and Pasha (Bond).
                7. Teaches the use of specific mudras, mantras, and mandalas in the worship of Lord Shiva.
                8. Describes the rites of initiation (Diksha) that purify the soul for final liberation.
                9. Covers the science of breath (Pranayama) and meditation on the five faces of Shiva.
                10. Bridges the gap between abstract Vedic truth and the tangible temple experience.
            """.trimIndent(),
                                detailsHi = """
                १. शैव परंपरा का मार्गदर्शन करने वाले २८ मौलिक ग्रंथों (मूल आगम) का महान संग्रह।
                २. चार पादों में विभाजित: विद्या (ज्ञान), योग, क्रिया (कर्मकांड) और चर्या (आचरण)।
                ३. पवित्र ज्यामिति और वास्तु के आधार पर शिव मंदिरों के निर्माण के तकनीकी नियमों का विवरण।
                ४. मूर्ति निर्माण (शिल्प शास्त्र) और विग्रह की प्राण-प्रतिष्ठा की सूक्ष्म प्रक्रिया को समझाता है।
                ५. दैनिक पूजा, विशेष उत्सवों और पुजारियों के आचरण के लिए सटीक निर्देश प्रदान करता है।
                ६. शैव सिद्धांत के दर्शन: पति (ईश्वर), पशु (जीवात्मा) और पाश (बंधन) की विस्तृत व्याख्या।
                ७. भगवान शिव की पूजा में विशिष्ट मुद्राओं, मंत्रों और तंत्रोक्त मंडलों के उपयोग की शिक्षा।
                ८. दीक्षा के उन पवित्र संस्कारों का वर्णन करता है जो मुक्ति के लिए आत्मा को शुद्ध करते हैं।
                ९. श्वास विज्ञान (प्राणायाम) और शिव के पांच मुखों (पञ्चब्रह्म) पर ध्यान की विधियां।
                १०. अमूर्त वैदिक सत्य और प्रत्यक्ष मंदिर अनुभव के बीच एक सशक्त सेतु का कार्य करता है।
            """.trimIndent()
                            ),
                            ScriptureNode(
                                titleEn = "Vaishnava Agamas",
                                titleHi = "वैष्णव आगम",
                                summaryEn = "The System of Vishnu Worship",
                                detailsEn = """
                1. Primarily categorized into the Pancharatra and Vaikhanasa systems of worship.
                2. Pancharatra describes the five aspects of God (Vyuha) for cosmic creation and grace.
                3. Focuses on 'Archa-avatara'—the belief that God genuinely inhabits the temple icon.
                4. Provides elaborate guidelines for the construction and maintenance of Vishnu temples.
                5. Details the procedures for Sudarshana Homa and the installation of the Sudarshana Chakra.
                6. Outlines the daily routine of the temple, from waking the Lord to the final night rest.
                7. Explains the significance of the Urdhva Pundra (Tilak) and various holy Vaishnava marks.
                8. Teaches the philosophy of complete surrender (Prapatti) to Lord Narayana.
                9. Describes the spiritual symbolism of Vishnu's ornaments, weapons, and divine vehicle.
                10. Ensures that the aesthetics and rituals of the temple invoke a sense of the Vaikuntha realm.
            """.trimIndent(),
                                detailsHi = """
                १. मुख्य रूप से 'पाञ्चरात्र' और 'वैखानस' प्रणालियों में वर्गीकृत विष्णु उपासना के ग्रंथ।
                २. पाञ्चरात्र ब्रह्मांडीय सृजन और अनुग्रह के लिए भगवान के पांच रूपों (व्यूह) का वर्णन करता है।
                ३. 'अर्चा-अवतार' पर केंद्रित—यह विश्वास कि भगवान वास्तव में मंदिर की मूर्ति में साक्षात निवास करते हैं।
                ४. विष्णु और कृष्ण मंदिरों के निर्माण, स्थापत्य और उनके रखरखाव के लिए विस्तृत दिशा-निर्देश।
                ५. सुदर्शन होम और सुदर्शन चक्र की स्थापना की विशिष्ट प्रक्रियाओं का शास्त्रोक्त विवरण।
                ६. मंदिर की दैनिक दिनचर्या—भगवान के जागरण से लेकर शयन तक की पवित्र रूपरेखा।
                ७. ऊर्ध्व पुंड्र (तिलक) और विभिन्न वैष्णव चिन्हों के आध्यात्मिक महत्व की व्याख्या।
                ८. भगवान नारायण के प्रति पूर्ण शरणागति (प्रपत्ति) के महान दर्शन की शिक्षा प्रदान करता है।
                ९. विष्णु के दिव्य आभूषणों, अस्त्रों और उनके वाहन गरुड़ की प्रतीकात्मकता का वर्णन।
                १०. यह सुनिश्चित करता है कि मंदिर के सौंदर्य और अनुष्ठान भक्त को वैकुंठ धाम की अनुभूति कराएं।
            """.trimIndent()
                            ),

                            ScriptureNode(
                                titleEn = "Tantras",
                                titleHi = "तंत्र",
                                summaryEn = "Esoteric Practices and Meditations",
                                detailsEn = """
                1. Esoteric texts focusing on the practical application of divine energy within the body.
                2. Centered on the awakening of the Kundalini energy at the base of the spinal column.
                3. Details the system of the seven Chakras and the purification of the psychic Nadis.
                4. Explains the use of Yantras (geometrical diagrams) as powerful tools for concentration.
                5. Focuses on the power of Sound (Mantra) to alter human consciousness and reality.
                6. Discusses the union of Shiva (Consciousness) and Shakti (Energy) as the ultimate goal.
                7. Contains both external rituals (Bahyayaga) and internal visualizations (Antaryaga).
                8. Teaches methods to transform mundane desires into spiritual liberation (Moksha).
                9. Describes the different 'Viras' (heroes) and levels of spiritual practitioners in the path.
                10. Provides a direct, experience-based path to enlightenment beyond mere theoretical study.
            """.trimIndent(),
                                detailsHi = """
                १. शरीर के भीतर दिव्य ऊर्जा के व्यावहारिक अनुप्रयोग पर केंद्रित रहस्यमयी गूढ़ ग्रंथ।
                २. रीढ़ की हड्डी के आधार पर सुप्त 'कुंडलिनी' शक्ति के जागरण और आरोहण पर केंद्रित।
                ३. सात चक्रों की प्रणाली और सूक्ष्म नाड़ियों की शुद्धि का वैज्ञानिक विवरण देता है।
                ४. एकाग्रता के शक्तिशाली उपकरण के रूप में यंत्रों (ज्यामितीय रेखाचित्रों) के उपयोग की व्याख्या।
                ५. चेतना और वास्तविकता को रूपांतरित करने के लिए ध्वनि (मंत्र) की शक्ति पर विशेष बल।
                ६. शिव (शुद्ध चेतना) और शक्ति (दिव्य ऊर्जा) के मिलन को ही अंतिम लक्ष्य मानता है।
                ७. इसमें बाहरी अनुष्ठान (बाह्ययाग) और गहन आंतरिक दृश्यीकरण (अंतर्याग) दोनों शामिल हैं।
                ८. सांसारिक इच्छाओं को आध्यात्मिक मुक्ति (मोक्ष) में बदलने की अनूठी विधियां सिखाता है।
                ९. इस मार्ग के विभिन्न साधकों के स्तरों और 'वीर' भाव की साधना का वर्णन करता है।
                १०. केवल सैद्धांतिक अध्ययन से परे, आत्मज्ञान के लिए एक सीधा और अनुभव-आधारित मार्ग प्रदान करता है।
            """.trimIndent()
                            )
                        )
                    )
                )
            ),

            // ==================================================================================
            // SECTION III: DARSHANA (PHILOSOPHY)
            // ==================================================================================
            // --- F. UPAPURANAS & AGAMAS ---
            ScriptureNode(
                titleEn = "III. Other Texts (Upapuranas/Agama)",
                titleHi = "च. अन्य ग्रंथ (उपपुराण/आगम)",
                summaryEn = "Sectarian Traditions and Practical Manuals",
                detailsEn = "While the 18 Mahapuranas are universal, the Upapuranas and Agamas provide focused wisdom for specific deities and practical instructions for temple construction, ritual worship, and esoteric meditation.",
                detailsHi = "जहाँ १८ महापुराण सार्वभौमिक हैं, वहीं उपपुराण और आगम विशिष्ट देवी-देवताओं के लिए केंद्रित ज्ञान और मंदिर निर्माण, कर्मकांडीय पूजा और गूढ़ ध्यान के व्यावहारिक निर्देश प्रदान करते हैं।",
                children = listOf(
                    ScriptureNode(
                        titleEn = "Devi Bhagavata Purana",
                        titleHi = "देवी भागवत पुराण",
                        summaryEn = "The Glory of the Divine Mother",
                        detailsEn = """
                1. A major Shakta Purana dedicated to the worship of Adi Parashakti as the supreme Brahman.
                2. Establishes the Divine Mother as the source from which Brahma, Vishnu, and Shiva emerge.
                3. Narrates the detailed exploits of Goddess Durga, including the defeat of Mahishasura.
                4. Explains the mystical meaning of the Navaratri festival and the significance of the nine forms.
                5. Details the geography of the cosmic islands and the residence of the Goddess in Manidvipa.
                6. Discusses the philosophy of Bhakti, Yoga, and Karma from a Shakta perspective.
                7. Contains the 'Devi Gita', a profound philosophical discourse given by the Goddess herself.
                8. Explains the significance of Beeja mantras and the process of Yantra worship.
                9. Describes the evolution of the universe from the creative energy (Shakti) of the Mother.
                10. Celebrated as the ultimate authority for practitioners and devotees of the Shakta path.
            """.trimIndent(),
                        detailsHi = """
                १. एक प्रमुख शाक्त पुराण जो आदि पराशक्ति को परम ब्रह्म के रूप में स्थापित करता है।
                २. देवी को उस मूल स्रोत के रूप में वर्णित करता है जिससे ब्रह्मा, विष्णु और शिव उत्पन्न होते हैं।
                ३. महिषासुर वध सहित भगवती दुर्गा के दिव्य चरित्रों और लीलाओं का विस्तृत वर्णन करता है।
                ४. नवरात्रि उत्सव के रहस्यमयी अर्थ और देवी के नौ रूपों के महत्व की व्याख्या करता है।
                ५. ब्रह्मांडीय द्वीपों के भूगोल और 'मणिद्वीप' में देवी के निवास का विवरण देता है।
                ६. शाक्त दृष्टिकोण से भक्ति, योग और कर्म के दार्शनिक पहलुओं पर चर्चा करता है।
                ७. इसमें 'देवी गीता' शामिल है, जो स्वयं भगवती द्वारा दिया गया एक गहन दार्शनिक उपदेश है।
                ८. बीज मंत्रों के महत्व और यंत्र पूजा की सूक्ष्म प्रक्रिया को समझाता है।
                ९. माता की सृजनात्मक ऊर्जा (शक्ति) से ब्रह्मांड के विकास और संहार का वर्णन करता है।
                १०. शाक्त मार्ग के साधकों और भक्तों के लिए इसे सर्वोच्च प्रमाण और ग्रंथ माना जाता है।
            """.trimIndent()
                    ),
                    ScriptureNode(
                        titleEn = "Ganesha Purana",
                        titleHi = "गणेश पुराण",
                        summaryEn = "The Wisdom of the Elephant-Headed Lord",
                        detailsEn = """
                1. Focuses on the legends, worship, and supreme divinity of Lord Ganesha as the Absolute.
                2. Divided into two main sections: Upasanakhanda (worship) and Kridakhanda (divine play).
                3. Describes the eight main incarnations of Ganesha taken to destroy various demonic forces.
                4. Explains that Ganesha is the 'Omkara' and the first deity to be worshipped in any ritual.
                5. Details the 'Ganesha Sahasranama' (1000 names) and the deep meaning behind each attribute.
                6. Narrates stories of his immense wisdom, the loss of his head, and his family life.
                7. Discusses the methods of Ganesha Chaturthi worship and the merit of specific vows (Vratas).
                8. Identifies Ganesha as the ruler of the Muladhara chakra in the human subtle body.
                9. Teaches the path of devotion as a primary means to remove all internal and external obstacles.
                10. Proclaims that meditation on Ganesha's form leads to the realization of pure consciousness.
            """.trimIndent(),
                        detailsHi = """
                १. भगवान गणेश की कथाओं, पूजा और उनकी सर्वोच्च दिव्यता पर केंद्रित प्रमुख ग्रंथ।
                २. दो मुख्य भागों में विभाजित है: उपासनाखंड (पूजा विधि) और क्रीडाखंड (दिव्य लीलाएं)।
                ३. विभिन्न आसुरी शक्तियों के विनाश के लिए गणेश द्वारा लिए गए आठ मुख्य अवतारों का वर्णन।
                ४. समझाता है कि गणेश ही साक्षात 'ओंकार' हैं और किसी भी कार्य में पूजनीय प्रथम देवता हैं।
                ५. 'गणेश सहस्रनाम' और उनके प्रत्येक नाम के पीछे छिपे गूढ़ अर्थ का विवरण देता है।
                ६. उनकी अपार बुद्धि, मस्तक विच्छेदन के रहस्य और उनके पारिवारिक जीवन की कथाएं।
                ७. गणेश चतुर्थी पूजा की सटीक विधि और विशिष्ट व्रतों से मिलने वाले पुण्यों की चर्चा।
                ८. मानव सूक्ष्म शरीर में गणेश को मूलाधार चक्र के अधिष्ठाता के रूप में पहचानता है।
                ९. सभी आंतरिक और बाहरी बाधाओं को दूर करने के लिए भक्ति के मार्ग को सर्वोत्तम बताता है।
                १०. उद्घोष करता है कि गणेश के स्वरूप का ध्यान शुद्ध चेतना और सत्य के साक्षात्कार की ओर ले जाता है।
            """.trimIndent()
                    ),

                    ScriptureNode(
                        titleEn = "Shaiva Agamas",
                        titleHi = "शैव आगम",
                        summaryEn = "Rituals and Philosophy of Shiva",
                        detailsEn = """
                1. A collection of 28 fundamental texts (Mula Agamas) guiding the Shaiva tradition.
                2. Divided into four padas: Vidya (knowledge), Yoga, Kriya (ritual), and Charya (conduct).
                3. Details the technical rules for building Shiva temples based on sacred geometry and Vastu.
                4. Explains the process of icon-making (Shilpa Shastra) and deity installation (Pratishtha).
                5. Provides precise instructions for daily worship, seasonal festivals, and priestly conduct.
                6. Details the philosophy of Shaiva Siddhanta: Pati (Lord), Pashu (Soul), and Pasha (Bond).
                7. Teaches the use of specific mudras, mantras, and mandalas in the worship of Lord Shiva.
                8. Describes the rites of initiation (Diksha) that purify the soul for final liberation.
                9. Covers the science of breath (Pranayama) and meditation on the five faces of Shiva.
                10. Bridges the gap between abstract Vedic truth and the tangible temple experience.
            """.trimIndent(),
                        detailsHi = """
                १. शैव परंपरा का मार्गदर्शन करने वाले २८ मौलिक ग्रंथों (मूल आगम) का महान संग्रह।
                २. चार पादों में विभाजित: विद्या (ज्ञान), योग, क्रिया (कर्मकांड) और चर्या (आचरण)।
                ३. पवित्र ज्यामिति और वास्तु के आधार पर शिव मंदिरों के निर्माण के तकनीकी नियमों का विवरण।
                ४. मूर्ति निर्माण (शिल्प शास्त्र) और विग्रह की प्राण-प्रतिष्ठा की सूक्ष्म प्रक्रिया को समझाता है।
                ५. दैनिक पूजा, विशेष उत्सवों और पुजारियों के आचरण के लिए सटीक निर्देश प्रदान करता है।
                ६. शैव सिद्धांत के दर्शन: पति (ईश्वर), पशु (जीवात्मा) और पाश (बंधन) की विस्तृत व्याख्या।
                ७. भगवान शिव की पूजा में विशिष्ट मुद्राओं, मंत्रों और तंत्रोक्त मंडलों के उपयोग की शिक्षा।
                ८. दीक्षा के उन पवित्र संस्कारों का वर्णन करता है जो मुक्ति के लिए आत्मा को शुद्ध करते हैं।
                ९. श्वास विज्ञान (प्राणायाम) और शिव के पांच मुखों (पञ्चब्रह्म) पर ध्यान की विधियां।
                १०. अमूर्त वैदिक सत्य और प्रत्यक्ष मंदिर अनुभव के बीच एक सशक्त सेतु का कार्य करता है।
            """.trimIndent()
                    ),
                    ScriptureNode(
                        titleEn = "Vaishnava Agamas",
                        titleHi = "वैष्णव आगम",
                        summaryEn = "The System of Vishnu Worship",
                        detailsEn = """
                1. Primarily categorized into the Pancharatra and Vaikhanasa systems of worship.
                2. Pancharatra describes the five aspects of God (Vyuha) for cosmic creation and grace.
                3. Focuses on 'Archa-avatara'—the belief that God genuinely inhabits the temple icon.
                4. Provides elaborate guidelines for the construction and maintenance of Vishnu temples.
                5. Details the procedures for Sudarshana Homa and the installation of the Sudarshana Chakra.
                6. Outlines the daily routine of the temple, from waking the Lord to the final night rest.
                7. Explains the significance of the Urdhva Pundra (Tilak) and various holy Vaishnava marks.
                8. Teaches the philosophy of complete surrender (Prapatti) to Lord Narayana.
                9. Describes the spiritual symbolism of Vishnu's ornaments, weapons, and divine vehicle.
                10. Ensures that the aesthetics and rituals of the temple invoke a sense of the Vaikuntha realm.
            """.trimIndent(),
                        detailsHi = """
                १. मुख्य रूप से 'पाञ्चरात्र' और 'वैखानस' प्रणालियों में वर्गीकृत विष्णु उपासना के ग्रंथ।
                २. पाञ्चरात्र ब्रह्मांडीय सृजन और अनुग्रह के लिए भगवान के पांच रूपों (व्यूह) का वर्णन करता है।
                ३. 'अर्चा-अवतार' पर केंद्रित—यह विश्वास कि भगवान वास्तव में मंदिर की मूर्ति में साक्षात निवास करते हैं।
                ४. विष्णु और कृष्ण मंदिरों के निर्माण, स्थापत्य और उनके रखरखाव के लिए विस्तृत दिशा-निर्देश।
                ५. सुदर्शन होम और सुदर्शन चक्र की स्थापना की विशिष्ट प्रक्रियाओं का शास्त्रोक्त विवरण।
                ६. मंदिर की दैनिक दिनचर्या—भगवान के जागरण से लेकर शयन तक की पवित्र रूपरेखा।
                ७. ऊर्ध्व पुंड्र (तिलक) और विभिन्न वैष्णव चिन्हों के आध्यात्मिक महत्व की व्याख्या।
                ८. भगवान नारायण के प्रति पूर्ण शरणागति (प्रपत्ति) के महान दर्शन की शिक्षा प्रदान करता है।
                ९. विष्णु के दिव्य आभूषणों, अस्त्रों और उनके वाहन गरुड़ की प्रतीकात्मकता का वर्णन।
                १०. यह सुनिश्चित करता है कि मंदिर के सौंदर्य और अनुष्ठान भक्त को वैकुंठ धाम की अनुभूति कराएं।
            """.trimIndent()
                    ),

                    ScriptureNode(
                        titleEn = "Tantras",
                        titleHi = "तंत्र",
                        summaryEn = "Esoteric Practices and Meditations",
                        detailsEn = """
                1. Esoteric texts focusing on the practical application of divine energy within the body.
                2. Centered on the awakening of the Kundalini energy at the base of the spinal column.
                3. Details the system of the seven Chakras and the purification of the psychic Nadis.
                4. Explains the use of Yantras (geometrical diagrams) as powerful tools for concentration.
                5. Focuses on the power of Sound (Mantra) to alter human consciousness and reality.
                6. Discusses the union of Shiva (Consciousness) and Shakti (Energy) as the ultimate goal.
                7. Contains both external rituals (Bahyayaga) and internal visualizations (Antaryaga).
                8. Teaches methods to transform mundane desires into spiritual liberation (Moksha).
                9. Describes the different 'Viras' (heroes) and levels of spiritual practitioners in the path.
                10. Provides a direct, experience-based path to enlightenment beyond mere theoretical study.
            """.trimIndent(),
                        detailsHi = """
                १. शरीर के भीतर दिव्य ऊर्जा के व्यावहारिक अनुप्रयोग पर केंद्रित रहस्यमयी गूढ़ ग्रंथ।
                २. रीढ़ की हड्डी के आधार पर सुप्त 'कुंडलिनी' शक्ति के जागरण और आरोहण पर केंद्रित।
                ३. सात चक्रों की प्रणाली और सूक्ष्म नाड़ियों की शुद्धि का वैज्ञानिक विवरण देता है।
                ४. एकाग्रता के शक्तिशाली उपकरण के रूप में यंत्रों (ज्यामितीय रेखाचित्रों) के उपयोग की व्याख्या।
                ५. चेतना और वास्तविकता को रूपांतरित करने के लिए ध्वनि (मंत्र) की शक्ति पर विशेष बल।
                ६. शिव (शुद्ध चेतना) और शक्ति (दिव्य ऊर्जा) के मिलन को ही अंतिम लक्ष्य मानता है।
                ७. इसमें बाहरी अनुष्ठान (बाह्ययाग) और गहन आंतरिक दृश्यीकरण (अंतर्याग) दोनों शामिल हैं।
                ८. सांसारिक इच्छाओं को आध्यात्मिक मुक्ति (मोक्ष) में बदलने की अनूठी विधियां सिखाता है।
                ९. इस मार्ग के विभिन्न साधकों के स्तरों और 'वीर' भाव की साधना का वर्णन करता है।
                १०. केवल सैद्धांतिक अध्ययन से परे, आत्मज्ञान के लिए एक सीधा और अनुभव-आधारित मार्ग प्रदान करता है।
            """.trimIndent()
                    )
                )
            )
            )
        )

}