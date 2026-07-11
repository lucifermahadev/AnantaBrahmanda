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
            "OM (The Total Divinity)", "ॐ (पूर्ण ब्रह्म)", CosmicLevel.ABSOLUTE,
            "The Primordial Sound (Shabda Brahman). OM is not just a symbol; it is the vibration from which the entire Multiverse emerges. It contains 'A' (Creation/Brahma), 'U' (Preservation/Vishnu), and 'M' (Dissolution/Shiva). Worshipping OM is worshipping the root of existence—just as watering the root nourishes every leaf and branch, worshipping OM reaches Sada Shiva, Maha Vishnu, and all deities simultaneously.",
            "ॐ (प्रणव) केवल एक ध्वनि नहीं, बल्कि वह मूल कंपन है जिससे अनंत ब्रह्मांड प्रकट हुए हैं। इसमें 'अ' (सृजन), 'उ' (पालन) और 'म' (लय) समाहित हैं। ॐ की उपासना ही सर्वस्व है। जैसे वृक्ष की जड़ में जल देने से तना, शाखाएं और पत्ते सभी तृप्त हो जाते हैं, वैसे ही ॐ की साधना से सदाशिव, महाविष्णु, त्रिदेव और समस्त देवी-देवताओं की पूजा स्वतः हो जाती है।",
            Icons.Default.BlurOn, Color(0xFFB0BEC5) // Silver/Grey for the Primordial
        ),
        EternalEntity(
            "Nirguna Brahman", "निर्गुण ब्रह्म (निराकार)", CosmicLevel.ABSOLUTE,
            "The Ultimate Reality beyond all names, forms, and attributes (Gunas). It is the silent, unchanging witness of the cosmos, existing before time and space began. It is Pure Potentiality—the blank white screen upon which the colorful movie of the Multiverse is projected. It is the state of God before He wills to create.",
            "यह समस्त गुणों, नामों और रूपों से परे अंतिम निराकार सत्य है। यह ब्रह्मांड का वह मौन और अपरिवर्तनीय साक्षी है जो समय और स्थान के जन्म से पहले भी विद्यमान था। यह शुद्ध संभावना है—वह कोरा पर्दा जिस पर अनंत ब्रह्मांडों का चलचित्र चलता है। यह सृष्टि रचना से पूर्व ईश्वर की अव्यक्त अवस्था है।",
            Icons.Default.FilterVintage, Color(0xFF78909C) // Blue Grey for the Void/Sky
        ),
        EternalEntity(
            "Sat-Chit-Ananda", "सच्चिदानंद (आत्म स्वरूप)", CosmicLevel.ABSOLUTE,
            "The essential nature of the Supreme Reality, experienced as three simultaneous aspects: 'Sat' (Eternal Existence/Truth), 'Chit' (Infinite Consciousness/Knowledge), and 'Ananda' (Absolute Bliss). It is the substance of the Soul (Atman). When one realizes God, they do not 'see' Him, they become this state of Bliss.",
            "परमात्मा का वास्तविक स्वरूप जो तीन रूपों में एक साथ अनुभव किया जाता है: 'सत्' (शाश्वत अस्तित्व/सत्य), 'चित्त' (अनंत चेतना/ज्ञान), और 'आनंद' (परम सुख)। यह आत्मा का मूल सार है। जब कोई ईश्वर को जानता है, तो वह उन्हें 'देखता' नहीं, बल्कि इसी आनंदमय अवस्था में लीन हो जाता है।",
            Icons.Default.SelfImprovement, Color(0xFFFF6F00) // Saffron/Orange for Bliss/Spirituality
        )
    )
    // --- LEVEL 2: MULTIVERSE (THE ARCHITECTS) ---
    val multiverse = listOf(
        EternalEntity(
            "Sada Shiva", "सदाशिव (मल्टीवर्स)", CosmicLevel.MULTIVERSE,
            "The Grand Architect of the Multiverse. For the creation of every single universe, He separates His 'Shakti' to form Adi Shakti (Nature) and enters the universe as Mahadev (Pure Consciousness). Unlike Vishnu, Sada Shiva completely separates the female element from His essence, which is why Mahadev is 'Pure Purusha' and does not take female forms like Mohini. He is the Efficient Cause of creation.",
            "मल्टीवर्स के परम वास्तुकार। प्रत्येक ब्रह्मांड की रचना के लिए, वे अपनी 'शक्ति' को अलग कर 'आदि शक्ति' (प्रकृति) बनाते हैं और स्वयं 'महादेव' (शुद्ध चेतना) के रूप में प्रवेश करते हैं। विष्णु के विपरीत, सदाशिव अपने भीतर से स्त्री तत्व को पूर्णतः अलग कर देते हैं, यही कारण है कि महादेव 'विशुद्ध पुरुष' हैं और मोहिनी जैसा स्त्री रूप धारण नहीं करते। वे सृष्टि के निमित्त कारण हैं।",
            Icons.Default.AccountBalance, Color(0xFF4A148C) // Deep Purple for Mystery/Royalty
        ),
        EternalEntity(
            "Maha-Vishnu", "महाविष्णु (कारणोदकशायी)", CosmicLevel.MULTIVERSE,
            "The Source of Infinite Universes, lying in the Causal Ocean (Karana Ocean). Limitless universes emerge from His skin pores like bubbles when He exhales, and they are destroyed when He inhales. Unlike Shiva, He retains the 'Stree Tatva' (Female Element) within His divine essence. This allows Maa Lakshmi to manifest *from* Him, and gives Him the power to take female avatars like Mohini. He is the Material Cause of creation.",
            "अनंत ब्रह्मांडों के स्रोत, जो कारण सागर (कारणोदक) में शेषशय्या पर विराजमान हैं। जब वे श्वास छोड़ते हैं, तो उनके रोम-छिद्रों से बुलबुलों की भांति अनंत ब्रह्मांड निकलते हैं, और श्वास लेने पर नष्ट हो जाते हैं। शिव के विपरीत, वे अपने भीतर 'स्त्री तत्व' को धारण किए रहते हैं। इसी कारण माँ लक्ष्मी उनसे प्रकट होती हैं और वे मोहिनी जैसा स्त्री रूप धारण कर सकते हैं। वे सृष्टि के उपादान कारण हैं।",
            Icons.Default.Waves, Color(0xFF1A237E) // Deep Blue for the Cosmic Ocean
        )
    )

    // --- LEVEL 3: SCRIPTURAL PROOFS (VEDAS & MANTRAS) ---
    val vedicProofs = listOf(
        // 1. MAHA-VISHNU (Rig Veda)
        SacredTextEntry(
            title = "1) Maha-Vishnu (Rig Veda 10.90.1)",
            subtitle = "The Puruṣa Sukta (Cosmic Being)",
            sanskrit = "सहस्रशीर्षा पुरुषः सहस्राक्षः सहस्रपात् ।\nस भूमिं विश्वतो वृत्वात्यतिष्ठद्दशांगुलम् ॥",
            englishTransliteration = "Sahasra-shirsha Purushah sahasrakshah sahasrapat |\nSa bhumim vishvato vritva atyatishthad dashangulam ||",
            descriptionEn = "The Purusha (Cosmic Being) has a thousand heads, a thousand eyes, and a thousand feet. He pervades the earth (and the entire universe) on all sides and yet exists beyond it by 'ten fingers' (infinity/transcendence). This confirms that Maha-Vishnu is both immanent (inside the universe) and transcendent (outside it).",
            descriptionHi = "विस्तृत प्रमाण: यह मंत्र सिद्ध करता है कि महाविष्णु ही 'विराट पुरुष' हैं। उनके हजारों सिर, हजारों आंखें और हजारों पैर हैं (अर्थात वे सर्वव्यापी हैं)। वे समस्त ब्रह्मांड को चारों ओर से व्याप्त करके भी उससे दस अंगुल (अनंत गुना) परे स्थित हैं। वे सृष्टि के कण-कण में हैं, फिर भी उससे मुक्त हैं।",
            color = Color(0xFF1565C0)
        ),

        // 2. MAHA-VISHNU MANTRA
        SacredTextEntry(
            title = "Maha-Vishnu Mantra",
            subtitle = "Mool Mantra (Ashtakshara)",
            sanskrit = "ॐ नमो नारायणाय",
            englishTransliteration = "Om Namo Narayanaya",
            descriptionEn = "I bow to the Supreme Lord Narayana. The word 'Nara' refers to all living entities and cosmic elements, and 'Ayana' means the resting place or refuge. Thus, Narayana is the ultimate foundation and final destination of all souls in the multiverse.",
            descriptionHi = "अर्थ: मैं भगवान नारायण (महाविष्णु) को नमन करता हूँ। 'नर' का अर्थ है जीव और 'अयन' का अर्थ है आश्रय—अर्थात वे जो सभी प्राणियों के परम आश्रय और आधार हैं। यह अष्टाक्षर मंत्र मोक्ष प्रदान करने वाला और समस्त भय का नाश करने वाला है।",
            color = Color(0xFF1A237E)
        ),

        // 3. SADA-SHIVA PROOF (Upanishad)
        SacredTextEntry(
            title = "2) Sada-Shiva (Śvetāśvatara 3.2)",
            subtitle = "The Sovereign Ruler (Rudra)",
            sanskrit = "एको हि रुद्रो न द्वितीयाय तस्थुः \nय इमान् लोकान् ईशत ईशनीभिः ।\nप्रत्यङ् जनांस्तिष्ठति सञ्चुकोपान्तकाले \nसंसृज्य विश्वा भुवनानि गोपाः ॥",
            englishTransliteration = "Eko hi Rudro na dvitiyaya tasthuh \nya iman lokan ishata ishanibhih |\nPratyang janas tishthati sanchukopantakale \nsamsrijya vishva bhuvanani gopah ||",
            descriptionEn = "Rudra (Sada-Shiva) is truly one; there is no second. He rules all the worlds with His supreme powers (Ishanibhih). He stands opposite all beings, creates all worlds, protects them, and withdraws them at the end of time. This verse establishes His non-dual nature.",
            descriptionHi = "विस्तृत प्रमाण: यह मंत्र सदाशिव की अद्वैत स्थिति को स्पष्ट करता है—'रुद्र एक ही है, उनके जैसा दूसरा कोई नहीं'। वे अपनी 'ईशनी' (सर्वोच्च शक्तियों) द्वारा समस्त अनंत ब्रह्मांडों पर शासन करते हैं। वे ही सृष्टि की रचना करते हैं, उसका पालन करते हैं और प्रलयकाल में सबका संहार कर उसे अपने भीतर समेट लेते हैं।",
            color = Color(0xFF4A148C)
        ),

        // 4. SADA-SHIVA MANTRA
        SacredTextEntry(
            title = "Sada-Shiva Mantra",
            subtitle = "Panchakshari Mantra",
            sanskrit = "ॐ नमः शिवाय",
            englishTransliteration = "Om Namah Shivaya",
            descriptionEn = "I bow to Shiva, the Auspicious One. The syllables 'Na-Ma-Shi-Va-Ya' represent the five elements (Earth, Water, Fire, Air, Space) and the five cosmic acts of God (Creation, Preservation, Destruction, Grace, and Concealment). Chanting this purifies the five senses.",
            descriptionHi = "अर्थ: मैं कल्याणकारी भगवान शिव को नमन करता हूँ। यह पंचाक्षर मंत्र पांच तत्वों (पृथ्वी, जल, अग्नि, वायु, आकाश) और ईश्वर के पांच कृत्यों (पंचकृत्य) का प्रतीक है। यह आत्मा को परम चेतना से जोड़ता है और चित्त को शुद्ध करता है।",
            color = Color(0xFF4A148C)
        ),

        // 5. NARAYANA SUKTAM
        SacredTextEntry(
            title = "3) Maha-Vishnu (All-Pervasive)",
            subtitle = "Narayana Suktam",
            sanskrit = "यच्च किञ्चिज्जगत्यस्मिन् दृश्यते श्रूयतेऽपि वा ।\nअन्तर्बहिश्च तत्सर्वं व्याप्य नारायणः स्थितः ॥",
            englishTransliteration = "Yac-ca kin-cij-jagaty-asmin drishyate shruyate-pi va |\nAntar-bahish-ca tat-sarvam vyapya narayanah sthitah ||",
            descriptionEn = "Whatever is seen or heard in this universe, whether inside or outside, Narayana (Maha-Vishnu) stands pervading it all. He is the Antaryami (Inner Controller) of every atom and the Super-soul residing in the heart of every being.",
            descriptionHi = "विस्तृत प्रमाण: इस जगत में जो कुछ भी देखा या सुना जाता है, चाहे वह अंदर हो या बाहर, नारायण उन सब में व्याप्त होकर स्थित हैं। वे ही वह परम सत्य हैं जो हर परमाणु और हर ब्रह्मांड के भीतर और बाहर एक साथ विद्यमान हैं।",
            color = Color(0xFF0D47A1)
        ),

        // 6. MAYA PROOF (Upanishad)
        SacredTextEntry(
            title = "4) Sada-Shiva (Master of Maya)",
            subtitle = "Śvetāśvatara Upaniṣad 4.10",
            sanskrit = "मायां तु प्रकृतिं विद्यान्मायिनं च महेश्वरम् ।\nतस्यावयवभूतैस्तु व्याप्तं सर्वं जगत् ॥",
            englishTransliteration = "Mayam tu prakritim vidyan-mayinam tu maheshvaram |\nTasyavayava-bhutaistu vyaptam sarvam idam jagat ||",
            descriptionEn = "Know that Maya is Nature (Prakriti), and the Great Lord (Maheshvara) is the Wielder/Master of Maya. He is not bound by illusion but controls it. This whole universe is filled with beings who are but parts of His divine energy.",
            descriptionHi = "विस्तृत प्रमाण: यह मंत्र स्पष्ट करता है कि प्रकृति केवल एक शक्ति (माया) है और महेश्वर (सदाशिव) उस माया के स्वामी (मायी) हैं। वे माया के अधीन नहीं, बल्कि माया उनके अधीन है। सम्पूर्ण जगत् उनके ही अंशों और ऊर्जा से व्याप्त है।",
            color = Color(0xFF6A1B9A)
        )
    )
    // --- LEVEL 4: INSIDE OUR UNIVERSE (THE TRIDEV & TRIDEVI) ---
    val universe = listOf(
        EternalEntity(
            "Mahadev (Rudra)", "महादेव (विशुद्ध पुरुष)", CosmicLevel.UNIVERSE,
            "The Destroyer and Transformer. He is the specific manifestation of Sada Shiva within this particular universe. As He separated the 'Stree Tatva' (Female Element) to create Adi Shakti, He remains as the Pure Purusha (Consciousness). Therefore, He never takes a female avatar (unlike Vishnu's Mohini form). He is 'Mahakal'—the one who transcends time and destroys the universe at the end of the Kalpa to restore balance.",
            "वे इस ब्रह्मांड के भीतर सदाशिव के प्रत्यक्ष स्वरूप हैं। चूँकि उन्होंने 'स्त्री तत्व' को स्वयं से अलग कर आदि शक्ति का निर्माण किया, इसलिए वे 'विशुद्ध पुरुष' (शुद्ध चेतना) हैं। यही कारण है कि वे कभी मोहिनी जैसा स्त्री अवतार नहीं लेते। वे 'महाकाल' हैं—जो समय से परे हैं और कल्प के अंत में अधर्म का नाश कर सृष्टि का संतुलन पुनः स्थापित करते हैं। उनका कार्य संहार और परिवर्तन है।",
            Icons.Default.Landscape, Color(0xFF616161)
        ),
        EternalEntity(
            "Maa Adi Shakti", "माँ आदि शक्ति (प्रकृति)", CosmicLevel.UNIVERSE,
            "The Supreme Primal Energy (Prakriti) separated from Sada Shiva to empower the creation. Without Her, Shiva is merely 'Shava' (a corpse), for She is the power of action (Kriya Shakti). She manifests as the Navadurga to protect the devotees and as the Mahavidyas to provide wisdom. She is the dynamic force behind the creation, preservation, and destruction of the universe.",
            "वे सदाशिव से पृथक हुई परम आदि शक्ति (प्रकृति) हैं, जो सृष्टि को ऊर्जा प्रदान करती हैं। उनके बिना शिव केवल 'शव' (निष्क्रिय) समान हैं, क्योंकि वे ही क्रिया शक्ति हैं। वे भक्तों की रक्षा के लिए नवदुर्गा और ज्ञान के लिए महाविद्याओं के रूप में प्रकट होती हैं। वे ही ब्रह्मांड के सृजन, पालन और संहार के पीछे की गतिशील शक्ति हैं। वे प्रकृति का आधार हैं।",
            Icons.Default.LocalFireDepartment, Color(0xFFD81B60)
        ),
        EternalEntity(
            "Lord Vishnu", "भगवान विष्णु (पालनहार)", CosmicLevel.UNIVERSE,
            "The Preserver and the manifestation of Maha-Vishnu within this universe. Unlike Mahadev, He retains the 'Stree Tatva' (Female Element) within His essence. This divine quality allows Him to manifest Maa Lakshmi from within Himself and to take the female form of 'Mohini' to protect Dharma. He sustains the 14 Lokas and incarnates as the Dashavatara whenever righteousness declines.",
            "वे इस ब्रह्मांड के पालनहार और महाविष्णु के स्वरूप हैं। महादेव के विपरीत, वे अपने भीतर 'स्त्री तत्व' को धारण करते हैं। यह दिव्य गुण उन्हें अपने भीतर से माँ लक्ष्मी को प्रकट करने और धर्म की रक्षा हेतु 'मोहिनी' रूप धारण करने की शक्ति देता है। वे १४ लोकों का पालन करते हैं और जब-जब धर्म की हानि होती है, वे दशावतार लेकर पृथ्वी पर अवतरित होते हैं।",
            Icons.Default.Spa, Color(0xFF0277BD)
        ),
        EternalEntity(
            "Maa Lakshmi", "माँ लक्ष्मी (वैभव)", CosmicLevel.UNIVERSE,
            "The Goddess of Wealth, Prosperity, and Fortune. She manifests directly from Lord Vishnu's inherent 'Stree Tatva'. She represents the dynamic energy of preservation and resources. Whenever Vishnu incarnates (e.g., as Rama or Krishna), She accompanies Him (as Sita or Radha). She expands into Ashta Lakshmi to provide eight distinct forms of wealth to the devotees.",
            "धन, वैभव और सौभाग्य की देवी। वे भगवान विष्णु के अंतर्निहित 'स्त्री तत्व' से प्रकट होती हैं। वे पालन और संसाधनों की गतिशील ऊर्जा हैं। जब भी विष्णु अवतार लेते हैं (जैसे राम या कृष्ण), वे उनकी शक्ति के रूप में साथ आती हैं (जैसे सीता या राधा)। वे भक्तों को आठ प्रकार के धन प्रदान करने के लिए अष्ट लक्ष्मी के रूप में विस्तारित होती हैं।",
            Icons.Default.Diamond, Color(0xFFE91E63)
        ),
        EternalEntity(
            "Brahma Dev", "ब्रह्मा देव (सृष्टिकर्ता)", CosmicLevel.UNIVERSE,
            "The Creator of the physical universe, born from the lotus emerging from Garbhodakshayi Vishnu's navel. He engineers the planetary systems and life forms. His life span is 100 Divine Years (equivalent to one breath of Maha-Vishnu). At the end of His life, He merges back into the source, marking the 'Mahapralaya' (Great Dissolution) of the universe.",
            "वे भौतिक ब्रह्मांड के रचयिता हैं, जो गर्भोदकशायी विष्णु की नाभि से निकले कमल से उत्पन्न हुए हैं। वे ग्रह मंडलों और जीव-जंतुओं की रचना करते हैं। उनकी आयु १०० दिव्य वर्ष है (जो महाविष्णु के एक श्वास के बराबर है)। अपने जीवन के अंत में, वे वापस स्रोत में विलीन हो जाते हैं, जिससे ब्रह्मांड का 'महाप्रलय' होता है।",
            Icons.Default.Edit, Color(0xFFF9A825)
        ),
        EternalEntity(
            "Maa Saraswati", "माँ सरस्वती (ज्ञान)", CosmicLevel.UNIVERSE,
            "The Goddess of Knowledge, Wisdom, and Arts. There is a distinction in Her origin: The form that emerged from Brahma's mouth (Vak/Speech) is considered His daughter. The eternal form (Vidya/Knowledge) that originated from Lord Vishnu is Brahma's eternal consort. She provides the intelligence required for creation.",
            "वे ज्ञान, बुद्धि और कला की देवी हैं। उनकी उत्पत्ति में एक भेद है: जो रूप ब्रह्मा के मुख से (वाक) प्रकट हुआ, वह उनकी पुत्री मानी जाती हैं। जो शाश्वत रूप (विद्या) भगवान विष्णु से उत्पन्न हुआ, वह ब्रह्मा की पत्नी हैं। वे सृष्टि रचना के लिए आवश्यक बुद्धि प्रदान करती हैं।",
            Icons.Default.MenuBook, Color(0xFFFB8C00)
        )
    )
    // --- LEVEL 5: SPECIFIC FORMS & AVATARS (Final Complete List) ---
    val specificForms = listOf(
        EternalEntity(
            "11 Rudras", "११ रुद्रावतार", CosmicLevel.FORMS,
            "Mahadev expanded into 11 Rudras to maintain cosmic balance and govern the various forces of nature and human consciousness. These forms represent the fierce protection of the universe. The 11th Rudra is 'Bhava', the symbol of existence and creation, from whom Lord Hanuman manifested as an 'Ansh' (part) to serve the divine mission.",
            "महादेव ने सृष्टि के संतुलन, सुरक्षा और सूक्ष्म संचालन के लिए स्वयं को ११ रुद्रों में विस्तारित किया। ये रूप प्रकृति की प्रचंड शक्तियों और मनुष्य की आंतरिक इंद्रियों को नियंत्रित करते हैं। इनमें ११वां रूप 'भव' (Bhava) है, जो अस्तित्व और शाश्वत सृजन का प्रतीक है। जब ब्रह्मांड में संतुलन की आवश्यकता हुई, तो इन्हीं 'भव' रूप के अंश से भगवान हनुमान का प्राकट्य हुआ। ये ११ रुद्र शिव की उस अनंत शक्ति के प्रतीक हैं जो हर प्रलय के बाद पुनर्निर्माण का मार्ग प्रशस्त करती है।",
            Icons.Default.Security, Color(0xFF546E7A),
            "Kapali (कपाली), Pingala (पिंगल), Bhima (भीम), Virupaksha (विरूपाक्ष), Vilohita (विलोहित), Shastha (शास्ता), Ajapada (अजपाद), Ahirbudhnya (अहिर्बुध्न्य), Sambhu (शम्भु), Chanda (चण्ड), Bhava (भव)"
        ),
        EternalEntity(
            "Lord Hanuman", "श्री हनुमान (रुद्रावतार - भव)", CosmicLevel.FORMS,
            "The Avatar of the 11th Rudra 'Bhava'. Born to serve Lord Rama, He is the ultimate embodiment of 'Bhakti' (devotion), 'Shakti' (strength), and 'Brahmacharya' (celibacy). As a Rudravatar, He possesses the power of Shiva and the heart of a devotee, making Him the bridge between the human and the divine.",
            "भगवान शिव के ११वें रुद्र रूप 'भव' (Bhava) के साक्षात अवतार। जब भगवान विष्णु ने त्रेतायुग में राम अवतार लिया, तो महादेव ने उनकी सेवा और धर्म की स्थापना के लिए हनुमान रूप धारण किया। वे बल, बुद्धि और विद्या के सागर होने के साथ-साथ अटूट भक्ति के सर्वोच्च शिखर हैं। 'अष्ट सिद्धि नौ निधि के दाता' के रूप में वे अपने भक्तों के सभी संकटों का हरण करते हैं। वे चिरंजीवी हैं और कलयुग में सबसे जाग्रत देवता माने जाते हैं, जो केवल 'राम' नाम के स्मरण से ही सहायता के लिए उपस्थित हो जाते हैं।",
            Icons.Default.Favorite, Color(0xFFFF6F00),
            "Bajrangbali (बजरंगबली), Maruti (मारुति), Anjaneya (आंजनेय), Sankat Mochan (संकट मोचन), Mahavira (महावीर)"
        ),
        EternalEntity(
            "Divine Forms of Shiva", "महादेव के अन्य रूप (पशुपतिनाथ, आदि)", CosmicLevel.FORMS,
            "Peaceful and cosmic forms of Shiva worshiped for grace, yoga, and liberation. These forms highlight His role as the Adi-Guru and the protector of all living beings, from the smallest insect to the highest god.",
            "महादेव केवल संहारक नहीं, बल्कि परम कल्याणकारी पालनहार भी हैं। 'पशुपतिनाथ' के रूप में वे समस्त जीवों (पशुओं) के स्वामी और रक्षक हैं। 'भोलेनाथ' के रूप में वे इतने सरल हैं कि मात्र निष्कपट जलार्पण से प्रसन्न हो जाते हैं। 'भूतनाथ' के रूप में वे उन तत्वों के स्वामी हैं जिन्हें संसार त्याग देता है। 'नटराज' रूप में उनका नृत्य सृष्टि के निर्माण और विनाश के छंद को नियंत्रित करता है, जबकि 'दक्षिणामूर्ति' के रूप में वे मौन रहकर सर्वोच्च ज्ञान देने वाले आदि-गुरु हैं।",
            Icons.Default.SelfImprovement, Color(0xFF4A148C),
            "Pashupatinath (पशुपतिनाथ), Bholenath (भोलेनाथ), Bhootnath (भूतनाथ), Nataraja (नटराज), Dakshinamurthy (दक्षिणामूर्ति), Somnath (सोमनाथ)"
        ),
        EternalEntity(
            "Fierce Manifestations", "उग्र रूप (वीरभद्र, भैरव, भद्रकाली)", CosmicLevel.FORMS,
            "The terrifying forms manifested from Shiva's wrath to destroy 'Adharma' (unrighteousness) and Ego. These forms serve as a reminder that destruction is a necessary precursor to new creation.",
            "जब ब्रह्मांड में अहंकार और अधर्म अपनी सीमा पार कर लेता है, तब शिव के क्रोध से वीरभद्र, कालभैरव और भद्रकाली जैसे उग्र रूप जन्म लेते हैं। दक्ष प्रजापति के यज्ञ में माता सती के अपमान के प्रतिशोध स्वरूप वीरभद्र का जन्म हुआ, जो शिव के कोप का मूर्त रूप हैं। कालभैरव समय के अधिपति हैं, जो यह सिखाते हैं कि मृत्यु और काल अटल सत्य हैं। ये रूप सिद्ध करते हैं कि न्याय के लिए कभी-कभी रुद्र का उग्र होना अनिवार्य है ताकि नए सृजन के लिए भूमि तैयार हो सके।",
            Icons.Default.LocalFireDepartment, Color(0xFFD32F2F),
            "Virabhadra (वीरभद्र), Kalabhairava (कालभैरव), Bhadrakali (भद्रकाली)"
        ),
        EternalEntity(
            "9 Durgas", "नवदुर्गा", CosmicLevel.FORMS,
            "Maa Adi Shakti manifests as Navadurga (9 forms) to guide the soul through the different stages of spiritual evolution and to protect the righteous during Navratri.",
            "माँ आदि शक्ति ने भक्तों के आध्यात्मिक उत्थान और असुरों के समूल विनाश के लिए नौ विशिष्ट रूपों (नवदुर्गा) को धारण किया। शैलपुत्री स्थिरता की देवी हैं, ब्रह्मचारिणी तपस्या की, और चंद्रघंटा साहस का प्रतीक हैं। कूष्माण्डा ने ब्रह्मांड की रचना की, तो स्कंदमाता ममता का रूप हैं। कात्यायनी योद्धा शक्ति हैं, कालरात्रि अंधकार का नाश करती हैं, महागौरी पवित्रता देती हैं, और सिद्धिदात्री समस्त सिद्धियों की प्रदाता हैं। नवरात्रि के पावन पर्व पर इन नौ रूपों की आराधना से साधक को भौतिक और आध्यात्मिक दोनों संपदाओं की प्राप्ति होती है।",
            Icons.Default.AutoAwesome, Color(0xFFC2185B),
            "Shailaputri (शैलपुत्री), Brahmacharini (ब्रह्मचारिणी), Chandraghanta (चंद्रघंटा), Kushmanda (कूष्माण्डा), Skandamata (स्कंदमाता), Katyayani (कात्यायनी), Kalaratri (कालरात्रि), Mahagauri (महागौरी), Siddhidatri (सिद्धिदात्री)"
        ),
        EternalEntity(
            "Divine Forms of Shakti", "शक्ति के अन्य रूप (अन्नपूर्णा, कामाख्या)", CosmicLevel.FORMS,
            "Manifestations of the Goddess representing the various needs of existence: nourishment, desire, knowledge, and cosmic sovereignty. She is the mother who sustains as much as She is the warrior who protects.",
            "माँ आदि शक्ति के अनंत रूप संसार की विभिन्न आवश्यकताओं की पूर्ति करते हैं। 'अन्नपूर्णा' के रूप में वे काशी की अधिष्ठात्री हैं, जो यह सुनिश्चित करती हैं कि कोई भी प्राणी भूखा न रहे। 'कामाख्या' के रूप में वे सृजन और प्रजनन की दिव्य शक्ति का प्रतीक हैं। 'मीनाक्षी' और 'विशालाक्षी' उनके राजसी और कृपापूर्ण नेत्रों वाले स्वरूप हैं जो भक्तों का मार्गदर्शन करते हैं। 'ललिता त्रिपुर सुंदरी' के रूप में वे तीनों लोकों की स्वामिनी हैं, जो सुंदरता और ब्रह्मांडीय व्यवस्था का संतुलन बनाए रखती हैं।",
            Icons.Default.Restaurant, Color(0xFF880E4F),
            "Annapurna (अन्नपूर्णा), Kamakhya (कामाख्या), Meenakshi (मीनाक्षी), Vishalakshi (विशालाक्षी), Lalita Tripura Sundari (ललिता त्रिपुर सुंदरी)"
        ),
        EternalEntity(
            "Forms of Brahma", "ब्रह्मा जी के रूप (प्रजापति, हिरण्यगर्भ)", CosmicLevel.FORMS,
            "Manifestations of the Creator representing cosmic origins, the blueprint of life, and the lineage of all beings. While He is the engineer of the physical world, He remains the observer of its complexity.",
            "यद्यपि ब्रह्मा जी के लिए अलग से अवतारों की कथाएं प्रचलित नहीं हैं, किंतु सृष्टि रचना के लिए उन्होंने कई कार्य-आधारित रूप धारण किए। 'हिरण्यगर्भ' के रूप में वे ब्रह्मांडीय अंड के भीतर से निकले मूल चैतन्य हैं। 'प्रजापति' के रूप में वे समस्त मानव और देव प्रजाति के पूर्वज और रक्षक हैं। 'विधाता' के रूप में वे प्रत्येक जीव के कर्मानुसार उसका भाग्य लिखते हैं। वे 'पितामह' हैं जो सुर और असुर दोनों को समान रूप से ज्ञान प्रदान करते हैं। उनकी उपस्थिति हर उस स्थान पर है जहाँ निर्माण और रचना का संकल्प लिया जाता है।",
            Icons.Default.Edit, Color(0xFFF9A825),
            "Prajapati (प्रजापति), Hiranyagarbha (हिरण्यगर्भ), Pitamaha (पितामह), Vidhata (विधाता), Vishwakarma (विश्वकर्मा - Architect)"
        ),
        EternalEntity(
            "Forms of Saraswati", "सरस्वती, सावित्री और गायत्री", CosmicLevel.FORMS,
            "Forms of the Goddess of Knowledge representing the three pillars of civilization: Speech (Vak), Knowledge (Vidya), and Spiritual Wisdom (Gayatri).",
            "माँ सरस्वती ज्ञान की वह अखंड धारा हैं जो संसार को अज्ञान के अंधकार से मुक्त करती हैं। 'शारदा' के रूप में वे कला, संगीत और साहित्य की अधिष्ठात्री हैं। 'गायत्री' के रूप में वे 'वेदमाता' हैं, जो सूर्य के तेज के समान बुद्धि को शुद्ध करती हैं। 'सावित्री' के रूप में वे ब्रह्मा की क्रियाशील शक्ति हैं जो सृष्टि के विस्तार में सहायक होती हैं। 'वाक' के रूप में वे शब्द और वाणी हैं, जिनके बिना संचार असंभव है। 'ब्राह्मणी' के रूप में वे उस ब्रह्म ज्ञान की प्रदाता हैं जो मोक्ष का द्वार खोलता है।",
            Icons.Default.MenuBook, Color(0xFFFB8C00),
            "Sharada (शारदा), Gayatri (गायत्री), Savitri (सावित्री), Brahmani (ब्राह्मणी), Vak (वाक)"
        ),
        EternalEntity(
            "Bhadrakali", "भद्रकाली और वीरभद्र का प्राकट्य", CosmicLevel.FLOW,
            "The ultimate theological proof of Shiva as Ardhanarishwar. This expansion explains how the masculine and feminine aspects of the divine are inseparable, manifesting as a single unit when cosmic justice is required beyond the physical world.",
            "यह शिव के 'अर्धनारीश्वर' स्वरूप का परम दार्शनिक प्रमाण है। यद्यपि महादेव ने सृष्टि के भौतिक संचालन हेतु अपनी शक्ति (आदि शक्ति) को स्वयं से अलग किया, तदपि वे उनके भीतर वैसे ही समाहित रहती हैं जैसे अग्नि में उसकी उष्णता। जब सती के वियोग और अपमान ने शिव के धैर्य को तोड़ा, तो उनके भीतर की सुप्त शक्ति उनके योग-संकल्प से जाग्रत हुई। उन्होंने अपनी जटा भूमि पर पटक कर वीरभद्र (क्रोध का पुरुष तत्व) और भद्रकाली (शक्ति का उग्र तत्व) को एक साथ प्रकट किया। यह सिद्ध करता है कि महादेव 'विशुद्ध पुरुष' होकर भी अपने संकल्प मात्र से स्त्री और पुरुष दोनों शक्तियों को मूर्त रूप दे सकते हैं।",
            Icons.Default.Psychology, Color(0xFFB71C1C)
        ),
        EternalEntity(
            "Nature Forms (Shakti)", "प्रकृति रूप (भ्रामरी, शाकम्भरी)", CosmicLevel.FORMS,
            "Incarnations specifically aimed at protecting the environment and ecological balance. These forms teach us that Nature is the direct visible body of the Mother Goddess.",
            "माँ प्रकृति की वह रक्षक हैं जो संकट के समय पर्यावरण और पारिस्थितिक तंत्र का संतुलन बनाए रखती हैं। जब अरुणासुर नामक असुर ने जीवों को प्रताड़ित किया, तो माँ ने 'भ्रामरी' (करोड़ों भंवरों का समूह) बनकर उसका अंत किया। जब पृथ्वी पर भयानक अकाल पड़ा, तो उन्होंने 'शाकम्भरी' रूप धारण किया और अपने शरीर से उत्पन्न वनस्पतियों से समस्त प्राणियों का भरण-पोषण किया। 'शीतला माता' के रूप में वे महामारियों और रोगों से मुक्ति देती हैं। ये रूप हमें सिखाते हैं कि प्रकृति की सेवा ही आदि शक्ति की सच्ची पूजा है।",
            Icons.Default.NaturePeople, Color(0xFF2E7D32),
            "Bhramari (भ्रामरी), Shakambhari (शाकम्भरी), Sheetala (शीतला), Chamunda (चामुंडा)"
        ),
        EternalEntity(
            "Ardhanarishwara", "अर्धनारीश्वर (शिव-शक्ति)", CosmicLevel.FORMS,
            "The perfect synthesis of 'Purusha' and 'Prakriti'. This form emphasizes that the divine transcends gender and that creation is only possible through the unity of consciousness and energy.",
            "भगवान शिव और माँ पार्वती का वह दिव्य संयुक्त स्वरूप जो मध्य से विभाजित है, फिर भी एक है। यह इस महान सत्य का उद्घोष है कि 'पुरुष' (चेतना) और 'प्रकृति' (ऊर्जा) वास्तव में एक ही सत्य के दो पहलू हैं। जिस प्रकार शब्द और उसका अर्थ अलग नहीं हो सकते, उसी प्रकार शिव और शक्ति अभिन्न हैं। यह रूप सिखाता है कि सृष्टि का मूल आधार संतुलन है। परम स्तर पर ईश्वर न पूर्णतः पुरुष है न नारी, वह केवल एक 'तत्व' है जो संसार के लिए इन दोनों रूपों में स्वयं को प्रकट करता है।",
            Icons.Default.InvertColors, Color(0xFF9C27B0)
        ),
        EternalEntity(
            "Harihara", "हरिहर (शंकर-नारायण)", CosmicLevel.FORMS,
            "A theological bridge proving that the Preserver (Vishnu) and the Destroyer (Shiva) are one and the same. This form eliminates the illusion of duality between different spiritual paths.",
            "यह भगवान विष्णु (हरि) और भगवान शिव (हर) का अद्भुत और दुर्लभ स्वरूप है, जिसमें दाईं ओर विष्णु और बाईं ओर शिव विराजमान हैं। यह रूप भक्तों को सिखाता है कि 'पालन' और 'संहार' एक ही ईश्वर के दो अलग कार्य हैं, अलग सत्ताएँ नहीं। जहाँ विष्णु जी हृदय में 'स्त्री तत्व' रखकर संसार का पोषण और मधुरता बनाए रखते हैं, वहीं शिव 'विशुद्ध पुरुष' के रूप में वैराग्य और मोक्ष की ओर ले जाते हैं। हरिहर की उपासना वैष्णव और शैव मतों के कृत्रिम भेद को मिटाकर अद्वैत ज्ञान की ओर ले जाती है।",
            Icons.Default.InvertColors, Color(0xFF1976D2)
        ),
        EternalEntity(
            "Lord Dattatreya", "भगवान दत्तात्रेय (त्रिमूर्ति अवतार)", CosmicLevel.FORMS,
            "The composite incarnation of the Trinity, representing the 'Guru Tattva' that flows through all creation. He proves that the seeker can find a teacher in every element of existence.",
            "ब्रह्मा, विष्णु और महेश के सामूहिक तेज से उत्पन्न भगवान दत्तात्रेय, जो महर्षि अत्रि और माता अनुसूया के पुत्र बने। उनके तीन मुख और छह हाथ त्रिदेवों की संयुक्त शक्तियों के प्रतीक हैं। वे मल्टीवर्स के 'आदि-गुरु' हैं, जो सिद्ध करते हैं कि ज्ञान किसी सीमा में बंधा नहीं है। उन्होंने प्रकृति के २४ तत्वों (जैसे पृथ्वी, जल, अग्नि, वायु, और यहाँ तक कि एक मकड़ी) को अपना गुरु बनाया। वे सिखाते हैं कि एक सच्चा साधक वही है जो सृष्टि के कण-कण से सीखने के लिए तैयार रहे।",
            Icons.Default.School, Color(0xFFE65100),
            "Brahma-Vishnu-Mahesh (त्रिमूर्ति), Avadhuta (अवधूत), Digambara (दिगंबर)"
        ),
        EternalEntity(
            "10 Avatars", "दशावतार (विष्णु)", CosmicLevel.FORMS,
            "The chronological progression of consciousness as Vishnu incarnates in various forms to restore Dharma and evolve the state of existence through the Yugas.",
            "'यदा यदा हि धर्मस्य ग्लानिर्भवति भारत' — जब भी धर्म की मर्यादा लुप्त होती है, भगवान विष्णु अवतार लेते हैं। यह केवल कथाएं नहीं, बल्कि चेतना के विकास का क्रम है। मत्स्य ने वेदों को बचाया, कूर्म ने मंथन का आधार दिया, वराह ने पृथ्वी को अंधकार से निकाला, और नरसिंह ने अहंकार का संहार किया। वामन ने त्याग सिखाया, परशुराम ने अन्याय मिटाया, राम ने मर्यादा स्थापित की और कृष्ण ने कर्मयोग दिया। बुद्ध ने करुणा सिखाई और भविष्य में कल्कि अधर्म का अंतिम विनाश करेंगे।",
            Icons.Default.HistoryEdu, Color(0xFF0277BD),
            "Matsya (मत्स्य), Kurma (कूर्म), Varaha (वराह), Narasimha (नरसिंह), Vamana (वामन), Parashurama (परशुराम), Rama (राम), Krishna (कृष्ण), Buddha (बुद्ध), Kalki (कल्कि)"
        ),
        EternalEntity(
            "Divine Forms of Vishnu", "विष्णु के अन्य रूप (जगन्नाथ, वेंकटेश्वर)", CosmicLevel.FORMS,
            "Localized and special manifestations of Vishnu worshiped for their direct accessibility and salvation in the current age (Kali Yuga).",
            "दशावतारों के अतिरिक्त, भगवान विष्णु कलयुग के दुखों के निवारण के लिए कई विशेष रूपों में पूजे जाते हैं। 'वेंकटेश्वर' (बालाजी) कलयुग के प्रत्यक्ष देव हैं जो तिरुमाला पर्वत पर विराजमान हैं। 'जगन्नाथ' (जगत के नाथ) पुरी में अपने भाई और बहन के साथ साक्षात लीला करते हैं। 'रंगनाथ' शेषशय्या पर लेटे हुए उस शांत चित्त का प्रतीक हैं जो संसार को थामे हुए है। 'सत्यनारायण' सत्य के उस व्रत का रूप हैं जिसे सामान्य गृहस्थ भी सरलता से अपना सकता है। ये रूप विष्णु की उस करुणा का प्रतीक हैं जो हर युग में भक्तों के समीप रहती है।",
            Icons.Default.TempleHindu, Color(0xFF1565C0),
            "Venkateswara (वेंकटेश्वर/बालाजी), Jagannath (जगन्नाथ), Ranganatha (रंगनाथ), Hari (हरि), Satyanarayana (सत्यनारायण)"
        ),
        EternalEntity(
            "Radha vs. Rukmini", "राधा और रुक्मिणी (अंतर)", CosmicLevel.FORMS,
            "The deep theological distinction between 'Hladini Shakti' (The internal ecstasy of Love) and 'Lakshmi Avatar' (The external duty of Dharma).",
            "राधा और रुक्मिणी को अक्सर अलग समझा जाता है, किंतु वे एक ही महाशक्ति के दो आयाम हैं। राधा कृष्ण की 'आह्लादिनी शक्ति' (आंतरिक आनंद) हैं, जो विवाह और सामाजिक मर्यादाओं से परे आत्मा और परमात्मा के मिलन का प्रतीक हैं। रुक्मिणी जी साक्षात् लक्ष्मी का अवतार और द्वारका की पटरानी हैं, जो धर्म, मर्यादा और पत्नी-धर्म का पालन करती हैं। राधा 'प्रेम' की पराकाष्ठा हैं, तो रुक्मिणी 'समर्पण और कर्तव्य' की। कृष्ण का नाम राधा के साथ इसलिए लिया जाता है क्योंकि प्रेम का संबंध आत्मा से है, जो कर्तव्य से भी ऊंचा माना गया है।",
            Icons.Default.FavoriteBorder, Color(0xFFAD1457),
            "Radha (राधा - आह्लादिनी शक्ति), Rukmini (रुक्मिणी - लक्ष्मी अवतार/पत्नी), Satyabhama (सत्यभामा)"
        ),
        EternalEntity(
            "Ashta Lakshmi", "अष्ट लक्ष्मी", CosmicLevel.FORMS,
            "The eight manifestations of wealth that cover every aspect of a fulfilling life, from material money to internal courage and knowledge.",
            "माँ लक्ष्मी केवल स्वर्ण और मुद्रा की देवी नहीं हैं, वे जीवन की सर्वांगीण समृद्धि हैं। अष्ट लक्ष्मी के आठ रूप मनुष्य की हर आवश्यकता को पूरा करते हैं। 'आदि लक्ष्मी' मूल शक्ति हैं, 'धन लक्ष्मी' आर्थिक संपन्नता देती हैं, और 'धान्य लक्ष्मी' भोजन की प्रचुरता प्रदान करती हैं। 'गज लक्ष्मी' राजसी वैभव और शक्ति देती हैं, 'संतान लक्ष्मी' वंश बढ़ाती हैं, और 'वीर लक्ष्मी' विपत्तियों में साहस प्रदान करती हैं। 'विद्या लक्ष्मी' ज्ञान की देवी हैं, जबकि 'विजय लक्ष्मी' हर क्षेत्र में सफलता दिलाती हैं।",
            Icons.Default.Diamond, Color(0xFFE91E63),
            "Adi (आदि), Dhana (धन), Dhanya (धान्य), Gaja (गज), Santana (संतान), Veera (वीर), Vidya (विद्या), Vijaya (विजय)"
        ),
        EternalEntity(
            "Divine Forms of Lakshmi", "लक्ष्मी के अन्य रूप (पद्मावती, भूदेवी)", CosmicLevel.FORMS,
            "Alternative manifestations of the Goddess of Fortune that accompany the various forms of Vishnu throughout the Multiverse.",
            "विष्णु के विभिन्न रूपों के साथ माँ लक्ष्मी भी अलग-अलग नामों और स्वरूपों में प्रकट होती हैं। भगवान वेंकटेश्वर के साथ वे 'पद्मावती' हैं जो कमल वन में निवास करती हैं। वराह अवतार के साथ वे 'भूदेवी' (धरती माँ) हैं, जो धैर्य और सहनशीलता का प्रतीक हैं। विष्णु की अर्धांगिनी के रूप में वे 'श्रीदेवी' हैं जो ब्रह्मांड की रानी हैं। तुलसी (वृंदा) के रूप में वे विष्णु की वह प्रिया हैं जिनके बिना उनका भोग अधूरा रहता है। ये रूप सिद्ध करते हैं कि जहाँ नारायण हैं, वहाँ लक्ष्मी किसी न किसी रूप में सदैव उपस्थित रहती हैं।",
            Icons.Default.Spa, Color(0xFFC2185B),
            "Padmavati (पद्मावती), Bhudevi (भूदेवी), Sridevi (श्रीदेवी), Tulsi (तुलसी)"
        ),
        EternalEntity(
            "Lakshmi & Alakshmi", "लक्ष्मी और अलक्ष्मी (सौभाग्य-दुर्भाग्य)", CosmicLevel.FORMS,
            "The twin sisters who personify the ultimate duality of the material world. This entry emphasizes the importance of internal and external purity (Shaucha).",
            "समुद्र मंथन के दौरान महालक्ष्मी से पूर्व उनकी बड़ी बहन 'अलक्ष्मी' प्रकट हुईं, जिन्हें 'ज्येष्ठा' भी कहा जाता है। यह इस कड़वे सत्य का प्रतीक है कि सुख से पहले प्रायः संघर्ष और कड़वाहट (विष) सामने आती है। जहाँ लक्ष्मी जी सुख, समृद्धि और मधुरता (मिठास) की देवी हैं, वहीं अलक्ष्मी दरिद्रता, कलह, आलस्य और कड़वाहट (नींबू-मिर्च) का प्रतीक हैं। लक्ष्मी जी वहाँ वास करती हैं जहाँ स्वच्छता और धर्म है, जबकि अलक्ष्मी वहाँ जहाँ गंदगी और अधर्म है। इसीलिए दीपावली पर अलक्ष्मी को विदा कर लक्ष्मी का स्वागत किया जाता है, ताकि घर में कलह का अंत और शांति का संचार हो।",
            Icons.Default.Contrast, Color(0xFF455A64),
            "Lakshmi (Sri/Fortune) लक्ष्मी (श्री/सौभाग्य), Alakshmi (Jyestha/Misfortune)अलक्ष्मी (ज्येष्ठा/दुर्भाग्य), Daridra (Poverty)दरिद्रता (अभाव)"
        )
    )
    // --- LEVEL 6: DETAILED COSMIC FLOW (The Absolute Cycle) ---
    val cosmicFlow = listOf(
        // 1. THE SEED
        EternalEntity(
            "1. Origin from OM", "ॐ से उत्पत्ति", CosmicLevel.FLOW,
            "Everything begins with the primordial vibration of OM (Pranava). From this absolute sound, the two primary pillars of existence emerge: Sada Shiva, representing the Pure, formless Consciousness, and Maha-Vishnu, the source of all material energy. They are the eternal parents of the Multiverse, representing the seed and the soil from which all life grows.",
            "सृष्टि का प्रारंभ ॐ (प्रणव नाद) के उस आदि स्पंदन से होता है जो शून्य में गूंजता है। इसी परम ध्वनि से अस्तित्व के दो स्तंभ प्रकट होते हैं: 'सदाशिव' (विशुद्ध निराकार चेतना) और 'महाविष्णु' (समस्त भौतिक ऊर्जा के मूल स्रोत)। ये ही 'अनंत कोटि ब्रह्मांड' के आदि माता-पिता हैं, जो चेतना और पदार्थ के उस मिलन का प्रतीक हैं जिससे जीवन का बीज प्रस्फुटित होता है।",
            Icons.Default.BlurOn, Color(0xFF455A64)
        ),
        // 2. THE DIVISION
        EternalEntity(
            "2. Sada Shiva's Division", "सदाशिव का विभाजन", CosmicLevel.FLOW,
            "To initiate the drama of creation within each universe, Sada Shiva completely separates His 'Stree Tatva' (Female Element) to manifest as Maa Adi Shakti (Prakriti). By doing so, He enters the universe as Mahadev—the Pure Purusha and the silent witness who remains detached from material transformation while providing the light of consciousness.",
            "प्रत्येक ब्रह्मांड में सृष्टि के महानाटक को गति देने के लिए, सदाशिव अपने भीतर के 'स्त्री तत्व' को स्वयं से पूर्णतः पृथक कर 'माँ आदि शक्ति' (प्रकृति) के रूप में प्रकट करते हैं। इस विभाजन के पश्चात, वे ब्रह्मांड में 'महादेव' के रूप में प्रवेश करते हैं—जो 'विशुद्ध पुरुष' और उस साक्षी चेतना के प्रतीक हैं जो पदार्थ के विकारों से मुक्त रहकर भी सबको जीवन दान देती है।",
            Icons.Default.CallSplit, Color(0xFF4A148C)
        ),
        // 3. THE EXPANSION
        EternalEntity(
            "3. Maha-Vishnu's Expansion", "महाविष्णु का विस्तार", CosmicLevel.FLOW,
            "Maha-Vishnu expands Himself to manage the vastness of the Multiverse. As Karanodakshayi Vishnu, He lies in the Causal Ocean (Karana Sagar) as the source of infinite universes. To maintain the internal logic of each specific universe, He further expands as Garbhodakshayi Vishnu, entering the cosmic bubble to sustain it from within.",
            "अनंत मल्टीवर्स के प्रबंधन के लिए महाविष्णु स्वयं को विस्तारित करते हैं। 'कारणोदकशायी विष्णु' के रूप में वे कारण सागर (Karana Ocean) में शयन करते हैं और अनंत ब्रह्मांडों के बीज बोते हैं। प्रत्येक ब्रह्मांड की आंतरिक व्यवस्था को बनाए रखने के लिए वे पुनः 'गर्भोदकशायी विष्णु' के रूप में विस्तारित होते हैं और उस ब्रह्मांडीय बुलबुले के भीतर प्रवेश कर उसे आधार प्रदान करते हैं।",
            Icons.Default.Waves, Color(0xFF1A237E)
        ),
        // 4. THE DIFFERENCE
        EternalEntity(
            "4. Vishnu & Lakshmi (The Difference)", "विष्णु और लक्ष्मी (अंतर)", CosmicLevel.FLOW,
            "A profound mystery lies in the difference between Shiva and Vishnu. Unlike Shiva, Vishnu does NOT separate His internal 'Stree Tatva'. While Maa Lakshmi manifests from Him to act as His consort, Vishnu retains the female potential within His own essence. This unique quality allows Him to take the Mohini Avatar to protect Dharma, proving He is the master of all forms.",
            "शिव और विष्णु के बीच एक गहरा रहस्य उनके 'स्त्री तत्व' के प्रबंधन में है। शिव के विपरीत, विष्णु जी अपने आंतरिक स्त्री तत्व को स्वयं से अलग नहीं करते। यद्यपि माँ लक्ष्मी उनके हृदय से प्रकट होकर उनकी शक्ति बनती हैं, किंतु विष्णु उस तत्व को अपने मूल स्वरूप में सुरक्षित रखते हैं। यही कारण है कि वे 'मोहिनी' जैसा परम सुंदरी रूप धारण कर धर्म की रक्षा कर सकते हैं, जो यह सिद्ध करता है कि वे सभी मायावी और वास्तविक रूपों के स्वामी हैं।",
            Icons.Default.CompareArrows, Color(0xFF0D47A1)
        ),
        // 5. THE ENGINEERING
        EternalEntity(
            "5. Brahma & Saraswati", "ब्रह्मा और सरस्वती", CosmicLevel.FLOW,
            "From the golden lotus emerging from the navel of Garbhodakshayi Vishnu, Brahma appears as the cosmic engineer. To aid Him in the complex task of designing planetary systems and life forms, Maa Saraswati manifests as the supreme knowledge (Vidya) and the power of speech (Vak). Together, they provide the blueprint and the wisdom required for the material world.",
            "गर्भोदकशायी विष्णु की नाभि से निकले दिव्य स्वर्ण कमल पर ब्रह्मा जी का प्राकट्य होता है, जो ब्रह्मांड के 'चीफ इंजीनियर' हैं। इस जटिल रचना—ग्रहों, नक्षत्रों और जीवों—को मूर्त रूप देने के लिए माँ सरस्वती 'ज्ञान' (विद्या) और 'वाणी' (वाक) के रूप में प्रकट होती हैं। इनके संगम से ही सृष्टि के उस ब्लूप्रिंट का निर्माण होता है जो शून्य को पदार्थ में बदल देता है।",
            Icons.Default.MenuBook, Color(0xFFF9A825)
        ),
        // 6. THE BREATH BEGINS
        EternalEntity(
            "6. Exhalation: Birth of Bubbles", "महाविष्णु का निश्वास (सृष्टि का आरंभ)", CosmicLevel.FLOW,
            "The entire Multiverse is governed by the breath of Maha-Vishnu. As He EXHALES, infinite bubbles emerge from the pores of His skin. Each of these bubbles is an independent universe. This process creates the 'Anant Koti Brahmanda'—a web of trillions of universes, each containing its own stars, planets, and life forms.",
            "संपूर्ण मल्टीवर्स महाविष्णु के श्वास-प्रश्वास से नियंत्रित होता है। जब वे महाविष्णु 'श्वास छोड़ते' (Exhale) हैं, तो उनके दिव्य शरीर के रोम-छिद्रों से बुलबुलों की भांति अनंत ब्रह्मांड निकलते हैं। प्रत्येक बुलबुला अपने आप में एक स्वतंत्र संसार है। यही वह क्षण है जब 'अनंत कोटि ब्रह्मांड' अस्तित्व में आते हैं, जिनमें हमारे जैसे अनगिनत सूर्य, पृथ्वी और आकाशगंगाएं तैरती हैं।",
            Icons.Default.Air, Color(0xFF1A237E)
        ),
        // 7. COMPLEXITY OF SIZE
        EternalEntity(
            "7. The Multi-Headed Brahmas", "ब्रह्मा के मुखों का रहस्य", CosmicLevel.FLOW,
            "The complexity of a universe dictates the form of its creator. In every bubble, a Brahma is born, but their forms vary. Our universe is relatively small, so our Brahma has 4 heads. However, in larger, more complex universes, Brahmas may possess 100, 1,000, or even a million heads to manage the vast calculations and dimensions of their specific creation.",
            "ब्रह्मांड की जटिलता ही उसके रचयिता का स्वरूप तय करती है। हर ब्रह्मांड रूपी बुलबुले में एक ब्रह्मा का जन्म होता है, पर उनके मुखों की संख्या भिन्न होती है। हमारा ब्रह्मांड तुलनात्मक रूप से छोटा है, इसलिए हमारे ब्रह्मा के ४ मुख हैं। किंतु जो ब्रह्मांड हमसे करोड़ों गुना विशाल हैं, वहां के ब्रह्मा के १००, १००० या १० लाख मुख होते हैं, जो वहां की अनंत गणनाओं और आयामों को नियंत्रित करते हैं।",
            Icons.Default.Face, Color(0xFFF9A825)
        ),
        // 8. INTERNAL SUSTENANCE
        EternalEntity(
            "8. Sustaining the Bubble", "ब्रह्मांड के भीतर प्रवेश (पालन)", CosmicLevel.FLOW,
            "To prevent the universe from collapsing, Vishnu enters each bubble as Garbhodakshayi Vishnu and fills half of it with the Garbha Ocean. Maa Lakshmi remains within His heart as the internal 'Stree Tatva' (Shakti), providing the nourishing energy required to maintain the balance of the elements and protect the growth of souls.",
            "ब्रह्मांड को बिखरने से बचाने के लिए विष्णु जी 'गर्भोदकशायी' रूप में प्रत्येक बुलबुले में प्रवेश करते हैं और उसके आधे भाग को 'गर्भ सागर' से भर देते हैं। माँ लक्ष्मी उनके हृदय में 'आंतरिक शक्ति' (स्त्री तत्व) के रूप में बनी रहती हैं। यही वह ऊर्जा है जो ग्रहों के संतुलन, तत्वों के सामंजस्य और जीवों के पोषण को सुनिश्चित करती है ताकि सृष्टि का चक्र अबाध रूप से चलता रहे।",
            Icons.Default.Waves, Color(0xFF0277BD)
        ),
        // 9. THE ERA OF MAN
        EternalEntity(
            "9. The Rule of Time (14 Manvantaras)", "मन्वन्तर चक्र (१४ मन्वन्तर)", CosmicLevel.FLOW,
            "Within the lifespan of a universe, time is measured in vast cycles called Kalpas and Manvantaras. Each day of Brahma is divided into 14 Manvantaras, each ruled by a specific Manu. Vishnu and Lakshmi sustain this flow of time, appearing in various avatars like Rama or Krishna to restore Dharma whenever the moral fabric of an era begins to decay.",
            "ब्रह्मांड के भीतर समय का माप 'कल्प' और 'मन्वन्तर' के विशाल चक्रों में होता है। ब्रह्मा जी का एक दिन १४ 'मन्वन्तरों' में विभाजित है, जिनमें प्रत्येक का अपना एक 'मनु' (शासक) होता है। विष्णु और लक्ष्मी समय के इस प्रवाह को थामे रहते हैं और प्रत्येक युग में राम या कृष्ण जैसे अवतार लेकर धर्म की मर्यादा को पुनः स्थापित करते हैं जब भी संसार अंधकार की ओर झुकने लगता है।",
            Icons.Default.AccessTime, Color(0xFF006064)
        ),
        // 10. THE FINAL MERGER
        EternalEntity(
            "10. Inhalation: The Final Merger", "महाप्रलय (महाविष्णु का श्वास लेना)", CosmicLevel.FLOW,
            "When the cosmic cycle completes and Brahma's life ends, Mahadev performs the Samhara Tandava—the dance of dissolution—to break down the physical structure of the universe. As Maha-Vishnu INHALES, all universes (bubbles) are drawn back into His body. All souls and matter return to a dormant state, merging into the absolute silence of the source until the next breath begins.",
            "जब ब्रह्मांड का चक्र पूर्ण होता है और ब्रह्मा की आयु समाप्त होती है, तब महादेव 'संहार तांडव' करते हैं—वह नृत्य जो सृष्टि के भौतिक ढांचे को खंडित कर देता है। जैसे ही महाविष्णु 'श्वास अंदर लेते' (Inhale) हैं, सारे ब्रह्मांड रूपी बुलबुले पुनः उनके शरीर में समा जाते हैं। समस्त जीव और पदार्थ वापस उस परम शून्य और चेतना में विलीन हो जाते हैं, और अगले निश्वास (Exhalation) तक सुप्त अवस्था में प्रतीक्षा करते हैं।",
            Icons.Default.AllInclusive, Color(0xFF37474F)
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
                    .clickable { isImageExpanded = false }, // Close on background tap
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable._n6nc74aqhrmy0cwavfv0p8rm0),
                    contentDescription = "Cosmic Hierarchy Expanded",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp)
                        .pointerInput(Unit) {
                            // Consumes the tap to prevent closing when tapping the image, without a ripple
                            detectTapGestures(onTap = { /* Do nothing */ })
                        },
                    contentScale = ContentScale.Fit
                )

                // Close button at top right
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
                        painter = painterResource(R.drawable._n6nc74aqhrmy0cwavfv0p8rm0),
                        contentDescription = "Cosmic Hierarchy",
                        modifier = Modifier.fillMaxHeight().wrapContentWidth(),
                        contentScale = ContentScale.FillHeight
                    )
                }
            }
            item { SectionHeader("1. THE ABSOLUTE (SOURCE)", "परब्रह्म", Color(0xFFFF8F00)) }
            items(EternalGodRepo.absolute) { CosmicEntityCard(it) }
            item { CosmicConnector("Manifests As") }
            item { SectionHeader("2. MULTIVERSE LEVEL", "विराट स्तर", Color(0xFF311B92)) }
            items(EternalGodRepo.multiverse) { CosmicEntityCard(it) }
            item { SectionHeader("3. SCRIPTURAL PROOFS", "वेदों में प्रमाण", Color(0xFF37474F)) }
            items(EternalGodRepo.vedicProofs) { SacredTextCard(it) }
            item { CosmicConnector("Expands Into Universe") }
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
                Surface(shape = CircleShape, color = entity.color.copy(alpha = 0.1f), modifier = Modifier.size(44.dp)) { Box(contentAlignment = Alignment.Center) { Icon(entity.icon, null, tint = entity.color) } }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(entity.nameEn, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("(${entity.nameHi})", fontSize = 14.sp, color = entity.color, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(entity.descEn, fontSize = 13.sp, color = Color.DarkGray, lineHeight = 18.sp)
            Spacer(Modifier.height(8.dp)); Text(entity.descHi, fontSize = 12.sp, color = Color(0xFF546E7A), lineHeight = 17.sp)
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
            Spacer(Modifier.height(8.dp)); Text(entity.descEn, fontSize = 13.sp, color = Color.DarkGray)
            Spacer(Modifier.height(6.dp)); Text(entity.descHi, fontSize = 12.sp, color = Color(0xFF455A64))
        }
    }
}

@Composable
fun SacredTextCard(entry: SacredTextEntry) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(entry.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = entry.color)
            if (entry.subtitle.isNotEmpty()) Text(entry.subtitle, fontSize = 12.sp, fontStyle = FontStyle.Italic, color = Color.Gray)
            if (entry.sanskrit != null) Text(entry.sanskrit, fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(top = 8.dp), color = Color.Black)
            if (entry.englishTransliteration != null) Text(entry.englishTransliteration, fontStyle = FontStyle.Italic, fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp), color = Color.DarkGray)
            Spacer(Modifier.height(8.dp)); Text(entry.descriptionEn, fontSize = 13.sp, color = Color(0xFF37474F))
            Spacer(Modifier.height(6.dp)); Text(entry.descriptionHi, fontSize = 12.sp, color = Color(0xFF546E7A))
        }
    }
}