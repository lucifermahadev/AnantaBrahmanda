package com.brahmanda.ui.screens.swargloka

import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.navigation.NavController

// =====================================================
// 1. DATA MODELS
// =====================================================

enum class TimeEra { PAST, PRESENT, FUTURE }

data class SwargaEntry(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val descEn: String,
    val sourceEn: String,
    val sourceHi: String,
    val punyaEn: String,
    val punyaHi: String,
    val enjoymentEn: String,
    val enjoymentHi: String
)

data class IndraDetail(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val period: String,
    val era: TimeEra,
    val parents: String,
    val detailsEn: String,
    val detailsHi: String
)

// =====================================================
// 2. THEME & COLORS
// =====================================================

data class SwargaThemeColors(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val textMain: Color,
    val textSecondary: Color,
    val primaryGold: Color,
    val secondaryBlue: Color,
    val divider: Color
)

@Composable
fun getSwargaThemeColors(): SwargaThemeColors {
    val isDark = isSystemInDarkTheme()
    return SwargaThemeColors(
        background = if (isDark) Color(0xFF121212) else Color(0xFFF8F9FA),
        surface = if (isDark) Color(0xFF1E1E1E) else Color(0xFFFFFFFF),
        surfaceVariant = if (isDark) Color(0xFF2D2D2D) else Color(0xFFF1F3F5),
        textMain = if (isDark) Color(0xFFE0E0E0) else Color(0xFF212529),
        textSecondary = if (isDark) Color(0xFFAAAAAA) else Color(0xFF495057),
        primaryGold = if (isDark) Color(0xFFFFCA28) else Color(0xFFF57F17), // Swarga Gold
        secondaryBlue = if (isDark) Color(0xFF4FC3F7) else Color(0xFF0288D1), // Celestial Blue
        divider = if (isDark) Color(0xFF333333) else Color(0xFFDEE2E6)
    )
}

// =====================================================
// 3. REPOSITORY (AUTHENTIC DATA)
// =====================================================

private val indraList = listOf(
    IndraDetail(
        id = 1,
        nameEn = "Yajna (Vishnu Incarnate)", nameHi = "यज्ञ (स्वायम्भुव मन्वंतर)",
        period = "Svayambhuva Manvantara", era = TimeEra.PAST,
        parents = "Prajapati Ruchi & Akuti",
        detailsEn = "• The very first Indra of the Kalpa was an incarnation of Lord Vishnu named Yajna.\n• He established the eternal laws of sacrifice (Yajna) that sustain the cosmos.\n• During his reign, there was no fear of Asuras, as no being could stand against Vishnu.\n• His consort was Dakshina, representing the charity given during sacrifices.",
        detailsHi = "• कल्प के पहले इंद्र भगवान विष्णु के अवतार 'यज्ञ' थे।\n• उन्होंने यज्ञ के उन शाश्वत नियमों की स्थापना की जो ब्रह्मांड को बनाए रखते हैं।\n• उनके शासनकाल में असुरों का कोई भय नहीं था।\n• उनकी पत्नी दक्षिणा थीं, जो यज्ञ में दिए जाने वाले दान का प्रतिनिधित्व करती हैं।"
    ),
    IndraDetail(
        id = 2,
        nameEn = "Rocana (The Radiant)", nameHi = "रोचन (स्वारोचिष मन्वंतर)",
        period = "Svarocisha Manvantara", era = TimeEra.PAST,
        parents = "Unknown / Agni Lineage",
        detailsEn = "• Rocana (sometimes called Vipaschit) was the Indra of the second Manvantara.\n• The Devas during his reign were known as the Tushitas and Paravatas.\n• He ruled with a focus on expansion and the organization of the planetary systems.",
        detailsHi = "• रोचन (जिन्हें कभी-कभी विपश्चित भी कहा जाता है) दूसरे मन्वंतर के इंद्र थे।\n• उनके शासनकाल में देवताओं को तुषित और परावत के रूप में जाना जाता था।\n• उन्होंने ग्रह प्रणालियों के विस्तार और संगठन पर ध्यान केंद्रित करते हुए शासन किया।"
    ),
    IndraDetail(
        id = 3,
        nameEn = "Satyajit (Conqueror of Truth)", nameHi = "सत्यजित (उत्तम मन्वंतर)",
        period = "Uttama Manvantara", era = TimeEra.PAST,
        parents = "Unknown",
        detailsEn = "• Satyajit was the Indra of the third Manvantara, ruled by Manu Uttama.\n• His name translates to 'He who conquers through Truth' (Satya).\n• The Devas during his reign included the Sudhamas, Satyas, Shivas, and Pratardanas.\n• He faced the early uprisings of the Daityas but quelled them through righteousness.",
        detailsHi = "• सत्यजित तीसरे मन्वंतर के इंद्र थे, जिसका शासन मनु उत्तम ने किया था।\n• उनके नाम का अर्थ है 'वह जो सत्य के माध्यम से जीतता है'।\n• उनके शासनकाल में सुदामा, सत्य, शिव और प्रतर्दन देवता शामिल थे।"
    ),
    IndraDetail(
        id = 4,
        nameEn = "Trishikha (The Three-Crested)", nameHi = "त्रिशिख (तामस मन्वंतर)",
        period = "Tamasa Manvantara", era = TimeEra.PAST,
        parents = "Unknown",
        detailsEn = "• Trishikha (sometimes referred to as Shibi) was the Indra of the fourth Manvantara.\n• The Deva groups during his time were the Surupas, Haris, Satyas, and Sudhis.\n• A significant event in this era was the rescue of the Elephant King (Gajendra Moksha) by Lord Hari.",
        detailsHi = "• त्रिशिख (जिन्हें कभी-कभी शिबि भी कहा जाता है) चौथे मन्वंतर के इंद्र थे।\n• उनके समय में देव समूहों में सुरूप, हरि, सत्य और सुधी शामिल थे।\n• इस युग की एक महत्वपूर्ण घटना भगवान हरि द्वारा गजराज (गजेंद्र मोक्ष) का उद्धार थी।"
    ),
    IndraDetail(
        id = 5,
        nameEn = "Vibhu (The All-Pervading)", nameHi = "विभु (रैवत मन्वंतर)",
        period = "Raivata Manvantara", era = TimeEra.PAST,
        parents = "Unknown",
        detailsEn = "• Vibhu was the Indra of the fifth Manvantara, ruled by Manu Raivata.\n• The Devas under his command were the Bhutarayas and Vaikunthas.\n• He established strong ties with the Yakshas and Gandharvas.",
        detailsHi = "• विभु पांचवें मन्वंतर के इंद्र थे, जिसका शासन मनु रैवत ने किया था।\n• उनके आदेश के तहत देवता भृतराय और वैकुंठ थे।\n• उन्होंने यक्षों और गंधर्वों के साथ मजबूत संबंध स्थापित किए।"
    ),
    IndraDetail(
        id = 6,
        nameEn = "Manojava (Speed of Mind)", nameHi = "मनोजव (चाक्षुष मन्वंतर)",
        period = "Chakshusha Manvantara", era = TimeEra.PAST,
        parents = "Unknown",
        detailsEn = "• Manojava was the Indra of the sixth Manvantara, the one immediately preceding ours.\n• The principal Devas were the Adyas, Prasutas, Bhavyas, and Prithukas.\n• The most significant event at the end of this era was the Churning of the Ocean (Samudra Manthan) where Devas regained their lost splendor.",
        detailsHi = "• मनोजव छठे मन्वंतर के इंद्र थे, जो हमारे वर्तमान मन्वंतर से ठीक पहले था।\n• प्रमुख देवता आद्य, प्रसुत, भव्य और पृथुक थे।\n• इस युग के अंत में सबसे महत्वपूर्ण घटना समुद्र मंथन थी जहाँ देवताओं ने अपना खोया हुआ वैभव पुनः प्राप्त किया।"
    ),
    IndraDetail(
        id = 7,
        nameEn = "Purandara (Current Indra)", nameHi = "पुरंदर (वैवस्वत - वर्तमान)",
        period = "Vaivasvata Manvantara", era = TimeEra.PRESENT,
        parents = "Sage Kashyapa & Aditi",
        detailsEn = "• Purandara is the current King of Swarga Loka and ruler of the Vaivasvata Manvantara.\n• Also known as Shakra, Vasava, and Mahendra. He is the son of Aditi (Aditya).\n• He wields the Vajra, crafted from the bones of Sage Dadhichi.\n• Famous feat: Slaying Vritrasura, the dragon-demon who blocked the world's waters.",
        detailsHi = "• पुरंदर स्वर्ग लोक के वर्तमान राजा और वैवस्वत मन्वंतर के शासक हैं।\n• उन्हें शक्र, वासव और महेंद्र के नाम से भी जाना जाता है। वे अदिति के पुत्र हैं।\n• वे ऋषि दधीचि की हड्डियों से बने वज्र को धारण करते हैं।\n• प्रसिद्ध कार्य: वृत्रासुर का वध, जिसने दुनिया के पानी को रोक रखा था।"
    ),
    IndraDetail(
        id = 8,
        nameEn = "Mahabali (Bali)", nameHi = "महाबलि (सावर्णि मन्वंतर)",
        period = "Savarni Manvantara", era = TimeEra.FUTURE,
        parents = "Virochana & Devamba",
        detailsEn = "• Mahabali, the benevolent Asura King, is destined to be the Indra of the 8th Manvantara.\n• He is the grandson of the great devotee Prahlada.\n• Surrendered to Vamana (Vishnu) in total devotion and currently resides in Sutala Loka.\n• He represents the ideal that devotion and righteousness can elevate anyone to the highest celestial positions.",
        detailsHi = "• महाबलि, परोपकारी असुर राजा, ८वें मन्वंतर के इंद्र बनने के लिए नियत हैं।\n• वे महान भक्त प्रह्लाद के पोते हैं।\n• वामन (विष्णु) के सामने पूर्ण भक्ति में आत्मसमर्पण कर दिया और वर्तमान में सुतल लोक में निवास करते हैं।\n• वे इस आदर्श का प्रतिनिधित्व करते हैं कि भक्ति किसी को भी सर्वोच्च लौकिक पदों तक पहुंचा सकती है।"
    ),
    IndraDetail(
        id = 9,
        nameEn = "Adbhuta (The Wonderful)", nameHi = "अद्भुत (दक्ष-सावर्णि मन्वंतर)",
        period = "Daksha-Savarni Manvantara", era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = "• Adbhuta will be the Indra of the ninth Manvantara, ruled by Manu Daksha-Savarni.\n• The Devas of this future era include the Paras, Marichigarbhas, and Sudharmas.\n• He will lead the Devas with profound strength and uphold the Vedic cosmic order in the future ages.",
        detailsHi = "• अद्भुत नौवें मन्वंतर के इंद्र होंगे, जिसका शासन मनु दक्ष-सावर्णि करेंगे।\n• इस भविष्य के युग के देवताओं में पारा, मारीचिगर्भ और सुधर्म शामिल हैं।\n• वे भविष्य के युगों में वैदिक ब्रह्मांडीय व्यवस्था को बनाए रखेंगे।"
    ),
    IndraDetail(
        id = 10,
        nameEn = "Shanti (The Peaceful)", nameHi = "शांति (ब्रह्म-सावर्णि मन्वंतर)",
        period = "Brahma-Savarni Manvantara", era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = "• Shanti will be the Indra of the tenth Manvantara.\n• The Deva clans will be the Sudhamas and Viruddhas.\n• His primary quality will be 'Kshama' (Forgiveness), bringing much-needed calm to the cosmos.",
        detailsHi = "• शांति दसवें मन्वंतर के इंद्र होंगे।\n• देव कुल सुदामा और विरुद्ध होंगे।\n• उनका प्राथमिक गुण 'क्षमा' होगा, जो ब्रह्मांड में शांति लाएगा।"
    ),
    IndraDetail(
        id = 11,
        nameEn = "Vrish (The Bull of Dharma)", nameHi = "वृष (धर्म-सावर्णि मन्वंतर)",
        period = "Dharma-Savarni Manvantara", era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = "• Vrish (sometimes identified as Gana) will be the Indra of the eleventh Manvantara.\n• 'Vrish' refers to the Bull, which is the symbol of Dharma.\n• Included in the Deva groups are the Vihangamas, Kamagamas, and Nirvanaruchis.\n• This Indra will focus on upholding Cosmic Law and combating Adharma.",
        detailsHi = "• वृष (जिन्हें कभी-कभी गण के रूप में पहचाना जाता है) ग्यारहवें मन्वंतर के इंद्र होंगे।\n• 'वृष' का अर्थ है बैल, जो धर्म का प्रतीक है।\n• देव समूहों में विहंगम, कामगम और निर्वाणरुचि शामिल हैं।\n• यह इंद्र ब्रह्मांडीय कानून को बनाए रखने और अधर्म का मुकाबला करने पर ध्यान केंद्रित करेगा।"
    ),
    IndraDetail(
        id = 12,
        nameEn = "Ritadhama (Abode of Truth)", nameHi = "ऋतधामा (रुद्र-सावर्णि मन्वंतर)",
        period = "Rudra-Savarni Manvantara", era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = "• Ritadhama will be the Indra of the twelfth Manvantara.\n• His name means 'The Abode of Rita' (Cosmic Truth/Order).\n• The Devas of this time include the Haritas, Rohitas, and Sumanas.\n• Ritadhama is prophesied to lead the Devas in maintaining order as the Kalpa progresses.",
        detailsHi = "• ऋतधामा बारहवें मन्वंतर के इंद्र होंगे।\n• उनके नाम का अर्थ है 'ऋत (ब्रह्मांडीय सत्य/व्यवस्था) का निवास'।\n• इस समय के देवताओं में हरित, रोहित और सुमनस शामिल हैं।"
    ),
    IndraDetail(
        id = 13,
        nameEn = "Divaspati (Lord of Light)", nameHi = "दिवस्पति (देव-सावर्णि मन्वंतर)",
        period = "Deva-Savarni Manvantara", era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = "• Divaspati will be the Indra of the thirteenth Manvantara.\n• The Deva clans will be the Sutramas, Nirmohas, and Tattvadarshis.\n• This is the penultimate era of Brahma's day, governed by profound celestial light.",
        detailsHi = "• दिवस्पति तेरहवें मन्वंतर के इंद्र होंगे।\n• देव कुल सुत्राम, निर्मोह और तत्त्वदर्शी होंगे।\n• यह ब्रह्मा के दिन का उपंत्य युग है।"
    ),
    IndraDetail(
        id = 14,
        nameEn = "Shuchi (The Pure One)", nameHi = "शुचि (इंद्र-सावर्णि मन्वंतर)",
        period = "Indra-Savarni Manvantara", era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = "• Shuchi will be the fourteenth and final Indra of this Kalpa.\n• The Devas include the Pavitras and Chakshushas, named after purity.\n• As the Kalpa draws to a close (Pralaya), Shuchi oversees the final celestial era before the night of Brahma.",
        detailsHi = "• शुचि इस कल्प (ब्रह्मा का दिन) के चौदहवें और अंतिम इंद्र होंगे।\n• देवताओं में पवित्र और चाक्षुष शामिल हैं।\n• जैसे-जैसे कल्प समाप्त होता है (प्रलय), शुचि अंतिम लौकिक युग की देखरेख करते हैं।"
    )
)

val allSwargas = listOf(
    SwargaEntry(
        id = 1,
        nameEn = "Amarāvatī", nameHi = "अमरावती",
        descEn = "The Celestial City of Indra",
        sourceEn = "Sources: Mahābhārata (Svargārohaṇika Parva), Bhāgavata Purāṇa",
        sourceHi = "स्रोत: महाभारत (स्वर्गारोहणिक पर्व), भागवत पुराण",
        punyaEn = "The relevant scriptures describe the attainment of Indra's abode through immense merit (puṇya). This includes performing great sacrifices like the Aśvamedha, giving extraordinary charity, engaging in severe austerities, and for Kshatriyas, dying righteously in battle without turning one's back. The exact qualifications depend on the text, but generally demand a life strictly adhering to Dharma.",
        punyaHi = "शास्त्रों में अत्यधिक पुण्य के माध्यम से इंद्र के निवास की प्राप्ति का वर्णन है। इसमें अश्वमेध जैसे महान यज्ञ करना, असाधारण दान देना, कठोर तपस्या करना और युद्ध में धर्मपूर्वक प्राण त्यागना शामिल है। सटीक योग्यताएं पाठ पर निर्भर करती हैं, लेकिन आम तौर पर धर्म का सख्ती से पालन करने वाले जीवन की मांग करती हैं।",
        enjoymentEn = "Residents experience extraordinary sensory enjoyment free from earthly hardships. Purāṇic texts describe the beautiful Nandana gardens, the enchanting music of the Gandharvas, the dances of the Apsaras (like Urvaśī and Menakā), and the drinking of celestial nectar (Amṛta). Beings here are described as having luminous bodies completely free from hunger, thirst, old age, disease, and fatigue.",
        enjoymentHi = "निवासी सांसारिक कठिनाइयों से मुक्त असाधारण इंद्रिय सुख का अनुभव करते हैं। पौराणिक ग्रंथों में सुंदर नंदन वन, गंधर्वों के मनमोहक संगीत, अप्सराओं (जैसे उर्वशी और मेनका) के नृत्य और दिव्य अमृत के पान का वर्णन है। यहाँ के प्राणियों को भूख, प्यास, बुढ़ापे, बीमारी और थकान से पूरी तरह मुक्त और चमकदार शरीर वाला बताया गया है।"
    ),
    SwargaEntry(
        id = 2,
        nameEn = "Tejovatī", nameHi = "तेजोवती",
        descEn = "The Celestial City of Agni",
        sourceEn = "Sources: Bhāgavata Purāṇa, Linga Purāṇa",
        sourceHi = "स्रोत: भागवत पुराण, लिंग पुराण",
        punyaEn = "Attainment of the realm of the Fire God is associated with the flawless performance of the Agnihotra and maintaining sacred household fires. Purāṇic and Dharma texts state that offering unblemished oblations, speaking the absolute truth, and living a life of profound ritual purity lead to Agni's celestial city.",
        punyaHi = "अग्नि देव के लोक की प्राप्ति अग्निहोत्र के निर्दोष प्रदर्शन और पवित्र घरेलू अग्नि को बनाए रखने से जुड़ी है। पौराणिक और धर्म ग्रंथों में कहा गया है कि निष्कलंक आहुतियां देना, पूर्ण सत्य बोलना और कर्मकांडीय पवित्रता का जीवन जीना अग्नि के दिव्य शहर की ओर ले जाता है।",
        enjoymentEn = "Descriptions detail a radiant and luminous environment entirely devoid of darkness. The inhabitants enjoy the essence of oblations offered by humans on Earth. The realm is filled with spiritual warmth, beauty, and the companionship of the Maruts and celestial beings associated with light and heat.",
        enjoymentHi = "वर्णनों में एक चमकदार वातावरण का विवरण है जो पूरी तरह से अंधकार से रहित है। निवासी पृथ्वी पर मनुष्यों द्वारा दी जाने वाली आहुतियों के सार का आनंद लेते हैं। यह क्षेत्र आध्यात्मिक गर्मी, सुंदरता और प्रकाश से जुड़े मरुतों और दिव्य प्राणियों की संगति से भरा है।"
    ),
    SwargaEntry(
        id = 3,
        nameEn = "Saṃyamanī", nameHi = "संयमनी",
        descEn = "The City of Yama (Righteous Aspect)",
        sourceEn = "Sources: Garuda Purāṇa, Bhāgavata Purāṇa",
        sourceHi = "स्रोत: गरुड़ पुराण, भागवत पुराण",
        punyaEn = "While Yama is the lord of punishment for sinners, his city Saṃyamanī also has a gentle, peaceful aspect for the highly righteous. Those who strictly adhere to truth, impart unbiased justice, give extensive charity, and flawlessly perform ancestral rites (Śrāddha) are received here with great honor.",
        punyaHi = "यद्यपि यम पापियों के लिए दंड के देवता हैं, उनके शहर संयमनी में अत्यधिक धर्मनिष्ठ लोगों के लिए एक सौम्य और शांतिपूर्ण पहलू भी है। जो लोग सत्य का सख्ती से पालन करते हैं, निष्पक्ष न्याय करते हैं, दान देते हैं, और निर्दोष रूप से पैतृक संस्कार (श्राद्ध) करते हैं, उन्हें यहां बड़े सम्मान के साथ प्राप्त किया जाता है।",
        enjoymentEn = "The righteous do not face the terrifying aspect of death. Instead, they are welcomed by Dharmarāja (Yama in his form of Righteousness). They enjoy immense peace, reunion with virtuous ancestors, the cool shade of celestial trees, and freedom from the terror of death and judgment.",
        enjoymentHi = "धर्मनिष्ठ लोग मृत्यु के भयानक पहलू का सामना नहीं करते हैं। इसके बजाय, धर्मराज द्वारा उनका स्वागत किया जाता है। वे अपार शांति, सदाचारी पूर्वजों के साथ पुनर्मिलन, दिव्य वृक्षों की ठंडी छाया और मृत्यु और न्याय के आतंक से मुक्ति का आनंद लेते हैं।"
    ),
    SwargaEntry(
        id = 4,
        nameEn = "Nimlocanī", nameHi = "निम्लोचनी",
        descEn = "The Western City of Varuna",
        sourceEn = "Sources: Linga Purāṇa, Vāyu Purāṇa",
        sourceHi = "स्रोत: लिंग पुराण, वायु पुराण",
        punyaEn = "Varuṇa is the ancient Vedic lord of Rta (Cosmic Order) and the oceans. Attaining his celestial city involves upholding solemn oaths, extreme truthfulness, and engaging in large-scale water charity (building wells and reservoirs).",
        punyaHi = "वरुण ऋत (ब्रह्मांडीय व्यवस्था) और महासागरों के प्राचीन वैदिक देवता हैं। उनके दिव्य शहर को प्राप्त करने में गंभीर शपथों को बनाए रखना, अत्यधिक सत्यवादिता और बड़े पैमाने पर जल दान (कुएं और जलाशय बनाना) शामिल है।",
        enjoymentEn = "The Purāṇas describe Varuṇa's realm as a magnificent aquatic paradise featuring majestic palaces, beautiful lotus-filled lakes, and deep tranquility. Beings here enjoy the companionship of divine aquatic entities, Nāgas, and freedom from all physical and emotional distress.",
        enjoymentHi = "पुराण वरुण के लोक का वर्णन एक शानदार जलीय स्वर्ग के रूप में करते हैं जिसमें राजसी महल, सुंदर कमल से भरी झीलें और गहरी शांति है। यहाँ के प्राणी दिव्य जलीय संस्थाओं, नागों की संगति और सभी शारीरिक और भावनात्मक संकटों से मुक्ति का आनंद लेते हैं।"
    ),
    SwargaEntry(
        id = 5,
        nameEn = "Gandhavatī", nameHi = "गन्धवती",
        descEn = "The North-Western City of Vayu",
        sourceEn = "Sources: Skanda Purāṇa, Linga Purāṇa",
        sourceHi = "स्रोत: स्कंद पुराण, लिंग पुराण",
        punyaEn = "The realm of the Wind God is attained by those who practice profound breath control (Prāṇāyāma), remain unattached to material wealth, perform specific Vedic rituals, and dedicate their lives to protecting and sustaining others.",
        punyaHi = "पवन देव का लोक उन लोगों द्वारा प्राप्त किया जाता है जो गहन श्वास नियंत्रण (प्राणायाम) का अभ्यास करते हैं, भौतिक संपदा से अनासक्त रहते हैं, विशिष्ट वैदिक अनुष्ठान करते हैं, और अपना जीवन दूसरों की रक्षा और भरण-पोषण के लिए समर्पित करते हैं।",
        enjoymentEn = "Residents experience a realm filled with boundless celestial fragrances. They possess forms free from exhaustion and lethargy, moving with incredible swiftness. They enjoy the constant, soothing presence of the celestial winds and the companionship of the Maruts.",
        enjoymentHi = "निवासी असीम दिव्य सुगंधों से भरे लोक का अनुभव करते हैं। उनके पास थकावट और सुस्ती से मुक्त शरीर होता है, और वे अत्यधिक तेजी से चलते हैं। वे दिव्य हवाओं की निरंतर, सुखदायक उपस्थिति और मरुतों की संगति का आनंद लेते हैं।"
    ),
    SwargaEntry(
        id = 6,
        nameEn = "Alakāpurī", nameHi = "अलकापुरी",
        descEn = "The Northern Capital of Kubera",
        sourceEn = "Sources: Meghadūta, Mahābhārata",
        sourceHi = "स्रोत: मेघदूत, महाभारत",
        punyaEn = "Kubera is the treasurer of the Devas and a friend of Śiva. Entrance to his city is granted to those who earn wealth righteously, distribute it generously without selfishness, and maintain deep devotion to Lord Śiva.",
        punyaHi = "कुबेर देवताओं के कोषाध्यक्ष और शिव के मित्र हैं। उनके शहर में प्रवेश उन लोगों को दिया जाता है जो धर्मपूर्वक धन कमाते हैं, बिना स्वार्थ के उदारतापूर्वक दान करते हैं, और भगवान शिव के प्रति गहरी भक्ति बनाए रखते हैं।",
        enjoymentEn = "Alakāpurī is described as the pinnacle of opulence. It features the incredible Caitraratha garden, palaces studded with gems, and endless aesthetic beauty. The residents enjoy the continuous songs of the Kinnaras, the service of the Yakṣhas, and unfathomable prosperity.",
        enjoymentHi = "अलकापुरी को भव्यता के शिखर के रूप में वर्णित किया गया है। इसमें अविश्वसनीय चैत्ररथ उद्यान, रत्नों से जड़े महल और अंतहीन सौंदर्य है। निवासी किन्नरों के निरंतर गीतों, यक्षों की सेवा और अथाह समृद्धि का आनंद लेते हैं।"
    ),
    SwargaEntry(
        id = 7,
        nameEn = "Candra-Loka", nameHi = "चन्द्रलोक",
        descEn = "The Realm of the Moon God",
        sourceEn = "Sources: Bhāgavata Purāṇa, Viṣṇu Purāṇa",
        sourceHi = "स्रोत: भागवत पुराण, विष्णु पुराण",
        punyaEn = "The lunar realm is attained by strict adherence to specific vows (Vratas), performing righteous charity, observing profound ritual purity, and feeding the hungry, especially the performance of Vedic sacrifices.",
        punyaHi = "चंद्र लोक विशिष्ट व्रतों के कठोर पालन, धर्मार्थ दान करने, गहरे कर्मकांडीय पवित्रता का पालन करने और भूखों को खिलाने, विशेष रूप से वैदिक यज्ञों के प्रदर्शन से प्राप्त होता है।",
        enjoymentEn = "The scriptures describe a soothing, cooling environment completely devoid of earthly sorrow. The inhabitants partake in the celestial Soma juice, living in association with the Nakshatras (stars), experiencing deep tranquility and soft sensory delights.",
        enjoymentHi = "शास्त्र सांसारिक दुःख से पूरी तरह रहित एक सुखदायक, शीतल वातावरण का वर्णन करते हैं। निवासी दिव्य सोम रस ग्रहण करते हैं, नक्षत्रों (तारों) के सहयोग से रहते हैं, गहरी शांति और कोमल इंद्रिय सुख का अनुभव करते हैं।"
    ),
    SwargaEntry(
        id = 8,
        nameEn = "Sūrya-Loka", nameHi = "सूर्यलोक",
        descEn = "The Realm of the Sun God",
        sourceEn = "Sources: Āditya Purāṇa, Bhāgavata Purāṇa",
        sourceHi = "स्रोत: आदित्य पुराण, भागवत पुराण",
        punyaEn = "Attainment of the Solar realm requires unwavering devotion to Sūrya, a highly disciplined and active life, righteous conduct, and the flawless daily performance of rites like the Sandhyāvandanam.",
        punyaHi = "सौर लोक की प्राप्ति के लिए सूर्य के प्रति अटूट भक्ति, अत्यधिक अनुशासित और सक्रिय जीवन, सदाचारी आचरण और संध्यावंदनम जैसे संस्कारों के निर्दोष दैनिक प्रदर्शन की आवश्यकता होती है।",
        enjoymentEn = "Residents dwell in a profoundly luminous environment, receiving bodies that are radiant and entirely free from diseases and fatigue. They enjoy illuminating wisdom and proximity to the Ādityas, participating in the radiant essence of the cosmos.",
        enjoymentHi = "निवासी एक गहरे चमकदार वातावरण में रहते हैं, उन्हें ऐसे शरीर प्राप्त होते हैं जो चमकदार होते हैं और बीमारियों और थकान से पूरी तरह मुक्त होते हैं। वे ज्ञान और आदित्यों की निकटता का आनंद लेते हैं।"
    ),
    SwargaEntry(
        id = 9,
        nameEn = "Gandharva-Loka", nameHi = "गन्धर्व लोक",
        descEn = "The Realm of Celestial Musicians",
        sourceEn = "Sources: Viṣṇu Purāṇa, Nāṭya Śāstra",
        sourceHi = "स्रोत: विष्णु पुराण, नाट्य शास्त्र",
        punyaEn = "This realm is associated with those who dedicate their lives to the divine arts—music, dance, and poetry—used strictly as an offering to glorify the Supreme, rather than for mere mundane entertainment.",
        punyaHi = "यह क्षेत्र उन लोगों से जुड़ा है जो अपना जीवन ईश्वरीय कलाओं—संगीत, नृत्य और कविता—के लिए समर्पित करते हैं, जिनका उपयोग केवल सांसारिक मनोरंजन के बजाय परमात्मा की महिमा के लिए एक भेंट के रूप में किया जाता है।",
        enjoymentEn = "A heavenly existence characterized by unmatched artistic beauty. The inhabitants enjoy the finest celestial music, singing, and poetry. It is a life of continuous aesthetic satisfaction, celebrated alongside the Apsaras and Gandharvas.",
        enjoymentHi = "एक स्वर्गीय अस्तित्व जो बेजोड़ कलात्मक सौंदर्य की विशेषता है। निवासी बेहतरीन दिव्य संगीत, गायन और कविता का आनंद लेते हैं। यह निरंतर कलात्मक संतुष्टि का जीवन है, जिसे अप्सराओं और गंधर्वों के साथ मनाया जाता है।"
    ),
    SwargaEntry(
        id = 10,
        nameEn = "Pitṛ-Loka", nameHi = "पितृ लोक",
        descEn = "The Realm of the Ancestors",
        sourceEn = "Sources: Garuda Purāṇa, Manu Smṛti",
        sourceHi = "स्रोत: गरुड़ पुराण, मनु स्मृति",
        punyaEn = "Entrance to the ancestral realm is heavily dependent on fulfilling one's family duties (Dharma), maintaining profound devotion to parents, and performing the required ancestral rites (Śrāddha and Tarpaṇa) with pure intentions.",
        punyaHi = "पैतृक लोक में प्रवेश काफी हद तक किसी के पारिवारिक कर्तव्यों (धर्म) को पूरा करने, माता-पिता के प्रति गहरी भक्ति बनाए रखने और शुद्ध इरादों के साथ आवश्यक पैतृक संस्कारों (श्राद्ध और तर्पण) को करने पर निर्भर करता है।",
        enjoymentEn = "The soul experiences a joyous reunion with its virtuous ancestors under the protection of Lord Aryaman. They enjoy immense emotional peace, partaking in the subtle essence of the offerings made by their descendants on Earth, free from worldly distress.",
        enjoymentHi = "आत्मा भगवान अर्यमा के संरक्षण में अपने सदाचारी पूर्वजों के साथ आनंदमय पुनर्मिलन का अनुभव करती है। वे अपार भावनात्मक शांति का आनंद लेते हैं, पृथ्वी पर उनके वंशजों द्वारा दिए गए प्रसादों के सूक्ष्म सार को ग्रहण करते हैं, और सांसारिक संकट से मुक्त होते हैं।"
    )
)

// =====================================================
// 4. UNIFIED UI SCREENS
// =====================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwargaMainScreen(navController: NavController? = null) {
    val colors = getSwargaThemeColors()
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedSwarg by remember { mutableStateOf<SwargaEntry?>(null) }
    val tabs = listOf("Realms of Pleasure", "The 14 Indras")

    BackHandler(enabled = selectedSwarg != null || selectedTab == 1) {
        if (selectedSwarg != null) selectedSwarg = null else selectedTab = 0
    }

    Scaffold(
        containerColor = colors.background,
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = if (selectedSwarg != null) selectedSwarg!!.nameEn else "Swarga Loka",
                                fontWeight = FontWeight.Bold,
                                color = colors.textMain
                            )
                            if (selectedSwarg == null) {
                                Text(
                                    text = "The Heavenly Dimensions",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = colors.primaryGold
                                )
                            }
                        }
                    },
                    navigationIcon = {
                        if (selectedSwarg != null) {
                            IconButton(onClick = { selectedSwarg = null }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = colors.primaryGold)
                            }
                        } else {
                            IconButton(onClick = {}) {
                                Icon(Icons.Default.Cloud, contentDescription = null, tint = colors.primaryGold)
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = colors.surface
                    )
                )
                if (selectedSwarg == null) {
                    TabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = colors.surface,
                        indicator = { tabPositions ->
                            TabRowDefaults.SecondaryIndicator(
                                Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                                color = colors.primaryGold
                            )
                        },
                        divider = { HorizontalDivider(color = colors.divider) }
                    ) {
                        tabs.forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                text = {
                                    Text(
                                        title,
                                        fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                                        color = if (selectedTab == index) colors.primaryGold else colors.textSecondary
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
                targetState = selectedTab to selectedSwarg,
                label = "TabTransition"
            ) { (tab, swarg) ->
                when {
                    tab == 0 && swarg != null -> SwargDetailView(swarg, colors)
                    tab == 0 -> SwargList(colors) { selectedSwarg = it }
                    else -> IndraListScreen(colors)
                }
            }
        }
    }
}

@Composable
fun SwargList(colors: SwargaThemeColors, onItemClick: (SwargaEntry) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Global Scriptural Disclaimer Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                colors = CardDefaults.cardColors(containerColor = colors.surfaceVariant),
                border = BorderStroke(1.dp, colors.primaryGold.copy(alpha = 0.5f))
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Info,
                        contentDescription = null,
                        tint = colors.primaryGold,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(
                            "Swarga vs. Mokṣa",
                            fontWeight = FontWeight.Bold,
                            color = colors.primaryGold,
                            style = MaterialTheme.typography.titleSmall
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Svarga is a realm for the enjoyment of puṇya (merit), but it is not Mokṣa (liberation). As stated in the Bhagavad Gītā (9.20–21), when the merit supporting heavenly enjoyment is exhausted, the soul returns to the mortal world and the cycle of saṃsāra.",
                            color = colors.textMain,
                            style = MaterialTheme.typography.bodySmall,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }

        items(allSwargas) { swarg ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onItemClick(swarg) }
                    .shadow(2.dp, RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = colors.surface),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, colors.divider)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(colors.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${swarg.id}",
                            color = colors.primaryGold,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f)) {
                        Text(
                            text = swarg.nameEn,
                            fontWeight = FontWeight.Bold,
                            color = colors.textMain
                        )
                        Text(
                            text = swarg.nameHi,
                            color = colors.textSecondary,
                            fontSize = 14.sp
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = colors.textSecondary.copy(alpha = 0.5f)
                    )
                }
            }
        }
    }
}

@Composable
fun SwargDetailView(swarg: SwargaEntry, colors: SwargaThemeColors) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.AutoAwesome,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = colors.primaryGold
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = swarg.nameHi,
            style = MaterialTheme.typography.titleLarge,
            color = colors.primaryGold,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = swarg.descEn,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(Modifier.height(16.dp))

        // Source Box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surfaceVariant, RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(swarg.sourceEn, style = MaterialTheme.typography.labelSmall, color = colors.textSecondary, textAlign = TextAlign.Center)
                Text(swarg.sourceHi, style = MaterialTheme.typography.labelSmall, color = colors.textSecondary, textAlign = TextAlign.Center)
            }
        }

        Spacer(Modifier.height(24.dp))

        DetailedSectionCard(
            title = "PUṆYA (THE KARMIC BASIS)",
            icon = Icons.Default.MenuBook,
            textEn = swarg.punyaEn,
            textHi = swarg.punyaHi,
            tint = colors.textMain,
            colors = colors
        )
        Spacer(Modifier.height(16.dp))
        DetailedSectionCard(
            title = "SUKH (CELESTIAL ENJOYMENT)",
            icon = Icons.Default.Diamond,
            textEn = swarg.enjoymentEn,
            textHi = swarg.enjoymentHi,
            tint = colors.secondaryBlue,
            colors = colors
        )
        Spacer(Modifier.height(32.dp))
    }
}

@Composable
fun DetailedSectionCard(title: String, icon: ImageVector, textEn: String, textHi: String, tint: Color, colors: SwargaThemeColors) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        border = BorderStroke(1.dp, colors.divider)
    ) {
        Column(Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(tint.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = tint)
                }
                Spacer(Modifier.width(12.dp))
                Text(text = title, fontWeight = FontWeight.Bold, color = tint, fontSize = 14.sp)
            }
            HorizontalDivider(Modifier.padding(vertical = 12.dp), color = colors.divider)
            Text(
                text = textEn,
                color = colors.textMain,
                lineHeight = 22.sp,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = textHi,
                color = colors.textSecondary,
                lineHeight = 22.sp,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun IndraListScreen(colors: SwargaThemeColors) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(4.dp, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = colors.surfaceVariant),
                border = BorderStroke(1.dp, colors.primaryGold.copy(alpha = 0.5f))
            ) {
                Box(Modifier.padding(20.dp)) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = colors.primaryGold)
                            Spacer(Modifier.width(12.dp))
                            Text(
                                text = "The Throne of Indra",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = colors.primaryGold
                            )
                        }
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "Indra is a post or title held by 14 different souls across the 14 Manvantaras (eras) of one Kalpa (Day of Brahma).",
                            color = colors.textMain,
                            style = MaterialTheme.typography.bodySmall,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }

        items(indraList) { indra ->
            ExpandableIndraCard(indra, colors)
        }

        item {
            Text(
                text = "End of Kalpa (Pralaya)",
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                textAlign = TextAlign.Center,
                color = colors.textSecondary,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Composable
fun ExpandableIndraCard(indra: IndraDetail, colors: SwargaThemeColors) {
    var expanded by remember { mutableStateOf(false) }
    val eraColor = when (indra.era) {
        TimeEra.PAST -> colors.textSecondary
        TimeEra.PRESENT -> colors.primaryGold
        TimeEra.FUTURE -> colors.secondaryBlue
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .shadow(2.dp, RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        border = BorderStroke(1.dp, colors.divider)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Surface(
                    shape = CircleShape,
                    color = eraColor.copy(alpha = 0.1f),
                    modifier = Modifier.size(50.dp),
                    border = BorderStroke(1.dp, eraColor.copy(alpha = 0.5f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = eraColor)
                    }
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(
                        text = "#${indra.id} ${indra.period}",
                        style = MaterialTheme.typography.labelSmall,
                        color = eraColor,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = indra.nameEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = colors.textMain
                    )
                    Text(
                        text = indra.nameHi,
                        color = colors.textSecondary,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            if (expanded) {
                Spacer(Modifier.height(16.dp))
                HorizontalDivider(color = colors.divider)
                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Parents: ${indra.parents}",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.secondaryBlue
                )
                Spacer(Modifier.height(8.dp))

                Text(
                    text = indra.detailsEn,
                    color = colors.textMain,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp
                )
                Spacer(Modifier.height(12.dp))

                Text(
                    text = indra.detailsHi,
                    color = colors.textSecondary,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp
                )
            }
        }
    }
}