package com.brahmanda.ui.screens.eternalgod

import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import com.brahmanda.R

// ==========================================
// 1. DATA MODELS
// ==========================================

enum class CosmicLevel { ABSOLUTE, MULTIVERSE, UNIVERSE, FORMS, FLOW }

data class EternalEntity(
    val nameEn: String,
    val nameHi: String,
    val level: CosmicLevel,
    val descEn: String,
    val descHi: String,
    val icon: ImageVector,
    val color: Color,
    val subList: String? = null
)

data class SacredTextEntry(
    val title: String,
    val subtitle: String,
    val sanskrit: String?,
    val englishTransliteration: String?,
    val descriptionEn: String,
    val descriptionHi: String,
    val color: Color
)

// ==========================================
// 2. REPOSITORY (DATA)
// ==========================================

object EternalGodRepo {
    // --- LEVEL 1: ABSOLUTE (THE SOURCE) ---
    val absolute = listOf(
        EternalEntity(
            "OṂ / PRAṆAVA", "ॐ / प्रणव", CosmicLevel.ABSOLUTE,
            "Om (Praṇava) is a sacred syllable of profound importance in Vedic and Upaniṣadic thought. The Māṇḍūkya Upaniṣad gives a detailed teaching on A-U-M and the fourth state, Turīya. It should not be presented as a scientific vibration or as a literal genealogical parent of Śiva and Viṣṇu.",
            "ॐ (प्रणव) वैदिक और उपनिषदिक परंपरा में अत्यंत पवित्र है। माण्डूक्य उपनिषद् में 'अ', 'उ', 'म' तथा चतुर्थ अवस्था 'तुरीय' का विशद विवेचन मिलता है। इसे वैज्ञानिक कंपन या शिव-विष्णु की शाब्दिक वंशावली के रूप में प्रस्तुत नहीं करना चाहिए।",
            Icons.Default.BlurOn, Color(0xFFB0BEC5)
        ),
        EternalEntity(
            "Brahman", "ब्रह्म", CosmicLevel.ABSOLUTE,
            "In the Upaniṣadic tradition, Brahman denotes the ultimate reality. Different Vedānta traditions interpret Brahman and its relationship to Īśvara, the individual self, and the world differently.",
            "उपनिषदों में ब्रह्म को परम सत्य के रूप में प्रस्तुत किया जाता है। विभिन्न वेदान्त परंपराएँ ब्रह्म, ईश्वर, जीव और जगत के संबंध की अलग-अलग व्याख्या करती हैं।",
            Icons.Default.FilterVintage, Color(0xFF78909C)
        ),
        EternalEntity(
            "Sat-Cit-Ānanda", "सच्चिदानन्द", CosmicLevel.ABSOLUTE,
            "Sat-Cit-Ānanda is a later Vedāntic expression describing the nature of ultimate reality as existence, consciousness, and bliss. It should be identified as a Vedāntic theological formulation rather than presented as a literal physical substance.",
            "सच्चिदानन्द वेदान्तिक परंपरा में परम सत्य के अस्तित्व, चेतना और आनंद से संबंधित दार्शनिक अभिव्यक्ति है। इसे किसी भौतिक पदार्थ के रूप में प्रस्तुत नहीं करना चाहिए।",
            Icons.Default.SelfImprovement, Color(0xFFFF6F00)
        )
    )

    // --- LEVEL 2: MULTIVERSE & THEOLOGY ---
    val multiverse = listOf(
        EternalEntity(
            "Sadāśiva", "सदाशिव", CosmicLevel.MULTIVERSE,
            "Sadāśiva is a theological concept especially prominent in Śaiva traditions. Śaiva scriptures describe Sadāśiva in relation to Śiva's supreme nature and cosmic functions. His exact theological position differs between Śaiva, Śākta, and Vaiṣṇava traditions; therefore, he should not be artificially placed in a universal genealogical chain above Viṣṇu.",
            "सदाशिव शैव परंपराओं में विशेष रूप से महत्वपूर्ण तात्त्विक स्वरूप हैं। शैव ग्रंथों में सदाशिव को शिव के परम स्वरूप और उनके ब्रह्मांडीय कार्यों से जोड़ा जाता है। विभिन्न शैव, शाक्त और वैष्णव परंपराओं में उनका तात्त्विक स्थान अलग प्रकार से समझाया जाता है; इसलिए उन्हें विष्णु के ऊपर सार्वभौमिक वंशावली के रूप में नहीं रखना चाहिए।",
            Icons.Default.AccountBalance, Color(0xFF4A148C)
        ),
        EternalEntity(
            "Mahā-Viṣṇu / Kāraṇodakaśāyī Viṣṇu", "महाविष्णु / कारणोदकशायी विष्णु", CosmicLevel.MULTIVERSE,
            "In the three-Puruṣa Vaiṣṇava framework, Mahā-Viṣṇu is Kāraṇodakaśāyī Viṣṇu, the first Puruṣa. He is associated with the Causal Ocean and the creation of innumerable material universes. The other two Puruṣa forms are Garbhodakaśāyī Viṣṇu and Kṣīrodakaśāyī Viṣṇu.",
            "तीन पुरुष रूपों वाली वैष्णव परंपरा में महाविष्णु ही कारणोदकशायी विष्णु हैं और प्रथम पुरुष हैं। वे कारणोदक सागर से संबद्ध हैं तथा असंख्य भौतिक ब्रह्मांडों की सृष्टि-प्रक्रिया से जुड़े हैं। उनके बाद गर्भोदकशायी विष्णु और क्षीरोदकशायी विष्णु पुरुष रूपों के रूप में वर्णित हैं।",
            Icons.Default.Waves, Color(0xFF1A237E)
        ),
        EternalEntity(
            "Garbhodakaśāyī Viṣṇu", "गर्भोदकशायी विष्णु", CosmicLevel.MULTIVERSE,
            "The second Puruṣa enters each individual universe. He is described as reclining in the Garbhodaka water. A lotus grows from His navel, and Brahmā appears upon that lotus as the cosmic creator.",
            "द्वितीय पुरुष प्रत्येक ब्रह्मांड में प्रवेश करते हैं। उनका वर्णन गर्भोदक जल में शयन करते हुए किया गया है। उनकी नाभि से कमल प्रकट होता है और उस कमल पर ब्रह्मा प्रकट होते हैं, जो ब्रह्मांडीय सृष्टि के कार्य को संभालते हैं।",
            Icons.Default.Water, Color(0xFF0277BD)
        ),
        EternalEntity(
            "Kṣīrodakaśāyī Viṣṇu", "क्षीरोदकशायी विष्णु", CosmicLevel.MULTIVERSE,
            "The third Puruṣa is associated with the Ocean of Milk and is described as the Supersoul (Paramātmā) within individual living beings. The Bhāgavata tradition also associates the incarnations appearing within the universe with this Puruṣa manifestation.",
            "तृतीय पुरुष क्षीरसागर से संबद्ध हैं और प्रत्येक जीव के भीतर परमात्मा के रूप में वर्णित हैं। भागवत परंपरा में ब्रह्मांड के भीतर प्रकट होने वाले विभिन्न अवतारों को भी इस पुरुष रूप से संबद्ध किया गया है।",
            Icons.Default.Spa, Color(0xFF1565C0)
        )
    )

    // --- LEVEL 3: SCRIPTURAL PROOFS ---
    val vedicProofs = listOf(
        SacredTextEntry(
            title = "Puruṣa Sūkta — Ṛg Veda 10.90.1",
            subtitle = "The Cosmic Puruṣa",
            sanskrit = "सहस्रशीर्षा पुरुषः सहस्राक्षः सहस्रपात् ।\nस भूमिं विश्वतो वृत्वात्यतिष्ठद्दशाङ्गुलम् ॥",
            englishTransliteration = "Sahasra-śīrṣā puruṣaḥ sahasrākṣaḥ sahasra-pāt |\nSa bhūmiṁ viśvato vṛtvātyatiṣṭhad daśāṅgulam ||",
            descriptionEn = "The Puruṣa is described as having a thousand heads, eyes, and feet, pervading the universe and transcending it. The hymn itself calls Him Puruṣa; later Vaiṣṇava traditions identify this cosmic Puruṣa with Viṣṇu.",
            descriptionHi = "इस सूक्त में पुरुष को सहस्र सिर, सहस्र नेत्र और सहस्र चरणों वाला तथा समस्त जगत् को व्याप्त करने वाला बताया गया है। मंत्र में सीधे 'महाविष्णु' नाम नहीं आता; बाद की वैष्णव परंपराएँ इस पुरुष की पहचान विष्णु से करती हैं।",
            color = Color(0xFF1565C0)
        ),
        SacredTextEntry(
            title = "Aṣṭākṣara Mantra",
            subtitle = "Vaiṣṇava Tradition",
            sanskrit = "ॐ नमो नारायणाय",
            englishTransliteration = "Om Namo Nārāyaṇāya",
            descriptionEn = "Om Namo Nārāyaṇāya is the eight-syllable Nārāyaṇa mantra and is an immensely important mantra in Vaiṣṇava traditions, signifying surrender to the Supreme Lord.",
            descriptionHi = "ॐ नमो नारायणाय अष्टाक्षर मंत्र है और वैष्णव परंपराओं में अत्यंत महत्वपूर्ण मंत्र माना जाता है, जो परमात्मा के प्रति पूर्ण समर्पण का प्रतीक है।",
            color = Color(0xFF1A237E)
        ),
        SacredTextEntry(
            title = "Rudra — Śvetāśvatara Upaniṣad 3.2",
            subtitle = "Rudra as the One without a Second",
            sanskrit = "एको हि रुद्रो न द्वितीयाय तस्थुः \nय इमान् लोकान् ईशत ईशनीभिः ।\nप्रत्यङ् जनांस्तिष्ठति सञ्चुकोपान्तकाले \nसंसृज्य विश्वा भुवनानि गोपाः ॥",
            englishTransliteration = "Eko hi Rudro na dvitiyaya tasthuh \nya iman lokan ishata ishanibhih |\nPratyang janas tishthati sanchukopantakale \nsamsrijya vishva bhuvanani gopah ||",
            descriptionEn = "The Śvetāśvatara Upaniṣad describes Rudra as one without a second, the ruler of the worlds, present among beings, and associated with creation, protection, and withdrawal. Later Śaiva traditions identify this supreme Rudra with Śiva/Sadāśiva.",
            descriptionHi = "श्वेताश्वतर उपनिषद् में रुद्र को अद्वितीय, लोकों का शासक, प्राणियों के बीच उपस्थित और सृष्टि, रक्षा व संहार से जुड़ा बताया गया है। बाद की शैव परंपराएँ इस परम रुद्र की पहचान शिव/सदाशिव से करती हैं।",
            color = Color(0xFF4A148C)
        ),
        SacredTextEntry(
            title = "Pañcākṣara Mantra",
            subtitle = "Śaiva Tradition",
            sanskrit = "ॐ नमः शिवाय",
            englishTransliteration = "Om Namaḥ Śivāya",
            descriptionEn = "I bow to Shiva, the Auspicious One. The syllables 'Na-Ma-Shi-Va-Ya' are revered in Śaiva traditions as the supreme mantra of liberation and devotion to Lord Śiva.",
            descriptionHi = "अर्थ: मैं कल्याणकारी भगवान शिव को नमन करता हूँ। शैव परंपराओं में इस पंचाक्षर मंत्र को भगवान शिव के प्रति भक्ति और मोक्ष का सर्वोच्च मंत्र माना जाता है।",
            color = Color(0xFF4A148C)
        ),
        SacredTextEntry(
            title = "Nārāyaṇa Sūktam",
            subtitle = "The All-Pervasive Reality",
            sanskrit = "यच्च किञ्चिज्जगत्यस्मिन् दृश्यते श्रूयतेऽपि वा ।\nअन्तर्बहिश्च तत्सर्वं व्याप्य नारायणः स्थितः ॥",
            englishTransliteration = "Yac-ca kin-cij-jagaty-asmin drishyate shruyate-pi va |\nAntar-bahish-ca tat-sarvam vyapya narayanah sthitah ||",
            descriptionEn = "Whatever is seen or heard in this universe, whether inside or outside, Nārāyaṇa stands pervading it all. This highlights the immanence of the Supreme Reality.",
            descriptionHi = "इस जगत में जो कुछ भी देखा या सुना जाता है, चाहे वह अंदर हो या बाहर, नारायण उन सब में व्याप्त होकर स्थित हैं। यह परमात्मा की सर्वव्यापकता को उजागर करता है।",
            color = Color(0xFF0D47A1)
        ),
        SacredTextEntry(
            title = "Māyā — Śvetāśvatara Upaniṣad 4.10",
            subtitle = "The Wielder of Illusion",
            sanskrit = "मायां तु प्रकृतिं विद्यान्मायिनं च महेश्वरम् ।\nतस्यावयवभूतैस्तु व्याप्तं सर्वं जगत् ॥",
            englishTransliteration = "Mayam tu prakritim vidyan-mayinam tu maheshvaram |\nTasyavayava-bhutaistu vyaptam sarvam idam jagat ||",
            descriptionEn = "Know that Maya is Nature (Prakriti), and the Great Lord (Maheshvara) is the Wielder of Maya. The entire universe is pervaded by beings that are parts of His energy.",
            descriptionHi = "जान लें कि माया प्रकृति है और महेश्वर (महान ईश्वर) माया के स्वामी (मायी) हैं। सम्पूर्ण ब्रह्मांड उन प्राणियों से व्याप्त है जो उनकी ऊर्जा के अंश हैं।",
            color = Color(0xFF6A1B9A)
        )
    )

    // --- LEVEL 4: INSIDE OUR UNIVERSE ---
    val universe = listOf(
        EternalEntity(
            "Śiva / Mahādeva", "शिव / महादेव", CosmicLevel.UNIVERSE,
            "Śiva is one of the principal deities of Hindu traditions and is associated with transformation, dissolution, asceticism, yoga, and grace. Śaiva traditions understand His supreme status in different theological ways.",
            "शिव हिंदू परंपराओं के प्रमुख देवताओं में हैं और संहार, परिवर्तन, योग, तपस्या तथा अनुग्रह से जुड़े हैं। शैव परंपराएँ उनके परम तात्त्विक स्वरूप को विभिन्न प्रकार से समझाती हैं।",
            Icons.Default.Landscape, Color(0xFF616161)
        ),
        EternalEntity(
            "Devī / Śakti", "देवी / शक्ति", CosmicLevel.UNIVERSE,
            "The Supreme Divine Mother or cosmic energy. Śākta traditions revere Her as the ultimate reality and the dynamic force behind the creation, preservation, and destruction of the universe.",
            "सर्वोच्च देवी माँ या लौकिक ऊर्जा। शाक्त परंपराएँ उन्हें परम सत्य और ब्रह्मांड के सृजन, पालन और संहार के पीछे की गतिशील शक्ति के रूप में पूजती हैं।",
            Icons.Default.LocalFireDepartment, Color(0xFFD81B60)
        ),
        EternalEntity(
            "Viṣṇu", "भगवान विष्णु", CosmicLevel.UNIVERSE,
            "Viṣṇu is associated with preservation and protection of cosmic order. Vaiṣṇava traditions describe His various avatāras and forms, including Rāma, Kṛṣṇa, and other incarnations. Mohinī is a female form of Viṣṇu described in Purāṇic tradition.",
            "विष्णु सृष्टि के पालन और धर्म तथा लौकिक व्यवस्था की रक्षा से संबद्ध हैं। वैष्णव परंपराओं में उनके अनेक रूप और अवतार वर्णित हैं, जिनमें राम, कृष्ण तथा अन्य अवतार शामिल हैं। पौराणिक परंपरा में मोहिनी विष्णु का स्त्री रूप है।",
            Icons.Default.Spa, Color(0xFF0277BD)
        ),
        EternalEntity(
            "Lakṣmī", "माँ लक्ष्मी", CosmicLevel.UNIVERSE,
            "Lakṣmī is the goddess associated with Śrī, prosperity, beauty, auspiciousness, and abundance. In Vaiṣṇava theology, She is the eternal consort and divine śakti of Viṣṇu/Nārāyaṇa. Her manifestations and names vary across textual and regional traditions.",
            "लक्ष्मी श्री, समृद्धि, सौभाग्य, सौंदर्य और मंगल से संबद्ध देवी हैं। वैष्णव दर्शन में वे विष्णु/नारायण की नित्य सहधर्मचारिणी और दिव्य शक्ति मानी जाती हैं। उनके विभिन्न रूप और नाम अलग-अलग ग्रंथों तथा क्षेत्रीय परंपराओं में मिलते हैं।",
            Icons.Default.Diamond, Color(0xFFE91E63)
        ),
        EternalEntity(
            "Brahmā", "ब्रह्मा", CosmicLevel.UNIVERSE,
            "The Purāṇic cosmological system describes Brahmā as the creator associated with the universe. He appears on the lotus arising from Garbhodakaśāyī Viṣṇu's navel. His lifespan is described as 100 Brahmā-years. At the end of Brahmā's lifespan, a major cosmic dissolution occurs.",
            "पौराणिक ब्रह्माण्ड विज्ञान ब्रह्मा को ब्रह्मांड से जुड़े निर्माता के रूप में वर्णित करता है। वे गर्भोदकशायी विष्णु की नाभि से निकलने वाले कमल पर प्रकट होते हैं। उनका जीवनकाल १०० ब्रह्मा-वर्ष बताया गया है। उनके जीवनकाल के अंत में एक प्रमुख लौकिक विघटन (महाप्रलय) होता है।",
            Icons.Default.Edit, Color(0xFFF9A825)
        ),
        EternalEntity(
            "Sarasvatī", "सरस्वती", CosmicLevel.UNIVERSE,
            "Sarasvatī is associated with speech (Vāk), knowledge, learning, wisdom, music, and the arts. Different texts and traditions describe her relationship with Brahmā differently; therefore, a single universal genealogy should not be imposed.",
            "सरस्वती वाक (वाणी), ज्ञान, विद्या, बुद्धि, संगीत और कला से जुड़ी हैं। विभिन्न ग्रंथ और परंपराएं ब्रह्मा के साथ उनके संबंधों का अलग-अलग वर्णन करती हैं; इसलिए, कोई एक सार्वभौमिक वंशावली थोपी नहीं जानी चाहिए।",
            Icons.Default.MenuBook, Color(0xFFFB8C00)
        )
    )

    // --- LEVEL 5: SPECIFIC FORMS & AVATARS ---
    val specificForms = listOf(
        EternalEntity(
            "Eleven Rudras", "एकादश रुद्र", CosmicLevel.FORMS,
            "Purāṇic texts give different enumerations of the eleven Rudras. This particular group of manifestations should be identified with specific textual sources rather than presented as one universal list found identically in all scriptures.",
            "पौराणिक ग्रंथ एकादश (ग्यारह) रुद्रों की विभिन्न गणनाएं देते हैं। इन अभिव्यक्तियों के समूह को सभी शास्त्रों में समान रूप से पाई जाने वाली एक सार्वभौमिक सूची के रूप में प्रस्तुत करने के बजाय विशिष्ट पाठ्य स्रोतों के साथ पहचाना जाना चाहिए।",
            Icons.Default.Security, Color(0xFF546E7A)
        ),
        EternalEntity(
            "Hanumān", "हनुमान", CosmicLevel.FORMS,
            "Hanumān is revered in many Hindu traditions as a manifestation or portion of Rudra/Śiva. The exact theological description varies among texts and traditions. He is the devoted servant of Rāma and is celebrated for strength, wisdom, devotion, and celibacy.",
            "कई हिंदू परंपराओं में हनुमान को रुद्र/शिव की अभिव्यक्ति या अंश के रूप में पूजा जाता है। सटीक धार्मिक विवरण ग्रंथों और परंपराओं में भिन्न होता है। वे राम के समर्पित सेवक हैं और बल, ज्ञान, भक्ति और ब्रह्मचर्य के लिए मनाए जाते हैं।",
            Icons.Default.Favorite, Color(0xFFFF6F00),
            "Bajrangbali, Maruti, Anjaneya, Sankat Mochan, Mahavira"
        ),
        EternalEntity(
            "Divine Forms of Śiva", "शिव के अन्य रूप", CosmicLevel.FORMS,
            "Various forms of Śiva worshipped for grace, yoga, and liberation. These forms highlight His role as the Adi-Guru, the supreme dancer, and the protector of all living beings.",
            "कृपा, योग और मोक्ष के लिए पूजे जाने वाले शिव के विभिन्न रूप। ये रूप आदि-गुरु, सर्वोच्च नर्तक और सभी जीवों के रक्षक के रूप में उनकी भूमिका को उजागर करते हैं।",
            Icons.Default.SelfImprovement, Color(0xFF4A148C),
            "Pashupatinath, Bholenath, Bhootnath, Nataraja, Dakshinamurthy"
        ),
        EternalEntity(
            "Fierce Manifestations", "उग्र रूप", CosmicLevel.FORMS,
            "The terrifying forms manifested to destroy Adharma (unrighteousness). These forms serve as a reminder that destruction is an aspect of the divine cycle.",
            "अधर्म के नाश के लिए प्रकट हुए भयंकर रूप। ये रूप इस बात की याद दिलाते हैं कि विनाश ईश्वरीय चक्र का एक पहलू है।",
            Icons.Default.LocalFireDepartment, Color(0xFFD32F2F),
            "Virabhadra, Kalabhairava, Bhadrakali"
        ),
        EternalEntity(
            "Navadurgā", "नवदुर्गा", CosmicLevel.FORMS,
            "The nine forms of Durga worshipped during Navratri. They represent different aspects of the Divine Mother guiding the soul through spiritual evolution and providing protection.",
            "नवरात्रि के दौरान पूजे जाने वाले दुर्गा के नौ रूप। वे देवी माँ के विभिन्न पहलुओं का प्रतिनिधित्व करते हैं जो आत्मा का आध्यात्मिक विकास के माध्यम से मार्गदर्शन करते हैं और सुरक्षा प्रदान करते हैं।",
            Icons.Default.AutoAwesome, Color(0xFFC2185B),
            "Śailaputrī, Brahmacāriṇī, Candraghaṇṭā, Kūṣmāṇḍā, Skandamātā, Kātyāyanī, Kālarātrī, Mahāgaurī, Siddhidātrī"
        ),
        EternalEntity(
            "Other Forms of Śakti", "शक्ति के अन्य रूप", CosmicLevel.FORMS,
            "Manifestations of the Goddess representing the various needs of existence: nourishment, knowledge, and cosmic sovereignty.",
            "अस्तित्व की विभिन्न आवश्यकताओं का प्रतिनिधित्व करने वाली देवी की अभिव्यक्तियाँ: पोषण, ज्ञान और लौकिक संप्रभुता।",
            Icons.Default.Restaurant, Color(0xFF880E4F),
            "Annapurna, Kamakhya, Meenakshi, Lalita Tripura Sundari"
        ),
        EternalEntity(
            "Forms of Brahmā & Sarasvatī", "ब्रह्मा और सरस्वती के रूप", CosmicLevel.FORMS,
            "Various names and functional aspects of the Creator and the Goddess of Knowledge found throughout scriptural traditions.",
            "विभिन्न शास्त्र परंपराओं में पाए जाने वाले रचयिता और ज्ञान की देवी के विभिन्न नाम और कार्यात्मक पहलू।",
            Icons.Default.Edit, Color(0xFFF9A825),
            "Prajapati, Hiranyagarbha, Sharada, Savitri, Brahmani"
        ),
        EternalEntity(
            "Ardhanārīśvara & Harihara", "अर्धनारीश्वर एवं हरिहर", CosmicLevel.FORMS,
            "Ardhanārīśvara is the perfect synthesis of Purusha and Prakriti (Śiva and Śakti). Harihara is a composite form of Viṣṇu and Śiva, highlighting the underlying unity in Hindu theology.",
            "अर्धनारीश्वर पुरुष और प्रकृति (शिव और शक्ति) का पूर्ण संश्लेषण है। हरिहर विष्णु और शिव का एक संयुक्त रूप है, जो हिंदू धर्मशास्त्र में अंतर्निहित एकता को उजागर करता है।",
            Icons.Default.InvertColors, Color(0xFF9C27B0)
        ),
        EternalEntity(
            "Daśāvatāra", "दशावतार (विष्णु)", CosmicLevel.FORMS,
            "A common traditional listing of the ten major incarnations of Lord Viṣṇu who descend to restore Dharma. The Bhāgavata Purāṇa notes that the Lord's incarnations are actually innumerable.",
            "भगवान विष्णु के दस प्रमुख अवतारों की एक सामान्य पारंपरिक सूची जो धर्म को पुनर्स्थापित करने के लिए अवतरित होते हैं। भागवत पुराण के अनुसार भगवान के अवतार वास्तव में अनगिनत हैं।",
            Icons.Default.HistoryEdu, Color(0xFF0277BD),
            "Matsya, Kūrma, Varāha, Nṛsiṁha, Vāmana, Paraśurāma, Rāma, Kṛṣṇa, Buddha, Kalki"
        ),
        EternalEntity(
            "Common Aṣṭa-Lakṣmī Tradition", "अष्ट लक्ष्मी परंपरा", CosmicLevel.FORMS,
            "A popular tradition detailing eight manifestations of Lakṣmī covering various aspects of wealth, prosperity, and fulfillment in life.",
            "जीवन में धन, समृद्धि और पूर्ति के विभिन्न पहलुओं को कवर करने वाली लक्ष्मी की आठ अभिव्यक्तियों का विवरण देने वाली एक लोकप्रिय परंपरा।",
            Icons.Default.Diamond, Color(0xFFE91E63),
            "Ādi Lakṣmī, Dhana Lakṣmī, Dhānya Lakṣmī, Gaja Lakṣmī, Santāna Lakṣmī, Vīra/Dhairya Lakṣmī, Vidyā Lakṣmī, Vijaya Lakṣmī"
        )
    )

    // --- LEVEL 6: DETAILED COSMIC FLOW (The Three-Puruṣa Framework) ---
    val cosmicFlow = listOf(
        EternalEntity(
            "1. OṂ / BRAHMAN", "ॐ / ब्रह्म", CosmicLevel.FLOW,
            "The primordial sacred syllable and the ultimate reality in Upaniṣadic thought. It is the absolute, transcendent foundation of all existence before any specific theological manifestation.",
            "उपनिषदिक परंपरा में आदिम पवित्र अक्षर और परम सत्य। यह किसी भी विशिष्ट धार्मिक अभिव्यक्ति से पहले सभी अस्तित्व की पूर्ण, पारलौकिक नींव है।",
            Icons.Default.BlurOn, Color(0xFF455A64)
        ),
        EternalEntity(
            "2. PURUṢA COSMOLOGY", "पुरुष ब्रह्मांड विज्ञान", CosmicLevel.FLOW,
            "The theological framework primarily found in Vaiṣṇava traditions (like the Bhāgavata Purāṇa and Caitanya Caritāmṛta) detailing how the Supreme expands into three distinct Puruṣa forms for cosmic creation and maintenance.",
            "मुख्य रूप से वैष्णव परंपराओं (जैसे भागवत पुराण) में पाया जाने वाला ढांचा, जो विस्तार से बताता है कि कैसे परमात्मा लौकिक सृजन और रखरखाव के लिए तीन अलग-अलग पुरुष रूपों में विस्तारित होता है।",
            Icons.Default.AccountTree, Color(0xFF4A148C)
        ),
        EternalEntity(
            "3. KĀRAṆODAKAŚĀYĪ VIṢṆU", "कारणोदकशायी विष्णु (महाविष्णु)", CosmicLevel.FLOW,
            "The First Puruṣa, also commonly known as Mahā-Viṣṇu. He reclines in the Causal Ocean (Kāraṇa Ocean). He is the source of the total material energy and the cause of the subsequent Puruṣa manifestations.",
            "प्रथम पुरुष, जिन्हें आमतौर पर महाविष्णु के रूप में भी जाना जाता है। वे कारण सागर में शयन करते हैं। वे कुल भौतिक ऊर्जा के स्रोत हैं और बाद के पुरुष अभिव्यक्तियों का कारण हैं।",
            Icons.Default.Waves, Color(0xFF1A237E)
        ),
        EternalEntity(
            "4. COSMIC MANIFESTATION", "ब्रह्मांडीय प्राकट्य", CosmicLevel.FLOW,
            "Purāṇic and later Vaiṣṇava literature uses the imagery of universes appearing with the breathing of Mahā-Viṣṇu. This is a theological cosmological description, not a statement of modern astrophysics.",
            "पुराणिक तथा बाद की वैष्णव परंपराओं में महाविष्णु के श्वास-प्रश्वास के साथ ब्रह्मांडों के प्रकट होने की उपमा मिलती है। यह एक धार्मिक ब्रह्माण्डीय विवरण है, न कि आधुनिक खगोल-विज्ञान का वक्तव्य।",
            Icons.Default.Air, Color(0xFF0D47A1)
        ),
        EternalEntity(
            "5. INNUMERABLE BRAHMĀṆḌAS", "असंख्य ब्रह्मांड", CosmicLevel.FLOW,
            "Countless universes (Brahmāṇḍas) emanate from the pores of Kāraṇodakaśāyī Viṣṇu. Each of these universes is a self-contained cosmic sphere waiting to be populated and organized.",
            "कारणोदकशायी विष्णु के रोम-छिद्रों से अनगिनत ब्रह्मांड (ब्रह्माण्ड) निकलते हैं। इनमें से प्रत्येक ब्रह्मांड एक स्व-निहित लौकिक क्षेत्र है जिसे आबाद और व्यवस्थित होने की प्रतीक्षा है।",
            Icons.Default.BlurCircular, Color(0xFFF9A825)
        ),
        EternalEntity(
            "6. GARBHODAKAŚĀYĪ VIṢṆU", "गर्भोदकशायी विष्णु", CosmicLevel.FLOW,
            "The Second Puruṣa. He enters into each of the individual innumerable universes, filling a portion of the universe with the Garbhodaka ocean, resting upon Śeṣa (Ananta).",
            "द्वितीय पुरुष। वे प्रत्येक व्यक्तिगत ब्रह्मांड में प्रवेश करते हैं, ब्रह्मांड के एक हिस्से को गर्भोदक सागर से भरते हैं और शेष (अनंत) पर विश्राम करते हैं।",
            Icons.Default.Water, Color(0xFF0277BD)
        ),
        EternalEntity(
            "7. LOTUS FROM NAVEL", "नाभि से कमल", CosmicLevel.FLOW,
            "From the navel of Garbhodakaśāyī Viṣṇu, a magnificent lotus flower sprouts. This lotus acts as the structural foundation for the planetary systems within that specific universe.",
            "गर्भोदकशायी विष्णु की नाभि से एक शानदार कमल का फूल अंकुरित होता है। यह कमल उस विशिष्ट ब्रह्मांड के भीतर ग्रह प्रणालियों के संरचनात्मक आधार के रूप में कार्य करता है।",
            Icons.Default.Spa, Color(0xFFE91E63)
        ),
        EternalEntity(
            "8. BRAHMĀ & COSMIC CREATION", "ब्रह्मा और लौकिक सृजन", CosmicLevel.FLOW,
            "Lord Brahmā appears upon the lotus. He is the first created being in the universe and is tasked with secondary creation (Visarga)—engineering the planets, species, and the flow of time within his specific Brahmāṇḍa.",
            "भगवान ब्रह्मा कमल पर प्रकट होते हैं। वे ब्रह्मांड में पहले निर्मित प्राणी हैं और उन्हें द्वितीयक सृजन (विसर्ग) का काम सौंपा गया है—अपने विशिष्ट ब्रह्मांड के भीतर ग्रहों, प्रजातियों और समय के प्रवाह का निर्माण करना।",
            Icons.Default.Edit, Color(0xFFF57F17)
        ),
        EternalEntity(
            "9. KṢĪRODAKAŚĀYĪ VIṢṆU", "क्षीरोदकशायी विष्णु", CosmicLevel.FLOW,
            "The Third Puruṣa. He is associated with the Ocean of Milk and enters into the universe to maintain and sustain all created forms. He is the immanent maintainer of cosmic order.",
            "तृतीय पुरुष। वे क्षीर सागर से जुड़े हैं और सभी निर्मित रूपों को बनाए रखने और उनका पालन करने के लिए ब्रह्मांड में प्रवेश करते हैं। वे लौकिक व्यवस्था के अंतर्निहित पालनकर्ता हैं।",
            Icons.Default.Layers, Color(0xFF006064)
        ),
        EternalEntity(
            "10. PARAMĀTMĀ", "परमात्मा", CosmicLevel.FLOW,
            "As an expansion of Kṣīrodakaśāyī Viṣṇu, the Supersoul (Paramātmā) resides within the heart of every single living being and within every atom, acting as the ultimate witness and guide.",
            "क्षीरोदकशायी विष्णु के विस्तार के रूप में, परमात्मा प्रत्येक जीवित प्राणी के हृदय और प्रत्येक परमाणु के भीतर निवास करते हैं, जो परम साक्षी और मार्गदर्शक के रूप में कार्य करते हैं।",
            Icons.Default.Favorite, Color(0xFF2E7D32)
        ),
        EternalEntity(
            "11. AVATĀRAS WITHIN THE UNIVERSE", "ब्रह्मांड के भीतर अवतार", CosmicLevel.FLOW,
            "From this Puruṣa manifestation within the universe, various incarnations (Avatāras) descend into the material worlds across the Yugas to restore Dharma and protect the righteous.",
            "ब्रह्मांड के भीतर इस पुरुष अभिव्यक्ति से, धर्म को बहाल करने और धार्मिक लोगों की रक्षा करने के लिए युगों के दौरान विभिन्न अवतार भौतिक दुनिया में उतरते हैं।",
            Icons.Default.HistoryEdu, Color(0xFF37474F)
        )
    )
}

// ==========================================
// 3. MAIN UI SCREEN
// ==========================================

@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
fun EternalGodScreen(navController: NavController? = null) {
    var isImageExpanded by remember { mutableStateOf(false) }

    if (isImageExpanded) {
        Dialog(
            onDismissRequest = { isImageExpanded = false },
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
                    .clickable { isImageExpanded = false },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable._1cae65fd_a917_40c3_aade_d725459fdec3),
                    contentDescription = "Cosmic Hierarchy Expanded",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp)
                        .pointerInput(Unit) {
                            detectTapGestures(onTap = { /* Do nothing */ })
                        },
                    contentScale = ContentScale.Fit
                )
                IconButton(
                    onClick = { isImageExpanded = false },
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("The Absolute Reality", fontWeight = FontWeight.Bold, color = Color(0xFF1A237E))
                        Text("Brahmanda Hierarchy", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
                    }
                }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }, containerColor = Color(0xFFF5F5F5)
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                        .padding(bottom = 16.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Black)
                        .clickable { isImageExpanded = true }
                        .horizontalScroll(rememberScrollState())
                ) {
                    Image(
                        painter = painterResource(R.drawable._1cae65fd_a917_40c3_aade_d725459fdec3),
                        contentDescription = "Cosmic Hierarchy",
                        modifier = Modifier.fillMaxHeight().wrapContentWidth(),
                        contentScale = ContentScale.FillHeight
                    )
                }
            }
            item { SectionHeader("1. THE ABSOLUTE (SOURCE)", "परब्रह्म", Color(0xFFFF8F00)) }
            items(EternalGodRepo.absolute) { CosmicEntityCard(it) }
            item { CosmicConnector("Manifests Theological Traditions") }

            item { SectionHeader("2. MULTIVERSE & THEOLOGY", "विराट एवं तात्विक स्तर", Color(0xFF311B92)) }
            items(EternalGodRepo.multiverse) { CosmicEntityCard(it) }
            item { CosmicConnector("Supported By") }

            item { SectionHeader("3. SCRIPTURAL PROOFS", "वेदों में प्रमाण", Color(0xFF37474F)) }
            items(EternalGodRepo.vedicProofs) { SacredTextCard(it) }
            item { CosmicConnector("Expands Into") }

            item { SectionHeader("4. UNIVERSE DEITIES", "ब्रह्मांडीय देवता", Color(0xFF006064)) }
            items(EternalGodRepo.universe) { CosmicEntityCard(it) }
            item { CosmicConnector("Manifests Specific Forms") }

            item { SectionHeader("5. DIVINE FORMS & AVATARS", "विशिष्ट रूप", Color(0xFFC2185B)) }
            items(EternalGodRepo.specificForms) { CosmicEntityCard(it) }
            item { CosmicConnector("Understanding the Process") }

            item { SectionHeader("6. DETAILED COSMIC FLOW", "विस्तृत सृष्टि क्रम", Color(0xFF2E7D32)) }
            items(EternalGodRepo.cosmicFlow) { CosmicFlowCard(it) }

            item { Spacer(Modifier.height(40.dp)) }
        }
    }
}

@Composable
fun SectionHeader(title: String, subtitle: String, color: Color) {
    Column(modifier = Modifier.padding(start = 8.dp)) {
        Text(title, fontWeight = FontWeight.Black, fontSize = 15.sp, color = color)
        Text(subtitle, fontSize = 13.sp, color = Color.Gray)
    }
}

@Composable
fun CosmicConnector(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 12.dp)) {
        HorizontalDivider(modifier = Modifier.weight(1f), color = Color.LightGray.copy(alpha = 0.5f))
        Surface(shape = RoundedCornerShape(12.dp), color = Color.DarkGray, modifier = Modifier.padding(horizontal = 12.dp)) {
            Text(text, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
        }
        HorizontalDivider(modifier = Modifier.weight(1f), color = Color.LightGray.copy(alpha = 0.5f))
    }
}

@Composable
fun CosmicEntityCard(entity: EternalEntity) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(1.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Surface(shape = CircleShape, color = entity.color.copy(alpha = 0.1f), modifier = Modifier.size(44.dp)) {
                    Box(contentAlignment = Alignment.Center) { Icon(entity.icon, null, tint = entity.color) }
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(entity.nameEn, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("(${entity.nameHi})", fontSize = 14.sp, color = entity.color, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(entity.descEn, fontSize = 13.sp, color = Color.DarkGray, lineHeight = 18.sp)
            Spacer(Modifier.height(8.dp))
            Text(entity.descHi, fontSize = 12.sp, color = Color(0xFF546E7A), lineHeight = 17.sp)

            if (entity.subList != null) {
                Spacer(Modifier.height(12.dp))
                Surface(shape = RoundedCornerShape(8.dp), color = entity.color.copy(alpha = 0.05f), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Forms / Names:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = entity.color)
                        Text(entity.subList, fontSize = 12.sp, color = Color.Black, lineHeight = 18.sp, fontStyle = FontStyle.Italic)
                    }
                }
            }
        }
    }
}

@Composable
fun CosmicFlowCard(entity: EternalEntity) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9)), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(entity.nameEn, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF2E7D32))
            Text(entity.nameHi, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF558B2F))
            Spacer(Modifier.height(8.dp))
            Text(entity.descEn, fontSize = 13.sp, color = Color.DarkGray)
            Spacer(Modifier.height(6.dp))
            Text(entity.descHi, fontSize = 12.sp, color = Color(0xFF455A64))
        }
    }
}

@Composable
fun SacredTextCard(entry: SacredTextEntry) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(entry.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = entry.color)
            if (entry.subtitle.isNotEmpty()) {
                Text(entry.subtitle, fontSize = 12.sp, fontStyle = FontStyle.Italic, color = Color.Gray)
            }
            if (entry.sanskrit != null) {
                Text(entry.sanskrit, fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(top = 8.dp), color = Color.Black)
            }
            if (entry.englishTransliteration != null) {
                Text(entry.englishTransliteration, fontStyle = FontStyle.Italic, fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp), color = Color.DarkGray)
            }
            Spacer(Modifier.height(8.dp))
            Text(entry.descriptionEn, fontSize = 13.sp, color = Color(0xFF37474F))
            Spacer(Modifier.height(6.dp))
            Text(entry.descriptionHi, fontSize = 12.sp, color = Color(0xFF546E7A))
        }
    }
}