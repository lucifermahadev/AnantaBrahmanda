package com.brahmanda.ui.screens.loka

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.Crossfade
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
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// ====================================================================
// 1. THEME & COLORS
// ====================================================================

private object LokaTheme {
    val WhiteBackground = Color(0xFFFFFFFF)
    val OffWhite = Color(0xFFFAFAFA)

    // Accents
    val DivineGold = Color(0xFFFFA000)
    val CelestialBlue = Color(0xFF1565C0)   // Upper Worlds
    val EarthGreen = Color(0xFF388E3C)      // Middle World
    val NetherRed = Color(0xFFD32F2F)       // Lower Worlds
    val NebulaViolet = Color(0xFF6A1B9A)    // Science/Abstract
    val GoldTreasure = Color(0xFFF9A825)
    val SpiritGrey = Color(0xFF616161)

    // Backgrounds for 14 Lokas
    val UpperBg = Color(0xFFF0F8FF) // Alice Blue
    val MiddleBg = Color(0xFFF1F8E9) // Light Greenish
    val LowerBg = Color(0xFFFFF0F0) // Light Red/Pink

    val TextDark = Color(0xFF212121)
    val TextLight = Color(0xFF757575)
}

// ====================================================================
// 2. DATA MODELS
// ====================================================================

// --- Model for 14 Planetary Systems ---
enum class LokaType(val color: Color, val bg: Color, val label: String) {
    UPPER(LokaTheme.CelestialBlue, LokaTheme.UpperBg, "Urdhva Loka (Divine)"),
    MIDDLE(LokaTheme.EarthGreen, LokaTheme.MiddleBg, "Madhya Loka (Earth)"),
    LOWER(LokaTheme.NetherRed, LokaTheme.LowerBg, "Adho Loka (Subterranean)")
}

data class LokaEntry(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val type: LokaType,
    val ruler: String,
    val height: String, // Distance data
    val detailsEn: String,
    val detailsHi: String,
    val icon: ImageVector
)

// --- Model for Parallel Realms ---
data class LokaInfo(
    val titleEn: String, val titleHi: String,
    val descEn: String, val descHi: String,
    val icon: ImageVector,
    val accentColor: Color
)

// --- Model for Science ---
data class ScientificConcept(
    val name: String,
    val scienceMatch: String,
    val detailsEn: String,
    val detailsHi: String
)

// ====================================================================
// 3. REPOSITORY (ALL DATA RESTORED)
// ====================================================================

// --- A. THE 14 PLANETARY SYSTEMS (Full Descriptions) ---
private val lokaList = listOf(
    // URDHVA LOKAS
    LokaEntry(
        id = 1,
        nameEn = "Satya-Loka (Brahma-Loka)",
        nameHi = "सत्यलोक (ब्रह्मलोक)",
        type = LokaType.UPPER,
        ruler = "Lord Brahma",
        height = "+3,029,000,000 Km",
        icon = Icons.Default.SelfImprovement,
        detailsEn = """
            • Satyaloka is the highest planetary system in the material universe, the abode of Lord Brahma.
            • It is located on the lotus flower that sprouted from the navel of Garbhodakasayi Vishnu.
            • The residents here possess a lifespan equal to Brahma (311 trillion years) and have no anxiety, old age, or death until the final dissolution.
            • Great sages and perfected souls who have transcended material desires reside here, constantly reciting the Vedas.
            • At the end of the Kalpa, the residents of Satyaloka attain liberation (Moksha) along with Brahma.
            • There is no need for sun or moon here; the body of Brahma illuminates the entire realm.
            • It is reachable only by those who have performed intense penance and have zero attachment to the material world.
            • The Ganges river (Mandakini) falls from the toe of Vishnu onto this planet before descending to lower worlds.
            • Mental communication is the norm; thoughts are instantly manifested.
            • It is the final frontier before the spiritual sky (Vaikuntha).
        """.trimIndent(),
        detailsHi = """
            • सत्यलोक भौतिक ब्रह्मांड का सर्वोच्च लोक है, जो भगवान ब्रह्मा का निवास स्थान है।
            • यह उस कमल के फूल पर स्थित है जो गर्भोदकशायी विष्णु की नाभि से निकला था।
            • यहाँ के निवासियों की आयु ब्रह्मा (३११ खरब वर्ष) के बराबर होती है और प्रलय तक उन्हें कोई चिंता, बुढ़ापा या मृत्यु नहीं होती।
            • महान ऋषि और सिद्ध आत्माएं जिन्होंने भौतिक इच्छाओं को त्याग दिया है, वे यहाँ निवास करते हैं और निरंतर वेदों का पाठ करते हैं।
            • कल्प के अंत में, सत्यलोक के निवासी ब्रह्मा के साथ मोक्ष प्राप्त करते हैं।
            • यहाँ सूर्य या चंद्रमा की आवश्यकता नहीं है; ब्रह्मा का शरीर पूरे लोक को प्रकाशित करता है।
            • यहाँ केवल वे ही पहुँच सकते हैं जिन्होंने कठोर तपस्या की है और जिनका भौतिक संसार से कोई मोह नहीं है।
            • गंगा नदी (मंदाकिनी) निचले लोकों में उतरने से पहले विष्णु के अंगूठे से इस लोक पर गिरती है।
            • यहाँ मानसिक संचार सामान्य है; विचार तुरंत प्रकट होते हैं।
            • यह आध्यात्मिक आकाश (वैकुंठ) से पहले अंतिम सीमा है।
        """.trimIndent()
    ),

    LokaEntry(
        id = 2,
        nameEn = "Tapa-Loka",
        nameHi = "तपलोक",
        type = LokaType.UPPER,
        ruler = "The Four Kumaras",
        height = "+1,560,000,000 Km",
        icon = Icons.Default.LocalFireDepartment,
        detailsEn = """
            • Tapaloka is the realm of eternal austerities (Tapasya).
            • It is the residence of the four Kumaras (Sanaka, Sanandana, Sanatana, Sanat-kumara), the mind-born sons of Brahma.
            • The inhabitants here are 'Urdhva-retas', meaning they have perfectly sublimated their sexual energy into spiritual power.
            • They possess such mystic power that they can travel anywhere in the universe without mechanical aid.
            • When the lower three worlds are destroyed by fire at the end of Brahma's day, the heat reaches up to Maharloka, but Tapaloka remains cool.
            • The residents live in a state of constant meditation on the Supreme Brahman.
            • There is no duality of happiness and distress here; it is a state of pure existence.
            • Only those who have maintained unbroken celibacy (Naishthika Brahmachari) for life can enter this realm.
            • The sages here instruct others on the path of detachment (Vairagya).
            • It is said that the sound of the Vedas hums naturally in the atmosphere of this world.
        """.trimIndent(),
        detailsHi = """
            • तपलोक शाश्वत तपस्या का लोक है।
            • यह ब्रह्मा के मानस पुत्रों, चार कुमारों (सनक, सनंदन, सनातन, सनत-कुमार) का निवास स्थान है।
            • यहाँ के निवासी 'ऊर्ध्व-रेतस' हैं, जिसका अर्थ है कि उन्होंने अपनी यौन ऊर्जा को पूरी तरह से आध्यात्मिक शक्ति में बदल दिया है।
            • उनके पास ऐसी रहस्यमय शक्ति है कि वे बिना किसी यांत्रिक सहायता के ब्रह्मांड में कहीं भी यात्रा कर सकते हैं।
            • जब ब्रह्मा के दिन के अंत में नीचे के तीन लोक आग से नष्ट हो जाते हैं, तो गर्मी महर्लोक तक पहुँचती है, लेकिन तपलोक ठंडा रहता है।
            • निवासी परब्रह्म के निरंतर ध्यान की स्थिति में रहते हैं।
            • यहाँ सुख और दुख का कोई द्वंद्व नहीं है; यह शुद्ध अस्तित्व की स्थिति है।
            • केवल वे ही इस लोक में प्रवेश कर सकते हैं जिन्होंने जीवन भर अखंड ब्रह्मचर्य (नैष्ठिक ब्रह्मचारी) का पालन किया है।
            • यहाँ के ऋषि दूसरों को वैराग्य का मार्ग सिखाते हैं।
            • कहा जाता है कि इस लोक के वातावरण में वेदों की ध्वनि स्वाभाविक रूप से गूंजती रहती है।
        """.trimIndent()
    ),

    LokaEntry(
        id = 3,
        nameEn = "Jana-Loka",
        nameHi = "जनलोक",
        type = LokaType.UPPER,
        ruler = "Sons of Brahma",
        height = "+1,040,000,000 Km",
        icon = Icons.Default.People,
        detailsEn = """
            • Janaloka is the planet of 'Generation' or creative potency.
            • It is populated by great saints and sages who are sons of Brahma (Prajapatis) but did not take vows of absolute celibacy.
            • While they are involved in creation, they remain unattached to the material results.
            • During the partial devastation (end of Brahma's day), sages from lower worlds like Maharloka flee to Janaloka for safety.
            • The happiness experienced here is millions of times greater than that of the heavenly planets (Swarga).
            • The residents are constantly engaged in discussions about the Supreme Personality of Godhead.
            • They have the power to travel freely between the upper planetary systems.
            • Their bodies are not made of gross earth, water, or fire, but of pure intelligence and ego.
            • It serves as a sanctuary for wisdom when the lower universe is in chaos.
            • Access is granted to those who have mastered the control of the senses and breath (Pranayama).
        """.trimIndent(),
        detailsHi = """
            • जनलोक 'सृजन' या रचनात्मक शक्ति का ग्रह है।
            • यह महान संतों और ऋषियों से आबाद है जो ब्रह्मा के पुत्र (प्रजापति) हैं।
            • यद्यपि वे सृष्टि में शामिल हैं, लेकिन वे भौतिक परिणामों से अनासक्त रहते हैं।
            • आंशिक प्रलय (ब्रह्मा के दिन के अंत) के दौरान, महर्लोक जैसे निचले लोकों के ऋषि सुरक्षा के लिए जनलोक भाग जाते हैं।
            • यहाँ अनुभव किया गया सुख स्वर्ग के ग्रहों की तुलना में लाखों गुना अधिक है।
            • निवासी निरंतर भगवान के बारे में चर्चा में लगे रहते हैं।
            • उनके पास ऊपरी ग्रह प्रणालियों के बीच स्वतंत्र रूप से यात्रा करने की शक्ति है।
            • उनके शरीर स्थूल पृथ्वी, जल या अग्नि से नहीं, बल्कि शुद्ध बुद्धि और अहंकार से बने हैं।
            • जब निचला ब्रह्मांड अराजकता में होता है तो यह ज्ञान के लिए एक अभयारण्य के रूप में कार्य करता है।
            • यहाँ उन लोगों को प्रवेश मिलता है जिन्होंने इंद्रियों और श्वास (प्राणायाम) के नियंत्रण में महारत हासिल की है।
        """.trimIndent()
    ),

    LokaEntry(
        id = 4,
        nameEn = "Mahar-Loka",
        nameHi = "महर्लोक",
        type = LokaType.UPPER,
        ruler = "Bhrigu & Saptarishis",
        height = "+130,000,000 Km",
        icon = Icons.Default.Stars,
        detailsEn = """
            • Maharloka is the abode of great sages (Mahatmas) like Bhrigu Muni and other Prajapatis.
            • Those who perform great Yajnas (sacrifices) and charity without expecting returns reach this plane.
            • The life span of residents here is one day of Brahma (4.32 billion years).
            • When the fire of devastation from Sankarshana burns the three lower worlds, the heat reaches here.
            • Due to this heat, the residents travel up to Janaloka during the night of Brahma.
            • It acts as a middle ground between the temporary lower heavens and the eternal upper heavens.
            • The sages here constantly worship the Lord in His form of Yajna-Purusha.
            • It is a place of immense knowledge where the Vedas are preserved during the chaos of Yuga cycles.
            • The residents have bodies made of pure energy (Tejas).
            • They witness the cycles of creation and destruction of the earth below without being affected personally.
        """.trimIndent(),
        detailsHi = """
            • महर्लोक भृगु मुनि और अन्य प्रजापतियों जैसे महान ऋषियों (महात्माओं) का निवास स्थान है।
            • जो लोग बिना किसी फल की अपेक्षा के महान यज्ञ और दान करते हैं, वे इस लोक में पहुँचते हैं।
            • यहाँ के निवासियों का जीवन काल ब्रह्मा का एक दिन (४.३२ अरब वर्ष) है।
            • जब संकर्षण की प्रलय की अग्नि नीचे के तीन लोकों को जलाती है, तो गर्मी यहाँ तक पहुँचती है।
            • इस गर्मी के कारण, निवासी ब्रह्मा की रात के दौरान जनलोक चले जाते हैं।
            • यह अस्थायी निचले स्वर्ग और शाश्वत ऊपरी स्वर्ग के बीच एक मध्य मैदान के रूप में कार्य करता है।
            • यहाँ के ऋषि निरंतर यज्ञ-पुरुष के रूप में भगवान की पूजा करते हैं।
            • यह अपार ज्ञान का स्थान है जहाँ युग चक्रों की अराजकता के दौरान वेदों को संरक्षित किया जाता है।
            • निवासियों के शरीर शुद्ध ऊर्जा (तेज) से बने होते हैं।
            • वे व्यक्तिगत रूप से प्रभावित हुए बिना नीचे पृथ्वी के निर्माण और विनाश के चक्रों को देखते हैं।
        """.trimIndent()
    ),

    LokaEntry(
        id = 5,
        nameEn = "Svar-Loka (Swarga/Indraloka)",
        nameHi = "स्वर्गलोक (इन्द्रलोक)",
        type = LokaType.UPPER,
        ruler = "King Indra",
        height = "Solar System Region",
        icon = Icons.Default.WbCloudy,
        detailsEn = """
            • Svarloka is the famous 'Heaven' ruled by King Indra and the 330 million Devas.
            • It contains the capital city Amaravati and the wish-fulfilling gardens of Nandana Kanan.
            • The residents partake in 'Soma-rasa' (elixir of immortality) and enjoy immense material pleasures.
            • However, residence here is temporary. Once the pious credits (Punya) are exhausted, the soul falls back to Earth.
            • It is the destination for those who perform the Karma-kanda rituals of the Vedas perfectly.
            • Major celestial personalities like the Sun (Surya), Moon (Chandra), and Brihaspati reside in this orbit.
            • Beautiful Apsaras (dancers) and Gandharvas (musicians) entertain the inhabitants.
            • Despite the luxury, there is envy and fear (especially Indra's fear of losing his throne).
            • It is constantly at war with the Asuras (Demons) from the lower planets.
            • True spiritualists consider Swarga a 'golden cage' that distracts from ultimate Moksha.
        """.trimIndent(),
        detailsHi = """
            • स्वर्गलोक प्रसिद्ध 'स्वर्ग' है जिस पर राजा इंद्र और ३३ कोटि देवताओं का शासन है।
            • इसमें राजधानी अमरावती और नंदन कानन के कल्पवृक्ष (इच्छा पूरी करने वाले) उद्यान हैं।
            • निवासी 'सोम-रस' (अमृत) का पान करते हैं और अपार भौतिक सुखों का आनंद लेते हैं।
            • हालाँकि, यहाँ का निवास अस्थायी है। एक बार पुण्य क्षीण हो जाने पर, आत्मा वापस पृथ्वी पर गिर जाती है।
            • यह उन लोगों के लिए गंतव्य है जो वेदों के कर्म-कांड अनुष्ठानों को पूर्णता से करते हैं।
            • सूर्य, चंद्र और बृहस्पति जैसे प्रमुख खगोलीय व्यक्तित्व इसी कक्षा में निवास करते हैं।
            • सुंदर अप्सराएं (नर्तकियां) और गंधर्व (संगीतकार) निवासियों का मनोरंजन करते हैं।
            • विलासिता के बावजूद, यहाँ ईर्ष्या और भय (विशेष रूप से अपना सिंहासन खोने का इंद्र का डर) बना रहता है।
            • यह निचले ग्रहों के असुरों के साथ निरंतर युद्ध में रहता है।
            • सच्चे अध्यात्मवादी स्वर्ग को एक 'सोने का पिंजरा' मानते हैं जो परम मोक्ष से भटकाता है।
        """.trimIndent()
    ),

    LokaEntry(
        id = 6,
        nameEn = "Bhuvar-Loka",
        nameHi = "भुवर्लोक (अंतरिक्ष)",
        type = LokaType.UPPER,
        ruler = "Vayu / Yakshas",
        height = "Atmosphere to Sun",
        icon = Icons.Default.Air,
        detailsEn = """
            • Bhuvarloka represents the space between the Earth and the Sun (the atmosphere and immediate space).
            • It is the abode of semi-divine beings like Yakshas, Rakshasas, Ghosts (Pretas), and Siddhas.
            • The Siddhas living here are born with mystic powers and can travel through space without machines.
            • It is a subtle realm where beings who have not yet attained a gross body or are in transition reside.
            • The air element is predominant here.
            • Many spirits who are attached to their previous lives on earth hover in this region.
            • It is considered a region of great activity and movement.
            • The Charanas (celestial bards) and Vidyadharas also frequent this plane.
            • While superior to Earth in power, it is still a place of desire and subtle suffering.
            • Yogis who have not fully perfected their path often traverse through this region.
        """.trimIndent(),
        detailsHi = """
            • भुवर्लोक पृथ्वी और सूर्य (वायुमंडल और निकटतम अंतरिक्ष) के बीच के स्थान का प्रतिनिधित्व करता है।
            • यह यक्ष, राक्षस, भूत (प्रेत) और सिद्ध जैसे अर्ध-दिव्य प्राणियों का निवास स्थान है।
            • यहाँ रहने वाले सिद्ध रहस्यमय शक्तियों के साथ पैदा होते हैं और मशीनों के बिना अंतरिक्ष में यात्रा कर सकते हैं।
            • यह एक सूक्ष्म लोक है जहाँ वे प्राणी रहते हैं जिन्होंने अभी तक स्थूल शरीर प्राप्त नहीं किया है या संक्रमण में हैं।
            • यहाँ वायु तत्व की प्रधानता है।
            • कई आत्माएं जो पृथ्वी पर अपने पिछले जन्मों से जुड़ी हैं, इस क्षेत्र में मंडराती रहती हैं।
            • इसे महान गतिविधि और आंदोलन का क्षेत्र माना जाता है।
            • चारण (दिव्य भाट) और विद्याधर भी अक्सर इस लोक में आते-जाते हैं।
            • शक्ति में पृथ्वी से श्रेष्ठ होते हुए भी, यह अभी भी इच्छा और सूक्ष्म पीड़ा का स्थान है।
            • योगी जिन्होंने अपना मार्ग पूरी तरह से सिद्ध नहीं किया है, वे अक्सर इस क्षेत्र से गुजरते हैं।
        """.trimIndent()
    ),

    // MADHYA LOKA
    LokaEntry(
        id = 7,
        nameEn = "Bhur-Loka (Earth)",
        nameHi = "भूलोक (पृथ्वी)",
        type = LokaType.MIDDLE,
        ruler = "Manu (Currently Vaivasvata)",
        height = "0 Km (Reference Plane)",
        icon = Icons.Default.Public,
        detailsEn = """
            • Bhurloka is the Earth plane and the reference point for the cosmic structure.
            • Uniquely, it is the 'Karma-Kshetra' (Field of Action). In all other 13 worlds, beings only enjoy or suffer the results of past actions.
            • Only on Earth can a soul create NEW Karma to change its destiny or attain Moksha.
            • It is considered the most important plane because even Devas pray to be born here to attain liberation from the cycle.
            • Humans here have a mix of happiness and distress, which is conducive to spiritual inquiry.
            • It includes the seven oceans and seven islands (Jambudvipa, etc.) described in Puranic geography.
            • The presiding deity is Bhumi Devi (Mother Earth).
            • It is a place of short lifespans and constant change (Mrityu-loka).
            • Here, God descends in Avatars (Rama, Krishna) to display His pastimes.
            • It is the testing ground for the soul's evolution.
        """.trimIndent(),
        detailsHi = """
            • भूलोक पृथ्वी है और ब्रह्मांडीय संरचना के लिए संदर्भ बिंदु है।
            • विशिष्ट रूप से, यह 'कर्म-क्षेत्र' है। अन्य सभी १३ लोकों में, प्राणी केवल पिछले कार्यों के परिणामों का भोग (सुख या दुख) करते हैं।
            • केवल पृथ्वी पर ही आत्मा अपने भाग्य को बदलने या मोक्ष प्राप्त करने के लिए 'नया' कर्म कर सकती है।
            • इसे सबसे महत्वपूर्ण लोक माना जाता है क्योंकि देवता भी चक्र से मुक्ति पाने के लिए यहाँ जन्म लेने की प्रार्थना करते हैं।
            • यहाँ मनुष्यों को सुख और दुख का मिश्रण मिलता है, जो आध्यात्मिक खोज के लिए अनुकूल है।
            • इसमें पौराणिक भूगोल में वर्णित सात महासागर और सात द्वीप (जम्बुद्वीप, आदि) शामिल हैं।
            • अधिष्ठात्री देवी भूमि देवी (धरती माता) हैं।
            • यह छोटे जीवनकाल और निरंतर परिवर्तन (मृत्यु-लोक) का स्थान है।
            • यहाँ, भगवान अपनी लीलाओं को प्रदर्शित करने के लिए अवतारों (राम, कृष्ण) में अवतरित होते हैं।
            • यह आत्मा के विकास के लिए परीक्षा का मैदान है।
        """.trimIndent()
    ),

    // ADHO LOKAS
    LokaEntry(
        id = 8,
        nameEn = "Atala",
        nameHi = "अतल",
        type = LokaType.LOWER,
        ruler = "Bala (Son of Maya)",
        height = "-130,000 Km",
        icon = Icons.Default.Animation,
        detailsEn = """
            • Atala is the first subterranean world, ruled by Bala, the son of the architect Maya.
            • Bala created 96 mystical powers that can manipulate reality.
            • The women here (Svairinis) are enchantingly beautiful and offer an elixir called 'Haataka' to visitors.
            • This elixir makes a person feel invincible and free from old age or disease.
            • The inhabitants are filled with pride and lust, believing themselves to be God.
            • It represents the allure of black magic and false ego.
            • Despite being a 'lower' world, it is materially more opulent than Earth.
            • There is no sunlight; light comes from brilliant gems.
            • It is a trap for those seeking power without spirituality.
            • The pleasure here is intense but binds the soul deeper into illusion.
        """.trimIndent(),
        detailsHi = """
            • अतल पहला पाताल लोक है, जिस पर वास्तुकार मय के पुत्र बल का शासन है।
            • बल ने ९६ रहस्यमयी शक्तियां बनाईं जो वास्तविकता में हेरफेर कर सकती हैं।
            • यहाँ की स्त्रियाँ (स्वैरिणी) मोहक रूप से सुंदर हैं और आगंतुकों को 'हाटक' नामक अमृत प्रदान करती हैं।
            • यह अमृत व्यक्ति को अजेय और बुढ़ापे या बीमारी से मुक्त महसूस कराता है।
            • निवासी गर्व और कामवासना से भरे हुए हैं, खुद को भगवान मानते हैं।
            • यह काला जादू और झूठे अहंकार के आकर्षण का प्रतीक है।
            • 'निचला' लोक होने के बावजूद, यह भौतिक रूप से पृथ्वी से अधिक वैभवशाली है।
            • यहाँ सूर्य का प्रकाश नहीं है; प्रकाश चमकदार मणियों से आता है।
            • यह उन लोगों के लिए एक जाल है जो आध्यात्मिकता के बिना शक्ति चाहते हैं।
            • यहाँ का सुख तीव्र है लेकिन आत्मा को माया में गहरा बांध देता है।
        """.trimIndent()
    ),

    LokaEntry(
        id = 9,
        nameEn = "Vitala",
        nameHi = "वितल",
        type = LokaType.LOWER,
        ruler = "Lord Shiva (Hatakeshwara)",
        height = "-260,000 Km",
        icon = Icons.Default.WaterDrop,
        detailsEn = """
            • Vitala is ruled by Lord Shiva in his form as Hatakeshwara.
            • He resides here with Goddess Bhavani and his Gana attendants.
            • A divine river named Hataki flows here, created from the vital fluids of the divine couple.
            • This river turns everything it touches into the finest quality gold.
            • The residents adorn themselves with this heavy gold jewelry.
            • It is a realm of metallic alchemy and transmutation.
            • Though Shiva is the destroyer, here He acts as the producer of wealth for the Asuras.
            • The inhabitants, though demonic, worship Shiva for material boons.
            • The atmosphere is strange, filled with ghosts and goblins subservient to Shiva.
            • It signifies that even in the darkest places, divinity (Shiva) is present.
        """.trimIndent(),
        detailsHi = """
            • वितल पर भगवान शिव हाटकेश्वर के रूप में शासन करते हैं।
            • वे यहाँ देवी भवानी और अपने गणों के साथ निवास करते हैं।
            • यहाँ हाटकी नामक एक दिव्य नदी बहती है, जो दिव्य युगल के तेज से बनी है।
            • यह नदी जिस भी चीज को छूती है उसे बेहतरीन गुणवत्ता वाले सोने में बदल देती है।
            • निवासी इस भारी सोने के आभूषणों से खुद को सजाते हैं।
            • यह धातु कीमिया और रूपांतरण का लोक है।
            • यद्यपि शिव संहारक हैं, यहाँ वे असुरों के लिए धन के उत्पादक के रूप में कार्य करते हैं।
            • निवासी, यद्यपि आसुरी हैं, भौतिक वरदानों के लिए शिव की पूजा करते हैं।
            • वातावरण अजीब है, भूतों और पिशाचों से भरा है जो शिव के अधीन हैं।
            • यह दर्शाता है कि सबसे अंधेरी जगहों में भी, दिव्यता (शिव) मौजूद है।
        """.trimIndent()
    ),

    LokaEntry(
        id = 10,
        nameEn = "Sutala",
        nameHi = "सुतल",
        type = LokaType.LOWER,
        ruler = "Maharaja Bali",
        height = "-390,000 Km",
        icon = Icons.Default.Shield,
        detailsEn = """
            • Sutala is the most glorious of the lower worlds, ruled by the pious Bali Maharaja.
            • Vamana Deva (Vishnu) took everything from Bali but was pleased by his surrender.
            • Vishnu blessed Sutala to be more opulent than Indra's Swarga.
            • The Supreme Lord Himself stands as the doorkeeper of Bali's palace, Gada in hand.
            • The residents here suffer no disease, fatigue, or anxiety due to the Lord's presence.
            • It was constructed by Vishwakarma to be architecturally perfect.
            • Even the Devas envy Bali because he has God personally protecting him.
            • It proves that Bhakti (devotion) works everywhere, even in the lower worlds.
            • Bali waits here to become the Indra of the next Manvantara.
            • It is a place of safety and religious righteousness amidst the Asura realms.
        """.trimIndent(),
        detailsHi = """
            • सुतल निचले लोकों में सबसे गौरवशाली है, जिस पर पवित्र बलि महाराज का शासन है।
            • वामन देव (विष्णु) ने बलि से सब कुछ ले लिया लेकिन उनके समर्पण से प्रसन्न हुए।
            • विष्णु ने सुतल को इंद्र के स्वर्ग से अधिक वैभवशाली होने का आशीर्वाद दिया।
            • भगवान स्वयं गदा हाथ में लेकर बलि के महल के द्वारपाल बनकर खड़े हैं।
            • भगवान की उपस्थिति के कारण यहाँ के निवासियों को कोई बीमारी, थकान या चिंता नहीं होती है।
            • इसे विश्वकर्मा ने वास्तुशिल्प की दृष्टि से परिपूर्ण बनाया था।
            • देवता भी बलि से ईर्ष्या करते हैं क्योंकि भगवान व्यक्तिगत रूप से उनकी रक्षा करते हैं।
            • यह सिद्ध करता है कि भक्ति (भक्ति) हर जगह काम करती है, यहाँ तक कि निचले लोकों में भी।
            • बलि अगले मन्वंतर का इंद्र बनने के लिए यहाँ प्रतीक्षा कर रहे हैं।
            • यह असुर लोकों के बीच सुरक्षा और धार्मिकता का स्थान है।
        """.trimIndent()
    ),

    LokaEntry(
        id = 11,
        nameEn = "Talatala",
        nameHi = "तलातल",
        type = LokaType.LOWER,
        ruler = "Maya Danava",
        height = "-520,000 Km",
        icon = Icons.Default.Architecture,
        detailsEn = """
            • Talatala is the domain of Maya Danava, the supreme architect of the demons.
            • Maya is the teacher of all magic (Mayavidya) and technology.
            • He is known as Tripurari because he built the three flying cities destroyed by Shiva.
            • Shiva spared Maya's life and granted him this kingdom.
            • The residents here are expert scientists and magicians who can create flying machines (Vimanas).
            • It is a realm of advanced materialism and technological wizardry.
            • While they respect Shiva, they are generally atheistic towards Vishnu.
            • The architecture here creates optical illusions; walls appear as doors and doors as walls.
            • It represents the pinnacle of godless science.
            • The inhabitants are protected by Maya's mystical barriers.
        """.trimIndent(),
        detailsHi = """
            • तलातल राक्षसों के सर्वोच्च वास्तुकार, मय दानव का क्षेत्र है।
            • मय सभी जादू (मायाविद्या) और तकनीक के शिक्षक हैं।
            • उन्हें त्रिपुरारी के नाम से जाना जाता है क्योंकि उन्होंने शिव द्वारा नष्ट किए गए तीन उड़ने वाले शहरों का निर्माण किया था।
            • शिव ने मय के प्राण बख्श दिए और उन्हें यह राज्य प्रदान किया।
            • यहाँ के निवासी विशेषज्ञ वैज्ञानिक और जादूगर हैं जो उड़ने वाली मशीनें (विमान) बना सकते हैं।
            • यह उन्नत भौतिकवाद और तकनीकी जादूगरी का लोक है।
            • यद्यपि वे शिव का सम्मान करते हैं, वे आम तौर पर विष्णु के प्रति नास्तिक हैं।
            • यहाँ की वास्तुकला दृष्टिभ्रम पैदा करती है; दीवारें दरवाजों के रूप में और दरवाजे दीवारों के रूप में दिखाई देते हैं।
            • यह ईश्वरीय चेतना से रहित विज्ञान के शिखर का प्रतीक है।
            • निवासी मय की रहस्यमय बाधाओं द्वारा सुरक्षित हैं।
        """.trimIndent()
    ),

    LokaEntry(
        id = 12,
        nameEn = "Mahatala",
        nameHi = "महातल",
        type = LokaType.LOWER,
        ruler = "Nagas (Kuhaka, Takshaka)",
        height = "-650,000 Km",
        icon = Icons.Default.PestControl,
        detailsEn = """
            • Mahatala is the home of the many-hooded Nagas (Serpents), descendants of Kadru.
            • Famous snake kings like Kuhaka, Takshaka, Kaliya, and Sushena reside here.
            • They are distinct from the divine Nagas of Patala; these are often short-tempered.
            • They live in great luxury with their families, enjoying music and gardens.
            • The only thing they fear in the entire cosmos is Garuda (Vishnu's carrier).
            • Because of this fear, they rarely leave their realm to disturb earthlings.
            • The snakes here have valuable gems on their hoods.
            • They possess mystic powers to shapeshift into human forms.
            • It is a realm of dormant power and potential danger.
            • Peace is maintained here only by the threat of Garuda's power.
        """.trimIndent(),
        detailsHi = """
            • महातल कद्रु के वंशज, बहु-फन वाले नागों (सर्पों) का घर है।
            • कुहक, तक्षक, कालिया और सुषेण जैसे प्रसिद्ध नाग राजा यहाँ रहते हैं।
            • वे पाताल के दिव्य नागों से अलग हैं; ये अक्सर क्रोधी स्वभाव के होते हैं।
            • वे अपने परिवारों के साथ बड़ी विलासिता में रहते हैं, संगीत और बगीचों का आनंद लेते हैं।
            • पूरे ब्रह्मांड में उन्हें केवल गरुड़ (विष्णु के वाहन) से डर लगता है।
            • इस डर के कारण, वे शायद ही कभी पृथ्वीवासियों को परेशान करने के लिए अपना लोक छोड़ते हैं।
            • यहाँ के साँपों के फनों पर कीमती मणियां होती हैं।
            • उनके पास मानव रूप धारण करने की रहस्यमय शक्तियां हैं।
            • यह सुप्त शक्ति और संभावित खतरे का लोक है।
            • यहाँ शांति केवल गरुड़ की शक्ति के भय से ही बनी रहती है।
        """.trimIndent()
    ),

    LokaEntry(
        id = 13,
        nameEn = "Rasatala",
        nameHi = "रसातल",
        type = LokaType.LOWER,
        ruler = "Daityas / Panis",
        height = "-780,000 Km",
        icon = Icons.Default.Dangerous,
        detailsEn = """
            • Rasatala is the rugged abode of the sworn enemies of the Devas: the Panis and Nivatakavachas.
            • These demons are incredibly powerful and warlike from birth.
            • They live in fortified cities that resemble caves or holes, comparable to snakes.
            • They are constantly preparing plans to attack the upper worlds.
            • However, they live in terror of the Sudarshana Chakra of Lord Vishnu.
            • Even the sound of Vedic mantras from the upper worlds pains them.
            • The term 'Rasa' implies moisture/earth; it is a raw, primal world.
            • Sarama (Indra's messenger dog) once visited here to find stolen cows.
            • It represents the subconscious mind filled with envy and greed.
            • They hoard wealth stolen from other realms here.
        """.trimIndent(),
        detailsHi = """
            • रसातल देवताओं के कट्टर शत्रुओं: पणियों और निवातकवचों का कठोर निवास स्थान है।
            • ये असुर जन्म से ही अत्यंत शक्तिशाली और युद्धप्रिय होते हैं।
            • वे किलेबंद शहरों में रहते हैं जो गुफाओं या बिलों के समान हैं, जिनकी तुलना साँपों से की जाती है।
            • वे लगातार ऊपरी लोकों पर हमला करने की योजना बनाते रहते हैं।
            • हालाँकि, वे भगवान विष्णु के सुदर्शन चक्र के आतंक में जीते हैं।
            • ऊपरी लोकों से वैदिक मंत्रों की ध्वनि भी उन्हें पीड़ा देती है।
            • 'रस' शब्द का अर्थ है नमी/पृथ्वी; यह एक कच्चा, आदिम संसार है।
            • सरमा (इंद्र की दूत कुतिया) एक बार चुराई गई गायों को खोजने के लिए यहाँ आई थी।
            • यह ईर्ष्या और लालच से भरे अवचेतन मन का प्रतीक है।
            • वे अन्य लोकों से चुराए गए धन को यहाँ जमा करते हैं।
        """.trimIndent()
    ),

    LokaEntry(
        id = 14,
        nameEn = "Patala (Naga-Loka)",
        nameHi = "पाताल (नागलोक)",
        type = LokaType.LOWER,
        ruler = "Vasuki (King of Nagas)",
        height = "-910,000 Km",
        icon = Icons.Default.Diamond,
        detailsEn = """
            • Patala is the deepest realm, the capital of the Naga empire ruled by Vasuki.
            • It is not Hell; it is a place of incredible beauty, often surpassing heaven.
            • Since sunlight cannot reach here, the darkness is dispelled by the blazing jewels on the hoods of the Nagas.
            • These jewels produce a soothing, heat-free light.
            • Divine Nagas like Shankha, Kulika, and Shveta reside here.
            • The water here is sweet and has rejuvenating properties.
            • Vasuki is a devotee of Lord Shiva and Vishnu, so this realm has a spiritual undercurrent.
            • The residents enjoy long lives, music, and sensual pleasures without anxiety.
            • It is the foundation of the material planetary systems.
            • Below this realm lies Lord Ananta Sesha, holding the entire universe on His head.
        """.trimIndent(),
        detailsHi = """
            • पाताल सबसे गहरा लोक है, जो वासुकि द्वारा शासित नाग साम्राज्य की राजधानी है।
            • यह नरक नहीं है; यह अविश्वसनीय सुंदरता का स्थान है, जो अक्सर स्वर्ग से भी श्रेष्ठ है।
            • चूंकि सूर्य का प्रकाश यहाँ नहीं पहुँच सकता, इसलिए नागों के फनों पर जलने वाली मणियों से अंधकार दूर हो जाता है।
            • ये मणियां सुखदायक, ताप-रहित प्रकाश उत्पन्न करती हैं।
            • शंख, कुलिक और श्वेत जैसे दिव्य नाग यहाँ रहते हैं।
            • यहाँ का पानी मीठा है और इसमें कायाकल्प करने वाले गुण हैं।
            • वासुकि भगवान शिव और विष्णु के भक्त हैं, इसलिए इस लोक में एक आध्यात्मिक धारा है।
            • निवासी बिना किसी चिंता के लंबे जीवन, संगीत और कामुक सुखों का आनंद लेते हैं।
            • यह भौतिक ग्रह प्रणालियों की नींव है।
            • इस लोक के नीचे भगवान अनंत शेष विराजमान हैं, जो अपने सिर पर पूरे ब्रह्मांड को धारण करते हैं।
        """.trimIndent()
    )
)

// --- B. PARALLEL DIMENSIONS (Full Descriptions) ---
private val parallelDimensions = listOf(
    LokaInfo(
        "Deva Loka (Realm of Light)", "देव लोक (प्रकाश का आयाम)",
        "Deva Loka, often identified with Swarga, is a dimension of heightened sensory pleasure and light. It is inhabited by the Devas (beings of light) like Indra, Agni, and Varuna. It is not a spiritual destination like Vaikuntha, but a temporary 'resort' for souls with high merit (Punya). The vibration here is extremely high, and the inhabitants possess subtle bodies of light that do not cast shadows. Time moves much slower here relative to Earth; one day here is equal to one year on Earth. It is a realm of eternal youth, music, and divine nectar (Amrit). However, once the merit is exhausted, the soul must fall back to the Earthly dimension. It is a parallel reality of abundance.",
        "देव लोक, जिसे अक्सर स्वर्ग के साथ पहचाना जाता है, उच्च संवेदी सुख और प्रकाश का आयाम है। यह इंद्र, अग्नि और वरुण जैसे देवों (प्रकाश के प्राणियों) का निवास स्थान है। यह बैकुंठ की तरह कोई आध्यात्मिक गंतव्य नहीं है, बल्कि उच्च पुण्य वाली आत्माओं के लिए एक अस्थायी 'विश्राम स्थल' है। यहाँ का कंपन (Vibration) अत्यंत उच्च है, और निवासियों के पास प्रकाश के सूक्ष्म शरीर होते हैं जिनकी परछाई नहीं पड़ती। पृथ्वी के सापेक्ष यहाँ समय बहुत धीमा चलता है; यहाँ का एक दिन पृथ्वी के एक वर्ष के बराबर है। यह चिरयौवन, संगीत और दिव्य अमृत का लोक है। हालाँकि, एक बार पुण्य समाप्त हो जाने पर, आत्मा को वापस पृथ्वी आयाम में गिरना पड़ता है। यह प्रचुरता की एक समानांतर वास्तविकता है।",
        Icons.Default.WbSunny, LokaTheme.CelestialBlue
    ),
    LokaInfo(
        "Asura Loka (Realm of Power)", "असुर लोक (शक्ति का आयाम)",
        "Asura Loka refers to the dimensions occupied by the Asuras and Daityas, often located in the lower planetary systems like Sutala or Vitala. Unlike the chaotic depiction in movies, these realms are highly advanced, opulent, and technologically superior to Earth. The architect Mayasura has built cities of gold and steel that rival the Deva Loka in beauty. The focus of this dimension is material power, ego, and technological mastery (Maya) rather than spiritual growth. There is no sunlight here; instead, the realm is illuminated by brilliant subterranean jewels. The inhabitants are obsessed with conquering other dimensions and defying cosmic laws. It represents a reality driven by ambition and strength.",
        "असुर लोक का तात्पर्य असुरों और दैत्यों के कब्जे वाले आयामों से है, जो अक्सर सुतल या वितल जैसे निचले ग्रह प्रणालियों में स्थित होते हैं। फिल्मों में दिखाए गए अराजक चित्रण के विपरीत, ये लोक अत्यधिक उन्नत, भव्य और तकनीकी रूप से पृथ्वी से श्रेष्ठ हैं। वास्तुकार मयासुर ने सोने और स्टील के ऐसे शहर बनाए हैं जो सुंदरता में देव लोक को टक्कर देते हैं। इस आयाम का ध्यान आध्यात्मिक विकास के बजाय भौतिक शक्ति, अहंकार और तकनीकी महारत (माया) पर है। यहाँ सूर्य का प्रकाश नहीं है; इसके बजाय, यह लोक चमकीले भूमिगत रत्नों से प्रकाशित होता है। यहाँ के निवासी अन्य आयामों को जीतने और ब्रह्मांडीय नियमों को चुनौती देने के लिए जुनूनी रहते हैं। यह महत्वाकांक्षा और शक्ति द्वारा संचालित वास्तविकता है।",
        Icons.Default.Security, LokaTheme.NetherRed
    ),
    LokaInfo(
        "Gandharva Loka (Realm of Art)", "गंधर्व लोक (कला का आयाम)",
        "Gandharva Loka is a subtle dimension populated by celestial musicians, singers, and artists. They serve as the entertainers of the cosmos, often traveling between the Earth and Deva Loka. This realm operates on the frequency of sound (Nada) and aesthetics. The beings here are incredibly beautiful and possess melodious voices that can alter the state of mind of the listener. They are associated with the Soma Ras (elixir of inspiration) and creativity. Humans with exceptional artistic talent are believed to have a connection to this dimension. It is a realm where art is not just a hobby but the very fabric of reality. They often reside in the interstitial space known as Bhuvar Loka.",
        "गंधर्व लोक एक सूक्ष्म आयाम है जो आकाशीय संगीतकारों, गायकों और कलाकारों से आबाद है। वे ब्रह्मांड के मनोरंजनकर्ता के रूप में कार्य करते हैं, जो अक्सर पृथ्वी और देव लोक के बीच यात्रा करते हैं। यह लोक ध्वनि (नाद) और सौंदर्यशास्त्र की आवृत्ति पर काम करता है। यहाँ के प्राणी अविश्वसनीय रूप से सुंदर होते हैं और उनके पास मधुर आवाजें होती हैं जो श्रोता की मानसिक स्थिति को बदल सकती हैं। वे सोम रस (प्रेरणा का अमृत) और रचनात्मकता से जुड़े हैं। माना जाता है कि असाधारण कलात्मक प्रतिभा वाले मनुष्यों का इस आयाम से संबंध होता है। यह एक ऐसा लोक है जहाँ कला केवल एक शौक नहीं है, बल्कि वास्तविकता का ताना-बाना है। वे अक्सर भुवर्लोक नामक मध्यवर्ती स्थान में निवास करते हैं।",
        Icons.Default.MusicNote, LokaTheme.NebulaViolet
    ),
    LokaInfo(
        "Yaksha Loka (Realm of Treasure)", "यक्ष लोक (निधि का आयाम)",
        "Yaksha Loka is the dimension governed by Kubera, the treasurer of the Gods. This realm is filled with hidden wealth, gems, and natural resources. Yakshas are the protectors of nature's treasures, dwelling in forests, mountains, and hidden caves. They are nature spirits who can be benevolent protectors or fierce guardians depending on human conduct. This dimension vibrates with the energy of material prosperity and earth-magic. While Devas rule the sky, Yakshas rule the mysteries of the earthly plane. They possess the power of invisibility and shapeshifting (Kama-rupa). Many ancient temples on Earth are believed to be guarding points or portals to the Yaksha dimension.",
        "यक्ष लोक देवताओं के कोषाध्यक्ष कुबेर द्वारा शासित आयाम है। यह लोक छिपे हुए धन, रत्नों और प्राकृतिक संसाधनों से भरा है। यक्ष प्रकृति के खजाने के रक्षक हैं, जो जंगलों, पहाड़ों और छिपी हुई गुफाओं में निवास करते हैं। वे प्रकृति की आत्माएं हैं जो मानवीय आचरण के आधार पर परोपकारी रक्षक या उग्र प्रहरी हो सकते हैं। यह आयाम भौतिक समृद्धि और पृथ्वी-जादू की ऊर्जा के साथ कंपन करता है। जहाँ देवता आकाश पर शासन करते हैं, वहीं यक्ष पृथ्वी तल के रहस्यों पर शासन करते हैं। उनके पास अदृश्यता और रूप बदलने (काम-रूप) की शक्ति है। माना जाता है कि पृथ्वी पर कई प्राचीन मंदिर यक्ष आयाम के रक्षक बिंदु या पोर्टल हैं।",
        Icons.Default.Diamond, LokaTheme.GoldTreasure
    ),
    LokaInfo(
        "Pitru Loka (Realm of Ancestors)", "पितृ लोक (पूर्वजों का आयाम)",
        "Pitru Loka is the dimension where the souls of departed ancestors reside before their next birth. governed by Aryaman and Yama. It is situated between the earth and the higher heavens, often linked to the orbit of the Moon (Chandra). Here, souls rest and receive the offerings (Shraddha/Tarpana) given by their descendants on Earth. It is a waiting room of the cosmos where the life review takes place. The duration of stay here depends on the person's karma and unfulfilled desires. It connects the physical lineage of the past with the future. Rituals performed on Earth act as telepathic transmissions of energy to nourish the beings in this dimension.",
        "पितृ लोक वह आयाम है जहाँ दिवंगत पूर्वजों की आत्माएं अपने अगले जन्म से पहले निवास करती हैं। इसका शासन अर्यमन और यम द्वारा किया जाता है। यह पृथ्वी और उच्च स्वर्ग के बीच स्थित है, जिसे अक्सर चंद्रमा की कक्षा से जोड़ा जाता है। यहाँ, आत्माएं विश्राम करती हैं और पृथ्वी पर उनके वंशजों द्वारा दिए गए तर्पण (श्राद्ध) को प्राप्त करती हैं। यह ब्रह्मांड का एक प्रतीक्षा कक्ष है जहाँ जीवन की समीक्षा होती है। यहाँ रहने की अवधि व्यक्ति के कर्म और अधूरी इच्छाओं पर निर्भर करती है। यह अतीत के भौतिक वंश को भविष्य से जोड़ता है। पृथ्वी पर किए गए अनुष्ठान इस आयाम में प्राणियों को पोषण देने के लिए ऊर्जा के टेलीपैथिक प्रसारण के रूप में कार्य करते हैं।",
        Icons.Default.FamilyRestroom, LokaTheme.SpiritGrey
    ),
    LokaInfo(
        "Nāga Loka (Realm of Serpents)", "नाग लोक (नागों का आयाम)",
        "Nāga Loka is a deep, subterranean dimension (Patala) inhabited by highly intelligent serpentine beings. Unlike earthly snakes, Nāgas are shapeshifters who can assume human form. Their capital, Bhogavati, is described as more beautiful than heaven, illuminated not by the sun but by the light of precious gems on their hoods. Ruled by kings like Vasuki and Takshaka, they are keepers of supreme wisdom and secret occult knowledge. They guard the minerals and fluid energy of the planet. Nāga Loka is physically located deep within the earth but exists in a different vibrational frequency. They are devotees of Lord Shiva and Vishnu and are considered parallel civilizations sharing our planet.",
        "नाग लोक एक गहरा, भूमिगत आयाम (पाताल) है जहाँ अत्यधिक बुद्धिमान सर्प प्राणी निवास करते हैं। पृथ्वी के सांपों के विपरीत, नाग रूप बदलने वाले होते हैं जो मानव रूप धारण कर सकते हैं। उनकी राजधानी, भोगवती, को स्वर्ग से भी अधिक सुंदर बताया गया है, जो सूर्य से नहीं बल्कि उनके फनों पर लगे कीमती रत्नों के प्रकाश से प्रकाशित होती है। वासुकी और तक्षक जैसे राजाओं द्वारा शासित, वे सर्वोच्च ज्ञान और गुप्त तंत्र विद्या के रक्षक हैं। वे ग्रह के खनिजों और तरल ऊर्जा की रक्षा करते हैं। नाग लोक भौतिक रूप से पृथ्वी के भीतर गहरा स्थित है लेकिन एक अलग कंपन आवृत्ति (vibrational frequency) में मौजूद है। वे भगवान शिव और विष्णु के भक्त हैं और हमारे ग्रह को साझा करने वाली समानांतर सभ्यताएं माने जाते हैं。",
        Icons.Default.Timeline,
        LokaTheme.EarthGreen
    )
)

// --- C. SCIENCE CONCEPTS (Full Descriptions) ---
private val scienceParallels = listOf(
    ScientificConcept(
        name = "Loka (Planetary Systems)",
        scienceMatch = "Multiverse & Brane Cosmology",
        detailsEn = """
            • In Vedic cosmology, a 'Loka' is not merely a physical planet but a plane of existence or dimension.
            • This aligns closely with Modern String Theory, which proposes the existence of 10 or 11 dimensions.
            • The 'Branes' (Membranes) in M-Theory suggest that parallel universes exist right next to us, separated by frequency rather than distance.
            • Higher Lokas (like Satyaloka) are composed of 'subtle matter' (Sookshma), which interacts differently with light and gravity.
            • Time flows at different speeds in different Lokas, just as time is relative to gravity in physics.
            • Beings in higher Lokas can perceive lower dimensions, but lower dimensional beings cannot perceive the higher ones.
            • The 'Bilva-svarga' described in the Puranas as subterranean heavens with artificial light resembles the concept of Dyson Spheres.
            • Thus, the map of the Vedic Universe is actually a map of dimensional layers.
        """.trimIndent(),
        detailsHi = """
            • वैदिक ब्रह्मांड विज्ञान में, 'लोक' केवल एक भौतिक ग्रह नहीं है, बल्कि अस्तित्व या आयाम (Dimension) का एक स्तर है।
            • यह आधुनिक स्ट्रिंग थ्योरी के साथ निकटता से मेल खाता है, जो १० या ११ आयामों के अस्तित्व का प्रस्ताव करता है।
            • एम-थ्योरी में 'ब्रेन्स' (झिल्ली) बताती है कि समानांतर ब्रह्मांड हमारे ठीक बगल में मौजूद हैं।
            • उच्च लोक 'सूक्ष्म पदार्थ' से बने होते हैं, जो प्रकाश और गुरुत्वाकर्षण के साथ अलग तरह से व्यवहार करते हैं।
            • अलग-अलग लोकों में समय अलग-अलग गति से चलता है, ठीक वैसे ही जैसे भौतिकी में समय गुरुत्वाकर्षण के सापेक्ष होता है।
            • उच्च लोकों के प्राणी निचले आयामों को देख सकते हैं, लेकिन निचले आयाम के प्राणी उच्च को नहीं देख सकते।
            • पुराणों में वर्णित 'बिल-स्वर्ग' डायसन स्फियर्स की अवधारणा से मिलते जुलते हैं।
            • इस प्रकार, वैदिक ब्रह्मांड का मानचित्र वास्तव में आयामी परतों का एक मानचित्र है।
        """.trimIndent()
    ),
    ScientificConcept(
        name = "Ashta-Siddhi (Mystic Powers)",
        scienceMatch = "Quantum Mechanics & Tunneling",
        detailsEn = """
            • The 8 Siddhis described in Yoga Sutras find striking parallels in the bizarre behavior of subatomic particles.
            • 'Anima' (becoming smaller than an atom) relates to manipulating the atomic density or accessing the Planck scale.
            • 'Prapti' (touching the moon from earth) relates to Quantum Entanglement, where distance becomes irrelevant.
            • 'Laghima' (becoming weightless) involves manipulating gravitons or local spacetime curvature.
            • 'Praksamya' (walking through walls) is a macroscopic version of Quantum Tunneling.
            • 'Ishita' (controlling nature) suggests the ability to influence the Quantum Probability Wave function as an Observer.
            • Modern physics states that matter is mostly empty space; Siddhis exploit this emptiness to override physical laws.
            • The observer effect in quantum physics proves that consciousness alters reality, which is the basis of all Siddhis.
        """.trimIndent(),
        detailsHi = """
            • योग सूत्रों में वर्णित ८ सिद्धियाँ उप-परमाणु कणों के विचित्र व्यवहार में आश्चर्यजनक समानताएं पाती हैं।
            • 'अणिमा' (परमाणु से छोटा होना) का संबंध परमाणु घनत्व में हेरफेर करने से है।
            • 'प्राप्ति' का संबंध क्वांटम एनटैंगलमेंट से है, जहां कणों के बीच की दूरी अप्रासंगिक हो जाती है।
            • 'लघिमा' (भारहीन होना) में ग्रेविटोन या स्थानीय स्पेस-टाइम वक्रता में हेरफेर करना शामिल है।
            • 'प्राकाम्य' (दीवारों के माध्यम से चलना) क्वांटम टनलिंग का एक मैक्रोस्कोपिक संस्करण है।
            • 'ईशित्व' एक ऑब्जर्वर के रूप में क्वांटम प्रायिकता तरंग फ़ंक्शन को प्रभावित करने की क्षमता का सुझाव देता है।
            • आधुनिक भौतिकी कहती है कि पदार्थ ज्यादातर खाली जगह है; सिद्धियाँ इसका फायदा उठाती हैं।
            • क्वांटम भौतिकी में ऑब्जर्वर प्रभाव साबित करता है कि चेतना वास्तविकता को बदल देती है।
        """.trimIndent()
    ),
    ScientificConcept(
        name = "Kaala (Time Dilation)",
        scienceMatch = "Theory of Relativity",
        detailsEn = """
            • The story of King Kakudmi in the Puranas is the world's oldest record of Time Dilation.
            • Kakudmi traveled to Brahma Loka to meet Lord Brahma. He waited for just 20 minutes.
            • When he returned to Earth, millions of years had passed, and his kingdom was dust.
            • This perfectly matches Einstein's Theory of General Relativity: Time moves slower near massive gravitational objects.
            • Brahma Loka acts as a massive gravitational center or a singularity where time is incredibly dilated.
            • 12 hours of Brahma = 4.32 Billion Earth Years. This is mathematically specific.
            • The 'Twin Paradox' in modern physics describes exactly what happened to King Kakudmi.
            • Vedic texts explicitly state that Time (Kaala) is not absolute but relative to the observer's plane of existence.
        """.trimIndent(),
        detailsHi = """
            • पुराणों में राजा ककुद्मी की कहानी समय फैलाव (Time Dilation) का दुनिया का सबसे पुराना रिकॉर्ड है।
            • ककुद्मी भगवान ब्रह्मा से मिलने ब्रह्मलोक गए। उन्होंने वहां सिर्फ २० मिनट इंतजार किया।
            • जब वे पृथ्वी पर लौटे, तो लाखों साल बीत चुके थे।
            • यह आइंस्टीन के सामान्य सापेक्षता के सिद्धांत से पूरी तरह मेल खाता है: भारी गुरुत्वाकर्षण वस्तुओं के पास समय धीमा चलता है।
            • ब्रह्मलोक एक विशाल गुरुत्वाकर्षण केंद्र के रूप में कार्य करता है जहां समय अत्यंत विस्तृत होता है।
            • ब्रह्मा के १२ घंटे = ४.३२ अरब पृथ्वी वर्ष।
            • आधुनिक भौतिकी में 'ट्विन पैराडॉक्स' ठीक उसी बात का वर्णन करता है जो राजा ककुद्मी के साथ हुआ था।
            • वैदिक ग्रंथ स्पष्ट रूप से कहते हैं कि काल (समय) निरपेक्ष नहीं है, बल्कि पर्यवेक्षक के अस्तित्व के सापेक्ष है।
        """.trimIndent()
    ),
    ScientificConcept(
        name = "Akasha (Ether)",
        scienceMatch = "Higgs Field / Quantum Vacuum",
        detailsEn = """
            • In Vedic science, Akasha is the subtle element from which air, fire, water, and earth are generated.
            • It was dismissed by 19th-century scientists (Luminiferous Ether) but has returned as the 'Quantum Field'.
            • Modern physics accepts that a 'Vacuum' is not empty; it is seething with virtual particles (Zero Point Energy).
            • The Higgs Field permeates the universe and gives mass to particles, acting exactly like the description of Akasha.
            • Akasha is also the medium of sound (Shabda). In String Theory, matter is just vibrating strings in a field.
            • The 'Akashic Records' suggest that this field stores information holographically.
            • Tesla was heavily influenced by Vivekananda's description of Akasha to formulate his theories on energy.
            • It acts as the fabric of Spacetime which bends under gravity.
        """.trimIndent(),
        detailsHi = """
            • वैदिक विज्ञान में, आकाश वह सूक्ष्म तत्व है जिससे वायु, अग्नि, जल और पृथ्वी उत्पन्न होते हैं।
            • १९वीं सदी के वैज्ञानिकों ने इसे खारिज कर दिया था, लेकिन अब यह 'क्वांटम फील्ड' के रूप में वापस आ गया है।
            • आधुनिक भौतिकी स्वीकार करती है कि 'वैक्यूम' खाली नहीं है; यह आभासी कणों से भरा हुआ है।
            • हिग्स फील्ड ब्रह्मांड में व्याप्त है और कणों को द्रव्यमान देता है, जो बिल्कुल आकाश के वर्णन जैसा कार्य करता है।
            • आकाश ध्वनि (शब्द) का माध्यम भी है। स्ट्रिंग थ्योरी में, पदार्थ केवल एक क्षेत्र में कंपन करने वाले तार हैं।
            • 'आकाशिक रिकॉर्ड' सुझाव देते हैं कि यह क्षेत्र जानकारी को होलोग्राफिक रूप से संग्रहीत करता है।
            • टेस्ला ऊर्जा पर अपने सिद्धांतों को तैयार करने के लिए विवेकानंद द्वारा आकाश के वर्णन से बहुत प्रभावित थे।
            • यह स्पेस-टाइम के ताने-बाने के रूप में कार्य करता है जो गुरुत्वाकर्षण के तहत झुकता है।
        """.trimIndent()
    )
)

// ====================================================================
// 4. MAIN SCREEN COMPOSABLE
// ====================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LokaScreen(navController: NavController? = null, onBackPress: () -> Unit = {}) {
    var selectedTab by remember { mutableIntStateOf(1) } // Default to 14 Worlds tab
    val tabs = listOf("Parallel Realms", "14 Worlds", "Science")

    Scaffold(
        containerColor = LokaTheme.WhiteBackground,
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Loka & Dimensions", fontWeight = FontWeight.Bold, color = LokaTheme.TextDark)
                            Text("Chaturdasha Bhuvana", style = MaterialTheme.typography.labelSmall, color = LokaTheme.TextLight)
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackPress) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = LokaTheme.TextDark)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = LokaTheme.WhiteBackground)
                )

                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = LokaTheme.WhiteBackground,
                    edgePadding = 16.dp,
                    divider = {},
                    indicator = { tabPositions ->
                        Box(
                            Modifier
                                .tabIndicatorOffset(tabPositions[selectedTab])
                                .height(3.dp)
                                .background(LokaTheme.CelestialBlue)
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
                                    fontWeight = FontWeight.Bold,
                                    color = if(selectedTab==index) LokaTheme.CelestialBlue else LokaTheme.TextLight
                                )
                            }
                        )
                    }
                }
            }
        }
    ) { padding ->
        Crossfade(targetState = selectedTab, modifier = Modifier.padding(padding), label = "LokaTabs") { index ->
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                when (index) {
                    0 -> { // PARALLEL REALMS
                        item { ConceptCard() }
                        items(parallelDimensions) { ParallelRealmCard(it) }
                    }
                    1 -> { // 14 WORLDS
                        item { IntroCard(
                            "The 51 Shakti Peethas (५१ शक्ति पीठ)",
                            "The body of Sati distributed across Akhanda Bharat, becoming centers of cosmic energy where Shakti and Bhairava reside."
                        )
                        }
                        // Using the detailed 14-Loka list
                        items(lokaList) { loka -> ExpandableLokaCard(loka) }
                        item {
                            Text(
                                "Note: Naraka (Hellish Planets) are separate from these 14 Lokas and are located below Patala.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(top=16.dp)
                            )
                        }
                    }
                    2 -> { // SCIENCE
                        items(scienceParallels) { ScienceCard(it) }
                        item { MultiverseNote() }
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

// --- Components for Tab 0 (Parallel) ---
@Composable
fun ConceptCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = LokaTheme.OffWhite),
        border = BorderStroke(1.dp, LokaTheme.NebulaViolet)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Language, null, tint = LokaTheme.NebulaViolet)
                Spacer(Modifier.width(12.dp))
                Text("What is a Loka?", fontWeight = FontWeight.Bold, color = LokaTheme.TextDark, fontSize = 18.sp)
            }
            Spacer(Modifier.height(8.dp))
            Text(
                "In Vedic cosmology, a Loka is not just a planet, but a plane of existence or a dimension defined by a specific frequency of consciousness. Just as radio stations exist at different frequencies in the same space, these worlds exist parallel to ours.",
                color = LokaTheme.TextDark, fontSize = 13.sp, lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun ParallelRealmCard(info: LokaInfo) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = LokaTheme.OffWhite),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, info.accentColor.copy(0.4f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(40.dp).background(info.accentColor.copy(0.2f), CircleShape), contentAlignment = Alignment.Center) {
                    Icon(info.icon, null, tint = info.accentColor)
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(info.titleHi, fontWeight = FontWeight.Bold, color = LokaTheme.TextDark)
                    Text(info.titleEn, color = LokaTheme.TextLight, fontSize = 12.sp)
                }
            }
            if(expanded) {
                Spacer(Modifier.height(12.dp))
                Divider(color = Color.LightGray.copy(0.5f))
                Spacer(Modifier.height(12.dp))
                Text(info.descHi, style = MaterialTheme.typography.bodyMedium, color = LokaTheme.TextDark)
                Spacer(Modifier.height(8.dp))
                Text(info.descEn, style = MaterialTheme.typography.bodySmall, color = LokaTheme.TextLight)
            } else {
                Text("Tap for details...", fontSize = 10.sp, color = info.accentColor, modifier = Modifier.padding(top = 12.dp))
            }
        }
    }
}

// --- Components for Tab 1 (14 Worlds) ---
@Composable
fun IntroCard(string: String, string1: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color.LightGray)
    ) {
        Box(modifier = Modifier.padding(20.dp)) {
            Column {
                Text("The Cosmic Hierarchy", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = LokaTheme.DivineGold)
                Spacer(Modifier.height(8.dp))
                Text("The Vedic Universe is divided into 14 planetary systems (Lokas), grouped into 3 divisions: Urdhva (Upper/Divine), Madhya (Middle/Earthly), and Adho (Lower/Subterranean).", style = MaterialTheme.typography.bodyMedium, color = LokaTheme.TextDark)
            }
        }
    }
}

@Composable
fun ExpandableLokaCard(loka: LokaEntry) {
    var expanded by remember { mutableStateOf(false) }
    // Use the specific background and color from the LokaType Enum
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow))
            .shadow(2.dp, RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = loka.type.bg),
        border = BorderStroke(1.dp, loka.type.color.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(shape = CircleShape, color = loka.type.color.copy(alpha = 0.1f), modifier = Modifier.size(40.dp)) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("${loka.id}", fontWeight = FontWeight.Bold, color = if(loka.type == LokaType.LOWER) LokaTheme.NetherRed else Color.Black)
                        }
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(loka.nameEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = LokaTheme.TextDark)
                        Text(loka.nameHi, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                    }
                }
                Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = loka.type.color)
            }
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(loka.icon, null, tint = loka.type.color, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(8.dp))
                Text(loka.type.label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = loka.type.color)
            }
            if (expanded) {
                Spacer(Modifier.height(16.dp))
                Divider(color = loka.type.color.copy(alpha = 0.2f))
                Spacer(Modifier.height(16.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    InfoChip("Ruler", loka.ruler, loka.type.color)
                }
                Spacer(Modifier.height(8.dp))
                InfoChip("Height", loka.height, loka.type.color)

                Spacer(Modifier.height(16.dp))
                Text("Description & Significance:", style = MaterialTheme.typography.labelLarge, color = LokaTheme.TextDark, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(loka.detailsEn, style = MaterialTheme.typography.bodyMedium, color = LokaTheme.TextDark, lineHeight = 22.sp)

                Spacer(Modifier.height(16.dp))
                Text("विवरण और महत्व:", style = MaterialTheme.typography.labelLarge, color = LokaTheme.TextDark, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(loka.detailsHi, style = MaterialTheme.typography.bodyMedium, color = LokaTheme.TextLight, lineHeight = 22.sp)
            } else {
                Spacer(Modifier.height(12.dp))
                Text("Tap for cosmic details...", style = MaterialTheme.typography.labelSmall, color = Color.Gray, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
fun InfoChip(label: String, value: String, tint: Color) {
    Surface(color = tint.copy(alpha = 0.1f), shape = RoundedCornerShape(6.dp), border = BorderStroke(1.dp, tint.copy(alpha = 0.3f))) {
        Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
            Text("$label: ", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = tint)
            Text(value, style = MaterialTheme.typography.labelSmall, color = LokaTheme.TextDark)
        }
    }
}

// --- Components for Tab 2 (Science) ---
@Composable
fun ScienceCard(item: ScientificConcept) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = LokaTheme.OffWhite),
        border = BorderStroke(1.dp, if (expanded) LokaTheme.CelestialBlue else Color.LightGray.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(if (expanded) 2.dp else 0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(color = LokaTheme.CelestialBlue.copy(alpha = 0.1f), shape = CircleShape, modifier = Modifier.size(40.dp)) {
                    Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.Science, null, tint = LokaTheme.CelestialBlue, modifier = Modifier.size(20.dp)) }
                }
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(item.name, style = MaterialTheme.typography.titleMedium, color = LokaTheme.GoldTreasure, fontWeight = FontWeight.Bold)
                    Text("vs ${item.scienceMatch}", style = MaterialTheme.typography.bodyMedium, color = LokaTheme.CelestialBlue, fontWeight = FontWeight.Bold)
                }
                Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = LokaTheme.TextLight)
            }
            if (expanded) {
                Spacer(Modifier.height(16.dp))
                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f), thickness = 1.dp)
                Spacer(Modifier.height(16.dp))

                Text("Scientific Parallel:", style = MaterialTheme.typography.labelSmall, color = LokaTheme.CelestialBlue, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(item.detailsEn, style = MaterialTheme.typography.bodyMedium, color = LokaTheme.TextDark, lineHeight = 22.sp)

                Spacer(Modifier.height(16.dp))
                Text("वैदिक-वैज्ञानिक दृष्टिकोण:", style = MaterialTheme.typography.labelSmall, color = LokaTheme.GoldTreasure, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(item.detailsHi, style = MaterialTheme.typography.bodyMedium, color = LokaTheme.TextDark.copy(alpha = 0.7f), lineHeight = 22.sp)
            } else {
                Spacer(Modifier.height(8.dp))
                Text("Tap to read detailed analysis...", style = MaterialTheme.typography.labelSmall, color = LokaTheme.TextLight.copy(alpha = 0.7f), fontSize = 10.sp)
            }
        }
    }
}

@Composable
fun MultiverseNote() {
    Surface(
        color = LokaTheme.NebulaViolet.copy(0.1f),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, LokaTheme.NebulaViolet.copy(0.3f)),
        modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("The Multiverse (Ananta Koti Brahmanda)", color = LokaTheme.NebulaViolet, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text("These 14 Lokas exist within just ONE universe (Brahmanda). Infinite such universes float in the Causal Ocean, each with its own dimensions.", color = LokaTheme.TextDark, fontSize = 12.sp)
        }
    }
}