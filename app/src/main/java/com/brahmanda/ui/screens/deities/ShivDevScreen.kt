package com.brahmanda.ui.screens.deities

import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.FormatItalic
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Male
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.NightlightRound
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.brahmanda.R
import com.brahmanda.ui.screens.loka.IntroCard

// ====================================================================
// 1. THEME & COLORS
// ====================================================================



private object CosmicTheme {
    val DeepSpace = Color(0xFF101018)
    val MaheshaBlue = Color(0xFF1A237E)     // Infinite Consciousness
    val RudraFire = Color(0xFFD84315)       // Destruction/Transformation
    val ShaktiCrimson = Color(0xFFD91818)   // Energy/Power
    val KailashWhite = Color(0xFFF5F5F5)    // Purity
    val DevaGold = Color(0xFFFFD700)        // Auspiciousness
    val AsuraRed = Color(0xFF5D1010)        // Fierce forms
    val TextDark = Color(0xFF212121)
    val Subtext = Color(0xFF616161)

    val CardGradient = Brush.verticalGradient(
        colors = listOf(Color.White, Color(0xFFF8F9FA))
    )
}

// ====================================================================
// SECTION 2: DATA MODELS
// ====================================================================

enum class EntityType { DEITY, AVATAR, ASURA, PLANET, RISHI, MOUNTAIN }

data class FamilyNode(
    val nameEn: String,
    val nameHi: String,
    val relationEn: String,
    val relationHi: String,
    val bioEn: String,
    val bioHi: String,
    val type: EntityType = EntityType.DEITY,
    val icon: ImageVector = Icons.Default.Face,
    val isDangerous: Boolean = false,
    val children: List<FamilyNode> = emptyList()
)

data class ShaktiPeetha(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val locationEn: String,
    val locationHi: String,
    val bodyPartEn: String,   // New: Body part in English
    val bodyPartHi: String,   // New: Body part in Hindi
    val shaktiName: String,
    val bhairavaName: String  // New: The Shiva form
)

data class ElementalTemple(
    val elementEn: String,
    val elementHi: String,
    val name: String,
    val location: String,
    val description: String,
    val color: Color // To represent the element visually
)

data class Festival(
    val nameEn: String,
    val nameHi: String,
    val timing: String,
    val description: String
)

data class Jyotirlinga(
    val nameEn: String,
    val nameHi: String,
    val locationEn: String,
    val locationHi: String,
    val significance: String
)

data class ShivaSymbol(
    val nameEn: String,
    val nameHi: String,
    val descriptionEn: String,
    val descriptionHi: String,
    val icon: ImageVector
)

data class ShivaMantra(
    val title: String,
    val sanskrit: String,
    val transliteration: String,
    val meaning: String
)

data class DivineForm(
    val nameEn: String,
    val nameHi: String
)

// ====================================================================
// SECTION 3: THE MASSIVE REPOSITORY (EXPANDED DATA)
// ====================================================================

object ShivaRepository {

    // ----------------------------------------------------------------
    // 3.1 FULL LINEAGE
    // ----------------------------------------------------------------

    val satiParents = listOf(
        FamilyNode("Daksha Prajapati", "दक्ष प्रजापति", "Father", "पिता", "Son of Brahma. Held the Yajna where Sati immolated herself.", "ब्रह्मा के पुत्र।", EntityType.RISHI, Icons.Default.Male),
        FamilyNode("Prasuti", "प्रसूति", "Mother", "माता", "Daughter of Swayambhuva Manu.", "स्वायम्भुव मनु की पुत्री।", EntityType.RISHI, Icons.Default.Female),
        FamilyNode("24 Sisters", "२४ बहनें", "Sisters", "बहनें", "Includes Lakshmi, Saraswati, Aditi, Diti, and Anasuya.", "लक्ष्मी, सरस्वती आदि।", EntityType.DEITY, Icons.Default.Group)
    )

    val parvatiParents = listOf(
        FamilyNode("Himavan", "हिमवान", "Father", "पिता", "King of the Himalayas (Mountains).", "हिमालय राज।", EntityType.MOUNTAIN, Icons.Default.Landscape),
        FamilyNode("Mainavati", "मैनावती", "Mother", "माता", "Queen of the Himalayas.", "हिमालय की रानी।", EntityType.DEITY, Icons.Default.Female),
        FamilyNode("Mainak Parvat", "मैनाक पर्वत", "Brother", "भाई", "The mountain that retained its wings.", "पंखों वाला पर्वत।", EntityType.MOUNTAIN, Icons.Default.Cloud)
    )

    val divineChildren = listOf(
        FamilyNode(
            "Ganesha", "गणेश", "First Son", "प्रथम पुत्र",
            "Created from the turmeric paste of Parvati’s body. Remover of Obstacles.",
            "माता पार्वती के उबटन से प्रकट हुए। विघ्नहर्ता।",
            EntityType.DEITY, Icons.Default.Star,
            children = listOf(
                FamilyNode("Shubh", "शुभ", "Son", "पुत्र", "Auspiciousness", "शुभता", EntityType.DEITY),
                FamilyNode("Labh", "लाभ", "Son", "पुत्र", "Profit", "लाभ", EntityType.DEITY),
                FamilyNode("Santoshi Maa", "संतोषी माँ", "Daughter", "पुत्री", "Satisfaction", "संतोष", EntityType.DEITY)
            )
        ),
        FamilyNode(
            "Kartikeya", "कार्तिकेय", "Warrior Son", "सेनापति",
            "Born from Shiva's seed/heat. Commander of the Devas.",
            "शिव के तेज से उत्पन्न। देवताओं के सेनापति।",
            EntityType.DEITY, Icons.Default.Security
        ),
        FamilyNode(
            "Ashokasundari", "अशोकसुंदरी", "Daughter", "पुत्री",
            "Created from Kalpavriksha tree to reduce Parvati's loneliness.",
            "कल्पवृक्ष से उत्पन्न पुत्री।",
            EntityType.DEITY, Icons.Default.Park
        ),
        FamilyNode(
            "Mansa Devi", "मनसा देवी", "Serpent Daughter", "नाग कन्या",
            "Queen of Snakes. Mind-born daughter of Shiva.",
            "साँपों की देवी; शिव की मानस पुत्री।",
            EntityType.DEITY, Icons.Default.Spa
        ),
        FamilyNode(
            "Jyoti", "ज्योति", "Daughter", "पुत्री",
            "Embodiment of divine light/aura.",
            "दिव्य प्रकाश का स्वरूप।",
            EntityType.DEITY, Icons.Default.AutoAwesome
        )
    )

    val fierceChildren = listOf(
        FamilyNode(
            "Andhak", "अंधक", "Blind Son", "अंधकासुर",
            "Born when Parvati playfully covered Shiva's eyes from behind, plunging the entire cosmos into darkness. The heat generated from Shiva's third eye caused him to sweat, and from that perspiration, a blind, dark, and fierce boy was born. He was given to the childless Asura Hiranyaksha to raise. Driven by blind arrogance and unaware of his origins, he later performed penance to Brahma, became invincible, and tried to abduct Parvati herself. Shiva eventually impaled him on his trident, purifying his soul.",
            "जब पार्वती ने खेल-खेल में पीछे से शिव के नेत्र बंद कर दिए, तो पूरे ब्रह्मांड में अंधकार छा गया। शिव के तीसरे नेत्र की गर्मी से उन्हें पसीना आया, और उस पसीने से एक अंधे, काले और उग्र बालक का जन्म हुआ। उसे निःसंतान असुर हिरण्याक्ष को पालने के लिए दिया गया। अंधी कामवासना और अहंकार से प्रेरित होकर, उसने स्वयं पार्वती का अपहरण करने का प्रयास किया। अंततः शिव ने उसे अपने त्रिशूल पर टांगकर उसके पापों का नाश किया और उसे गण बना लिया।",
            EntityType.ASURA, Icons.Default.VisibilityOff, true
        ),
        FamilyNode(
            "Jalandhar", "जलंधर", "Ocean Son", "जलंधर",
            "Born from the fire of Shiva's anger (which he cast into the ocean) when Indra tried to attack him. The ocean raised this boy, who grew up to be a mighty Emperor of Asuras, conquering the three worlds. His immense power was sustained not just by his origin but by the supreme chastity (Pativrata Dharma) of his wife, Vrinda. He could not be defeated until Vishnu broke Vrinda's vow. His death represents the conflict between the fire of rage and the water of life.",
            "जब इंद्र ने शिव पर आक्रमण करने का प्रयास किया, तो शिव ने अपने क्रोध की अग्नि को समुद्र में फेंक दिया, जिससे जलंधर का जन्म हुआ। समुद्र ने इस बालक को पाला, जो बड़ा होकर असुरों का एक शक्तिशाली सम्राट बना। उसकी अपार शक्ति केवल उसकी उत्पत्ति से नहीं, बल्कि उसकी पत्नी वृंदा के सर्वोच्च सतीत्व (पतिव्रता धर्म) से थी। जब तक विष्णु ने वृंदा का व्रत नहीं तोड़ा, तब तक उसे हराया नहीं जा सका। उसकी मृत्यु क्रोध की अग्नि और जीवन के जल के बीच संघर्ष का प्रतिनिधित्व करती है।",
            EntityType.ASURA, Icons.Default.WaterDrop, true
        ),
        FamilyNode(
            "Luhitang (Mangal)", "लोहितांग (मंगल)", "Mars (The Red Planet)", "मंगल ग्रह",
            "Born from a drop of perspiration that fell from Shiva's brow onto the earth (Bhoomi) during deep meditation (some legends say during the grieving Tandava after Sati's death). Mother Earth raised him, earning him the name 'Bhumiputra'. He is red-complexioned like burning coal and is the deity of the planet Mars. He performed severe penance at Avantika (Ujjain) to please Shiva and was granted a place among the Navagrahas (Nine Planets). He represents energy, command, and martial prowess.",
            "गहरी समाधि (या सती की मृत्यु के बाद शोकपूर्ण तांडव) के दौरान शिव के माथे से पृथ्वी (भूमि) पर गिरे पसीने की एक बूंद से इनका जन्म हुआ। धरती माता ने उनका पालन-पोषण किया, जिससे उन्हें 'भूमिपुत्र' नाम मिला। वे जलते हुए कोयले की तरह लाल रंग के हैं और मंगल ग्रह के देवता हैं। उन्होंने शिव को प्रसन्न करने के लिए अवंतिका (उज्जैन) में कठोर तपस्या की और उन्हें नवग्रहों में स्थान दिया गया। वे ऊर्जा, आदेश और युद्ध कौशल का प्रतिनिधित्व करते हैं।",
            EntityType.PLANET, Icons.Default.Public, true
        ),
        FamilyNode(
            "Ayyappa", "अय्यप्पा", "Hari-Hara Putra", "हरि-हर पुत्र",
            "The divine son born from the union of Shiva (Hara) and Vishnu in his enchantress form, Mohini (Hari). He was born to defeat the demoness Mahishi, who had a boon that she could only be killed by a son of both Shiva and Vishnu. Abandoned on the banks of the Pampa river with a bell around his neck, he was adopted by the King of Pandalam. He is the eternal celibate (Naishtika Brahmachari) who unites Shaivism and Vaishnavism. His pilgrimage involves immense austerity.",
            "शिव (हर) और मोहिनी रूपी विष्णु (हरि) के मिलन से जन्मे दिव्य पुत्र। उनका जन्म महिषी नामक राक्षसी का वध करने के लिए हुआ था, जिसे वरदान था कि उसे केवल शिव और विष्णु की संतान ही मार सकती है। गले में घंटी के साथ पंपा नदी के तट पर मिले, उन्हें पंडालम के राजा ने गोद लिया था। वे शाश्वत ब्रह्मचारी हैं जो शैव और वैष्णव धर्म को एकजुट करते हैं। उनकी तीर्थयात्रा में अपार तपस्या शामिल है।",
            EntityType.DEITY, Icons.Default.SelfImprovement
        ),
        FamilyNode(
            "Sukesh", "सुकेश", "Adopted Son", "दत्तक पुत्र",
            "Originally the son of the Rakshasa Vidyutkesha, he was abandoned by his mother in a forest immediately after birth. Shiva and Parvati, flying overhead on Nandi, heard the infant's cries. Moved by compassion, Parvati requested Shiva to save him. Shiva granted him immediate maturity and a boon that his city would fly in the sky. He became the father of Malyavan, Sumali, and Mali, effectively starting the lineage of Rakshasas that led to Ravana and Kumbhakarna.",
            "मूल रूप से राक्षस विद्युत्केश के पुत्र, जिन्हें जन्म के तुरंत बाद उनकी मां ने जंगल में छोड़ दिया था। नंदी पर सवार शिव और पार्वती ने शिशु की पुकार सुनी। करुणा से प्रेरित होकर, पार्वती ने शिव से उसे बचाने का अनुरोध किया। शिव ने उसे तत्काल यौवन और एक वरदान दिया कि उसका शहर आकाश में उड़ सकेगा। वह माल्यवान, सुमाली और माली का पिता बना, जिसने राक्षसों के उस वंश की शुरुआत की जिसमें रावण और कुंभकर्ण जैसे योद्धा हुए।",
            EntityType.ASURA, Icons.Default.ChildCare
        ),
        FamilyNode(
            "Lord Hanuman", "हनुमान जी", "11th Rudra Avatar", "ग्यारहवें रुद्र अवतार",
            "Born from the divine energy of Shiva transmitted via Vayu Deva to Mata Anjana. He is the supreme devotee of Lord Rama and the embodiment of strength and celibacy.",
            "माता अंजना के गर्भ से जन्मे शिव के ११वें रुद्र अवतार। वे भगवान राम के परम भक्त और शक्ति व ब्रह्मचर्य के प्रतीक हैं।",
            EntityType.AVATAR, Icons.Default.Bolt
        )
    )




    val shaktiPeethas = listOf(
        ShaktiPeetha(1, "Hinglaj", "हिंगलाज", "Balochistan, Pakistan", "बलूचिस्तान, पाकिस्तान", "Brahmarandhra (Top of Head)", "ब्रह्मरंध्र (सिर का ऊपरी भाग)", "Kottari", "Bhimalochana"),
        ShaktiPeetha(2, "Sharkrar", "शर्कररे", "Karavipur, Pakistan", "कराची पास, पाकिस्तान", "Eyes", "नेत्र (आंखें)", "Mahishmardini", "Krodhish"),
        ShaktiPeetha(3, "Sugandha", "सुगंधा", "Shikarpur, Bangladesh", "शिकारपुर, बांग्लादेश", "Nose", "नासिका", "Sunanda", "Tryambak"),
        ShaktiPeetha(4, "Kashmir", "कश्मीर", "Amarnath, J&K", "अमरनाथ, जम्मू और कश्मीर", "Throat", "कंठ", "Mahamaya", "Trisandhyasvar"),
        ShaktiPeetha(5, "Jwalamukhi", "ज्वालामुखी", "Kangra, HP", "कांगड़ा, हिमाचल प्रदेश", "Tongue", "जीभ", "Siddhida (Ambika)", "Unmatta"),
        ShaktiPeetha(6, "Jalandhar", "जलंधर", "Jalandhar, Punjab", "जलंधर, पंजाब", "Left Breast", "बायां वक्ष", "Tripurmalini", "Bhishan"),
        ShaktiPeetha(7, "Vaidyanath", "वैद्यनाथ", "Deoghar, Jharkhand", "देवघर, झारखंड", "Heart", "हृदय", "Jai Durga", "Vaidyanath"),
        ShaktiPeetha(8, "Nepal", "नेपाल", "Pashupatinath, Nepal", "पशुपतिनाथ, नेपाल", "Both Knees", "दोनों घुटने", "Mahamaya", "Kapal"),
        ShaktiPeetha(9, "Manas", "मानस", "Manas Sarovar, Tibet", "मानसरोवर, तिब्बत", "Right Hand", "दायां हाथ", "Dakshayani", "Amar"),
        ShaktiPeetha(10, "Virja", "विरजा", "Jajpur, Odisha", "जाजपुर, ओडिशा", "Navel", "नाभि", "Virja", "Jagannath"),
        ShaktiPeetha(11, "Gandaki", "गंडकी", "Muktinath, Nepal", "मुक्तिनाथ, नेपाल", "Temple (Head)", "गंडस्थल (कनपटी)", "Gandaki Chandi", "Chakrapani"),
        ShaktiPeetha(12, "Bahula", "बाहुला", "Ketugram, WB", "केतुग्राम, बंगाल", "Left Arm", "बायां हाथ", "Bahula", "Bhiruk"),
        ShaktiPeetha(13, "Ujjaini", "उज्जयिनी", "Ujjain, MP", "उज्जैन, म.प्र.", "Elbow", "कोहनी", "Mangal Chandika", "Kapilambar"),
        ShaktiPeetha(14, "Tripura", "त्रिपुरा", "Udaipur, Tripura", "उदयपुर, त्रिपुरा", "Right Leg", "दायां पैर", "Tripura Sundari", "Tripuresh"),
        ShaktiPeetha(15, "Chattal", "चट्टल", "Chattogram, Bangladesh", "चटगांव, बांग्लादेश", "Right Arm", "दा दाहिना हाथ", "Bhawani", "Chandrashekhar"),
        ShaktiPeetha(16, "Trisrota", "त्रिस्रोता", "Jalpaiguri, WB", "जलपाईगुड़ी, बंगाल", "Left Leg", "बायां पैर", "Bhraamari", "Ambar"),
        ShaktiPeetha(17, "Kamakhya", "कामाख्या", "Guwahati, Assam", "गुवाहाटी, असम", "Genitals (Yoni)", "योनि", "Kamakhya", "Umananda"),
        ShaktiPeetha(18, "Prayag", "प्रयाग", "Prayagraj, UP", "प्रयागराज, उ.प्र.", "Finger", "हाथ की अंगुली", "Lalita", "Bhava"),
        ShaktiPeetha(19, "Jayanti", "जयंती", "Sylhet, Bangladesh", "सिलहट, बांग्लादेश", "Left Thigh", "बाईं जांघ", "Jayanti", "Kramadishwar"),
        ShaktiPeetha(20, "Yugadya", "युगाद्या", "Bardhaman, WB", "र्धमान, बंगाल", "Right Toe", "दाएं पैर का अंगूठा", "Bhootadhatri", "Ksheer Khandak"),
        ShaktiPeetha(21, "Kalipeeth", "कालीपीठ", "Kalighat, Kolkata", "कालीघाट, कोलकाता", "Right Toes", "दाएं पैर की उंगलियां", "Kalika", "Nakuleshwar"),
        ShaktiPeetha(22, "Kireet", "किरीट", "Murshidabad, WB", "मुर्शिदाबाद, बंगाल", "Crown", "मुकुट", "Vimala", "Sanwart"),
        ShaktiPeetha(23, "Varanasi", "वाराणसी", "Varanasi, UP", "वाराणसी, उ.प्र.", "Earring", "मणिकर्णिका (कुंडल)", "Vishalakshi", "Kaal Bhairav"),
        ShaktiPeetha(24, "Kanyashram", "कन्याश्रम", "Kanyakumari, TN", "कन्याकुमारी, तमिलनाडु", "Spine / Back", "पीठ", "Sarvani", "Nimish"),
        ShaktiPeetha(25, "Kurukshetra", "कुरुक्षेत्र", "Haryana", "हरियाणा", "Ankle Bone", "टखना", "Savitri", "Sthanu"),
        ShaktiPeetha(26, "Manibandh", "मणिबंध", "Pushkar, Rajasthan", "पुष्कर, राजस्थान", "Wrists", "कलाई", "Gayatri", "Sarvananda"),
        ShaktiPeetha(27, "Shrishail", "श्रीशैल", "Sylhet, Bangladesh", "सिलहट, बांग्लादेश", "Neck", "गला", "Mahalakshmi", "Sambaranand"),
        ShaktiPeetha(28, "Kanchi", "कांची", "Kanchipuram, TN", "कांचिपुरम, तमिलनाडु", "Skeleton", "कंकाल", "Devgarbha", "Ruru"),
        ShaktiPeetha(29, "Kalmadhav", "कालमाधव", "Amarkantak, MP", "अमरकंटक, म.प्र.", "Left Buttock", "बायां नितंब", "Kali", "Asitang"),
        ShaktiPeetha(30, "Shondesh", "शोणदेश", "Amarkantak, MP", "अमरकंटक, म.प्र.", "Right Buttock", "दायां नितंब", "Narmada", "Bhadrasen"),
        ShaktiPeetha(31, "Ramgiri", "रामगिरी", "Chitrakoot, UP", "चित्रकूट, उ.प्र.", "Right Breast", "दायां वक्ष", "Shivani", "Chanda"),
        ShaktiPeetha(32, "Vrindavan", "वृंदावन", "Mathura, UP", "मथुरा, उ.प्र.", "Hair", "केश (बाल)", "Uma", "Bhutesh"),
        ShaktiPeetha(33, "Shuchi", "शुचि", "Kanyakumari, TN", "कन्याकुमारी, तमिलनाडु", "Upper Teeth", "ऊपरी दांत", "Narayani", "Sanhar"),
        ShaktiPeetha(34, "Panchsagar", "पंचसागर", "Varanasi (Uncertain)", "अज्ञात (वाराणसी)", "Lower Teeth", "निचले दांत", "Varahi", "Maharudra"),
        ShaktiPeetha(35, "Karatoyatat", "करतोयातट", "Bogra, Bangladesh", "बोगरा, बांग्लादेश", "Left Anklet", "बायीं पायल (तल्प)", "Aparna", "Vaman"),
        ShaktiPeetha(36, "Shri Parvat", "श्री पर्वत", "Ladakh / Srisailam", "लद्दाख / श्रीशैलम", "Right Anklet", "दायीं पायल", "Sundari", "Sundaranand"),
        ShaktiPeetha(37, "Vibhash", "विभाष", "Medinipur, WB", "मेदिनीपुर, बंगाल", "Left Ankle", "बायां टखना", "Kapalini", "Sarvanand"),
        ShaktiPeetha(38, "Prabhas", "प्रभास", "Veraval, Gujarat", "वेरावल, गुजरात", "Stomach", "उदर (पेट)", "Chandrabhaga", "Vakratund"),
        ShaktiPeetha(39, "Bhairavparvat", "भैरवपर्वत", "Ujjain, MP", "उज्जैन, म.प्र.", "Upper Lip", "ऊपरी होंठ", "Avanti", "Lambkarna"),
        ShaktiPeetha(40, "Jansthan", "जनस्थान", "Nashik, Maharashtra", "नासिक, महाराष्ट्र", "Chin", "ठुड्डी", "Bhramari", "Vikritaksh"),
        ShaktiPeetha(41, "Sarvashail", "सर्वशैल", "Rajahmundry, AP", "राजमुंदरी, आंध्र प्रदेश", "Cheeks", "गाल", "Rakini", "Vatsanabh"),
        ShaktiPeetha(42, "Godavari", "गोदावरी", "Kotilingeswar, AP", "कोटिलिंगेश्वर, आंध्र", "Left Cheek", "बायां गाल", "Vishweshwari", "Dandapani"),
        ShaktiPeetha(43, "Ratnavali", "रत्नावली", "Hooghly, WB", "हुगली, बंगाल", "Right Shoulder", "दायां कंधा", "Kumari", "Shiva"),
        ShaktiPeetha(44, "Mithila", "मिथिला", "Indo-Nepal Border", "जनकपुर (नेपाल सीमा)", "Left Shoulder", "बायां कंधा", "Uma", "Mahodar"),
        ShaktiPeetha(45, "Nalhati", "नलहाटी", "Birbhum, WB", "बीरभूम, बंगाल", "Vocal Pipe", "नली", "Kalika", "Yogesh"),
        ShaktiPeetha(46, "Karnat", "कर्नाटक", "Himachal Pradesh", "हिमाचल प्रदेश", "Both Ears", "दोनों कान", "Jayadurga", "Abhiru"),
        ShaktiPeetha(47, "Vakreshwar", "वक्रेश्वर", "Birbhum, WB", "बीरभूम, बंगाल", "Mind (Mental body)", "मन", "Mahishmardini", "Vakranath"),
        ShaktiPeetha(48, "Yashor", "यशोर", "Jessore, Bangladesh", "जेशोर, बांग्लादेश", "Palms", "हथेलियां", "Yashoreshwari", "Chanda"),
        ShaktiPeetha(49, "Attahas", "अट्टहास", "Labhpur, WB", "लाभपुर, बंगाल", "Lips", "होंठ", "Phullara", "Vishvesh"),
        ShaktiPeetha(50, "Nandipur", "नंदीपुर", "Birbhum, WB", "बीरभूम, बंगाल", "Necklace", "गले का हार", "Nandini", "Nandikeshwar"),
        ShaktiPeetha(51, "Lanka", "लंका", "Trincomalee, Sri Lanka", "त्रंकोमाली, श्रीलंका", "Anklets", "पायल (नूपुर)", "Indrakshi", "Rakshaseshwar")
    )

    // ----------------------------------------------------------------
    // 3.3 FULL 108 NAMES OF SHIVA
    // ----------------------------------------------------------------

    val shiva108 = listOf(
        NameEntry(1, "Shiva", "शिव", "The Auspicious One"),
        NameEntry(2, "Maheshwara", "महेश्वर", "The Great Lord"),
        NameEntry(3, "Shambhu", "शम्भु", "Source of Happiness"),
        NameEntry(4, "Pinaki", "पिनाकी", "Holder of Pinaka Bow"),
        NameEntry(5, "Shashishekhara", "शशिशेखर", "Moon-crested"),
        NameEntry(6, "Vamadeva", "वामदेव", "Pleasing/Beautiful"),
        NameEntry(7, "Virupaksha", "विरूपाक्ष", "Odd-eyed"),
        NameEntry(8, "Kapardi", "कपर्दी", "With matted hair"),
        NameEntry(9, "Nilalohita", "नीललोहित", "Blue and Red"),
        NameEntry(10, "Shankara", "शंकर", "Giver of Peace"),
        NameEntry(11, "Shulapani", "शूलपाणि", "Holder of Trident"),
        NameEntry(12, "Khatvangi", "खटवांगी", "Holder of Club"),
        NameEntry(13, "Vishnuvallabha", "विष्णुवल्लभ", "Dear to Vishnu"),
        NameEntry(14, "Shipivishta", "शिपिविष्ट", "Radiant"),
        NameEntry(15, "Ambikanatha", "अम्बिकानाथ", "Lord of Ambika"),
        NameEntry(16, "Shrikantha", "श्रीकण्ठ", "Glorious Neck"),
        NameEntry(17, "Bhaktavatsala", "भक्तवत्सल", "Lover of Devotees"),
        NameEntry(18, "Bhava", "भव", "Existence"),
        NameEntry(19, "Sarva", "सर्व", "All-Pervading"),
        NameEntry(20, "Trilokesha", "त्रिलोकेश", "Lord of 3 Worlds"),
        NameEntry(21, "Shitikantha", "शितिकण्ठ", "White-necked"),
        NameEntry(22, "Shivapriya", "शिवप्रिय", "Beloved of Shakti"),
        NameEntry(23, "Ugra", "उग्र", "Fierce"),
        NameEntry(24, "Kapali", "कापाली", "Wearer of Skulls"),
        NameEntry(25, "Kamari", "कामारी", "Enemy of Kamadeva"),
        NameEntry(26, "Andhakasura Sudana", "अंधकासुर", "Slayer of Andhaka"),
        NameEntry(27, "Gangadhara", "गंगाधर", "Holder of Ganga"),
        NameEntry(28, "Lalataksha", "ललाटाक्ष", "Eye in Forehead"),
        NameEntry(29, "Kalakala", "कालकाल", "Death of Death"),
        NameEntry(30, "Kripanidhi", "कृपानिधि", "Ocean of Mercy"),
        NameEntry(31, "Bheema", "भीम", "Formidable"),
        NameEntry(32, "Parashu Hasta", "परशुहस्त", "Holder of Axe"),
        NameEntry(33, "Mrigapani", "मृगपाणि", "Holder of Deer"),
        NameEntry(34, "Jatadhara", "जटाधर", "Wearing Matted Hair"),
        NameEntry(35, "Kailashavasi", "कैलाशवासी", "Resident of Kailash"),
        NameEntry(36, "Kawachi", "कवची", "Armored"),
        NameEntry(37, "Kathora", "कठोर", "Hard/Stern"),
        NameEntry(38, "Tripurantaka", "त्रिपुरान्तक", "Destroyer of Tripura"),
        NameEntry(39, "Vrishanka", "वृषांक", "Bull Symbol"),
        NameEntry(40, "Vrishabharudha", "वृषभारूढ़", "Riding Bull"),
        NameEntry(41, "Bhasmoddhulita", "भस्मोद्धूलित", "Smeared with Ash"),
        NameEntry(42, "Samapriya", "सामप्रिय", "Lover of Sama Veda"),
        NameEntry(43, "Swaramaya", "स्वरमय", "Musical"),
        NameEntry(44, "Trayimurti", "त्रयीमूर्ति", "Form of Vedas"),
        NameEntry(45, "Anishvara", "अनीश्वर", "Having no superior"),
        NameEntry(46, "Sarvagya", "सर्वज्ञ", "All Knowing"),
        NameEntry(47, "Paramatma", "परमात्मा", "Supreme Soul"),
        NameEntry(48, "Somasurya", "सोमसूर्य", "Moon and Sun Eyes"),
        NameEntry(49, "Havi", "हवि", "Offering"),
        NameEntry(50, "Yagyamaya", "यज्ञमय", "Form of Yajna"),
        NameEntry(51, "Soma", "सोम", "With Moon/Sa-Uma"),
        NameEntry(52, "Panchavaktra", "पंचवक्त्र", "Five Faced"),
        NameEntry(53, "Sadashiva", "सदाशिव", "Eternal Shiva"),
        NameEntry(54, "Vishveshwara", "विश्वेश्वर", "Lord of Universe"),
        NameEntry(55, "Virabhadra", "वीरभद्र", "Foremost of Heroes"),
        NameEntry(56, "Gananatha", "गणनाथ", "Lord of Ganas"),
        NameEntry(57, "Prajapati", "प्रजापति", "Lord of Creatures"),
        NameEntry(58, "Hiranyareta", "हिरण्यरेता", "Golden Seed"),
        NameEntry(59, "Durdharsha", "दुर्धर्ष", "Invincible"),
        NameEntry(60, "Girisha", "गिरीश", "Lord of Mountains"),
        NameEntry(61, "Girisha", "गिरिश", "Sleeping on Mountain"),
        NameEntry(62, "Anagha", "अनघ", "Sinless"),
        NameEntry(63, "Bhujangabhushana", "भुजंगभूषण", "Snake Ornament"),
        NameEntry(64, "Bharga", "भर्ग", "Destroyer of Sins"),
        NameEntry(65, "Giridhanva", "गिरिधन्वा", "Mountain Bow"),
        NameEntry(66, "Giripriya", "गिरिप्रिय", "Lover of Mountains"),
        NameEntry(67, "Krittivasa", "कृत्तिवासा", "Wearer of Skin"),
        NameEntry(68, "Purarati", "पुराराति", "Enemy of Cities"),
        NameEntry(69, "Bhagavan", "भगवान", "Lord"),
        NameEntry(70, "Pramathadhipa", "प्रमथाधिप", "Lord of Spirits"),
        NameEntry(71, "Mrityunjaya", "मृत्युंजय", "Conqueror of Death"),
        NameEntry(72, "Sukshmatanu", "सूक्ष्मतनु", "Subtle Body"),
        NameEntry(73, "Jagadvyapi", "जगद्व्यापी", "All Pervading"),
        NameEntry(74, "Jagadguru", "जगद्गुरु", "Guru of World"),
        NameEntry(75, "Vyomakesha", "व्योमकेश", "Hair like Sky"),
        NameEntry(76, "Mahasenajanaka", "महासेनजनक", "Father of Kartikeya"),
        NameEntry(77, "Charuvikrama", "चारुविक्रम", "Beautiful Valor"),
        NameEntry(78, "Rudra", "रुद्र", "The Roarer"),
        NameEntry(79, "Bhootapati", "भूतपति", "Lord of Ghosts"),
        NameEntry(80, "Sthanu", "स्थाणु", "Firm/Immovable"),
        NameEntry(81, "Ahirbudhnya", "अहिर्बुध्न्य", "Deep Serpent"),
        NameEntry(82, "Digambara", "दिगम्बर", "Clothed in Directions"),
        NameEntry(83, "Ashtamurti", "अष्टमूर्ति", "Eight Formed"),
        NameEntry(84, "Anekatma", "अनेकात्मा", "Many Souled"),
        NameEntry(85, "Satvika", "सात्विक", "Pure"),
        NameEntry(86, "Shuddhavigraha", "शुद्धविग्रह", "Pure Form"),
        NameEntry(87, "Shashvata", "शाश्वत", "Eternal"),
        NameEntry(88, "Khandaparashu", "खण्डपरशु", "Broken Axe"),
        NameEntry(89, "Aja", "अज", "Unborn"),
        NameEntry(90, "Pashuvimochana", "पाशविमोचन", "Liberator"),
        NameEntry(91, "Mrida", "मृड", "Compassionate"),
        NameEntry(92, "Pashupati", "पशुपति", "Lord of Cattle"),
        NameEntry(93, "Deva", "देव", "God"),
        NameEntry(94, "Mahadeva", "महादेव", "Great God"),
        NameEntry(95, "Avayaya", "अव्यय", "Imperishable"),
        NameEntry(96, "Hari", "हरि", "Destroyer"),
        NameEntry(97, "Pushadantabhit", "पूषदन्तभित", "Breaker of Pushan's Teeth"),
        NameEntry(98, "Avyagra", "अव्यग्र", "Steady"),
        NameEntry(99, "Dakshadhwarahara", "दक्षध्वरह", "Destroyer of Daksha Yajna"),
        NameEntry(100, "Hara", "हर", "Remover"),
        NameEntry(101, "Bhaganetrabhid", "भगनेत्रभिद्", "Remover of Bhaga's Eyes"),
        NameEntry(102, "Avyakta", "अव्यक्त", "Unmanifest"),
        NameEntry(103, "Sahasraksha", "सहस्राक्ष", "Thousand Eyed"),
        NameEntry(104, "Sahasrapada", "सहस्रपाद", "Thousand Feet"),
        NameEntry(105, "Apavargaprada", "अपवर्गप्रद", "Giver of Liberation"),
        NameEntry(106, "Ananta", "अनन्त", "Infinite"),
        NameEntry(107, "Taraka", "तारक", "Liberator"),
        NameEntry(108, "Parameshwara", "परमेश्वर", "Supreme Lord")
    )
    // ----------------------------------------------------------------
    // 3.9 DIVINE GRANDCHILDREN (The Third Generation)
    // ----------------------------------------------------------------
    val divineGrandchildren = listOf(
        FamilyNode(
            "Shubh (Kshema)", "शुभ (क्षेम)", "Grandson (Son of Ganesha)", "पौत्र (गणेश-पुत्र)",
            "Born to Lord Ganesha and Mata Riddhi (Prosperity). While Ganesha removes obstacles, Shubh ensures the 'Auspiciousness' and security of what has been gained. He represents the safety of wealth and spiritual merit. In business traditions, he is worshipped on the right side of the ledger.",
            "भगवान गणेश और माता रिद्धि के पुत्र। जहां गणेश बाधाओं को दूर करते हैं, वहीं शुभ प्राप्त की गई चीजों की 'शुभता' और सुरक्षा सुनिश्चित करते हैं। वे धन और आध्यात्मिक पुण्य की सुरक्षा का प्रतिनिधित्व करते हैं। बही-खातों में उन्हें दाईं ओर पूजा जाता है।",
            EntityType.DEITY, Icons.Default.Verified
        ),
        FamilyNode(
            "Labh", "लाभ", "Grandson (Son of Ganesha)", "पौत्र (गणेश-पुत्र)",
            "Born to Lord Ganesha and Mata Siddhi (Spiritual Power). He is the personification of 'Profit'—both material and spiritual. Without Labh, efforts do not yield results. Together with his brother Shubh, they complete the circle of worldly success: removing obstacles (Ganesha) -> creating security (Shubh) -> generating gain (Labh).",
            "भगवान गणेश और माता सिद्धि के पुत्र। वे 'लाभ' (भौतिक और आध्यात्मिक दोनों) के मानवीकरण हैं। लाभ के बिना, प्रयासों का कोई परिणाम नहीं निकलता। अपने भाई शुभ के साथ मिलकर, वे सांसारिक सफलता का चक्र पूरा करते हैं: बाधा निवारण (गणेश) -> सुरक्षा (शुभ) -> प्राप्ति (लाभ)।",
            EntityType.DEITY, Icons.Default.AccountBalance
        ),
        FamilyNode(
            "Santoshi Maa", "संतोषी माँ", "Granddaughter (Daughter of Ganesha)", "पौत्री (गणेश-पुत्री)",
            "Born from the desire of Ganesha's sons for a sister during Raksha Bandhan. Divine fire emerged from Ganesha's consorts, creating a goddess of supreme 'Satisfaction' (Santosh). She is gentle, benevolent, and wields a sword and trident. Worshiping her on Fridays brings domestic peace and contentment, removing the sorrow of poverty.",
            "रक्षाबंधन के दौरान गणेश के पुत्रों द्वारा बहन की इच्छा से इनका जन्म हुआ। गणेश की पत्नियों से दिव्य अग्नि प्रकट हुई, जिसने परम 'संतोष' की देवी को जन्म दिया। वे सौम्य और परोपकारी हैं। शुक्रवार को उनकी पूजा करने से घरेलू शांति और संतोष मिलता है और दरिद्रता का नाश होता है।",
            EntityType.DEITY, Icons.Default.Favorite
        ),
        FamilyNode(
            "King Yayati", "राजा ययाति", "Grandson (Son of Ashokasundari)", "दौहित्र (अशोकसुंदरी-पुत्र)",
            "The son of Shiva's daughter Ashokasundari and the lunar king Nahusha. He became a Chakravartin Samrat (Universal Ruler). He is a pivotal figure in Indian history. Though a great king, he was cursed with premature old age by Sage Shukracharya but exchanged it with his son Puru's youth. His life teaches the futility of sensory indulgence.",
            "शिव की पुत्री अशोकसुंदरी और चंद्रवंशी राजा नहुष के पुत्र। वे एक चक्रवर्ती सम्राट बने। वे भारतीय इतिहास में एक महत्वपूर्ण व्यक्ति हैं। एक महान राजा होने के बावजूद, उन्हें ऋषि शुक्राचार्य द्वारा समय से पहले बुढ़ापे का श्राप मिला था, जिसे उन्होंने अपने पुत्र पुरु के यौवन के साथ बदल लिया।",
            EntityType.RISHI, Icons.Default.WorkspacePremium
        )
    )

    // ----------------------------------------------------------------
    // 3.10 DIVINE GREAT-GRANDCHILDREN (The Epic Connections)
    // ----------------------------------------------------------------
    val divineGreatGrandchildren = listOf(
        FamilyNode(
            "Yadu", "यदु", "Great-Grandson (Son of Yayati)", "प्रपौत्र (ययाति-पुत्र)",
            "The eldest son of King Yayati. Because he refused to exchange his youth with his father's old age (citing righteousness), Yayati cursed him that he would never be a King. However, from his lineage came the 'Yadavas', the dynasty in which Lord Krishna would eventually incarnate. Thus, Shiva's lineage connects directly to Vishnu's Avatar.",
            "राजा ययाति के सबसे बड़े पुत्र। चूंकि उन्होंने अपने पिता के बुढ़ापे के साथ अपने यौवन का आदान-प्रदान करने से इनकार कर दिया था, इसलिए ययाति ने उन्हें श्राप दिया कि वे कभी राजा नहीं बनेंगे। हालाँकि, उनके वंश से 'यादव' आए, जिस वंश में अंततः भगवान कृष्ण ने अवतार लिया।",
            EntityType.AVATAR, Icons.Default.History
        ),
        FamilyNode(
            "Puru", "पुरु", "Great-Grandson (Son of Yayati)", "प्रपौत्र (ययाति-पुत्र)",
            "The youngest son of Yayati. He dutifully accepted his father's old age, allowing Yayati to enjoy sensual pleasures for another thousand years. Pleased by this sacrifice, Yayati named him the heir to the throne. From Puru descended the 'Pauravas' and the 'Kuru' dynasty, leading to the Pandavas and Kauravas of the Mahabharata.",
            "ययाति के सबसे छोटे पुत्र। उन्होंने कर्तव्यपूर्वक अपने पिता के बुढ़ापे को स्वीकार कर लिया। इस त्याग से प्रसन्न होकर, ययाति ने उन्हें सिंहासन का उत्तराधिकारी नामित किया। पुरु से 'पौरव' और 'कुरु' वंश चला, जिससे महाभारत के पांडव और कौरव उत्पन्न हुए।",
            EntityType.RISHI, Icons.Default.Groups
        )
    )
    // ----------------------------------------------------------------
    // 3.4 FULL 108 NAMES OF PARVATI
    // ----------------------------------------------------------------
    val parvati108 = listOf(
        NameEntry(1, "Aadya", "आद्या", "First Power"),
        NameEntry(2, "Aarya", "आर्या", "Noble"),
        NameEntry(3, "Abhavya", "अभाव्या", "Improper (to enemies)"),
        NameEntry(4, "Agni Jwala", "अग्निज्वाला", "Fire Flame"),
        NameEntry(5, "Ahankara", "अहंकारा", "Pride"),
        NameEntry(6, "Ameyaa", "अमेया", "Immeasurable"),
        NameEntry(7, "Ananta", "अनंता", "Infinite"),
        NameEntry(8, "Anantaguna", "अनंतगुणा", "Infinite Virtues"),
        NameEntry(9, "Anekashastra", "अनेकशस्त्र", "Many Weapons"),
        NameEntry(10, "Anekaastra", "अनेकास्त्र", "Many Missiles"),
        NameEntry(11, "Anekavarana", "अनेकवर्णा", "Many Colors"),
        NameEntry(12, "Aparna", "अपर्णा", "Leafless Fast"),
        NameEntry(13, "Apraudha", "अप्रौढा", "Youthful"),
        NameEntry(14, "Bahula", "बाहुला", "Many Forms"),
        NameEntry(15, "Bahulaprema", "बाहुलप्रेमा", "Loved by Many"),
        NameEntry(16, "Balaprada", "बलप्रदा", "Strength Giver"),
        NameEntry(17, "Bhavani", "भवानी", "Consort of Bhava"),
        NameEntry(18, "Bhavamochani", "भवमोचनी", "Liberator of World"),
        NameEntry(19, "Bhavaprita", "भवप्रीता", "Loved by Universe"),
        NameEntry(20, "Bhavya", "भव्या", "Grand"),
        NameEntry(21, "Brahmi", "ब्राह्मी", "Power of Brahma"),
        NameEntry(22, "Brahmavadini", "ब्रह्मवादिनी", "Knower of Brahma"),
        NameEntry(23, "Buddhi", "बुद्धि", "Intellect"),
        NameEntry(24, "Buddhida", "बुद्धिदा", "Giver of Wisdom"),
        NameEntry(25, "Chamunda", "चामुंडा", "Slayer of Chanda Munda"),
        NameEntry(26, "Chandaghanta", "चंद्रघंटा", "Moon Bell"),
        NameEntry(27, "ChandaMundaVinashini", "चण्डमुण्ड", "Destroyer of Chanda Munda"),
        NameEntry(28, "Chinta", "चिंता", "Thought"),
        NameEntry(29, "Chita", "चिता", "Pyre"),
        NameEntry(30, "Chitra", "चित्रा", "Picturesque"),
        NameEntry(31, "Chiti", "चिति", "Thinking Mind"),
        NameEntry(32, "Dakshakanya", "दक्षकन्या", "Daughter of Daksha"),
        NameEntry(33, "Dakshayajnavinashini", "दक्षयज्ञ", "Destroyer of Daksha Yajna"),
        NameEntry(34, "Devamata", "देवमाता", "Mother of Gods"),
        NameEntry(35, "Durga", "दुर्गा", "Invincible"),
        NameEntry(36, "Ekakanya", "एककन्या", "Girl Child"),
        NameEntry(37, "Ghorarupa", "घोररूपा", "Fierce Form"),
        NameEntry(38, "Gyana", "ज्ञाना", "Knowledge"),
        NameEntry(39, "Jalodari", "जलोदरी", "Abode of Water"),
        NameEntry(40, "Jaya", "जया", "Victorious"),
        NameEntry(41, "Kalaratri", "कालरात्रि", "Night of Death"),
        NameEntry(42, "Kishori", "किशोरी", "Young Girl"),
        NameEntry(43, "Kalamanjir", "कलमंजीर", "Musical Anklet"),
        NameEntry(44, "Karala", "कराला", "Wide Opening"),
        NameEntry(45, "Katyayani", "कात्यायनी", "Worshipped by Katya"),
        NameEntry(46, "Kaumari", "कौमारी", "Adolescent"),
        NameEntry(47, "Kriya", "क्रिया", "Action"),
        NameEntry(48, "Krura", "क्रूरा", "Cruel (to demons)"),
        NameEntry(49, "Lakshmi", "लक्ष्मी", "Goddess of Wealth"),
        NameEntry(50, "Maheshwari", "माहेश्वरी", "Power of Mahesh"),
        NameEntry(51, "Matangi", "मातंगी", "Goddess of Matanga"),
        NameEntry(52, "MadhuKaitabha", "मधुकैटभ", "Slayer of Madhu Kaitabh"),
        NameEntry(53, "Mahabala", "महाबला", "Great Strength"),
        NameEntry(54, "Mahatapa", "महातपा", "Great Penance"),
        NameEntry(55, "Mahodar", "महोदर", "Great Belly"),
        NameEntry(56, "Manah", "मनः", "Mind"),
        NameEntry(57, "Matangamunipujita", "मातंगमुनि", "Worshipped by Matanga"),
        NameEntry(58, "Muktakesha", "मुक्तकेशी", "Loose Hair"),
        NameEntry(59, "Narayani", "नारायणी", "Aspect of Vishnu"),
        NameEntry(60, "NishumbhaShumbha", "निशुम्भशुम्भ", "Slayer of Shumbha Nishumbha"),
        NameEntry(61, "MahishasuraMardini", "महिषासुर", "Slayer of Mahishasura"),
        NameEntry(62, "Nitya", "नित्या", "Eternal"),
        NameEntry(63, "Patala", "पाटला", "Red Color"),
        NameEntry(64, "Patalavati", "पाटलावती", "Wearing Red"),
        NameEntry(65, "Parameshvari", "परमेश्वरी", "Supreme Goddess"),
        NameEntry(66, "Pattambaraparidhana", "पट्टाम्बर", "Wearing Silk"),
        NameEntry(67, "Pinakadharini", "पिनाकधारिणी", "Holding Trident"),
        NameEntry(68, "Pratyaksha", "प्रत्यक्ष", "Real"),
        NameEntry(69, "Praudha", "प्रौढा", "Old"),
        NameEntry(70, "Purushaakriti", "पुरुषाकृति", "Manly Form"),
        NameEntry(71, "Ratnapriya", "रत्नप्रिया", "Lover of Jewels"),
        NameEntry(72, "Raudramukhi", "रौद्रमुखी", "Fierce Face"),
        NameEntry(73, "Saadhvi", "साध्वी", "Virtuous"),
        NameEntry(74, "Sadagati", "सदागति", "Always Moving"),
        NameEntry(75, "Sarvastra", "सर्वास्त्र", "Knower of All Missiles"),
        NameEntry(76, "Sarvadanavaghatini", "सर्वदानव", "Slayer of All Demons"),
        NameEntry(77, "Sarvamantramayi", "सर्वमंत्रमयी", "Possessing All Mantras"),
        NameEntry(78, "Sarvashastramayi", "सर्वशास्त्रमयी", "Possessing All Weapons"),
        NameEntry(79, "Sarvavahanavahana", "सर्ववाहन", "Riding All Vehicles"),
        NameEntry(80, "Sarvavidya", "सर्वविद्या", "Knowledgeable"),
        NameEntry(81, "Sati", "सती", "One who got burned"),
        NameEntry(82, "Satta", "सत्ता", "Existence"),
        NameEntry(83, "Satya", "सत्या", "Truth"),
        NameEntry(84, "Satyanandasvarupini", "सत्यानंद", "Form of Truth and Bliss"),
        NameEntry(85, "Savita", "सविता", "Sun"),
        NameEntry(86, "Shaambhavi", "शाम्भवी", "Consort of Shambhu"),
        NameEntry(87, "Shivadooti", "शिवदूती", "Ambassador of Shiva"),
        NameEntry(88, "Shooldharini", "शूलधारिणी", "Holder of Pike"),
        NameEntry(89, "Sundari", "सुन्दरी", "Beautiful"),
        NameEntry(90, "Sursundari", "सुरसुन्दरी", "Beautiful Goddess"),
        NameEntry(91, "Tapasvini", "तपस्विनी", "Ascetic"),
        NameEntry(92, "Trinetra", "त्रिनेत्र", "Three Eyed"),
        NameEntry(93, "Varahi", "वाराही", "Boar Faced"),
        NameEntry(94, "Vaishnavi", "वैष्णवी", "Invincible"),
        NameEntry(95, "Vandurga", "वनदुर्गा", "Forest Goddess"),
        NameEntry(96, "Vikrama", "विक्रमा", "Violent"),
        NameEntry(97, "Vimalauttkarshini", "विमलौत्कर्षिणी", "Provider of Joy"),
        NameEntry(98, "Vishnumaya", "विष्णुमाया", "Illusion of Vishnu"),
        NameEntry(99, "Vriddhamata", "वृद्धमाता", "Old Mother"),
        NameEntry(100, "Yati", "यति", "Ascetic"),
        NameEntry(101, "Yuvati", "युवती", "Young Woman"),
        NameEntry(102, "Parvati", "पार्वती", "She of the Mountain"),
        NameEntry(103, "Gauri", "गौरी", "Fair Complexioned"),
        NameEntry(104, "Uma", "उमा", "Mother"),
        NameEntry(105, "Haimavati", "हैमवती", "Daughter of Himavan"),
        NameEntry(106, "Jagadmata", "जगन्माता", "Mother of Universe"),
        NameEntry(107, "Kameshwari", "कामेश्वरी", "Lord of Desires"),
        NameEntry(108, "Lalita", "ललिता", "Playful")
    )

    // ----------------------------------------------------------------
    // 3.5 THE 12 JYOTIRLINGAS
    // ----------------------------------------------------------------
    val jyotirlingas = listOf(
        Jyotirlinga("Somnath", "सोमनाथ", "Gujarat", "गुजरात", "First Jyotirlinga"),
        Jyotirlinga("Mallikarjuna", "मल्लिकार्जुन", "Andhra Pradesh", "आंध्र प्रदेश", "Shiva & Parvati together"),
        Jyotirlinga("Mahakaleshwar", "महाकालेश्वर", "Ujjain, MP", "मध्य प्रदेश", "Dakshinamurti (South facing)"),
        Jyotirlinga("Omkareshwar", "ओंकारेश्वर", "Khandwa, MP", "मध्य प्रदेश", "Om Shape Island"),
        Jyotirlinga("Kedarnath", "केदारनाथ", "Uttarakhand", "उत्तराखंड", "Himalayas"),
        Jyotirlinga("Bhimashankar", "भीमाशंकर", "Maharashtra", "महाराष्ट्र", "Source of Bhima River"),
        Jyotirlinga("Kashi Vishwanath", "काशी विश्वनाथ", "Varanasi, UP", "उत्तर प्रदेश", "City of Light"),
        Jyotirlinga("Trimbakeshwar", "त्र्यम्बकेश्वर", "Nashik, MH", "महाराष्ट्र", "Source of Godavari"),
        Jyotirlinga("Vaidyanath", "वैद्यनाथ", "Deoghar, JH", "झारखंड", "Healer Lord"),
        Jyotirlinga("Nageshwar", "नागेश्वर", "Gujarat", "गुजरात", "Lord of Snakes"),
        Jyotirlinga("Rameshwar", "रामेश्वर", "Tamil Nadu", "तमिलनाडु", "Worshipped by Rama"),
        Jyotirlinga("Grishneshwar", "घृष्णेश्वर", "Ellora, MH", "महाराष्ट्र", "Last Jyotirlinga")
    )
    // ----------------------------------------------------------------
    // 3.7 SYMBOLISM (ICONOGRAPHY)
    // ----------------------------------------------------------------
    val symbolism = listOf(
        ShivaSymbol(
            "Trishul (Trident)", "त्रिशूल",
            "Represents the three Gunas (Sattva, Rajas, Tamas). Shiva rules over them but is beyond them (Nirguna). ",
            "तीन गुणों (सत्व, रज, तम) का प्रतीक। शिव इनके स्वामी हैं परंतु स्वयं निर्गुण हैं।",
            Icons.Default.FormatItalic // Placeholder icon, use a Fork/Trident icon if available
        ),
        ShivaSymbol(
            "Damru (Drum)", "डमरू",
            "Represents the cosmic sound 'Om' and the alphabet/grammar (Maheshwara Sutras). It symbolizes Creation.",
            "ब्रह्मांडीय ध्वनि 'ओम' और व्याकरण का प्रतीक। यह सृजन का नाद है।",
            Icons.Default.MusicNote
        ),
        ShivaSymbol(
            "Vasuki (Snake)", "वासुकि नाग",
            "Coiled three times representing Past, Present, Future. Symbolizes fearlessness and control over ego.",
            "काल (समय) पर नियंत्रण और निर्भयता का प्रतीक। यह अहंकार को वश में रखने को दर्शाता है।",
            Icons.Default.Waves
        ),
        ShivaSymbol(
            "Crescent Moon", "चंद्रमा",
            "Symbolizes that Shiva is the master of Time (Kala). Waxing and waning represents the cycle of nature.",
            "समय (काल) पर नियंत्रण। यह प्रकृति के चक्र का प्रतीक है।",
            Icons.Default.NightlightRound
        ),
        ShivaSymbol(
            "Ganga", "गंगा",
            "Flowing from his matted hair, she represents the flow of knowledge and purity that purifies the soul.",
            "जटाओं से बहती गंगा ज्ञान के प्रवाह और पवित्रता का प्रतीक है।",
            Icons.Default.WaterDrop
        ),
        ShivaSymbol(
            "Third Eye", "तीसरा नेत्र",
            "The eye of wisdom and destruction of ignorance/desire (Kama). When opened, it burns illusion to ashes.",
            "ज्ञान चक्षु। इसके खुलने पर अज्ञान और वासना भस्म हो जाती है।",
            Icons.Default.Visibility
        ),
        ShivaSymbol(
            "Rudraksha", "रुद्राक्ष",
            "Means 'Tears of Rudra'. Represents compassion for humanity's suffering.",
            "रूद्र के आंसू। यह मानवता के प्रति करुणा का प्रतीक है।",
            Icons.Default.Grain
        ),
        ShivaSymbol(
            "Nandi (Bull)", "नंदी",
            "Symbolizes Dharma (Righteousness) and eternal waiting (Patience). Dharma is Shiva's vehicle.",
            "धर्म और अनंत धैर्य का प्रतीक। धर्म ही शिव का वाहन है।",
            Icons.Default.Pets
        )
    )

    // ----------------------------------------------------------------
    // 3.8 MANTRAS
    // ----------------------------------------------------------------
    val mantras = listOf(
        ShivaMantra(
            "Panchakshari Mantra",
            "ॐ नमः शिवाय",
            "Om Namah Shivaya",
            "I bow to Shiva. It purifies the 5 elements within the body."
        ),
        ShivaMantra(
            "Mahamrityunjaya Mantra",
            "ॐ त्र्यम्बकं यजामहे सुगन्धिं पुष्टिवर्धनम्।\nउर्वारुकमिव बन्धनान् मृत्योर्मुक्षीय मामृतात्॥",
            "Om Tryambakam Yajamahe Sugandhim Pushti-Vardhanam...",
            "We worship the Three-Eyed One... liberate us from death for the sake of immortality."
        ),
        ShivaMantra(
            "Rudra Gayatri",
            "ॐ तत्पुरुषाय विद्महे महादेवाय धीमहि।\nतन्नो रुद्रः प्रचोदयात्॥",
            "Om Tatpurushaya Vidmahe Mahadevaya Dhimahi...",
            "May we know that Supreme Person, may we meditate on Mahadeva, may Rudra guide us."
        )
    )
    // ----------------------------------------------------------------
    // 3.11 PANCHA BHOOTA STHALAS (The 5 Elements)
    // ----------------------------------------------------------------
    val panchaBhoota = listOf(
        ElementalTemple(
            "Earth (Prithvi)", "पृथ्वी (भूमि)",
            "Ekambareswarar Temple", "Kanchipuram, TN",
            "Here, the Lingam is made of sand and must be protected from water abhishek. It symbolizes the solidity of creation.",
            Color(0xFF795548) // Brown
        ),
        ElementalTemple(
            "Water (Jala)", "जल (पानी)",
            "Jambukeswarar Temple", "Thiruvanaikaval, TN",
            "The sanctum has a perennial underground water stream. The Lingam is always submerged or wet.",
            Color(0xFF0277BD) // Blue
        ),
        ElementalTemple(
            "Fire (Agni)", "अग्नि (आग)",
            "Arunachaleswarar Temple", "Tiruvannamalai, TN",
            "Shiva appeared here as a massive column of fire. It represents the light of consciousness.",
            Color(0xFFD84315) // Fire Orange
        ),
        ElementalTemple(
            "Air (Vayu)", "वायु (हवा)",
            "Srikalahasti Temple", "Andhra Pradesh",
            "The oil lamp inside the sanctum flickers constantly despite there being no window, representing the movement of air.",
            Color(0xFF90A4AE) // Airy Grey
        ),
        ElementalTemple(
            "Space (Akasha)", "आकाश (शून्य)",
            "Thillai Nataraja Temple", "Chidambaram, TN",
            "Represents the formless space. The 'Chidambara Rahasyam' is an empty space behind a curtain, signifying God is formless.",
            Color(0xFF263238) // Cosmic Void
        )
    )

    // ----------------------------------------------------------------
    // 3.12 SACRED FESTIVALS
    // ----------------------------------------------------------------
    val festivals = listOf(
        Festival(
            "Maha Shivaratri", "महाशिवरात्रि",
            "Phalguna (Feb/March)",
            "The 'Great Night of Shiva'. Marks the night Shiva performs the heavenly dance (Tandava) and his marriage to Parvati. Devotees fast and stay awake all night."
        ),
        Festival(
            "Pradosham", "प्रदोष व्रत",
            "Every 13th Lunar Day",
            "Occurs twice a month (Trayodashi). The twilight time (sunset) is believed to be when Shiva dances on Nandi's horns to remove the world's karma."
        ),
        Festival(
            "Shravan Maas", "श्रावण मास",
            "July-August",
            "The holiest month dedicated to Shiva. It is believed that during the Samudra Manthan, Shiva drank the Halahala poison in this month."
        ),
        Festival(
            "Kartik Purnima", "कार्तिक पूर्णिमा",
            "November",
            "Also known as 'Tripuri Purnima', celebrating Shiva's destruction of the demon Tripurasura and his three flying cities."
        )
    )
    val tabs = listOf(
        "Family", "Shakti Peethas", "Pancha Bhoota", "Festivals", // Added new tabs
        "Symbols", "Mantras", "108 Names", "Jyotirlingas", "Forms"
    )
    // ----------------------------------------------------------------
    // 3.6 FORMS AND AVATARS
    // ----------------------------------------------------------------
    val navDurga = listOf(
        DivineForm("Shailaputri", "शैलपुत्री"),
        DivineForm("Brahmacharini", "ब्रह्मचारिणी"),
        DivineForm("Chandraghanta", "चंद्रघंटा"),
        DivineForm("Kushmanda", "कुष्माण्डा"),
        DivineForm("Skandamata", "स्कंदमाता"),
        DivineForm("Katyayani", "कात्यायनी"),
        DivineForm("Kalaratri", "कालरात्रि"),
        DivineForm("Mahagauri", "महागौरी"),
        DivineForm("Siddhidatri", "सिद्धिदात्री")
    )

    val rudras = listOf(
        DivineForm("Kapali", "कपाली"),
        DivineForm("Pingala", "पिंगल"),
        DivineForm("Bheema", "भीम"),
        DivineForm("Virupaksha", "विरूपाक्ष"),
        DivineForm("Vilohita", "विलोहित"),
        DivineForm("Shasta", "शास्ता"),
        DivineForm("Ajapaad", "अजपाद"),
        DivineForm("Ahirbudhnya", "अहिर्बुध्न्य"),
        DivineForm("Shambhu", "शम्भु"),
        DivineForm("Chanda", "चण्ड"),
        DivineForm("Bhava", "भव")
    )

    val dasaMahavidya = listOf(
        DivineForm("Kali", "काली"),
        DivineForm("Tara", "तारा"),
        DivineForm("Tripura Sundari", "त्रिपुरसुन्दरी"),
        DivineForm("Bhuvaneshwari", "भुवनेश्वरी"),
        DivineForm("Bhairavi", "भैरवी"),
        DivineForm("Chhinnamasta", "छिन्नमस्ता"),
        DivineForm("Dhumavati", "धूमावती"),
        DivineForm("Bagalamukhi", "बगलामुखी"),
        DivineForm("Matangi", "मातंगी"),
        DivineForm("Kamala", "कमला")
    )

    val matrikas = listOf(
        DivineForm("Brahmi", "ब्राह्मी"),
        DivineForm("Maheshwari", "माहेश्वरी"),
        DivineForm("Kaumari", "कौमारी"),
        DivineForm("Vaishnavi", "वैष्णवी"),
        DivineForm("Varahi", "वाराही"),
        DivineForm("Indrani", "इन्द्राणी"),
        DivineForm("Chamunda", "चामुंडा"),
        DivineForm("Narasimhi", "नारसिंही")
    )

    val shivaAvatars = listOf(
        DivineForm("Virabhadra", "वीरभद्र (दक्ष यज्ञ विध्वंस)"),
        DivineForm("Bhairava", "भैरव (अधर्म संहार)"),
        DivineForm("Ashwatthama", "अश्वत्थामा (धर्म-रक्षा)"),
        DivineForm("Hanuman", "हनुमान (राम-कार्य)"),
        DivineForm("Nandi", "नंदी (शिव-सेवा)"),
        DivineForm("Durvasa", "दुर्वासा (धर्म-परीक्षा)"),
        DivineForm("Sharabha", "शरभ (नरसिंह-उग्र शमन)"),
        DivineForm("Girisha", "गिरीश (पर्वत-तत्त्व)"),
        DivineForm("Pippalada", "पिप्पलाद (शनि शमन)"),
        DivineForm("Rishabha", "ऋषभ (योग-प्रचार)"),
        DivineForm("Yatinath", "यती (वैराग्य)"),
        DivineForm("Krishnadarshan", "कृष्णदर्शन (लीला)"),
        DivineForm("Avadhut", "अवधान (तप)"),
        DivineForm("Kalagnirudra", "कालाग्निरुद्र (प्रलय-तत्त्व)"),
        DivineForm("Bhikshatana", "भिक्षाटन (अहंकार नाश)"),
        DivineForm("Sureshwara", "सुरेश्वर (देव-रक्षा)"),
        DivineForm("Brahmachari", "ब्रह्मचारी (तपस्या)"),
        DivineForm("Avatareshwara", "अवतारेश्वर (लोक-रक्षा)"),
        DivineForm("Sadashiva", "सदाशिव (परम तत्त्व)")
    )

    val vedicRoots = listOf(
        DivineForm("Rudra", "रुद्र (ऋग्वेद/यजुर्वेद)"),
        DivineForm("Mahadeva", "महादेव (श्वेताश्वतर उपनिषद)"),
        DivineForm("Sadasiva", "सदाशिव (परम तत्त्व)"),
        DivineForm("Devi/Ambika", "देवी/अम्बिका (ऋग्वेद)"),
        DivineForm("Vak", "वाक् (वाणी)"),
        DivineForm("Ratri", "रात्रि (अंधकार/विश्राम)"),
        DivineForm("Shree", "श्री (समृद्धि)")
    )
}
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun ShivDevScreen() {
    val selectedTab = remember { mutableIntStateOf(0) } // Fixed 'by' error here
    val tabs = listOf("Family (परिवार)", "Peethas (पीठ)", "Names (नाम)", "Jyotirlinga (ज्योतिर्लिंग)", "Forms (रूप)", "Symbols (प्रतीक)", "Mantras (मंत्र)", "Elements (तत्व)", "Festivals (त्यौहार)")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Brahmānda Encyclopedia", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black, color = CosmicTheme.MaheshaBlue)
                        Text("Shiva-Shakti Tattva (शिव-शक्ति तत्त्व)", style = MaterialTheme.typography.labelSmall, color = CosmicTheme.Subtext)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White),
                actions = { IconButton(onClick = { /* Info Button */ }) { Icon(Icons.Default.MenuBook, null, tint = CosmicTheme.MaheshaBlue) } }
            )
        }, containerColor = Color.White
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            ScrollableTabRow(
                selectedTabIndex = selectedTab.value, containerColor = Color.White, edgePadding = 16.dp, divider = {},
                indicator = { tabPositions -> TabRowDefaults.SecondaryIndicator(Modifier.tabIndicatorOffset(tabPositions[selectedTab.value]), height = 3.dp, color = CosmicTheme.RudraFire) }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab.value == index, onClick = { selectedTab.value = index },
                        text = { Text(title, color = if (selectedTab.value == index) CosmicTheme.MaheshaBlue else CosmicTheme.Subtext, fontWeight = if (selectedTab.value == index) FontWeight.Bold else FontWeight.Normal, fontSize = 13.sp) }
                    )
                }
            }
            Crossfade(targetState = selectedTab.value, animationSpec = tween(400), label = "MainContentArea") { targetIndex ->
                LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    when (targetIndex) {
                        0 -> familyTabContent()
                        1 -> peethasTabContent()
                        2 -> namesTabContent()
                        3 -> jyotirlingaTabContent()
                        4 -> formsTabContent()
                        5 -> symbolismTabContent()
                        6 -> mantrasTabContent()
                        7 -> elementalTabContent()
                        8 -> festivalsTabContent()
                    }
                    item { Spacer(modifier = Modifier.height(100.dp)) }
                }
            }
        }
    }
}

fun LazyListScope.familyTabContent() {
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
                        painter = painterResource(R.drawable.xtv4dnpjphrmt0cw289r2dnccc),
                        contentDescription = "Shiva Family Expanded",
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
                .height(280.dp)
                .padding(bottom = 16.dp)
                .clickable { isImageExpanded.value = true }, // Opens image on click
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.xtv4dnpjphrmt0cw289r2dnccc),
                contentDescription = "Shiva Family Banner",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
    item { IntroCard("Divine Lineage (दिव्य वंशावली)", "The family of Lord Shiva connects the Gods, Asuras, and Human Kings. From Kailash to the Mahabharata.\n\nभगवान शिव का परिवार देवताओं, असुरों और राजाओं को जोड़ता है। कैलाश से महाभारत तक।") }
    item { SectionHeader("1. Sati's Family (First Incarnation) / सती का परिवार") }
    items(ShivaRepository.satiParents) { FamilyCard(it) }
    item { SectionHeader("2. Parvati's Family (Second Incarnation) / पार्वती का परिवार") }
    items(ShivaRepository.parvatiParents) { FamilyCard(it) }
    item { SectionHeader("3. The Divine Children / दिव्य संतान") }
    items(ShivaRepository.divineChildren) { FamilyCard(it) }
    item { SectionHeader("4. Grandchildren (Shubh-Labh) / पोते-पोतियां") }
    items(ShivaRepository.divineGrandchildren) { FamilyCard(it) }
    item { SectionHeader("5. Great-Grandchildren / पड़पोते") }
    items(ShivaRepository.divineGreatGrandchildren) { FamilyCard(it) }
    item { SectionHeader("6. Fierce Sons / उग्र पुत्र") }
    items(ShivaRepository.fierceChildren) { FamilyCard(it) }
}

@OptIn(ExperimentalFoundationApi::class)
fun LazyListScope.peethasTabContent() {
    item { IntroCard("51 Shakti Peethas (५१ शक्ति पीठ)", "Sacred spots where Sati's body parts fell, creating cosmic energy centers.\n\nवह पवित्र स्थान जहाँ सती के अंग गिरे और ब्रह्मांडीय ऊर्जा केंद्र बने।") }
    stickyHeader {
        Surface(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), color = Color.White) {
            Row(modifier = Modifier.background(CosmicTheme.ShaktiCrimson, RoundedCornerShape(8.dp)).padding(12.dp)) {
                Text("Body Part / अंग", Modifier.weight(1f), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Text("Location / स्थान", Modifier.weight(1f), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp, textAlign = TextAlign.End)
            }
        }
    }
    itemsIndexed(ShivaRepository.shaktiPeethas) { index, peetha -> PeethaCard(peetha, index) }
}

fun LazyListScope.namesTabContent() {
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
                        painter = painterResource(R.drawable._58k31xdanrmw0cw2cnrfsm21g),
                        contentDescription = "108 Names Expanded",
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
                .height(250.dp)
                .padding(bottom = 16.dp)
                .clickable { isImageExpanded.value = true }, // Opens image on click
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Image(
                painter = painterResource(R.drawable._58k31xdanrmw0cw2cnrfsm21g),
                contentDescription = "108 Names Banner",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
    item { IntroCard("Ashtottara Shatanamavali (अष्टोत्तर शतनामावली)", "Chanting these names invokes the infinite aspects of Shiva-Shakti.\n\nइन नामों का जाप शिव-शक्ति के अनंत स्वरूपों का आह्वान करता है।") }
    item { SectionHeader("108 Names of Shiva / शिव के १०८ नाम") }
    items(ShivaRepository.shiva108) { name -> NameCard(name, CosmicTheme.MaheshaBlue) }
    item { Divider(Modifier.padding(vertical = 24.dp), color = Color.LightGray.copy(0.3f)) }
    item { SectionHeader("108 Names of Parvati / पार्वती के १०८ नाम") }
    items(ShivaRepository.parvati108) { name -> NameCard(name, CosmicTheme.ShaktiCrimson) }
}

fun LazyListScope.jyotirlingaTabContent() {
    item { IntroCard("12 Jyotirlingas (१२ ज्योतिर्लिंग)", "The radiant pillars of light representing Shiva's infinite nature.\n\nप्रकाश के वो स्तंभ जो शिव के अनंत स्वरूप को दर्शाते हैं।") }
    items(ShivaRepository.jyotirlingas) { jyoti ->
        ElevatedCard(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.elevatedCardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Bolt, null, tint = CosmicTheme.DevaGold, modifier = Modifier.size(32.dp))
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(jyoti.nameEn, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    Text(jyoti.nameHi, style = MaterialTheme.typography.bodyMedium, color = CosmicTheme.Subtext)
                    Text("${jyoti.locationEn} (${jyoti.locationHi})", style = MaterialTheme.typography.labelSmall, color = CosmicTheme.MaheshaBlue)
                    Text(jyoti.significance, style = MaterialTheme.typography.bodySmall, fontStyle = FontStyle.Italic)
                }
            }
        }
    }
}

fun LazyListScope.symbolismTabContent() {
    item { IntroCard("Iconography (प्रतीक)", "The spiritual significance behind the Trident, Drum, and Snake.\n\nत्रिशूल, डमरू और सर्प के पीछे का आध्यात्मिक महत्व।") }
    items(ShivaRepository.symbolism) { symbol ->
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color.LightGray.copy(0.3f))) {
            Row(Modifier.padding(16.dp)) {
                Icon(symbol.icon, null, tint = CosmicTheme.MaheshaBlue, modifier = Modifier.size(32.dp))
                Spacer(Modifier.width(16.dp))
                Column {
                    Text("${symbol.nameEn} (${symbol.nameHi})", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp)); Text(symbol.descriptionEn, style = MaterialTheme.typography.bodyMedium)
                    Text(symbol.descriptionHi, style = MaterialTheme.typography.bodySmall, color = CosmicTheme.Subtext)
                }
            }
        }
    }
}

fun LazyListScope.mantrasTabContent() {
    item { IntroCard("Sacred Mantras (पवित्र मंत्र)", "Vibrations that connect the soul to the Supreme Consciousness.\n\nवो ध्वनियाँ जो आत्मा को परम चेतना से जोड़ती हैं।") }
    items(ShivaRepository.mantras) { mantra ->
        ElevatedCard(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.elevatedCardColors(containerColor = Color.White)) {
            Column(Modifier.padding(20.dp)) {
                Text(mantra.title, color = CosmicTheme.RudraFire, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp)); Text(mantra.sanskrit, fontWeight = FontWeight.Bold, color = CosmicTheme.MaheshaBlue, fontSize = 20.sp, lineHeight = 30.sp)
                Spacer(Modifier.height(8.dp)); Text(mantra.transliteration, fontStyle = FontStyle.Italic, color = CosmicTheme.Subtext)
                Divider(Modifier.padding(vertical = 12.dp), color = Color.LightGray.copy(0.3f))
                Text("Meaning: ${mantra.meaning}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

fun LazyListScope.elementalTabContent() {
    item { IntroCard("Pancha Bhoota (पंचभूत)", "Temples representing Earth, Water, Fire, Air, and Space.\n\nपृथ्वी, जल, अग्नि, वायु और आकाश का प्रतिनिधित्व करने वाले मंदिर।") }
    items(ShivaRepository.panchaBhoota) { temple ->
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, temple.color.copy(0.4f))) {
            Row(Modifier.height(IntrinsicSize.Min)) {
                Box(Modifier.width(8.dp).fillMaxHeight().background(temple.color))
                Column(Modifier.padding(16.dp)) {
                    Text("${temple.elementEn} / ${temple.elementHi}", color = temple.color, fontWeight = FontWeight.Bold)
                    Text(temple.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(temple.location, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.height(8.dp)); Text(temple.description, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

fun LazyListScope.festivalsTabContent() {
    item { IntroCard("Festivals (त्यौहार)", "Sacred times to worship and seek blessings.\n\nपूजा और आशीर्वाद प्राप्त करने के पवित्र समय।") }
    items(ShivaRepository.festivals) { festival ->
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = CosmicTheme.KailashWhite)) {
            Column(Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Event, null, tint = CosmicTheme.RudraFire)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(festival.nameEn, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Text(festival.nameHi, color = CosmicTheme.Subtext, style = MaterialTheme.typography.bodySmall)
                    }
                }
                Spacer(Modifier.height(12.dp)); Text("Timing: ${festival.timing}", color = CosmicTheme.MaheshaBlue, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp)); Text(festival.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
fun LazyListScope.formsTabContent() {
    item { IntroCard("Divine Forms & Avatars", "Vedic roots, Tantric forms, and Puranic incarnations.") }
    item { SectionHeader("1. Vedic Basis (वैदिक आधार)") }
    item { FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { ShivaRepository.vedicRoots.forEach { FormChip(it, CosmicTheme.MaheshaBlue) } } }
    item { SectionHeader("2. Ekadash Rudra (११ रुद्र)") }
    item { FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { ShivaRepository.rudras.forEach { FormChip(it, CosmicTheme.RudraFire) } } }
    item { SectionHeader("3. Shiva Avatars (शिव अवतार)") }
    item { FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { ShivaRepository.shivaAvatars.forEach { FormChip(it, CosmicTheme.MaheshaBlue) } } }
    item { SectionHeader("4. Navdurga (नवदुर्गा)") }
    item { FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { ShivaRepository.navDurga.forEach { FormChip(it, CosmicTheme.ShaktiCrimson) } } }
    item { SectionHeader("5. Dasa Mahavidya (दस महाविद्या)") }
    item { FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { ShivaRepository.dasaMahavidya.forEach { FormChip(it, Color(0xFF880E4F)) } } }
    item { SectionHeader("6. Saptamatrika (सप्तमातृका)") }
    item { FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { ShivaRepository.matrikas.forEach { FormChip(it, Color(0xFFD81B60)) } } }
}


@Composable
fun SectionHeader(title: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)) {
        Box(modifier = Modifier.size(4.dp, 18.dp).background(CosmicTheme.RudraFire)); Spacer(Modifier.width(12.dp))
        Text(title, fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 18.sp)
    }
}

@Composable
fun NameCard(entry: NameEntry, color: Color) {
    Surface(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), color = color.copy(0.05f), shape = RoundedCornerShape(12.dp), border = BorderStroke(1.dp, color.copy(0.1f))) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Text(text = "${entry.id}.", Modifier.width(32.dp), fontWeight = FontWeight.Bold, color = color)
            Column {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(entry.nameEn, fontWeight = FontWeight.Bold, color = Color.Black, style = MaterialTheme.typography.titleMedium); Spacer(Modifier.width(8.dp))
                    Text("(${entry.nameHi})", color = color, style = MaterialTheme.typography.bodyMedium)
                }
                Text(entry.meaning, style = MaterialTheme.typography.bodySmall, color = CosmicTheme.Subtext, fontStyle = FontStyle.Italic)
            }
        }
    }
}

@Composable
fun PeethaCard(peetha: ShaktiPeetha, index: Int) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color.LightGray.copy(0.2f))) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = CosmicTheme.ShaktiCrimson.copy(0.1f), shape = CircleShape, modifier = Modifier.size(24.dp)) {
                Box(contentAlignment = Alignment.Center) { Text((index + 1).toString(), color = CosmicTheme.ShaktiCrimson, fontWeight = FontWeight.Bold, fontSize = 10.sp) }
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(peetha.bodyPartEn, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(peetha.bodyPartHi, fontSize = 11.sp, color = Color.Gray)
            }
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                Text(peetha.locationEn, textAlign = TextAlign.End, fontSize = 13.sp, color = CosmicTheme.MaheshaBlue, fontWeight = FontWeight.Bold)
                Text(peetha.locationHi, textAlign = TextAlign.End, fontSize = 11.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun FamilyCard(node: FamilyNode) {
    val expanded = remember { mutableStateOf(false) } // Fixed 'by' error here too
    val borderColor = if (node.isDangerous) CosmicTheme.AsuraRed else CosmicTheme.MaheshaBlue
    val bgColor = if (node.isDangerous) Color(0xFFFFF0F0) else Color.White

    Card(modifier = Modifier.fillMaxWidth().clickable { expanded.value = !expanded.value }, colors = CardDefaults.cardColors(containerColor = bgColor), border = BorderStroke(1.dp, borderColor.copy(0.2f))) {
        Column(Modifier.padding(16.dp).animateContentSize()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(node.icon, null, tint = borderColor, modifier = Modifier.size(28.dp)); Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text("${node.nameEn} (${node.nameHi})", fontWeight = FontWeight.Bold)
                    Text("${node.relationEn} / ${node.relationHi}", style = MaterialTheme.typography.labelSmall, color = borderColor)
                }
                Icon(if (expanded.value) Icons.Default.ExpandLess else Icons.Default.ExpandMore, null, tint = Color.Gray)
            }
            if (expanded.value) {
                Spacer(Modifier.height(12.dp)); Divider(color = borderColor.copy(0.1f)); Spacer(Modifier.height(8.dp))
                Text(node.bioEn, style = MaterialTheme.typography.bodyMedium); Spacer(Modifier.height(4.dp))
                Text(node.bioHi, style = MaterialTheme.typography.bodySmall, color = CosmicTheme.Subtext, fontStyle = FontStyle.Italic)
            }
        }
    }
}
@Composable
fun FormChip(form: DivineForm, color: Color) {
    SuggestionChip(
        onClick = {},
        label = { Text("${form.nameEn}\n${form.nameHi}", textAlign = TextAlign.Center, fontSize = 12.sp) },
        colors = SuggestionChipDefaults.suggestionChipColors(containerColor = Color.White),
    )
}