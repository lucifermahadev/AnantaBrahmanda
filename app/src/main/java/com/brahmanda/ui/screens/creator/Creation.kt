package com.brahmanda.ui.screens.creator

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ====================================================================
// 1. THEME & COLORS
// ====================================================================

private object CreationTheme {
    val PureWhite = Color(0xFFFFFFFF)
    val OffWhite = Color(0xFFFAFAFA)

    // Divine Colors
    val VishnuBlue = Color(0xFF1565C0)
    val GoldenEgg = Color(0xFFFFB300)
    val LotusPink = Color(0xFFE91E63)
    val LifeGreen = Color(0xFF2E7D32)
    val GalaxyPurple = Color(0xFF4A148C)
    val FireRed = Color(0xFFD32F2F)
    val SpiritCyan = Color(0xFF00BCD4)
    val TimeGrey = Color(0xFF37474F)
    val Saffron = Color(0xFFFF6F00)

    // Typography Colors
    val TextPrimary = Color(0xFF121212)
    val TextSecondary = Color(0xFF424242)
    val TextTertiary = Color(0xFF757575)
    val LineColor = Color(0xFFE0E0E0)
    val ShlokaColor = Color(0xFFBF360C)
}

// ====================================================================
// 2. DATA MODELS
// ====================================================================

enum class CreationPhase {
    PRIMARY,    // Sarga
    SECONDARY,  // Visarga
    MAINTENANCE // Sthiti
}

data class CreationStep(
    val stepNumber: String,
    val phase: CreationPhase,
    val titleEn: String,
    val titleHi: String,
    val shloka: String?,
    val descEn: String,
    val descHi: String,
    val icon: ImageVector,
    val color: Color
)

data class ElementInfo(
    val categoryEn: String, val categoryHi: String,
    val titleEn: String, val titleHi: String,
    val descEn: String, val descHi: String,
    val icon: ImageVector, val color: Color
)

data class MultiverseBrahma(
    val heads: Int,
    val universeSize: String,
    val description: String,
    val color: Color
)

// ====================================================================
// 3. EXTENDED DATA CONTENT
// ====================================================================

private val creationTimeline = listOf(
    // --- PHASE 1: SARGA ---
    CreationStep(
        "01", CreationPhase.PRIMARY,
        "Maha Vishnu & The Glance", "महाविष्णु और ईक्षण (दिव्य दृष्टि)",
        "स ऐक्षत बहु स्यां प्रजायेयेति।",
        "In the boundless spiritual sky (Paravyoma), beyond the limits of material time and space, rests Maha Vishnu in the cosmic Causal Ocean (Karana Samudra). At this stage, material nature (Prakriti) lies completely dormant, unmanifested, and in a state of absolute equilibrium among the three Gunas (Sattva, Rajas, Tamas). Creation is initiated not by physical action, but by His mere divine glance (Ikshana). This transcendental glance impregnates the dormant material energy with the infinite souls (Jivas) waiting for their next cycle of existence and the powerful force of Time (Kala). This disrupts the balance of the Gunas, setting the grand stage for cosmic manifestation. It is the perfect union of the supreme consciousness and inert matter, awakening the universe from its slumber.",
        "भौतिक समय और स्थान की सीमाओं से परे, असीम आध्यात्मिक आकाश (परव्योम) में, महाविष्णु लौकिक कारण सागर (कारण समुद्र) में विश्राम करते हैं। इस अवस्था में, भौतिक प्रकृति (प्रकृति) पूरी तरह से सुप्त, अव्यक्त और तीन गुणों (सत्व, रजस, तमस) के बीच पूर्ण संतुलन की स्थिति में होती है। सृष्टि की शुरुआत किसी भौतिक क्रिया से नहीं, बल्कि उनकी मात्र दिव्य दृष्टि (ईक्षण) से होती है। यह पारलौकिक दृष्टि सुप्त भौतिक ऊर्जा को अपने अस्तित्व के अगले चक्र की प्रतीक्षा कर रहे अनंत जीवों (आत्माओं) और समय (काल) की शक्तिशाली शक्ति से भर देती है। यह गुणों के संतुलन को बाधित करता है, जिससे लौकिक अभिव्यक्ति के लिए भव्य मंच तैयार होता है। यह सर्वोच्च चेतना और जड़ पदार्थ का पूर्ण मिलन है, जो ब्रह्मांड को उसकी नींद से जगाता है।",
        Icons.Default.Visibility, CreationTheme.VishnuBlue
    ),
    CreationStep(
        "02", CreationPhase.PRIMARY,
        "Pradhana to Mahat-Tattva", "प्रधान से महत्तत्त्व का उदय",
        "यदसदासीत् तदसदासीत्।",
        "As the equilibrium of Pradhana (unmanifested matter) is agitated by the glance of the Lord, it transforms into the Mahat-Tattva—the total, undifferentiated sum of all material energy. The Mahat-Tattva can be visualized as a glowing, golden, cosmic cloud that contains the raw potential, intelligence, and blueprints for all future universes. It is the primordial soup from which all distinct elements will eventually crystallize. Within this Mahat-Tattva, the principle of cosmic intelligence (Buddhi) dominates, perfectly reflecting the supreme will of the Creator. It is the highest and purest state of material existence, yet it is still distinct from the pure spiritual realm. From this vast, shimmering expanse, the building blocks of everything we know—stars, planets, bodies, and minds—will systematically emerge.",
        "जैसे ही भगवान की दृष्टि से प्रधान (अव्यक्त पदार्थ) का संतुलन बिगड़ता है, यह महत्तत्त्व में बदल जाता है- जो सभी भौतिक ऊर्जा का कुल, अविभाजित योग है। महत्तत्त्व की कल्पना एक चमकते, सुनहरे, लौकिक बादल के रूप में की जा सकती है जिसमें भविष्य के सभी ब्रह्मांडों की क्षमता, बुद्धि और खाका (ब्लूप्रिंट) होता है। यह वह आदिम सूप है जिससे अंततः सभी विशिष्ट तत्व क्रिस्टलीकृत होंगे। इस महत्तत्त्व के भीतर, लौकिक बुद्धि का सिद्धांत हावी है, जो निर्माता की सर्वोच्च इच्छा को पूरी तरह से दर्शाता है। यह भौतिक अस्तित्व की उच्चतम और शुद्धतम अवस्था है, फिर भी यह शुद्ध आध्यात्मिक क्षेत्र से अलग है। इस विशाल, चमकते हुए विस्तार से, हम जो कुछ भी जानते हैं - तारे, ग्रह, शरीर और मन - उसके निर्माण खंड व्यवस्थित रूप से उभरेंगे।",
        Icons.Default.Cloud, CreationTheme.GalaxyPurple
    ),
    CreationStep(
        "03", CreationPhase.PRIMARY,
        "Ahankara (False Ego)", "अहंकार (मिथ्या अभिमान)",
        "अहंकार इतीयं मे भिन्ना प्रकृतिरष्टधा।",
        "From the pure intelligence of the Mahat-Tattva, the concept of Ahankara (False Ego) evolves. This is a critical philosophical and physical juncture where the universal, unified energy fragments into the illusion of individual identity. Ahankara creates the fundamental feeling of 'I am separate from the Supreme'. It immediately bifurcates into three distinct modes based on the Gunas: Vaikarika (Sattvic, leading to the creation of the mind and ruling deities), Taijasa (Rajasic, leading to the sensory and working organs), and Tamasa (Tamasic, leading to the gross material elements). It is this False Ego that binds the pure soul (Jiva) to the material world, forcing it to identify with the temporary physical body rather than its eternal spiritual essence.",
        "महत्तत्त्व की शुद्ध बुद्धि से, अहंकार (मिथ्या अभिमान) की अवधारणा विकसित होती है। यह एक महत्वपूर्ण दार्शनिक और भौतिक मोड़ है जहां सार्वभौमिक, एकीकृत ऊर्जा व्यक्तिगत पहचान के भ्रम में विखंडित हो जाती है। अहंकार 'मैं परमात्मा से अलग हूँ' की मूल भावना पैदा करता है। यह तुरंत गुणों के आधार पर तीन अलग-अलग तरीकों में विभाजित हो जाता है: वैकारिक (सात्विक, जिससे मन और शासक देवताओं का निर्माण होता है), तैजस (राजसिक, जिससे संवेदी और कार्यशील अंगों का निर्माण होता है), और तामस (तामसिक, जिससे स्थूल भौतिक तत्वों का निर्माण होता है)। यह वही मिथ्या अहंकार है जो शुद्ध आत्मा (जीव) को भौतिक दुनिया से बांधता है, उसे अपने शाश्वत आध्यात्मिक सार के बजाय अस्थायी भौतिक शरीर के साथ पहचान करने के लिए मजबूर करता है।",
        Icons.Default.Face, CreationTheme.TimeGrey
    ),
    CreationStep(
        "04", CreationPhase.PRIMARY,
        "Evolution of Elements", "पंचमहाभूतों का विकास",
        "तस्माद्वा एतस्मादात्मन आकाशः संभूतः।",
        "Under the heavy influence of the Tamasic ego, the subtle sensory perceptions (Tanmatras) and the gross physical elements (Pancha Maha Bhutas) sequentially unfold. First, the subtle element of Sound (Shabda) generates Ether (Space/Akasha). From Ether evolves Touch (Sparsha), which manifests as Air (Vayu). The friction of Air creates Form (Rupa), resulting in Fire (Agni). Fire condenses into Taste (Rasa), manifesting as Water (Jala). Finally, Water solidifies through Odor (Gandha) to form Earth (Prithvi). This highly structured, top-down involution shows that matter does not create consciousness; rather, gross matter is the final, densest precipitation of cosmic sound and thought. These five elements form the fundamental building blocks of all physical forms and planetary systems in the cosmos.",
        "तामसिक अहंकार के भारी प्रभाव के तहत, सूक्ष्म संवेदी धारणाएं (तन्मात्राएं) और स्थूल भौतिक तत्व (पंच महाभूत) क्रमिक रूप से सामने आते हैं। सबसे पहले, ध्वनि (शब्द) का सूक्ष्म तत्व ईथर (आकाश) उत्पन्न करता है। आकाश से स्पर्श विकसित होता है, जो वायु के रूप में प्रकट होता है। वायु का घर्षण रूप बनाता है, जिसके परिणामस्वरूप अग्नि (अग्नि) उत्पन्न होती है। अग्नि स्वाद (रस) में संघनित होती है, जो जल के रूप में प्रकट होती है। अंततः, जल गंध के माध्यम से जम कर पृथ्वी का निर्माण करता है। यह अत्यधिक संरचित क्रम दर्शाता है कि पदार्थ चेतना का निर्माण नहीं करता है; बल्कि, स्थूल पदार्थ लौकिक ध्वनि और विचार का अंतिम, सबसे सघन रूप है। ये पांच तत्व ब्रह्मांड में सभी भौतिक रूपों और ग्रह प्रणालियों के मूलभूत निर्माण खंड बनाते हैं।",
        Icons.Default.Terrain, CreationTheme.LifeGreen
    ),
    CreationStep(
        "05", CreationPhase.PRIMARY,
        "The Golden Eggs", "ब्रह्मांड रूपी स्वर्ण अंड",
        "अण्डं तु हेमवर्णं तदभवत्।",
        "Having generated all the essential raw materials (elements, mind, ego, senses), Maha Vishnu assumes a colossal form in the Causal Ocean. As He breathes out (exhales), an incomprehensible number of golden, spherical universes—known as Brahmandas (Cosmic Eggs)—emerge from His skin pores. They float upon the infinite waters like countless glittering bubbles. Each Brahmanda is a massive, hollow sphere enclosed within seven concentric layers of the elements (earth, water, fire, air, ether, ego, and mahat), with each outer layer being ten times thicker than the previous one. This stunning concept describes a sprawling Multiverse, where our particular universe is merely one of trillions, all expanding and eventually collapsing back into Him with His next inhalation.",
        "सभी आवश्यक कच्चे माल (तत्व, मन, अहंकार, इंद्रियां) उत्पन्न करने के बाद, महाविष्णु कारण सागर में एक विशाल रूप धारण करते हैं। जब वे सांस छोड़ते हैं, तो उनके रोमछिद्रों से स्वर्ण, गोलाकार ब्रह्मांडों की अकल्पनीय संख्या—जिन्हें ब्रह्मांड (लौकिक अंडे) कहा जाता है—निकलती है। वे अनंत जल पर अनगिनत चमकते बुलबुले की तरह तैरते हैं। प्रत्येक ब्रह्मांड एक विशाल, खोखला गोला है जो तत्वों (पृथ्वी, जल, अग्नि, वायु, आकाश, अहंकार और महत) की सात संकेंद्रित परतों के भीतर घिरा हुआ है, जिसमें प्रत्येक बाहरी परत पिछले की तुलना में दस गुना अधिक मोटी है। यह आश्चर्यजनक अवधारणा एक विशाल मल्टीवर्स का वर्णन करती है, जहां हमारा ब्रह्मांड खरबों में से केवल एक है, जो सभी उनके अगले श्वास के साथ विस्तार कर रहे हैं और अंततः वापस उन्हीं में समा जाएंगे।",
        Icons.Default.BlurCircular, CreationTheme.GoldenEgg
    ),

    // --- PHASE 2: STHITI ---
    CreationStep(
        "06", CreationPhase.MAINTENANCE,
        "Garbhodakashayi Vishnu", "गर्भोदकशायी विष्णु का प्रवेश",
        "विष्टभ्याहमिदं कृत्स्नमेकांशेन स्थितो जगत्।",
        "The grand Multiverse has been manifested, but each individual universe remains dark, hollow, and lifeless inside. To initiate localized creation, Maha Vishnu expands Himself into billions of separate forms, entering each individual universe as Garbhodakashayi Vishnu. Finding the lower half of the universal sphere dark and empty, He fills it with the sweat from His own divine body, creating the localized Garbhodaka Ocean. He then lies down upon these waters, resting on the majestic, thousand-headed serpent, Ananta Shesha, who serves as His divine bed. This localized expansion acts as the primary soul and sustainer of our specific universe, providing the necessary energy and foundation for the secondary creation that is about to unfold.",
        "भव्य मल्टीवर्स (बहु-ब्रह्मांड) प्रकट हो गया है, लेकिन प्रत्येक व्यक्तिगत ब्रह्मांड अंदर से अंधेरा, खोखला और निर्जीव रहता है। स्थानीयकृत सृजन शुरू करने के लिए, महाविष्णु स्वयं को अरबों अलग-अलग रूपों में विस्तारित करते हैं, और गर्भोदकशायी विष्णु के रूप में प्रत्येक ब्रह्मांड में प्रवेश करते हैं। ब्रह्मांडीय क्षेत्र के निचले आधे हिस्से को अंधेरा और खाली पाकर, वे इसे अपने दिव्य शरीर के पसीने से भर देते हैं, जिससे स्थानीय गर्भोदक सागर बनता है। फिर वे इस जल पर लेट जाते हैं, राजसी, हजार-सिर वाले सर्प, अनंत शेष पर विश्राम करते हैं, जो उनके दिव्य बिस्तर के रूप में कार्य करता है। यह स्थानीयकृत विस्तार हमारे विशिष्ट ब्रह्मांड की प्राथमिक आत्मा और पालनकर्ता के रूप में कार्य करता है, जो द्वितीयक सृजन के लिए आवश्यक ऊर्जा प्रदान करता है।",
        Icons.Default.Water, CreationTheme.VishnuBlue
    ),
    CreationStep(
        "07", CreationPhase.MAINTENANCE,
        "The Universal Lotus", "नाभि-कमल का उद्भव",
        "पद्मनाभं सुरेशं।",
        "As Garbhodakashayi Vishnu rests in deep cosmic meditation upon the waters, a singular, magnificent golden lotus stem sprouts from His navel (Padmanabha). This stem grows infinitely upwards, piercing the dark emptiness of the universe. It acts as the central axis or pipeline through which all material energy and life-force flow. At the very top of this stem blooms a breathtaking, golden lotus flower that radiates a brilliant light, illuminating the entire universe like a million simultaneous suns. This lotus is the highest planetary system (Satyaloka) and serves as the literal and figurative birthplace of the universe's first engineer, Lord Brahma. It symbolizes absolute purity emerging from the unmanifested depths.",
        "जैसे ही गर्भोदकशायी विष्णु जल पर गहरे लौकिक ध्यान में विश्राम करते हैं, उनकी नाभि (पद्मनाभ) से एक विलक्षण, शानदार स्वर्ण कमल का तना अंकुरित होता है। यह तना अनंत रूप से ऊपर की ओर बढ़ता है, ब्रह्मांड के अंधेरे खालीपन को छेदता है। यह केंद्रीय धुरी या पाइपलाइन के रूप में कार्य करता है जिसके माध्यम से सभी भौतिक ऊर्जा और जीवन-शक्ति प्रवाहित होती है। इस तने के सबसे ऊपर एक लुभावनी, सुनहरी कमल का फूल खिलता है जो एक शानदार रोशनी बिखेरता है, जो पूरे ब्रह्मांड को एक लाख एक साथ सूर्यों की तरह रोशन करता है। यह कमल उच्चतम ग्रह प्रणाली (सत्यलोक) है और ब्रह्मांड के पहले इंजीनियर, भगवान ब्रह्मा के शाब्दिक और आलंकारिक जन्मस्थान के रूप में कार्य करता है। यह अव्यक्त गहराई से उभरने वाली पूर्ण शुद्धता का प्रतीक है।",
        Icons.Default.Spa, CreationTheme.LotusPink
    ),

    // --- PHASE 3: VISARGA ---
    CreationStep(
        "08", CreationPhase.SECONDARY,
        "Birth of Brahma", "चतुर्मुख ब्रह्मा का जन्म",
        "ब्रह्मा देवानां प्रथमः संबभूव।",
        "Seated amidst the petals of the radiant universal lotus, Lord Brahma appears. He is the first created being (the Adi-Purusha) and the supreme engineer of this specific universe. Initially, he looks around in all four directions, sprouting four heads, but sees nothing but the endless, dark Garbhodaka Ocean below and the vast emptiness above. He has no parents in the traditional sense; hence he is called 'Swayambhu' (the self-born). Consumed by confusion regarding his identity, purpose, and the origin of the lotus, Brahma decides to climb down the stem to find its root. After searching for millennia without success, he realizes that the absolute truth cannot be found through mere physical exploration.",
        "दीप्तिमान सार्वभौमिक कमल की पंखुड़ियों के बीच बैठे, भगवान ब्रह्मा प्रकट होते हैं। वे पहले निर्मित प्राणी (आदि-पुरुष) और इस विशिष्ट ब्रह्मांड के सर्वोच्च इंजीनियर हैं। प्रारंभ में, वे चारों दिशाओं में देखते हैं, जिससे उनके चार सिर निकलते हैं, लेकिन उन्हें नीचे अंतहीन, अंधेरे गर्भोदक सागर और ऊपर विशाल खालीपन के अलावा कुछ नहीं दिखाई देता। पारंपरिक अर्थों में उनके कोई माता-पिता नहीं हैं; इसलिए उन्हें 'स्वयंभू' (स्वयं जन्म लेने वाला) कहा जाता है। अपनी पहचान, उद्देश्य और कमल की उत्पत्ति के बारे में भ्रमित होकर, ब्रह्मा इसकी जड़ खोजने के लिए तने से नीचे उतरने का फैसला करते हैं। सहस्राब्दियों तक बिना किसी सफलता के खोज करने के बाद, उन्हें एहसास होता है कि परम सत्य को केवल भौतिक अन्वेषण के माध्यम से नहीं पाया जा सकता है।",
        Icons.Default.Person, CreationTheme.GoldenEgg
    ),
    CreationStep(
        "09", CreationPhase.SECONDARY,
        "Tapa (The Penance)", "तपस्या और दिव्य ज्ञान",
        "तेने ब्रह्म हृदा य आदिकवये।",
        "Defeated in his physical search, Brahma returns to his seat on the lotus and turns his vision inward. Suddenly, he hears two specific syllables vibrating through the cosmic waters: 'Ta' and 'Pa' (Tapa, meaning austerity or penance). Understanding this as a divine command, Brahma enters a state of profound meditation for 1,000 celestial years, completely controlling his mind and senses. Immensely pleased by this unparalleled dedication, Lord Vishnu reveals His supreme spiritual abode (Vaikuntha) to Brahma and plays His divine flute. The sound of this flute enters Brahma's heart, awakening the complete knowledge of the Vedas—the ultimate architectural blueprints required to build and organize the myriad forms of the universe.",
        "अपनी भौतिक खोज में पराजित होकर, ब्रह्मा कमल पर अपनी सीट पर लौट आते हैं और अपनी दृष्टि को भीतर की ओर मोड़ते हैं। अचानक, वे लौकिक जल के माध्यम से कंपन करते हुए दो विशिष्ट शब्दांश सुनते हैं: 'त' और 'प' (तप, जिसका अर्थ तपस्या है)। इसे एक ईश्वरीय आज्ञा समझकर, ब्रह्मा 1,000 दिव्य वर्षों तक गहन ध्यान की स्थिति में प्रवेश करते हैं, अपने मन और इंद्रियों को पूरी तरह से नियंत्रित करते हैं। इस अद्वितीय समर्पण से अत्यधिक प्रसन्न होकर, भगवान विष्णु ब्रह्मा को अपना सर्वोच्च आध्यात्मिक निवास (वैकुंठ) प्रकट करते हैं और अपनी दिव्य बांसुरी बजाते हैं। इस बांसुरी की ध्वनि ब्रह्मा के हृदय में प्रवेश करती है, जिससे वेदों का संपूर्ण ज्ञान जागृत होता है—ब्रह्मांड के असंख्य रूपों को बनाने और व्यवस्थित करने के लिए आवश्यक अंतिम वास्तुशिल्प खाका (ब्लूप्रिंट)।",
        Icons.Default.SelfImprovement, CreationTheme.Saffron
    ),
    CreationStep(
        "10", CreationPhase.SECONDARY,
        "The 14 Planetary Systems", "१४ लोकों की रचना",
        "लोकस्तु चतुर्दश।",
        "Armed with Vedic wisdom and divine authorization, Lord Brahma begins the 'Visarga' (secondary creation). Using the colossal lotus stem as the central structural axis, he divides the universe into 14 distinct planetary systems (Lokas) to house various grades of consciousness. There are 7 upper heavenly realms (Bhur, Bhuvar, Svar, Mahar, Janas, Tapas, and Satya) intended for humans, sages, and Devas, representing increasing levels of spiritual purity. Below the earthly plane, he creates the 7 lower subterranean realms (Atala, Vitala, Sutala, Talatala, Mahatala, Rasatala, and Patala), meant for Asuras, Nagas, and materialists. He also defines the horrific hellish planets (Narakas) near the bottom for the purification of extremely sinful souls.",
        "वैदिक ज्ञान और ईश्वरीय अधिकार से लैस होकर, भगवान ब्रह्मा 'विसर्ग' (द्वितीयक सृजन) शुरू करते हैं। विशाल कमल के तने को केंद्रीय संरचनात्मक धुरी के रूप में उपयोग करते हुए, वे चेतना के विभिन्न ग्रेडों को रखने के लिए ब्रह्मांड को 14 अलग-अलग ग्रह प्रणालियों (लोकों) में विभाजित करते हैं। मनुष्यों, ऋषियों और देवताओं के लिए 7 उच्च स्वर्गीय क्षेत्र (भूर्, भुवर्, स्वर्, महर्, जनस्, तपस्, और सत्य) हैं, जो आध्यात्मिक शुद्धता के बढ़ते स्तरों का प्रतिनिधित्व करते हैं। पृथ्वी के तल के नीचे, वह 7 निचले पाताल लोक (अतल, वितल, सुतल, तलातल, महातल, रसातल और पाताल) बनाते हैं, जो असुरों, नागों और भौतिकवादियों के लिए हैं। वह अत्यंत पापी आत्माओं के शुद्धिकरण के लिए सबसे नीचे भयानक नरक ग्रहों (नरकों) को भी परिभाषित करते हैं।",
        Icons.Default.Layers, CreationTheme.GalaxyPurple
    ),
    CreationStep(
        "11", CreationPhase.SECONDARY,
        "Creation of Time (Kala)", "समय (काल) चक्र",
        "कालोऽस्मि लोकक्षयकृत्प्रवृद्धो।",
        "With the spatial dimensions established, Brahma recognizes the need to animate the static universe. He manifests the Sun God (Surya) and positions the luminous celestial bodies in their precise orbits. This initiates the rotation of the Kala Chakra (Wheel of Time). The movements of these cosmic bodies give birth to seconds, minutes, days, nights, fortnights, months, and years. Brahma further structures time into colossal epochs known as Yugas (Satya, Treta, Dvapara, and Kali), Manvantaras, and Kalpas. Time is the invisible, inescapable force of the Supreme Lord that continuously pushes all material creation forward, driving evolution, decay, and the eventual dissolution of everything that has been formed.",
        "स्थानिक आयाम स्थापित होने के साथ, ब्रह्मा स्थैतिक ब्रह्मांड को चेतन करने की आवश्यकता को पहचानते हैं। वे सूर्य देव (सूर्य) को प्रकट करते हैं और चमकदार खगोलीय पिंडों को उनकी सटीक कक्षाओं में स्थापित करते हैं। यह काल चक्र (समय का पहिया) के घूमने की शुरुआत करता है। इन लौकिक पिंडों की गति सेकंड, मिनट, दिन, रात, पखवाड़े, महीने और वर्ष को जन्म देती है। ब्रह्मा समय को युगों (सत्य, त्रेता, द्वापर और कलि), मन्वंतरों और कल्पों के रूप में जाने जाने वाले विशाल युगों में आगे संचरित करते हैं। समय सर्वोच्च भगवान की अदृश्य, अपरिहार्य शक्ति है जो लगातार सभी भौतिक सृजन को आगे बढ़ाती है, विकास, क्षय और अंततः जो कुछ भी बना है उसके विघटन को प्रेरित करती है।",
        Icons.Default.Schedule, CreationTheme.TimeGrey
    ),
    CreationStep(
        "12", CreationPhase.SECONDARY,
        "The Progenitors (Prajapatis)", "प्रजापतियों का सृजन",
        "मरीचिरात्रिरंगिरसौ पुलस्त्यः पुलहः क्रतुः।",
        "To populate the newly minted planetary systems, Lord Brahma meditates and produces highly powerful, intelligent beings directly from his mind and body. These are the Manas-Putras (Mind-born sons) and Prajapatis (Progenitors). He creates the Four Kumaras (who refuse to procreate and remain eternal celibate children), the great sage Narada, Lord Shiva (Rudra, born from Brahma's anger), and the ten grand Prajapatis (including Marichi, Atri, Pulastya, and Daksha). He also creates the first human couple, Svayambhuva Manu and Shatarupa. These extremely advanced beings are tasked with expanding the population, establishing the complex lineages of Devas, Asuras, Nagas, Gandharvas, and guiding the spiritual and societal laws of early civilization.",
        "नव निर्मित ग्रह प्रणालियों को आबाद करने के लिए, भगवान ब्रह्मा ध्यान करते हैं और सीधे अपने मन और शरीर से अत्यधिक शक्तिशाली, बुद्धिमान प्राणियों का निर्माण करते हैं। ये मानस-पुत्र और प्रजापति (पूर्वज) हैं। वे चार कुमारों (जो बच्चे पैदा करने से इनकार करते हैं और शाश्वत ब्रह्मचारी बच्चे बने रहते हैं), महान ऋषि नारद, भगवान शिव (रुद्र, जो ब्रह्मा के क्रोध से पैदा हुए हैं), और दस महान प्रजापतियों (जिनमें मरीचि, अत्रि, पुलस्त्य और दक्ष शामिल हैं) का निर्माण करते हैं। वह पहले मानव जोड़े, स्वायम्भुव मनु और शतरूपा को भी बनाते हैं। इन अत्यंत उन्नत प्राणियों को जनसंख्या का विस्तार करने, देवताओं, असुरों, नागों, गंधर्वों के जटिल वंशों को स्थापित करने और सभ्यता के कानूनों का मार्गदर्शन करने का काम सौंपा गया है।",
        Icons.Default.Groups, CreationTheme.LifeGreen
    ),
    CreationStep(
        "13", CreationPhase.SECONDARY,
        "8.4 Million Species", "८४ लाख योनियाँ",
        "जरायुजाण्डजाः स्वेदजाश्चोद्भिज्जाः।",
        "With the progenitors in place, Brahma systematically designs the biological vessels required for all the countless Jivas (souls) awaiting birth. Depending heavily on the desires and past karmas generated in previous cosmic cycles, he structures exactly 8,400,000 distinct species (Yonis). This precise biological catalog includes 900,000 aquatics, 2,000,000 plants and trees, 1,100,000 insects and reptiles, 1,000,000 birds, 3,000,000 beasts, and 400,000 human-like species. This ensures that every individual soul gets the exact physical form and environmental conditions necessary to experience the specific material world they desire, or to suffer the precise reactions of their past deeds, allowing for ultimate evolutionary progression toward Moksha.",
        "पूर्वजों के स्थान पर होने के साथ, ब्रह्मा व्यवस्थित रूप से जन्म की प्रतीक्षा कर रहे सभी अनगिनत जीवों (आत्माओं) के लिए आवश्यक जैविक शरीरों को डिजाइन करते हैं। पिछले लौकिक चक्रों में उत्पन्न इच्छाओं और पिछले कर्मों पर बहुत अधिक निर्भर करते हुए, वह ठीक 84,00,000 अलग-अलग प्रजातियों (योनियों) की संरचना करते हैं। इस सटीक जैविक सूची में 900,000 जलचर, 2,000,000 पौधे और पेड़, 1,100,000 कीड़े और सरीसृप, 1,000,000 पक्षी, 3,000,000 जानवर और 400,000 मानव जैसी प्रजातियां शामिल हैं। यह सुनिश्चित करता है कि प्रत्येक व्यक्तिगत आत्मा को अपनी इच्छा के अनुसार भौतिक दुनिया का अनुभव करने के लिए या अपने पिछले कर्मों की प्रतिक्रियाओं को भुगतने के लिए सटीक भौतिक रूप मिले, जिससे मोक्ष की ओर प्रगति हो सके।",
        Icons.Default.Pets, CreationTheme.LifeGreen
    ),

    // --- PHASE 4 ---
    CreationStep(
        "14", CreationPhase.MAINTENANCE,
        "Kshirodakashayi Vishnu", "परमात्मा (क्षीरोदकशायी विष्णु)",
        "ईश्वरः सर्वभूतानां हृद्देशेऽर्जुन तिष्ठति।",
        "Creation is now technically complete, with planets, time, and diverse bodies in motion. However, to sustain and witness this grand mechanism, the Supreme Lord executes His third and final expansion. He enters the universe once more, this time expanding into infinite, microscopic portions as Kshirodakashayi Vishnu. He enters into the heart of every single living entity, sitting alongside the individual soul (Jiva) as the Paramatma (Supersoul). He also enters into every single atom of the universe, ensuring the constant stability of matter and gravity. As the Supersoul, He acts as the ultimate witness, the impartial permitter of actions, and the supreme guide for souls seeking liberation from the grand cosmic maze.",
        "सृजन अब तकनीकी रूप से पूरा हो गया है, जिसमें ग्रह, समय और विविध शरीर गति में हैं। हालाँकि, इस भव्य तंत्र को बनाए रखने और देखने के लिए, सर्वोच्च भगवान अपना तीसरा और अंतिम विस्तार करते हैं। वे एक बार फिर ब्रह्मांड में प्रवेश करते हैं, इस बार क्षीरोदकशायी विष्णु के रूप में अनंत, सूक्ष्म भागों में विस्तार करते हैं। वे प्रत्येक जीवित इकाई के हृदय में प्रवेश करते हैं, व्यक्तिगत आत्मा (जीव) के साथ परमात्मा (सुपरसोल) के रूप में बैठते हैं। वे ब्रह्मांड के प्रत्येक परमाणु में भी प्रवेश करते हैं, पदार्थ और गुरुत्वाकर्षण की निरंतर स्थिरता सुनिश्चित करते हैं। परमात्मा के रूप में, वे अंतिम गवाह, कार्यों के निष्पक्ष अनुमतिकर्ता और मोक्ष चाहने वाली आत्माओं के लिए सर्वोच्च मार्गदर्शक के रूप में कार्य करते हैं।",
        Icons.Default.Favorite, CreationTheme.SpiritCyan
    )
)

private val divineElementsList = listOf(
    ElementInfo(
        "Mundane Matter", "भौतिक तत्व (प्रकृति)",
        "The Physical Elements (Pancha Bhutas & Modern Science)", "पंचमहाभूत और आधुनिक विज्ञान",
        "The entire observable universe, including humans, stars, and the 118 elements of the modern periodic table (Carbon, Iron, Gold, Titanium, etc.), are formed from 'Prakriti' (material nature). Specifically, they are the evolutionary products of 'Tamasic Ahankara' (the mode of ignorance and false ego). These elements are subject to the laws of physics: gravity, thermodynamics, decay, and entropy. Because they are created, they must eventually be destroyed during Pralaya. Physical matter is unconscious; it has no self-awareness and acts blindly according to natural laws. It is a temporary playground for the soul (Jiva).",
        "संपूर्ण दृश्यमान ब्रह्मांड, जिसमें मनुष्य, तारे और आधुनिक आवर्त सारणी के 118 तत्व (कार्बन, लोहा, सोना आदि) शामिल हैं, 'प्रकृति' (भौतिक प्रकृति) से बने हैं। विशेष रूप से, वे 'तामसिक अहंकार' के विकासवादी उत्पाद हैं। ये तत्व भौतिकी के नियमों: गुरुत्वाकर्षण, ऊष्मप्रवैगिकी और क्षय के अधीन हैं। चूँकि वे निर्मित हुए हैं, इसलिए उन्हें अंततः प्रलय के दौरान नष्ट होना ही चाहिए। भौतिक पदार्थ अचेतन है; इसमें आत्म-जागरूकता नहीं होती है और यह प्राकृतिक नियमों के अनुसार काम करता है। यह आत्मा (जीव) के लिए एक अस्थायी खेल का मैदान है।",
        Icons.Default.Science, CreationTheme.TimeGrey
    ),
    ElementInfo(
        "Transcendental Matter", "दिव्य तत्व (अप्राकृत / शुद्ध सत्व)",
        "The Spiritual Matter of the Tridev", "त्रिदेवों की अप्राकृत ऊर्जा",
        "A profound cosmological question is: If the physical universe is made of dying matter, what are the bodies, clothes, and weapons of the Tridev (Brahma, Vishnu, Shiva) and Tridevi made of? The scriptures explain they are entirely constructed of 'Aprakrita Tattva' (Transcendental Matter) or 'Suddha Sattva' (Pure Goodness). This divine substance is fundamentally different from the elements in our universe. It is entirely unmixed with Tamas (ignorance) or Rajas (passion). Aprakrita matter is fully conscious (Chit), eternal (Sat), and blissful (Ananda). It defies all physical laws: it has no mass, casts no shadow, does not decay, and responds instantly to the supreme will. This is why only divine beings can wield true Astras.",
        "एक गहन ब्रह्माण्डीय प्रश्न यह है: यदि भौतिक ब्रह्मांड मरने वाले पदार्थ से बना है, तो त्रिदेव (ब्रह्मा, विष्णु, शिव) और त्रिदेवी के शरीर, वस्त्र और हथियार किस चीज से बने हैं? शास्त्रों में बताया गया है कि वे पूरी तरह से 'अप्राकृत तत्त्व' या 'शुद्ध सत्व' से निर्मित हैं। यह दिव्य पदार्थ हमारे ब्रह्मांड के तत्वों से मौलिक रूप से अलग है। यह पूरी तरह से चेतन (चित्), शाश्वत (सत्) और आनंदमय (आनंद) है। यह सभी भौतिक नियमों को धता बताता है: इसका कोई द्रव्यमान नहीं है, कोई क्षय नहीं होता है, और यह सर्वोच्च इच्छा पर तुरंत प्रतिक्रिया करता है। यही कारण है कि केवल दिव्य प्राणी ही असली अस्त्र धारण कर सकते हैं।",
        Icons.Default.AutoAwesome, CreationTheme.VishnuBlue
    ),
    ElementInfo(
        "The Cosmic Forge", "लौकिक भट्ठी (विश्वकर्मा का कार्य)",
        "Forging Weapons from the Sun's Tejas", "सूर्य के तेज से हथियारों का निर्माण",
        "According to the Markandeya and Vishnu Puranas, Sanjana, the wife of Surya (the Sun God), could not bear the blinding, scorching intensity of her husband's radiance. She approached her father, Vishwakarma (the supreme celestial architect of the gods). To help his daughter, Vishwakarma placed Surya upon his divine lathe and shaved off exactly one-eighth (1/8th) of the Sun's cosmic brilliance (Tejas). The dazzling, super-heated stellar dust that fell to the earth was not ordinary fire; it was pure, concentrated solar and spiritual energy. From this incredibly potent, Aprakrita cosmic fire, Vishwakarma forged the supreme weapons of the Hindu pantheon.",
        "मार्कंडेय और विष्णु पुराणों के अनुसार, सूर्य देव की पत्नी संजना अपने पति के तेज की चिलचिलाती तीव्रता को सहन नहीं कर सकीं। वह अपने पिता विश्वकर्मा (देवताओं के सर्वोच्च वास्तुकार) के पास पहुंचीं। अपनी बेटी की मदद करने के लिए, विश्वकर्मा ने सूर्य को अपने दिव्य खराद (Lathe) पर रखा और सूर्य के लौकिक तेज का ठीक आठवां (1/8) हिस्सा छील दिया। पृथ्वी पर गिरने वाली वह चमकदार, अति-गर्म तारकीय धूल साधारण आग नहीं थी; यह शुद्ध, केंद्रित सौर और आध्यात्मिक ऊर्जा थी। इसी अकल्पनीय शक्तिशाली, अप्राकृत लौकिक अग्नि से, विश्वकर्मा ने सर्वोच्च हथियारों का निर्माण किया।",
        Icons.Default.LocalFireDepartment, CreationTheme.Saffron
    ),
    ElementInfo(
        "The Supreme Destroyer", "महाकाल का अस्त्र",
        "Lord Shiva's Trishul (Trident)", "भगवान शिव का त्रिशूल",
        "From the sheared Tejas of the Sun, Vishwakarma forged Lord Shiva’s Trishul. Because it is made of pure solar-spiritual energy, it is indestructible and can pierce any physical or magical barrier in the Multiverse. The three prongs of the Trishul are highly symbolic: they represent the complete mastery over the three Gunas (Sattva, Rajas, Tamas), the three times (Past, Present, Future), and the three fundamental powers of the cosmos (Iccha/Will, Kriya/Action, and Jnana/Knowledge). When Shiva unleashes the Trishul, it does not just physically destroy an enemy; it completely annihilates their existence across all dimensions of time and space, returning them to the void.",
        "सूर्य के उसी तेज से, विश्वकर्मा ने भगवान शिव के त्रिशूल का निर्माण किया। चूँकि यह शुद्ध सौर-आध्यात्मिक ऊर्जा से बना है, इसलिए यह अविनाशी है और मल्टीवर्स में किसी भी भौतिक या जादुई बाधा को भेद सकता है। त्रिशूल के तीन शूल अत्यधिक प्रतीकात्मक हैं: वे तीन गुणों (सत्व, रजस, तमस), तीन कालों (अतीत, वर्तमान, भविष्य), और तीन शक्तियों (इच्छा, क्रिया, ज्ञान) पर पूर्ण नियंत्रण का प्रतिनिधित्व करते हैं। जब शिव त्रिशूल छोड़ते हैं, तो यह केवल दुश्मन को भौतिक रूप से नष्ट नहीं करता है; यह समय और स्थान के सभी आयामों में उनके अस्तित्व को पूरी तरह से मिटा देता है।",
        Icons.Default.ElectricBolt, CreationTheme.FireRed
    ),
    ElementInfo(
        "The Wheel of Time", "काल का पहिया",
        "Lord Vishnu's Sudarshana Chakra", "भगवान विष्णु का सुदर्शन चक्र",
        "Using the same pure solar essence, Vishwakarma crafted the Sudarshana Chakra ('Auspicious Vision') for Lord Vishnu. It is arguably the most powerful weapon in Vedic cosmology. The Chakra is not a dead, metallic object; it is a living, conscious entity (Chakra-Purusha). It possesses 108 serrated edges and operates completely outside the laws of physics. It travels at the exact speed of thought (Mano-Javam) guided solely by Vishnu's will. It creates zero friction, generates zero heat in transit, and possesses zero mass, allowing it to sever the heads of Asuras instantaneously and return to Vishnu's finger. It is the ultimate weapon for the preservation of Dharma.",
        "उसी शुद्ध सौर सार का उपयोग करते हुए, विश्वकर्मा ने भगवान विष्णु के लिए सुदर्शन चक्र ('शुभ दृष्टि') तैयार किया। यह निस्संदेह वैदिक ब्रह्मांड विज्ञान में सबसे शक्तिशाली हथियार है। चक्र कोई मृत, धातु की वस्तु नहीं है; यह एक जीवित, चेतन इकाई (चक्र-पुरुष) है। इसमें 108 दाँतेदार किनारे हैं और यह भौतिकी के नियमों के पूरी तरह से बाहर काम करता है। यह पूरी तरह से विष्णु की इच्छा द्वारा निर्देशित विचार की सटीक गति (मनो-जवं) से यात्रा करता है। यह कोई घर्षण पैदा नहीं करता है, और इसका द्रव्यमान शून्य है, जिससे यह असुरों के सिर को तुरंत काटकर विष्णु की उंगली पर वापस आ जाता है। यह धर्म के संरक्षण का अंतिम अस्त्र है।",
        Icons.Default.Cyclone, CreationTheme.GoldenEgg
    ),
    ElementInfo(
        "The Commander's Spear", "सेनापति का अस्त्र",
        "Lord Kartikeya's Vel", "भगवान कार्तिकेय का वेल (भाला)",
        "The final major weapon forged from the Sun's extracted brilliance was the 'Vel' (a divine spear), which was presented to Lord Kartikeya (Murugan), the fierce Commander-in-Chief of the Deva army. The Vel represents the absolute sharpness of divine intellect and the focused power needed to eradicate ignorance (symbolized by the Asuras Tarakasura and Surapadman). Because it shares the exact same spiritual origin as the Trishul and Chakra, it is completely unbreakable by any earthly weapon. These divine weapons prove that the Tridev and their arsenal are entirely distinct from the perishable, atomic elements that make up human bodies and the visible universe.",
        "सूर्य के निकाले गए तेज से बना अंतिम प्रमुख हथियार 'वेल' (एक दिव्य भाला) था, जिसे देव सेना के भयंकर कमांडर-इन-चीफ भगवान कार्तिकेय को भेंट किया गया था। वेल दिव्य बुद्धि के पूर्ण तीखेपन और अज्ञानता को मिटाने के लिए आवश्यक केंद्रित शक्ति का प्रतिनिधित्व करता है। चूँकि यह त्रिशूल और चक्र के समान ही आध्यात्मिक उत्पत्ति साझा करता है, इसलिए यह किसी भी सांसारिक हथियार द्वारा पूरी तरह से अटूट है। ये दिव्य हथियार साबित करते हैं कि त्रिदेव और उनके शस्त्रागार पूरी तरह से नाशवान, परमाणु तत्वों से अलग हैं जो मानव शरीर और दृश्य ब्रह्मांड बनाते हैं।",
        Icons.Default.ArrowUpward, CreationTheme.LifeGreen
    )
)

private val multiverseBrahmas = listOf(
    MultiverseBrahma(4, "Small Universe (Ours)", "Our universe is the smallest (4 billion miles). Our Brahma has 4 heads.", CreationTheme.GoldenEgg),
    MultiverseBrahma(100, "Medium Universe", "A universe 100x larger requires a Brahma with 100 heads.", CreationTheme.SpiritCyan),
    MultiverseBrahma(1000, "Large Universe", "Massive universes require immense computing power. This Brahma has 1000 heads.", CreationTheme.VishnuBlue),
    MultiverseBrahma(100000, "Gigantic Universe", "Some Brahmas have millions of heads, their helmets glittering like mountains.", CreationTheme.GalaxyPurple)
)

// ====================================================================
// 4. MAIN SCREEN COMPOSABLE
// ====================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreationScreen(onBackPress: () -> Unit = {}) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val titles = listOf("Chronology (Srishti)", "Multiverse", "Sacred Elements")

    Scaffold(
        containerColor = CreationTheme.OffWhite,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Cosmic Genesis",
                        color = CreationTheme.TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackPress) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = CreationTheme.TextPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CreationTheme.PureWhite)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // --- TABS ---
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = CreationTheme.PureWhite,
                contentColor = CreationTheme.VishnuBlue,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = CreationTheme.VishnuBlue
                    )
                }
            ) {
                titles.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                title,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                                color = if (selectedTab == index) CreationTheme.VishnuBlue else CreationTheme.TextTertiary,
                                fontSize = 13.sp
                            )
                        }
                    )
                }
            }

            // --- CONTENT AREA ---
            when (selectedTab) {
                0 -> ChronologyTab()
                1 -> MultiverseTab()
                2 -> DivineElementsTab()
            }
        }
    }
}

// ====================================================================
// 5. TAB 1: CHRONOLOGY (TIMELINE)
// ====================================================================

@Composable
fun ChronologyTab() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 80.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "The Vedic Timeline",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = CreationTheme.TextPrimary
                )
                Text(
                    text = "From the pores of Maha Vishnu to the atoms of your body.",
                    fontSize = 16.sp,
                    color = CreationTheme.TextTertiary,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }

        itemsIndexed(creationTimeline) { index, step ->
            TimelineNodeExpanded(step, index, creationTimeline.size)
        }

        item {
            Text(
                text = "— Om Tat Sat —",
                modifier = Modifier.fillMaxWidth().padding(40.dp),
                textAlign = TextAlign.Center,
                color = CreationTheme.TextTertiary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TimelineNodeExpanded(step: CreationStep, index: Int, totalCount: Int) {
    var expanded by remember { mutableStateOf(false) }

    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        Box(
            modifier = Modifier.width(70.dp).fillMaxHeight(),
            contentAlignment = Alignment.TopCenter
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val centerX = size.width / 2
                val startY = if (index == 0) 30.dp.toPx() else 0f
                val endY = if (index == totalCount - 1) 30.dp.toPx() else size.height
                drawLine(
                    color = CreationTheme.LineColor,
                    start = Offset(centerX, startY),
                    end = Offset(centerX, endY),
                    strokeWidth = 2.dp.toPx()
                )
            }
            Box(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(CreationTheme.OffWhite)
                    .border(2.dp, step.color, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(step.icon, null, tint = step.color, modifier = Modifier.size(20.dp))
            }
        }

        Card(
            modifier = Modifier
                .weight(1f)
                .padding(end = 16.dp, bottom = 16.dp, top = 8.dp)
                .clickable { expanded = !expanded }
                .animateContentSize(),
            colors = CardDefaults.cardColors(containerColor = CreationTheme.PureWhite),
            elevation = CardDefaults.cardElevation(2.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = step.phase.name,
                    style = MaterialTheme.typography.labelSmall,
                    color = step.color,
                    letterSpacing = 1.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = step.titleHi,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = CreationTheme.TextPrimary,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = step.titleEn,
                    fontSize = 14.sp,
                    color = CreationTheme.TextTertiary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                if (step.shloka != null) {
                    Text(
                        text = step.shloka,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = CreationTheme.ShlokaColor,
                        fontStyle = FontStyle.Italic,
                        modifier = Modifier
                            .background(CreationTheme.ShlokaColor.copy(alpha = 0.05f), RoundedCornerShape(4.dp))
                            .padding(8.dp)
                            .fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Text(
                    text = step.descHi,
                    fontSize = 15.sp,
                    color = CreationTheme.TextSecondary,
                    lineHeight = 22.sp
                )

                if (expanded) {
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(thickness = 0.5.dp, color = CreationTheme.LineColor)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = step.descEn,
                        fontSize = 14.sp,
                        color = CreationTheme.TextTertiary,
                        lineHeight = 20.sp
                    )
                } else {
                    Text(
                        text = "Tap to read more...",
                        fontSize = 12.sp,
                        color = CreationTheme.VishnuBlue,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}

// ====================================================================
// 6. TAB 2: MULTIVERSE
// ====================================================================

@Composable
fun MultiverseTab() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item { MultiverseHeader() }

        item {
            Text(
                "The Story of Many Brahmas",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 16.dp)
            )
            Text(
                "Once, our 4-headed Brahma went to meet Lord Krishna in Dwaraka. The doorman asked, 'Which Brahma?'. Our Brahma was shocked, 'Is there another?'. Upon entering, he saw a hall filled with Brahmas having 10, 100, and millions of heads!",
                style = MaterialTheme.typography.bodyMedium,
                color = CreationTheme.TextSecondary
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        items(multiverseBrahmas) { brahma ->
            MultiverseCard(brahma)
        }
    }
}

@Composable
fun MultiverseHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.radialGradient(listOf(Color(0xFF1A237E), Color.Black))),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            repeat(20) {
                val x = (Math.random() * width).toFloat()
                val y = (Math.random() * height).toFloat()
                val r = (Math.random() * 30 + 5).toFloat()
                drawCircle(
                    color = Color.White.copy(alpha = 0.3f),
                    radius = r,
                    center = Offset(x, y),
                    style = Stroke(width = 2f)
                )
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "The Multiverse",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
            Text(
                "Ananta Koti Brahmanda",
                color = Color(0xFFFFB300),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun MultiverseCard(brahma: MultiverseBrahma) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = CreationTheme.PureWhite),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(CreationTheme.OffWhite, CircleShape)
                    .border(2.dp, brahma.color.copy(0.3f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.Face, null, tint = brahma.color, modifier = Modifier.size(32.dp))
                    Text(
                        "${brahma.heads}",
                        fontWeight = FontWeight.Bold,
                        color = brahma.color,
                        fontSize = 14.sp
                    )
                    Text("Heads", fontSize = 10.sp, color = CreationTheme.TextTertiary)
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    brahma.universeSize,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = CreationTheme.TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    brahma.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = CreationTheme.TextSecondary
                )
            }
        }
    }
}

// ====================================================================
// 7. TAB 3: DIVINE ELEMENTS & WEAPONS
// ====================================================================

@Composable
fun DivineElementsTab() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(bottom = 8.dp, top = 8.dp)) {
                Text(
                    text = "Cosmic & Divine Matter",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = CreationTheme.TextPrimary
                )
                Text(
                    text = "Why the weapons of the Tridev are beyond physical science.",
                    fontSize = 14.sp,
                    color = CreationTheme.TextTertiary,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }

        items(divineElementsList) { info ->
            DivineElementCard(info)
        }

        item { Spacer(modifier = Modifier.height(40.dp)) }
    }
}

@Composable
fun DivineElementCard(info: ElementInfo) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = CreationTheme.PureWhite),
        border = BorderStroke(1.dp, CreationTheme.LineColor),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = info.color.copy(alpha = 0.1f),
                    modifier = Modifier.size(50.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(info.icon, null, tint = info.color, modifier = Modifier.size(28.dp))
                    }
                }
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        info.categoryEn.uppercase(),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = info.color,
                        letterSpacing = 1.sp
                    )
                    Text(info.titleHi, fontWeight = FontWeight.Bold, color = CreationTheme.TextPrimary, fontSize = 18.sp)
                    Text(info.titleEn, color = CreationTheme.TextTertiary, fontSize = 13.sp)
                }
                Icon(
                    if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    null, tint = CreationTheme.TextTertiary
                )
            }

            Spacer(Modifier.height(16.dp))
            Text(info.descHi, style = MaterialTheme.typography.bodyMedium, color = CreationTheme.TextSecondary, lineHeight = 24.sp)

            if(expanded) {
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = CreationTheme.LineColor)
                Spacer(Modifier.height(12.dp))
                Text(info.descEn, style = MaterialTheme.typography.bodySmall, color = CreationTheme.TextTertiary, lineHeight = 20.sp)
            } else {
                Text("Tap to read English...", fontSize = 11.sp, color = info.color, modifier = Modifier.padding(top = 12.dp), fontWeight = FontWeight.Bold)
            }
        }
    }
}