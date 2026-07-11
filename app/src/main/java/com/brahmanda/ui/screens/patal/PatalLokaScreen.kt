package com.brahmanda.ui.screens.patal

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// =====================================================
// 1. THEME & COLORS (Subterranean Palette)
// =====================================================

private val VoidBlack = Color(0xFF0A0A0A)
private val DarkRock = Color(0xFF1C1C1E)
private val GemRed = Color(0xFFE53935)
private val GemGreen = Color(0xFF43A047)
private val GemGold = Color(0xFFFFD700)
private val MysticPurple = Color(0xFF6A1B9A)
private val TextWhite = Color(0xFFE0E0E0)
private val TextDim = Color(0xFFAAAAAA)

// =====================================================
// 2. DATA MODELS
// =====================================================

data class PatalaEntry(
    val level: Int,
    val nameEn: String,
    val nameHi: String,
    val ruler: String,
    val population: String,
    val depth: String,
    val detailsEn: String,
    val detailsHi: String,
    val icon: ImageVector,
    val accentColor: Color
)

// =====================================================
// 3. REPOSITORY (7 LOWER WORLDS - EXPANDED)
// =====================================================

private val patalaList = listOf(
    // --- LEVEL 1: ATALA ---
    PatalaEntry(
        level = 1,
        nameEn = "Atala (The Bottomless)",
        nameHi = "अतल",
        ruler = "Bala (Son of Maya)",
        population = "Enchantresses (Svairiṇīs)",
        depth = "10,000 Yojanas",
        accentColor = MysticPurple,
        icon = Icons.Default.AutoFixHigh,
        detailsEn = """
            • Atala is the first subterranean realm, ruled by Bala, the son of the great architect Maya Danava.
            • Here, Bala created 96 types of mystic powers (siddhis) that even great sages struggle to overcome.
            • When Bala yawns, three types of enchantresses—Svairiṇīs, Kāminīs, and Puṁścalīs—emerge from his mouth.
            • These women are described as stunningly beautiful and offer a mystical intoxicating beverage called 'Haataka'.
            • If a man enters this realm, these women offer him the drink, which grants him immense strength and freedom from old age.
            • Under the influence of this potion, the person feels they are God ('I am Ishvara') and ignores the supreme truth.
            • The atmosphere is one of extreme luxury, sensual pleasure, and freedom from disease.
            • However, this pleasure is a trap of Maya (Illusion) meant to deviate souls from the spiritual path.
            • The inhabitants here dress immaculately and possess great physical beauty due to their mystic powers.
            • It represents the allure of false ego and material mysticism.
        """.trimIndent(),
        detailsHi = """
            • अतल पहला पाताल लोक है, जिस पर महान शिल्पकार मय दानव के पुत्र 'बल' का शासन है।
            • यहाँ बल ने ९६ प्रकार की ऐसी मायावी सिद्धियाँ रचीं जिनका प्रभाव बड़े-बड़े ऋषि भी नहीं काट पाते।
            • जब बल जम्हाई लेते हैं, तो उनके मुख से तीन प्रकार की सुंदर स्त्रियाँ—स्वैरिणी, कामिनी और पुंश्चली—प्रकट होती हैं।
            • ये स्त्रियाँ अत्यंत सुंदर होती हैं और 'हाटक' नामक एक नशीला और दिव्य रस प्रदान करती हैं।
            • यदि कोई पुरुष यहाँ आता है, तो वे उसे यह रस पिलाती हैं, जिससे उसे अपार बल और बुढ़ापे से मुक्ति मिलती है।
            • इस नशे में व्यक्ति खुद को ईश्वर मानने लगता है ('मैं ही ईश्वर हूँ') और परम सत्य को भूल जाता है।
            • यहाँ का वातावरण अत्यधिक विलासिता, कामुक सुख और रोग-मुक्त जीवन का है।
            • हालाँकि, यह सुख माया का एक जाल है जिसका उद्देश्य आत्माओं को आध्यात्मिक मार्ग से भटकाना है।
            • यहाँ के निवासी अपनी सिद्धियों के कारण बहुत सुंदर दिखते हैं और भव्य वस्त्र पहनते हैं।
            • यह लोक झूठे अहंकार और भौतिक रहस्यवाद के आकर्षण का प्रतीक है।
        """.trimIndent()
    ),

    // --- LEVEL 2: VITALA ---
    PatalaEntry(
        level = 2,
        nameEn = "Vitala (The Void)",
        nameHi = "वितल",
        ruler = "Lord Hatakeshwara (Shiva)",
        population = "Ghosts & Goblins (Bhuta-Gana)",
        depth = "20,000 Yojanas",
        accentColor = GemGold,
        icon = Icons.Default.WaterDrop,
        detailsEn = """
            • Vitala is governed by Lord Shiva in his form as Hatakeshwara (The Lord of Gold).
            • Shiva resides here with his consort Bhavani (Goddess Parvati) and his attendants (Ganas).
            • This realm is the source of a special type of gold called 'Hataka', generated from the vital fluids of the divine couple.
            • The Hataki river flows through this land, turning everything it touches into the purest gold.
            • The inhabitants of Vitala adorn themselves with this divine gold, which is superior to any metal found in heaven.
            • Despite being a 'lower' world, it is sanctified by the presence of Mahadeva.
            • The atmosphere here is strange; it is filled with ghosts, goblins, and spirits who worship Shiva.
            • The gold produced here is used to craft the ornaments for the Asuras residing in the lower worlds.
            • This realm symbolizes the power of creation and the transmutation of energy into matter.
            • It serves as a reminder that Lord Shiva is the master of all beings, including those in the dark worlds.
        """.trimIndent(),
        detailsHi = """
            • वितल पर भगवान शिव 'हाटकेश्वर' (स्वर्ण के देवता) के रूप में शासन करते हैं।
            • शिव यहाँ अपनी पत्नी भवानी (देवी पार्वती) और अपने गणों के साथ निवास करते हैं।
            • यह लोक 'हाटक' नामक विशेष स्वर्ण का स्रोत है, जो दिव्य युगल के तेज से उत्पन्न होता है।
            • यहाँ हाटकी नदी बहती है, जो जिस भी वस्तु को छूती है, उसे शुद्धतम स्वर्ण में बदल देती है।
            • वितल के निवासी इसी दिव्य स्वर्ण से खुद को सजाते हैं, जो स्वर्ग के सोने से भी श्रेष्ठ है।
            • 'निचला' लोक होने के बावजूद, यह महादेव की उपस्थिति से पवित्र है।
            • यहाँ का वातावरण विचित्र है; यह भूतों, पिशाचों और आत्माओं से भरा है जो शिव की पूजा करते हैं।
            • यहाँ उत्पन्न सोने का उपयोग निचले लोकों में रहने वाले असुरों के आभूषण बनाने के लिए किया जाता है।
            • यह लोक सृजन की शक्ति और ऊर्जा के पदार्थ में रूपांतरण का प्रतीक है।
            • यह याद दिलाता है कि भगवान शिव सभी प्राणियों के स्वामी हैं, चाहे वे अंधकार में ही क्यों न हों।
        """.trimIndent()
    ),

    // --- LEVEL 3: SUTALA ---
    PatalaEntry(
        level = 3,
        nameEn = "Sutala (The Good Realm)",
        nameHi = "सुतल",
        ruler = "Mahabali (Bali Maharaja)",
        population = "Pious Asuras",
        depth = "30,000 Yojanas",
        accentColor = TextWhite,
        icon = Icons.Default.Security,
        detailsEn = """
            • Sutala is the most celebrated of the lower worlds, ruled by the pious Asura King Mahabali.
            • Bali was pushed here by Lord Vamana (Vishnu) after he surrendered his entire kingdom in charity.
            • Pleased by Bali's sacrifice, Lord Vishnu blessed Sutala to be more opulent and comfortable than Indra's Heaven.
            • The most unique feature: Lord Vishnu himself stands as the doorkeeper (Dwarapala) of Bali's palace, Gada in hand.
            • The residents here face no fatigue, perspiration, disease, or old age due to the Lord's presence.
            • It was built by the cosmic architect Vishwakarma to rival the splendor of the Devas.
            • Even the King of Heaven, Indra, envies the fortune of Bali, who has the Supreme Lord as his personal guard.
            • Once a year (during Onam/Deepavali), Bali is permitted to visit the surface of the Earth.
            • Sutala proves that devotion (Bhakti) transcends birth; even an Asura can capture the Lord's heart.
            • Bali waits here patiently to become the Indra of the next (Savarni) Manvantara.
        """.trimIndent(),
        detailsHi = """
            • सुतल निचले लोकों में सबसे प्रसिद्ध है, जिस पर पवित्र असुर राजा महाबलि का शासन है।
            • भगवान वामन (विष्णु) ने बलि द्वारा अपना पूरा राज्य दान करने के बाद उन्हें यहाँ भेजा था।
            • बलि के त्याग से प्रसन्न होकर, विष्णु ने सुतल को इंद्र के स्वर्ग से भी अधिक वैभवशाली होने का आशीर्वाद दिया।
            • सबसे अनोखी बात: भगवान विष्णु स्वयं गदा हाथ में लेकर बलि के महल के द्वारपाल बनकर खड़े रहते हैं।
            • भगवान की उपस्थिति के कारण यहाँ के निवासियों को थकान, पसीना, बीमारी या बुढ़ापे का सामना नहीं करना पड़ता।
            • इसका निर्माण देवताओं के वैभव को चुनौती देने के लिए ब्रह्मांडीय वास्तुकार विश्वकर्मा ने किया था।
            • स्वर्ग का राजा इंद्र भी बलि के भाग्य से ईर्ष्या करता है, जिसके पास स्वयं भगवान रक्षक के रूप में हैं।
            • साल में एक बार (ओणम/दीपावली के दौरान), बलि को पृथ्वी की सतह पर जाने की अनुमति दी जाती है।
            • सुतल सिद्ध करता है कि भक्ति जन्म से परे है; एक असुर भी भगवान का दिल जीत सकता है।
            • बलि यहाँ अगले (सावर्णि) मन्वंतर का इंद्र बनने के लिए धैर्यपूर्वक प्रतीक्षा कर रहे हैं।
        """.trimIndent()
    ),

    // --- LEVEL 4: TALATALA ---
    PatalaEntry(
        level = 4,
        nameEn = "Talatala (Bottom Level)",
        nameHi = "तलातल",
        ruler = "Maya Danava",
        population = "Danavas & Sorcerers",
        depth = "40,000 Yojanas",
        accentColor = Color(0xFFE91E63), // Pinkish for Maya
        icon = Icons.Default.Architecture,
        detailsEn = """
            • Talatala is the domain of Maya Danava, the supreme architect and teacher of the Asuras (similar to Vishwakarma for Devas).
            • Maya is known as 'Tripurari' because he built the three flying cities of gold, silver, and iron destroyed by Shiva.
            • However, seeing Maya's devotion, Lord Shiva spared him and granted him sovereignty over this realm.
            • This world is the hub of advanced technology, black magic, and illusion (Mayavidya).
            • Maya Danava creates incredible flying machines (Vimanas) and weapons used by demons in wars against gods.
            • The inhabitants are experts in sorcery and are fiercely protected by Maya's magical barriers.
            • It is said that the knowledge of architecture (Vastu) found on Earth originates from Maya's teachings.
            • Despite being an Asura, Maya respects the cosmic order but uses his intellect to challenge the Devas.
            • The palaces here are built with such skill that they look real but are often optical illusions.
            • It represents the pinnacle of material science and technical knowledge devoid of spiritual purpose.
        """.trimIndent(),
        detailsHi = """
            • तलातल मय दानव का क्षेत्र है, जो असुरों के सर्वोच्च वास्तुकार और गुरु हैं (जैसे देवताओं के लिए विश्वकर्मा)।
            • मय को 'त्रिपुरारी' से भी जोड़ा जाता है क्योंकि उन्होंने सोने, चांदी और लोहे के तीन उड़ने वाले शहर बनाए थे जिन्हें शिव ने नष्ट कर दिया था।
            • हालांकि, मय की भक्ति को देखकर, भगवान शिव ने उन्हें जीवनदान दिया और इस लोक का राज्य सौंपा।
            • यह दुनिया उन्नत तकनीक, काला जादू और भ्रम (मायाविद्या) का केंद्र है।
            • मय दानव अद्भुत उड़ने वाली मशीनें (विमान) और हथियार बनाते हैं जिनका उपयोग असुर देवताओं के खिलाफ युद्ध में करते हैं।
            • यहाँ के निवासी जादू-टोने में विशेषज्ञ हैं और मय की जादुई बाधाओं द्वारा सुरक्षित हैं।
            • कहा जाता है कि पृथ्वी पर पाया जाने वाला वास्तु ज्ञान मय की शिक्षाओं से ही आया है।
            • असुर होने के बावजूद, मय ब्रह्मांडीय व्यवस्था का सम्मान करते हैं लेकिन देवताओं को चुनौती देने के लिए अपनी बुद्धि का उपयोग करते हैं।
            • यहाँ के महल इतने कौशल से बनाए गए हैं कि वे असली दिखते हैं लेकिन अक्सर वो दृष्टिभ्रम (Illusion) होते हैं।
            • यह आध्यात्मिक उद्देश्य से रहित भौतिक विज्ञान और तकनीकी ज्ञान के शिखर का प्रतीक है।
        """.trimIndent()
    ),

    // --- LEVEL 5: MAHATALA ---
    PatalaEntry(
        level = 5,
        nameEn = "Mahatala (Great Realm)",
        nameHi = "महातल",
        ruler = "Kadroaveya Nagas",
        population = "Hooded Serpents (Kuhaka, Takshaka)",
        depth = "50,000 Yojanas",
        accentColor = GemGreen,
        icon = Icons.Default.PestControl,
        detailsEn = """
            • Mahatala is the abode of the great many-hooded serpents, the descendants of Kadru (Mother of Snakes).
            • Prominent rulers include the fierce Kuhaka, Takshaka, Kaliya, and Sushena.
            • These serpents are known for their extreme anger and venom, yet they live in a society of high culture.
            • They live in peace with their families, enjoying music, dance, and fine foods, as long as they are not disturbed.
            • The only thing they fear in the entire universe is Garuda, the eagle carrier of Lord Vishnu.
            • Because of this fear, they rarely leave their realm to disturb the upper worlds unless provoked.
            • The atmosphere is filled with the hissing of snakes, but also with the brilliance of their jeweled hoods.
            • They possess great mystic powers and can shapeshift into human forms at will.
            • Legends say Takshaka, who killed King Parikshit, retreats here for safety.
            • It represents a state of dormant anger and power, kept in check by a higher divine force (Garuda).
        """.trimIndent(),
        detailsHi = """
            • महातल कद्रु (नागों की माता) के वंशज, महान फन वाले सर्पों का निवास स्थान है।
            • प्रमुख शासकों में भयंकर कुहक, तक्षक, कालिया और सुषेण शामिल हैं।
            • ये सर्प अपने अत्यधिक क्रोध और विष के लिए जाने जाते हैं, फिर भी वे उच्च संस्कृति के समाज में रहते हैं।
            • जब तक उन्हें छेड़ा न जाए, वे अपने परिवारों के साथ शांति से रहते हैं और संगीत, नृत्य व भोजन का आनंद लेते हैं।
            • पूरे ब्रह्मांड में उन्हें केवल भगवान विष्णु के वाहन गरुड़ से डर लगता है।
            • इस डर के कारण, वे शायद ही कभी ऊपरी दुनिया को परेशान करने के लिए अपना लोक छोड़ते हैं।
            • यहाँ का वातावरण साँपों की फुफकार से भरा है, लेकिन उनके मणियों वाले फनों की चमक से भी रोशन है।
            • उनके पास महान रहस्यमयी शक्तियां हैं और वे इच्छाानुसार मानव रूप धारण कर सकते हैं।
            • किंवदंतियां कहती हैं कि राजा परीक्षित को मारने वाला तक्षक सुरक्षा के लिए यहीं रहता है।
            • यह सुप्त क्रोध और शक्ति की स्थिति का प्रतीक है, जिसे एक उच्च दैवीय शक्ति (गरुड़) द्वारा नियंत्रण में रखा जाता है।
        """.trimIndent()
    ),

    // --- LEVEL 6: RASATALA ---
    PatalaEntry(
        level = 6,
        nameEn = "Rasatala (The Moisture Realm)",
        nameHi = "रसातल",
        ruler = "Daityas & Danavas",
        population = "Panis, Nivata-kavachas",
        depth = "60,000 Yojanas",
        accentColor = GemRed,
        icon = Icons.Default.Shield,
        detailsEn = """
            • Rasatala is the rugged home of the sworn enemies of the Devas—the Panis and the Nivata-kavachas.
            • These demons are incredibly powerful, proud, and warlike from the moment of their birth.
            • They are described as living in holes or caves like snakes, but these are actually grand fortified cities.
            • The inhabitants are constantly preparing for war against the Gods, fueled by deep-rooted envy.
            • However, they live in constant terror of the Sudarshana Chakra of Lord Vishnu.
            • Legend says the bitch-goddess Sarama (Indra's messenger) once came here to recover stolen cows.
            • The word 'Rasa' implies moisture or earth; it is a primal, raw world of brute strength.
            • Even though they are powerful, their power is tamed by the Vedic mantras uttered by the Gods.
            • They often hoard the wealth they have stolen from the upper worlds.
            • It represents the mindset of greed, envy, and conflict that lies deep within the subconscious.
        """.trimIndent(),
        detailsHi = """
            • रसातल देवताओं के कट्टर शत्रुओं—पणियों और निवात-कवचों—का कठोर निवास स्थान है।
            • ये असुर जन्म से ही अत्यंत शक्तिशाली, घमंडी और युद्धप्रिय होते हैं।
            • उनका वर्णन साँपों की तरह बिलों या गुफाओं में रहने वाले के रूप में किया जाता है, लेकिन ये वास्तव में भव्य किलेबंद शहर हैं।
            • यहाँ के निवासी गहरी ईर्ष्या से प्रेरित होकर देवताओं के खिलाफ युद्ध की निरंतर तैयारी करते रहते हैं।
            • हालाँकि, वे भगवान विष्णु के सुदर्शन चक्र के निरंतर भय में जीते हैं।
            • किंवदंती है कि देव-कुतिया सरमा (इंद्र की दूत) एक बार चुराई गई गायों को वापस पाने के लिए यहाँ आई थी।
            • 'रस' शब्द का अर्थ है नमी या पृथ्वी; यह पाशविक शक्ति की एक आदिम, कच्ची दुनिया है।
            • यद्यपि वे शक्तिशाली हैं, लेकिन उनकी शक्ति देवताओं द्वारा उच्चरित वैदिक मंत्रों से नियंत्रित होती है।
            • वे अक्सर उस धन को इकट्ठा करते हैं जो उन्होंने ऊपरी दुनिया से चुराया है।
            • यह लालच, ईर्ष्या और संघर्ष की मानसिकता का प्रतीक है जो अवचेतन में गहराई तक बसी है।
        """.trimIndent()
    ),

    // --- LEVEL 7: PATALA ---
    PatalaEntry(
        level = 7,
        nameEn = "Patala (The Lowest Realm)",
        nameHi = "पाताल (नागलोक)",
        ruler = "Vasuki (King of Nagas)",
        population = "Divine Nagas (Shankha, Kulika, Shveta)",
        depth = "70,000 Yojanas",
        accentColor = Color(0xFF00E676), // Bright Green
        icon = Icons.Default.Diamond,
        detailsEn = """
            • Patala (specifically the 7th layer) is the capital of the Naga empire, ruled by Vasuki, the King of Snakes.
            • It is a place of breathtaking beauty, often described as more visually stunning than Heaven.
            • Since sunlight does not reach this depth, the darkness is dispelled by the brilliant gems on the hoods of the Nagas.
            • These gems produce a soothing, heat-free light that illuminates the magnificent palaces and gardens.
            • Prominent Nagas like Shankha, Kulika, Mahashankha, and Shveta reside here with their families.
            • The residents enjoy incredible longevity, music, and sensual pleasures, free from anxiety.
            • Vasuki is a great devotee of Lord Shiva (who wears him) and Lord Vishnu.
            • The water here is sweet and grants health; the lakes are filled with lotus flowers and swans.
            • Despite being the 'lowest' point, it is not a place of suffering, but of material climax.
            • Below this realm, at 30,000 Yojanas deeper, rests Lord Ananta Sesha, holding the universe on his hoods.
        """.trimIndent(),
        detailsHi = """
            • पाताल (विशेष रूप से ७वीं परत) नाग साम्राज्य की राजधानी है, जिस पर नागराज वासुकि का शासन है।
            • यह लुभावनी सुंदरता का स्थान है, जिसे अक्सर स्वर्ग से भी अधिक सुंदर बताया जाता है।
            • चूँकि सूर्य का प्रकाश इस गहराई तक नहीं पहुँचता, इसलिए नागों के फनों पर लगी चमकदार मणियां अंधकार को दूर करती हैं।
            • ये मणियां एक सुखदायक, ताप-रहित प्रकाश उत्पन्न करती हैं जो भव्य महलों और बगीचों को रोशन करती हैं।
            • शंख, कुलिक, महाशंख और श्वेत जैसे प्रमुख नाग अपने परिवारों के साथ यहाँ रहते हैं।
            • यहाँ के निवासी चिंता से मुक्त होकर अविश्वसनीय दीर्घायु, संगीत और कामुक सुखों का आनंद लेते हैं।
            • वासुकि भगवान शिव (जो उन्हें धारण करते हैं) और भगवान विष्णु के बहुत बड़े भक्त हैं।
            • यहाँ का पानी मीठा है और स्वास्थ्य प्रदान करता है; झीलें कमल के फूलों और हंसों से भरी हैं।
            • 'सबसे निचला' बिंदु होने के बावजूद, यह पीड़ा का स्थान नहीं है, बल्कि भौतिक सुख का चरम है।
            • इस लोक से ३०,००० योजन नीचे, भगवान अनंत शेष विराजमान हैं, जो अपने फनों पर ब्रह्मांड को धारण करते हैं।
        """.trimIndent()
    )
)

// =====================================================
// 4. UI SCREEN COMPOSABLE
// =====================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatalLokaScreen(navController: NavController? = null) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "The 7 Subterranean Worlds",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLarge,
                            color = TextWhite
                        )
                        Text(
                            "सप्त पाताल (बिला-स्वर्ग)",
                            style = MaterialTheme.typography.labelMedium,
                            color = GemGold
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = VoidBlack,
                    titleContentColor = TextWhite
                )
            )
        },
        containerColor = DarkRock
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Intro Card
            item { IntroCard() }

            // Section Header
            item {
                Text(
                    "Descending Order (ऊपर से नीचे)",
                    color = TextDim,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
                )
            }

            // The 7 Worlds
            items(patalaList) { loka ->
                ExpandablePatalCard(loka)
            }

            // Footer (Sesha Naga)
            item { FooterCard() }
        }
    }
}

// =====================================================
// 5. HELPER COMPONENTS
// =====================================================

@Composable
fun IntroCard() {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .background(Brush.verticalGradient(listOf(MysticPurple, VoidBlack)))
                .padding(20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Public, null, tint = GemGold, modifier = Modifier.size(28.dp))
                    Spacer(Modifier.width(12.dp))
                    Text(
                        "Bila-Svarga (Subterranean Heavens)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextWhite
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    "Note: In Hindu Cosmology, Pātāla is NOT Hell (Naraka). Naraka lies separately. The 7 Pātālas are realms of immense material pleasure, wealth, and mystical powers (Maya), often surpassing the heavenly planets in luxury.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextWhite.copy(alpha = 0.9f),
                    lineHeight = 20.sp
                )
                Spacer(Modifier.height(8.dp))
                Divider(color = TextWhite.copy(alpha = 0.2f))
                Spacer(Modifier.height(8.dp))
                Text(
                    "ध्यान दें: हिंदू ब्रह्मांड विज्ञान में, पाताल 'नरक' नहीं है। ये भोग, ऐश्वर्य और मायावी सिद्धियों के लोक हैं, जो वैभव में स्वर्ग से भी श्रेष्ठ हैं। यहाँ सूर्य का प्रकाश नहीं पहुँचता, बल्कि मणियां इसे प्रकाशित करती हैं।",
                    style = MaterialTheme.typography.bodyMedium,
                    color = GemGold,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
fun ExpandablePatalCard(loka: PatalaEntry) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
            .shadow(6.dp, RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = Color(0xFF252525)), // Slightly lighter than bg
        border = BorderStroke(1.dp, if(expanded) loka.accentColor else Color.Gray.copy(0.3f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            // --- HEADER ROW ---
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Number Badge
                    Surface(
                        shape = CircleShape,
                        color = loka.accentColor.copy(alpha = 0.15f),
                        contentColor = loka.accentColor,
                        modifier = Modifier.size(42.dp),
                        border = BorderStroke(2.dp, loka.accentColor.copy(0.5f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "${loka.level}",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 18.sp
                            )
                        }
                    }

                    Spacer(Modifier.width(16.dp))

                    // Titles
                    Column {
                        Text(
                            text = loka.nameEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextWhite
                        )
                        Text(
                            text = loka.nameHi,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextDim
                        )
                    }
                }

                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = TextDim
                )
            }

            // --- SUMMARY ROW (Always Visible) ---
            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(loka.icon, null, tint = loka.accentColor, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Ruler: ${loka.ruler}",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextWhite
                )
            }

            // --- EXPANDED DETAILS ---
            if (expanded) {
                Spacer(Modifier.height(16.dp))
                Divider(color = TextWhite.copy(alpha = 0.1f))
                Spacer(Modifier.height(16.dp))

                // Stats Chips
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    InfoChip("Depth", loka.depth, Color.Gray)
                    InfoChip("Pop.", loka.population.take(12)+"...", loka.accentColor)
                }

                Spacer(Modifier.height(16.dp))

                // English Text
                Text(
                    text = "Description & Theology:",
                    style = MaterialTheme.typography.labelLarge,
                    color = GemGold,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = loka.detailsEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextWhite.copy(alpha = 0.9f),
                    lineHeight = 22.sp
                )

                Spacer(Modifier.height(16.dp))

                // Hindi Text
                Text(
                    text = "विवरण और महत्व:",
                    style = MaterialTheme.typography.labelLarge,
                    color = GemGold,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = loka.detailsHi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextDim,
                    lineHeight = 22.sp
                )
            } else {
                // Hint
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Tap to read 10+ lines of ancient history...",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray,
                    fontStyle = FontStyle.Italic
                )
            }
        }
    }
}

@Composable
fun InfoChip(label: String, value: String, tint: Color) {
    Surface(
        color = tint.copy(alpha = 0.1f),
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(1.dp, tint.copy(alpha = 0.3f))
    ) {
        Row(modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)) {
            Text("$label: ", color = tint, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
            Text(value, color = TextWhite, style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
fun FooterCard() {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.Black),
        modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp),
        border = BorderStroke(1.dp, Color.White.copy(0.1f))
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Default.ArrowDownward, null, tint = GemRed)
            Spacer(Modifier.height(8.dp))
            Text(
                "Below Pātāla lies Lord Ananta Sesha",
                style = MaterialTheme.typography.titleSmall,
                color = TextWhite,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(4.dp))
            Text(
                "30,000 Yojanas deeper, He holds the universes on His thousands of hoods like mustard seeds.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "पाताल से ३०,००० योजन नीचे भगवान अनंत शेष विराजमान हैं, जो अपने हजारों फनों पर ब्रह्मांडों को सरसों के दाने की तरह धारण करते हैं।",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    }
}