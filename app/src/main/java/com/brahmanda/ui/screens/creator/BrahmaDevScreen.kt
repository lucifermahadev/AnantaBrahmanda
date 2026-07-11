package com.brahmanda.ui.screens.creator

import androidx.compose.animation.Crossfade
import com.brahmanda.R
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

// ====================================================================
// 1. THEME & COLORS (The Golden Palette of Creation)
// ====================================================================

private object BrahmaColors {
    val CreationGold = Color(0xFFFFD600)    // Hiranyagarbha / Gold
    val DeepAmber = Color(0xFFFF6F00)       // Rajas Guna / Fire
    val LotusPink = Color(0xFFD81B60)       // Saraswati / Lotus
    val VedaWhite = Color(0xFFFFFFFF)       // Purity / Knowledge
    val SageGreen = Color(0xFF33691E)       // Rishis / Nature
    val CosmicVoid = Color(0xFF102027)      // The unmanifest
    val TextPrimary = Color(0xFF3E2723)     // Earthy Dark Brown
    val TextSecondary = Color(0xFF5D4037)
    val SurfaceCream = Color(0xFFFFFDE7)    // Light Cream Background
}

// ====================================================================
// 2. DATA MODELS (Encyclopedic Structure)
// ====================================================================


data class Consort(
    val nameEn: String,
    val nameHi: String,
    val role: String,
    val descEn: String,
    val descHi: String,
    val icon: ImageVector
)
data class Manasaputra(
    val nameEn: String,
    val nameHi: String,
    val role: String,
    val descEn: String,
    val descHi: String,
    val consort: String
)
data class CosmicTime(
    val title: String,
    val titleHi: String,
    val duration: String,
    val descEn: String, // Detailed English
    val descHi: String  // Detailed Hindi
)

data class DetailItem(
    val titleEn: String,
    val titleHi: String,
    val descEn: String,
    val descHi: String,
    val icon: ImageVector,
    val color: Color = Color(0xFFFF6F00) // Default DeepAmber if no color is passed
)


data class Symbolism(
    val titleEn: String,
    val titleHi: String,
    val descEn: String,
    val descHi: String,
    val icon: ImageVector
)
data class TempleInfo(
    val nameEn: String,
    val nameHi: String,
    val location: String,
    val descEn: String,
    val descHi: String,
    val isMajor: Boolean
)

// New Data Class for dynamic sections
data class KnowledgeSection(
    val id: String,
    val title: String,
    val icon: ImageVector,
    val content: @Composable () -> Unit
)
data class ManuModel(
    val id: Int, val name: String, val hindiName: String, val period: String,
    val descEn: String, val descHi: String
)

// In your specific Tab list:
val tabs = listOf(
    "Overview",
    "Consorts",
    "Lineage",
    "Global Lore", // NEW: Thailand, Buddhism
    "Secret Myths", // NEW: 5th Head, Krishna Test
    "Philosophy"    // NEW: Brahma vs Brahman
)
data class MythModel(
    val titleEn: String, val titleHi: String,
    val storyEn: String, val storyHi: String, val moral: String,
    val icon: ImageVector
)

data class GlobalLoreModel(
    val country: String, val title: String,
    val descEn: String, val descHi: String, val icon: ImageVector
)
// ====================================================================
// 3. STATIC DATA REPOSITORY (Puranic & Vedic Knowledge)
// ====================================================================
// --- A. Overview & Narrative (Expanded to 10 Points) ---
private val brahmaOverview = listOf(
    DetailItem(
        "The Creator (Srishti-Karta)", "सृष्टिकर्ता",
        "Lord Brahma is the first member of the Holy Trinity (Trimurti) and is the supreme architect of the universe. While Lord Vishnu preserves and Lord Shiva transforms, Brahma is responsible for the 'Srishti' (Creation) at the beginning of every cosmic cycle (Kalpa). He does not create from nothing; rather, he organizes the primordial matter (Prakriti) into forms, beings, and worlds based on the karma of previous cycles. He is known as the 'Grandfather' (Pitamaha) of all beings because every lineage, divine or demonic, traces back to him. Despite his crucial role, he is rarely worshipped in temples due to a curse by Lord Shiva, symbolizing that once creation is complete, the focus shifts to preservation (Vishnu) or transcendence (Shiva).",
        "भगवान ब्रह्मा पवित्र त्रिमूर्ति के प्रथम सदस्य हैं और ब्रह्मांड के सर्वोच्च वास्तुकार हैं। जबकि भगवान विष्णु संरक्षण करते हैं और भगवान शिव परिवर्तन करते हैं, ब्रह्मा प्रत्येक ब्रह्मांडीय चक्र (कल्प) की शुरुआत में 'सृष्टि' के लिए जिम्मेदार हैं। वे शून्य से निर्माण नहीं करते; बल्कि, वे पिछले चक्रों के कर्मों के आधार पर मूल प्रकृति को रूपों, प्राणियों और लोकों में व्यवस्थित करते हैं। उन्हें सभी प्राणियों का 'पितामह' कहा जाता है क्योंकि हर वंश, चाहे वह दैवीय हो या राक्षसी, उन्हीं से उत्पन्न होता है। उनकी महत्वपूर्ण भूमिका के बावजूद, भगवान शिव के एक श्राप के कारण मंदिरों में उनकी पूजा शायद ही कभी की जाती है, जो यह दर्शाता है कि एक बार सृजन पूरा हो जाने के बाद, ध्यान संरक्षण (विष्णु) या मोक्ष (शिव) पर केंद्रित हो जाता है।",
        Icons.Default.Engineering
    ),
    DetailItem(
        "Hiranyagarbha (Golden Womb)", "हिरण्यगर्भ",
        "The Vedas describe Brahma's origin as 'Hiranyagarbha' or the Golden Womb. In the beginning, there was only water and chaos. From this, a seed was born which turned into a golden egg, shining like the sun. From this cosmic egg, Brahma manifested himself (Svayambhu). In Puranic texts, he is often depicted as being born from a lotus that sprang from the navel of Lord Vishnu (Padmanabha) while Vishnu was sleeping on the cosmic ocean. This dual origin highlights his role as both a self-manifested being and a dependent agent of the Supreme Narayana, bridging the gap between the unmanifest and the manifest reality.",
        "वेद ब्रह्मा की उत्पत्ति का वर्णन 'हिरण्यगर्भ' या स्वर्ण गर्भ के रूप में करते हैं। शुरुआत में केवल जल और अराजकता थी। इससे एक बीज का जन्म हुआ जो सूर्य की तरह चमकते हुए सुनहरे अंडे में बदल गया। इस ब्रह्मांडीय अंडे से, ब्रह्मा स्वयं प्रकट हुए (स्वयंभू)। पौराणिक ग्रंथों में, उन्हें अक्सर भगवान विष्णु (पद्मनाभ) की नाभि से निकले कमल से उत्पन्न होते हुए चित्रित किया जाता है, जब विष्णु ब्रह्मांडीय महासागर पर सो रहे थे। यह दोहरी उत्पत्ति एक स्वयंभू प्राणी और सर्वोच्च नारायण के आश्रित एजेंट दोनों के रूप में उनकी भूमिका को उजागर करती है, जो अव्यक्त और व्यक्त वास्तविकता के बीच की खाई को पाटती है।",
        Icons.Default.Egg
    ),
    DetailItem(
        "Prajapati (Lord of Creatures)", "प्रजापति",
        "Brahma is the ultimate father figure, known as Prajapati (Lord of Progeny). Realizing he needed assistance to populate the vast universe, he created sons purely from his mind, known as the 'Manasputras' (Mind-born sons). These include great sages like Narada, Vashistha, Atri, and Marichi. He also created the first man, Manu, and the first woman, Shatarupa, from whom the human race descends. His role involves not just creating biological forms but also establishing the social and moral laws (Dharma) that govern society. All distinct species, from the demigods to the smallest insects, are categorized and generated through his will.",
        "ब्रह्मा परम पिता हैं, जिन्हें प्रजापति (संतान के स्वामी) के रूप में जाना जाता है। यह महसूस करते हुए कि विशाल ब्रह्मांड को बसाने के लिए उन्हें सहायता की आवश्यकता है, उन्होंने केवल अपने मन से पुत्रों का निर्माण किया, जिन्हें 'मानसपुत्र' कहा जाता है। इनमें नारद, वसिष्ठ, अत्रि और मरीचि जैसे महान ऋषि शामिल हैं। उन्होंने पहले पुरुष, मनु और पहली महिला, शतरूपा की भी रचना की, जिनसे मानव जाति का वंश चलता है। उनकी भूमिका में न केवल जैविक रूप बनाना शामिल है, बल्कि सामाजिक और नैतिक कानूनों (धर्म) की स्थापना करना भी शामिल है जो समाज को नियंत्रित करते हैं। देवताओं से लेकर सबसे छोटे कीड़ों तक, सभी विशिष्ट प्रजातियों को उनकी इच्छा के माध्यम से वर्गीकृत और उत्पन्न किया जाता है।",
        Icons.Default.People
    ),
    DetailItem(
        "Rajoguna (Passion)", "रजोगुण",
        "In the philosophy of the three Gunas (qualities of nature), Brahma represents 'Rajoguna' or the quality of passion, activity, and dynamism. Creation requires immense kinetic energy to spur the dormant matter into motion. While Vishnu represents Sattva (balance/preservation) and Shiva represents Tamas (inertia/destruction), Brahma provides the spark of ambition and desire necessary for the universe to expand. This explains why the material world is filled with constant change, desire, and movement—it is born from the Rajasic nature of the Creator. Without this active force, the universe would remain in a state of unmanifest potential.",
        "तीन गुणों (प्रकृति के गुणों) के दर्शन में, ब्रह्मा 'रजोगुण' या जुनून, गतिविधि और गतिशीलता के गुण का प्रतिनिधित्व करते हैं। सुप्त पदार्थ को गति में लाने के लिए सृजन को अपार गतिज ऊर्जा की आवश्यकता होती है। जबकि विष्णु सत्व (संतुलन/संरक्षण) का प्रतिनिधित्व करते हैं और शिव तमस (जड़ता/विनाश) का प्रतिनिधित्व करते हैं, ब्रह्मा ब्रह्मांड के विस्तार के लिए आवश्यक महत्वाकांक्षा और इच्छा की चिंगारी प्रदान करते हैं। यह बताता है कि भौतिक दुनिया निरंतर परिवर्तन, इच्छा और गति से क्यों भरी है—यह निर्माता की राजसिक प्रकृति से पैदा हुई है। इस सक्रिय शक्ति के बिना, ब्रह्मांड अव्यक्त क्षमता की स्थिति में रहेगा।",
        Icons.Default.LocalFireDepartment
    ),
    DetailItem(
        "Four Faces (The Vedas)", "चतुर्मुख (वेद)",
        "Brahma is iconographically depicted with four faces (Chaturmukha) looking in the four cardinal directions. These four faces symbolize the comprehensive nature of knowledge and the source of the four Vedas: Rigveda, Yajurveda, Samaveda, and Atharvaveda. Originally, legends say he had five heads, but the fifth (looking upwards/representing ego) was cut off by Lord Shiva (Bhairava) to curb arrogance. The four remaining heads also represent the four Yugas (ages of time) and the four Varnas (social divisions). This imagery signifies that the Creator is all-seeing and that the foundation of the universe is knowledge (Veda) radiating in all directions.",
        "ब्रह्मा को चार मुख्य दिशाओं में देखते हुए चार चेहरों (चतुर्मुख) के साथ चित्रित किया गया है। ये चार चेहरे ज्ञान की व्यापक प्रकृति और चार वेदों के स्रोत का प्रतीक हैं: ऋग्वेद, यजुर्वेद, सामवेद और अथर्ववेद। मूल रूप से, किंवदंतियों का कहना है कि उनके पांच सिर थे, लेकिन पांचवां (ऊपर की ओर देखने वाला/अहंकार का प्रतिनिधित्व करने वाला) अहंकार को रोकने के लिए भगवान शिव (भैरव) द्वारा काट दिया गया था। शेष चार सिर चार युगों (समय के काल) और चार वर्णों (सामाजिक विभाजनों) का भी प्रतिनिधित्व करते हैं। यह कल्पना दर्शाती है कि निर्माता सर्वदर्शी है और ब्रह्मांड की नींव ज्ञान (वेद) है जो सभी दिशाओं में फैल रहा है।",
        Icons.Default.Face
    ),
    DetailItem(
        "Sacred Symbols (Hasta)", "पवित्र प्रतीक",
        "In his four hands, Brahma holds symbolic items that define the mechanics of creation. 1. The Vedas (Manuscript): Represents supreme knowledge and wisdom as the blueprint of creation. 2. The Japa Mala (Rosary): Represents the passage of infinite time (Kala) and the importance of meditation. 3. The Kamandalu (Water Pot): Contains the cosmic waters of creation (the primordial element) from which life emerges. 4. The Sruva (Ladle): Used for pouring ghee into the sacred fire, signifying that the entire act of creation is a Yajna (Sacrifice) and that humans must maintain the world through ritual and duty.",
        "अपने चार हाथों में, ब्रह्मा प्रतीकात्मक वस्तुएं रखते हैं जो सृजन की यांत्रिकी को परिभाषित करती हैं। १. वेद (पांडुलिपि): सृजन के खाके के रूप में सर्वोच्च ज्ञान और बुद्धि का प्रतिनिधित्व करते हैं। २. जप माला: अनंत समय (काल) के बीतने और ध्यान के महत्व का प्रतिनिधित्व करती है। ३. कमंडलु (जल पात्र): इसमें सृजन का ब्रह्मांडीय जल (आदिम तत्व) होता है जिससे जीवन उभरता है। ४. स्रुवा (करछुल): इसका उपयोग पवित्र अग्नि में घी डालने के लिए किया जाता है, जो यह दर्शाता है कि सृजन का पूरा कार्य एक यज्ञ (बलिदान) है और मनुष्यों को अनुष्ठान और कर्तव्य के माध्यम से दुनिया को बनाए रखना चाहिए।",
        Icons.Default.PanTool
    ),
    DetailItem(
        "Hamsa Vahana (The Swan)", "हंस वाहन",
        "Brahma's vehicle is the Hamsa (Swan), a bird of great mystical significance. In Indian philosophy, the Swan is credited with the ability to separate milk from water (Neera-Ksheera Viveka). This symbolizes 'Viveka'—the discerning intellect that can distinguish between the Real (Spirit/Truth) and the Unreal (Matter/Illusion). Since creation involves mixing spirit with matter, the Creator requires this ultimate discernment. The Hamsa also represents the breath (Prana) and the mantra 'So-Ham' (I am He), reminding devotees that despite the complexity of the created world, the underlying truth is pure spirit.",
        "ब्रह्मा का वाहन हंस है, जो महान रहस्यमय महत्व वाला पक्षी है। भारतीय दर्शन में, हंस को दूध को पानी से अलग करने की क्षमता (नीर-क्षीर विवेक) का श्रेय दिया जाता है। यह 'विवेक' का प्रतीक है—वह भेदक बुद्धि जो वास्तविक (आत्मा/सत्य) और अवास्तविक (पदार्थ/भ्रम) के बीच अंतर कर सकती है। चूंकि सृजन में आत्मा को पदार्थ के साथ मिलाना शामिल है, इसलिए निर्माता को इस अंतिम विवेक की आवश्यकता होती है। हंस सांस (प्राण) और मंत्र 'सो-हम' (मैं वह हूं) का भी प्रतिनिधित्व करता है, जो भक्तों को याद दिलाता है कि निर्मित दुनिया की जटिलता के बावजूद, अंतर्निहित सत्य शुद्ध आत्मा है।",
        Icons.Default.AirplanemodeActive
    ),
    DetailItem(
        "Satyaloka (The Abode)", "सत्यलोक",
        "Brahma resides in Satyaloka (the Realm of Truth), also known as Brahmaloka. It is the highest planetary system in the material universe, located far above the heavenly planets (Svarga). The residents of this realm are liberated souls, great sages, and perfected beings who have transcended physical desires. In Satyaloka, there is no old age, death, or anxiety until the final dissolution of the universe. It is the destination for those who practice 'Krama-Mukti' (Gradual Liberation)—they reside there for eons and merge with the Supreme upon the dissolution of Brahma himself.",
        "ब्रह्मा सत्यलोक (सत्य का क्षेत्र) में निवास करते हैं, जिसे ब्रह्मलोक भी कहा जाता है। यह भौतिक ब्रह्मांड में सबसे ऊंचा ग्रह प्रणाली है, जो स्वर्गीय ग्रहों (स्वर्ग) से बहुत ऊपर स्थित है। इस क्षेत्र के निवासी मुक्त आत्माएं, महान ऋषि और सिद्ध प्राणी हैं जिन्होंने भौतिक इच्छाओं को पार कर लिया है। सत्यलोक में, ब्रह्मांड के अंतिम विघटन तक कोई बुढ़ापा, मृत्यु या चिंता नहीं है। यह उन लोगों के लिए गंतव्य है जो 'क्रम-मुक्ति' (क्रमिक मुक्ति) का अभ्यास करते हैं—वे वहां युगों तक रहते हैं और स्वयं ब्रह्मा के विघटन पर परमात्मा में विलीन हो जाते हैं।",
        Icons.Default.Cloud
    ),
    DetailItem(
        "Consort Saraswati", "शक्ति सरस्वती",
        "Goddess Saraswati is the divine consort and Shakti (energy) of Brahma. While Brahma represents the potential for creation, Saraswati represents the knowledge, wisdom, speech (Vak), and artistic skill required to execute that creation. Without wisdom, the act of creation is merely chaos. She is often depicted dressed in white, playing the Veena, symbolizing harmony and purity. Myths state that Brahma needed her assistance to bring order to the cosmos, formulating the Vedas and the laws of nature. She is the intellectual soul of the universe, distinguishing order from disorder.",
        "देवी सरस्वती ब्रह्मा की दिव्य पत्नी और शक्ति (ऊर्जा) हैं। जबकि ब्रह्मा सृजन की क्षमता का प्रतिनिधित्व करते हैं, सरस्वती उस सृजन को निष्पादित करने के लिए आवश्यक ज्ञान, बुद्धि, वाणी (वाक) और कलात्मक कौशल का प्रतिनिधित्व करती हैं। ज्ञान के बिना, सृजन का कार्य केवल अराजकता है। उन्हें अक्सर सफेद कपड़े पहने, वीणा बजाते हुए चित्रित किया जाता है, जो सद्भाव और पवित्रता का प्रतीक है। मिथक कहते हैं कि ब्रह्मा को ब्रह्मांड में व्यवस्था लाने, वेदों और प्रकृति के नियमों को तैयार करने के लिए उनकी सहायता की आवश्यकता थी। वे ब्रह्मांड की बौद्धिक आत्मा हैं, जो व्यवस्था को अव्यवस्था से अलग करती हैं।",
        Icons.Default.MusicNote
    ),
    DetailItem(
        "Cosmic Time (Brahma-Mana)", "ब्रह्मा-मान (काल)",
        "Brahma governs the grandest scales of time. A single day of Brahma (Kalpa) lasts for 4.32 billion human years and consists of 1,000 Mahayugas (cycles of 4 Yugas). During his day, life exists; during his night, the universe enters a state of dormant dissolution (Pralaya). Brahma lives for 100 such 'Brahma-Years' (approx. 311 trillion human years), a period known as a Maha-Kalpa. At the end of his life, the entire universe, including Brahma himself, dissolves back into the Supreme Being (Para-Brahman). This concept highlights the relativity of time and the temporary nature of even the highest gods.",
        "ब्रह्मा समय के सबसे भव्य पैमानों को नियंत्रित करते हैं। ब्रह्मा का एक दिन (कल्प) ४.३२ अरब मानव वर्षों तक रहता है और इसमें १,००० महायुग (४ युगों के चक्र) होते हैं। उनके दिन के दौरान, जीवन मौजूद रहता है; उनकी रात के दौरान, ब्रह्मांड सुप्त विघटन (प्रलय) की स्थिति में प्रवेश करता है। ब्रह्मा ऐसे १०० 'ब्रह्मा-वर्षों' (लगभग ३११ ट्रिलियन मानव वर्ष) तक जीवित रहते हैं, जिसे महा-कल्प कहा जाता है। उनके जीवन के अंत में, स्वयं ब्रह्मा सहित पूरा ब्रह्मांड, सर्वोच्च सत्ता (परब्रह्म) में वापस विलीन हो जाता है। यह अवधारणा समय की सापेक्षता और यहां तक कि सर्वोच्च देवताओं की अस्थायी प्रकृति को उजागर करती है।",
        Icons.Default.AccessTime
    )
)

// --- B. Consorts (The Shaktis of Knowledge) ---
private val consortsList = listOf(
    Consort(
        "Saraswati",
        "सरस्वती",
        "Goddess of Knowledge",
        "Saraswati is the primary consort and the creative energy (Shakti) of Lord Brahma...", // English Desc
        "सरस्वती भगवान ब्रह्मा की प्राथमिक पत्नी और रचनात्मक ऊर्जा (शक्ति) हैं...", // Hindi Desc
        Icons.Default.MenuBook // Icon
    ),
    Consort("Gayatri", "गायत्री", "Mother of Vedas",
        "Gayatri is the personification of the supreme Vedic mantra, the Gayatri Mantra. Mythologically, she appeared when Saraswati was late for a crucial Yajna at Pushkar, and Brahma needed a consort immediately to complete the ritual. She is considered the 'Veda-Mata' (Mother of the Vedas) and is often depicted with five heads, representing the five elements (Pancha Bhoota) and the five senses. She represents the solar aspect of knowledge that illuminates the intellect. She protects those who chant her mantra ('Gayantam trayate iti Gayatri'). While Saraswati is knowledge in flow, Gayatri is knowledge in its mystical, vibratory form.",
        "गायत्री सर्वोच्च वैदिक मंत्र, गायत्री मंत्र का मानवीकरण हैं। पौराणिक रूप से, वे तब प्रकट हुईं जब सरस्वती पुष्कर में एक महत्वपूर्ण यज्ञ के लिए देर से पहुंचीं, और ब्रह्मा को अनुष्ठान पूरा करने के लिए तुरंत एक पत्नी की आवश्यकता थी। उन्हें 'वेद-माता' माना जाता है और अक्सर उन्हें पांच सिरों के साथ चित्रित किया जाता है, जो पांच तत्वों (पंच भूत) और पांच इंद्रियों का प्रतिनिधित्व करते हैं। वे ज्ञान के सौर पहलू का प्रतिनिधित्व करती हैं जो बुद्धि को प्रकाशित करता है। वे अपने मंत्र का जाप करने वालों की रक्षा करती हैं ('गायं तं त्रायते इति गायत्री')। जबकि सरस्वती प्रवाह में ज्ञान है, गायत्री अपने रहस्यमय, कंपन रूप में ज्ञान है।",
        Icons.Default.AutoAwesome
    ),
    Consort("Savitri", "सावित्री", "Solar Power",
        "Savitri is closely linked to the solar deity Savitr, representing the stimulating power of the sun that wakes up the universe. While often identified with Gayatri, Savitri specifically embodies the purity and fidelity of the dawn. She represents the divine light that dispels the darkness of ignorance. In the Puranas, she is described as the energy that allows the intellect to grasp the truth. Her name is invoked in the Gayatri mantra ('Tat Savitur Varenyam'), calling upon the effulgence of the divine source. She symbolizes the inseparable bond between the Creator and the energy that fuels creation.",
        "सावित्री सौर देवता सवितु से निकटता से जुड़ी हैं, जो सूर्य की उत्तेजक शक्ति का प्रतिनिधित्व करती हैं जो ब्रह्मांड को जगाती है। जबकि अक्सर गायत्री के साथ पहचान की जाती है, सावित्री विशेष रूप से भोर की पवित्रता और निष्ठा का प्रतीक है। वे उस दिव्य प्रकाश का प्रतिनिधित्व करती हैं जो अज्ञानता के अंधेरे को दूर करता है। पुराणों में, उन्हें उस ऊर्जा के रूप में वर्णित किया गया है जो बुद्धि को सत्य को समझने की अनुमति देती है। गायत्री मंत्र ('तत् सवितुर्वरेण्यं') में उनके नाम का आह्वान किया जाता है, जो दिव्य स्रोत के तेज को बुलाता है। वे निर्माता और सृष्टि को ईंधन देने वाली ऊर्जा के बीच अटूट बंधन का प्रतीक हैं।",
        Icons.Default.LightMode
    ),
    Consort("Brahmani", "ब्रह्माणी", "Matrika (Warrior)",
        "Brahmani is the fierce, warrior aspect of Brahma's energy, counted among the Sapta-Matrikas (Seven Mother Goddesses). Unlike the peaceful Saraswati, Brahmani was manifested to fight demons like Andhakasura. She possesses four faces and four arms like Brahma, holds the same attributes (Rosary, Water Pot), and rides the Swan. She represents the power of the Creator used for the destruction of evil and ego. In Tantric traditions, she rules over the pride (Mada) aspect of the human psyche. She signifies that knowledge is not just for peace, but also a weapon to destroy illusion and arrogance.",
        "ब्रह्माणी ब्रह्मा की ऊर्जा का उग्र, योद्धा पहलू है, जिसे सप्त-मात्रिकाओं (सात मातृ देवियों) में गिना जाता है। शांत सरस्वती के विपरीत, ब्रह्माणी अंधकासुर जैसे राक्षसों से लड़ने के लिए प्रकट हुई थीं। उनके पास ब्रह्मा की तरह चार चेहरे और चार भुजाएँ हैं, वे उन्हीं प्रतीकों (माला, कमंडलु) को धारण करती हैं, और हंस की सवारी करती हैं। वे बुराई और अहंकार के विनाश के लिए उपयोग की जाने वाली निर्माता की शक्ति का प्रतिनिधित्व करती हैं। तांत्रिक परंपराओं में, वे मानव मानस के गर्व (मद) पहलू पर शासन करती हैं। वे दर्शाती हैं कि ज्ञान केवल शांति के लिए नहीं है, बल्कि भ्रम और अहंकार को नष्ट करने के लिए एक हथियार भी है।",
        Icons.Default.Security
    )
)
// --- C. The Manasaputras (Mind-Born Sons) ---
private val manasaputrasList = listOf(
    Manasaputra(
        "Narada", "नारद", "Celestial Sage (Devarishi)",
        "Narada is the eternal celestial musician and the traveler of the worlds. Born from the lap or throat of Brahma, he is a 'Brahmachari' (eternal celibate) who wanders the universe singing the glories of Lord Narayana (Vishnu) on his Veena, 'Mahathi'. He acts as a divine messenger and a catalyst for cosmic events; while he is often called 'Kalaha-priya' (lover of disputes), his actions always ultimately uphold Dharma. He is the Guru of great souls like Prahlada, Dhruva, and Vyasa. He authored the Narada Bhakti Sutras, defining the path of devotion.",
        "नारद शाश्वत दिव्य संगीतकार और लोकों के यात्री हैं। ब्रह्मा की गोद या कंठ से जन्मे, वे एक 'ब्रह्मचारी' हैं जो अपनी वीणा 'महती' पर भगवान नारायण (विष्णु) की महिमा गाते हुए ब्रह्मांड में घूमते हैं। वे एक दिव्य संदेशवाहक और ब्रह्मांडीय घटनाओं के लिए उत्प्रेरक के रूप में कार्य करते हैं; हालाँकि उन्हें अक्सर 'कलह-प्रिय' (विवादों का प्रेमी) कहा जाता है, लेकिन उनके कार्य हमेशा अंततः धर्म को बनाए रखते हैं। वे प्रह्लाद, ध्रुव और व्यास जैसी महान आत्माओं के गुरु हैं। उन्होंने भक्ति के मार्ग को परिभाषित करते हुए नारद भक्ति सूत्र की रचना की।",
        "-"
    ),
    Manasaputra(
        "Marichi", "मरीचि", "Prajapati (Leader of Maruts)",
        "Marichi is one of the Saptarishis and the mind-born son of Brahma, representing the power of the mind and vision. His name literally means 'Ray of Light'. He is pivotal in the genealogy of the universe as the father of Sage Kashyapa, making him the grandfather of the Devas, Asuras, and Humans. He is often associated with the solar forces. In the Mahabharata, he acts as a judge of Dharma. His life symbolizes the transition from the subtle mind to the gross creation. He is married to Sambhuti (Capacity).",
        "मरीचि सप्तर्षियों में से एक हैं और ब्रह्मा के मानस पुत्र हैं, जो मन और दृष्टि की शक्ति का प्रतिनिधित्व करते हैं। उनके नाम का शाब्दिक अर्थ है 'प्रकाश की किरण'। वे ऋषि कश्यप के पिता के रूप में ब्रह्मांड की वंशावली में महत्वपूर्ण हैं, जो उन्हें देवताओं, असुरों और मनुष्यों का दादा बनाता है। वे अक्सर सौर शक्तियों से जुड़े होते हैं। महाभारत में, वे धर्म के न्यायाधीश के रूप में कार्य करते हैं। उनका जीवन सूक्ष्म मन से स्थूल सृष्टि में संक्रमण का प्रतीक है। उनका विवाह संभूति (क्षमता) से हुआ है।",
        "Sambhuti"
    ),
    Manasaputra(
        "Atri", "अत्रि", "Prajapati (Seer of Rigveda)",
        "Atri is a sage of immense power and the seer of the fifth Mandala of the Rigveda. Born from the ears of Brahma, he represents the power of listening and detachment. He is married to the legendary Anasuya, whose devotion (Pativrata) forced the Trinity (Brahma, Vishnu, Shiva) to be born as her sons: Soma (Moon), Dattatreya, and Durvasa. Atri once saved the universe by becoming the Sun when Rahu swallowed the celestial orb. His ashram in Chitrakoot is a major pilgrimage site.",
        "अत्रि अपार शक्ति के ऋषि और ऋग्वेद के पांचवें मंडल के दृष्टा हैं। ब्रह्मा के कानों से जन्मे, वे सुनने और वैराग्य की शक्ति का प्रतिनिधित्व करते हैं। उनका विवाह पौराणिक अनसूया से हुआ है, जिनकी भक्ति (पतिव्रता) ने त्रिदेवों (ब्रह्मा, विष्णु, शिव) को उनके पुत्रों के रूप में जन्म लेने के लिए मजबूर किया: सोम (चंद्रमा), दत्तात्रेय और दुर्वासा। अत्रि ने एक बार राहु द्वारा आकाशीय कक्षा को निगलने पर सूर्य बनकर ब्रह्मांड को बचाया था। चित्रकूट में उनका आश्रम एक प्रमुख तीर्थ स्थल है।",
        "Anasuya"
    ),
    Manasaputra(
        "Angiras", "अंगिरा", "Teacher of Divine Knowledge",
        "Angiras is a sage radiant like fire, born from the mouth of Brahma. He is closely associated with the fire rituals (Yajna) and is considered one of the compilers of the Atharva Veda. He is the father of Brihaspati (the Guru of the Gods) and Samvarta. In the Rigveda, the Angirasas are a clan of warrior-priests who helped Indra recover the stolen cows of light from the demons. He represents the illuminating power of the intellect and the efficacy of mantras.",
        "अंगिरा अग्नि की तरह तेजस्वी ऋषि हैं, जो ब्रह्मा के मुख से जन्मे हैं। वे अग्नि अनुष्ठानों (यज्ञ) से निकटता से जुड़े हैं और उन्हें अथर्ववेद के संकलनकर्ताओं में से एक माना जाता है। वे बृहस्पति (देवताओं के गुरु) और संवर्त के पिता हैं। ऋग्वेद में, अंगिरा योद्धा-पुजारियों का एक वंश है जिसने इंद्र को राक्षसों से प्रकाश की चोरी हुई गायों को वापस लाने में मदद की थी। वे बुद्धि की प्रकाशमान शक्ति और मंत्रों की प्रभावकारिता का प्रतिनिधित्व करते हैं।",
        "Surupa / Smriti"
    ),
    Manasaputra(
        "Pulastya", "पुलस्त्य", "Sage (Father of Rakshasas)",
        "Pulastya was born from the ears (or vital breath) of Brahma and is the progenitor of the Yakshas and Rakshasas. He is the father of Vishrava and the grandfather of Ravana, Kumbhakarna, and Kubera. Thus, he holds the unique position of being the ancestor of both the demons and the guardians of wealth. He transmitted the Vishnu Purana to Sage Parashara. He represents the duality of creation—that great wisdom can produce both protectors and destroyers depending on the nature of the offspring.",
        "पुलस्त्य ब्रह्मा के कानों (या प्राण) से पैदा हुए थे और यक्षों और राक्षसों के पूर्वज हैं। वे विश्रवा के पिता और रावण, कुंभकर्ण और कुबेर के दादा हैं। इस प्रकार, वे राक्षसों और धन के संरक्षकों दोनों के पूर्वज होने की अनूठी स्थिति रखते हैं। उन्होंने ऋषि पराशर को विष्णु पुराण सुनाया। वे सृष्टि के द्वंद्व का प्रतिनिधित्व करते हैं—कि महान ज्ञान संतानों की प्रकृति के आधार पर रक्षक और संहारक दोनों पैदा कर सकता है।",
        "Havirbhoo"
    ),
    Manasaputra(
        "Pulaha", "पुलह", "Prajapati (Animal Life)",
        "Pulaha was born from the navel of Brahma. He is the Prajapati responsible for the creation of various species of animals, including lions, tigers, wolves, and the Kimpurushas (mythical beings). He is a great devotee of Lord Vishnu (Hari). His role signifies that the divine spark exists not just in humans but in all creatures of the wild. His ashram is located near the holy Gandaki river, known for Salagrama stones. He represents the wild and instinctive aspects of nature.",
        "पुलह का जन्म ब्रह्मा की नाभि से हुआ था। वे शेर, बाघ, भेड़िये और किंपुरुष (पौराणिक प्राणियों) सहित जानवरों की विभिन्न प्रजातियों के निर्माण के लिए जिम्मेदार प्रजापति हैं। वे भगवान विष्णु (हरि) के बड़े भक्त हैं। उनकी भूमिका यह दर्शाती है कि दिव्य चिंगारी न केवल मनुष्यों में बल्कि जंगल के सभी प्राणियों में मौजूद है। उनका आश्रम पवित्र गंडकी नदी के पास स्थित है, जो शालिग्राम पत्थरों के लिए जानी जाती है। वे प्रकृति के जंगली और सहज पहलुओं का प्रतिनिधित्व करते हैं।",
        "Kshama"
    ),
    Manasaputra(
        "Kratu", "क्रतु", "Rishi (Ritual Intelligence)",
        "Kratu was born from the hand of Brahma and represents the intelligence behind Vedic rituals. In the Svayambhuva Manvantara, he had 60,000 sons known as the 'Valakhilyas'—thumb-sized sages who surround the Sun chariot and absorb its excess heat to protect the universe. In some ages, Kratu remains without family, adopting a child from Agni. He signifies that action (Kriya) must be guided by intelligence (Kratu) to bear fruit. He is one of the Saptarishis in the current age.",
        "क्रतु ब्रह्मा के हाथ से पैदा हुए थे और वैदिक अनुष्ठानों के पीछे की बुद्धि का प्रतिनिधित्व करते हैं। स्वायम्भुव मन्वंतर में, उनके ६०,००० पुत्र थे जिन्हें 'वालखिल्य' कहा जाता है—अंगूठे के आकार के ऋषि जो सूर्य रथ को घेरते हैं और ब्रह्मांड की रक्षा के लिए इसकी अतिरिक्त गर्मी को सोख लेते हैं। कुछ युगों में, क्रतु बिना परिवार के रहते हैं, अग्नि से एक बच्चे को गोद लेते हैं। वे दर्शाते हैं कि फल पाने के लिए क्रिया (क्रिया) को बुद्धि (क्रतु) द्वारा निर्देशित किया जाना चाहिए। वे वर्तमान युग में सप्तर्षियों में से एक हैं।",
        "Santati"
    ),
    Manasaputra(
        "Vashishta", "वशिष्ठ", "Guru (Master of Senses)",
        "Vashishta, born from the breath of Brahma, is one of the most revered sages in Hinduism. He is the Raj-Guru of the Solar Dynasty (Ikshvaku vansha), teaching Lord Rama. He possesses the wish-fulfilling cow, Kamadhenu (Nandini), which can feed entire armies. His legendary rivalry with Vishvamitra highlights the superiority of spiritual power (Brahma-tejas) over military might. He suffered great personal tragedy when his 100 sons were killed, yet he never lost his composure, symbolizing absolute control over the senses.",
        "ब्रह्मा की सांस से जन्मे वशिष्ठ हिंदू धर्म में सबसे सम्मानित ऋषियों में से एक हैं। वे भगवान राम को शिक्षा देने वाले सूर्य वंश (इक्ष्वाकु वंश) के राज-गुरु हैं। उनके पास इच्छा-पूर्ति करने वाली गाय, कामधेनु (नंदिनी) है, जो पूरी सेनाओं को भोजन करा सकती है। विश्वामित्र के साथ उनकी प्रसिद्ध प्रतिद्वंद्विता सैन्य शक्ति पर आध्यात्मिक शक्ति (ब्रह्म-तेज) की श्रेष्ठता को उजागर करती है। जब उनके १०० पुत्र मारे गए तो उन्हें बहुत बड़ी व्यक्तिगत त्रासदी झेलनी पड़ी, फिर भी उन्होंने अपना संयम कभी नहीं खोया, जो इंद्रियों पर पूर्ण नियंत्रण का प्रतीक है।",
        "Arundhati"
    ),
    Manasaputra(
        "Daksha", "दक्ष", "King of Prajapatis",
        "Daksha, born from the thumb of Brahma, is the chief manager of creation. He is the father of Sati (Shiva's wife) and many other daughters who were married to Dharma, Kashyapa, and the Moon (Nakshatras). He represents the ego and the adherence to rituals without devotion. He is infamous for the 'Daksha Yajna', where he insulted Shiva, leading to Sati's self-immolation and his own decapitation by Virabhadra. Shiva later revived him with a goat's head, crushing his arrogance.",
        "ब्रह्मा के अंगूठे से जन्मे दक्ष, सृष्टि के मुख्य प्रबंधक हैं। वे सती (शिव की पत्नी) और कई अन्य पुत्रियों के पिता हैं जिनका विवाह धर्म, कश्यप और चंद्रमा (नक्षत्र) से हुआ था। वे अहंकार और बिना भक्ति के अनुष्ठानों के पालन का प्रतिनिधित्व करते हैं। वे 'दक्ष यज्ञ' के लिए कुख्यात हैं, जहाँ उन्होंने शिव का अपमान किया, जिससे सती ने आत्मदाह कर लिया और वीरभद्र ने उनका सिर काट दिया। शिव ने बाद में उनके अहंकार को कुचलते हुए उन्हें बकरे के सिर के साथ पुनर्जीवित किया।",
        "Prasuti"
    ),
    Manasaputra(
        "Bhrigu", "भृगु", "Astrologer & Tester",
        "Bhrigu, born from the heart or skin of Brahma, is a sage of fiery temperament. He is the father of Shukracharya (Guru of Demons) and Goddess Lakshmi (Bhargavi). He is famous for testing the Trinity to find who was supreme; he cursed Brahma and Shiva but kicked Vishnu on the chest. Vishnu's tolerance made Bhrigu declare Him the greatest, though Lakshmi cursed Brahmins to be poor. He is the father of predictive astrology (Bhrigu Samhita).",
        "ब्रह्मा के हृदय या त्वचा से जन्मे भृगु उग्र स्वभाव के ऋषि हैं। वे शुक्राचार्य (राक्षसों के गुरु) और देवी लक्ष्मी (भार्गवी) के पिता हैं। वे यह पता लगाने के लिए त्रिदेवों की परीक्षा लेने के लिए प्रसिद्ध हैं कि कौन सर्वोच्च था; उन्होंने ब्रह्मा और शिव को श्राप दिया लेकिन विष्णु की छाती पर लात मारी। विष्णु की सहनशीलता ने भृगु को उन्हें सबसे महान घोषित करने पर मजबूर किया, हालाँकि लक्ष्मी ने ब्राह्मणों को गरीब होने का श्राप दिया। वे भविष्य बताने वाले ज्योतिष (भृगु संहिता) के जनक हैं।",
        "Khyati"
    ),
    Manasaputra(
        "Sanat Kumaras", "सनकादि मुनि", "Eternal Children (Gyana Avatars)",
        "The Sanat Kumaras (Sanaka, Sanandana, Sanatana, Sanatkumara) are the four eldest mind-born sons. Unlike their brothers, they refused to procreate, choosing to remain eternal children (Kumaras) and celibates to teach the path of Moksha (liberation). They wander the universe naked (Digambara), symbolizing their detachment from worldly illusion. They are the Gurus of the Gurus. It was they who cursed the gatekeepers of Vaikuntha, Jaya and Vijaya, setting the stage for the Lord's avatars.",
        "सनत कुमार (सनक, सनंदन, सनातन, सनतकुमार) चार सबसे बड़े मानस पुत्र हैं। अपने भाइयों के विपरीत, उन्होंने प्रजनन करने से इनकार कर दिया, मोक्ष (मुक्ति) का मार्ग सिखाने के लिए शाश्वत बच्चे (कुमार) और ब्रह्मचारी बने रहना चुना। वे दुनिया के भ्रम से अपने वैराग्य का प्रतीक, नग्न (दिगंबर) होकर ब्रह्मांड में घूमते हैं। वे गुरुओं के गुरु हैं। यह वे ही थे जिन्होंने वैकुंठ के द्वारपालों, जय और विजय को श्राप दिया था, जिससे भगवान के अवतारों के लिए मंच तैयार हुआ।",
        "-"
    ),
    Manasaputra(
        "Swayambhuva Manu", "स्वायम्भुव मनु", "First Man (The Lawgiver)",
        "Swayambhuva Manu was born from the body of Brahma when he split himself into male and female forms. He is the first man and the first King of the Earth. Along with his wife Shatarupa, he began the generative reproduction of humanity (Maithuna Srishti). He established the moral code known as the 'Manu Smriti'. All humans are called 'Manava' (descendants of Manu). He ruled during the first Manvantara and set the example for the duties of a householder and a king.",
        "स्वायम्भुव मनु का जन्म ब्रह्मा के शरीर से हुआ था जब उन्होंने खुद को नर और मादा रूपों में विभाजित किया था। वे पहले पुरुष और पृथ्वी के पहले राजा हैं। अपनी पत्नी शतरूपा के साथ, उन्होंने मानवता का जनन प्रजनन (मैथुन सृष्टि) शुरू किया। उन्होंने 'मनु स्मृति' के नाम से जानी जाने वाली नैतिक संहिता की स्थापना की। सभी मनुष्यों को 'मानव' (मनु के वंशज) कहा जाता है। उन्होंने पहले मन्वंतर के दौरान शासन किया और एक गृहस्थ और एक राजा के कर्तव्यों के लिए उदाहरण स्थापित किया।",
        "Shatarupa"
    )
)
// --- D. Iconography & Symbolism Data ---
private val brahmaSymbols = listOf(
    Symbolism(
        "4 Heads (Chaturmukha)", "चार मुख",
        "Brahma is iconographically depicted with four heads facing the four cardinal directions. These represent the four Vedas (Rig, Yajur, Sama, Atharva) which emanated from his mouths. They also symbolize the four Yugas (ages of time) and the four Varnas (social divisions). Metaphysically, they represent the four functions of the inner instrument (Antahkaran): Mind (Manas), Intellect (Buddhi), Ego (Ahamkara), and Conditioned Consciousness (Chitta). Legend says he originally had five heads, but the fifth (representing arrogance) was severed by Lord Shiva (Bhairava).",
        "ब्रह्मा को चार मुख्य दिशाओं की ओर चार सिरों के साथ चित्रित किया गया है। ये चार वेदों (ऋग्वेद, यजुर्वेद, सामवेद, अथर्ववेद) का प्रतिनिधित्व करते हैं जो उनके मुख से निकले थे। वे चार युगों (समय के काल) और चार वर्णों (सामाजिक विभाजनों) का भी प्रतीक हैं। आध्यात्मिक रूप से, वे अंतःकरण के चार कार्यों का प्रतिनिधित्व करते हैं: मन, बुद्धि, अहंकार और चित्त। किंवदंती है कि मूल रूप से उनके पांच सिर थे, लेकिन पांचवां (अहंकार का प्रतिनिधित्व करने वाला) भगवान शिव (भैरव) द्वारा काट दिया गया था।",
        Icons.Default.Face
    ),
    Symbolism(
        "Hamsa (The Swan)", "हंस (वाहन)",
        "The Hamsa (Swan) is the vehicle (Vahana) of Lord Brahma and Goddess Saraswati. In Hindu philosophy, the Swan is credited with the mystical ability called 'Neera-Ksheera Viveka'—the power to separate pure milk from a mixture of milk and water. This symbolizes 'Viveka' (Discrimination), the essential quality of a creator to distinguish between the Real (Sat) and the Unreal (Asat), or Spirit and Matter. It also represents the breath (Prana) and the mantra 'So-Ham' (I am He), reminding us that the Creator dwells within the breath of every living being.",
        "हंस भगवान ब्रह्मा और देवी सरस्वती का वाहन है। हिंदू दर्शन में, हंस को 'नीर-क्षीर विवेक' नामक रहस्यमय क्षमता का श्रेय दिया जाता है—दूध और पानी के मिश्रण से शुद्ध दूध को अलग करने की शक्ति। यह 'विवेक' का प्रतीक है, जो वास्तविक (सत) और अवास्तविक (असत), या आत्मा और पदार्थ के बीच अंतर करने के लिए निर्माता का आवश्यक गुण है। यह सांस (प्राण) और मंत्र 'सो-हम' (मैं वह हूं) का भी प्रतिनिधित्व करता है, जो हमें याद दिलाता है कि निर्माता प्रत्येक जीवित प्राणी की सांस के भीतर रहता है।",
        Icons.Default.AirplanemodeActive
    ),
    Symbolism(
        "Kamandalu (Water Pot)", "कमंडल (जल पात्र)",
        "Brahma holds a Kamandalu, a water pot used by ascetics. It contains the cosmic waters (Garbhodaka) from which the universe evolved. Water is the primordial element (Apah) essential for all life. This symbol signifies that although Brahma creates the magnificent material world, he remains an ascetic (Vairagi), detached from his creation. The water inside is also symbolic of 'Amrita' (Nectar of Immortality) and the creative seed. It reminds devotees that the source of all life is simple and pure, contained within the vessel of the divine.",
        "ब्रह्मा एक कमंडल धारण करते हैं, जो तपस्वियों द्वारा उपयोग किया जाने वाला जल पात्र है। इसमें ब्रह्मांडीय जल (गर्भोदक) होता है जिससे ब्रह्मांड विकसित हुआ। जल सभी जीवन के लिए आवश्यक आदिम तत्व (आपः) है। यह प्रतीक दर्शाता है कि यद्यपि ब्रह्मा भव्य भौतिक दुनिया का निर्माण करते हैं, फिर भी वे एक तपस्वी (वैरागी) बने रहते हैं, जो अपनी रचना से अलग हैं। अंदर का पानी 'अमृत' और रचनात्मक बीज का भी प्रतीक है। यह भक्तों को याद दिलाता है कि सभी जीवन का स्रोत सरल और शुद्ध है।",
        Icons.Default.Opacity
    ),
    Symbolism(
        "Japa Mala (Rosary)", "जप माला (अक्षमाला)",
        "In his upper right hand, Brahma holds a rosary (Akshamala) meant for counting mantras. This symbolizes 'Kala' (Time). Just as the beads pass one by one, the moments of time pass in the infinite cycle of creation and dissolution. It signifies that Brahma is the controller of time and that the universe is bound by mathematical precision. It also highlights the importance of meditation and repetition of the Holy Name to keep the mind focused. It teaches that even the Creator is engaged in constant meditation on the Supreme Brahman.",
        "अपने ऊपरी दाहिने हाथ में, ब्रह्मा मंत्रों की गिनती के लिए एक माला (अक्षमाला) रखते हैं। यह 'काल' (समय) का प्रतीक है। जैसे मनके एक-एक करके गुजरते हैं, वैसे ही सृजन और विघटन के अनंत चक्र में समय के क्षण बीतते जाते हैं। यह दर्शाता है कि ब्रह्मा समय के नियंत्रक हैं और ब्रह्मांड गणितीय सटीकता से बंधा हुआ है। यह मन को केंद्रित रखने के लिए ध्यान और पवित्र नाम की पुनरावृत्ति के महत्व पर भी प्रकाश डालता है। यह सिखाता है कि निर्माता भी सर्वोच्च ब्रह्म पर निरंतर ध्यान में लगा हुआ है।",
        Icons.Default.BlurOn
    ),
    Symbolism(
        "Sruva (Sacrificial Ladle)", "स्रुवा (यज्ञ चम्मच)",
        "The Sruva is a ladle used to pour ghee (clarified butter) into the sacred fire during a Yajna (sacrifice). By holding this, Brahma is identified as the 'Adi-Ritwik' or the first priest. It signifies that the entire act of cosmic creation is a massive sacrifice (Visrishti-Yajna) where the One became Many. It emphasizes that life is sustained through sacrifice and duty (Karma). Humans are expected to maintain the cosmic order (Dharma) by performing their duties as an offering to the divine, just as Brahma offered the primal ingredients to create the world.",
        "स्रुवा एक करछुल है जिसका उपयोग यज्ञ के दौरान पवित्र अग्नि में घी डालने के लिए किया जाता है। इसे धारण करके, ब्रह्मा को 'आदि-ऋत्विक' या प्रथम पुजारी के रूप में पहचाना जाता है। यह दर्शाता है कि ब्रह्मांडीय सृजन का पूरा कार्य एक विशाल बलिदान (विसृष्टि-यज्ञ) है जहाँ एक अनेक बन गया। यह इस बात पर जोर देता है कि जीवन बलिदान और कर्तव्य (कर्म) के माध्यम से कायम है। मनुष्यों से अपेक्षा की जाती है कि वे परमात्मा को एक भेंट के रूप में अपने कर्तव्यों का पालन करके लौकिक व्यवस्था (धर्म) को बनाए रखें।",
        Icons.Default.Restaurant // Using restaurant as generic spoon/ladle rep
    ),
    Symbolism(
        "Lotus Seat (Padmasana)", "कमल आसन",
        "Brahma is often depicted sitting on a giant lotus (Padma) that springs from the navel of Lord Vishnu. The lotus symbolizes purity; although it grows in mud, it remains unstained by it. Similarly, Brahma represents the consciousness that exists within the material world but remains untouched by its impurities. The lotus also represents the expanding universe—just as the flower unfolds its petals, the universe unfolds from the seed of creation. It is the throne of wisdom and spiritual unfolding.",
        "ब्रह्मा को अक्सर भगवान विष्णु की नाभि से निकले एक विशाल कमल (पद्म) पर बैठे हुए चित्रित किया जाता है। कमल पवित्रता का प्रतीक है; यद्यपि यह कीचड़ में उगता है, फिर भी यह उससे बेदाग रहता है। इसी तरह, ब्रह्मा उस चेतना का प्रतिनिधित्व करते हैं जो भौतिक दुनिया के भीतर मौजूद है लेकिन इसकी अशुद्धियों से अछूती रहती है। कमल विस्तारित ब्रह्मांड का भी प्रतिनिधित्व करता है—जैसे फूल अपनी पंखुड़ियां खोलता है, वैसे ही ब्रह्मांड सृजन के बीज से सामने आता है। यह ज्ञान और आध्यात्मिक विकास का सिंहासन है।",
        Icons.Default.Spa
    ),
    Symbolism(
        "White Beard", "श्वेत दाढ़ी",
        "Brahma is usually depicted with a long white beard. This iconographic feature distinguishes him as the 'Pitamaha' (The Grandfather) of the universe. It symbolizes eternal existence, immense age, and the gathered wisdom of countless eons. While other gods like Vishnu or Shiva are often depicted as eternally youthful (representing energy), Brahma's aged appearance represents experience and the maturity required to manage the complex laws of Karma and creation. It commands respect and signifies his authority as the eldest of beings.",
        "ब्रह्मा को आमतौर पर लंबी सफेद दाढ़ी के साथ चित्रित किया जाता है। यह आइकनोग्राफिक विशेषता उन्हें ब्रह्मांड के 'पितामह' के रूप में प्रतिष्ठित करती है। यह शाश्वत अस्तित्व, अपार आयु और अनगिनत युगों के एकत्रित ज्ञान का प्रतीक है। जबकि विष्णु या शिव जैसे अन्य देवताओं को अक्सर सदा युवा (ऊर्जा का प्रतिनिधित्व करते हुए) के रूप में चित्रित किया जाता है, ब्रह्मा की वृद्ध उपस्थिति अनुभव और कर्म और सृजन के जटिल नियमों का प्रबंधन करने के लिए आवश्यक परिपक्वता का प्रतिनिधित्व करती है।",
        Icons.Default.Person
    )
)

// --- E. COSMOLOGY DATA ---
private val cosmicTimeList = listOf(
    CosmicTime(
        "1 Mahayuga (Chatur-Yuga)", "१ महायुग (चतुर-युग)", "4.32 Million Years",
        "A Mahayuga is the basic cycle of human history, consisting of four epochs: Satya (Golden), Treta (Silver), Dvapara (Bronze), and Kali (Iron) Yuga. They follow a ratio of 4:3:2:1 in duration. As time progresses, Dharma (righteousness) declines from 100% to 25%. In Satya Yuga, austerity is the path; in Treta, sacrifice; in Dvapara, worship; and in Kali Yuga, chanting the Holy Name is the only way. We are currently in the Kali Yuga of the 28th Mahayuga. The total duration is 4,320,000 human years.",
        "एक महायुग मानव इतिहास का मूल चक्र है, जिसमें चार युग होते हैं: सत्य (स्वर्ण), त्रेता (रजत), द्वापर (कांस्य), और कलयुग (लौह)। वे अवधि में ४:३:२:१ के अनुपात का पालन करते हैं। जैसे-जैसे समय बीतता है, धर्म १००% से घटकर २५% हो जाता है। सत्य युग में, तपस्या मार्ग है; त्रेता में, यज्ञ; द्वापर में, पूजा; और कलयुग में, पवित्र नाम का जप ही एकमात्र रास्ता है। हम वर्तमान में २८वें महायुग के कलयुग में हैं। कुल अवधि ४३,२०,००० मानव वर्ष है।"
    ),
    CosmicTime(
        "1 Kalpa (Day of Brahma)", "१ कल्प (ब्रह्मा का दिन)", "4.32 Billion Years",
        "One Kalpa corresponds to a single daytime of Lord Brahma. It consists of 1,000 Mahayugas. During this vast period, the universe is manifest, and life flourishes across the 14 planetary systems. A Kalpa is divided into 14 Manvantaras (reigns of Manus), each lasting about 71 Mahayugas. At the beginning of a Kalpa, Brahma creates the worlds, and at the end, a partial dissolution (Naimittika Pralaya) occurs where the lower worlds are destroyed by cosmic fire and water. This cycle repeats daily for Brahma.",
        "एक कल्प भगवान ब्रह्मा के एक दिन के बराबर है। इसमें १,००० महायुग होते हैं। इस विशाल अवधि के दौरान, ब्रह्मांड प्रकट होता है, और १४ ग्रह प्रणालियों में जीवन फलता-फूलता है। एक कल्प को १४ मन्वंतरों (मनुओं के शासन) में विभाजित किया गया है, जिनमें से प्रत्येक लगभग ७१ महायुगों तक चलता है। एक कल्प की शुरुआत में, ब्रह्मा लोकों का निर्माण करते हैं, और अंत में, एक आंशिक प्रलय (नैमित्तिक प्रलय) होता है जहाँ निचली दुनिया ब्रह्मांडीय आग और पानी से नष्ट हो जाती है। यह चक्र ब्रह्मा के लिए प्रतिदिन दोहराता है।"
    ),
    CosmicTime(
        "1 Pralaya (Night of Brahma)", "१ प्रलय (ब्रह्मा की रात)", "4.32 Billion Years",
        "Following the day of Brahma is his Night, which is equal in length to the Day (another 4.32 billion years). During this time, Brahma sleeps, and the universe enters a state of dormancy. No active creation takes place. The souls (Jivas) are suspended in a state of deep sleep, merging into the body of Lord Vishnu, awaiting the next dawn to receive new bodies according to their unfinished Karma. The three worlds (Bhur, Bhuvah, Svah) are submerged in the cosmic ocean (Garbhodaka).",
        "ब्रह्मा के दिन के बाद उनकी रात आती है, जो लंबाई में दिन के बराबर (एक और ४.३२ अरब वर्ष) होती है। इस समय के दौरान, ब्रह्मा सोते हैं, और ब्रह्मांड सुप्त अवस्था में प्रवेश करता है। कोई सक्रिय सृजन नहीं होता है। आत्माएं (जीव) गहरी नींद की स्थिति में निलंबित रहती हैं, भगवान विष्णु के शरीर में विलीन हो जाती हैं, अपने अधूरे कर्मों के अनुसार नए शरीर प्राप्त करने के लिए अगली सुबह की प्रतीक्षा करती हैं। तीन लोक (भूर, भुवः, स्वः) ब्रह्मांडीय महासागर (गर्भोदक) में डूब जाते हैं।"
    ),
    CosmicTime(
        "Lifespan (Maha-Kalpa)", "ब्रह्मा की आयु (महा-कल्प)", "311.04 Trillion Years",
        "Brahma lives for 100 divine years. His calculation is: 360 days + 360 nights = 1 Brahma Year. Multiplied by 100, the total lifespan is 311.04 Trillion human years. This colossal period is called a 'Maha-Kalpa'. At the end of this lifespan, the entire material manifestation—including Brahma, the galaxies, and the elements—dissolves completely into the Supreme Lord (Prakriti Laya). There is no more matter, only the spiritual sky, until the Lord glances at Prakriti again to start a new cycle.",
        "ब्रह्मा १०० दिव्य वर्षों तक जीवित रहते हैं। उनकी गणना है: ३६० दिन + ३६० रातें = १ ब्रह्मा वर्ष। १०० से गुणा करने पर, कुल जीवनकाल ३११.०४ ट्रिलियन (खरब) मानव वर्ष होता है। इस विशाल अवधि को 'महा-कल्प' कहा जाता है। इस जीवनकाल के अंत में, ब्रह्मा, आकाशगंगाओं और तत्वों सहित संपूर्ण भौतिक अभिव्यक्ति, पूरी तरह से सर्वोच्च भगवान (प्रकृति लय) में विलीन हो जाती है। जब तक भगवान एक नया चक्र शुरू करने के लिए प्रकृति पर फिर से नज़र नहीं डालते, तब तक कोई पदार्थ नहीं होता, केवल आध्यात्मिक आकाश होता है।"
    ),
    CosmicTime(
        "Current Age (Varaha Kalpa)", "वर्तमान आयु (वाराह कल्प)", "51st Year, 1st Day",
        "According to Vedic chronology, Brahma has completed the first half of his life (50 years), known as 'Prathama-Parardha'. We are currently in the first day of his 51st year, called the 'Shveta-Varaha Kalpa' (Era of the White Boar). Within this day, 6 Manvantaras have passed, and we are in the 7th (Vaivasvata Manvantara). This precise dating allows Yogis to understand their position in the cosmic timeline and realize the fleeting nature of material existence compared to eternity.",
        "वैदिक कालक्रम के अनुसार, ब्रह्मा ने अपने जीवन का पहला भाग (५० वर्ष) पूरा कर लिया है, जिसे 'प्रथम-परार्ध' कहा जाता है। हम वर्तमान में उनके ५१वें वर्ष के पहले दिन में हैं, जिसे 'श्वेत-वाराह कल्प' (सफेद वराह का युग) कहा जाता है। इस दिन के भीतर, ६ मन्वंतर बीत चुके हैं, और हम ७वें (वैवस्वत मन्वंतर) में हैं। यह सटीक डेटिंग योगियों को ब्रह्मांडीय समयरेखा में अपनी स्थिति को समझने और अनंत काल की तुलना में भौतिक अस्तित्व की क्षणभंगुर प्रकृति का एहसास करने की अनुमति देती है।"
    )
)// --- F. Temples & Legends ---
private val templesList = listOf(
    TempleInfo(
        "Jagatpita Brahma Mandir", "जगतपिता ब्रह्मा मंदिर", "Pushkar, Rajasthan",
        "This is the most famous and prominent temple dedicated to Lord Brahma in the world, dating back to the 14th century (though the site is ancient). Legend says Brahma chose this spot for a Yajna, but when his wife Savitri was late, he married Gayatri to complete the ritual. Enraged, Savitri cursed him that he would be worshipped primarily only in Pushkar. The temple features a distinct red spire (Shikara) and a Hamsa (Swan) motif. It is built of marble and stone slabs. During the Kartik Poornima festival, thousands of pilgrims take a holy dip in the Pushkar Lake and visit this shrine.",
        "यह दुनिया में भगवान ब्रह्मा को समर्पित सबसे प्रसिद्ध और प्रमुख मंदिर है, जो १४वीं शताब्दी का है (हालाँकि यह स्थल प्राचीन है)। किंवदंती है कि ब्रह्मा ने एक यज्ञ के लिए इस स्थान को चुना था, लेकिन जब उनकी पत्नी सावित्री को देर हो गई, तो उन्होंने अनुष्ठान पूरा करने के लिए गायत्री से विवाह कर लिया। क्रोधित होकर, सावित्री ने उन्हें श्राप दिया कि उनकी पूजा मुख्य रूप से केवल पुष्कर में ही की जाएगी। मंदिर में एक विशिष्ट लाल शिखर और हंस का रूपांकन है। यह संगमरमर और पत्थर की सिल्लियों से बना है। कार्तिक पूर्णिमा उत्सव के दौरान, हजारों तीर्थयात्री पुष्कर झील में पवित्र डुबकी लगाते हैं और इस मंदिर के दर्शन करते हैं।",
        true
    ),
    TempleInfo(
        "Brahmapureeswarar Temple", "ब्रह्मापुरीेश्वर मंदिर", "Tiruchirappalli, Tamil Nadu",
        "Located in Tirupattur, this temple is unique because here Brahma is worshipped alongside Shiva. Legend states that Brahma became arrogant about his creation, so Shiva severed his fifth head. To regain his lost tejas (light), Brahma worshipped Shiva at this spot. Pleased, Shiva blessed him and gave him the power to change the destiny ('Vidhi') of devotees. Thus, pilgrims visit here to pray for a change in their fate. There is a separate shrine for Brahma in meditative pose seated on a lotus. It is one of the 12 shrines of Shiva, but famous for Brahma's blessings.",
        "तिरुचिरापल्ली के पास स्थित, यह मंदिर अद्वितीय है क्योंकि यहाँ शिव के साथ ब्रह्मा की पूजा की जाती है। किंवदंती है कि ब्रह्मा को अपनी रचना पर अहंकार हो गया था, इसलिए शिव ने उनका पांचवां सिर काट दिया। अपना खोया हुआ तेज वापस पाने के लिए, ब्रह्मा ने इस स्थान पर शिव की पूजा की। प्रसन्न होकर, शिव ने उन्हें आशीर्वाद दिया और उन्हें भक्तों के भाग्य ('विधि') को बदलने की शक्ति दी। इस प्रकार, तीर्थयात्री अपने भाग्य में बदलाव के लिए प्रार्थना करने यहाँ आते हैं। यहाँ कमल पर विराजमान ध्यान मुद्रा में ब्रह्मा का एक अलग मंदिर है।",
        false
    ),
    TempleInfo(
        "Asotra Brahma Temple", "आसोतरा ब्रह्मा मंदिर", "Barmer, Rajasthan",
        "Unlike the ancient temple at Pushkar, the Asotra temple is a relatively modern marvel, built by the Rajpurohit community and Sage Khetaram Ji Maharaj. It is dedicated to Brahma as the 'Kuldevta' (Family Deity) of the Rajpurohits. The idol is carved from Jaisalmer stone, and the temple architecture is a stunning example of Rajasthani craftsmanship. It is one of the few places where Brahma is worshipped with Savitri. The daily rituals here focus on peace and the welfare of the world. It serves as a major pilgrimage center for the community.",
        "पुष्कर के प्राचीन मंदिर के विपरीत, आसोतरा मंदिर एक अपेक्षाकृत आधुनिक चमत्कार है, जिसे राजपुरोहित समुदाय और संत खेताराम जी महाराज द्वारा बनाया गया है। यह राजपुरोहितों के 'कुलदेवता' के रूप में ब्रह्मा को समर्पित है। मूर्ति जैसलमेर के पत्थर से बनी है, और मंदिर की वास्तुकला राजस्थानी शिल्प कौशल का एक शानदार उदाहरण है। यह उन कुछ स्थानों में से एक है जहाँ सावित्री के साथ ब्रह्मा की पूजा की जाती है। यहाँ के दैनिक अनुष्ठान शांति और विश्व कल्याण पर केंद्रित हैं।",
        false
    ),
    TempleInfo(
        "Thirunavaya Navamukunda", "तिरुनावया नवमुकुंद", "Malappuram, Kerala",
        "Situated on the banks of the Nila (Bharathapuzha) River, this is an ancient Trimurti temple. While the main deity is Navamukunda (Vishnu), there are separate shrines for Brahma and Shiva, making it a rare spiritual convergence. It is historically significant for the 'Mamankam' festival. The location is extremely sacred for 'Pitru Tharpanam' (rituals for ancestors), as it is believed that Brahma himself performed a Yajna here. The presence of Brahma makes the rituals performed here highly efficacious for the liberation of departed souls.",
        "नीला (भरतपुझा) नदी के तट पर स्थित, यह एक प्राचीन त्रिमूर्ति मंदिर है। जबकि मुख्य देवता नवमुकुंद (विष्णु) हैं, ब्रह्मा और शिव के लिए अलग-अलग मंदिर हैं, जो इसे एक दुर्लभ आध्यात्मिक संगम बनाते हैं। यह ऐतिहासिक रूप से 'मामंकम' उत्सव के लिए महत्वपूर्ण है। यह स्थान 'पितृ तर्पण' (पूर्वजों के लिए अनुष्ठान) के लिए अत्यंत पवित्र है, क्योंकि ऐसा माना जाता है कि स्वयं ब्रह्मा ने यहाँ एक यज्ञ किया था। ब्रह्मा की उपस्थिति यहाँ किए गए अनुष्ठानों को दिवंगत आत्माओं की मुक्ति के लिए अत्यधिक प्रभावशाली बनाती है।",
        false
    ),
    TempleInfo(
        "Erawan Shrine (Phra Phrom)", "एरावन तीर्थ", "Bangkok, Thailand",
        "This shrine demonstrates the spread of Hindu cosmology to Southeast Asia. Known locally as 'Phra Phrom', it houses a golden statue of the four-faced Brahma. Unlike Indian temples, it is an open-air shrine located at a busy city intersection. It is world-famous for granting material wishes, success, and protection. Devotees offer teakwood elephants, garlands, and traditional Thai dance performances as gratitude. It symbolizes the fusion of Thai Buddhism and Hindu traditions, where Brahma is revered as a deity of great fortune and mercy.",
        "यह तीर्थ दक्षिण पूर्व एशिया में हिंदू ब्रह्मांड विज्ञान के प्रसार को प्रदर्शित करता है। स्थानीय रूप से 'फ्रा फ्ह्रोम' के रूप में जाना जाता है, इसमें चार मुख वाले ब्रह्मा की स्वर्ण मूर्ति है। भारतीय मंदिरों के विपरीत, यह एक व्यस्त शहर के चौराहे पर स्थित एक खुली हवा वाला मंदिर है। यह भौतिक इच्छाओं, सफलता और सुरक्षा प्रदान करने के लिए विश्व प्रसिद्ध है। भक्त कृतज्ञता के रूप में सागौन की लकड़ी के हाथी, माला और पारंपरिक थाई नृत्य प्रदर्शन करते हैं। यह थाई बौद्ध धर्म और हिंदू परंपराओं के संलयन का प्रतीक है।",
        true
    ),
    TempleInfo(
        "Khedbrahma Temple", "खेडब्रह्मा मंदिर", "Sabarkantha, Gujarat",
        "Khedbrahma is located at the confluence of three small rivers. Mythologically, it is believed to be the spot where Brahma dug the earth to bring the river Hiranyaksha (Harnav) to the surface to purify the land. The temple dates back to the 11th century and features a four-faced idol of Brahma. It is closely associated with the tribal Bhil community and the Aditi Vav (stepwell) located nearby. Legends say that this was a major center of Brahma worship before the focus shifted due to historical changes. A great fair is held here during Chaitra month.",
        "खेडब्रह्मा तीन छोटी नदियों के संगम पर स्थित है। पौराणिक रूप से, यह माना जाता है कि यह वह स्थान है जहाँ ब्रह्मा ने भूमि को शुद्ध करने के लिए हिरण्याक्ष (हारनव) नदी को सतह पर लाने के लिए पृथ्वी खोदी थी। यह मंदिर ११वीं शताब्दी का है और इसमें ब्रह्मा की चार मुख वाली मूर्ति है। यह आदिवासी भील समुदाय और पास में स्थित अदिति वाव (बावड़ी) से निकटता से जुड़ा हुआ है। किंवदंतियां कहती हैं कि ऐतिहासिक परिवर्तनों के कारण ध्यान केंद्रित होने से पहले यह ब्रह्मा पूजा का एक प्रमुख केंद्र था।",
        false
    )
)

private val legends = listOf(
    DetailItem(
        "Shiva's Curse (The Column of Fire)", "शिव का श्राप (ज्योतिर्लिंग)",
        "The legend begins with a dispute between Brahma and Vishnu regarding supremacy. To settle it, Lord Shiva appeared as an infinite pillar of fire (Jyotirlinga). Brahma took the form of a swan to find the top, while Vishnu became a boar to find the base. Unable to find the summit after eons, Brahma encountered a Ketaki flower falling from the top. He falsely persuaded the flower to bear witness that he had reached the peak. Enraged by this deception and lack of truthfulness, Shiva appeared and cursed Brahma, declaring that he would never be worshipped in temples on Earth, while Vishnu was blessed for his humility.",
        "कथा ब्रह्मा और विष्णु के बीच श्रेष्ठता के विवाद से शुरू होती है। इसे सुलझाने के लिए, भगवान शिव अग्नि के एक अनंत स्तंभ (ज्योतिर्लिंग) के रूप में प्रकट हुए। ब्रह्मा ने शीर्ष खोजने के लिए हंस का रूप लिया, जबकि विष्णु आधार खोजने के लिए वराह बन गए। युगों तक शिखर न मिल पाने पर, ब्रह्मा को ऊपर से गिरता हुआ केतकी का फूल मिला। उन्होंने फूल को यह झूठी गवाही देने के लिए मना लिया कि वह शिखर तक पहुँच गए हैं। इस धोखे और सत्य की कमी से क्रोधित होकर, शिव प्रकट हुए और ब्रह्मा को श्राप दिया कि पृथ्वी पर मंदिरों में उनकी कभी पूजा नहीं की जाएगी, जबकि विष्णु को उनकी विनम्रता के लिए आशीर्वाद दिया गया।",
        Icons.Default.Block,
        BrahmaColors.TextSecondary
    ),
    DetailItem(
        "Saraswati's Curse (The Pushkar Yagna)", "सरस्वती का श्राप (पुष्कर यज्ञ)",
        "Brahma performed a great Yagna at Pushkar Lake to sanctify the earth. According to Vedic rites, the presence of the wife is mandatory for such rituals. However, his consort Savitri (Saraswati) was delayed, waiting for other goddesses. As the auspicious moment (Muhurta) was slipping away, Brahma hastily married a local milkmaid named Gayatri (an incarnation of pure Shakti) to complete the sacrifice. When Savitri finally arrived and saw Gayatri sitting in her place, she was furious. She cursed Brahma that he would be forgotten by humanity and that Pushkar would be the only holy place where he would be actively worshipped.",
        "ब्रह्मा ने पृथ्वी को पवित्र करने के लिए पुष्कर झील में एक महान यज्ञ किया। वैदिक संस्कारों के अनुसार, ऐसे अनुष्ठानों के लिए पत्नी की उपस्थिति अनिवार्य है। हालाँकि, उनकी पत्नी सावित्री (सरस्वती) को अन्य देवी-देवताओं की प्रतीक्षा करने में देरी हो गई। चूँकि शुभ मुहूर्त निकल रहा था, इसलिए ब्रह्मा ने यज्ञ पूरा करने के लिए गायत्री (विशुद्ध शक्ति का अवतार) नामक एक स्थानीय ग्वालिन से शीघ्रता से विवाह कर लिया। जब सावित्री अंततः आईं और गायत्री को अपने स्थान पर बैठे देखा, तो वह क्रोधित हो गईं। उन्होंने ब्रह्मा को श्राप दिया कि मानवता उन्हें भूल जाएगी और पुष्कर ही एकमात्र पवित्र स्थान होगा जहाँ उनकी सक्रिय रूप से पूजा की जाएगी।",
        Icons.Default.Warning,
        BrahmaColors.TextSecondary
    )
)
private val manusList = listOf(
    ManuModel(
        1, "Svayambhuva", "स्वायम्भुव", "Past",
        "Svayambhuva is the first Manu, born directly from the mind of Lord Brahma to populate the universe. He married Shatarupa and had two famous sons, Priyavrata and Uttanapada (father of Dhruva), through whom the royal lineages began. He established the 'Manu Smriti', the original code of conduct and Dharma for humanity. During his reign, the concept of dividing the sexes and species was established. Lord Vishnu incarnated as Yajna (Sacrifice) to protect the world. His reign set the foundational blueprint for all subsequent eras. He is the grandfather of the first Prajapatis.",
        "स्वायम्भुव पहले मनु हैं, जो ब्रह्मांड को बसाने के लिए सीधे भगवान ब्रह्मा के मन से पैदा हुए थे। उन्होंने शतरूपा से विवाह किया और उनके दो प्रसिद्ध पुत्र, प्रियव्रत और उत्तानपाद (ध्रुव के पिता) थे, जिनके माध्यम से शाही वंश शुरू हुए। उन्होंने मानवता के लिए आचरण और धर्म की मूल संहिता 'मनु स्मृति' की स्थापना की। उनके शासनकाल के दौरान, लिंगों और प्रजातियों को विभाजित करने की अवधारणा स्थापित की गई थी। भगवान विष्णु ने दुनिया की रक्षा के लिए यज्ञ (बलिदान) के रूप में अवतार लिया। उनके शासनकाल ने बाद के सभी युगों के लिए आधारभूत खाका तैयार किया। वे प्रथम प्रजापतियों के दादा हैं।"
    ),
    ManuModel(
        2, "Svarocisha", "स्वारोचिष", "Past",
        "Svarocisha was the son of Agni (Fire God), known for his immense radiance and fiery temperament. During his Manvantara, the gods were known as the Tushitas, and the Indra was Rochana. This era saw the expansion of agricultural knowledge and the development of textiles for the growing population. Lord Vishnu appeared as the Avatar Vibhu to teach the path of renunciation. Legends say Svarocisha was born from the union of a Gandharva and a celestial nymph, giving him a divine charm. He focused on the prosperity of household life (Grihastha Dharma).",
        "स्वारोचिष अग्नि (अग्नि देव) के पुत्र थे, जो अपने अपार तेज और उग्र स्वभाव के लिए जाने जाते थे। उनके मन्वंतर के दौरान, देवताओं को तुषित के रूप में जाना जाता था, और इंद्र रोचन थे। इस युग में कृषि ज्ञान का विस्तार और बढ़ती आबादी के लिए वस्त्रों का विकास देखा गया। भगवान विष्णु त्याग का मार्ग सिखाने के लिए अवतार विभु के रूप में प्रकट हुए। किंवदंतियां कहती हैं कि स्वारोचिष का जन्म एक गंधर्व और एक दिव्य अप्सरा के मिलन से हुआ था, जिसने उन्हें एक दिव्य आकर्षण दिया। उन्होंने गृहस्थ जीवन (गृहस्थ धर्म) की समृद्धि पर ध्यान केंद्रित किया।"
    ),
    ManuModel(
        3, "Uttama", "उत्तम", "Past",
        "Uttama was the son of King Priyavrata and Queen Suruchi. His reign was marked by absolute adherence to truth, but also by the growing divide between the Devas (gods) and Asuras (demons). The Indra of this era was Satyajit, and the gods were the Satyas, Vedas, and Bhadras. Lord Vishnu incarnated as Satyasena to eliminate the wicked Yakshas and Rakshasas who were terrorizing the world. Uttama's life taught the lesson that a ruler must treat all subjects equally, regardless of their origin. It was a time of establishing political boundaries.",
        "उत्तम राजा प्रियव्रत और रानी सुरुचि के पुत्र थे। उनका शासनकाल सत्य के प्रति पूर्ण पालन द्वारा चिह्नित किया गया था, लेकिन देवताओं और असुरों के बीच बढ़ती खाई भी देखी गई। इस युग के इंद्र सत्यजीत थे, और देवता सत्य, वेद और भद्र थे। भगवान विष्णु ने दुनिया को आतंकित करने वाले दुष्ट यक्षों और राक्षसों को खत्म करने के लिए सत्यसेन के रूप में अवतार लिया। उत्तम के जीवन ने यह सबक सिखाया कि एक शासक को सभी प्रजा के साथ समान व्यवहार करना चाहिए, चाहे उनकी उत्पत्ति कुछ भी हो। यह राजनीतिक सीमाएँ स्थापित करने का समय था।"
    ),
    ManuModel(
        4, "Tamasa", "तामस", "Past",
        "Tamasa was the brother of Uttama. His Manvantara is historically significant for the 'Gajendra Moksha' (Liberation of the Elephant King). When the devotee elephant Gajendra was caught by a crocodile, Lord Vishnu incarnated as Hari to save him, emphasizing that devotion (Bhakti) is superior to rituals. The Indra of this period was Trishikha. Tamasa represents the turning point where devotion began to supersede the rigid ritualistic practices of the earlier eras. He ruled with a focus on protecting the weak and the animal kingdom.",
        "तामस उत्तम के भाई थे। उनका मन्वंतर ऐतिहासिक रूप से 'गजेंद्र मोक्ष' (हाथी राजा की मुक्ति) के लिए महत्वपूर्ण है। जब भक्त हाथी गजेंद्र को मगरमच्छ ने पकड़ लिया, तो भगवान विष्णु उसे बचाने के लिए हरि के रूप में अवतरित हुए, इस बात पर जोर दिया कि भक्ति अनुष्ठानों से श्रेष्ठ है। इस काल के इंद्र त्रिशिख थे। तामस उस मोड़ का प्रतिनिधित्व करते हैं जहां भक्ति ने पहले के युगों की कठोर अनुष्ठानिक प्रथाओं का स्थान लेना शुरू कर दिया था। उन्होंने कमजोरों और जानवरों के साम्राज्य की रक्षा करने पर ध्यान केंद्रित करते हुए शासन किया।"
    ),
    ManuModel(
        5, "Raivata", "रैवत", "Past",
        "Raivata was the twin brother of Tamasa. He is credited with major advancements in astronomy and the ordering of the cosmos. At the request of Goddess Lakshmi, he established the planet Vaikuntha within the material universe so devotees could glimpse the divine abode. The Indra was Vibhu, and the Avatar of Vishnu was Vaikuntha, created to demonstrate the structure of the divine realms. This era was characterized by a deep study of the stars and the movement of time itself. Raivata's rule ensured the synchronization of earthly time with cosmic time.",
        "रैवत तामस के जुड़वां भाई थे। उन्हें खगोल विज्ञान में बड़ी प्रगति और ब्रह्मांड को व्यवस्थित करने का श्रेय दिया जाता है। देवी लक्ष्मी के अनुरोध पर, उन्होंने भौतिक ब्रह्मांड के भीतर वैकुंठ ग्रह की स्थापना की ताकि भक्त दिव्य निवास की झलक पा सकें। इंद्र विभु थे, और विष्णु के अवतार वैकुंठ थे, जो दिव्य लोकों की संरचना को प्रदर्शित करने के लिए बनाए गए थे। इस युग की विशेषता सितारों और समय की गति का गहरा अध्ययन था। रैवत के नियम ने ब्रह्मांडीय समय के साथ पृथ्वी के समय का तालमेल सुनिश्चित किया।"
    ),
    ManuModel(
        6, "Chakshusha", "चाक्षुष", "Past",
        "Chakshusha was the son of Sage Chakshu. His Manvantara is arguably the most dynamic in the past, as it hosted the Great Churning of the Ocean (Samudra Manthan). This cosmic event produced the Nectar of Immortality (Amrita), the deadly poison Halahala, and Goddess Lakshmi herself. Lord Vishnu took the form of the Kurma (Tortoise) Avatar to support the mountain during the churning and the Ajita Avatar to assist the gods. The Indra was Mantradruma. This era defined the hierarchy of the universe, granting immortality to the Devas and relegating the Asuras to the netherworlds.",
        "चाक्षुष ऋषि चक्षु के पुत्र थे। उनका मन्वंतर अतीत में सबसे अधिक गतिशील है, क्योंकि इसमें महान समुद्र मंथन हुआ था। इस लौकिक घटना ने अमरता का अमृत, घातक विष हलाहल और स्वयं देवी लक्ष्मी का निर्माण किया। भगवान विष्णु ने मंथन के दौरान पहाड़ को सहारा देने के लिए कूर्म (कछुआ) अवतार और देवताओं की सहायता के लिए अजित अवतार का रूप लिया। इंद्र मंत्रद्रुम थे। इस युग ने ब्रह्मांड के पदानुक्रम को परिभाषित किया, देवताओं को अमरता प्रदान की और असुरों को पाताल लोक में भेज दिया।"
    ),
    ManuModel(
        7, "Vaivasvata", "वैवस्वत", "Present",
        "We are currently in the 7th Manvantara ruled by Vaivasvata Manu, the son of Vivasvan (The Sun God) and Sanjana. He is the survivor of the Great Deluge (Pralaya), having been saved by Lord Vishnu in the Matsya (Fish) Avatar who guided his boat (the Ark) through the floodwaters. He is the progenitor of the current human race. The famous Solar Dynasty (Ikshvaku) and Lunar Dynasty descend from his children. The Ramayana and Mahabharata took place in his reign. The current Saptarishis include Vashistha and Kashyapa, and the current Indra is Purandara.",
        "हम वर्तमान में विवस्वान (सूर्य देव) और संजना के पुत्र वैवस्वत मनु द्वारा शासित ७वें मन्वंतर में हैं। वे महाप्रलय के उत्तरजीवी हैं, जिन्हें भगवान विष्णु ने मत्स्य (मछली) अवतार में बचाया था, जिन्होंने बाढ़ के पानी के माध्यम से उनकी नाव का मार्गदर्शन किया था। वे वर्तमान मानव जाति के पूर्वज हैं। प्रसिद्ध सूर्य वंश (इक्ष्वाकु) और चंद्र वंश उनके बच्चों से आते हैं। रामायण और महाभारत उनके शासनकाल में हुए थे। वर्तमान सप्तर्षियों में वसिष्ठ और कश्यप शामिल हैं, और वर्तमान इंद्र पुरंदर हैं।"
    ),
    ManuModel(
        8, "Savarni", "सावर्णि", "Future",
        "Savarni Manu is the son of Surya and Chhaya (Shadow), making him the half-brother of Shani (Saturn) and Yama (Death). In this upcoming era, the righteous Demon King Bali (currently waiting in Sutala) will be rewarded for his devotion by becoming the new Indra. The seven immortals (Chiranjeevis) including Ashwatthama, Parashurama, and Vyasa will ascend to the position of the Saptarishis. Lord Vishnu will incarnate as Sarvabhauma. This era represents the triumph of patience and the reward of long-term penance.",
        "सावर्णि मनु सूर्य और छाया के पुत्र हैं, जो उन्हें शनि और यम (मृत्यु) का सौतेला भाई बनाता है। इस आगामी युग में, धर्मी दानव राजा बलि (वर्तमान में सुतल में प्रतीक्षा कर रहे) को उनकी भक्ति के लिए नए इंद्र बनने का इनाम दिया जाएगा। अश्वत्थामा, परशुराम और व्यास सहित सात अमर (चिरंजीवी) सप्तर्षियों के पद पर आसीन होंगे। भगवान विष्णु सार्वभौम के रूप में अवतार लेंगे। यह युग धैर्य की जीत और दीर्घकालिक तपस्या के पुरस्कार का प्रतिनिधित्व करता है।"
    ),
    ManuModel(
        9, "Daksha-Savarni", "दक्ष-सावर्णि", "Future",
        "Daksha-Savarni is the son of Varuna (God of Water). His Manvantara will be a period of immense mental power and scientific advancement where physical boundaries are transcended by psychic abilities. The Indra will be Adbhuta. Lord Vishnu will incarnate as Rishabha to teach the ultimate path of detachment and self-realization to a society that might become too attached to powers. The distinction between the material and spiritual worlds will blur. Dharma will be upheld through wisdom rather than ritual.",
        "दक्ष-सावर्णि वरुण (जल के देवता) के पुत्र हैं। उनका मन्वंतर अपार मानसिक शक्ति और वैज्ञानिक प्रगति का काल होगा जहाँ भौतिक सीमाओं को मानसिक क्षमताओं द्वारा पार किया जाएगा। इंद्र अद्भुत होंगे। भगवान विष्णु ऋषभ के रूप में उस समाज को वैराग्य और आत्म-साक्षात्कार का अंतिम मार्ग सिखाने के लिए अवतार लेंगे जो शक्तियों से बहुत अधिक जुड़ा हो सकता है। भौतिक और आध्यात्मिक दुनिया के बीच का अंतर धुंधला हो जाएगा। धर्म को अनुष्ठान के बजाय ज्ञान के माध्यम से कायम रखा जाएगा।"
    ),
    ManuModel(
        10, "Brahma-Savarni", "ब्रह्म-सावर्णि", "Future",
        "Brahma-Savarni is the son of Upashloka. This era is predicted to be a time of peace and high learning where the Vedas will be chanted continuously by the entire population, resonating through the ether. The Indra will be Shambhu. Lord Vishnu will appear as the Avatar Vishvaksena to maintain the purity of the worlds. There will be no wars, and weapons will become obsolete. Humanity will exist in a state of semi-divine consciousness, living in harmony with cosmic laws.",
        "ब्रह्म-सावर्णि उपश्लोक के पुत्र हैं। इस युग के शांति और उच्च शिक्षा का समय होने की भविष्यवाणी की गई है, जहाँ पूरी आबादी द्वारा वेदों का निरंतर जाप किया जाएगा, जो ईथर के माध्यम से गूंजेंगे। इंद्र शंभू होंगे। भगवान विष्णु लोकों की पवित्रता बनाए रखने के लिए अवतार विष्वक्सेन के रूप में प्रकट होंगे। कोई युद्ध नहीं होगा, और हथियार अप्रचलित हो जाएंगे। मानवता ब्रह्मांडीय नियमों के साथ सद्भाव में रहते हुए, अर्ध-दिव्य चेतना की स्थिति में मौजूद रहेगी।"
    ),
    ManuModel(
        11, "Dharma-Savarni", "धर्म-सावर्णि", "Future",
        "Dharma-Savarni is self-manifested (Svayambhu) and represents the absolute restoration of righteousness. In this era, Dharma will stand firmly on all four legs (Truth, Austerity, Cleanliness, Compassion). Temples and places of worship will manifest naturally without human labor. The Indra will be Vaidhrita. Lord Vishnu will incarnate as Dharmasetu to protect the worlds. It serves as a 'Golden Age' within the larger cycle of the Kalpa, offering a respite from the degradation of previous ages.",
        "धर्म-सावर्णि स्वयंभू हैं और धार्मिकता की पूर्ण बहाली का प्रतिनिधित्व करते हैं। इस युग में, धर्म अपने चारों चरणों (सत्य, तप, स्वच्छता, दया) पर मजबूती से खड़ा होगा। मंदिर और पूजा स्थल मानव श्रम के बिना स्वाभाविक रूप से प्रकट होंगे। इंद्र वैधृत होंगे। भगवान विष्णु लोकों की रक्षा के लिए धर्मसेतु के रूप में अवतार लेंगे। यह कल्प के बड़े चक्र के भीतर 'स्वर्ण युग' के रूप में कार्य करता है, जो पिछले युगों के पतन से राहत प्रदान करता है।"
    ),
    ManuModel(
        12, "Rudra-Savarni", "रुद्र-सावर्णि", "Future",
        "Rudra-Savarni is the son of Rudra (Lord Shiva). His reign will be marked by intense austerity, yogic practices, and a direct connection with the destructive/regenerative forces of Shiva. The geography of the earth will change drastically as the planet prepares for the final phases of the Kalpa. The Indra will be Ritudhama. Lord Vishnu will incarnate as Svadhama. The population will possess fierce determination and spiritual fire (Tapas), focusing more on liberation (Moksha) than material enjoyment.",
        "रुद्र-सावर्णि रुद्र (भगवान शिव) के पुत्र हैं। उनके शासनकाल को गहन तपस्या, योग प्रथाओं और शिव की विनाशकारी/पुनर्योजी शक्तियों के साथ सीधे संबंध द्वारा चिह्नित किया जाएगा। पृथ्वी का भूगोल काफी बदल जाएगा क्योंकि ग्रह कल्प के अंतिम चरणों की तैयारी कर रहा है। इंद्र ऋतुधामा होंगे। भगवान विष्णु स्वधामा के रूप में अवतार लेंगे। आबादी के पास उग्र दृढ़ संकल्प और आध्यात्मिक अग्नि (तप) होगी, जो भौतिक भोग की तुलना में मुक्ति (मोक्ष) पर अधिक ध्यान केंद्रित करेगी।"
    ),
    ManuModel(
        13, "Deva-Savarni", "देव-सावर्णि", "Future",
        "Deva-Savarni is the son of Satyasaha. This is a mystic era where the veil between the physical and astral worlds is thin. Humans will possess natural Siddhis (supernatural powers) like telepathy and flight. The Indra will be Divaspati. Lord Vishnu will incarnate as Yogeshwara to teach the final principles of Yoga and union with the divine. It is the penultimate stage of the Kalpa, where life becomes more ethereal and less dependent on gross matter.",
        "देव-सावर्णि सत्यसह के पुत्र हैं। यह एक रहस्यवादी युग है जहाँ भौतिक और सूक्ष्म लोकों के बीच का पर्दा पतला है। मनुष्यों के पास टेलीपैथी और उड़ान जैसी प्राकृतिक सिद्धियाँ (अलौकिक शक्तियाँ) होंगी। इंद्र दिवस्पति होंगे। भगवान विष्णु योग और परमात्मा के साथ मिलन के अंतिम सिद्धांतों को सिखाने के लिए योगेश्वर के रूप में अवतार लेंगे। यह कल्प का अंतिम चरण है, जहाँ जीवन अधिक ईथर और स्थूल पदार्थ पर कम निर्भर हो जाता है।"
    ),
    ManuModel(
        14, "Indra-Savarni", "इन्द्र-सावर्णि", "Future",
        "Indra-Savarni is the 14th and final Manu. He oversees the 'Twilight of the Kalpa', the winding down of the universe before Brahma goes to sleep (Pralaya). The Indra will be Shuchi. Lord Vishnu will incarnate as Brihadbhanu to grant final liberation to all remaining souls and store the seeds of creation for the next cycle. The activity of the universe slows down, and deep meditation becomes the natural state of being. It is the closing chapter of the cosmic day.",
        "इन्द्र-सावर्णि १४वें और अंतिम मनु हैं। वे 'कल्प की सांझ', ब्रह्मा के सोने (प्रलय) से पहले ब्रह्मांड के समापन की देखरेख करते हैं। इंद्र शुचि होंगे। भगवान विष्णु सभी शेष आत्माओं को अंतिम मुक्ति प्रदान करने और अगले चक्र के लिए सृजन के बीजों को संग्रहीत करने के लिए बृहद्भानु के रूप में अवतार लेंगे। ब्रह्मांड की गतिविधि धीमी हो जाती है, और गहरा ध्यान अस्तित्व की स्वाभाविक स्थिति बन जाता है। यह ब्रह्मांडीय दिन का अंतिम अध्याय है।"
    )
)

// --- G. SECRET MYTHS (Unknown Stories) ---
private val secretMythsList = listOf(
    MythModel(
        "The 5th Head (Brahma Kapalam)", "पाँचवा सिर (ब्रह्म कपाल)",
        "Legends state that Brahma originally had five heads, equal to Lord Shiva. Filled with arrogance, his fifth head (looking upwards) began to speak disrespectfully to Shiva and the Vedas. To curb this ego, Shiva took the form of the fierce Bhairava and severed the fifth head with his fingernail. However, the skull (Kapala) stuck to Shiva's hand due to the sin of 'Brahmahatya' (killing a Brahmin). Shiva had to wander as a mendicant (Bhikshatana) until he reached Kashi, where the skull finally fell off. This myth signifies that ego must be removed to attain true divinity.",
        "किंवदंतियों में कहा गया है कि मूल रूप से ब्रह्मा के पांच सिर थे, जो भगवान शिव के बराबर थे। अहंकार से भरकर, उनका पांचवां सिर (ऊपर की ओर देखने वाला) शिव और वेदों के प्रति अपमानजनक बातें करने लगा। इस अहंकार को रोकने के लिए, शिव ने उग्र भैरव का रूप धारण किया और अपने नाखून से पांचवें सिर को काट दिया। हालाँकि, 'ब्रह्महत्या' (ब्राह्मण की हत्या) के पाप के कारण खोपड़ी (कपाल) शिव के हाथ से चिपक गई। शिव को भिक्षाटन (भिक्षुक) के रूप में तब तक भटकना पड़ा जब तक कि वे काशी नहीं पहुँच गए, जहाँ अंततः खोपड़ी गिर गई। यह मिथक दर्शाता है कि सच्ची दिव्यता प्राप्त करने के लिए अहंकार को हटा दिया जाना चाहिए।",
        "Moral: Ego destroys knowledge.",
        Icons.Default.ContentCut
    ),
    MythModel(
        "The Test of Krishna (Vimohana Lila)", "कृष्ण की परीक्षा (विमोहन लीला)",
        "When Krishna was an avatar on Earth, Brahma became confused seeing a simple cowherd boy eating leftovers from his friends. Doubting Krishna's supremacy, Brahma stole all the calves and cowherd boys and hid them in a cave for one year (which was just a moment in Brahma-Loka). When Brahma returned, he was shocked to see Krishna playing with the exact same friends and calves. Krishna had expanded himself to become everyone. Realizing that Krishna was the source of all creation, including himself, Brahma fell at his feet and recited the 'Brahma-Samhita' in praise.",
        "जब कृष्ण पृथ्वी पर अवतार थे, तो ब्रह्मा एक साधारण ग्वाले को अपने दोस्तों का झूठा खाते हुए देखकर भ्रमित हो गए। कृष्ण की सर्वोच्चता पर संदेह करते हुए, ब्रह्मा ने सभी बछड़ों और ग्वालों को चुरा लिया और उन्हें एक साल (जो ब्रह्म-लोक में केवल एक क्षण था) के लिए एक गुफा में छिपा दिया। जब ब्रह्मा लौटे, तो वे कृष्ण को उन्हीं दोस्तों और बछड़ों के साथ खेलते हुए देखकर हैरान रह गए। कृष्ण ने खुद को सभी बनने के लिए विस्तारित कर लिया था। यह महसूस करते हुए कि कृष्ण स्वयं सहित सभी सृष्टि के स्रोत हैं, ब्रह्मा उनके चरणों में गिर पड़े और स्तुति में 'ब्रह्म-संहिता' का पाठ किया।",
        "Moral: The Creator is subordinate to the Supreme.",
        Icons.Default.ChildCare
    ),
    MythModel(
        "Creation of Death (Mrityu)", "मृत्यु की रचना",
        "In the early stages of creation, living beings were immortal and multiplied endlessly, burdening Mother Earth. Brahma, worried about the imbalance, grew angry, and fire escaped his body to destroy the world. Shiva intervened and asked him to find another way. Brahma then created a dark, beautiful woman named 'Mrityu' (Death) and ordered her to kill living beings. She wept, refusing to perform such a cruel task. Brahma collected her tears, which became diseases. He blessed her that she would not be sinful, but merely an agent of transition. Thus, death was born from the Creator's compassion for Earth.",
        "सृष्टि के प्रारंभिक चरणों में, जीवित प्राणी अमर थे और लगातार बढ़ रहे थे, जिससे धरती माता पर बोझ पड़ रहा था। असंतुलन के बारे में चिंतित ब्रह्मा क्रोधित हो गए, और दुनिया को नष्ट करने के लिए उनके शरीर से आग निकल गई। शिव ने हस्तक्षेप किया और उनसे दूसरा रास्ता खोजने को कहा। ब्रह्मा ने तब 'मृत्यु' नाम की एक काली, सुंदर महिला बनाई और उसे जीवित प्राणियों को मारने का आदेश दिया। वह रो पड़ी, और ऐसा क्रूर कार्य करने से इनकार कर दिया। ब्रह्मा ने उसके आँसू एकत्र किए, जो बीमारियाँ बन गए। उन्होंने उसे आशीर्वाद दिया कि वह पापी नहीं होगी, बल्कि केवल संक्रमण की एक एजेंट होगी। इस प्रकार, पृथ्वी के लिए निर्माता की करुणा से मृत्यु का जन्म हुआ।",
        "Moral: Death is necessary for renewal.",
        Icons.Default.Healing
    )
)

// --- H. GLOBAL LORE (Thailand & Beyond) ---
private val globalLoreList = listOf(
    GlobalLoreModel(
        "Thailand", "Phra Phrom (Erawan Shrine)",
        "In Thailand, Brahma is known as 'Phra Phrom' and is extremely popular as the deity of good fortune and protection. The famous Erawan Shrine in Bangkok attracts millions. Here, his four faces represent the four 'Brahmaviharas' (Buddhist virtues): Metta (Loving-kindness), Karuna (Compassion), Mudita (Sympathetic Joy), and Upekkha (Equanimity). Devotees believe he grants material wishes swiftly. He is worshipped not just by Hindus, but by Buddhists across Southeast Asia.",
        "थाईलैंड में, ब्रह्मा को 'फ्रा फ्ह्रोम' के रूप में जाना जाता है और वे सौभाग्य और सुरक्षा के देवता के रूप में बेहद लोकप्रिय हैं। बैंकॉक में प्रसिद्ध एरावन तीर्थ लाखों लोगों को आकर्षित करता है। यहाँ, उनके चार चेहरे चार 'ब्रह्मविहार' (बौद्ध गुणों) का प्रतिनिधित्व करते हैं: मैत्री (प्रेमपूर्ण दया), करुणा, मुदिता (सहानुभूतिपूर्ण खुशी), और उपेक्खा (समभाव)। भक्तों का मानना है कि वे भौतिक इच्छाओं को शीघ्रता से पूरा करते हैं। उनकी पूजा न केवल हिंदुओं द्वारा, बल्कि पूरे दक्षिण पूर्व एशिया में बौद्धों द्वारा की जाती है।",
        Icons.Default.Public
    ),
    GlobalLoreModel(
        "Buddhism", "Brahma Sahampati",
        "In Buddhist sutras, Brahma appears as 'Brahma Sahampati', the most senior of the Mahabrahmas. When Siddhartha Gautama attained enlightenment and became the Buddha, he hesitated to teach, thinking the Dhamma was too difficult for people to understand. It was Brahma Sahampati who descended from the heavens, knelt before the Buddha, and implored him to teach for the sake of those with 'little dust in their eyes'. Thus, Brahma played a crucial role in spreading Buddhism.",
        "बौद्ध सूत्रों में, ब्रह्मा 'ब्रह्मा सहम्पति' के रूप में प्रकट होते हैं, जो महाब्रह्माओं में सबसे वरिष्ठ हैं। जब सिद्धार्थ गौतम ने आत्मज्ञान प्राप्त किया और बुद्ध बने, तो उन्होंने यह सोचकर सिखाने में संकोच किया कि धम्म लोगों के समझने के लिए बहुत कठिन है। यह ब्रह्मा सहम्पति थे जो स्वर्ग से उतरे, बुद्ध के सामने घुटने टेके, और उनसे 'जिनकी आँखों में थोड़ी धूल है' उनके लिए सिखाने की विनती की। इस प्रकार, ब्रह्मा ने बौद्ध धर्म के प्रसार में महत्वपूर्ण भूमिका निभाई।",
        Icons.Default.SelfImprovement
    )
)

// ====================================================================
// 3. MAIN SCREEN COMPOSABLE
// ====================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrahmaDevScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Overview", "Consorts", "Lineage", "Cosmology", "Temples", "Myths", "Global")

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text("Brahmā: The Architect", fontWeight = FontWeight.Black, style = MaterialTheme.typography.titleLarge, color = BrahmaColors.TextPrimary)
                            Text("ब्रह्मा: जगत के सृष्टिकर्ता", style = MaterialTheme.typography.labelMedium, color = BrahmaColors.TextSecondary)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = BrahmaColors.SurfaceCream, titleContentColor = BrahmaColors.TextPrimary),
                    actions = { IconButton(onClick = {}) { Icon(Icons.Default.Info, null, tint = BrahmaColors.DeepAmber) } }
                )
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = BrahmaColors.SurfaceCream,
                    edgePadding = 16.dp,
                    contentColor = BrahmaColors.DeepAmber,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(Modifier.tabIndicatorOffset(tabPositions[selectedTab]), height = 3.dp, color = BrahmaColors.DeepAmber)
                    },
                    divider = { HorizontalDivider(color = BrahmaColors.CreationGold.copy(alpha = 0.4f)) }
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = { Text(title, fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium, fontSize = 14.sp) },
                            selectedContentColor = BrahmaColors.DeepAmber,
                            unselectedContentColor = BrahmaColors.TextSecondary.copy(alpha = 0.7f)
                        )
                    }
                }
            }
        },
        containerColor = BrahmaColors.SurfaceCream
    ) { paddingValues ->
        Crossfade(targetState = selectedTab, animationSpec = tween(400), label = "TabContent", modifier = Modifier.padding(paddingValues)) { tabIndex ->
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize()) {
                when (tabIndex) {
                    0 -> overviewTabContent()
                    1 -> consortTabContent()
                    2 -> lineageTabContent()
                    3 -> cosmologyTabContent()
                    4 -> templeTabContent()
                    5 -> mythsTabContent()
                    6 -> globalLoreTabContent()
                }
                item { FooterNote() }
            }
        }
    }
}

// ====================================================================
// 4. TAB CONTENT LOGIC
// ====================================================================

// --- TAB 1: OVERVIEW ---
fun LazyListScope.overviewTabContent() {
    // [IMAGE ADDED HERE]
    item {
        val isImageExpanded = remember { mutableStateOf(false) }

        if (isImageExpanded.value) {
            Dialog(
                onDismissRequest = { isImageExpanded.value = false },
                properties = DialogProperties(
                    usePlatformDefaultWidth = false,
                    decorFitsSystemWindows = false, // Ensures edge-to-edge fullscreen
                    dismissOnBackPress = true,
                    dismissOnClickOutside = true
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.95f))
                        .clickable { isImageExpanded.value = false }, // Close on background tap
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable._6r30pxvj9rmw0cw2e4rt7ape8),
                        contentDescription = "Lord Brahma Expanded",
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 8.dp)
                            .pointerInput(Unit) {
                                // Consumes the tap to prevent closing when tapping the image directly, without a ripple
                                detectTapGestures(onTap = { /* Do nothing */ })
                            },
                        contentScale = ContentScale.Fit
                    )

                    // Close button at top right
                    IconButton(
                        onClick = { isImageExpanded.value = false },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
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
                .height(320.dp)
                .padding(bottom = 8.dp)
                .clickable { isImageExpanded.value = true }, // Opens image on click
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Image(
                painter = painterResource(R.drawable._6r30pxvj9rmw0cw2e4rt7ape8),
                contentDescription = "Lord Brahma",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }

    item {
        HeroCard("The Creator", "सृष्टिकर्ता", "Brahma is the first being created from the navel lotus of Vishnu. He is the engineer of the universe.", BrahmaColors.DeepAmber)
    }
    items(brahmaOverview) { DetailCard(it) }
    item { SectionHeader("Divine Symbols", "प्रतीक और अर्थ", Icons.Default.Token) }
    items(brahmaSymbols) { SymbolCard(it) }
}

// --- TAB 2: CONSORTS ---
fun LazyListScope.consortTabContent() {
    item {
        HeroCard("The Shaktis", "दिव्य पत्नियाँ", "Knowledge (Saraswati), Purity (Savitri), and Vedic Power (Gayatri) are essential for creation.", BrahmaColors.LotusPink)
    }
    items(consortsList) { ConsortCard(it) }
}

// --- TAB 3: LINEAGE ---
fun LazyListScope.lineageTabContent() {
    item {
        HeroCard("The Manasaputras", "मानसपुत्र", "Brahma created through his mind (Manas) and will (Sankalpa). These sons are the Prajapatis.", BrahmaColors.SageGreen)
    }
    item { SectionHeader("The Great Sages (Rishis)", "सप्तर्षि और प्रजापति", Icons.Default.Groups) }
    items(manasaputrasList) { SageCard(it) }
}

// --- TAB 4: COSMOLOGY ---
fun LazyListScope.cosmologyTabContent() {
    item {
        HeroCard("Brahma's Time", "ब्रह्मांडीय समय", "Time is relative. One day of Brahma (Kalpa) equals 4.32 billion human years.", BrahmaColors.CosmicVoid, Color.White)
    }
    item { SectionHeader("The Scale of Time", "समय की गणना", Icons.Default.Schedule) }
    items(cosmicTimeList) { CosmicTimeCard(it) }
    item { SectionHeader("The Manus (Rulers of Time)", "मन्वंतर के शासक", Icons.Default.Person) }
    items(manusList) { ManuCard(it) }
}

// --- TAB 5: TEMPLES & LORE ---
fun LazyListScope.templeTabContent() {
    item {
        HeroCard("Sacred Abodes", "प्रमुख मंदिर", "Due to Savitri's curse, temples dedicated solely to Brahma are rare.", Color(0xFF795548))
    }
    item { SectionHeader("Why few temples?", "मंदिर कम क्यों हैं?", Icons.Default.QuestionMark) }
    items(legends) { DetailCard(it) }
    item { SectionHeader("Sacred Sites", "प्रमुख तीर्थ", Icons.Default.TempleHindu) }
    items(templesList) { TempleCard(it) }
}

// --- TAB 6: MYTHS ---
fun LazyListScope.mythsTabContent() {
    item { HeroCard("Secret Myths", "अज्ञात कथाएँ", "Stories revealing the complex personality of the Creator.", Color(0xFF4527A0)) }
    items(secretMythsList) { MythCard(it) }
}

// --- TAB 7: GLOBAL ---
fun LazyListScope.globalLoreTabContent() {
    item { HeroCard("Global Influence", "वैश्विक प्रभाव", "Brahma is revered across Southeast Asia, particularly in Thailand.", Color(0xFF00695C)) }
    items(globalLoreList) { GlobalLoreCard(it) }
}

// ====================================================================
// 5. HELPER COMPOSABLES (Cards & UI)
// ====================================================================

@Composable
fun HeroCard(titleEn: String, titleHi: String, desc: String, color: Color, textColor: Color = Color.White) {
    Card(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp), colors = CardDefaults.cardColors(containerColor = color)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titleHi, style = MaterialTheme.typography.headlineSmall, color = textColor, fontWeight = FontWeight.Bold)
            Text(titleEn, style = MaterialTheme.typography.titleMedium, color = textColor.copy(alpha = 0.8f))
            Spacer(Modifier.height(8.dp))
            Text(desc, style = MaterialTheme.typography.bodyMedium, color = textColor)
        }
    }
}

@Composable
fun SectionHeader(titleEn: String, titleHi: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)) {
        Icon(icon, null, tint = BrahmaColors.DeepAmber, modifier = Modifier.size(28.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text(titleHi, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = BrahmaColors.TextPrimary)
            Text(titleEn, style = MaterialTheme.typography.labelSmall, color = BrahmaColors.TextSecondary)
        }
    }
}

@Composable
fun DetailCard(item: DetailItem) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, item.color.copy(alpha = 0.2f))) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Icon(item.icon, null, tint = item.color, modifier = Modifier.size(32.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text(item.titleEn, fontWeight = FontWeight.Bold)
                Text(item.titleHi, color = Color.Gray, fontSize = 14.sp)
                Spacer(Modifier.height(8.dp))
                Text(item.descEn, fontSize = 14.sp)
                HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = Color.LightGray.copy(alpha = 0.3f))
                Text(item.descHi, fontSize = 14.sp, color = Color.DarkGray)
            }
        }
    }
}

@Composable
fun ConsortCard(consort: Consort) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, BrahmaColors.LotusPink.copy(alpha = 0.3f))) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = CircleShape, color = BrahmaColors.LotusPink.copy(alpha = 0.1f), modifier = Modifier.size(40.dp)) {
                    Box(contentAlignment = Alignment.Center) { Icon(consort.icon, null, tint = BrahmaColors.LotusPink) }
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(consort.nameEn, fontWeight = FontWeight.Bold, color = Color(0xFF880E4F))
                    Text(consort.nameHi, fontSize = 14.sp, color = Color.Gray)
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(consort.descEn, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Text(consort.descHi, fontSize = 14.sp, color = Color.DarkGray)
        }
    }
}

@Composable
fun SageCard(sage: Manasaputra) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, BrahmaColors.SageGreen.copy(alpha = 0.3f))) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Surface(shape = CircleShape, color = BrahmaColors.SageGreen.copy(alpha = 0.1f), modifier = Modifier.size(48.dp)) {
                    Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.Person, null, tint = BrahmaColors.SageGreen) }
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(sage.nameEn, fontWeight = FontWeight.Bold, color = BrahmaColors.SageGreen, fontSize = 18.sp)
                    Text(sage.nameHi, fontSize = 14.sp, color = Color.Gray)
                    Surface(color = Color(0xFFFFF3E0), shape = RoundedCornerShape(4.dp)) {
                        Text(sage.role, modifier = Modifier.padding(4.dp), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = BrahmaColors.DeepAmber)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(sage.descEn, fontSize = 14.sp)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.LightGray.copy(alpha = 0.3f))
            Text(sage.descHi, fontSize = 14.sp, color = Color.DarkGray)
            if (sage.consort != "-") {
                Spacer(Modifier.height(12.dp))
                Surface(color = Color(0xFFF3E5F5), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                    Text("Consort: ${sage.consort}", modifier = Modifier.padding(12.dp), fontWeight = FontWeight.Bold, color = Color(0xFF4A148C), fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun CosmicTimeCard(time: CosmicTime) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, BrahmaColors.CosmicVoid.copy(alpha = 0.2f))) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(time.title, fontWeight = FontWeight.Bold, color = BrahmaColors.CosmicVoid)
                    Text(time.titleHi, fontSize = 14.sp, color = Color.Gray)
                }
                Surface(color = BrahmaColors.CosmicVoid.copy(alpha = 0.1f), shape = RoundedCornerShape(8.dp)) {
                    Text(time.duration, modifier = Modifier.padding(8.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = BrahmaColors.CosmicVoid)
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(time.descEn, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Text(time.descHi, fontSize = 14.sp, color = Color.DarkGray)
        }
    }
}

@Composable
fun ManuCard(manu: ManuModel) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color.LightGray)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("Manu ${manu.id}: ${manu.name}", fontWeight = FontWeight.Bold, color = Color(0xFF006064))
                Surface(color = if (manu.period == "Present") Color(0xFFE8F5E9) else Color(0xFFEEEEEE), shape = RoundedCornerShape(4.dp)) {
                    Text(manu.period, modifier = Modifier.padding(4.dp), fontSize = 12.sp, color = if (manu.period == "Present") Color(0xFF2E7D32) else Color.Black)
                }
            }
            Text(manu.hindiName, fontSize = 14.sp, color = Color.Gray)
            Spacer(Modifier.height(8.dp))
            Text(manu.descEn, fontSize = 14.sp)
            Spacer(Modifier.height(4.dp))
            Text(manu.descHi, fontSize = 14.sp, color = Color.DarkGray)
        }
    }
}

@Composable
fun TempleCard(temple: TempleInfo) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, if (temple.isMajor) BrahmaColors.CreationGold else Color.LightGray)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row {
                Icon(Icons.Default.LocationOn, null, tint = Color(0xFFE91E63))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(temple.nameEn, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(temple.nameHi, fontSize = 14.sp, color = Color.Gray)
                    Text(temple.location, fontSize = 12.sp, color = Color(0xFF1976D2), fontWeight = FontWeight.SemiBold)
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(temple.descEn, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Text(temple.descHi, fontSize = 14.sp, color = Color.DarkGray)
            if (temple.isMajor) {
                Spacer(Modifier.height(8.dp))
                Text("⭐ Major Pilgrimage Site", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = BrahmaColors.DeepAmber, modifier = Modifier.align(Alignment.End))
            }
        }
    }
}

@Composable
fun MythCard(myth: MythModel) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFD1C4E9))) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row {
                Surface(shape = RoundedCornerShape(8.dp), color = Color(0xFFEDE7F6), modifier = Modifier.size(40.dp)) {
                    Box(contentAlignment = Alignment.Center) { Icon(myth.icon, null, tint = Color(0xFF5E35B1)) }
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(myth.titleEn, fontWeight = FontWeight.Bold, color = Color(0xFF4527A0))
                    Text(myth.titleHi, fontSize = 14.sp, color = Color.Gray)
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(myth.storyEn, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Text(myth.storyHi, fontSize = 14.sp, color = Color.DarkGray)
            Spacer(Modifier.height(12.dp))
            Surface(color = Color(0xFFFFF3E0), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(12.dp)) {
                    Icon(Icons.Default.Lightbulb, null, tint = Color(0xFFEF6C00), modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(myth.moral, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                }
            }
        }
    }
}

@Composable
fun GlobalLoreCard(lore: GlobalLoreModel) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFB2DFDB))) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(lore.title, fontWeight = FontWeight.Bold, color = Color(0xFF00695C))
                    Text(lore.country.uppercase(), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF26A69A))
                }
                Icon(lore.icon, null, tint = Color(0xFF00897B))
            }
            Spacer(Modifier.height(12.dp))
            Text(lore.descEn, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Text(lore.descHi, fontSize = 14.sp, color = Color.DarkGray)
        }
    }
}

@Composable
fun SymbolCard(item: Symbolism) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFF3E5F5))) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Surface(shape = RoundedCornerShape(8.dp), color = Color(0xFFF3E5F5), modifier = Modifier.size(40.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(item.icon, null, tint = Color(0xFF8E24AA)) }
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(item.titleEn, fontWeight = FontWeight.Bold, color = Color(0xFF4A148C))
                Text(item.titleHi, fontSize = 14.sp, color = Color.Gray)
                Spacer(Modifier.height(8.dp))
                Text(item.descEn, fontSize = 14.sp)
                Spacer(Modifier.height(4.dp))
                Text(item.descHi, fontSize = 14.sp, color = Color.DarkGray)
            }
        }
    }
}

@Composable
fun FooterNote() {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 48.dp, bottom = 64.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("ॐ ब्रह्मणे नमः", style = MaterialTheme.typography.headlineMedium, color = BrahmaColors.TextSecondary)
        Text("Source: Brahma Purana, Matsya Purana", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
    }
}