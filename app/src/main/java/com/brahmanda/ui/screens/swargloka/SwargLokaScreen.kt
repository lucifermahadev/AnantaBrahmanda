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
// 2. REPOSITORY (FULL DATA RESTORED)
// =====================================================

private val indraList = listOf(
    IndraDetail(
        id = 1,
        nameEn = "Yajna (Vishnu Incarnate)",
        nameHi = "यज्ञ (स्वायम्भुव मन्वंतर)",
        period = "Svayambhuva Manvantara",
        era = TimeEra.PAST,
        parents = "Prajapati Ruchi & Akuti",
        detailsEn = """
            • The very first Indra of the Kalpa was not a Jiva (soul) but an incarnation of Lord Vishnu named Yajna.
            • At the dawn of creation (Svayambhuva Manvantara), the universe needed absolute stability.
            • He was born to Prajapati Ruchi and Akuti (the daughter of the first Manu).
            • Being the Supreme Lord himself, he established the eternal laws of sacrifice (Yajna) that sustain the cosmos.
            • During his reign, there was no fear of Asuras, as no being could stand against Vishnu.
            • He protected the Devas known as the 'Yamas'.
            • After his reign as Indra, he adopted the form of a celestial Deer to create the constellation Mrigashirsha.
            • He set the gold standard: An Indra must be the protector of the Vedas and Dharma.
            • His consort was Dakshina, representing the charity given during sacrifices.
            • This era laid the administrative foundation for the entire Day of Brahma.
        """.trimIndent(),
        detailsHi = """
            • कल्प के पहले इंद्र कोई जीव (आत्मा) नहीं थे, बल्कि भगवान विष्णु के अवतार 'यज्ञ' थे।
            • सृष्टि के आरंभ (स्वायम्भुव मन्वंतर) में, ब्रह्मांड को पूर्ण स्थिरता की आवश्यकता थी।
            • उनका जन्म प्रजापति रुचि और आकूति (प्रथम मनु की पुत्री) के यहाँ हुआ था।
            • स्वयं परमात्मा होने के नाते, उन्होंने यज्ञ के उन शाश्वत नियमों की स्थापना की जो ब्रह्मांड को बनाए रखते हैं।
            • उनके शासनकाल में असुरों का कोई भय नहीं था, क्योंकि कोई भी भगवान के सामने नहीं टिक सकता था।
            • उन्होंने 'याम' नामक देवताओं के वर्ग की रक्षा की।
            • इंद्र के रूप में शासन के बाद, उन्होंने मृगशिरा नक्षत्र बनाने के लिए दिव्य मृग का रूप धारण किया।
            • उन्होंने यह मानक स्थापित किया: इंद्र को वेदों और धर्म का रक्षक होना चाहिए।
            • उनकी पत्नी दक्षिणा थीं, जो यज्ञ में दिए जाने वाले दान का प्रतिनिधित्व करती हैं।
            • इस युग ने ब्रह्मा के पूरे दिन के लिए प्रशासनिक नींव रखी।
        """.trimIndent()
    ),
    IndraDetail(
        id = 2,
        nameEn = "Rocana (The Radiant)",
        nameHi = "रोचन (स्वारोचिष मन्वंतर)",
        period = "Svarocisha Manvantara",
        era = TimeEra.PAST,
        parents = "Unknown / Agni Lineage",
        detailsEn = """
            • Rocana (sometimes called Vipaschit) was the Indra of the second Manvantara.
            • His name 'Rocana' implies 'The Radiant One' or 'The Brilliant One'.
            • He was known for his immense knowledge and foresight regarding cosmic events.
            • The Devas during his reign were known as the Tushitas and Paravatas.
            • A famous legend states that he helped establish the boundaries of the newly formed continents.
            • During this time, the sage Aurva performed great penances that strengthened the position of Indra.
            • Rocana is often associated with the solar dynasty's early blessings.
            • He ruled with a focus on expansion and the organization of the planetary systems.
            • His strength lay in his ability to see through the illusions (Maya) of the Asuras.
            • He paved the way for the intricate relationships between Devas and Rishis.
        """.trimIndent(),
        detailsHi = """
            • रोचन (जिन्हें कभी-कभी विपश्चित भी कहा जाता है) दूसरे मन्वंतर के इंद्र थे।
            • उनके नाम 'रोचन' का अर्थ है 'तेजस्वी' या 'चमकने वाला'।
            • वे ब्रह्मांडीय घटनाओं के बारे में अपने ज्ञान और दूरदर्शिता के लिए जाने जाते थे।
            • उनके शासनकाल में देवताओं को तुषित और परावत के रूप में जाना जाता था।
            • एक प्रसिद्ध किंवदंती है कि उन्होंने नवगठित महाद्वीपों की सीमाओं को स्थापित करने में मदद की।
            • इस समय, ऋषि और्व ने महान तपस्या की जिसने इंद्र की स्थिति को मजबूत किया।
            • रोचन को अक्सर सूर्य वंश के प्रारंभिक आशीर्वादों से जोड़ा जाता है।
            • उन्होंने विस्तार और ग्रह प्रणालियों के संगठन पर ध्यान केंद्रित करते हुए शासन किया।
            • उनकी शक्ति असुरों की माया (भ्रम) को देखने की क्षमता में थी।
            • उन्होंने देवताओं और ऋषियों के बीच गहरे संबंधों का मार्ग प्रशस्त किया।
        """.trimIndent()
    ),
    IndraDetail(
        id = 3,
        nameEn = "Satyajit (Conqueror of Truth)",
        nameHi = "सत्यजित (उत्तम मन्वंतर)",
        period = "Uttama Manvantara",
        era = TimeEra.PAST,
        parents = "Unknown",
        detailsEn = """
            • Satyajit was the Indra of the third Manvantara, ruled by Manu Uttama.
            • His name translates to 'He who conquers through Truth' (Satya).
            • The Devas during his reign included the Sudhamas, Satyas, Shivas, and Pratardanas.
            • This era was known for a distinct lack of deceit; wars were fought strictly by codes of Dharma.
            • Legend says Satyajit never spoke a lie, even in jest, which made his Vajra unbreakable.
            • He faced the early uprisings of the Daityas but quelled them through righteousness.
            • During this period, the concept of 'Vratas' (vows) became popular among humans and Devas.
            • He is praised in the Puranas for maintaining the purity of the heavenly rivers.
            • His reign saw the consolidation of the three worlds (Triloka) into a cohesive unit.
            • He eventually retired to perform Tapasya, passing the throne to the next worthy soul.
        """.trimIndent(),
        detailsHi = """
            • सत्यजित तीसरे मन्वंतर के इंद्र थे, जिसका शासन मनु उत्तम ने किया था।
            • उनके नाम का अर्थ है 'वह जो सत्य के माध्यम से जीतता है'।
            • उनके शासनकाल में देवताओं में सुदामा, सत्य, शिव और प्रतर्दन शामिल थे।
            • यह युग छल की कमी के लिए जाना जाता था; युद्ध केवल धर्म के नियमों द्वारा लड़े जाते थे।
            • किंवदंती है कि सत्यजित ने कभी मजाक में भी झूठ नहीं बोला, जिससे उनका वज्र अटूट हो गया।
            • उन्होंने दैत्यों के शुरुआती विद्रोहों का सामना किया लेकिन उन्हें धर्म के माध्यम से शांत किया।
            • इस अवधि के दौरान, मनुष्यों और देवताओं के बीच 'व्रत' की अवधारणा लोकप्रिय हुई।
            • स्वर्गीय नदियों की पवित्रता बनाए रखने के लिए पुराणों में उनकी प्रशंसा की जाती है।
            • उनके शासनकाल में तीनों लोकों (त्रिलोक) का एक एकजुट इकाई में समेकन देखा गया।
            • अंततः वे तपस्या करने के लिए सेवानिवृत्त हुए और सिंहासन अगली योग्य आत्मा को सौंप दिया।
        """.trimIndent()
    ),
    IndraDetail(
        id = 4,
        nameEn = "Trishikha (The Three-Crested)",
        nameHi = "त्रिशिख (तामस मन्वंतर)",
        period = "Tamasa Manvantara",
        era = TimeEra.PAST,
        parents = "Unknown",
        detailsEn = """
            • Trishikha (sometimes referred to as Shibi) was the Indra of the fourth Manvantara.
            • His name 'Trishikha' implies 'Three Tufts' or 'Three Crests', symbolizing mastery over three Vedas.
            • The Deva groups during his time were the Surupas, Haris, Satyas, and Sudhis.
            • A significant event in this era was the rescue of the Elephant King (Gajendra Moksha) by Lord Hari.
            • Though Indra Trishikha ruled Swarga, it was Lord Vishnu's intervention that saved the devotees.
            • Trishikha was known for his rigorous daily fire sacrifices (Agnihotra).
            • He possessed a divine chariot that could travel through water without sinking.
            • His reign was marked by heavy disputes between the Devas and the Danavas regarding amrita.
            • Despite the conflicts, he maintained the cosmic balance for the duration of the Manvantara.
            • He is often depicted with a crown having three distinct peaks.
        """.trimIndent(),
        detailsHi = """
            • त्रिशिख (जिन्हें कभी-कभी शिबि भी कहा जाता है) चौथे मन्वंतर के इंद्र थे।
            • उनके नाम 'त्रिशिख' का अर्थ है 'तीन शिखाएं', जो तीनों वेदों पर प्रभुत्व का प्रतीक है।
            • उनके समय में देव समूहों में सुरूप, हरि, सत्य और सुधी शामिल थे।
            • इस युग की एक महत्वपूर्ण घटना भगवान हरि द्वारा गजराज (गजेंद्र मोक्ष) का उद्धार थी।
            • यद्यपि इंद्र त्रिशिख स्वर्ग पर शासन करते थे, लेकिन भक्तों को बचाने के लिए भगवान विष्णु ने हस्तक्षेप किया।
            • त्रिशिख अपने कठोर दैनिक अग्नि यज्ञों (अग्निहोत्र) के लिए जाने जाते थे।
            • उनके पास एक दिव्य रथ था जो पानी में डूबे बिना यात्रा कर सकता था।
            • उनके शासनकाल में अमृत को लेकर देवताओं और दानवों के बीच भारी विवाद हुए।
            • संघर्षों के बावजूद, उन्होंने मन्वंतर की अवधि के लिए ब्रह्मांडीय संतुलन बनाए रखा।
            • उन्हें अक्सर तीन अलग-अलग चोटियों वाले मुकुट के साथ चित्रित किया जाता है।
        """.trimIndent()
    ),
    IndraDetail(
        id = 5,
        nameEn = "Vibhu (The All-Pervading)",
        nameHi = "विभु (रैवत मन्वंतर)",
        period = "Raivata Manvantara",
        era = TimeEra.PAST,
        parents = "Unknown",
        detailsEn = """
            • Vibhu was the Indra of the fifth Manvantara, ruled by Manu Raivata.
            • His name means 'The Powerful' or 'The All-Pervading'.
            • The Devas under his command were the Bhutarayas and Vaikunthas.
            • This era is unique because the Vaikuntha planets manifested visibly within the material universe.
            • Vibhu was a master of weaponry (Astra-Vidya) and taught it to the lower gods.
            • He faced a powerful Asura named Hiranyaksha (prior to Varaha avatar's main timeline).
            • It is said that Vibhu could be in multiple places at once during battles.
            • He established strong diplomatic ties with the Yakshas and Gandharvas.
            • His reign saw the creation of many celestial musical instruments.
            • He eventually attained liberation (Moksha) directly after his tenure due to his devotion to Vishnu.
        """.trimIndent(),
        detailsHi = """
            • विभु पांचवें मन्वंतर के इंद्र थे, जिसका शासन मनु रैवत ने किया था।
            • उनके नाम का अर्थ है 'शक्तिशाली' या 'सर्वव्यापी'।
            • उनके आदेश के तहत देवता भृतराय और वैकुंठ थे।
            • यह युग अद्वितीय है क्योंकि वैकुंठ ग्रह भौतिक ब्रह्मांड के भीतर दिखाई देते थे।
            • विभु शस्त्र-विद्या के स्वामी थे और उन्होंने इसे निचले देवताओं को सिखाया।
            • उन्होंने हिरण्याक्ष नामक शक्तिशाली असुर का सामना किया (वराह अवतार की मुख्य समयरेखा से पहले)।
            • कहा जाता है कि विभु युद्धों के दौरान एक साथ कई स्थानों पर हो सकते थे।
            • उन्होंने यक्षों और गंधर्वों के साथ मजबूत राजनयिक संबंध स्थापित किए।
            • उनके शासनकाल में कई दिव्य संगीत वाद्ययंत्रों का निर्माण हुआ।
            • विष्णु के प्रति उनकी भक्ति के कारण अपने कार्यकाल के ठीक बाद उन्हें मोक्ष प्राप्त हुआ।
        """.trimIndent()
    ),
    IndraDetail(
        id = 6,
        nameEn = "Manojava (Speed of Mind)",
        nameHi = "मनोजव (चाक्षुष मन्वंतर)",
        period = "Chakshusha Manvantara",
        era = TimeEra.PAST,
        parents = "Unknown",
        detailsEn = """
            • Manojava was the Indra of the sixth Manvantara, the one immediately preceding ours.
            • His name implies 'One who possesses the speed of the mind'.
            • The principal Devas were the Adyas, Prasutas, Bhavyas, and Prithukas.
            • The most significant event at the end of this era was the Churning of the Ocean (Samudra Manthan).
            • While Manojava was Indra, Lord Vishnu took the Ajita avatar to assist in the churning.
            • Through the churning, the Devas regained their lost immortality and splendor.
            • Manojava is known for his quick decision-making and rapid movement across the cosmos.
            • He witnessed the Kurma (Tortoise) avatar holding up the Mandara mountain.
            • His reign concluded with the great restoration of Dharma, setting the stage for the current era.
            • After his tenure, he ascended to a higher spiritual realm known as Maharloka.
        """.trimIndent(),
        detailsHi = """
            • मनोजव छठे मन्वंतर के इंद्र थे, जो हमारे वर्तमान मन्वंतर से ठीक पहले था।
            • उनके नाम का अर्थ है 'वह जो मन की गति रखता है'।
            • प्रमुख देवता आद्य, प्रसुत, भव्य और पृथुक थे।
            • इस युग के अंत में सबसे महत्वपूर्ण घटना समुद्र मंथन थी।
            • जब मनोजव इंद्र थे, तो भगवान विष्णु ने मंथन में सहायता के लिए अजित अवतार लिया।
            • मंथन के माध्यम से, देवताओं ने अपनी खोई हुई अमरता और वैभव प्राप्त किया।
            • मनोजव को उनके त्वरित निर्णय लेने और ब्रह्मांड में तेजी से आवागमन के लिए जाना जाता है।
            • उन्होंने कूर्म (कछुआ) अवतार को मंदराचल पर्वत को धारण करते हुए देखा।
            • उनके शासनकाल का समापन धर्म की महान बहाली के साथ हुआ, जिसने वर्तमान युग के लिए मंच तैयार किया।
            • अपने कार्यकाल के बाद, वे महर्लोक नामक उच्च आध्यात्मिक क्षेत्र में चले गए।
        """.trimIndent()
    ),
    IndraDetail(
        id = 7,
        nameEn = "Purandara (Current Indra)",
        nameHi = "पुरंदर (वैवस्वत - वर्तमान)",
        period = "Vaivasvata Manvantara",
        era = TimeEra.PRESENT,
        parents = "Sage Kashyapa & Aditi",
        detailsEn = """
            • Purandara is the current King of Swarga Loka and ruler of the Vaivasvata Manvantara.
            • Also known as Shakra, Vasava, and Mahendra. He is the son of Aditi (Aditya).
            • He wields the Vajra (Thunderbolt), crafted from the bones of Sage Dadhichi.
            • Famous feat: Slaying Vritrasura, the dragon-demon who blocked the world's waters.
            • Known as 'Sahasraksha' (1000-eyed) due to a curse turned blessing by Sage Gautama.
            • He performs 100 Ashvamedha Yajnas to retain his seat ('Shatakratu').
            • His vehicle is Airavata (4-tusked white elephant) and his capital is Amaravati.
            • He is the father of Arjuna (Pandava) and Vali (Vanara King).
            • Often depicted as insecure, fearing that ascetics or demons will usurp his throne.
            • Despite flaws, he is the essential Guardian of the East and the god of rain/storms.
        """.trimIndent(),
        detailsHi = """
            • पुरंदर स्वर्ग लोक के वर्तमान राजा और वैवस्वत मन्वंतर के शासक हैं।
            • उन्हें शक्र, वासव और महेंद्र के नाम से भी जाना जाता है। वे अदिति के पुत्र हैं।
            • वे ऋषि दधीचि की हड्डियों से बने वज्र को धारण करते हैं।
            • प्रसिद्ध कार्य: वृत्रासुर का वध, जिसने दुनिया के पानी को रोक रखा था।
            • ऋषि गौतम के श्राप (जो वरदान बन गया) के कारण उन्हें 'सहस्राक्ष' (हजार आंखों वाला) कहा जाता है।
            • अपना पद बनाए रखने के लिए वे १०० अश्वमेध यज्ञ करते हैं ('शतक्रतु')।
            • उनका वाहन ऐरावत (४ दांतों वाला सफेद हाथी) और उनकी राजधानी अमरावती है।
            • वे अर्जुन (पांडव) और बालि (वानर राज) के पिता हैं।
            • अक्सर उन्हें असुरक्षित दिखाया जाता है, इस डर से कि तपस्वी या असुर उनका सिंहासन छीन लेंगे।
            • कमियों के बावजूद, वे पूर्व दिशा के रक्षक और वर्षा/तूफान के देवता हैं।
        """.trimIndent()
    ),
    IndraDetail(
        id = 8,
        nameEn = "Mahabali (Bali)",
        nameHi = "महाबलि (सावर्णि मन्वंतर)",
        period = "Savarni Manvantara",
        era = TimeEra.FUTURE,
        parents = "Virochana & Devamba",
        detailsEn = """
            • Mahabali, the benevolent Asura King, is destined to be the Indra of the 8th Manvantara.
            • He is the grandson of the great devotee Prahlada and son of Virochana.
            • Once conquered the three worlds but surrendered to Vamana (Vishnu) in total devotion.
            • Currently resides in Sutala Loka, waiting for his turn to ascend the throne.
            • Lord Vishnu currently serves as his doorkeeper in Sutala to protect him.
            • As Indra, he will not have enemies, as he has already conquered his ego.
            • His reign will mark a rare harmony between the Asura and Deva lineages.
            • He visits Earth annually (celebrated as Onam in Kerala and Bali Padyami in North India).
            • He represents the ideal that even an Asura can become the King of Gods through Bhakti.
            • His future court will be attended by the Seven Immortals (Ashwatthama, Vyasa, etc.).
        """.trimIndent(),
        detailsHi = """
            • महाबलि, परोपकारी असुर राजा, ८वें मन्वंतर के इंद्र बनने के लिए नियत हैं।
            • वे महान भक्त प्रह्लाद के पोते और विरोचन के पुत्र हैं।
            • एक बार तीनों लोकों को जीत लिया था लेकिन वामन (विष्णु) के सामने पूर्ण भक्ति में आत्मसमर्पण कर दिया।
            • वर्तमान में सुतल लोक में निवास करते हैं, सिंहासन पर चढ़ने के लिए अपनी बारी की प्रतीक्षा कर रहे हैं।
            • भगवान विष्णु वर्तमान में उनकी रक्षा के लिए सुतल में उनके द्वारपाल के रूप में सेवा करते हैं।
            • इंद्र के रूप में, उनका कोई शत्रु नहीं होगा, क्योंकि उन्होंने पहले ही अपने अहंकार को जीत लिया है।
            • उनका शासनकाल असुर और देव वंशों के बीच एक दुर्लभ सामंजस्य को चिह्नित करेगा।
            • वे प्रतिवर्ष पृथ्वी पर आते हैं (केरल में ओणम और उत्तर भारत में बलि प्रतिपदा के रूप में मनाया जाता है)।
            • वे इस आदर्श का प्रतिनिधित्व करते हैं कि एक असुर भी भक्ति के माध्यम से देवताओं का राजा बन सकता है।
            • उनके भविष्य के दरबार में सात चिरंजीवी (अश्वत्थामा, व्यास, आदि) शामिल होंगे।
        """.trimIndent()
    ),
    IndraDetail(
        id = 9,
        nameEn = "Adbhuta (The Wonderful)",
        nameHi = "अद्भुत (दक्ष-सावर्णि मन्वंतर)",
        period = "Daksha-Savarni Manvantara",
        era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = """
            • Adbhuta will be the Indra of the ninth Manvantara, ruled by Manu Daksha-Savarni.
            • His name 'Adbhuta' translates to 'The Wonderful' or 'The Miraculous'.
            • The Devas of this future era include the Paras, Marichigarbhas, and Sudharmas.
            • It is prophesied that during his time, the sciences of the universe will reach their peak.
            • He will possess powers (Siddhis) that are considered impossible in the current age.
            • Adbhuta is described as having a form that is dazzling and constantly changing like an aurora.
            • He will restore the Vedic knowledge that might have degraded towards the end of the previous eras.
            • Legends suggest he will have direct communication with the realm of Lord Brahma.
            • His Vajra will be made of pure energy (Tejas) rather than physical matter.
            • Under his rule, hunger and thirst will be conquered by the beings of Swarga.
        """.trimIndent(),
        detailsHi = """
            • अद्भुत नौवें मन्वंतर के इंद्र होंगे, जिसका शासन मनु दक्ष-सावर्णि करेंगे।
            • उनके नाम 'अद्भुत' का अर्थ है 'आश्चर्यजनक' या 'चमत्कारी'।
            • इस भविष्य के युग के देवताओं में पारा, मारीचिगर्भ और सुधर्म शामिल हैं।
            • यह भविष्यवाणी की गई है कि उनके समय में, ब्रह्मांड का विज्ञान अपने चरम पर होगा।
            • उनके पास ऐसी शक्तियां (सिद्धियां) होंगी जो वर्तमान युग में असंभव मानी जाती हैं।
            • अद्भुत का वर्णन एक ऐसे रूप में किया गया है जो चकाचौंध करने वाला और अरोरा की तरह लगातार बदलता रहता है।
            • वे उस वैदिक ज्ञान को पुनर्स्थापित करेंगे जो पिछले युगों के अंत की ओर क्षीण हो गया होगा।
            • किंवदंतियां बताती हैं कि उनका भगवान ब्रह्मा के लोक के साथ सीधा संवाद होगा।
            • उनका वज्र भौतिक पदार्थ के बजाय शुद्ध ऊर्जा (तेज) से बना होगा।
            • उनके शासन में, स्वर्ग के प्राणियों द्वारा भूख और प्यास पर विजय प्राप्त कर ली जाएगी।
        """.trimIndent()
    ),
    IndraDetail(
        id = 10,
        nameEn = "Shanti (The Peaceful)",
        nameHi = "शांति (ब्रह्म-सावर्णि मन्वंतर)",
        period = "Brahma-Savarni Manvantara",
        era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = """
            • Shanti will be the Indra of the tenth Manvantara.
            • As his name implies, he will be the 'Embodiment of Peace'.
            • The Deva clans will be the Sudhamas and Viruddhas (ironically named, meaning 'Opposed', but pacified).
            • His reign will follow a period of great turmoil, bringing much-needed calm to the cosmos.
            • He will rule not by the power of the Thunderbolt (Vajra) but by the power of mediation.
            • It is said that in his assembly, no loud voices are ever raised.
            • Conflicts between Devas and Asuras will be resolved through dialogue rather than war.
            • He is destined to perform a great Yajna that purifies the atmosphere of the three worlds.
            • His primary quality will be 'Kshama' (Forgiveness).
            • Lord Vishnu will incarnate as Havishman to support Indra Shanti.
        """.trimIndent(),
        detailsHi = """
            • शांति दसवें मन्वंतर के इंद्र होंगे।
            • जैसा कि उनके नाम से स्पष्ट है, वे 'शांति के अवतार' होंगे।
            • देव कुल सुदामा और विरुद्ध होंगे (विडंबनापूर्ण नाम, जिसका अर्थ है 'विरोधी', लेकिन शांत)।
            • उनका शासनकाल महान उथल-पुथल की अवधि के बाद आएगा, जो ब्रह्मांड में बहुत जरूरी शांति लाएगा।
            • वे वज्र की शक्ति से नहीं बल्कि मध्यस्थता की शक्ति से शासन करेंगे।
            • कहा जाता है कि उनकी सभा में कभी भी ऊंची आवाजें नहीं उठाई जाती हैं।
            • देवताओं और असुरों के बीच संघर्ष युद्ध के बजाय संवाद के माध्यम से हल किए जाएंगे।
            • वे एक महान यज्ञ करने के लिए नियत हैं जो तीनों लोकों के वातावरण को शुद्ध करेगा।
            • उनका प्राथमिक गुण 'क्षमा' होगा।
            • भगवान विष्णु इंद्र शांति का समर्थन करने के लिए हविष्मान के रूप में अवतार लेंगे।
        """.trimIndent()
    ),
    IndraDetail(
        id = 11,
        nameEn = "Vrish / Gana (The Bull of Dharma)",
        nameHi = "वृष / गण (धर्म-सावर्णि मन्वंतर)",
        period = "Dharma-Savarni Manvantara",
        era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = """
            • Vrish (sometimes identified as Gana) will be the Indra of the eleventh Manvantara.
            • 'Vrish' refers to the Bull, which is the symbol of Dharma.
            • Included in the Deva groups are the Vihangamas, Kamagamas, and Nirvanaruchis.
            • This Indra will focus strictly on the rigidity of Cosmic Law (Rta).
            • He is the Enforcer. Under his rule, karma will be instant and visible.
            • The connection between Earth and Swarga will be stronger, with frequent travel.
            • He is often associated with the color white, symbolizing purity and unblemished Dharma.
            • Lord Vishnu will incarnate as Dharma-setu (The Bridge of Dharma) in this era.
            • Vrish will aggressively combat Adharma, leaving no space for corruption in heaven.
            • His period marks the final consolidation of Dharma before the darker end cycles.
        """.trimIndent(),
        detailsHi = """
            • वृष (जिन्हें कभी-कभी गण के रूप में पहचाना जाता है) ग्यारहवें मन्वंतर के इंद्र होंगे।
            • 'वृष' का अर्थ है बैल, जो धर्म का प्रतीक है।
            • देव समूहों में विहंगम, कामगम और निर्वाणरुचि शामिल हैं।
            • यह इंद्र ब्रह्मांडीय कानून (ऋत) की कठोरता पर सख्ती से ध्यान केंद्रित करेगा।
            • वह प्रवर्तक हैं। उनके शासन में, कर्म तत्काल और दृश्यमान होगा।
            • पृथ्वी और स्वर्ग के बीच संबंध मजबूत होगा, जिसमें बार-बार यात्राएं होंगी।
            • उन्हें अक्सर सफेद रंग के साथ जोड़ा जाता है, जो पवित्रता और बेदाग धर्म का प्रतीक है।
            • भगवान विष्णु इस युग में धर्म-सेतु (धर्म का पुल) के रूप में अवतार लेंगे।
            • वृष अधर्म का आक्रामक रूप से मुकाबला करेंगे, स्वर्ग में भ्रष्टाचार के लिए कोई जगह नहीं छोड़ेंगे।
            • उनकी अवधि गहरे अंत चक्रों से पहले धर्म के अंतिम समेकन को चिह्नित करती है।
        """.trimIndent()
    ),
    IndraDetail(
        id = 12,
        nameEn = "Ritadhama (Abode of Truth)",
        nameHi = "ऋतधामा (रुद्र-सावर्णि मन्वंतर)",
        period = "Rudra-Savarni Manvantara",
        era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = """
            • Ritadhama will be the Indra of the twelfth Manvantara.
            • His name means 'The Abode of Rita' (Cosmic Truth/Order).
            • The Devas of this time include the Haritas, Rohitas, and Sumanas.
            • This is the era of Rudra-Savarni Manu, implying a connection to Shiva's energy.
            • Ritadhama will be a fierce warrior-Indra, similar to Purandara but more disciplined.
            • He will possess the 'Agneyastra' (Weapon of Fire) as his primary tool.
            • Lord Vishnu will appear as Svadhama to assist him.
            • The separation between the material and spiritual worlds will begin to thin.
            • Ritadhama is prophesied to lead the Devas in the final great battles against chaos.
            • His rule prepares the universe for the gradual dissolution that approaches.
        """.trimIndent(),
        detailsHi = """
            • ऋतधामा बारहवें मन्वंतर के इंद्र होंगे।
            • उनके नाम का अर्थ है 'ऋत (ब्रह्मांडीय सत्य/व्यवस्था) का निवास'।
            • इस समय के देवताओं में हरित, रोहित और सुमनस शामिल हैं।
            • यह रुद्र-सावर्णि मनु का युग है, जिसका अर्थ है शिव की ऊर्जा से संबंध।
            • ऋतधामा एक भयंकर योद्धा-इंद्र होंगे, जो पुरंदर के समान हैं लेकिन अधिक अनुशासित हैं।
            • उनके पास अपने प्राथमिक उपकरण के रूप में 'आग्नेयास्त्र' (अग्नि का हथियार) होगा।
            • उनकी सहायता के लिए भगवान विष्णु स्वधामा के रूप में प्रकट होंगे।
            • भौतिक और आध्यात्मिक दुनिया के बीच का अलगाव कम होने लगेगा।
            • ऋतधामा के बारे में भविष्यवाणी की गई है कि वे अराजकता के खिलाफ अंतिम महान युद्धों में देवताओं का नेतृत्व करेंगे।
            • उनका शासन ब्रह्मांड को उस क्रमिक विघटन के लिए तैयार करता है जो निकट आ रहा है।
        """.trimIndent()
    ),
    IndraDetail(
        id = 13,
        nameEn = "Divaspati (Lord of Light)",
        nameHi = "दिवस्पति (देव-सावर्णि मन्वंतर)",
        period = "Deva-Savarni Manvantara",
        era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = """
            • Divaspati will be the Indra of the thirteenth Manvantara.
            • His name translates to 'Lord of the Day' or 'Master of the Heavens'.
            • The Deva clans will be the Sutramas, Nirmohas, and Tattvadarshis.
            • This is the penultimate era of Brahma's day.
            • Divaspati will be a mystic Indra, focusing more on knowledge (Jnana) than ritual (Karma).
            • Lord Vishnu will incarnate as Yogeshwara to teach the final paths of Yoga.
            • The beings of this era will be naturally inclined towards silence and meditation.
            • Divaspati shines with the brilliance of a thousand suns, illuminating the darkest corners.
            • He will have the power to calm planetary disturbances merely by his gaze.
            • He prepares the souls of the universe for the final liberation before the end.
        """.trimIndent(),
        detailsHi = """
            • दिवस्पति तेरहवें मन्वंतर के इंद्र होंगे।
            • उनके नाम का अर्थ है 'दिन का स्वामी' या 'स्वर्ग का स्वामी'।
            • देव कुल सुत्राम, निर्मोह और तत्त्वदर्शी होंगे।
            • यह ब्रह्मा के दिन का उपंत्य (second to last) युग है।
            • दिवस्पति एक रहस्यवादी इंद्र होंगे, जो अनुष्ठान (कर्म) से अधिक ज्ञान (ज्ञान) पर ध्यान केंद्रित करेंगे।
            • भगवान विष्णु योग के अंतिम मार्गों को सिखाने के लिए योगेश्वर के रूप में अवतार लेंगे।
            • इस युग के प्राणी स्वाभाविक रूप से मौन और ध्यान की ओर झुकेंगे।
            • दिवस्पति एक हजार सूर्यों की चमक के साथ चमकते हैं, जो सबसे अंधेरे कोनों को रोशन करते हैं।
            • उनके पास केवल अपनी दृष्टि से ग्रहीय अशांति को शांत करने की शक्ति होगी।
            • वे अंत से पहले अंतिम मुक्ति के लिए ब्रह्मांड की आत्माओं को तैयार करते हैं।
        """.trimIndent()
    ),
    IndraDetail(
        id = 14,
        nameEn = "Shuchi (The Pure One)",
        nameHi = "शुचि (इंद्र-सावर्णि मन्वंतर)",
        period = "Indra-Savarni Manvantara",
        era = TimeEra.FUTURE,
        parents = "Unknown",
        detailsEn = """
            • Shuchi will be the fourteenth and final Indra of this Kalpa (Day of Brahma).
            • His name means 'The Pure', 'The Clean', or 'The Untainted'.
            • The Devas include the Pavitras and Chakshushas, named after purity.
            • As the Kalpa draws to a close (Pralaya), purity becomes the rarest and most valued attribute.
            • Shuchi has the difficult task of managing the dissolution of the Swarga Loka.
            • Lord Vishnu incarnates as Brihadbhanu to oversee the closing of the cosmic cycle.
            • Shuchi's rule is melancholy yet dignified; he is the captain going down with the ship.
            • He ensures that all worthy souls are transferred to the higher Lokas (Satya Loka) before destruction.
            • He washes away the accumulated sins of the Kalpa through his immense penance.
            • After his reign, the universe dissolves into the night of Brahma for rest.
        """.trimIndent(),
        detailsHi = """
            • शुचि इस कल्प (ब्रह्मा का दिन) के चौदहवें और अंतिम इंद्र होंगे।
            • उनके नाम का अर्थ है 'प पवित्र', 'स्वच्छ' या 'बेदाग'।
            • देवताओं में पवित्र और चाक्षुष शामिल हैं, जिनका नाम पवित्रता के नाम पर रखा गया है।
            • जैसे-जैसे कल्प समाप्त होता है (प्रलय), पवित्रता सबसे दुर्लभ और सबसे मूल्यवान गुण बन जाती है।
            • शुचि के पास स्वर्ग लोक के विघटन के प्रबंधन का कठिन कार्य है।
            • भगवान विष्णु ब्रह्मांडीय चक्र के समापन की देखरेख के लिए बृहदभानु के रूप में अवतार लेते हैं।
            • शुचि का शासन उदासी भरा लेकिन गरिमापूर्ण है; वे जहाज के साथ जाने वाले कप्तान हैं।
            • वे सुनिश्चित करते हैं कि विनाश से पहले सभी योग्य आत्माओं को उच्च लोकों (सत्य लोक) में स्थानांतरित कर दिया जाए।
            • वे अपनी विशाल तपस्या के माध्यम से कल्प के संचित पापों को धो डालते हैं।
            • उनके शासनकाल के बाद, ब्रह्मांड आराम के लिए ब्रह्मा की रात में विलीन हो जाता है।
        """.trimIndent()
    )
)

val allSwargas = listOf(
    SwargaEntry(
        id = 1,
        nameEn = "Amarāvatī",
        nameHi = "अमरावती",
        descEn = "The Eastern Capital of Lord Indra",
        punyaEn = "1. Showing extreme bravery and dying for a righteous cause.\n2. Performing the great Ashvamedha Yajna flawlessly.\n3. Ruling a kingdom with perfect justice and strength.\n4. Always speaking the absolute truth under pressure.\n5. Protecting refugees, women, and the weak.\n6. Providing immense wealth in charity to the worthy.\n7. Maintaining the sacred fires of the household.\n8. Honoring the Devatas with grand daily offerings.\n9. Conquering the internal enemies like lust and anger.\n10. Building grand temples and preserving ancient Dharma.",
        punyaHi = "१. अत्यधिक वीरता दिखाना और धर्म के लिए प्राण त्यागना।\n२. महान अश्वमेध यज्ञ का निर्दोष रूप से अनुष्ठान करना।\n३. पूर्ण न्याय और शक्ति के साथ राज्य पर शासन करना।\n४. दबाव में भी सदैव पूर्ण सत्य बोलना।\n५. शरणार्थियों, महिलाओं और कमजोरों की रक्षा करना।\n६. सुपात्रों को दान में अपार धन प्रदान करना।\n७. गृहस्थ जीवन की पवित्र अग्नि को प्रज्वलित रखना।\n८. भव्य दैनिक आहुतियों से देवताओं का सम्मान करना।\n९. काम और क्रोध जैसे आंतरिक शत्रुओं पर विजय प्राप्त करना।\n१०. भव्य मंदिरों का निर्माण और सनातन धर्म की रक्षा करना।",
        enjoymentEn = "1. Deep friendship and honor from Lord Indra himself.\n2. Drinking the pure celestial Amrita (Nectar).\n3. Watching the enchanting dances of Urvashi and Menaka.\n4. Listening to the magnificent music of the Gandharvas.\n5. Riding the magnificent white elephant, Airavata.\n6. Witnessing the divine horse, Uchhaishravas.\n7. Walking through golden palaces adorned with gems.\n8. Sitting in the grand Sudharma Assembly hall.\n9. Possessing a divine body free from sweat, fatigue, and age.\n10. Enjoying the everlasting fragrance of the Parijata tree.",
        enjoymentHi = "१. स्वयं देवराज इंद्र से गहरी मित्रता और सम्मान प्राप्त करना।\n२. शुद्ध दिव्य अमृत (अमरता का रस) का पान करना।\n३. उर्वशी और मेनका के मनमोहक नृत्यों को देखना।\n४. गंधर्वों का भव्य और मधुर संगीत सुनना।\n५. भव्य सफेद हाथी, ऐरावत की सवारी करना।\n६. दिव्य अश्व, उच्चैःश्रवा के प्रत्यक्ष दर्शन करना।\n७. रत्नों से जड़े सुनहरे महलों में निवास करना।\n८. भव्य सुधर्मा सभा भवन में सम्मानपूर्वक बैठना।\n९. पसीने, थकान और बुढ़ापे से मुक्त दिव्य शरीर प्राप्त करना।\n१०. पारिजात वृक्ष की शाश्वत सुगंध का आनंद लेना।"
    ),
    SwargaEntry(
        id = 2,
        nameEn = "Tejovatī",
        nameHi = "तेजोवती",
        descEn = "The South-Eastern Realm of Lord Agni",
        punyaEn = "1. Performing Agnihotra rituals every single day.\n2. Feeding guests before eating one's own meal.\n3. Distributing food grains during times of famine.\n4. Illuminating dark streets and temples with lamps.\n5. Maintaining absolute purity in thoughts and actions.\n6. Teaching the Vedas and Mantras to eager students.\n7. Burning one's own ego through severe austerities.\n8. Donating pure cow ghee for sacred fire sacrifices.\n9. Always speaking words that are warm and encouraging.\n10. Remaining loyal to vows of marriage and celibacy.",
        punyaHi = "१. प्रतिदिन बिना चूके अग्निहोत्र अनुष्ठान करना।\n२. अपना भोजन करने से पहले अतिथियों को भोजन कराना।\n३. अकाल के समय अन्न का बड़े पैमाने पर वितरण करना।\n४. अंधेरी सड़कों और मंदिरों को दीपों से रोशन करना।\n५. विचारों और कार्यों में पूर्ण पवित्रता बनाए रखना।\n६. उत्सुक छात्रों को वेद और मंत्रों की शिक्षा देना।\n७. कठोर तपस्या के माध्यम से अपने अहंकार को भस्म करना।\n८. पवित्र अग्नि यज्ञों के लिए शुद्ध गाय का घी दान करना।\n९. सदैव ऐसे शब्द बोलना जो मधुर और उत्साहवर्धक हों।\n१०. विवाह और ब्रह्मचर्य के व्रतों के प्रति निष्ठावान रहना।",
        enjoymentEn = "1. Living in a majestic city completely made of radiant gold.\n2. Acquiring a body that glows brilliantly like a flame.\n3. Absolute immunity to heat, burns, or physical pain.\n4. Direct communion with the fire god, Agni Deva.\n5. Witnessing cosmic fires that do not consume, but heal.\n6. Consuming divine offerings directly sent from Earth.\n7. Being surrounded by the brilliant Marut demigods.\n8. Deep spiritual warmth that eliminates all sorrow.\n9. Vision that can see through any darkness or illusion.\n10. Riding in celestial chariots drawn by crimson horses.",
        enjoymentHi = "१. पूरी तरह से चमकदार सोने से बने राजसी शहर में रहना।\n२. ऐसा शरीर प्राप्त करना जो ज्वाला की तरह चमकता हो।\n३. गर्मी, जलन या शारीरिक दर्द से पूर्ण मुक्ति।\n४. अग्नि देव के साथ सीधा और व्यक्तिगत संवाद।\n५. ऐसी लौकिक अग्नि देखना जो जलाती नहीं, बल्कि शांत करती है।\n६. पृथ्वी से भेजे गए दिव्य प्रसादों का सीधा सेवन करना।\n७. शानदार मरुत देवताओं से घिरे रहना।\n८. गहरी आध्यात्मिक गर्मी जो सभी दुखों को दूर करती है।\n९. ऐसी दृष्टि जो किसी भी अंधकार या भ्रम को भेद सके।\n१०. लाल घोड़ों द्वारा खींचे जाने वाले दिव्य रथों की सवारी करना।"
    ),
    SwargaEntry(
        id = 3,
        nameEn = "Saṃyamanī",
        nameHi = "संयमनी",
        descEn = "The Southern Realm of Lord Yama (Dharmaraja)",
        punyaEn = "1. Living a life of flawless honesty and strict Dharma.\n2. Administering unbiased justice without fearing the powerful.\n3. Giving water, food, and shoes to tired travelers.\n4. Fulfilling the final wishes of dying relatives.\n5. Protecting orphans and adopting abandoned children.\n6. Performing Shraddha rituals for one's ancestors.\n7. Forgiving those who have deeply wronged you.\n8. Keeping promises even at the cost of one's wealth.\n9. Punishing the wicked while protecting the innocent.\n10. Constantly remembering the temporary nature of life.",
        punyaHi = "१. निर्दोष ईमानदारी और कठोर धर्म का जीवन जीना।\n२. शक्तिशाली लोगों से डरे बिना निष्पक्ष न्याय करना।\n३. थके हुए यात्रियों को जल, भोजन और जूते दान करना।\n४. मरते हुए रिश्तेदारों की अंतिम इच्छाओं को पूरा करना।\n५. अनाथों की रक्षा करना और छोड़े गए बच्चों को अपनाना।\n६. अपने पूर्वजों के लिए विधिपूर्वक श्राद्ध कर्म करना।\n७. उन लोगों को क्षमा करना जिन्होंने आपका बहुत बुरा किया हो।\n८. अपने धन की कीमत पर भी किए गए वादों को निभाना।\n९. निर्दोषों की रक्षा करते हुए दुष्टों को दंडित करना।\n१०. जीवन की नश्वर प्रकृति को निरंतर याद रखना।",
        enjoymentEn = "1. Entering the peaceful, righteous side of Yama's realm.\n2. Being welcomed personally by Dharmaraja with great honor.\n3. Sitting on beautifully adorned thrones of justice.\n4. Listening to the holy chants of ancient sages.\n5. Enjoying the cool shade of massive, eternal trees.\n6. Reunion with righteous ancestors who arrived earlier.\n7. Complete freedom from the fear of death or judgment.\n8. Drinking from rivers of pure, sweet, cold water.\n9. Serving in the cosmic council of universal justice.\n10. A state of deep, undisturbed mental tranquility.",
        enjoymentHi = "१. यम के लोक के शांतिपूर्ण और धर्मनिष्ठ हिस्से में प्रवेश करना।\n२. स्वयं धर्मराज द्वारा बड़े सम्मान के साथ स्वागत किया जाना।\n३. न्याय के खूबसूरती से सजे हुए सिंहासनों पर बैठना।\n४. प्राचीन ऋषियों के पवित्र मंत्रोच्चार को सुनना।\n५. विशाल और शाश्वत वृक्षों की ठंडी छाया का आनंद लेना।\n६. पहले पहुंचे हुए धर्मनिष्ठ पूर्वजों के साथ पुनर्मिलन।\n७. मृत्यु या न्याय के भय से पूर्ण और शाश्वत मुक्ति।\n८. शुद्ध, मीठे और ठंडे पानी की नदियों से जल पीना।\n९. सार्वभौमिक न्याय की लौकिक परिषद में सेवा करना।\n१०. गहरी, निर्बाध मानसिक शांति की अवस्था का अनुभव करना।"
    ),
    SwargaEntry(
        id = 4,
        nameEn = "Śuddhavatī",
        nameHi = "शुद्धवती",
        descEn = "The Western Realm of Lord Varuna",
        punyaEn = "1. Digging large public wells, lakes, and water tanks.\n2. Never wasting or polluting natural water sources.\n3. Offering water to the sun and ancestors daily.\n4. Healing others through Ayurveda and natural herbs.\n5. Remaining calm and pure-hearted during crises.\n6. Protecting marine life and oceanic ecosystems.\n7. Bathing in sacred rivers during holy festivals.\n8. Treating all living beings with emotional empathy.\n9. Helping people recover from severe illnesses.\n10. Keeping the environment entirely clean and pure.",
        punyaHi = "१. सार्वजनिक कुओं, झीलों और पानी के टैंकों का निर्माण करना।\n२. प्राकृतिक जल स्रोतों को कभी बर्बाद या प्रदूषित न करना।\n३. प्रतिदिन सूर्य और पूर्वजों को जल (अर्घ्य) अर्पित करना।\n४. आयुर्वेद और प्राकृतिक जड़ी बूटियों से दूसरों को ठीक करना।\n५. संकट के दौरान शांत और शुद्ध हृदय वाला बने रहना।\n६. समुद्री जीवन और महासागरीय पारिस्थितिकी तंत्र की रक्षा करना।\n७. पवित्र त्योहारों के दौरान पवित्र नदियों में स्नान करना।\n८. सभी जीवित प्राणियों के साथ भावनात्मक सहानुभूति रखना।\n९. लोगों को गंभीर बीमारियों से उबरने में मदद करना।\n१०. पर्यावरण को पूरी तरह से स्वच्छ और शुद्ध रखना।",
        enjoymentEn = "1. Dwelling in magnificent palaces made of white pearls.\n2. Breathing cool, refreshing, and completely pure air.\n3. Swimming in celestial lakes filled with lotus flowers.\n4. Having a physical form that resembles a radiant water-drop.\n5. Deep emotional healing that erases all past traumas.\n6. Friendship with the Nagas and divine aquatic beings.\n7. Drinking the sweetest nectar that flows naturally.\n8. Enjoying the soft, soothing sound of eternal waves.\n9. Being blessed by Varuna, the Lord of Cosmic Order.\n10. Feeling completely weightless and eternally joyful.",
        enjoymentHi = "१. सफेद मोतियों से बने शानदार महलों में निवास करना।\n२. ठंडी, ताज़ा और पूरी तरह से शुद्ध हवा में सांस लेना।\n३. कमल के फूलों से भरी दिव्य झीलों में तैरना।\n४. ऐसा शारीरिक रूप होना जो पानी की चमकदार बूंद जैसा हो।\n५. गहरे भावनात्मक घावों का भरना जो सभी आघात मिटा दे।\n६. नागों और दिव्य जलीय जीवों के साथ मित्रता।\n७. प्राकृतिक रूप से बहने वाले सबसे मीठे अमृत का पान करना।\n८. शाश्वत लहरों की कोमल, सुखदायक ध्वनि का आनंद लेना।\n९. लौकिक व्यवस्था के स्वामी, वरुण देव का आशीर्वाद प्राप्त करना।\n१०. पूरी तरह से भारहीन और शाश्वत रूप से आनंदित महसूस करना।"
    ),
    SwargaEntry(
        id = 5,
        nameEn = "Gandhavatī",
        nameHi = "गन्धवती",
        descEn = "The North-Western Realm of Lord Vayu",
        punyaEn = "1. Practicing advanced Pranayama and breath control.\n2. Spreading pure and untainted spiritual knowledge.\n3. Planting vast gardens of fragrant flowers and herbs.\n4. Moving swiftly to help people in severe danger.\n5. Remaining completely detached from material wealth.\n6. Empowering others with physical and mental strength.\n7. Respecting the unseen forces of the natural world.\n8. Traveling far and wide to spread the message of Dharma.\n9. Remaining as free and unbound as the wind itself.\n10. Sustaining life by giving the gift of clean air.",
        punyaHi = "१. उन्नत प्राणायाम और श्वास नियंत्रण का अभ्यास करना।\n२. शुद्ध और निष्कलंक आध्यात्मिक ज्ञान का प्रसार करना।\n३. सुगंधित फूलों और जड़ी-बूटियों के विशाल बगीचे लगाना।\n४. गंभीर खतरे में पड़े लोगों की मदद के लिए तेजी से आगे बढ़ना।\n५. भौतिक संपदा से पूरी तरह से विरक्त (अनासक्त) रहना।\n६. दूसरों को शारीरिक और मानसिक शक्ति से सशक्त बनाना।\n७. प्राकृतिक दुनिया की अदृश्य शक्तियों का सम्मान करना।\n८. धर्म का संदेश फैलाने के लिए दूर-दूर तक यात्रा करना।\n९. स्वयं हवा की तरह स्वतंत्र और बंधनों से मुक्त रहना।\n१०. स्वच्छ हवा का उपहार देकर जीवन को बनाए रखना।",
        enjoymentEn = "1. Gaining the power of Levitation and unhindered flight.\n2. Enjoying a realm filled with the sweetest earthly scents.\n3. A body lighter than a feather but stronger than iron.\n4. Access to the mysterious powers of the Siddhas.\n5. Riding celestial chariots pulled by magical deer.\n6. The ability to travel anywhere in the universe instantly.\n7. Hearing the beautiful whispers of the celestial winds.\n8. Total absence of physical exhaustion or heavy lethargy.\n9. Companionship of Vayu Deva and powerful Maruts.\n10. A life of endless freedom, adventure, and cosmic joy.",
        enjoymentHi = "१. हवा में उड़ने (Levitation) और अबाधित उड़ान की शक्ति प्राप्त करना।\n२. सबसे मीठी लौकिक सुगंधों से भरे लोक का आनंद लेना।\n३. ऐसा शरीर जो पंख से हल्का लेकिन लोहे से ज्यादा मजबूत हो।\n४. सिद्धों की रहस्यमयी और जादुई शक्तियों तक पहुंच।\n५. जादुई हिरणों द्वारा खींचे जाने वाले दिव्य रथों की सवारी करना।\n६. ब्रह्मांड में कहीं भी तुरंत यात्रा करने की क्षमता प्राप्त होना।\n७. दिव्य हवाओं की खूबसूरत फुसफुसाहट और संगीत सुनना।\n८. शारीरिक थकावट या भारी सुस्ती की पूर्ण अनुपस्थिति।\n९. वायु देव और शक्तिशाली मरुतों की संगति प्राप्त करना।\n१०. अनंत स्वतंत्रता, रोमांच और लौकिक आनंद का जीवन जीना।"
    ),
    SwargaEntry(
        id = 6,
        nameEn = "Alakāpurī",
        nameHi = "अलकापुरी",
        descEn = "The Northern Capital of Lord Kubera",
        punyaEn = "1. Earning wealth through strictly honest and fair means.\n2. Utilizing vast riches for the welfare of the poor.\n3. Building temples, hospitals, and public schools.\n4. Paying workers fairly and treating them with respect.\n5. Protecting the natural treasures of the earth and mountains.\n6. Worshipping the Yakshas and guardian spirits of nature.\n7. Never showing arrogance or pride over one's bank balance.\n8. Secretly funding the marriages of impoverished girls.\n9. Supporting artists, sculptors, and classical musicians.\n10. Offering precious gems and gold to the deities.",
        punyaHi = "१. पूरी तरह से ईमानदार और निष्पक्ष साधनों से धन कमाना।\n२. गरीबों के कल्याण के लिए अपनी विशाल संपत्ति का उपयोग करना।\n३. मंदिरों, अस्पतालों और सार्वजनिक स्कूलों का निर्माण करना।\n४. श्रमिकों को उचित भुगतान करना और उनका सम्मान करना।\n५. पृथ्वी और पहाड़ों के प्राकृतिक खजाने की रक्षा करना।\n६. यक्षों और प्रकृति की रक्षक आत्माओं की पूजा करना।\n७. अपने बैंक बैलेंस पर कभी भी अहंकार या गर्व न दिखाना।\n८. गरीब लड़कियों के विवाह के लिए गुप्त रूप से धन देना।\n९. कलाकारों, मूर्तिकारों और शास्त्रीय संगीतकारों का समर्थन करना।\n१०. देवताओं को कीमती रत्न और सोना अर्पित करना।",
        enjoymentEn = "1. Residing in the most opulent city in the entire universe.\n2. Palaces constructed entirely of diamonds and rubies.\n3. Infinite wealth that never depletes or causes anxiety.\n4. Attending grand banquets hosted by Lord Kubera.\n5. Enjoying the beautiful songs of the Kinnara choirs.\n6. Gardens where leaves are emeralds and fruits are rubies.\n7. Being served by the mystical Yakshas and Yakshinis.\n8. Wearing divine jewelry that grants special abilities.\n9. Absolute security with no fear of thieves or loss.\n10. A life surrounded by ultimate aesthetic perfection.",
        enjoymentHi = "१. संपूर्ण ब्रह्मांड के सबसे भव्य और संपन्न शहर में निवास करना।\n२. पूरी तरह से हीरे और माणिक से निर्मित महलों में रहना।\n३. अनंत धन जो कभी कम नहीं होता या चिंता पैदा नहीं करता।\n४. भगवान कुबेर द्वारा आयोजित भव्य भोज में भाग लेना।\n५. किन्नर गायकों के सुंदर गीतों और संगीत का आनंद लेना।\n६. ऐसे बगीचे जहां पत्ते पन्ने के और फल माणिक के होते हैं।\n७. रहस्यमय यक्ष और यक्षिणियों द्वारा सेवा प्राप्त करना।\n८. ऐसे दिव्य आभूषण पहनना जो विशेष क्षमताएं प्रदान करते हैं।\n९. चोरों या नुकसान के किसी भी डर के बिना पूर्ण सुरक्षा।\n१०. परम सौंदर्यपूर्ण पूर्णता से घिरा हुआ जीवन जीना।"
    ),
    SwargaEntry(
        id = 7,
        nameEn = "Candra-Loka",
        nameHi = "चन्द्रलोक",
        descEn = "The Cool Realm of the Moon God",
        punyaEn = "1. Observing strict fasts on Purnima (Full Moon) and Ekadashi.\n2. Offering food, water, and respect to departed ancestors.\n3. Maintaining a calm mind and completely sweet behavior.\n4. Helping people who suffer from severe mental stress.\n5. Performing sacred rituals for family well-being.\n6. Nurturing plants and agricultural lands with love.\n7. Controlling the mind during emotionally volatile situations.\n8. Meditating deeply under the light of the full moon.\n9. Feeding Brahmins and the poor with milk and rice.\n10. Displaying motherly affection to all living beings.",
        punyaHi = "१. पूर्णिमा और एकादशी पर कठोर व्रत का पालन करना।\n२. दिवंगत पूर्वजों को भोजन, जल और सम्मान अर्पित करना।\n३. शांत मन और पूरी तरह से मधुर व्यवहार बनाए रखना।\n४. गंभीर मानसिक तनाव से जूझ रहे लोगों की मदद करना।\n५. पारिवारिक कल्याण के लिए पवित्र अनुष्ठान करना।\n६. प्यार से पौधों और कृषि भूमि का पोषण करना।\n७. भावनात्मक रूप से अस्थिर स्थितियों के दौरान मन को नियंत्रित करना।\n८. पूर्णिमा की रोशनी के नीचे गहराई से ध्यान करना।\n९. ब्राह्मणों और गरीबों को दूध और चावल (खीर) खिलाना।\n१०. सभी जीवित प्राणियों के प्रति मातृ स्नेह प्रदर्शित करना।",
        enjoymentEn = "1. Drinking the refreshing and mystical 'Soma' juice.\n2. Enjoying cooling breezes that heal all mental wounds.\n3. A life of soft sensory delight and high artistic joy.\n4. Being constantly surrounded by the 27 Nakshatras (Stars).\n5. Living in beautiful palaces made of pure silver.\n6. Bathing in the soft, eternal, and soothing moonlight.\n7. Absolute removal of all depression, anxiety, and grief.\n8. Increased intuitive powers and poetic inspiration.\n9. A beautiful, glowing body with a magnetic aura.\n10. Experiencing the gentle, rhythmic cycles of the cosmos.",
        enjoymentHi = "१. ताज़गी देने वाले और रहस्यमय 'सोम' रस का पान करना।\n२. शीतल हवाओं का आनंद लेना जो सभी मानसिक घावों को भर देती हैं।\n३. कोमल इंद्रिय सुख और उच्च कलात्मक आनंद का जीवन।\n४. लगातार २७ नक्षत्रों (तारों) से घिरे रहना।\n५. शुद्ध चांदी से बने सुंदर महलों में निवास करना।\n६. कोमल, शाश्वत और सुखदायक चांदनी में स्नान करना।\n७. सभी अवसाद, चिंता और दुःख का पूर्ण निवारण।\n८. बढ़ी हुई सहज ज्ञान युक्त शक्तियाँ और काव्यात्मक प्रेरणा।\n९. चुंबकीय आभा के साथ एक सुंदर, चमकता हुआ शरीर।\n१०. ब्रह्मांड के कोमल, लयबद्ध चक्रों का अनुभव करना।"
    ),
    SwargaEntry(
        id = 8,
        nameEn = "Sūrya-Loka",
        nameHi = "सूर्यलोक",
        descEn = "The Radiant Realm of the Sun God",
        punyaEn = "1. Offering Arghya (sacred water) to the Sun every morning.\n2. Chanting the 'Aditya Hridayam' Stotra with devotion.\n3. Helping the blind regain their eyesight or providing care.\n4. Leading an incredibly disciplined, punctual, and active life.\n5. Spreading the light of true education to the ignorant.\n6. Never stealing or taking credit for another's hard work.\n7. Keeping the body fit through the practice of Surya Namaskar.\n8. Acting as an impartial judge in community disputes.\n9. Remaining brave and steadfast during the darkest times.\n10. Worshiping the supreme light of consciousness.",
        punyaHi = "१. प्रतिदिन सुबह सूर्य को अर्घ्य (पवित्र जल) अर्पित करना।\n२. भक्ति के साथ 'आदित्य हृदयम' स्तोत्र का पाठ करना।\n३. दृष्टिहीनों को उनकी दृष्टि वापस पाने में या देखभाल में मदद करना।\n४. अविश्वसनीय रूप से अनुशासित, समयनिष्ठ और सक्रिय जीवन जीना।\n५. अज्ञानियों तक सच्ची शिक्षा का प्रकाश फैलाना।\n६. किसी दूसरे की कड़ी मेहनत का श्रेय कभी न लेना या चोरी न करना।\n७. सूर्य नमस्कार के अभ्यास से शरीर को स्वस्थ रखना।\n८. सामुदायिक विवादों में निष्पक्ष न्यायाधीश के रूप में कार्य करना।\n९. सबसे बुरे समय में भी बहादुर और दृढ़ रहना।\n१०. चेतना के परम प्रकाश की पूजा करना।",
        enjoymentEn = "1. Possessing a body that glows with the golden light of Surya.\n2. Riding in the majestic seven-horsed celestial chariot.\n3. Perfect, indestructible health and the removal of all darkness.\n4. Gaining wisdom that can easily see through the three times.\n5. Receiving immense honor among the 'Adityas' (Sun Gods).\n6. The ability to grant life and energy to lower realms.\n7. Absolute clarity of thought with zero confusion.\n8. Never experiencing lethargy, sleepiness, or physical fatigue.\n9. Sight that spans across galaxies and dimensions.\n10. Experiencing the pure, fiery essence of cosmic truth.",
        enjoymentHi = "१. ऐसा शरीर धारण करना जो सूर्य की सुनहरी रोशनी से चमकता हो।\n२. सात घोड़ों वाले राजसी दिव्य रथ की सवारी करना।\n३. पूर्ण, अविनाशी स्वास्थ्य और सभी प्रकार के अंधकार का नाश।\n४. ऐसा ज्ञान प्राप्त करना जो तीनों कालों को आसानी से देख सके।\n५. 'आदित्य' (सूर्य देवों) के बीच अपार सम्मान प्राप्त करना।\n६. निचले लोकों को जीवन और ऊर्जा प्रदान करने की क्षमता।\n७. शून्य भ्रम के साथ विचारों की पूर्ण स्पष्टता।\n८. सुस्ती, नींद या शारीरिक थकान का कभी अनुभव न करना।\n९. ऐसी दृष्टि जो आकाशगंगाओं और आयामों के पार देख सके।\n१०. लौकिक सत्य के सत्य का अनुभव करना।"
    ),
    SwargaEntry(
        id = 9,
        nameEn = "Gandharva-Loka",
        nameHi = "गन्धर्व लोक",
        descEn = "The Realm of Celestial Musicians",
        punyaEn = "1. Dedicating one's life to the mastery of classical music.\n2. Using art, dance, and poetry strictly to glorify the Divine.\n3. Teaching musical arts to students without charging fees.\n4. Preserving the ancient Ragas and traditional instruments.\n5. Maintaining a heart full of romance, joy, and pure aesthetics.\n6. Respecting the Gurus of the Gandharva Veda immensely.\n7. Never using art to promote vulgarity or societal degradation.\n8. Entertaining the sick and sorrowful to ease their pain.\n9. Developing a voice that speaks only sweet and kind words.\n10. Worshipping Goddess Saraswati with daily devotion.",
        punyaHi = "१. अपना जीवन शास्त्रीय संगीत की महारत के लिए समर्पित करना।\n२. कला, नृत्य और कविता का उपयोग केवल ईश्वर की महिमा के लिए करना।\n३. छात्रों को बिना शुल्क लिए संगीत कला सिखाना।\n४. प्राचीन रागों और पारंपरिक वाद्ययंत्रों का संरक्षण करना।\n५. रोमांस, खुशी और शुद्ध सौंदर्यशास्त्र से भरा दिल बनाए रखना।\n६. गंधर्व वेद के गुरुओं का अत्यधिक सम्मान करना।\n७. अश्लीलता या सामाजिक पतन को बढ़ावा देने के लिए कला का उपयोग न करना।\n८. बीमार और दुखी लोगों का दर्द कम करने के लिए उनका मनोरंजन करना।\n९. ऐसी आवाज़ विकसित करना जो केवल मीठे और दयालु शब्द बोले।\n१०. दैनिक भक्ति के साथ देवी सरस्वती की पूजा करना।",
        enjoymentEn = "1. Listening to the finest, most intricate celestial music.\n2. Writing, singing, and reciting flawless divine poetry.\n3. Being constantly surrounded by unmatched artistic beauty.\n4. Complete freedom to explore the universe musically.\n5. Refined intellectual pleasures and aesthetic satisfaction.\n6. Companionship of the most beautiful Apsaras and singers.\n7. Instruments that play themselves through mere thought.\n8. Voices that never tire and hold infinite melodic range.\n9. A life filled entirely with celebrations and grand festivals.\n10. Existing in a state of continuous, rhythmic bliss.",
        enjoymentHi = "१. बेहतरीन, सबसे जटिल दिव्य संगीत सुनना।\n२. निर्दोष दिव्य कविता लिखना, गाना और सुनाना।\n३. बेजोड़ कलात्मक सौंदर्य से लगातार घिरे रहना।\n४. संगीत के माध्यम से ब्रह्मांड का पता लगाने की पूर्ण स्वतंत्रता।\n५. परिष्कृत बौद्धिक सुख और सौंदर्य संबंधी संतुष्टि।\n६. सबसे खूबसूरत अप्सराओं और गायकों की संगति।\n७. ऐसे वाद्ययंत्र जो मात्र विचार से खुद बजने लगते हैं।\n८. ऐसी आवाज़ें जो कभी नहीं थकतीं और अनंत सुरीली होती हैं।\n९. पूरी तरह से समारोहों और भव्य त्योहारों से भरा जीवन।\n१०. निरंतर, लयबद्ध आनंद की स्थिति में मौजूद रहना।"
    ),
    SwargaEntry(
        id = 10,
        nameEn = "Pitṛ-Loka",
        nameHi = "पितृ लोक",
        descEn = "The Sacred Realm of the Ancestors",
        punyaEn = "1. Supreme devotion to parents (Matru-Pitru Bhakti).\n2. Performing Shraddha ceremonies with pure intentions.\n3. Respecting the entire family lineage and all elders.\n4. Fulfilling the uncompleted positive wishes of parents.\n5. Caring for the elderly and abandoned in society.\n6. Maintaining the cultural traditions passed down generations.\n7. Never insulting or ignoring the advice of wise grandparents.\n8. Keeping the family united and resolving old disputes.\n9. Donating food in the name of the departed souls.\n10. Passing down strong moral values to the next generation.",
        punyaHi = "१. माता-पिता के प्रति सर्वोच्च भक्ति (मातृ-पितृ भक्ति)।\n२. शुद्ध इरादों के साथ श्राद्ध कर्म और तर्पण करना।\n३. पूरे पारिवारिक वंश और सभी बुजुर्गों का सम्मान करना।\n४. माता-पिता की अधूरी सकारात्मक इच्छाओं को पूरा करना।\n५. समाज में बुजुर्गों और बेसहारा लोगों की देखभाल करना।\n६. पीढ़ियों से चली आ रही सांस्कृतिक परंपराओं को बनाए रखना।\n७. बुद्धिमान दादा-दादी की सलाह का कभी अपमान या अनदेखी न करना।\n८. परिवार को एकजुट रखना और पुराने विवादों को सुलझाना।\n९. दिवंगत आत्माओं के नाम पर अन्न दान करना।\n१०. अगली पीढ़ी को मजबूत नैतिक मूल्य सौंपना।",
        enjoymentEn = "1. Joyous reunion with all loved ancestors and family members.\n2. Experiencing deep emotional peace and absolute safety.\n3. Receiving continuous blessings from the ancient Pitrs.\n4. A complete absence of family conflicts, stress, or sorrow.\n5. Serving as guardian angels for the living lineage on Earth.\n6. Dwelling in a realm bathed in a soft, twilight-like glow.\n7. Enjoying the ethereal essence of food offered during Shraddha.\n8. Perfect harmony and mutual respect among all residents.\n9. Honoring the great progenitor, Lord Aryaman.\n10. Watching one's descendants thrive and practice Dharma.",
        enjoymentHi = "१. सभी प्रिय पूर्वजों और परिवार के सदस्यों के साथ आनंदमय पुनर्मिलन।\n२. गहरी भावनात्मक शांति और पूर्ण सुरक्षा का अनुभव करना।\n३. प्राचीन पितरों से निरंतर आशीर्वाद प्राप्त करना।\n४. पारिवारिक कलह, तनाव या दुख की पूर्ण अनुपस्थिति।\n५. पृथ्वी पर जीवित वंश के लिए रक्षक देवदूत के रूप में कार्य करना।\n६. एक नरम, गोधूलि जैसी चमक से नहाए हुए लोक में निवास करना।\n७. श्राद्ध के दौरान चढ़ाए गए भोजन के सूक्ष्म सार का आनंद लेना।\n८. सभी निवासियों के बीच पूर्ण सद्भाव और आपसी सम्मान।\n९. महान पूर्वज, भगवान अर्यमा का सम्मान करना।\n१०. अपने वंशजों को फलते-फूलते और धर्म का पालन करते हुए देखना।"
    )
)

// =====================================================
// 3. UNIFIED UI SCREENS
// =====================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwargaMainScreen(navController: NavController? = null) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedSwarg by remember { mutableStateOf<SwargaEntry?>(null) }
    val tabs = listOf("Realms", "Indras")

    BackHandler(enabled = selectedSwarg != null || selectedTab == 1) {
        if (selectedSwarg != null) selectedSwarg = null else selectedTab = 0
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = if (selectedSwarg != null) selectedSwarg!!.nameEn else "Swarga Loka",
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (selectedSwarg == null) {
                                Text(
                                    text = "The Heavenly Dimensions",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    },
                    navigationIcon = {
                        if (selectedSwarg != null) {
                            IconButton(onClick = { selectedSwarg = null }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.primary)
                            }
                        } else {
                            IconButton(onClick = {}) {
                                Icon(Icons.Default.Cloud, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
                if (selectedSwarg == null) {
                    TabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        tabs.forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                text = { Text(title, fontWeight = FontWeight.Bold) }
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
                .background(MaterialTheme.colorScheme.background)
        ) {
            AnimatedContent(
                targetState = selectedTab to selectedSwarg,
                label = "TabTransition"
            ) { (tab, swarg) ->
                when {
                    tab == 0 && swarg != null -> SwargDetailView(swarg)
                    tab == 0 -> SwargList { selectedSwarg = it }
                    else -> IndraListScreen()
                }
            }
        }
    }
}

@Composable
fun SwargList(onItemClick: (SwargaEntry) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(allSwargas) { swarg ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onItemClick(swarg) }
                    .shadow(4.dp, RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${swarg.id}",
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f)) {
                        Text(
                            text = swarg.nameEn,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = swarg.nameHi,
                            color = MaterialTheme.colorScheme.primary,
                            fontSize = 14.sp
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun SwargDetailView(swarg: SwargaEntry) {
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
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = swarg.nameHi,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(24.dp))
        DetailedSectionCard(
            title = "PUṆYA: REQUIRED DEEDS",
            icon = Icons.Default.HistoryEdu,
            textEn = swarg.punyaEn,
            textHi = swarg.punyaHi,
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(16.dp))
        DetailedSectionCard(
            title = "ENJOYMENT & BLESSINGS",
            icon = Icons.Default.Diamond,
            textEn = swarg.enjoymentEn,
            textHi = swarg.enjoymentHi,
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
fun DetailedSectionCard(title: String, icon: ImageVector, textEn: String, textHi: String, tint: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = tint)
                Spacer(Modifier.width(8.dp))
                Text(text = title, fontWeight = FontWeight.Bold, color = tint)
            }
            HorizontalDivider(Modifier.padding(vertical = 12.dp))
            Text(
                text = textEn,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 24.sp
            )
            Spacer(Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Text(
                    text = textHi,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 24.sp
                )
            }
        }
    }
}

@Composable
fun IndraListScreen() {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(
                    Modifier
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.colorScheme.tertiary
                                )
                            )
                        )
                        .padding(24.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary)
                            Spacer(Modifier.width(12.dp))
                            Text(
                                text = "The Throne of Indra",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "Indra is a title held by 14 different souls across one Kalpa.",
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                        )
                    }
                }
            }
        }

        items(indraList) { indra ->
            ExpandableIndraCard(indra)
        }

        item {
            Text(
                text = "End of Kalpa",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun ExpandableIndraCard(indra: IndraDetail) {
    var expanded by remember { mutableStateOf(false) }
    val eraColor = when (indra.era) {
        TimeEra.PAST -> MaterialTheme.colorScheme.outline
        TimeEra.PRESENT -> MaterialTheme.colorScheme.primary
        TimeEra.FUTURE -> MaterialTheme.colorScheme.tertiary
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .shadow(4.dp, RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Surface(
                    shape = CircleShape,
                    color = eraColor.copy(alpha = 0.1f),
                    modifier = Modifier.size(50.dp),
                    border = BorderStroke(1.dp, eraColor)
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
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = indra.nameHi,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (expanded) {
                Spacer(Modifier.height(16.dp))
                HorizontalDivider()
                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Parents: ${indra.parents}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(8.dp))

                Text(
                    text = indra.detailsEn,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp
                )
                Spacer(Modifier.height(12.dp))

                Text(
                    text = indra.detailsHi,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp
                )
            }
        }
    }
}