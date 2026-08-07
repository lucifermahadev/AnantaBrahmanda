package com.brahmanda.ui.screens.hindicounting

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import com.brahmanda.R
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController

// =====================================================
// 1. THEME & COLORS (Vedic Mathematics Theme)
// =====================================================

private val VoidBlack = Color(0xFF0D0D0D)
private val VedicGold = Color(0xFFFFD700)
private val Saffron = Color(0xFFFF6F00)
private val MathBlue = Color(0xFF2962FF)
private val TextWhite = Color(0xFFEEEEEE)
private val TextDim = Color(0xFFAAAAAA)
private val CardDark = Color(0xFF1E1E1E)
private val MainBg = Color.White
private val CardBg = Color(0xFFF5F5F5)        // Very light gray for cards
private val VedicOrange = Color(0xFFE65100)   // Deep Orange/Bronze for accents
private val TextBlack = Color(0xFF212121)
private val TextGray = Color(0xFF616161)
private val BorderColor = Color(0xFFE0E0E0)

// =====================================================
// 2. DATA MODELS
// =====================================================

enum class NumberScale(val label: String, val color: Color) {
    BASIC("Vyavaharika (Daily Use)", Color(0xFF4CAF50)),
    ASTRONOMICAL("Khagoliya (Astronomical)", MathBlue),
    COSMIC("Brahmandiya (Cosmic)", Color(0xFFAB47BC)),
    DIVINE("Daivi (Infinite/Divine)", VedicGold)
}

data class CountingEntry(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val power: String, // e.g., "10^7"
    val scale: NumberScale,
    val translation: String,
    val detailsEn: String,
    val detailsHi: String
)

// =====================================================
// 3. REPOSITORY (0 TO 47 - EXPANDED)
// =====================================================
private val countingList = listOf(
    // --- 0. SHUNYA ---
    CountingEntry(
        id = 0, nameEn = "Shunya", nameHi = "शून्य", power = "0", scale = NumberScale.BASIC,
        translation = "Zero / Void",
        detailsEn = """
            • Shunya is India's greatest gift to mathematics. It is not merely 'nothingness', but the potential for 'wholeness' (Purna).
            • In Vedic philosophy, Shunya represents the void (Akasha) from which all creation springs.
            • Discovered by ancient mathematicians like Pingala (in Chanda-sutra) and later formalized by Aryabhata and Brahmagupta.
            • Without Shunya, the decimal place-value system would not exist, making modern science impossible.
            • In spiritual terms, it represents the state of Nirvana or Moksha—emptiness of ego.
            • The symbol of a circle (Bindu) represents the cycle of time and the universe.
            • "Om Purnamadah Purnamidam..." (From the Whole comes the Whole) reflects the philosophy of Zero and Infinity.
            • It serves as a placeholder that gives value to other digits (e.g., 1 vs 10).
            • It is the bridge between the unmanifest (Avyakta) and the manifest (Vyakta).
            • It is the neutral balance point between positive and negative forces.
        """.trimIndent(),
        detailsHi = """
            • शून्य गणित को भारत की सबसे बड़ी देन है। यह केवल 'कुछ नहीं' नहीं है, बल्कि 'पूर्णता' की संभावना है।
            • वैदिक दर्शन में, शून्य उस आकाश (रिक्तता) का प्रतिनिधित्व करता है जिससे सारी सृष्टि उत्पन्न होती है।
            • इसकी खोज पिंगला (छन्द-सूत्र में) जैसे प्राचीन गणितज्ञों ने की थी और बाद में आर्यभट्ट और ब्रह्मगुप्त ने इसे औपचारिक रूप दिया।
            • शून्य के बिना, दशमलव स्थानीय मान प्रणाली का अस्तित्व नहीं होता, जिससे आधुनिक विज्ञान असंभव हो जाता।
            • आध्यात्मिक रूप से, यह निर्वाण या मोक्ष की स्थिति का प्रतिनिधित्व करता है—अहंकार की शून्यता।
            • वृत्त (बिंदु) का प्रतीक समय और ब्रह्मांड के चक्र का प्रतिनिधित्व करता है।
            • "ॐ पूर्णमदः पूर्णमिदं..." (पूर्ण से पूर्ण ही निकलता है) शून्य और अनंत के दर्शन को दर्शाता है।
            • यह एक स्थान-धारक के रूप में कार्य करता है जो अन्य अंकों को मूल्य देता है (जैसे, १ बनाम १०)।
            • यह अव्यक्त और व्यक्त के बीच का सेतु है।
            • यह सकारात्मक और नकारात्मक शक्तियों के बीच का तटस्थ संतुलन बिंदु है।
        """.trimIndent()
    ),

    // --- 1. EK ---
    CountingEntry(
        id = 1, nameEn = "Ek", nameHi = "एक", power = "10⁰", scale = NumberScale.BASIC,
        translation = "One / Unity",
        detailsEn = """
            • Represents the ultimate singularity, the Brahman, or the Supreme Truth (Ekam Sat).
            • In the decimal system, it is the first counting unit.
            • "Ekam Evadvitiyam" (There is only One, without a second) is a famous Upanishadic statement.
            • It symbolizes the soul (Atman) which is indivisible.
            • In astronomy, it represents the Sun (Surya), which is the single source of light for the solar system.
            • Mathematically, it is the identity element for multiplication.
            • It is the seed from which all other numbers grow.
            • In numerology, counting starts here, representing new beginnings and leadership.
            • In the Rig Veda, creation begins from the One.
            • It represents the unity underlying the diversity of the universe.
        """.trimIndent(),
        detailsHi = """
            • यह परम एकत्व, ब्रह्म, या परम सत्य (एकम सत्) का प्रतिनिधित्व करता है।
            • दशमलव प्रणाली में, यह पहली गणना इकाई है।
            • "एकम एवाद्वितीयम्" (केवल एक ही है, दूसरा नहीं) एक प्रसिद्ध उपनिषद कथन है।
            • यह आत्मा का प्रतीक है जो अविभाज्य है।
            • खगोल विज्ञान में, यह सूर्य का प्रतिनिधित्व करता है, जो सौर मंडल के लिए प्रकाश का एकमात्र स्रोत है।
            • गणितीय रूप से, यह गुणन के लिए पहचान तत्व है।
            • यह वह बीज है जिससे अन्य सभी संख्याएँ बढ़ती हैं।
            • अंकशास्त्र में, गणना यहीं से शुरू होती है, जो नई शुरुआत और नेतृत्व का प्रतिनिधित्व करती है।
            • ऋग्वेद में, सृष्टि की शुरुआत एक से होती है।
            • यह ब्रह्मांड की विविधता में अंतर्निहित एकता का प्रतिनिधित्व करता है।
        """.trimIndent()
    ),

    // --- 2. DAS ---
    CountingEntry(
        id = 2, nameEn = "Das", nameHi = "दस", power = "10¹", scale = NumberScale.BASIC,
        translation = "Ten",
        detailsEn = """
            • The base of the decimal system (Dashamlav).
            • Represents the 10 directions (Dikpalas): 4 cardinal, 4 ordinal, Up, and Down.
            • The 10 Avatars of Lord Vishnu (Dashavatar) are a key concept in Hinduism.
            • Ravana is known as Dashanana (The one with 10 heads), symbolizing mastery over 4 Vedas and 6 Shastras.
            • There are 10 Mahavidyas (Forms of the Goddess).
            • In Yoga, there are 10 senses (5 Jnanendriyas + 5 Karmendriyas).
            • The number 10 signifies completeness in a cycle before moving to the next level.
            • In the Mahabharata, the war lasted 18 days, but the preparation involved multiples of 10.
            • It bridges the single digits to the double digits.
            • A 'Decade' is a standard measure of historical time.
        """.trimIndent(),
        detailsHi = """
            • दशमलव प्रणाली का आधार।
            • १० दिशाओं (दिकपाल) का प्रतिनिधित्व करता है: ४ मुख्य, ४ कोणीय, ऊपर और नीचे।
            • भगवान विष्णु के १० अवतार (दशावतार) हिंदू धर्म में एक प्रमुख अवधारणा हैं।
            • रावण को दशानन (१० सिर वाला) कहा जाता है, जो ४ वेदों और ६ शास्त्रों पर प्रभुत्व का प्रतीक है।
            • १० महाविद्याएं (देवी के रूप) हैं।
            • योग में, १० इंद्रियां हैं (५ ज्ञानेंद्रियां + ५ कर्मेंद्रियां)।
            • संख्या १० अगले स्तर पर जाने से पहले एक चक्र में पूर्णता को दर्शाती है।
            • महाभारत में, युद्ध १८ दिनों तक चला, लेकिन तैयारी में १० के गुणक शामिल थे।
            • यह एकल अंकों को दोहरे अंकों से जोड़ता है।
            • 'दशक' ऐतिहासिक समय का एक मानक माप है।
        """.trimIndent()
    ),

    // --- 3. SAU ---
    CountingEntry(
        id = 3, nameEn = "Shatam (Sau)", nameHi = "शतम् (सौ)", power = "10²", scale = NumberScale.BASIC,
        translation = "Hundred",
        detailsEn = """
            • A 'Shatam' represents a full lifespan in Vedic prayers ("Jivema Sharadah Shatam" - May we live 100 autumns).
            • The Kauravas in the Mahabharata were 100 brothers.
            • A 'Shatak' is a standard milestone in various fields, implying perfection or century.
            • Satarupa was the first woman, implying 'Hundred Forms'.
            • In rituals, Shatarudra or Shatachandi Yagnas involve 100 recitations.
            • Brahma's lifespan is 100 'Brahma Years' (Maha-Kalpa).
            • It signifies a large quantity in common parlance.
            • The 100th Ashvamedha Yajna creates a threat to Indra's throne.
            • It is the first three-digit number, representing the expansion of the self.
            • In currency and mathematics, it is a fundamental breakpoint (Percentage).
        """.trimIndent(),
        detailsHi = """
            • 'शतम्' वैदिक प्रार्थनाओं में पूर्ण जीवन काल का प्रतिनिधित्व करता है ("जीवेम शरदः शतम्" - हम १०० शरद ऋतुओं तक जीवित रहें)।
            • महाभारत में कौरव १०० भाई थे।
            • 'शतक' विभिन्न क्षेत्रों में एक मानक मील का पत्थर है, जिसका अर्थ पूर्णता या सदी है।
            • शतरूपा पहली महिला थीं, जिसका अर्थ है 'सौ रूप'।
            • अनुष्ठानों में, शतरुद्र या शतचंडी यज्ञ में १०० पाठ शामिल होते हैं।
            • ब्रह्मा का जीवनकाल १०० 'ब्रह्मा वर्ष' (महाकल्प) है।
            • यह आम बोलचाल में बड़ी मात्रा का प्रतीक है।
            • १००वां अश्वमेध यज्ञ इंद्र के सिंहासन के लिए खतरा पैदा करता है।
            • यह पहली तीन अंकों की संख्या है, जो स्वयं के विस्तार का प्रतिनिधित्व करती है।
            • मुद्रा और गणित में, यह एक मौलिक पड़ाव (प्रतिशत) है।
        """.trimIndent()
    ),

    // --- 4. HAZAAR ---
    CountingEntry(
        id = 4, nameEn = "Sahasram (Hazaar)", nameHi = "सहस्रम् (हज़ार)", power = "10³", scale = NumberScale.BASIC,
        translation = "Thousand",
        detailsEn = """
            • Sahasra signifies 'innumerable' or 'infinite' in poetic Sanskrit, though technically 1,000.
            • Lord Vishnu is praised in the 'Vishnu Sahasranama' (1000 names of Vishnu).
            • The 'Sahasrara Chakra' in Yoga is the thousand-petaled lotus at the crown of the head.
            • Arjuna is known as 'Sahasra-bahu' (Thousand-armed) in some contexts.
            • Indra is called 'Sahasraksha' (The thousand-eyed one).
            • In the Vedas, the Purusha Sukta describes the Cosmic Being as having 1,000 heads and feet.
            • It represents the leap from individual/village life to city/kingdom scale.
            • A standard unit for army divisions in ancient times.
            • The number symbolizes a multitude or a great collection.
            • In financial terms, it is the base for 'Kilo'.
        """.trimIndent(),
        detailsHi = """
            • सहस्र का अर्थ काव्यात्मक संस्कृत में 'असंख्य' या 'अनंत' है, हालाँकि तकनीकी रूप से यह १,००० है।
            • भगवान विष्णु की स्तुति 'विष्णु सहस्रनाम' (विष्णु के १००० नाम) में की गई है।
            • योग में 'सहस्रार चक्र' सिर के मुकुट पर स्थित हजार पंखुड़ियों वाला कमल है।
            • अर्जुन को कुछ संदर्भों में 'सहस्रबाहु' (हजार भुजाओं वाला) के नाम से जाना जाता है।
            • इंद्र को 'सहस्राक्ष' (हजार आंखों वाला) कहा जाता है।
            • वेदों में, पुरुष सूक्त ब्रह्मांडीय पुरुष का वर्णन १००० सिर और पैरों वाले के रूप में करता है।
            • यह व्यक्ति/गाँव के जीवन से शहर/राज्य के पैमाने तक की छलांग का प्रतिनिधित्व करता है।
            • प्राचीन काल में सेना की टुकड़ियों के लिए एक मानक इकाई।
            • यह संख्या भीड़ या महान संग्रह का प्रतीक है।
            • वित्तीय शब्दों में, यह 'किलो' का आधार है।
        """.trimIndent()
    ),

    // --- 5. DAS HAZAAR (Ayuta) ---
    CountingEntry(
        id = 5, nameEn = "Ayuta (Das Hazaar)", nameHi = "अयुत (दस हज़ार)", power = "10⁴", scale = NumberScale.BASIC,
        translation = "Ten Thousand",
        detailsEn = """
            • Traditionally called 'Ayuta' in Sanskrit.
            • Equivalent to the Greek 'Myriad'.
            • In the Ramayana, King Dasharatha performed sacrifices involving Ayutas of cows.
            • In ancient warfare, this was the size of a specific division of infantry.
            • It represents the bridge between a town and a metropolis in ancient demographics.
            • 10,000 is a significant milestone in chanting; 'Ayuta Japa' provides specific siddhis.
            • The recitation of the Gayatri Mantra 10,000 times is considered a 'Purascharana'.
            • Geometrically, it represents a vast expansion of the base 10 system.
            • It is the count of years often attributed to the rule of ancient kings like Rama (11,000 years).
            • Used to describe large distances in Yojanas in Puranic geography.
        """.trimIndent(),
        detailsHi = """
            • संस्कृत में पारंपरिक रूप से इसे 'अयुत' कहा जाता है।
            • ग्रीक 'मिरियड' के बराबर।
            • रामायण में, राजा दशरथ ने अयुत गायों के दान के साथ यज्ञ किए।
            • प्राचीन युद्ध में, यह पैदल सेना की एक विशिष्ट टुकड़ी का आकार था।
            • यह प्राचीन जनसांख्यिकी में एक शहर और एक महानगर के बीच के पुल का प्रतिनिधित्व करता है।
            • १०,००० मंत्र जाप में एक महत्वपूर्ण मील का पत्थर है; 'अयुत जाप' विशिष्ट सिद्धियाँ प्रदान करता है।
            • गायत्री मंत्र का १०,००० बार जाप 'पुरश्चरण' माना जाता है।
            • ज्यामितीय रूप से, यह आधार १० प्रणाली के विशाल विस्तार का प्रतिनिधित्व करता है।
            • यह अक्सर राम (११,००० वर्ष) जैसे प्राचीन राजाओं के शासन के लिए जिम्मेदार वर्षों की गिनती है।
            • पौराणिक भूगोल में योजन में बड़ी दूरी का वर्णन करने के लिए उपयोग किया जाता है।
        """.trimIndent()
    ),

    // --- 6. LAKH (Laksha) ---
    CountingEntry(
        id = 6, nameEn = "Laksha (Lakh)", nameHi = "लक्ष (लाख)", power = "10⁵", scale = NumberScale.BASIC,
        translation = "Hundred Thousand",
        detailsEn = """
            • The term 'Laksha' means a mark or a target (Lakshya).
            • It is the first distinct unit in the Indian numbering system not found in the West.
            • In the Ramayana, King Dasharatha ruled for 60,000 years (often interpreted as 60 Lakh moments).
            • The 'Lakshagraha' (House of Lac) in Mahabharata is phonetically related.
            • 84 Lakh (8.4 million) is the number of species (Yonis) a soul must pass through before human birth.
            • It represents a substantial fortune in traditional Indian economics.
            • Used extensively in counting army units (e.g., one division of elephants).
            • Often used to express a large but countable quantity.
            • In chanting, a 'Laksha Japa' (100,000 chants) is a major spiritual undertaking.
            • It is written as 1,00,000.
        """.trimIndent(),
        detailsHi = """
            • 'लक्ष' शब्द का अर्थ है निशान या लक्ष्य।
            • यह भारतीय संख्या प्रणाली में पहली विशिष्ट इकाई है जो पश्चिम में नहीं पाई जाती।
            • रामायण में, राजा दशरथ ने ६०,००० वर्षों (अक्सर ६० लाख क्षणों के रूप में व्याख्या की जाती है) तक शासन किया।
            • महाभारत में 'लाक्षागृह' (लाख का घर) ध्वन्यात्मक रूप से संबंधित है।
            • ८४ लाख योनियाँ वे प्रजातियाँ हैं जिनसे गुजरकर आत्मा को मानव जन्म मिलता है।
            • यह पारंपरिक भारतीय अर्थशास्त्र में एक पर्याप्त संपत्ति का प्रतिनिधित्व करता है।
            • सेना की इकाइयों (जैसे, हाथियों की एक टुकड़ी) की गिनती में बड़े पैमाने पर उपयोग किया जाता है।
            • अक्सर एक बड़ी लेकिन गिनने योग्य मात्रा व्यक्त करने के लिए उपयोग किया जाता है।
            • मंत्र जाप में, 'लक्ष जाप' (१,००,००० जाप) एक बड़ा आध्यात्मिक उपक्रम है।
            • इसे १,००,००० के रूप में लिखा जाता है।
        """.trimIndent()
    ),

    // --- 7. DAS LAKH (Prayuta) ---
    CountingEntry(
        id = 7, nameEn = "Prayuta (Das Lakh)", nameHi = "प्रयुत (दस लाख)", power = "10⁶", scale = NumberScale.BASIC,
        translation = "Million",
        detailsEn = """
            • Known in Sanskrit as 'Prayuta'.
            • Equivalent to the modern 'Million'.
            • In the Vedas, numbers often jump from Ayuta (10k) to Prayuta (1M).
            • Used to describe the population of large ancient cities like Ayodhya.
            • In the Mahabharata, the casualty counts were often cited in Prayutas.
            • It represents a million units, a standard measure for large-scale logistics.
            • Astronomically, it starts to cover the distances between nearby celestial bodies.
            • It signifies a 'million-fold' return on good karma in some scriptures.
            • In modern India, it is simply called 'Das Lakh'.
            • Written as 10,00,000.
        """.trimIndent(),
        detailsHi = """
            • संस्कृत में इसे 'प्रयुत' के नाम से जाना जाता है।
            • आधुनिक 'मिलियन' के बराबर।
            • वेदों में, संख्याएँ अक्सर अयुत (१०k) से प्रयुत (१M) तक छलांग लगाती हैं।
            • अयोध्या जैसे बड़े प्राचीन शहरों की जनसंख्या का वर्णन करने के लिए उपयोग किया जाता है।
            • महाभारत में, हताहतों की संख्या अक्सर प्रयुत में उद्धृत की जाती थी।
            • यह एक मिलियन इकाइयों का प्रतिनिधित्व करता है, जो बड़े पैमाने पर रसद के लिए एक मानक माप है।
            • खगोलीय रूप से, यह पास के आकाशीय पिंडों के बीच की दूरी को कवर करना शुरू करता है।
            • यह कुछ शास्त्रों में अच्छे कर्म पर 'मिलियन गुना' वापसी का प्रतीक है।
            • आधुनिक भारत में, इसे बस 'दस लाख' कहा जाता है।
            • इसे १०,००,००० के रूप में लिखा जाता है।
        """.trimIndent()
    ),

    // --- 8. CRORE (Koti) ---
    CountingEntry(
        id = 8, nameEn = "Koti (Crore)", nameHi = "कोटि (करोड़)", power = "10⁷", scale = NumberScale.BASIC,
        translation = "Ten Million",
        detailsEn = """
            • 'Koti' means a peak, a corner, or 10 Million.
            • The phrase "33 Koti Devas" implies 33 Supreme Types, but mathematically means 1 Crore.
            • It is the highest single-word number used in daily financial parlance in India.
            • A 'Koti-pati' represents extreme wealth.
            • In astronomy, distances to planets were often estimated in Kotis of Yojanas.
            • The Ramayana mentions armies in 'Koti' to describe their sheer size.
            • Written as 1,00,00,000.
            • It serves as a mental limit for common counting; beyond this, numbers become astronomical.
            • In ancient warfare, an Akshauhini army had numbers reaching into lakhs, but casualties were in Crores.
            • It symbolizes the peak of the mundane numbering system.
        """.trimIndent(),
        detailsHi = """
            • 'कोटि' का अर्थ है शिखर, कोना, या १ करोड़।
            • "३३ कोटि देवता" वाक्यांश का अर्थ ३३ सर्वोच्च प्रकार है, लेकिन गणितीय रूप से इसका अर्थ १ करोड़ है।
            • यह भारत में दैनिक वित्तीय बोलचाल में उपयोग की जाने वाली सर्वोच्च एक-शब्द संख्या है।
            • 'कोटि-पति' अत्यधिक धन का प्रतिनिधित्व करता है।
            • खगोल विज्ञान में, ग्रहों की दूरी अक्सर योजन के करोड़ों में अनुमानित की जाती थी।
            • रामायण में सेनाओं के विशाल आकार का वर्णन करने के लिए 'कोटि' का उल्लेख किया गया है।
            • इसे १,००,००,००० के रूप में लिखा जाता है।
            • यह सामान्य गिनती के लिए एक मानसिक सीमा के रूप में कार्य करता है; इसके आगे, संख्याएँ खगोलीय हो जाती हैं।
            • प्राचीन युद्ध में, एक अक्षौहिणी सेना की संख्या लाखों में होती थी, लेकिन हताहत करोड़ों में होते थे।
            • यह सांसारिक संख्या प्रणाली के शिखर का प्रतीक है।
            """.trimIndent()
    ),

    // --- 9. DAS CRORE (Dasha Koti) ---
    CountingEntry(
        id = 9, nameEn = "Dasha Koti", nameHi = "दश कोटि (दस करोड़)", power = "10⁸", scale = NumberScale.BASIC,
        translation = "Hundred Million",
        detailsEn = """
            • Represents 10 Crores.
            • In the Puranic time scales, Brahma's day is often broken down into multiples of such numbers.
            • It is a bridge to the astronomical 'Arab' (Billion).
            • Used in the accounting of large empires like the Mauryan or Gupta empires.
            • In modern terms, it is 100 Million.
            • Often used to describe the count of secondary celestial beings (Upadevas).
            • Written as 10,00,00,000.
            • In the context of Yugas, 4.32 x 10^6 is a Mahayuga, but 10^8 starts entering the realm of Manvantara durations (approx 30 crore years).
            • It signifies a magnitude that requires organized state machinery to count.
            • A standard unit for national population in smaller countries.
        """.trimIndent(),
        detailsHi = """
            • १० करोड़ का प्रतिनिधित्व करता है।
            • पौराणिक समय के पैमानों में, ब्रह्मा के दिन को अक्सर ऐसी संख्याओं के गुणकों में तोड़ा जाता है।
            • यह खगोलीय 'अरब' (बिलियन) का पुल है।
            • मौर्य या गुप्त साम्राज्य जैसे बड़े साम्राज्यों के लेखांकन में उपयोग किया जाता है।
            • आधुनिक शब्दों में, यह १०० मिलियन है।
            • अक्सर द्वितीयक खगोलीय पिंडों (उपदेवों) की गिनती का वर्णन करने के लिए उपयोग किया जाता है।
            • इसे १०,००,००,००० के रूप में लिखा जाता है।
            • युगों के संदर्भ में, ४.३२ x १०^६ एक महायुग है, लेकिन १०^८ मन्वंतर की अवधि (लगभग ३० करोड़ वर्ष) के दायरे में प्रवेश करना शुरू कर देता है।
            • यह एक ऐसे परिमाण को दर्शाता है जिसे गिनने के लिए संगठित राज्य मशीनरी की आवश्यकता होती है।
            • छोटे देशों में राष्ट्रीय जनसंख्या के लिए एक मानक इकाई।
        """.trimIndent()
    ),

    // --- 10. ARAB (Arbuda) ---
    CountingEntry(
        id = 10, nameEn = "Arbuda (Arab)", nameHi = "अर्वुद (अरब)", power = "10⁹", scale = NumberScale.ASTRONOMICAL,
        translation = "Billion",
        detailsEn = """
            • One Hundred Crores make one Arab (Arbuda).
            • Equivalent to the modern 'Billion'.
            • Mentioned in the Yajur Veda and Ramayana Yuddha Kanda to count Sugriva's Vanara army.
            • It represents a number beyond the counting of heads, usually for stars or sand particles.
            • In modern India, it is still used in high-level government budgets.
            • The term 'Arbuda' also implies a tumor or a massive swelling, referencing the size.
            • Ancient Indians dealt with these numbers fluently when discussing cosmic ages.
            • It is the gateway to astronomical calculations.
            • Represents the population of the entire world in modern terms.
            • 1,00,00,00,000.
        """.trimIndent(),
        detailsHi = """
            • सौ करोड़ मिलकर एक अरब (अर्वुद) बनाते हैं।
            • आधुनिक 'बिलियन' के बराबर।
            • सुग्रीव की वानर सेना को गिनने के लिए यजुर्वेद और रामायण युद्ध कांड में इसका उल्लेख किया गया है।
            • यह सिरों की गिनती से परे एक संख्या का प्रतिनिधित्व करता है, आमतौर पर तारों या रेत के कणों के लिए।
            • आधुनिक भारत में, इसका उपयोग अभी भी उच्च स्तरीय सरकारी बजटों में किया जाता है।
            • 'अर्वुद' शब्द का अर्थ ट्यूमर या भारी सूजन भी है, जो आकार को संदर्भित करता है।
            • प्राचीन भारतीय ब्रह्मांडीय युगों पर चर्चा करते समय इन संख्याओं के साथ सहजता से व्यवहार करते थे।
            • यह खगोलीय गणनाओं का प्रवेश द्वार है।
            • आधुनिक शब्दों में पूरी दुनिया की आबादी का प्रतिनिधित्व करता है।
            • १,००,००,००,०००।
        """.trimIndent()
    ),// --- 11. KHARAB (Nyarbuda) ---
    CountingEntry(
        id = 11, nameEn = "Kharab (Nyarbuda)", nameHi = "खरब (न्यर्वुद)", power = "10¹¹", scale = NumberScale.ASTRONOMICAL,
        translation = "Hundred Billion",
        detailsEn = """
            • Represents 100 Billion (100 Arabs).
            • In the Vedic texts, it is often referred to as 'Nyarbuda'.
            • This number roughly corresponds to the number of stars in a typical galaxy.
            • In the Ramayana, the spy Shuka uses this term to describe the second wave of the Vanara army.
            • It is a standard measure for 'unimaginable wealth' in Indian folklore.
            • While 'Arab' (Billion) is the limit of modern financial counting, Kharab enters the realm of astronomical physics.
            • Used in calculating the distances of distant celestial bodies in Yojanas.
            • The prefix 'Khar' can imply harshness or vastness, symbolizing a number difficult to grasp.
            • In modern terms, it is written as 1,00,00,00,00,000.
            • It marks the point where human counting usually stops and divine counting begins.
        """.trimIndent(),
        detailsHi = """
            • १०० अरब (१०० बिलियन) का प्रतिनिधित्व करता है।
            • वैदिक ग्रंथों में इसे अक्सर 'न्यर्वुद' कहा जाता है।
            • यह संख्या मोटे तौर पर एक सामान्य आकाशगंगा में तारों की संख्या से मेल खाती है।
            • रामायण में, गुप्तचर शुक वानर सेना की दूसरी लहर का वर्णन करने के लिए इस शब्द का उपयोग करता है।
            • यह भारतीय लोककथाओं में 'अकल्पनीय धन' के लिए एक मानक उपाय है।
            • जबकि 'अरब' (बिलियन) आधुनिक वित्तीय गिनती की सीमा है, खरब खगोलीय भौतिकी के दायरे में प्रवेश करता है।
            • योजन में दूर के आकाशीय पिंडों की दूरी की गणना करने में उपयोग किया जाता है।
            • उपसर्ग 'खर' कठोरता या विशालता का संकेत दे सकता है, जो समझने में कठिन संख्या का प्रतीक है।
            • आधुनिक शब्दों में, इसे १,००,००,००,००,००० के रूप में लिखा जाता है।
            • यह उस बिंदु को चिह्नित करता है जहाँ मानवीय गिनती आमतौर पर रुक जाती है और दैवीय गिनती शुरू होती है।
        """.trimIndent()
    ),

    // --- 12. NEEL (Nikharva) ---
    CountingEntry(
        id = 12, nameEn = "Neel (Nikharva)", nameHi = "नील (निखर्व)", power = "10¹³", scale = NumberScale.ASTRONOMICAL,
        translation = "Ten Trillion",
        detailsEn = """
            • Represents 10 Trillion (100 Kharabs).
            • Often called 'Nikharva' in mathematical treatises like Lilavati.
            • The name 'Neel' is associated with the color blue, referencing the infinite blue sky or the deep ocean.
            • It is also the name of a specific sapphire gemstone (Indraneel), implying counting gems.
            • In the Ramayana, 'Neel' is also the name of a Monkey General, and this number described his specific legion.
            • It represents a quantity that covers the horizon like the blue sky.
            • Used to calculate the number of cells in the human body (approx 37 Trillion) in modern biology.
            • In the Puranas, it quantifies the number of living entities in specific sectors of the universe.
            • Written as 10,00,00,00,00,000.
            • It symbolizes counting the uncountable, like drops in a cloud.
        """.trimIndent(),
        detailsHi = """
            • १० ट्रिलियन (१०० खरब) का प्रतिनिधित्व करता है।
            • लीलावती जैसे गणितीय ग्रंथों में इसे अक्सर 'निखर्व' कहा जाता है।
            • 'नील' नाम का संबंध नीले रंग से है, जो अनंत नीले आकाश या गहरे समुद्र का संदर्भ देता है।
            • यह एक विशिष्ट नीलम रत्न (इंद्रनील) का भी नाम है, जिसका अर्थ है रत्नों की गिनती।
            • रामायण में, 'नील' एक वानर सेनापति का भी नाम है, और इस संख्या ने उनकी विशिष्ट टुकड़ी का वर्णन किया है।
            • यह एक ऐसी मात्रा का प्रतिनिधित्व करता है जो नीले आकाश की तरह क्षितिज को कवर करती है।
            • आधुनिक जीव विज्ञान में मानव शरीर में कोशिकाओं की संख्या (लगभग ३७ ट्रिलियन) की गणना करने के लिए उपयोग किया जाता है।
            • पुराणों में, यह ब्रह्मांड के विशिष्ट क्षेत्रों में जीवित प्राणियों की संख्या को निर्धारित करता है।
            • इसे १०,००,००,००,००,००० के रूप में लिखा जाता है।
            • यह अगणनीय को गिनने का प्रतीक है, जैसे बादल में बूंदें।
        """.trimIndent()
    ),

    // --- 13. PADMA ---
    CountingEntry(
        id = 13, nameEn = "Padma", nameHi = "पद्म", power = "10¹⁵", scale = NumberScale.ASTRONOMICAL,
        translation = "Quadrillion",
        detailsEn = """
            • Represents 1 Quadrillion (100 Neels).
            • 'Padma' means Lotus. The number signifies a quantity blooming outwards like a lotus flower.
            • It is one of the 9 Nidhis (Divine Treasures) of Kubera, the God of Wealth.
            • In the Mahabharata, the formation of the army was sometimes arranged in 'Padma Vyuha' (Lotus Formation).
            • Counting to this number was required for calculating the age of the Earth and planetary shifts.
            • It represents purity and expansion in Vedic numerology.
            • In the Valmiki Ramayana, counting the army reinforcements required terms like Padma.
            • It is 1 followed by 15 zeros.
            • In modern computing, this scale approaches the Peta-byte range.
            • It bridges the gap between material wealth and spiritual abundance.
        """.trimIndent(),
        detailsHi = """
            • १ क्वाड्रिलियन (१०० नील) का प्रतिनिधित्व करता है।
            • 'पद्म' का अर्थ है कमल। यह संख्या कमल के फूल की तरह बाहर की ओर खिलने वाली मात्रा को दर्शाती है।
            • यह धन के देवता कुबेर की ९ निधियों (दिव्य खजाने) में से एक है।
            • महाभारत में, सेना का गठन कभी-कभी 'पद्म व्यूह' (कमल संरचना) में व्यवस्थित किया जाता था।
            • पृथ्वी की आयु और ग्रहों के बदलाव की गणना के लिए इस संख्या तक गिनती आवश्यक थी।
            • यह वैदिक अंकशास्त्र में पवित्रता और विस्तार का प्रतिनिधित्व करता है।
            • वाल्मीकि रामायण में, सेना के सुदृढीकरण की गिनती के लिए पद्म जैसे शब्दों की आवश्यकता थी।
            • यह १ के बाद १५ शून्य है।
            • आधुनिक कंप्यूटिंग में, यह पैमाना पेटा-बाइट रेंज तक पहुंचता है।
            • यह भौतिक धन और आध्यात्मिक प्रचुरता के बीच की खाई को पाटता है।
        """.trimIndent()
    ),

    // --- 14. SHANKHA ---
    CountingEntry(
        id = 14, nameEn = "Shankha", nameHi = "शङ्ख", power = "10¹⁷", scale = NumberScale.ASTRONOMICAL,
        translation = "Hundred Quadrillion",
        detailsEn = """
            • Represents 100 Quadrillion (100 Padmas).
            • 'Shankha' means Conch Shell, a sacred object in Hinduism.
            • Like the grains of sand on a beach where conches are found, this number implies 'innumerable'.
            • It is another of Kubera's 9 treasures (Shankha Nidhi).
            • In the Yuddha Kanda of Ramayana, spies report that Ravana faces 'Shankha' numbers of enemies.
            • The sound of the Shankha represents Om, the primordial sound of creation.
            • Mathematically, it is 10 raised to the power of 17.
            • At this scale, we begin counting the atoms in a small object.
            • It signifies victory and auspicious beginnings.
            • In Puranic cosmology, it describes the population of the heavenly planets.
        """.trimIndent(),
        detailsHi = """
            • १०० क्वाड्रिलियन (१०० पद्म) का प्रतिनिधित्व करता है।
            • 'शंख' हिंदू धर्म में एक पवित्र वस्तु है।
            • समुद्र तट पर रेत के कणों की तरह जहाँ शंख पाए जाते हैं, इस संख्या का अर्थ 'असंख्य' है।
            • यह कुबेर की ९ निधियों में से एक और है (शंख निधि)।
            • रामायण के युद्ध कांड में, जासूस रिपोर्ट करते हैं कि रावण को 'शंख' संख्या में दुश्मनों का सामना करना पड़ रहा है।
            • शंख की ध्वनि ओम का प्रतिनिधित्व करती है, जो सृष्टि की आदिम ध्वनि है।
            • गणितीय रूप से, यह १० की घात १७ है।
            • इस पैमाने पर, हम एक छोटी वस्तु में परमाणुओं की गिनती शुरू करते हैं।
            • यह जीत और शुभ शुरुआत का प्रतीक है।
            • पौराणिक ब्रह्मांड विज्ञान में, यह स्वर्गीय ग्रहों की आबादी का वर्णन करता है।
        """.trimIndent()
    ),

    // --- 15. MAHA-SHANKHA ---
    CountingEntry(
        id = 15, nameEn = "Maha Shankha", nameHi = "महाशङ्ख", power = "10¹⁹", scale = NumberScale.ASTRONOMICAL,
        translation = "Ten Quintillion",
        detailsEn = """
            • Represents 10 Quintillion (100 Shankhas).
            • The prefix 'Maha' (Great) indicates a magnitude 100 times larger.
            • In some Tantric texts, the 'Maha Shankha' refers to the skull, symbolizing the container of the soul.
            • Mathematically, it is used to describe the immense span of time in smaller fractions (like atomic time).
            • It counts the total number of insects and microscopic life forms on Earth in Vedic biology.
            • The visualization is of a Great Conch blowing the sound of time.
            • In the Ramayana, it describes the reserves of the army that haven't even mobilized yet.
            • It approaches the number of grains of sand on the entire earth.
            • 1 followed by 19 zeros.
            • This is the upper limit of what can be physically visualized by the human mind.
        """.trimIndent(),
        detailsHi = """
            • १० क्विंटिलियन (१०० शंख) का प्रतिनिधित्व करता है।
            • उपसर्ग 'महा' (महान) १०० गुना बड़े परिमाण को इंगित करता है।
            • कुछ तांत्रिक ग्रंथों में, 'महाशंख' खोपड़ी को संदर्भित करता है, जो आत्मा के पात्र का प्रतीक है।
            • गणितीय रूप से, इसका उपयोग छोटे अंशों (जैसे परमाणु समय) में समय की विशाल अवधि का वर्णन करने के लिए किया जाता है।
            • यह वैदिक जीव विज्ञान में पृथ्वी पर कीड़ों और सूक्ष्म जीवन रूपों की कुल संख्या की गणना करता है।
            • यह समय की ध्वनि को फूंकने वाले एक महान शंख की कल्पना है।
            • रामायण में, यह सेना के उन भंडारों का वर्णन करता है जो अभी तक जुटाए भी नहीं गए हैं।
            • यह पूरी पृथ्वी पर रेत के कणों की संख्या के करीब पहुंचता है।
            • १ के बाद १९ शून्य।
            • यह मानव मन द्वारा भौतिक रूप से कल्पना की जा सकने वाली ऊपरी सीमा है।
        """.trimIndent()
    ),

    // --- 16. ANTYA ---
    CountingEntry(
        id = 16, nameEn = "Antya", nameHi = "अन्त्य", power = "10²¹", scale = NumberScale.ASTRONOMICAL,
        translation = "Sextillion",
        detailsEn = """
            • 'Antya' literally means 'The End' or 'The Limit'.
            • In common counting systems, this was often the final named number.
            • It represents 1 Sextillion (10^21).
            • It marks the boundary of the 'Known Universe' in ancient calculation.
            • In the Ramayana, counting the Vanaras reached this point and continued, showing the divine nature of the army.
            • It is used to quantify the number of stars in the observable universe (approx 10^21 to 10^22).
            • The term suggests that reaching this number is reaching the end of logical counting.
            • Also known as 'Kshitya' in some texts.
            • It represents the edge of the material envelope of the universe.
            • Counting beyond Antya requires divine vision (Divya Drishti).
        """.trimIndent(),
        detailsHi = """
            • 'अन्त्य' का शाब्दिक अर्थ है 'अंत' या 'सीमा'।
            • सामान्य गिनती प्रणालियों में, यह अक्सर अंतिम नामित संख्या थी।
            • यह १ सेक्सटिलियन (१०^२१) का प्रतिनिधित्व करता है।
            • यह प्राचीन गणना में 'ज्ञात ब्रह्मांड' की सीमा को चिह्नित करता है।
            • रामायण में, वानरों की गिनती इस बिंदु तक पहुँच गई और जारी रही, जो सेना की दिव्य प्रकृति को दर्शाती है।
            • इसका उपयोग अवलोकन योग्य ब्रह्मांड में तारों की संख्या (लगभग १०^२१ से १०^२२) को निर्धारित करने के लिए किया जाता है।
            • यह शब्द बताता है कि इस संख्या तक पहुँचना तार्किक गिनती के अंत तक पहुँचना है।
            • कुछ ग्रंथों में इसे 'क्षित्य' के नाम से भी जाना जाता है।
            • यह ब्रह्मांड के भौतिक आवरण के किनारे का प्रतिनिधित्व करता है।
            • अन्त्य से आगे गिनती के लिए दिव्य दृष्टि की आवश्यकता होती है।
        """.trimIndent()
    ),

    // --- 17. MADHYA ---
    CountingEntry(
        id = 17, nameEn = "Madhya", nameHi = "मध्य", power = "10²³", scale = NumberScale.ASTRONOMICAL,
        translation = "Hundred Sextillion",
        detailsEn = """
            • 'Madhya' means 'The Middle'.
            • This is paradoxically named; it suggests that even after 'Antya' (The End), we are only in the 'Middle' of infinity.
            • It represents 100 Sextillion.
            • It is approximately equal to the number of stars in the entire universe multiplied by 100.
            • In chemical terms, this is close to the Avogadro Constant (6.022 x 10^23), the number of atoms in a mole.
            • Ancient seers realized that what seems like the end is just the middle of a larger scale.
            • Used in describing the duration of existence of the Pradhana (unmanifest matter).
            • In the Ramayana, it is just another step in counting the endless army.
            • It bridges the finite astronomical numbers with the infinite cosmic numbers.
            • Written as 1 followed by 23 zeros.
        """.trimIndent(),
        detailsHi = """
            • 'मध्य' का अर्थ है 'बीच'।
            • यह विरोधाभासी रूप से नामित है; यह बताता है कि 'अन्त्य' (अंत) के बाद भी, हम अनंत के केवल 'मध्य' में हैं।
            • यह १०० सेक्सटिलियन का प्रतिनिधित्व करता है।
            • यह पूरे ब्रह्मांड में तारों की संख्या को १०० से गुणा करने के लगभग बराबर है।
            • रासायनिक शब्दों में, यह एवोगैड्रो स्थिरांक (६.०२२ x १०^२३) के करीब है, जो एक मोल में परमाणुओं की संख्या है।
            • प्राचीन ऋषियों ने महसूस किया कि जो अंत जैसा लगता है वह बड़े पैमाने का मध्य मात्र है।
            • प्रधान (अव्यक्त पदार्थ) के अस्तित्व की अवधि का वर्णन करने में उपयोग किया जाता है।
            • रामायण में, यह अंतहीन सेना को गिनने का बस एक और कदम है।
            • यह सीमित खगोलीय संख्याओं को अनंत ब्रह्मांडीय संख्याओं के साथ जोड़ता है।
            • १ के बाद २३ शून्य के रूप में लिखा जाता है।
        """.trimIndent()
    ),

    // --- 18. PARAARDHA ---
    CountingEntry(
        id = 18, nameEn = "Paraardha", nameHi = "परार्ध", power = "10²⁵", scale = NumberScale.ASTRONOMICAL,
        translation = "Ten Septillion",
        detailsEn = """
            • 'Paraardha' means 'Half of the Supreme' or 'Half of the Highest Limit'.
            • This number is crucial in Vedic Cosmology for calculating the age of Brahma.
            • Brahma's total life is 100 Divine Years. 50 Years is called one 'Paraardha'.
            • We are currently in the second Paraardha of Brahma's life (51st Year).
            • It represents 10 Septillion.
            • It implies that we have crossed half of the duration of the created universe.
            • In the Ramayana, it describes the number of monkeys commanded by the General Gavaksha.
            • It represents a significant turning point in cosmic history.
            • Mathematically, it serves as a base unit for the 'Divine Scale'.
            • Written as 10,000,000,000,000,000,000,000,000.
        """.trimIndent(),
        detailsHi = """
            • 'परार्ध' का अर्थ है 'सर्वोच्च का आधा' या 'उच्चतम सीमा का आधा'।
            • यह संख्या ब्रह्मा की आयु की गणना के लिए वैदिक ब्रह्मांड विज्ञान में महत्वपूर्ण है।
            • ब्रह्मा का कुल जीवन १०० दिव्य वर्ष है। ५० वर्ष को एक 'परार्ध' कहा जाता है।
            • हम वर्तमान में ब्रह्मा के जीवन के दूसरे परार्ध (५१वें वर्ष) में हैं।
            • यह १० सेप्टिलियन का प्रतिनिधित्व करता है।
            • इसका तात्पर्य है कि हमने सृजित ब्रह्मांड की आधी अवधि पार कर ली है।
            • रामायण में, यह सेनापति गवाक्ष द्वारा कमान किए गए बंदरों की संख्या का वर्णन करता है।
            • यह ब्रह्मांडीय इतिहास में एक महत्वपूर्ण मोड़ का प्रतिनिधित्व करता है।
            • गणितीय रूप से, यह 'दिव्य पैमाने' के लिए एक आधार इकाई के रूप में कार्य करता है।
            • इसे १ के बाद २५ शून्य के रूप में लिखा जाता है।
        """.trimIndent()
    ),

    // --- 19. TALA ---
    CountingEntry(
        id = 19, nameEn = "Tala", nameHi = "ताल", power = "10²⁷", scale = NumberScale.ASTRONOMICAL,
        translation = "Octillion",
        detailsEn = """
            • 'Tala' represents 1 Octillion (10^27).
            • The word implies a 'Palm', a 'Surface', or a 'Rhythm'.
            • It suggests a number that covers the surface of existence or beats with the rhythm of the cosmos.
            • In modern physics, the number of atoms in the human body is roughly 7 x 10^27.
            • Ancient Indians used this to describe the density of matter in the universe.
            • In the Ramayana, it is used to count the forces of the General Gandhamadana.
            • It signifies a stable foundation or a plane of counting.
            • It is 1,000 times a Paraardha.
            • At this scale, we are counting subatomic particles in large masses.
            • It prepares the mind for the 'Cosmic' scale which begins next.
        """.trimIndent(),
        detailsHi = """
            • 'ताल' १ ऑक्टिलियन (१०^२७) का प्रतिनिधित्व करता है।
            • शब्द का अर्थ है 'हथेली', 'सतह', या 'लय'।
            • यह एक ऐसी संख्या का सुझाव देता है जो अस्तित्व की सतह को कवर करती है या ब्रह्मांड की लय के साथ धड़कती है।
            • आधुनिक भौतिकी में, मानव शरीर में परमाणुओं की संख्या लगभग ७ x १०^२७ है।
            • प्राचीन भारतीयों ने ब्रह्मांड में पदार्थ के घनत्व का वर्णन करने के लिए इसका इस्तेमाल किया।
            • रामायण में, इसका उपयोग सेनापति गंधमादन की सेनाओं को गिनने के लिए किया जाता है।
            • यह एक स्थिर नींव या गिनती के एक विमान का प्रतीक है।
            • यह परार्ध का १,००० गुना है।
            • इस पैमाने पर, हम बड़े द्रव्यमान में उप-परमाणु कणों की गिनती कर रहे हैं।
            • यह मन को 'ब्रह्मांडीय' पैमाने के लिए तैयार करता है जो आगे शुरू होता है।
        """.trimIndent()
    ),

    // --- 20. VRINDA ---
    CountingEntry(
        id = 20, nameEn = "Vrinda", nameHi = "वृन्द", power = "10²⁹", scale = NumberScale.COSMIC,
        translation = "Hundred Octillion",
        detailsEn = """
            • With Vrinda, we enter the Cosmic Scale.
            • 'Vrinda' means a 'Cluster', 'Multitude', or 'Chorus'.
            • It represents 100 Octillion (10^29).
            • Vrinda is also a name for Tulasi (Sacred Basil) and implies a dense forest or gathering.
            • In the cosmic context, it refers to clusters of universes or galaxies.
            • In the Ramayana, counting the army reinforcements reached this number, suggesting a force appearing like a dense forest.
            • It represents collective strength and unity.
            • Mathematically, it is 1 followed by 29 zeros.
            • It is a number used when individual identity is lost in the magnitude of the group.
            • It marks the beginning of numbers that describe the structure of the multiverse.
        """.trimIndent(),
        detailsHi = """
            • वृन्द के साथ, हम ब्रह्मांडीय पैमाने में प्रवेश करते हैं।
            • 'वृन्द' का अर्थ है 'समूह', 'भीड़', या 'कोरस'।
            • यह १०० ऑक्टिलियन (१०^२९) का प्रतिनिधित्व करता है।
            • वृन्द तुलसी का भी एक नाम है और इसका अर्थ घना जंगल या सभा है।
            • ब्रह्मांडीय संदर्भ में, यह ब्रह्मांडों या आकाशगंगाओं के समूहों को संदर्भित करता है।
            • रामायण में, सेना के सुदृढीकरण की गिनती इस संख्या तक पहुँच गई, जो घने जंगल की तरह दिखाई देने वाली शक्ति का सुझाव देती है।
            • यह सामूहिक शक्ति और एकता का प्रतिनिधित्व करता है।
            • गणितीय रूप से, यह १ के बाद २९ शून्य है।
            • यह एक ऐसी संख्या है जिसका उपयोग तब किया जाता है जब समूह के परिमाण में व्यक्तिगत पहचान खो जाती है।
            • यह उन संख्याओं की शुरुआत को चिह्नित करता है जो मल्टीवर्स की संरचना का वर्णन करती हैं।
        """.trimIndent()
    ),
    // --- 21. MAHA PADMA ---
    CountingEntry(
        id = 21, nameEn = "Maha Padma", nameHi = "महापद्म", power = "10³¹", scale = NumberScale.COSMIC,
        translation = "Ten Nonillion (Great Lotus)",
        detailsEn = """
            • Represents 10 Nonillion (100 Vrindas).
            • 'Maha Padma' means the 'Great Lotus'. It signifies a number blossoming into infinity.
            • In the Ramayana (Yuddha Kanda), spies report this number to Ravana to describe Rama's army.
            • It implies a force so vast that it covers the earth like a carpet of lotuses.
            • In Puranic geography, it is also the name of one of the elephants (Diggajas) supporting the earth.
            • It is a specific 'Nidhi' (Treasure) of Kubera, representing Satva Guna (Goodness).
            • Mathematically, it is 1 followed by 31 zeros.
            • It marks the transition from counting groups (Vrinda) to counting cosmic fields.
            • At this scale, we approach the number of electrons in the visible universe (approx 10^80, so we are getting there).
            • It symbolizes abundance, purity, and divine expansion.
        """.trimIndent(),
        detailsHi = """
            • १० नोनिलियन (१०० वृन्द) का प्रतिनिधित्व करता है।
            • 'महापद्म' का अर्थ है 'महान कमल'। यह अनंत में खिलने वाली संख्या को दर्शाता है।
            • रामायण (युद्ध कांड) में, गुप्तचर रावण को राम की सेना का वर्णन करने के लिए इस संख्या की रिपोर्ट करते हैं।
            • इसका तात्पर्य इतनी विशाल सेना से है कि वह पृथ्वी को कमलों के कालीन की तरह ढक देती है।
            • पौराणिक भूगोल में, यह पृथ्वी को सहारा देने वाले हाथियों (दिग्गजों) में से एक का नाम भी है।
            • यह कुबेर की एक विशिष्ट 'निधि' (खजाना) है, जो सत्व गुण (अच्छाई) का प्रतिनिधित्व करती है।
            • गणितीय रूप से, यह १ के बाद ३१ शून्य है।
            • यह समूहों (वृन्द) की गिनती से ब्रह्मांडीय क्षेत्रों की गिनती में संक्रमण को चिह्नित करता है।
            • इस पैमाने पर, हम दृश्य ब्रह्मांड में इलेक्ट्रॉनों की संख्या (लगभग १०^८०) के करीब पहुंच रहे हैं।
            • यह प्रचुरता, पवित्रता और दैवीय विस्तार का प्रतीक है।
        """.trimIndent()
    ),

    // --- 22. KHARVA (Cosmic) ---
    CountingEntry(
        id = 22, nameEn = "Kharva", nameHi = "खर्व", power = "10³³", scale = NumberScale.COSMIC,
        translation = "Decillion",
        detailsEn = """
            • Represents 1 Decillion (100 Maha Padmas).
            • Note: This 'Kharva' appears at a higher scale than the earlier Kharab/Kharva (10^11). In Vedic counting, terms often repeat in higher cycles (fractal naming).
            • It signifies a magnitude that is 'dwarf' or 'mutilated' only in comparison to the infinite, yet massive to us.
            • Used in the calculation of time units in the life of Brahma (Trutis and Renus).
            • Represents the density of matter in a cosmic nebula.
            • In the Ramayana context, it describes the reserves of the reserves of the army.
            • It is 1 followed by 33 zeros.
            • In modern science, 10^33 is close to the Planck frequency significance.
            • It represents a quantity that defies standard visualization.
            • Symbolizes the vastness of the material energy (Prakriti).
        """.trimIndent(),
        detailsHi = """
            • १ डेसिलियन (१०० महापद्म) का प्रतिनिधित्व करता है।
            • ध्यान दें: यह 'खर्व' पहले के खरब/खर्व (१०^११) की तुलना में उच्च पैमाने पर दिखाई देता है। वैदिक गिनती में, शब्द अक्सर उच्च चक्रों (फ्रैक्टल नामकरण) में दोहराए जाते हैं।
            • यह एक ऐसे परिमाण को दर्शाता है जो केवल अनंत की तुलना में 'बौना' या 'छोटा' है, फिर भी हमारे लिए विशाल है।
            • ब्रह्मा के जीवन में समय इकाइयों (त्रुटि और रेणु) की गणना में उपयोग किया जाता है।
            • एक ब्रह्मांडीय निहारिका में पदार्थ के घनत्व का प्रतिनिधित्व करता है।
            • रामायण के संदर्भ में, यह सेना के भंडार के भंडार का वर्णन करता है।
            • यह १ के बाद ३३ शून्य है।
            • आधुनिक विज्ञान में, १०^३३ प्लैंक आवृत्ति महत्व के करीब है।
            • यह एक ऐसी मात्रा का प्रतिनिधित्व करता है जो मानक दृश्यता को चुनौती देती है।
            • भौतिक ऊर्जा (प्रकृति) की विशालता का प्रतीक है।
        """.trimIndent()
    ),

    // --- 23. NIKHARVA ---
    CountingEntry(
        id = 23, nameEn = "Nikharva", nameHi = "निखर्व", power = "10³⁵", scale = NumberScale.COSMIC,
        translation = "Hundred Decillion",
        detailsEn = """
            • Represents 100 Decillion (100 Kharvas).
            • 'Ni' implies intensity or negation. Nikharva is 'Beyond the Kharva'.
            • This number is used in ancient treatises to describe the number of atoms in a specific mass of earth.
            • It appears in the lists of the Yajur Veda and the Lalitavistara Sutra.
            • In the Ramayana, counting the Vanaras reaches this scale to show that the army acts as a single organism of unimaginable size.
            • It represents a quantity that is complete in itself.
            • 1 followed by 35 zeros.
            • At this scale, counting becomes abstract; it is more about the 'feeling' of the magnitude.
            • Used to describe the number of celestial beings attending a major cosmic Yajna.
            • Represents the limit of counting for material objects before moving to fluids/space.
        """.trimIndent(),
        detailsHi = """
            • १०० डेसिलियन (१०० खर्व) का प्रतिनिधित्व करता है।
            • 'नि' तीव्रता या निषेध का संकेत देता है। निखर्व 'खर्व से परे' है।
            • इस संख्या का उपयोग प्राचीन ग्रंथों में पृथ्वी के एक विशिष्ट द्रव्यमान में परमाणुओं की संख्या का वर्णन करने के लिए किया जाता है।
            • यह यजुर्वेद और ललितविस्तर सूत्र की सूचियों में दिखाई देता है।
            • रामायण में, वानरों की गिनती इस पैमाने तक पहुँचती है यह दिखाने के लिए कि सेना अकल्पनीय आकार के एकल जीव के रूप में कार्य करती है।
            • यह उस मात्रा का प्रतिनिधित्व करता है जो अपने आप में पूर्ण है।
            • १ के बाद ३५ शून्य।
            • इस पैमाने पर, गिनती अमूर्त हो जाती है; यह परिमाण की 'भावना' के बारे में अधिक है।
            • एक प्रमुख ब्रह्मांडीय यज्ञ में भाग लेने वाले खगोलीय प्राणियों की संख्या का वर्णन करने के लिए उपयोग किया जाता है।
            • तरल पदार्थ/स्थान पर जाने से पहले भौतिक वस्तुओं की गिनती की सीमा का प्रतिनिधित्व करता है।
        """.trimIndent()
    ),

    // --- 24. MAHA-KHARVA ---
    CountingEntry(
        id = 24, nameEn = "Mahakharva", nameHi = "महाखर्व", power = "10³⁷", scale = NumberScale.COSMIC,
        translation = "Undecillion",
        detailsEn = """
            • Represents 1 Undecillion (100 Nikharvas).
            • The 'Great Kharva'.
            • In the Jain cosmological texts, such numbers describe the width of the Rajju (unit of cosmic space).
            • It represents 1 followed by 37 zeros.
            • In the context of the Ramayana, it implies an army size that could cover the entire surface of the planet multiple times over.
            • It marks a transition into the 'fluid' counting terms (like Ocean/Flood) that follow.
            • Ancient mathematicians used this to demonstrate the power of the decimal system (Gunana).
            • It symbolizes the expansion of space itself.
            • Used in calculating the merits (Punya) derived from donating cosmic amounts of gold.
            • It stands as a pillar of high-value counting.
        """.trimIndent(),
        detailsHi = """
            • १ अनडेसिलियन (१०० निखर्व) का प्रतिनिधित्व करता है।
            • 'महान खर्व'।
            • जैन ब्रह्मांडीय ग्रंथों में, ऐसी संख्याएँ रज्जू (ब्रह्मांडीय स्थान की इकाई) की चौड़ाई का वर्णन करती हैं।
            • यह १ के बाद ३७ शून्य का प्रतिनिधित्व करता है।
            • रामायण के संदर्भ में, इसका तात्पर्य सेना के उस आकार से है जो पूरे ग्रह की सतह को कई बार कवर कर सकता है।
            • यह 'द्रव' गिनती के शब्दों (जैसे समुद्र/बाढ़) में संक्रमण को चिह्नित करता है जो इसके बाद आते हैं।
            • प्राचीन गणितज्ञों ने दशमलव प्रणाली (गुणन) की शक्ति को प्रदर्शित करने के लिए इसका उपयोग किया।
            • यह स्वयं अंतरिक्ष के विस्तार का प्रतीक है।
            • ब्रह्मांडीय मात्रा में सोना दान करने से प्राप्त पुण्य की गणना करने में उपयोग किया जाता है।
            • यह उच्च-मूल्य वाली गिनती के स्तंभ के रूप में खड़ा है।
        """.trimIndent()
    ),

    // --- 25. SAMUDRA ---
    CountingEntry(
        id = 25, nameEn = "Samudra", nameHi = "समुद्र", power = "10³⁹", scale = NumberScale.COSMIC,
        translation = "Duodecillion (Ocean)",
        detailsEn = """
            • Represents 1 Duodecillion (100 Mahakharvas).
            • 'Samudra' means Ocean.
            • This is a metaphorical number: "As many as drops in the Ocean."
            • However, in Indian math, it has a specific value (10^39).
            • It signifies counting the uncountable fluid aspect of the universe.
            • In the Ramayana, the army is now compared to the sea itself—unstoppable and deep.
            • It represents the boundary between the land (solid counting) and the water (fluid magnitude).
            • In calculations of the age of the universe in Buddhism, Samudra is a specific epoch duration.
            • 1 followed by 39 zeros.
            • It invokes the feeling of depth and mystery.
        """.trimIndent(),
        detailsHi = """
            • १ डुओडेसिलियन (१०० महाखर्व) का प्रतिनिधित्व करता है।
            • 'समुद्र' का अर्थ है सागर।
            • यह एक रूपक संख्या है: "सागर में जितनी बूंदें हैं।"
            • हालाँकि, भारतीय गणित में, इसका एक विशिष्ट मान (१०^३९) है।
            • यह ब्रह्मांड के अगणनीय तरल पहलू की गिनती को दर्शाता है।
            • रामायण में, सेना की तुलना अब स्वयं समुद्र से की जाती है—अजेय और गहरा।
            • यह भूमि (ठोस गिनती) और जल (द्रव परिमाण) के बीच की सीमा का प्रतिनिधित्व करता है।
            • बौद्ध धर्म में ब्रह्मांड की आयु की गणना में, समुद्र एक विशिष्ट युग की अवधि है।
            • १ के बाद ३९ शून्य।
            • यह गहराई और रहस्य की भावना को जगाता है।
        """.trimIndent()
    ),

    // --- 26. OGHA ---
    CountingEntry(
        id = 26, nameEn = "Ogha", nameHi = "ओघ", power = "10⁴¹", scale = NumberScale.COSMIC,
        translation = "Hundred Duodecillion (Current/Flood)",
        detailsEn = """
            • Represents 100 Duodecillion.
            • 'Ogha' means a 'Flood', 'Torrent', or 'Stream'.
            • It signifies dynamic movement, unlike the still 'Samudra'.
            • This number describes a moving mass of entities, like a rushing river of stars or soldiers.
            • In the Ramayana, the Vanara army is described as an 'Ogha' flowing towards Lanka.
            • It represents 1 followed by 41 zeros.
            • The term is also used in Ayurveda to describe the flow of bodily fluids or energies in vast quantities.
            • It symbolizes kinetic energy and overwhelming force.
            • In cosmic terms, it could describe the flow of time itself.
            • It is a number that cannot be contained.
        """.trimIndent(),
        detailsHi = """
            • १०० डुओडेसिलियन का प्रतिनिधित्व करता है।
            • 'ओघ' का अर्थ है 'बाढ़', 'धारा', या 'प्रवाह'।
            • यह स्थिर 'समुद्र' के विपरीत, गतिशील आंदोलन को दर्शाता है।
            • यह संख्या संस्थाओं के एक चलते हुए द्रव्यमान का वर्णन करती है, जैसे तारों या सैनिकों की बहती हुई नदी।
            • रामायण में, वानर सेना को लंका की ओर बहने वाले 'ओघ' के रूप में वर्णित किया गया है।
            • यह १ के बाद ४१ शून्य का प्रतिनिधित्व करता है।
            • आयुर्वेद में शरीर के तरल पदार्थों या ऊर्जा के विशाल मात्रा में प्रवाह का वर्णन करने के लिए भी इस शब्द का उपयोग किया जाता है।
            • यह गतिज ऊर्जा और भारी बल का प्रतीक है।
            • ब्रह्मांडीय शब्दों में, यह समय के प्रवाह का वर्णन कर सकता है।
            • यह एक ऐसी संख्या है जिसे रोका नहीं जा सकता।
        """.trimIndent()
    ),

    // --- 27. MAHA-OGHA ---
    CountingEntry(
        id = 27, nameEn = "Maha Ogha", nameHi = "महाओघ", power = "10⁴³", scale = NumberScale.COSMIC,
        translation = "Tredecillion",
        detailsEn = """
            • Represents 1 Tredecillion (100 Oghas).
            • 'The Great Flood'.
            • This represents the maximum extent of a fluid force.
            • In the Puranas, during the Pralaya (Dissolution), the universe is submerged in a 'Maha Ogha' of water.
            • It is used to quantify the number of souls liberated by a single breath of Maha-Vishnu.
            • The Ramayana uses it to describe the totality of the Vanara race gathered for war.
            • 1 followed by 43 zeros.
            • It represents total saturation of space.
            • Mathematically, it is a key step towards the 'Sankhya' (Calculation) series.
            • It symbolizes the washing away of the old to make way for the new.
        """.trimIndent(),
        detailsHi = """
            • १ ट्रेडेसिलियन (१०० ओघ) का प्रतिनिधित्व करता है।
            • 'महान बाढ़'।
            • यह एक तरल बल की अधिकतम सीमा का प्रतिनिधित्व करता है।
            • पुराणों में, प्रलय (विघटन) के दौरान, ब्रह्मांड पानी के 'महाओघ' में डूब जाता है।
            • इसका उपयोग महा-विष्णु की एक सांस द्वारा मुक्त की गई आत्माओं की संख्या को निर्धारित करने के लिए किया जाता है।
            • रामायण इसका उपयोग युद्ध के लिए एकत्र हुई वानर जाति की समग्रता का वर्णन करने के लिए करती है।
            • १ के बाद ४३ शून्य।
            • यह स्थान की पूर्ण संतृप्ति का प्रतिनिधित्व करता है।
            • गणितीय रूप से, यह 'संख्या' (गणना) श्रृंखला की ओर एक महत्वपूर्ण कदम है।
            • यह नए के लिए रास्ता बनाने के लिए पुराने को धोने का प्रतीक है।
        """.trimIndent()
    ),

    // --- 28. SANKHYATA ---
    CountingEntry(
        id = 28, nameEn = "Sankhyata (Mahaugha)", nameHi = "संख्यात (महौघ)", power = "10⁴⁵", scale = NumberScale.COSMIC,
        translation = "Quattuordecillion (Counted)",
        detailsEn = """
            • Represents 100 Tredecillion (or 10^45).
            • Sometimes referred to as 'Mahaugha' in other texts (like Mahabharata 2.65.3).
            • 'Sankhyata' literally means 'That which can be counted' or 'Numbered'.
            • Paradoxically, it implies that even this massive number is still 'countable' compared to infinity.
            • It is a meta-number: a number about numbers.
            • Used in the context of counting the merits (Punya) of building a temple.
            • In the Lalitavistara Sutra (Life of Buddha), counting contests reached this level easily.
            • 1 followed by 45 zeros.
            • It signifies the power of the human mind to categorize the cosmos.
            • Represents the transition from physical descriptions (floods/oceans) to abstract mathematical concepts.
        """.trimIndent(),
        detailsHi = """
            • १०० ट्रेडेसिलियन (या १०^४५) का प्रतिनिधित्व करता है।
            • अन्य ग्रंथों (जैसे महाभारत २.६५.३) में कभी-कभी 'महौघ' कहा जाता है।
            • 'संख्यात' का शाब्दिक अर्थ है 'जिसे गिना जा सके'।
            • विरोधाभासी रूप से, इसका तात्पर्य है कि यह विशाल संख्या भी अनंत की तुलना में 'गिनने योग्य' है।
            • यह एक मेटा-नंबर है: संख्याओं के बारे में एक संख्या।
            • मंदिर बनाने के पुण्य की गणना के संदर्भ में उपयोग किया जाता है।
            • ललितविस्तर सूत्र (बुद्ध का जीवन) में, गिनती की प्रतियोगिताएं इस स्तर तक आसानी से पहुंच गईं।
            • १ के बाद ४५ शून्य।
            • यह ब्रह्मांड को वर्गीकृत करने की मानव मन की शक्ति को दर्शाता है।
            • भौतिक विवरणों (बाढ़/महासागर) से अमूर्त गणितीय अवधारणाओं में संक्रमण का प्रतिनिधित्व करता है।
        """.trimIndent()
    ),

    // --- 29. MAHA-SANKHYATA ---
    CountingEntry(
        id = 29, nameEn = "Maha Sankhyata", nameHi = "महासंख्यात", power = "10⁴⁷", scale = NumberScale.COSMIC,
        translation = "Hundred Quattuordecillion",
        detailsEn = """
            • Represents 100 Quattuordecillion (100 Sankhyatas).
            • 'Great Countable'.
            • It represents the upper limit of what can be practically counted in the material world.
            • Used in ancient cosmology to estimate the number of particles in the solar system.
            • In the Ramayana, it describes the roar of the army, as if millions of thunders were counted together.
            • 1 followed by 47 zeros.
            • It represents the bridge to 'Ganita' (Calculation).
            • In some texts, this is the point where numbers stop referring to armies and start referring to Time (Kaala).
            • It symbolizes the order (Cosmos) imposed on chaos.
            • A testament to the Vedic obsession with precision.
        """.trimIndent(),
        detailsHi = """
            • १०० क्वाटुओर्डेसिलियन (१०० संख्यात) का प्रतिनिधित्व करता है।
            • 'महान गिनने योग्य'।
            • यह भौतिक दुनिया में व्यावहारिक रूप से क्या गिना जा सकता है, इसकी ऊपरी सीमा का प्रतिनिधित्व करता है।
            • सौर मंडल में कणों की संख्या का अनुमान लगाने के लिए प्राचीन ब्रह्मांड विज्ञान में उपयोग किया जाता है।
            • रामायण में, यह सेना की दहाड़ का वर्णन करता है, जैसे कि लाखों बादलों की गड़गड़ाहट को एक साथ गिना गया हो।
            • १ के बाद ४७ शून्य।
            • यह 'गणित' (गणना) के लिए पुल का प्रतिनिधित्व करता है।
            • कुछ ग्रंथों में, यह वह बिंदु है जहाँ संख्याएँ सेनाओं को संदर्भित करना बंद कर देती हैं और समय (काल) को संदर्भित करना शुरू कर देती हैं।
            • यह अराजकता पर थोपी गई व्यवस्था (ब्रह्मांड) का प्रतीक है।
            • सटीकता के साथ वैदिक जुनून का एक वसीयतनामा।
        """.trimIndent()
    ),

    // --- 30. GANITA ---
    CountingEntry(
        id = 30, nameEn = "Ganita", nameHi = "गणित", power = "10⁴⁹", scale = NumberScale.COSMIC,
        translation = "Quindecillion (Calculated)",
        detailsEn = """
            • Represents 1 Quindecillion.
            • 'Ganita' means 'Calculation' or 'Mathematics'.
            • Here, the number itself is named 'The Calculation'.
            • It suggests that this magnitude is the essence of mathematics itself.
            • Used in the context of astronomical epochs and the rotation of galaxies.
            • In the Ramayana, it is one of the final terms used before the list concludes with Infinity.
            • 1 followed by 49 zeros.
            • It represents the abstract nature of numbers.
            • At this level, we are counting probability and permutations.
            • It reminds us that the universe follows mathematical laws (Rita).
        """.trimIndent(),
        detailsHi = """
            • १ क्विंडेसिलियन का प्रतिनिधित्व करता है।
            • 'गणित' का अर्थ है 'गणना' या 'मैथेमैटिक्स'।
            • यहाँ, संख्या का नाम ही 'गणना' रखा गया है।
            • यह बताता है कि यह परिमाण स्वयं गणित का सार है।
            • खगोलीय युगों और आकाशगंगाओं के घूर्णन के संदर्भ में उपयोग किया जाता है।
            • रामायण में, यह अनंत के साथ सूची समाप्त होने से पहले उपयोग किए जाने वाले अंतिम शब्दों में से एक है।
            • १ के बाद ४९ शून्य।
            • यह संख्याओं की अमूर्त प्रकृति का प्रतिनिधित्व करता है।
            • इस स्तर पर, हम संभावना और क्रमपरिवर्तन की गिनती कर रहे हैं।
            • यह हमें याद दिलाता है कि ब्रह्मांड गणितीय नियमों (ऋत) का पालन करता है।
        """.trimIndent()
    ),
    // --- 31. MAHA-GANITA ---
    CountingEntry(
        id = 31, nameEn = "Maha Ganita", nameHi = "महागणित", power = "10⁵¹", scale = NumberScale.COSMIC,
        translation = "Sexdecillion (Great Calculation)",
        detailsEn = """
            • Represents 1 Sexdecillion.
            • 'The Great Calculation'.
            • This implies a magnitude that requires the highest form of mathematical abstraction.
            • In the Ramayana, it is used to describe the reserves of the reserves of the Vanara army.
            • It symbolizes the limit of human calculation before entering the realm of the divine.
            • Used in ancient texts to estimate the lifespan of the material elements (Mahabhutas).
            • 1 followed by 51 zeros.
            • It represents the order and structure underlying the chaos of the universe.
            • At this scale, we are counting the interactions of subatomic particles over eons.
            • It is the summit of 'rational' numbers in this list.
        """.trimIndent(),
        detailsHi = """
            • १ सेक्सडेसिलियन का प्रतिनिधित्व करता है।
            • 'महान गणना'।
            • इसका तात्पर्य एक ऐसे परिमाण से है जिसके लिए गणितीय अमूर्तता के उच्चतम रूप की आवश्यकता होती है।
            • रामायण में, इसका उपयोग वानर सेना के भंडार के भंडार का वर्णन करने के लिए किया जाता है।
            • यह दैवीय क्षेत्र में प्रवेश करने से पहले मानवीय गणना की सीमा का प्रतीक है।
            • प्राचीन ग्रंथों में भौतिक तत्वों (महाभूतों) के जीवनकाल का अनुमान लगाने के लिए उपयोग किया जाता है।
            • १ के बाद ५१ शून्य।
            • यह ब्रह्मांड की अराजकता के पीछे की व्यवस्था और संरचना का प्रतिनिधित्व करता है।
            • इस पैमाने पर, हम युगों से उप-परमाणु कणों की अंतःक्रियाओं की गिनती कर रहे हैं।
            • यह इस सूची में 'तर्कसंगत' संख्याओं का शिखर है।
        """.trimIndent()
    ),

    // --- 32. VIBHUTI ---
    CountingEntry(
        id = 32, nameEn = "Vibhuti", nameHi = "विभूति", power = "10⁵³", scale = NumberScale.COSMIC,
        translation = "Septendecillion (Opulence)",
        detailsEn = """
            • Represents 1 Septendecillion.
            • 'Vibhuti' means 'Glory', 'Opulence', or 'Divine Manifestation'.
            • It also refers to sacred ash, symbolizing that all matter eventually turns to ash.
            • In the Bhagavad Gita (Ch 10), Krishna describes His 'Vibhuti' (Opulences) as endless.
            • This number quantifies the manifold manifestations of God in the material world.
            • In the Ramayana, it describes the splendor of the army, shining like divine ash.
            • 1 followed by 53 zeros.
            • It represents the power to manifest reality.
            • Mathematically, it implies a set containing all glorious elements of creation.
            • It signifies power, wealth, and spiritual potency combined.
        """.trimIndent(),
        detailsHi = """
            • १ सेप्टेन्डेसिलियन का प्रतिनिधित्व करता है।
            • 'विभूति' का अर्थ है 'वैभव', 'ऐश्वर्य', या 'दिव्य अभिव्यक्ति'।
            • यह पवित्र राख को भी संदर्भित करता है, जो यह दर्शाता है कि सभी पदार्थ अंततः राख में बदल जाते हैं।
            • भगवद् गीता (अध्याय १०) में, कृष्ण अपनी 'विभूति' (ऐश्वर्य) को अनंत बताते हैं।
            • यह संख्या भौतिक दुनिया में भगवान की विविध अभिव्यक्तियों को निर्धारित करती है।
            • रामायण में, यह सेना के वैभव का वर्णन करता है, जो दिव्य राख की तरह चमकती है।
            • १ के बाद ५३ शून्य।
            • यह वास्तविकता को प्रकट करने की शक्ति का प्रतिनिधित्व करता है।
            • गणितीय रूप से, इसका तात्पर्य एक ऐसे समूह से है जिसमें सृष्टि के सभी गौरवशाली तत्व शामिल हैं।
            • यह शक्ति, धन और आध्यात्मिक क्षमता के संयोजन का प्रतीक है।
        """.trimIndent()
    ),

    // --- 33. MAHA-VIBHUTI ---
    CountingEntry(
        id = 33, nameEn = "Maha Vibhuti", nameHi = "महाविभूति", power = "10⁵⁵", scale = NumberScale.COSMIC,
        translation = "Hundred Septendecillion",
        detailsEn = """
            • Represents 100 Septendecillion.
            • 'The Great Opulence'.
            • This represents the totality of God's external energy (Bahiranga Shakti).
            • It is a number used to describe the infinite variety of life forms across the multiverse.
            • In the Ramayana, it suggests that the army possessed 'Great Divine Power'.
            • It transcends mere physical counting and enters the realm of counting qualities.
            • 1 followed by 55 zeros.
            • It signifies the abundance that sustains the universe.
            • Used in describing the infinite rays of the spiritual sun (Brahmajyoti).
            • It reminds us that everything belongs to the Supreme (Ishavasyam).
        """.trimIndent(),
        detailsHi = """
            • १०० सेप्टेन्डेसिलियन का प्रतिनिधित्व करता है।
            • 'महान ऐश्वर्य'।
            • यह भगवान की बाहरी ऊर्जा (बहिरंग शक्ति) की समग्रता का प्रतिनिधित्व करता है।
            • यह एक ऐसी संख्या है जिसका उपयोग मल्टीवर्स में जीवन रूपों की अनंत विविधता का वर्णन करने के लिए किया जाता है।
            • रामायण में, यह बताता है कि सेना के पास 'महान दिव्य शक्ति' थी।
            • यह केवल भौतिक गिनती से परे है और गुणों की गिनती के दायरे में प्रवेश करता है।
            • १ के बाद ५५ शून्य।
            • यह उस प्रचुरता का प्रतीक है जो ब्रह्मांड को बनाए रखती है।
            • आध्यात्मिक सूर्य (ब्रह्मज्योति) की अनंत किरणों का वर्णन करने में उपयोग किया जाता है।
            • यह हमें याद दिलाता है कि सब कुछ परमात्मा (ईशावास्यम) का है।
        """.trimIndent()
    ),

    // --- 34. DHRUVA ---
    CountingEntry(
        id = 34, nameEn = "Dhruva", nameHi = "ध्रुव", power = "10⁵⁷", scale = NumberScale.COSMIC,
        translation = "Octodecillion (Fixed)",
        detailsEn = """
            • Represents 1 Octodecillion.
            • 'Dhruva' means 'Fixed', 'Constant', or 'Pole Star'.
            • It implies a number that is stable and unchangeable.
            • In cosmology, Dhruvaloka (Pole Star) is the pivot around which the stars rotate.
            • This number represents the stability of the cosmic laws (Dharma).
            • In the Ramayana, it implies the army was as immovable as the Pole Star.
            • 1 followed by 57 zeros.
            • It represents the concept of constants in mathematics.
            • Symbolizes the eternal nature of the soul amidst changing numbers.
            • It acts as an anchor in the sea of infinite counting.
        """.trimIndent(),
        detailsHi = """
            • १ ऑक्टोडेसिलियन का प्रतिनिधित्व करता है।
            • 'ध्रुव' का अर्थ है 'स्थिर', 'नियत', या 'ध्रुव तारा'।
            • यह एक ऐसी संख्या का तात्पर्य है जो स्थिर और अपरिवर्तनीय है।
            • ब्रह्मांड विज्ञान में, ध्रुवलोक (ध्रुव तारा) वह धुरी है जिसके चारों ओर तारे घूमते हैं।
            • यह संख्या ब्रह्मांडीय नियमों (धर्म) की स्थिरता का प्रतिनिधित्व करती है।
            • रामायण में, इसका तात्पर्य है कि सेना ध्रुव तारे की तरह अचल थी।
            • १ के बाद ५७ शून्य।
            • यह गणित में स्थिरांक की अवधारणा का प्रतिनिधित्व करता है।
            • बदलती संख्याओं के बीच आत्मा की शाश्वत प्रकृति का प्रतीक है।
            • यह अनंत गिनती के समुद्र में एक लंगर के रूप में कार्य करता है।
        """.trimIndent()
    ),

    // --- 35. MAHA-DHRUVA ---
    CountingEntry(
        id = 35, nameEn = "Maha Dhruva", nameHi = "महाध्रुव", power = "10⁵⁹", scale = NumberScale.COSMIC,
        translation = "Novemdecillion",
        detailsEn = """
            • Represents 1 Novemdecillion.
            • 'The Great Constant'.
            • This is the final named number in the 'Cosmic' scale before we enter the 'Divine/Infinite' scale.
            • It represents the absolute eternity of the Supreme Abode (Vaikuntha).
            • In the Ramayana, counting stopped being about logistics here and became about awe.
            • It implies a quantity that will last forever.
            • 1 followed by 59 zeros.
            • It represents the timespan of the spiritual world (which has no end).
            • Mathematically, it is the threshold of the 'Asankhyeya' (Innumerable).
            • It signifies the point where Time meets Eternity.
        """.trimIndent(),
        detailsHi = """
            • १ नोवेमडेसिलियन का प्रतिनिधित्व करता है।
            • 'महान स्थिरांक'।
            • यह 'दिव्य/अनंत' पैमाने में प्रवेश करने से पहले 'ब्रह्मांडीय' पैमाने में अंतिम नामित संख्या है।
            • यह सर्वोच्च धाम (वैकुंठ) की पूर्ण शाश्वतता का प्रतिनिधित्व करता है।
            • रामायण में, गिनती यहाँ रसद के बारे में नहीं रही और विस्मय के बारे में हो गई।
            • इसका तात्पर्य एक ऐसी मात्रा से है जो हमेशा बनी रहेगी।
            • १ के बाद ५९ शून्य।
            • यह आध्यात्मिक दुनिया (जिसका कोई अंत नहीं है) की समय अवधि का प्रतिनिधित्व करता है।
            • गणितीय रूप से, यह 'असंख्येय' (अगणनीय) की दहलीज है।
            • यह उस बिंदु का प्रतीक है जहाँ समय अनंत काल से मिलता है।
        """.trimIndent()
    ),

    // --- 36. ASANKHYEYA ---
    CountingEntry(
        id = 36, nameEn = "Asankhyeya", nameHi = "असंख्येय", power = "10⁶¹", scale = NumberScale.DIVINE,
        translation = "Vigintillion (Innumerable)",
        detailsEn = """
            • With Asankhyeya, we enter the Divine Scale.
            • Literally translates to 'That which cannot be counted' or 'Innumerable'.
            • In Jain Cosmology, 'Asankhyeya' is a specific technical term for a vast range of time.
            • In the Ramayana, it describes the army as being beyond logistical calculation.
            • It represents the point where the human mind admits defeat in counting.
            • Mathematically assigned the value of 10^61 in this specific list.
            • It signifies the infinite souls (Jivas) inhabiting the material world.
            • "Ananta" is endless, but "Asankhyeya" is just too many to count practically.
            • Represents the grains of sand in the Ganges river.
            • It is the boundary between physics and metaphysics.
        """.trimIndent(),
        detailsHi = """
            • असंख्येय के साथ, हम दिव्य पैमाने में प्रवेश करते हैं।
            • शाब्दिक अनुवाद है 'जिसे गिना नहीं जा सकता' या 'असंख्य'।
            • जैन ब्रह्मांड विज्ञान में, 'असंख्येय' समय की एक विशाल सीमा के लिए एक विशिष्ट तकनीकी शब्द है।
            • रामायण में, यह सेना को रसद गणना से परे होने के रूप में वर्णित करता है।
            • यह उस बिंदु का प्रतिनिधित्व करता है जहाँ मानव मन गिनती में हार स्वीकार कर लेता है।
            • इस विशिष्ट सूची में गणितीय रूप से १०^६१ का मान सौंपा गया है।
            • यह भौतिक दुनिया में रहने वाली अनंत आत्माओं (जीवों) का प्रतीक है।
            • "अनंत" अंतहीन है, लेकिन "असंख्येय" व्यावहारिक रूप से गिनने के लिए बहुत अधिक है।
            • गंगा नदी में रेत के कणों का प्रतिनिधित्व करता है।
            • यह भौतिकी और तत्वमीमांसा के बीच की सीमा है।
        """.trimIndent()
    ),

    // --- 37. PADMA-ASANKHYEYA ---
    CountingEntry(
        id = 37, nameEn = "Padma Asankhyeya", nameHi = "पद्म असंख्येय", power = "10⁶³", scale = NumberScale.DIVINE,
        translation = "Hundred Vigintillion",
        detailsEn = """
            • Represents the concept of 'Innumerable multiplied by a Quadrillion'.
            • It signifies layers upon layers of innumerability.
            • Used to describe the number of past lives a soul has traversed.
            • In the Ramayana, it emphasizes that the army is not just uncountable, but expansively so.
            • It represents 1 followed by 63 zeros.
            • This number approaches the number of planck volumes in a brain cell.
            • It is a poetic expression of magnitude found in the Epics.
            • Suggests that the 'Uncountable' can still be grouped into 'Lotuses' (Padmas).
            • Symbolizes the infinite complexity of Karma.
            • It reminds us that the Universe is stranger than we can count.
        """.trimIndent(),
        detailsHi = """
            • 'एक क्वाड्रिलियन से गुणा किए गए असंख्य' की अवधारणा का प्रतिनिधित्व करता है।
            • यह असंख्यता की परतों पर परतें दर्शाता है।
            • एक आत्मा द्वारा पार किए गए पिछले जन्मों की संख्या का वर्णन करने के लिए उपयोग किया जाता है।
            • रामायण में, यह इस बात पर जोर देता है कि सेना न केवल अगणनीय है, बल्कि व्यापक रूप से ऐसी है।
            • यह १ के बाद ६३ शून्य का प्रतिनिधित्व करता है।
            • यह संख्या मस्तिष्क की कोशिका में प्लैंक आयतनों की संख्या के करीब पहुंचती है।
            • यह महाकाव्यों में पाए जाने वाले परिमाण की एक काव्यात्मक अभिव्यक्ति है।
            • सुझाव देता है कि 'अगणनीय' को अभी भी 'कमल' (पद्म) में समूहीकृत किया जा सकता है।
            • कर्म की अनंत जटिलता का प्रतीक है।
            • यह हमें याद दिलाता है कि ब्रह्मांड हमारी गिनती से कहीं अधिक विचित्र है।
        """.trimIndent()
    ),

    // --- 38. KOTI-ASANKHYEYA ---
    CountingEntry(
        id = 38, nameEn = "Koti Asankhyeya", nameHi = "कोटि असंख्येय", power = "10⁶⁵", scale = NumberScale.DIVINE,
        translation = "Unvigintillion",
        detailsEn = """
            • 'Ten Million times Innumerable'.
            • A paradox in terms: multiplying the uncountable.
            • It represents the sheer magnitude of the Lord's creation.
            • Used in descriptions of the number of universes (Brahmandas) emanating from Maha-Vishnu.
            • It is 1 followed by 65 zeros.
            • In the Ramayana, it is a testament to the divine power of Rama that attracted such a force.
            • It signifies a quantity that fills the vision in all directions.
            • Often used in prayers to describe the number of faults committed by a devotee, asking for forgiveness.
            • Represents the overwhelming nature of Maya (Illusion).
            • It stands for the exhaustion of all numerical adjectives.
        """.trimIndent(),
        detailsHi = """
            • 'दस मिलियन गुना असंख्य'।
            • शब्दों में एक विरोधाभास: अगणनीय को गुणा करना।
            • यह भगवान की सृष्टि के पूर्ण परिमाण का प्रतिनिधित्व करता है।
            • महा-विष्णु से निकलने वाले ब्रह्मांडों (ब्रह्मांडों) की संख्या के विवरण में उपयोग किया जाता है।
            • यह १ के बाद ६५ शून्य है।
            • रामायण में, यह राम की दैवीय शक्ति का एक वसीयतनामा है जिसने ऐसी शक्ति को आकर्षित किया।
            • यह एक ऐसी मात्रा का प्रतीक है जो सभी दिशाओं में दृष्टि को भर देती है।
            • अक्सर प्रार्थनाओं में भक्त द्वारा की गई गलतियों की संख्या का वर्णन करने के लिए उपयोग किया जाता है, क्षमा मांगते हुए।
            • माया (भ्रम) की भारी प्रकृति का प्रतिनिधित्व करता है।
            • यह सभी संख्यात्मक विशेषणों की थकावट का प्रतीक है।
        """.trimIndent()
    ),

    // --- 39. KOTI-KOTI ---
    CountingEntry(
        id = 39, nameEn = "Koti Koti", nameHi = "कोटि कोटि", power = "10⁶⁷", scale = NumberScale.DIVINE,
        translation = "Hundred Unvigintillion",
        detailsEn = """
            • 'Crore times Crore' (at a higher scalar context).
            • While mathematically 10^14, in this sequence it represents 10^67 (relative to the previous terms).
            • Common expression in India: "Koti Koti Pranam" (Ten million times ten million salutations).
            • It signifies infinite gratitude or infinite quantity.
            • In the sequence of the Ramayana, it appears as a multiplier of the previous 'Asankhyeya'.
            • It represents the peak of emotional counting (e.g., immense thanks).
            • 1 followed by 67 zeros.
            • It symbolizes the reflection of numbers in a hall of mirrors.
            • Used to describe the radiance of the Lord (Koti-Surya-Samaprabha - like a crore suns).
            • Represents the blinding intensity of numbers.
        """.trimIndent(),
        detailsHi = """
            • 'करोड़ गुना करोड़' (उच्च स्केलर संदर्भ में)।
            • जबकि गणितीय रूप से १०^१४, इस क्रम में यह १०^६७ (पिछले शब्दों के सापेक्ष) का प्रतिनिधित्व करता है।
            • भारत में आम अभिव्यक्ति: "कोटि कोटि प्रणाम" (करोड़ गुना करोड़ नमन)।
            • यह अनंत कृतज्ञता या अनंत मात्रा का प्रतीक है।
            • रामायण के क्रम में, यह पिछले 'असंख्येय' के गुणक के रूप में प्रकट होता है।
            • यह भावनात्मक गिनती के शिखर का प्रतिनिधित्व करता है (उदाहरण के लिए, अपार धन्यवाद)।
            • १ के बाद ६७ शून्य।
            • यह दर्पणों के हॉल में संख्याओं के प्रतिबिंब का प्रतीक है।
            • भगवान के तेज (कोटि-सूर्य-समप्रभा - एक करोड़ सूर्य की तरह) का वर्णन करने के लिए उपयोग किया जाता है।
            • संख्याओं की चकाचौंध तीव्रता का प्रतिनिधित्व करता है।
        """.trimIndent()
    ),

    // --- 40. PUNDARIKA ---
    CountingEntry(
        id = 40, nameEn = "Pundarika", nameHi = "पुण्डरीक", power = "10⁶⁹", scale = NumberScale.DIVINE,
        translation = "Duovigintillion (White Lotus)",
        detailsEn = """
            • Represents 1 Duovigintillion.
            • 'Pundarika' means 'White Lotus'.
            • It is one of the names of Vishnu (Pundarikaksha - Lotus Eyed).
            • Also represents a specific direction's Elephant (Diggaja) and a Treasure of Kubera.
            • It signifies purity amidst the massive quantity.
            • In the Ramayana, it describes a specific elite section of the army.
            • 1 followed by 69 zeros.
            • It connects counting back to divinity and beauty.
            • In Buddhist texts, Pundarika is used to describe specific hells or heavens based on count.
            • Represents the blossoming of the universe from the navel of Vishnu.
        """.trimIndent(),
        detailsHi = """
            • १ डुओविगिन्टिलियन का प्रतिनिधित्व करता है।
            • 'पुण्डरीक' का अर्थ है 'सफेद कमल'।
            • यह विष्णु के नामों में से एक है (पुण्डरीकाक्ष - कमल नयन)।
            • एक विशिष्ट दिशा के हाथी (दिग्गज) और कुबेर के खजाने का भी प्रतिनिधित्व करता है।
            • यह भारी मात्रा के बीच पवित्रता का प्रतीक है।
            • रामायण में, यह सेना के एक विशिष्ट कुलीन वर्ग का वर्णन करता है।
            • १ के बाद ६९ शून्य।
            • यह गिनती को वापस दिव्यता और सुंदरता से जोड़ता है।
            • बौद्ध ग्रंथों में, पुण्डरीक का उपयोग गिनती के आधार पर विशिष्ट नरक या स्वर्ग का वर्णन करने के लिए किया जाता है।
            • विष्णु की नाभि से ब्रह्मांड के खिलने का प्रतिनिधित्व करता है।
        """.trimIndent()
    ),

    // --- 41. PADMA-GARBHA ---
    CountingEntry(
        id = 41, nameEn = "Padma Garbha", nameHi = "पद्मगर्भ", power = "10⁷¹", scale = NumberScale.DIVINE,
        translation = "Hundred Duovigintillion",
        detailsEn = """
            • Represents 100 Duovigintillion.
            • 'Womb of the Lotus'.
            • This refers to Lord Brahma, who was born inside the Lotus (Padma-Garbha).
            • It represents the source of all creation.
            • The number signifies the potential for creating universes.
            • In the Ramayana, it implies an army size capable of birthing a new order.
            • 1 followed by 71 zeros.
            • It represents the containment of the infinite within the finite (the womb).
            • Used in philosophical texts to describe the enclosed universe.
            • Symbolizes the fertility of nature (Prakriti).
        """.trimIndent(),
        detailsHi = """
            • १०० डुओविगिन्टिलियन का प्रतिनिधित्व करता है।
            • 'कमल का गर्भ'।
            • यह भगवान ब्रह्मा को संदर्भित करता है, जो कमल (पद्म-गर्भ) के अंदर पैदा हुए थे।
            • यह सारी सृष्टि के स्रोत का प्रतिनिधित्व करता है।
            • संख्या ब्रह्मांड बनाने की क्षमता को दर्शाती है।
            • रामायण में, इसका तात्पर्य एक ऐसी सेना के आकार से है जो एक नई व्यवस्था को जन्म देने में सक्षम है।
            • १ के बाद ७१ शून्य।
            • यह सीमित (गर्भ) के भीतर अनंत के नियंत्रण का प्रतिनिधित्व करता है।
            • संलग्न ब्रह्मांड का वर्णन करने के लिए दार्शनिक ग्रंथों में उपयोग किया जाता है।
            • प्रकृति की उर्वरता का प्रतीक है।
        """.trimIndent()
    ),

    // --- 42. SAHASRA-ASANKHYEYA ---
    CountingEntry(
        id = 42, nameEn = "Sahasra Asankhyeya", nameHi = "सहस्र असंख्येय", power = "10⁷³", scale = NumberScale.DIVINE,
        translation = "Trevigintillion",
        detailsEn = """
            • 'Thousand times Innumerable'.
            • This is one of the final multipliers in the Ramayana list.
            • It represents a quantity that is 1,000 times beyond human comprehension.
            • Used to describe the rays of the sun or the power of the Sudarshana Chakra.
            • 1 followed by 73 zeros.
            • It signifies the ultimate abundance.
            • In the context of the war, it meant the entire globe was covered with Vanaras.
            • Represents the saturation point of material counting.
            • It prepares the mind for the concept of 'Ananta' (Infinity).
            • A testament to the ancient Indian fascination with large numbers.
        """.trimIndent(),
        detailsHi = """
            • 'हजार गुना असंख्य'।
            • यह रामायण सूची में अंतिम गुणकों में से एक है।
            • यह एक ऐसी मात्रा का प्रतिनिधित्व करता है जो मानवीय समझ से १,००० गुना परे है।
            • सूर्य की किरणों या सुदर्शन चक्र की शक्ति का वर्णन करने के लिए उपयोग किया जाता है।
            • १ के बाद ७३ शून्य।
            • यह परम प्रचुरता का प्रतीक है।
            • युद्ध के संदर्भ में, इसका मतलब था कि पूरी दुनिया वानरों से ढकी हुई थी।
            • भौतिक गिनती के संतृप्ति बिंदु का प्रतिनिधित्व करता है।
            • यह मन को 'अनंत' की अवधारणा के लिए तैयार करता है।
            • बड़ी संख्याओं के साथ प्राचीन भारतीय आकर्षण का एक वसीयतनामा।
        """.trimIndent()
    ),

    // --- 43. ADITYA-SANKHYA ---
    CountingEntry(
        id = 43, nameEn = "Adityasankhya", nameHi = "आदित्यसंख्या", power = "—", scale = NumberScale.DIVINE,
        translation = "Solar Count / Countless",
        detailsEn = """
            • 'Count as many as the rays of the Sun'.
            • This is a metaphorical number representing radiance and ubiquity.
            • In the Ramayana, counting stops using specific names and uses comparisons.
            • It implies that just as one cannot count the sunbeams, one cannot count this army.
            • Represents the illumination of knowledge.
            • In Vedic math, it is a variable for 'Innumerable'.
            • Symbolizes the omnipresence of the Divine.
            • The 12 Adityas are the solar deities; this number relates to their total energy.
            • It represents the blinding light of truth.
            • The limit of visual counting.
        """.trimIndent(),
        detailsHi = """
            • 'सूर्य की किरणों जितनी गिनती'।
            • यह एक रूपक संख्या है जो चमक और सर्वव्यापकता का प्रतिनिधित्व करती है।
            • रामायण में, विशिष्ट नामों का उपयोग करके गिनती रुक जाती है और तुलना का उपयोग करती है।
            • इसका तात्पर्य है कि जिस प्रकार कोई सूर्य की किरणों को नहीं गिन सकता, उसी प्रकार कोई इस सेना को भी नहीं गिन सकता।
            • ज्ञान के प्रकाश का प्रतिनिधित्व करता है।
            • वैदिक गणित में, यह 'असंख्य' के लिए एक चर है।
            • परमात्मा की सर्वव्यापकता का प्रतीक है।
            • १२ आदित्य सौर देवता हैं; यह संख्या उनकी कुल ऊर्जा से संबंधित है।
            • यह सत्य के चकाचौंध प्रकाश का प्रतिनिधित्व करता है।
            • दृश्य गिनती की सीमा।
        """.trimIndent()
    ),

    // --- 44. ANANTA ---
    CountingEntry(
        id = 44, nameEn = "Ananta", nameHi = "अनन्त", power = "∞", scale = NumberScale.DIVINE,
        translation = "Infinity / Endless",
        detailsEn = """
            • Ananta means 'Without End'.
            • It is the name of the Divine Serpent (Sesha Naga) who holds the universe.
            • In Indian mathematics, Ananta was distinct from a very large number; it was a concept where adding or removing did not change the value.
            • "Om Purnamadah..." describes the properties of Ananta.
            • It represents the nature of God: Limitless.
            • In counting lists, it appears towards the end to signify that counting has reached the limit of human comprehension.
            • It is associated with Time (Kaala) which is endless.
            • Ananta is the point where mathematics merges into spirituality.
            • It represents a loop, the ouroboros.
            • Ultimately, only the Supreme Lord is Ananta.
        """.trimIndent(),
        detailsHi = """
            • अनंत का अर्थ है 'जिसका कोई अंत न हो'।
            • यह दिव्य सर्प (शेष नाग) का नाम है जो ब्रह्मांड को धारण करता है।
            • भारतीय गणित में, अनंत एक बहुत बड़ी संख्या से अलग था; यह एक ऐसी अवधारणा थी जहाँ जोड़ने या हटाने से मान नहीं बदलता था।
            • "ॐ पूर्णमदः..." अनंत के गुणों का वर्णन करता है।
            • यह ईश्वर की प्रकृति का प्रतिनिधित्व करता है: असीमित।
            • गिनती की सूचियों में, यह अंत की ओर यह दर्शाने के लिए प्रकट होता है कि गिनती मानवीय समझ की सीमा तक पहुँच गई है।
            • यह समय (काल) से जुड़ा है जो अंतहीन है।
            • अनंत वह बिंदु है जहाँ गणित आध्यात्मिकता में विलीन हो जाता है।
            • यह एक लूप, यूरोबोरोस का प्रतिनिधित्व करता है।
            • अंततः, केवल परमेश्वर ही अनंत हैं।
        """.trimIndent()
    ),

    // --- 45. AVYAYA ---
    CountingEntry(
        id = 45, nameEn = "Avyaya", nameHi = "अव्यय", power = "—", scale = NumberScale.DIVINE,
        translation = "Indestructible / Eternal",
        detailsEn = """
            • 'Avyaya' means 'That which does not decay' or 'Imperishable'.
            • In Sanskrit grammar, it refers to indeclinable words.
            • As a number, it represents the state beyond entropy.
            • While Ananta is endless extension, Avyaya is eternal duration.
            • It describes the spiritual soul (Atman) and the Supreme Lord (Krishna is Avyaya Purusha).
            • It signifies a quantity that cannot be diminished by Time.
            • In the Ramayana, it implies the army's spirit was unbreakable.
            • Represents the spiritual world (Vaikuntha) which survives the cosmic dissolution.
            • It is the number of immortality (Amrita).
            • It represents the changeless constant in the equation of life.
        """.trimIndent(),
        detailsHi = """
            • 'अव्यय' का अर्थ है 'जो क्षय नहीं होता' या 'अविनाशी'।
            • संस्कृत व्याकरण में, यह अव्यय शब्दों को संदर्भित करता है।
            • एक संख्या के रूप में, यह एन्ट्रॉपी (विकार) से परे की स्थिति का प्रतिनिधित्व करता है।
            • जबकि अनंत अंतहीन विस्तार है, अव्यय शाश्वत अवधि है।
            • यह आध्यात्मिक आत्मा (आत्मा) और परम भगवान (कृष्ण अव्यय पुरुष हैं) का वर्णन करता है।
            • यह एक ऐसी मात्रा का प्रतीक है जिसे समय द्वारा कम नहीं किया जा सकता है।
            • रामायण में, इसका तात्पर्य है कि सेना की भावना अटूट थी।
            • आध्यात्मिक दुनिया (वैकुंठ) का प्रतिनिधित्व करता है जो ब्रह्मांडीय विघटन से बच जाती है।
            • यह अमरता (अमृत) की संख्या है।
            • यह जीवन के समीकरण में अपरिवर्तनीय स्थिरांक का प्रतिनिधित्व करता है।
        """.trimIndent()
    ),

    // --- 46. LOKADHATU ---
    CountingEntry(
        id = 46, nameEn = "Lokadhatu", nameHi = "लोकधातु", power = "—", scale = NumberScale.DIVINE,
        translation = "Total Cosmic Systems",
        detailsEn = """
            • Represents the sum total of all World Systems.
            • In Buddhist and Hindu cosmology, a Lokadhatu is a unit of the multiverse.
            • It implies counting not just soldiers or stars, but entire universes.
            • A 'Great Trichiliocosm' (Three-thousand-fold world system) is a concept in ancient texts.
            • It signifies the Multiverse theory inherent in Indian thought.
            • In the Ramayana, it implies forces gathered from across the worlds.
            • It represents the container of all existence.
            • Mathematically, it is the set of all sets.
            • Used to describe the jurisdiction of a Buddha or a specific Avatar.
            • It is the macrocosm in a single word.
        """.trimIndent(),
        detailsHi = """
            • सभी विश्व प्रणालियों के कुल योग का प्रतिनिधित्व करता है।
            • बौद्ध और हिंदू ब्रह्मांड विज्ञान में, लोकधातु मल्टीवर्स की एक इकाई है।
            • इसका तात्पर्य केवल सैनिकों या तारों की नहीं, बल्कि पूरे ब्रह्मांडों की गिनती करना है।
            • 'महान त्रि-सहस्र' (तीन हजार गुना विश्व प्रणाली) प्राचीन ग्रंथों में एक अवधारणा है।
            • यह भारतीय विचार में निहित मल्टीवर्स सिद्धांत को दर्शाता है।
            • रामायण में, इसका तात्पर्य दुनिया भर से एकत्रित की गई ताकतों से है।
            • यह सभी अस्तित्व के पात्र का प्रतिनिधित्व करता है।
            • गणितीय रूप से, यह सभी समुच्चयों का समुच्चय है।
            • बुद्ध या विशिष्ट अवतार के अधिकार क्षेत्र का वर्णन करने के लिए उपयोग किया जाता है।
            • यह एक शब्द में स्थूल जगत है।
        """.trimIndent()
    ),

    // --- 47. BRAHMA-SANKHYA ---
    CountingEntry(
        id = 47, nameEn = "Brahma Sankhya", nameHi = "ब्रह्मसंख्या", power = "Supreme", scale = NumberScale.DIVINE,
        translation = "The Ultimate Divine Number",
        detailsEn = """
            • This is the ultimate limit of the named numbers in ancient texts.
            • It refers to the calculation of Brahma's lifespan or the totality of creation.
            • Beyond this, words fail to describe quantity.
            • It implies the total knowledge of the Creator.
            • In the Buddhist text Lalitavistara, the Buddha lists numbers even beyond this (up to 10^421), but in the Vedic context, Brahma Sankhya is the summit.
            • It represents the entire Cosmic Manifestation.
            • Knowing this number is equivalent to knowing the secrets of the universe.
            • It is the sum of all atoms in the universe.
            • It is the silence after the chant.
            • It is the numeric representation of OM.
        """.trimIndent(),
        detailsHi = """
            • यह प्राचीन ग्रंथों में नामित संख्याओं की अंतिम सीमा है।
            • यह ब्रह्मा के जीवनकाल या सृष्टि की समग्रता की गणना को संदर्भित करता है।
            • इसके आगे, शब्द मात्रा का वर्णन करने में विफल रहते हैं।
            • इसका तात्पर्य रचयिता के कुल ज्ञान से है।
            • बौद्ध पाठ ललितविस्तर में, बुद्ध इससे भी आगे (१०^४२१ तक) की संख्याओं को सूचीबद्ध करते हैं, लेकिन वैदिक संदर्भ में, ब्रह्मसंख्या शिखर है।
            • यह संपूर्ण ब्रह्मांडीय अभिव्यक्ति का प्रतिनिधित्व करता है।
            • इस संख्या को जानना ब्रह्मांड के रहस्यों को जानने के बराबर है।
            • यह ब्रह्मांड के सभी परमाणुओं का योग है।
            • यह मंत्र के बाद का मौन है।
            • यह ॐ का संख्यात्मक प्रतिनिधित्व है।
        """.trimIndent()
    )
)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HindiCountingScreen(onBackPress: () -> Unit) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(
        topBar = {
            LargeTopAppBar(
                title = {
                    Column {
                        Text("Vedic Mathematics", fontWeight = FontWeight.Bold, color = TextBlack)
                        Text("The Scale of the Universe (10⁰ - 10¹⁹+)", style = MaterialTheme.typography.labelMedium, color = VedicOrange)
                    }
                },
                colors = TopAppBarDefaults.largeTopAppBarColors(containerColor = MainBg, scrolledContainerColor = Color.White, titleContentColor = TextBlack),
                scrollBehavior = scrollBehavior
            )
        }, containerColor = MainBg
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).nestedScroll(scrollBehavior.nestedScrollConnection),
            contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { TopBannerImage() }
            item { IntroHeaderCard() }
            items(countingList) { ExpandableNumberCard(it) }
            item {
                Spacer(Modifier.height(32.dp))
                Text("Source: Valmiki Ramayana (Yuddha Kanda) & Vishnu Purana", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, style = MaterialTheme.typography.labelSmall, color = TextGray)
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}
@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun TopBannerImage() {
    var isImageExpanded by remember { mutableStateOf(false) }

    if (isImageExpanded) {
        Dialog(
            onDismissRequest = { isImageExpanded = false },
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                decorFitsSystemWindows = false, // <-- FIX 1: Draws edge-to-edge under status/nav bars
                dismissOnBackPress = true,
                dismissOnClickOutside = true
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.95f)) // Slightly darker for a cinematic feel
                    .clickable { isImageExpanded = false }, // Close on background tap
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable._666n5p3b1rmt0cw1pbrqp2arc),
                    contentDescription = "Tridev Expanded",
                    modifier = Modifier
                        .fillMaxSize() // <-- FIX 2: Ensures the image bounds perfectly to the screen
                        .padding(horizontal = 8.dp) // Slight padding so it doesn't touch the exact edges
                        .pointerInput(Unit) {
                            // <-- FIX 3: Consumes the tap without showing an ugly grey ripple effect
                            detectTapGestures(onTap = { /* Do nothing */ })
                        },
                    contentScale = ContentScale.Fit
                )

                // Close button at top right
                IconButton(
                    onClick = { isImageExpanded = false },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        // Added padding to account for the status bar since we are drawing under it now
                        .padding(top = 48.dp, end = 16.dp)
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
            .height(210.dp)
            .clickable { isImageExpanded = true },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Image(
            painter = painterResource(R.drawable._666n5p3b1rmt0cw1pbrqp2arc),
            contentDescription = "Tridev",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun IntroHeaderCard() {
    Card(shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(2.dp), modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, BorderColor)) {
        Column(Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(color = VedicOrange.copy(alpha = 0.1f), shape = CircleShape, modifier = Modifier.size(48.dp)) {
                    Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.Calculate, null, tint = VedicOrange, modifier = Modifier.size(24.dp)) }
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text("From Shunya to Ananta", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = TextBlack)
                    Text("Exponential Scales", style = MaterialTheme.typography.bodySmall, color = TextGray)
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("Ancient Indian mathematicians counted numbers far exceeding modern Billions. They needed these vast numbers to calculate the age of Brahma, the distance to stars, and the size of cosmic armies.", style = MaterialTheme.typography.bodyMedium, color = TextBlack.copy(alpha = 0.8f), lineHeight = 20.sp)
            Spacer(Modifier.height(12.dp)); Divider(color = BorderColor); Spacer(Modifier.height(12.dp))
            Text("प्राचीन भारतीय गणितज्ञों ने आधुनिक अरबों से कहीं अधिक संख्याओं की गणना की। उन्हें ब्रह्मा की आयु और ब्रह्मांडीय सेनाओं के आकार की गणना करने के लिए इन विशाल संख्याओं की आवश्यकता थी।", style = MaterialTheme.typography.bodyMedium, color = VedicOrange, lineHeight = 20.sp)
        }
    }
}

@Composable
fun ExpandableNumberCard(item: CountingEntry) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize(spring(Spring.DampingRatioLowBouncy, Spring.StiffnessLow)).shadow(2.dp, RoundedCornerShape(12.dp)).clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = CardBg), border = BorderStroke(1.dp, if(expanded) item.scale.color else Color.Transparent), shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(shape = CircleShape, color = item.scale.color.copy(alpha = 0.1f), modifier = Modifier.size(44.dp), border = BorderStroke(1.dp, item.scale.color.copy(0.2f))) {
                        Box(contentAlignment = Alignment.Center) { Text("${item.id}", fontWeight = FontWeight.Bold, color = item.scale.color, style = MaterialTheme.typography.titleMedium) }
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(item.nameHi, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = TextBlack)
                        Text(item.nameEn, style = MaterialTheme.typography.bodyMedium, color = TextGray)
                    }
                }
                Surface(color = Color.White, shape = RoundedCornerShape(8.dp), border = BorderStroke(1.dp, BorderColor), shadowElevation = 1.dp) {
                    Text(item.power, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), style = MaterialTheme.typography.titleMedium, color = item.scale.color, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.TrendingUp, null, tint = item.scale.color, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
                Text("${item.scale.label} • ${item.translation}", style = MaterialTheme.typography.labelSmall, color = item.scale.color, fontWeight = FontWeight.Bold)
            }
            if (expanded) {
                Spacer(Modifier.height(16.dp)); Divider(color = BorderColor); Spacer(Modifier.height(16.dp))
                Text("Significance & History:", style = MaterialTheme.typography.labelMedium, color = VedicOrange, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp)); Text(item.detailsEn, style = MaterialTheme.typography.bodyMedium, color = TextBlack.copy(0.8f), lineHeight = 22.sp)
                Spacer(Modifier.height(16.dp))
                Text("महत्व और इतिहास:", style = MaterialTheme.typography.labelMedium, color = VedicOrange, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp)); Text(item.detailsHi, style = MaterialTheme.typography.bodyMedium, color = TextGray, lineHeight = 22.sp)
            } else {
                Spacer(Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Text("Tap for details", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                    Icon(Icons.Default.KeyboardArrowDown, null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}