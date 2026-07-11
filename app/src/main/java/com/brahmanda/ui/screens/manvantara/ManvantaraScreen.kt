package com.brahmanda.ui.screens.manvantara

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
// 1. THEME & COLORS (Solar/Time Theme)
// =====================================================

private val SolarAmber = Color(0xFFFF6F00) // Sun color
private val CosmicBlue = Color(0xFF1A237E) // Space/Vishnu color
private val FutureGreen = Color(0xFF2E7D32)
private val PastGrey = Color(0xFF616161)
private val TextWhite = Color(0xFFFAFAFA)
private val CardBg = Color(0xFFFDFBF7) // Warm paper tone

// =====================================================
// 2. DATA MODELS
// =====================================================

enum class EraStatus { PAST, PRESENT, FUTURE }

data class ManvantaraEntry(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val status: EraStatus,
    val parents: String,
    val avatar: String, // Vishnu's Avatar
    val indra: String,  // The King of Gods
    val detailsEn: String,
    val detailsHi: String
)

// =====================================================
// 3. REPOSITORY (ALL 14 MANUS - DETAILED)
// =====================================================

private val manvantaraList = listOf(
    // --- 1. SVAYAMBHUVA ---
    ManvantaraEntry(
        id = 1,
        nameEn = "Svayambhuva Manu",
        nameHi = "स्वायम्भुव मनु",
        status = EraStatus.PAST,
        parents = "Lord Brahma & Goddess Shatarupa",
        avatar = "Yajna (Yagya-pati)",
        indra = "Yajna (Vishnu Incarnate)",
        detailsEn = """
            • Svayambhuva was the very first Manu, born directly from the mind (Svayam-bhu) of Lord Brahma.
            • He is the progenitor of the human race and the grandfather of the great devotee Dhruva Maharaja.
            • During his reign, Lord Vishnu appeared as the Avatar named 'Yajna' to establish the ritual of sacrifice.
            • He had two famous daughters: Akuti (married to Ruchi) and Devahuti (married to Kardama Muni).
            • Through Devahuti, the Kapila Avatar (founder of Sankhya philosophy) appeared.
            • This era saw the first organization of the universe, dividing society into Varnas and Ashramas.
            • It was a time of absolute purity where the divide between humans and celestials was minimal.
            • Svayambhuva Manu personally ruled the earth for thousands of years before retiring to the forest (Vanaprastha).
            • His lineage includes great kings like Priyavrata and Uttanapada.
            • He set the first code of conduct (Manu-Smriti root) for civilized life.
        """.trimIndent(),
        detailsHi = """
            • स्वायम्भुव सबसे पहले मनु थे, जो भगवान ब्रह्मा के मन (स्वयंभू) से सीधे प्रकट हुए थे।
            • वे मानव जाति के आदि पूर्वज और महान भक्त ध्रुव महाराज के दादा हैं।
            • उनके शासनकाल में, भगवान विष्णु यज्ञ की विधि स्थापित करने के लिए 'यज्ञ' नामक अवतार के रूप में प्रकट हुए।
            • उनकी दो प्रसिद्ध पुत्रियाँ थीं: आकूति (रुचि से विवाहित) और देवहूति (कर्दम मुनि से विवाहित)।
            • देवहूति के माध्यम से, कपिल अवतार (सांख्य दर्शन के संस्थापक) प्रकट हुए।
            • इस युग में ब्रह्मांड का पहला संगठन देखा गया, जिसने समाज को वर्णों और आश्रमों में विभाजित किया।
            • यह पूर्ण पवित्रता का समय था जहाँ मनुष्यों और देवताओं के बीच का अंतर न्यूनतम था।
            • वन (वानप्रस्थ) में जाने से पहले स्वायम्भुव मनु ने हजारों वर्षों तक व्यक्तिगत रूप से पृथ्वी पर शासन किया।
            • उनके वंश में प्रियव्रत और उत्तानपाद जैसे महान राजा शामिल हैं।
            • उन्होंने सभ्य जीवन के लिए आचार संहिता (मनु-स्मृति का मूल) निर्धारित की।
        """.trimIndent()
    ),

    // --- 2. SVAROCISHA ---
    ManvantaraEntry(
        id = 2,
        nameEn = "Svarocisha Manu",
        nameHi = "स्वारोचिष मनु",
        status = EraStatus.PAST,
        parents = "Agni (Fire God) & Swaha",
        avatar = "Vibhu",
        indra = "Rocana",
        detailsEn = """
            • Svarocisha Manu was the son of Agni, the Fire God, making his lineage incredibly radiant.
            • During his Manvantara, Lord Vishnu appeared as the Avatar named 'Vibhu'.
            • Vibhu remained a celibate (Brahmachari) and instructed 88,000 sages in the vow of celibacy.
            • The Indra of this period was Rocana, who was known for his brilliant foresight.
            • The main Devas were the Tushitas, who were extremely pious and dedicated to Vedic chanting.
            • Key sages (Saptarishis) included Urja and Stambha.
            • Legend says that a King named Dyumat cured his subjects of all diseases during this time.
            • It was an era where the mastery over fire and energy was perfected by humanity.
            • Svarocisha is often depicted with a golden aura, symbolizing his fiery origin.
            • The texts describe this period as one of great expansion of the material worlds.
        """.trimIndent(),
        detailsHi = """
            • स्वारोचिष मनु अग्नि देव के पुत्र थे, जिससे उनका वंश अत्यंत तेजस्वी था।
            • उनके मन्वंतर के दौरान, भगवान विष्णु 'विभु' नामक अवतार के रूप में प्रकट हुए।
            • विभु ने ब्रह्मचारी रहकर ८८,००० ऋषियों को ब्रह्मचर्य व्रत की शिक्षा दी।
            • इस काल के इंद्र रोचन थे, जो अपनी शानदार दूरदर्शिता के लिए जाने जाते थे।
            • मुख्य देवता तुषित थे, जो अत्यंत पवित्र थे और वैदिक मंत्रोच्चार के प्रति समर्पित थे।
            • प्रमुख ऋषियों (सप्तर्षि) में ऊर्जा और स्तम्भ शामिल थे।
            • किंवदंती है कि द्युमत नामक राजा ने इस समय अपनी प्रजा को सभी रोगों से मुक्त कर दिया था।
            • यह एक ऐसा युग था जहाँ मानवता द्वारा अग्नि और ऊर्जा पर महारत हासिल की गई थी।
            • स्वारोचिष को अक्सर सुनहरी आभा के साथ चित्रित किया जाता है, जो उनकी अग्निमय उत्पत्ति का प्रतीक है।
            • ग्रंथ इस काल को भौतिक लोकों के महान विस्तार के रूप में वर्णित करते हैं।
        """.trimIndent()
    ),

    // --- 3. UTTAMA ---
    ManvantaraEntry(
        id = 3,
        nameEn = "Uttama Manu",
        nameHi = "उत्तम मनु",
        status = EraStatus.PAST,
        parents = "King Priyavrata & Barhismati",
        avatar = "Satyasena",
        indra = "Satyajit",
        detailsEn = """
            • Uttama Manu was the son of King Priyavrata (son of the first Manu), maintaining the royal bloodline.
            • In this epoch, the Supreme Lord appeared as 'Satyasena' along with the Satyavrata demigods.
            • Satyasena killed the distinct Yakshas and Rakshasas who were tormenting the innocent.
            • The Indra was Satyajit, known for never speaking a lie, which made his rule remarkably stable.
            • The seven sages were the sons of Vasishtha, known as the Vasisthas.
            • This era focused heavily on the principle of 'Satya' (Truth) as the highest Dharma.
            • There were no thieves or cheats during the reign of Uttama Manu.
            • It is said that humanity developed the ability to communicate with animals during this time.
            • The connection between the earthly realm and the Pitru Loka (Ancestors) was established here.
            • Uttama Manu's sons, such as Pavana and Srinjaya, became great kings.
        """.trimIndent(),
        detailsHi = """
            • उत्तम मनु राजा प्रियव्रत (प्रथम मनु के पुत्र) के पुत्र थे, जिन्होंने शाही वंश को बनाए रखा।
            • इस युग में, परमेश्वर सत्यव्रत देवताओं के साथ 'सत्यसेन' के रूप में प्रकट हुए।
            • सत्यसेन ने उन दुष्ट यक्षों और राक्षसों का वध किया जो निर्दोषों को सता रहे थे।
            • इंद्र सत्यजित थे, जो कभी झूठ न बोलने के लिए जाने जाते थे, जिससे उनका शासन उल्लेखनीय रूप से स्थिर रहा।
            • सात ऋषि वशिष्ठ के पुत्र थे, जिन्हें वासिष्ठ के नाम से जाना जाता था।
            • इस युग ने सर्वोच्च धर्म के रूप में 'सत्य' के सिद्धांत पर बहुत जोर दिया।
            • उत्तम मनु के शासनकाल में कोई चोर या धोखेबाज नहीं था।
            • कहा जाता है कि इस समय मानवता ने जानवरों के साथ संवाद करने की क्षमता विकसित कर ली थी।
            • पृथ्वी लोक और पितृ लोक (पूर्वजों) के बीच संबंध यहाँ स्थापित किया गया था।
            • उत्तम मनु के पुत्र, जैसे पवन और सृंजय, महान राजा बने।
        """.trimIndent()
    ),

    // --- 4. TAMASA ---
    ManvantaraEntry(
        id = 4,
        nameEn = "Tamasa Manu",
        nameHi = "तामस मनु",
        status = EraStatus.PAST,
        parents = "King Priyavrata & Barhismati",
        avatar = "Hari (Gajendra-Moksha)",
        indra = "Trishikha",
        detailsEn = """
            • Tamasa Manu was the younger brother of Uttama Manu.
            • The most significant event of this Manvantara was the liberation of the Elephant King, Gajendra.
            • Lord Vishnu appeared as 'Hari' (on Garuda) to save Gajendra from the crocodile demon in the Trikuta mountain lake.
            • This event (Gajendra Moksha) teaches the power of total surrender (Saranagati) to God.
            • The Indra was Trishikha, and the demigods were known as the Satyas, Haris, and Viras.
            • The Saptarishis included the great Jyotirdhama.
            • Though named 'Tamasa' (darkness), his reign destroyed the darkness of ignorance through devotion.
            • Many aquatic life forms and species were classified during this period.
            • The detailed worship of Vishnu using flowers and water originated in this era.
            • Tamasa Manu had ten sons, led by Prithu, who were all mighty warriors.
        """.trimIndent(),
        detailsHi = """
            • तामस मनु उत्तम मनु के छोटे भाई थे।
            • इस मन्वंतर की सबसे महत्वपूर्ण घटना गजराज, गजेंद्र की मुक्ति थी।
            • त्रिकूट पर्वत की झील में मगरमच्छ राक्षस से गजेंद्र को बचाने के लिए भगवान विष्णु 'हरि' (गरुड़ पर) के रूप में प्रकट हुए।
            • यह घटना (गजेंद्र मोक्ष) भगवान के प्रति पूर्ण समर्पण (शरणागति) की शक्ति सिखाती है।
            • इंद्र त्रिशिख थे, और देवताओं को सत्य, हरि और वीर के रूप में जाना जाता था।
            • सप्तर्षियों में महान ज्योतिर्धामा शामिल थे।
            • यद्यपि उनका नाम 'तामस' (अंधकार) था, लेकिन उनके शासनकाल ने भक्ति के माध्यम से अज्ञान के अंधकार को नष्ट कर दिया।
            • इस अवधि के दौरान कई जलीय जीवन रूपों और प्रजातियों को वर्गीकृत किया गया था।
            • फूलों और जल का उपयोग करके विष्णु की विस्तृत पूजा इसी युग में शुरू हुई।
            • तामस मनु के दस पुत्र थे, जिनका नेतृत्व पृथु ने किया, जो सभी शक्तिशाली योद्धा थे।
        """.trimIndent()
    ),

    // --- 5. RAIVATA ---
    ManvantaraEntry(
        id = 5,
        nameEn = "Raivata Manu",
        nameHi = "रैवत मनु",
        status = EraStatus.PAST,
        parents = "Twin brother of Tamasa",
        avatar = "Vaikuntha",
        indra = "Vibhu",
        detailsEn = """
            • Raivata Manu was the twin brother of Tamasa Manu.
            • In this era, Lord Vishnu appeared as the Avatar 'Vaikuntha', born to Shubhra and Vikuntha.
            • At the request of Goddess Lakshmi, He created a separate planet called Vaikuntha within this universe.
            • This serves as a shadow or embassy of the eternal spiritual world for devotees to see.
            • The Indra was Vibhu, and the main demigods were the Bhutarayas.
            • The Saptarishis included Hirannyaroma and Vedashri.
            • Raivata Manu is known for establishing the strict laws of Karma and retribution.
            • It was a period of intense austerity where kings often retired early to perform Tapasya.
            • The science of astronomy saw significant advancements under Raivata's patronage.
            • His sons, such as Arjuna and Bali (different from Mahabali), ruled with iron fists.
        """.trimIndent(),
        detailsHi = """
            • रैवत मनु तामस मनु के जुड़वां भाई थे।
            • इस युग में, भगवान विष्णु शुभ्रा और विकुंठा के घर 'वैकुंठ' अवतार के रूप में प्रकट हुए।
            • देवी लक्ष्मी के अनुरोध पर, उन्होंने इस ब्रह्मांड के भीतर वैकुंठ नामक एक अलग लोक का निर्माण किया।
            • यह भक्तों के दर्शन के लिए शाश्वत आध्यात्मिक दुनिया की परछाई या दूतावास के रूप में कार्य करता है।
            • इंद्र विभु थे, और मुख्य देवता भृतराय थे।
            • सप्तर्षियों में हिरण्यरोमा और वेदश्री शामिल थे।
            • रैवत मनु कर्म और प्रतिशोध के कठोर नियमों को स्थापित करने के लिए जाने जाते हैं।
            • यह कठोर तपस्या का काल था जहाँ राजा अक्सर तपस्या करने के लिए जल्दी सेवानिवृत्त हो जाते थे।
            • रैवत के संरक्षण में खगोल विज्ञान के विज्ञान में महत्वपूर्ण प्रगति हुई।
            • अर्जुन और बलि (महाबलि से अलग) जैसे उनके पुत्रों ने कठोरता से शासन किया।
        """.trimIndent()
    ),

    // --- 6. CHAKSHUSHA ---
    ManvantaraEntry(
        id = 6,
        nameEn = "Chakshusha Manu",
        nameHi = "चाक्षुष मनु",
        status = EraStatus.PAST,
        parents = "Son of Chakshu",
        avatar = "Ajita (Kurma & Mohini)",
        indra = "Manojava",
        detailsEn = """
            • This is the Manvantara immediately preceding our current one.
            • The most cosmic event, the Churning of the Ocean (Samudra Manthan), occurred here.
            • Lord Vishnu appeared as 'Ajita' to support the mountain Mandara and as 'Kurma' (Tortoise).
            • He also took the enchanting form of 'Mohini-Murti' to distribute the nectar to the Devas.
            • Lord Shiva drank the Halahala poison during this time, earning the name Nilakantha.
            • The Indra was Manojava, and the Devas regained their lost immortality and splendor.
            • King Prithu (an empowered incarnation) leveled the earth and introduced agriculture.
            • The Prachetas performed great penances emerging from the water during this time.
            • It was a transitionary period marked by chaos followed by divine restoration.
            • The famous devotee Prahlada Maharaja lived during the early part of this era.
        """.trimIndent(),
        detailsHi = """
            • यह हमारे वर्तमान मन्वंतर से ठीक पहले का मन्वंतर है।
            • सबसे बड़ी ब्रह्मांडीय घटना, समुद्र मंथन, यहीं हुई थी।
            • भगवान विष्णु मंदराचल पर्वत को सहारा देने के लिए 'अजित' और 'कूर्म' (कछुआ) के रूप में प्रकट हुए।
            • उन्होंने देवताओं को अमृत बांटने के लिए 'मोहिनी-मूर्ति' का मोहक रूप भी धारण किया।
            • इसी समय भगवान शिव ने हलाहल विष पिया था, जिससे उनका नाम नीलकंठ पड़ा।
            • इंद्र मनोजव थे, और देवताओं ने अपनी खोई हुई अमरता और वैभव पुनः प्राप्त किया।
            • राजा पृथु (एक शक्तिवेष अवतार) ने पृथ्वी को समतल किया और कृषि की शुरुआत की।
            • प्रचेताओं ने इसी समय जल से निकलकर महान तपस्या की थी।
            • यह एक संक्रमणकालीन दौर था जिसमें पहले अराजकता और फिर दैवीय बहाली हुई।
            • प्रसिद्ध भक्त प्रह्लाद महाराज इस युग के प्रारंभिक भाग में रहे थे।
        """.trimIndent()
    ),

    // --- 7. VAIVASVATA (CURRENT) ---
    ManvantaraEntry(
        id = 7,
        nameEn = "Vaivasvata Manu (Current)",
        nameHi = "वैवस्वत मनु (वर्तमान)",
        status = EraStatus.PRESENT,
        parents = "Vivasvan (Sun God) & Sanjna",
        avatar = "Vamana (Trivikrama)",
        indra = "Purandara",
        detailsEn = """
            • We are currently living in the 28th Yuga Cycle of the Vaivasvata Manvantara.
            • This Manu is Sraddhadeva, the son of the Sun God (Vivasvan).
            • At the start of this era, Lord Vishnu appeared as Matsya (Fish) to save Manu from the Great Deluge.
            • Most major Avatars (Rama, Krishna, Narasimha, Varaha) appear in this Manvantara.
            • The current Saptarishis are Kashyapa, Atri, Vasistha, Vishvamitra, Gautama, Jamadagni, and Bharadwaja.
            • The Ikshvaku dynasty (Solar Dynasty) descends from this Manu, in which Lord Rama appeared.
            • The Indra is Purandara, often struggling to keep his throne from demons like Ravana and Mahabali.
            • The Vedas were divided into four by Vyasadeva in this specific era.
            • It is a time of mixed Karma, where Dharma stands on fewer legs as Yugas progress.
            • This Manvantara has passed approximately 120 million years, with many more to go.
        """.trimIndent(),
        detailsHi = """
            • हम वर्तमान में वैवस्वत मन्वंतर के २८वें युग चक्र में जी रहे हैं।
            • यह मनु श्राद्धदेव हैं, जो सूर्य देव (विवस्वान) के पुत्र हैं।
            • इस युग की शुरुआत में, मनु को महाप्रलय से बचाने के लिए भगवान विष्णु मत्स्य (मछली) के रूप में प्रकट हुए।
            • अधिकांश प्रमुख अवतार (राम, कृष्ण, नरसिंह, वराह) इसी मन्वंतर में प्रकट होते हैं।
            • वर्तमान सप्तर्षि कश्यप, अत्रि, वशिष्ठ, विश्वामित्र, गौतम, जमदग्नि और भारद्वाज हैं।
            • इक्ष्वाकु वंश (सूर्य वंश) इसी मनु का है, जिसमें भगवान राम प्रकट हुए थे।
            • इंद्र पुरंदर हैं, जो अक्सर रावण और महाबलि जैसे राक्षसों से अपना सिंहासन बचाने के लिए संघर्ष करते हैं।
            • इसी विशेष युग में व्यासदेव द्वारा वेदों को चार भागों में विभाजित किया गया था।
            • यह मिश्रित कर्म का समय है, जहाँ युगों के बढ़ने के साथ धर्म कम चरणों पर खड़ा होता है।
            • इस मन्वंतर के लगभग १२ करोड़ वर्ष बीत चुके हैं, और अभी बहुत समय बाकी है।
        """.trimIndent()
    ),

    // --- 8. SAVARNI ---
    ManvantaraEntry(
        id = 8,
        nameEn = "Savarni Manu",
        nameHi = "सावर्णि मनु",
        status = EraStatus.FUTURE,
        parents = "Surya & Chhaya (Shadow)",
        avatar = "Sarvabhauma",
        indra = "Mahabali (Bali)",
        detailsEn = """
            • Savarni Manu is the son of the Sun God and his shadow wife, Chhaya.
            • He is the half-brother of the planet Shani (Saturn) and Yamaraja.
            • The most notable event: King Mahabali (currently in Sutala) will become the Indra.
            • Lord Vishnu will appear as 'Sarvabhauma' to bless Indra Bali.
            • The seven immortals (Chiranjeevis) like Ashwatthama, Kripacharya, Parashurama, and Vyasa will become the new Saptarishis.
            • This era will see a restoration of Vedic culture led by these great teachers.
            • Since Bali is a devotee, there will be no conflict between Devas and Asuras.
            • Savarni Manu is currently performing penance on Mount Meru to prepare for his role.
            • The interaction between Earth and the heavenly planets will be re-established openly.
            • It marks the beginning of the second half of Brahma's day with a fresh start.
        """.trimIndent(),
        detailsHi = """
            • सावर्णि मनु सूर्य देव और उनकी छाया पत्नी, छाया के पुत्र हैं।
            • वे ग्रह शनि और यमराज के सौतेले भाई हैं।
            • सबसे उल्लेखनीय घटना: राजा महाबलि (वर्तमान में सुतल में) इंद्र बनेंगे।
            • इंद्र बलि को आशीर्वाद देने के लिए भगवान विष्णु 'सार्वभौम' के रूप में प्रकट होंगे।
            • अश्वत्थामा, कृपाचार्य, परशुराम और व्यास जैसे सात चिरंजीवी नए सप्तर्षि बनेंगे।
            • यह युग इन महान शिक्षकों के नेतृत्व में वैदिक संस्कृति की बहाली देखेगा।
            • चूँकि बलि एक भक्त हैं, इसलिए देवताओं और असुरों के बीच कोई संघर्ष नहीं होगा।
            • सावर्णि मनु वर्तमान में अपनी भूमिका की तैयारी के लिए सुमेरु पर्वत पर तपस्या कर रहे हैं।
            • पृथ्वी और स्वर्गीय ग्रहों के बीच बातचीत खुले तौर पर फिर से स्थापित होगी।
            • यह एक नई शुरुआत के साथ ब्रह्मा के दिन के दूसरे भाग की शुरुआत का प्रतीक है।
        """.trimIndent()
    ),

    // --- 9. DAKSHA-SAVARNI ---
    ManvantaraEntry(
        id = 9,
        nameEn = "Daksha-Savarni Manu",
        nameHi = "दक्ष-सावर्णि मनु",
        status = EraStatus.FUTURE,
        parents = "Son of Varuna",
        avatar = "Rishabha",
        indra = "Adbhuta",
        detailsEn = """
            • Daksha-Savarni is the ninth Manu.
            • In this period, Lord Vishnu will appear as the Avatar 'Rishabha' (distinct from the earlier Rishabhadeva).
            • Adbhuta will be the Indra, leading the Devas known as the Paras and Marichigarbhas.
            • The Saptarishis will include the illustrious Dyutiman.
            • This era is characterized by immense scientific and mystical advancement.
            • Rishabha will teach the path of absolute detachment and self-realization to the masses.
            • The Ayushman fire will be worshipped predominantly.
            • Humans in this era will possess natural Siddhis (mystic powers) from birth.
            • Rain will occur exactly as needed, eliminating famine entirely.
            • Daksha-Savarni's sons will be headed by Bhutaketu.
        """.trimIndent(),
        detailsHi = """
            • दक्ष-सावर्णि नौवें मनु हैं।
            • इस काल में, भगवान विष्णु 'ऋषभ' अवतार के रूप में प्रकट होंगे (पहले वाले ऋषभदेव से अलग)।
            • अद्भुत इंद्र होंगे, जो पारा और मारीचिगर्भ नामक देवताओं का नेतृत्व करेंगे।
            • सप्तर्षियों में शानदार द्युतिमान शामिल होंगे।
            • यह युग अत्यधिक वैज्ञानिक और रहस्यवादी उन्नति की विशेषता वाला है।
            • ऋषभ जनता को पूर्ण वैराग्य और आत्म-साक्षात्कार का मार्ग सिखाएंगे।
            • आयुष्मान अग्नि की मुख्य रूप से पूजा की जाएगी।
            • इस युग में मनुष्यों के पास जन्म से ही प्राकृतिक सिद्धियाँ (रहस्यमय शक्तियाँ) होंगी।
            • बारिश बिल्कुल जरूरत के मुताबिक होगी, जिससे अकाल पूरी तरह खत्म हो जाएगा।
            • दक्ष-सावर्णि के पुत्रों का नेतृत्व भूतकेतु करेंगे।
        """.trimIndent()
    ),

    // --- 10. BRAHMA-SAVARNI ---
    ManvantaraEntry(
        id = 10,
        nameEn = "Brahma-Savarni Manu",
        nameHi = "ब्रह्म-सावर्णि मनु",
        status = EraStatus.FUTURE,
        parents = "Son of Upashloka",
        avatar = "Vishvaksena",
        indra = "Shambhu (Shanti)",
        detailsEn = """
            • Brahma-Savarni is the tenth Manu.
            • Lord Vishnu will appear as 'Vishvaksena', a friend to Indra Shambhu.
            • Shambhu (or Shanti) will be the Indra, ruling with absolute peace.
            • The Saptarishis include Havishmana and Sukriti.
            • During this time, the Vedas will be chanted continuously across the planetary systems.
            • Vishvaksena is often associated with the protection of the north-eastern direction.
            • Conflicts will be resolved through intellectual debate rather than weapons.
            • The span of life for humans will increase significantly compared to the Kali Yuga.
            • Brahma-Savarni's sons include Bhurishena and others who will be great devotees.
            • The environment will be so pure that diseases will be virtually unknown.
        """.trimIndent(),
        detailsHi = """
            • ब्रह्म-सावर्णि दसवें मनु हैं।
            • भगवान विष्णु इंद्र शंभु के मित्र 'विष्वक्सेन' के रूप में प्रकट होंगे।
            • शंभु (या शांति) इंद्र होंगे, जो पूर्ण शांति के साथ शासन करेंगे।
            • सप्तर्षियों में हविष्मान और सुकृति शामिल हैं।
            • इस दौरान, पूरे ग्रह प्रणालियों में वेदों का निरंतर जाप किया जाएगा।
            • विष्वक्सेन को अक्सर उत्तर-पूर्वी दिशा की सुरक्षा से जोड़ा जाता है।
            • संघर्षों को हथियारों के बजाय बौद्धिक बहस के माध्यम से हल किया जाएगा।
            • कलियुग की तुलना में मनुष्यों का जीवनकाल काफी बढ़ जाएगा।
            • ब्रह्म-सावर्णि के पुत्रों में भूरिषेण और अन्य शामिल हैं जो महान भक्त होंगे।
            • वातावरण इतना शुद्ध होगा कि बीमारियाँ लगभग अज्ञात होंगी।
        """.trimIndent()
    ),

    // --- 11. DHARMA-SAVARNI ---
    ManvantaraEntry(
        id = 11,
        nameEn = "Dharma-Savarni Manu",
        nameHi = "धर्म-सावर्णि मनु",
        status = EraStatus.FUTURE,
        parents = "Self-manifested from Dharma",
        avatar = "Dharmasetu",
        indra = "Vaidhrita (Vrish)",
        detailsEn = """
            • Dharma-Savarni is the eleventh Manu, destined to rule a golden age.
            • The Lord will appear as 'Dharmasetu' (The Bridge of Religion).
            • The Indra will be Vaidhrita, and the Devas will be the Vihangamas.
            • As the name implies, Dharma (righteousness) will be the sole focus of this era.
            • Even the animals will follow a code of non-violence instinctively.
            • Dharmasetu will protect the three worlds by upholding the pillars of religion: Truth, Cleanliness, Austerity, and Mercy.
            • The Saptarishis will include Aruna and Nischara.
            • Temples and places of worship will manifest naturally without human construction.
            • It represents the peak of ethical living in the material world.
            • Dharma-Savarni's sons will include Satyadharma.
        """.trimIndent(),
        detailsHi = """
            • धर्म-सावर्णि ग्यारहवें मनु हैं, जो एक स्वर्ण युग पर शासन करने के लिए नियत हैं।
            • भगवान 'धर्मसेतु' (धर्म का पुल) के रूप में प्रकट होंगे।
            • इंद्र वैधृत होंगे, और देवता विहंगम होंगे।
            • जैसा कि नाम से पता चलता है, धर्म इस युग का एकमात्र केंद्र बिंदु होगा।
            • यहाँ तक कि जानवर भी स्वाभाविक रूप से अहिंसा के नियमों का पालन करेंगे।
            • धर्मसेतु धर्म के स्तंभों: सत्य, पवित्रता, तपस्या और दया को बनाए रखकर तीनों लोकों की रक्षा करेंगे।
            • सप्तर्षियों में अरुण और निश्वर शामिल होंगे।
            • मंदिर और पूजा स्थल मानव निर्माण के बिना स्वाभाविक रूप से प्रकट होंगे।
            • यह भौतिक दुनिया में नैतिक जीवन के शिखर का प्रतिनिधित्व करता है।
            • धर्म-सावर्णि के पुत्रों में सत्यधर्म शामिल होंगे।
        """.trimIndent()
    ),

    // --- 12. RUDRA-SAVARNI ---
    ManvantaraEntry(
        id = 12,
        nameEn = "Rudra-Savarni Manu",
        nameHi = "रुद्र-सावर्णि मनु",
        status = EraStatus.FUTURE,
        parents = "Son of Rudra",
        avatar = "Sudhama",
        indra = "Ritadhama",
        detailsEn = """
            • Rudra-Savarni is the twelfth Manu, son of Lord Rudra (Shiva).
            • Lord Vishnu will appear as 'Sudhama' to assist the administration.
            • Ritadhama will be the Indra, known for his fierce protection of the cosmic order.
            • The Devas will be the Haritas, who are full of energy and vitality.
            • Since the Manu is the son of Rudra, this era will see a synthesis of Shaivism and Vaishnavism.
            • Tapasya (Austerity) will be the primary method of self-realization.
            • The Saptarishis include Tapomurti and Tapasvi.
            • The landscape of the earth will change, becoming more rugged and mountainous.
            • Sudhama will ensure that the path to liberation remains open despite the approaching end of the Kalpa.
            • Rudra-Savarni's sons include Devavan.
        """.trimIndent(),
        detailsHi = """
            • रुद्र-सावर्णि बारहवें मनु हैं, जो भगवान रुद्र (शिव) के पुत्र हैं।
            • भगवान विष्णु प्रशासन में सहायता के लिए 'सुधामा' के रूप में प्रकट होंगे।
            • ऋतधामा इंद्र होंगे, जो ब्रह्मांडीय व्यवस्था की अपनी भयंकर सुरक्षा के लिए जाने जाते हैं।
            • देवता हरित होंगे, जो ऊर्जा और जीवन शक्ति से भरे हुए हैं।
            • चूँकि मनु रुद्र के पुत्र हैं, इसलिए यह युग शैव और वैष्णव धर्म का संश्लेषण देखेगा।
            • तपस्या आत्म-साक्षात्कार की प्राथमिक विधि होगी।
            • सप्तर्षियों में तपोमूर्ति और तपस्वी शामिल हैं।
            • पृथ्वी का परिदृश्य बदल जाएगा, जो अधिक ऊबड़-खाबड़ और पहाड़ी हो जाएगा।
            • सुधामा यह सुनिश्चित करेंगे कि कल्प के निकट आने के बावजूद मुक्ति का मार्ग खुला रहे।
            • रुद्र-सावर्णि के पुत्रों में देववन शामिल हैं।
        """.trimIndent()
    ),

    // --- 13. DEVA-SAVARNI ---
    ManvantaraEntry(
        id = 13,
        nameEn = "Deva-Savarni Manu",
        nameHi = "देव-सावर्णि मनु",
        status = EraStatus.FUTURE,
        parents = "Son of Satyasaha",
        avatar = "Yogeshwara",
        indra = "Divaspati",
        detailsEn = """
            • Deva-Savarni is the thirteenth Manu.
            • The Lord will appear as 'Yogeshwara' (The Master of Mystics).
            • Divaspati will be the Indra, the Lord of the Day.
            • The Devas will be the Sutramas.
            • During this time, the practice of Yoga will reach its perfection.
            • Humans will be naturally inclined towards silence and meditation.
            • Yogeshwara will teach the final secrets of connecting with the Supreme Soul.
            • The Saptarishis include Nirmoha and Tattvadarshi.
            • There will be very little speech; communication will largely be telepathic.
            • Deva-Savarni’s sons include Chitrasena.
        """.trimIndent(),
        detailsHi = """
            • देव-सावर्णि तेरहवें मनु हैं।
            • भगवान 'योगेश्वर' (रहस्यवादियों के स्वामी) के रूप में प्रकट होंगे।
            • दिवस्पति इंद्र होंगे, जो दिन के स्वामी हैं।
            • देवता सुत्राम होंगे।
            • इस दौरान योग का अभ्यास अपनी पूर्णता पर पहुंच जाएगा।
            • मनुष्य स्वाभाविक रूप से मौन और ध्यान की ओर झुकेंगे।
            • योगेश्वर परमात्मा से जुड़ने के अंतिम रहस्य सिखाएंगे।
            • सप्तर्षियों में निर्मोह और तत्त्वदर्शी शामिल हैं।
            • बहुत कम बातचीत होगी; संचार काफी हद तक मानसिक (टेलीपैथिक) होगा।
            • देव-सावर्णि के पुत्रों में चित्रसेन शामिल हैं।
        """.trimIndent()
    ),

    // --- 14. INDRA-SAVARNI ---
    ManvantaraEntry(
        id = 14,
        nameEn = "Indra-Savarni Manu",
        nameHi = "इन्द्र-सावर्णि मनु",
        status = EraStatus.FUTURE,
        parents = "Son of Bhuty",
        avatar = "Brihadbhanu",
        indra = "Shuchi",
        detailsEn = """
            • Indra-Savarni is the fourteenth and final Manu of this Day of Brahma.
            • Lord Vishnu will appear as 'Brihadbhanu' (The Great Sun/Splendor).
            • Shuchi (The Pure) will be the final Indra.
            • This era marks the twilight of the Kalpa, preparing for the night of Brahma.
            • Brihadbhanu will teach the essence of all Vedas one last time.
            • The Saptarishis include Agnibahu and Shuchi.
            • As the dissolution (Pralaya) approaches, the inhabitants will detach from the material world.
            • The sun will shine with unusual intensity before fading.
            • It is a time of winding down, where souls prepare to enter the body of Maha-Vishnu.
            • Following this reign, the universe enters a state of dormancy for 4.32 billion years.
        """.trimIndent(),
        detailsHi = """
            • इंद्र-सावर्णि ब्रह्मा के इस दिन के चौदहवें और अंतिम मनु हैं।
            • भगवान विष्णु 'बृहद्भानु' (महान सूर्य/तेज) के रूप में प्रकट होंगे।
            • शुचि (पवित्र) अंतिम इंद्र होंगे।
            • यह युग कल्प की संध्या को चिह्नित करता है, जो ब्रह्मा की रात की तैयारी है।
            • बृहद्भानु आखिरी बार सभी वेदों का सार सिखाएंगे।
            • सप्तर्षियों में अग्निबाहु और शुचि शामिल हैं।
            • जैसे-जैसे प्रलय निकट आएगा, निवासी भौतिक दुनिया से अलग हो जाएंगे।
            • लुप्त होने से पहले सूर्य असामान्य तीव्रता के साथ चमकेगा।
            • यह समापन का समय है, जहाँ आत्माएं महा-विष्णु के शरीर में प्रवेश करने की तैयारी करती हैं।
            • इस शासन के बाद, ब्रह्मांड ४.३२ अरब वर्षों के लिए सुप्त अवस्था में प्रवेश करता है।
        """.trimIndent()
    )
)
// =====================================================
// 4. UI SCREENS
// =====================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManvantaraScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "The 14 Manvantaras",
                            fontWeight = FontWeight.Bold,
                            color = TextWhite
                        )
                        Text(
                            "The Cosmic Time Cycles",
                            style = MaterialTheme.typography.labelSmall,
                            color = SolarAmber
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CosmicBlue,
                    titleContentColor = TextWhite
                )
            )
        },
        containerColor = Color.White
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Top Image Banner (Added this item)
            item { TopBannerImage() }

            // 2. Intro Header
            item { IntroHeaderCard() }

            // 3. List of Manus
            items(manvantaraList) { manu ->
                ExpandableManuCard(manu)
            }

            // 4. Footer
            item {
                Spacer(Modifier.height(32.dp))
                Text(
                    "Total Duration: 14 Manvantaras = 1 Kalpa (Day of Brahma)",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = Color.Gray,
                    style = MaterialTheme.typography.labelSmall
                )
                Text(
                    "~ 4.32 Billion Years",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = Color.LightGray,
                    style = MaterialTheme.typography.labelSmall
                )
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

// =====================================================
// 5. COMPONENT WIDGETS
// =====================================================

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
                    painter = painterResource(R.drawable.hsdmkscpjsrmr0cw1pmbf1eq2r),
                    contentDescription = "Tridev Banner Expanded",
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
            .height(260.dp) // Adjusted height slightly for better aspect ratio
            .clickable { isImageExpanded.value = true }, // Triggers full screen
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Image(
            // Ensure this drawable ID exists in your res/drawable folder
            painter = painterResource(R.drawable.hsdmkscpjsrmr0cw1pmbf1eq2r),
            contentDescription = "Tridev Banner",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}
@Composable
fun IntroHeaderCard() {
    val formatter = NumberFormat.getNumberInstance(Locale.US)
    val years = formatter.format(306_720_000)

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(SolarAmber, Color(0xFFFF8F00))
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.AccessTimeFilled,
                        contentDescription = null,
                        tint = TextWhite,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        "What is a Manvantara?",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextWhite
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    "A Manvantara is a period of cosmic time ruled by a specific Manu (progenitor of mankind). One Manvantara lasts for 71 Maha-Yugas.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextWhite,
                    lineHeight = 20.sp
                )
                Spacer(Modifier.height(8.dp))
                Surface(
                    color = Color.Black.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Duration: $years Human Years",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = TextWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun ExpandableManuCard(manu: ManvantaraEntry) {
    var expanded by remember { mutableStateOf(false) }

    // Logic for styling based on Past/Present/Future
    val (statusColor, statusIcon) = when (manu.status) {
        EraStatus.PAST -> PastGrey to Icons.Default.History
        EraStatus.PRESENT -> SolarAmber to Icons.Default.WbSunny
        EraStatus.FUTURE -> FutureGreen to Icons.Default.Update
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
            .shadow(4.dp, RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = CardBg),
        border = BorderStroke(1.dp, statusColor.copy(alpha = 0.3f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            // --- HEADER: ID & NAME ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // ID Badge
                    Surface(
                        shape = CircleShape,
                        color = statusColor.copy(alpha = 0.1f),
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "${manu.id}",
                                color = statusColor,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(
                            text = manu.nameEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            text = manu.nameHi,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray
                        )
                    }
                }
                Icon(
                    if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color.Gray
                )
            }

            // --- HEADER: STATUS & AVATAR (Condensed) ---
            if (!expanded) {
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(statusIcon, null, tint = statusColor, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = manu.status.name,
                        style = MaterialTheme.typography.labelSmall,
                        color = statusColor,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.width(16.dp))
                    Text(
                        text = "Avatar: ${manu.avatar}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                }
            }

            // --- EXPANDED DETAILS ---
            if (expanded) {
                Spacer(Modifier.height(16.dp))
                HorizontalDivider(color = Color.Black.copy(alpha = 0.1f))
                Spacer(Modifier.height(16.dp))

                // Key Figures Chips
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    InfoChip("Avatar", manu.avatar, CosmicBlue)
                    InfoChip("Indra", manu.indra, SolarAmber)
                }
                Spacer(Modifier.height(8.dp))
                InfoChip("Parents", manu.parents, PastGrey)

                Spacer(Modifier.height(16.dp))

                // English Details
                Text(
                    text = "History & Significance:",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = manu.detailsEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Black.copy(alpha = 0.8f),
                    lineHeight = 22.sp
                )

                Spacer(Modifier.height(16.dp))

                // Hindi Details
                Text(
                    text = "विवरण और महत्व:",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = manu.detailsHi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray,
                    lineHeight = 22.sp
                )
            } else {
                Spacer(Modifier.height(8.dp))
                Text(
                    "Tap for full history...",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.LightGray,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun InfoChip(label: String, value: String, color: Color) {
    Surface(
        color = color.copy(alpha = 0.05f),
        shape = RoundedCornerShape(6.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.2f))
    ) {
        Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
            Text(
                text = "$label: ",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelSmall,
                color = Color.Black
            )
        }
    }
}