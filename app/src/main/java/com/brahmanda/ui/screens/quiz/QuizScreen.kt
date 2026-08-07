package com.brahmanda.ui.screens.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

// ======================================================
// DATA MODEL
// ======================================================

data class QuizQuestion(
    val number: Int,
    val category: String, // Fixed: Added category field
    val questionEnglish: String,
    val questionHindi: String,
    val answerEnglish: String,
    val answerHindi: String
)


// ======================================================
// REAL DATA (Questions 1 - 50) - DETAILED ANSWERS
// ======================================================
// ======================================================
// REAL DATA (Questions 1 - 50: Creation, God & Universe)
// ======================================================

private val quizQuestions = listOf(
    // --- 1 to 10: Purpose of Creation ---
    QuizQuestion(
        1, "Creation / सृष्टि",
        "Why did God create the universe?",
        "ईश्वर ने ब्रह्मांड की रचना क्यों की?",
        "Creation is 'Lila' (divine play). Just as a child dances out of joy, God creates the universe out of the fullness of His bliss, not out of necessity.",
        "सृष्टि 'लीला' (दिव्य खेल) है। जैसे एक बच्चा खुशी से नाचता है, वैसे ही ईश्वर अपनी आनंद की पूर्णता से ब्रह्मांड की रचना करते हैं, आवश्यकता से नहीं।"
    ),
    QuizQuestion(
        2, "Creation / सृष्टि",
        "Was creation necessary for God?",
        "क्या ईश्वर के लिए सृष्टि आवश्यक थी?",
        "No. God is 'Purna' (complete) and desires nothing. Creation is a spontaneous expression, like heat from fire or light from the sun.",
        "नहीं। ईश्वर 'पूर्ण' हैं और उन्हें किसी भी वस्तु की इच्छा नहीं है। सृष्टि एक सहज अभिव्यक्ति है, जैसे अग्नि से गर्मी या सूर्य से प्रकाश।"
    ),
    QuizQuestion(
        3, "Creation / सृष्टि",
        "Is creation a divine play (lila)?",
        "क्या सृष्टि एक दिव्य लीला है?",
        "Yes. It is a sport of the Divine where the One becomes many to experience the joy of rediscovery and love.",
        "हाँ। यह परमात्मा का एक खेल है जहाँ 'एक' (ईश्वर) 'अनेक' बन जाता है ताकि प्रेम और पुनः खोज (self-discovery) का आनंद ले सके।"
    ),
    QuizQuestion(
        4, "Time / काल",
        "Did the universe exist before time?",
        "क्या समय से पहले ब्रह्मांड का अस्तित्व था?",
        "Time and the universe arise together. Before creation, there was only the timeless, unmanifest Brahman. There was no 'before' because time did not exist.",
        "समय और ब्रह्मांड एक साथ उत्पन्न होते हैं। सृष्टि से पहले केवल कालातीत, अव्यक्त ब्रह्म था। कोई 'पहले' नहीं था क्योंकि समय का अस्तित्व ही नहीं था।"
    ),
    QuizQuestion(
        5, "Time / काल",
        "Is time created or eternal?",
        "क्या समय रचित है या शाश्वत?",
        "Time (Kala) is a manifestation of God's power (Maya). In the absolute sense (Brahman), there is no time; in the relative world, time is cyclic and eternal.",
        "समय (काल) ईश्वर की शक्ति (माया) की अभिव्यक्ति है। परम अर्थ (ब्रह्म) में समय नहीं है; लेकिन सापेक्ष जगत में समय चक्रीय और शाश्वत है।"
    ),
    QuizQuestion(
        6, "God / ईश्वर",
        "Did God exist before creation?",
        "क्या सृष्टि से पहले ईश्वर का अस्तित्व था?",
        "Yes, as the unmanifest Absolute (Nirguna Brahman). God exists independently of creation, just as a dreamer exists independently of the dream.",
        "हाँ, अव्यक्त ब्रह्म (निर्गुण ब्रह्म) के रूप में। ईश्वर सृष्टि से स्वतंत्र रूप से विद्यमान हैं, ठीक वैसे ही जैसे स्वप्न देखने वाला स्वप्न से स्वतंत्र होता है।"
    ),
    QuizQuestion(
        7, "Cosmology / ब्रह्मांड विज्ञान",
        "Is creation cyclic or linear?",
        "क्या सृष्टि चक्रीय है या रैखिक?",
        "Cyclic. Sanatana Dharma describes time as a wheel (Kalachakra). Creation (Srishti) and Dissolution (Pralaya) repeat endlessly like day and night.",
        "चक्रीय। सनातन धर्म समय को एक चक्र (कालचक्र) के रूप में वर्णित करता है। सृष्टि और प्रलय दिन और रात की तरह अनंत काल तक दोहराए जाते हैं।"
    ),
    QuizQuestion(
        8, "Cosmology / ब्रह्मांड विज्ञान",
        "Does creation have a beginning?",
        "क्या सृष्टि की कोई शुरुआत है?",
        "The current cycle has a beginning, but the process of creation itself is 'Anadi' (beginningless). There was never a first cycle.",
        "वर्तमान चक्र की शुरुआत है, लेकिन सृष्टि की प्रक्रिया स्वयं 'अनादि' (बिना शुरुआत के) है। कभी भी कोई 'पहला' चक्र नहीं था।"
    ),
    QuizQuestion(
        9, "Metaphysics / तत्वमीमांसा",
        "Can something arise from nothing?",
        "क्या शून्य से कुछ उत्पन्न हो सकता है?",
        "No. 'Nasato Vidyate Bhavo' (The unreal cannot come into being). The universe arises from the fullness of Brahman, not from emptiness.",
        "नहीं। 'नासतो विद्यते भावो' (असत्य से सत्य उत्पन्न नहीं हो सकता)। ब्रह्मांड ब्रह्म की पूर्णता से उत्पन्न होता है, शून्यता से नहीं।"
    ),
    QuizQuestion(
        10, "Cosmology / ब्रह्मांड विज्ञान",
        "Is the universe eternal in cycles?",
        "क्या ब्रह्मांड चक्रों में शाश्वत है?",
        "Yes. The material manifestation appears and disappears, but the potential for creation remains eternal within God.",
        "हाँ। भौतिक जगत प्रकट और लुप्त होता रहता है, लेकिन सृष्टि की संभावना ईश्वर के भीतर शाश्वत रहती है।"
    ),

    // --- 11 to 20: Nature of Creation ---
    QuizQuestion(
        11, "Metaphysics / तत्वमीमांसा",
        "Is Brahman the cause of creation?",
        "क्या ब्रह्म सृष्टि का कारण है?",
        "Brahman is the efficient and material cause. Like a spider spinning a web from itself, God creates the universe from His own being.",
        "ब्रह्म निमित्त और उपादान कारण दोनों है। जैसे मकड़ी अपने भीतर से जाल बुनती है, वैसे ही ईश्वर अपने ही भीतर से ब्रह्मांड की रचना करते हैं।"
    ),
    QuizQuestion(
        12, "Creation / सृष्टि",
        "Is creation spontaneous or intentional?",
        "क्या सृष्टि सहज है या जानबूझकर?",
        "It is a spontaneous 'Sankalpa' (Will) of the Divine, often described as a breath—exhaling is creation, inhaling is dissolution.",
        "यह ईश्वर का सहज 'संकल्प' है। इसे अक्सर श्वास के रूप में वर्णित किया जाता है—सांस छोड़ना सृष्टि है, और सांस लेना प्रलय है।"
    ),
    QuizQuestion(
        13, "God / ईश्वर",
        "Does God desire creation?",
        "क्या ईश्वर सृष्टि की इच्छा करते हैं?",
        "Not desire in the human sense of 'lacking'. It is 'Ikshana'—a cosmic seeing or willing to manifest the many from the One.",
        "मानवीय अर्थ में 'कमी' वाली इच्छा नहीं। यह 'ईक्षण' है—एक से अनेक होने का लौकिक संकल्प।"
    ),
    QuizQuestion(
        14, "Creation / सृष्टि",
        "Is creation an overflow of bliss?",
        "क्या सृष्टि आनंद का अतिरेक है?",
        "Yes. The Taittiriya Upanishad says the universe is born from Bliss (Ananda), sustained by Bliss, and merges back into Bliss.",
        "हाँ। तैत्तिरीय उपनिषद कहता है कि ब्रह्मांड आनंद से उत्पन्न होता है, आनंद द्वारा जीवित रहता है, और अंत में आनंद में ही विलीन हो जाता है।"
    ),
    QuizQuestion(
        15, "Purpose / उद्देश्य",
        "Is creation for souls or God?",
        "क्या सृष्टि जीवात्माओं के लिए है या ईश्वर के लिए?",
        "It is for the Jivas (souls) to exhaust their Karma and realize their true nature, and for God to express His Lila.",
        "यह जीवात्माओं के लिए है ताकि वे अपने कर्मों को समाप्त कर अपने वास्तविक स्वरूप को जान सकें, और ईश्वर के लिए अपनी लीला व्यक्त करने हेतु है।"
    ),
    QuizQuestion(
        16, "Souls / जीवात्मा",
        "Were souls created or eternal?",
        "क्या आत्माएँ रची गई थीं या शाश्वत हैं?",
        "Souls (Atman) are eternal. They are parts of God (Mamaivamsho Jivaloke). They are never born and never die.",
        "आत्माएँ (जीवात्मा) शाश्वत हैं। वे ईश्वर का ही अंश हैं (ममैवांशो जीवलोके)। वे न कभी जन्म लेती हैं और न कभी मरती हैं।"
    ),
    QuizQuestion(
        17, "Souls / जीवात्मा",
        "Did souls exist before creation?",
        "क्या सृष्टि से पहले आत्माएँ थीं?",
        "Yes. During Pralaya (dissolution), souls remain in a dormant state merged in Maya, waiting for the next cycle to manifest based on karma.",
        "हाँ। प्रलय के दौरान, आत्माएँ माया में विलीन होकर सुप्त अवस्था में रहती हैं और अगले चक्र में कर्म के आधार पर प्रकट होने की प्रतीक्षा करती हैं।"
    ),
    QuizQuestion(
        18, "Cosmology / ब्रह्मांड विज्ञान",
        "Why does creation repeat endlessly?",
        "सृष्टि अनंत काल तक क्यों दोहराती है?",
        "Because the collective Karma of souls is infinite. As long as there is Karma to be experienced, the stage (Universe) will be set.",
        "क्योंकि आत्माओं के सामूहिक कर्म अनंत हैं। जब तक भोगने के लिए कर्म शेष हैं, तब तक मंच (ब्रह्मांड) तैयार किया जाएगा।"
    ),
    QuizQuestion(
        19, "Maya / माया",
        "Is the universe real or appearance?",
        "क्या ब्रह्मांड वास्तविक है या केवल आभास?",
        "According to Advaita, it is 'Mithya' (dependent reality)—real while you are in it, but unreal from the standpoint of the Absolute.",
        "अद्वैत के अनुसार, यह 'मिथ्या' (सापेक्ष सत्य) है—जब तक आप इसमें हैं, यह वास्तविक है, लेकिन परम सत्य के दृष्टिकोण से यह स्वप्नवत है।"
    ),
    QuizQuestion(
        20, "Maya / माया",
        "Is creation a projection of Maya?",
        "क्या सृष्टि माया का प्रक्षेपण है?",
        "Yes. Maya is the power that projects the illusion of name and form (Nama-Rupa) onto the formless screen of Brahman.",
        "हाँ। माया वह शक्ति है जो निराकार ब्रह्म के पर्दे पर नाम और रूप का भ्रम प्रक्षेपित करती है।"
    ),

    // --- 21 to 30: Multiverse & Structure ---
    QuizQuestion(
        21, "Multiverse / अनंत ब्रह्मांड",
        "Is creation simultaneous everywhere?",
        "क्या सृष्टि सर्वत्र एक साथ होती है?",
        "Not necessarily. Time flows differently in different Lokas (planes). A moment for Brahma is eons for humans.",
        "जरूरी नहीं। विभिन्न लोकों में समय की गति अलग-अलग होती है। ब्रह्मा का एक क्षण मनुष्यों के लिए युगों के बराबर होता है।"
    ),
    QuizQuestion(
        22, "Multiverse / अनंत ब्रह्मांड",
        "Are multiple universes described?",
        "क्या अनेक ब्रह्मांडों का वर्णन है?",
        "Yes. The Puranas speak of 'Ananta Koti Brahmanda' (Infinite crores of universes) floating like dust particles from the pores of Maha-Vishnu.",
        "हाँ। पुराणों में 'अनंत कोटि ब्रह्मांड' का वर्णन है जो महाविष्णु के रोमछिद्रों से धूल के कणों की तरह निकलते हैं।"
    ),
    QuizQuestion(
        23, "Deities / देवता",
        "Does each universe have its own Brahma?",
        "क्या प्रत्येक ब्रह्मांड का अपना ब्रह्मा है?",
        "Yes. Each universe is egg-shaped (Brahmanda) and contains its own creator Brahma, preserver Vishnu, and destroyer Shiva (Guna-Avatars).",
        "हाँ। प्रत्येक ब्रह्मांड अंडे के आकार (ब्रह्मांड) का है और इसमें अपने ब्रह्मा, विष्णु और शिव (गुण-अवतार) विद्यमान हैं।"
    ),
    QuizQuestion(
        24, "Deities / देवता",
        "Are Vishnu and Shiva same in all universes?",
        "क्या सभी ब्रह्मांडों में विष्णु और शिव एक ही हैं?",
        "The Supreme Forms (Maha-Vishnu / Sadashiva) are one and transcendental. The specific deities within a universe are their partial manifestations.",
        "परम रूप (महाविष्णु / सदाशिव) एक और गुणातीत हैं। एक ब्रह्मांड के भीतर के विशिष्ट देवता उनके आंशिक स्वरूप हैं।"
    ),
    QuizQuestion(
        25, "Consciousness / चेतना",
        "Is there one supreme consciousness?",
        "क्या कोई एक सर्वोच्च चेतना है?",
        "Yes. Brahman is the singular substrate of existence. All gods, humans, and universes are waves in this one ocean of consciousness.",
        "हाँ। ब्रह्म अस्तित्व का एकमात्र आधार है। सभी देवता, मनुष्य और ब्रह्मांड चेतना के इस एक महासागर में लहरों के समान हैं।"
    ),
    QuizQuestion(
        26, "Multiverse / अनंत ब्रह्मांड",
        "Are universes infinite in number?",
        "क्या ब्रह्मांडों की संख्या अनंत है?",
        "Yes. They are described as innumerable bubbles rising in the Causal Ocean (Karana Samudra).",
        "हाँ। उन्हें कारण समुद्र (कारणोदक) में उठने वाले असंख्य बुलबुलों के रूप में वर्णित किया गया है।"
    ),
    QuizQuestion(
        27, "Cosmic Law / ब्रह्मांडीय नियम",
        "Do universes differ in laws?",
        "क्या ब्रह्मांडों के नियम अलग-अलग होते हैं?",
        "Likely yes. Since each Brahma designs his universe differently, the specific laws of physics or dharma may vary, though the root principle is Dharma.",
        "संभवतः हाँ। चूँकि प्रत्येक ब्रह्मा अपने ब्रह्मांड की रचना अलग तरह से करते हैं, भौतिकी या धर्म के विशिष्ट नियम भिन्न हो सकते हैं।"
    ),
    QuizQuestion(
        28, "Earth / पृथ्वी",
        "Is our universe special?",
        "क्या हमारा ब्रह्मांड विशेष है?",
        "It is relevant to us because it is our field of action (Karma). However, in the grand scheme, it is just one mustard seed in a sack.",
        "यह हमारे लिए प्रासंगिक है क्योंकि यह हमारी कर्मभूमि है। हालाँकि, विशाल योजना में, यह बोरी में एक सरसों के दाने के समान है।"
    ),
    QuizQuestion(
        29, "Life / जीवन",
        "Are other universes inhabited?",
        "क्या अन्य ब्रह्मांडों में जीवन है?",
        "Yes. The scriptures mention that life exists everywhere in various forms, from higher beings (Devas) to lower beings, across the multiverse.",
        "हाँ। शास्त्रों में उल्लेख है कि उच्च प्राणियों (देवताओं) से लेकर निम्न प्राणियों तक, विभिन्न रूपों में जीवन सर्वत्र विद्यमान है।"
    ),
    QuizQuestion(
        30, "Earth / पृथ्वी",
        "Is Earth unique?",
        "क्या पृथ्वी अद्वितीय है?",
        "Earth is called 'Karma-Bhumi' (Land of Action). In many other worlds (Bhoga-Bhumi), beings only enjoy/suffer results. Here, we create new karma and destiny.",
        "पृथ्वी को 'कर्मभूमि' कहा जाता है। अन्य लोकों (भोग-भूमि) में, प्राणी केवल परिणाम भोगते हैं। यहाँ, हम नया कर्म और भाग्य बनाते हैं।"
    ),

    // --- 31 to 40: Role of Earth & Beings ---
    QuizQuestion(
        31, "Karma / कर्म",
        "Why is Earth called Karma-Bhumi?",
        "पृथ्वी को कर्मभूमि क्यों कहा जाता है?",
        "Because human birth on Earth offers the unique choice (free will) to perform spiritual actions and attain liberation, unlike heavenly or hellish planets.",
        "क्योंकि पृथ्वी पर मानव जन्म आध्यात्मिक कार्य करने और मोक्ष प्राप्त करने का अनूठा विकल्प (स्वतंत्र इच्छा) प्रदान करता है, जो स्वर्ग या नर्क में नहीं मिलता।"
    ),
    QuizQuestion(
        32, "Humanity / मानवता",
        "Are humans unique in creation?",
        "क्या सृष्टि में मनुष्य अद्वितीय हैं?",
        "Humans are unique because they possess the intellect (Buddhi) to question reality and seek God. Even Devas desire human birth for Moksha.",
        "मनुष्य अद्वितीय हैं क्योंकि उनके पास वास्तविकता पर सवाल उठाने और ईश्वर को खोजने की बुद्धि है। देवता भी मोक्ष के लिए मानव जन्म की कामना करते हैं।"
    ),
    QuizQuestion(
        33, "Dharma / धर्म",
        "Do other planets have dharma?",
        "क्या अन्य ग्रहों पर धर्म है?",
        "Yes, Dharma sustains all worlds. However, the specific practice of Dharma varies by the nature of the beings (Yuga Dharma/Loka Dharma).",
        "हाँ, धर्म सभी लोकों को धारण करता है। हालाँकि, प्राणियों की प्रकृति के अनुसार धर्म का विशिष्ट पालन अलग-अलग होता है।"
    ),
    QuizQuestion(
        34, "Devas / देवता",
        "Are Devas bound to creation?",
        "क्या देवता सृष्टि से बंधे हैं?",
        "Yes. Devas are high administrative posts. They are bound by the duty to manage cosmic forces and are subject to time and dissolution.",
        "हाँ। देवता उच्च प्रशासनिक पद हैं। वे लौकिक शक्तियों का प्रबंधन करने के कर्तव्य से बंधे हैं और समय तथा प्रलय के अधीन हैं।"
    ),
    QuizQuestion(
        35, "Immortality / अमरता",
        "Are gods eternal?",
        "क्या देवता अमर हैं?",
        "Relative to humans, yes. But they are not absolutely eternal. At the end of a Kalpa, even Indras and Devas merge back, and new ones are appointed.",
        "मनुष्यों की तुलना में, हाँ। लेकिन वे पूर्णतः शाश्वत नहीं हैं। कल्प के अंत में, इंद्र और देवता भी विलीन हो जाते हैं, और नए नियुक्त किए जाते हैं।"
    ),
    QuizQuestion(
        36, "Immortality / अमरता",
        "Do gods die?",
        "क्या देवताओं की मृत्यु होती है?",
        "They do not 'die' like humans, but their positions end. When their merit (Punya) is exhausted or the cosmic cycle ends, they leave their posts.",
        "वे मनुष्यों की तरह 'मरते' नहीं हैं, लेकिन उनके पद समाप्त होते हैं। जब उनका पुण्य समाप्त हो जाता है या लौकिक चक्र पूरा होता है, वे अपने पद छोड़ देते हैं।"
    ),
    QuizQuestion(
        37, "Karma / कर्म",
        "Are gods subject to karma?",
        "क्या देवता कर्म के अधीन हैं?",
        "Yes, they are subject to the karma of their office. If an Indra commits a sin (like pride), he faces consequences, as seen in many Puranic stories.",
        "हाँ, वे अपने पद के कर्मों के अधीन हैं। यदि कोई इंद्र पाप (जैसे अहंकार) करता है, तो उसे परिणाम भोगने पड़ते हैं, जैसा कि कई पुराण कथाओं में देखा गया है।"
    ),
    QuizQuestion(
        38, "Divine Will / ईश्वरीय इच्छा",
        "Does God intervene in creation?",
        "क्या ईश्वर सृष्टि में हस्तक्षेप करते हैं?",
        "God generally lets the Law of Karma function. However, He intervenes as an Avatar when Dharma declines significantly (Dharma Samsthapana).",
        "ईश्वर आमतौर पर कर्म के नियम को चलने देते हैं। हालाँकि, जब धर्म की अत्यधिक हानि होती है, तो वे अवतार के रूप में हस्तक्षेप करते हैं।"
    ),
    QuizQuestion(
        39, "Evolution / विकास",
        "Is creation perfect or evolving?",
        "क्या सृष्टि पूर्ण है या विकसित हो रही है?",
        "The design is perfect, but the souls within it are evolving from ignorance to wisdom through experience over many lifetimes.",
        "डिजाइन पूर्ण है, लेकिन इसके भीतर की आत्माएं कई जन्मों के अनुभवों के माध्यम से अज्ञानता से ज्ञान की ओर विकसित हो रही हैं।"
    ),
    QuizQuestion(
        40, "Suffering / दुख",
        "Why is suffering present?",
        "दुख क्यों मौजूद है?",
        "Suffering is a reaction to past Karma and a teacher. It breaks our attachment to the temporary world and pushes us to seek the Eternal.",
        "दुख पिछले कर्मों की प्रतिक्रिया और एक शिक्षक है। यह नश्वर संसार से हमारे मोह को तोड़ता है और हमें शाश्वत की खोज के लिए प्रेरित करता है।"
    ),

    // --- 41 to 50: The Problem of Evil & Duality ---
    QuizQuestion(
        41, "Philosophy / दर्शन",
        "Is imperfection intentional?",
        "क्या अपूर्णता जानबूझकर है?",
        "What we see as imperfection is the nature of 'Prakriti' (Matter), which is constantly changing. It provides the friction needed for spiritual growth.",
        "जिसे हम अपूर्णता मानते हैं, वह 'प्रकृति' का स्वभाव है, जो निरंतर बदल रही है। यह आध्यात्मिक विकास के लिए आवश्यक संघर्ष प्रदान करती है।"
    ),
    QuizQuestion(
        42, "Philosophy / दर्शन",
        "Is evil part of creation?",
        "क्या बुराई सृष्टि का हिस्सा है?",
        "Evil is 'Adharma' (ignorance/shadow). It exists as the absence of light (Dharma). It tests the integrity of the soul and upholds free will.",
        "बुराई 'अधर्म' (अज्ञान/छाया) है। यह प्रकाश (धर्म) की अनुपस्थिति के रूप में मौजूद है। यह आत्मा की अखंडता की परीक्षा लेती है और स्वतंत्र इच्छा को बनाए रखती है।"
    ),
    QuizQuestion(
        43, "Ignorance / अविद्या",
        "Is ignorance necessary?",
        "क्या अज्ञान आवश्यक है?",
        "Yes. Without the veil of ignorance (Avidya), the soul would already know it is God, and there would be no 'Game' of creation or self-discovery.",
        "हाँ। अज्ञान (अविद्या) के आवरण के बिना, आत्मा को पहले से ही पता होगा कि वह ईश्वर है, और सृष्टि या आत्म-खोज का कोई 'खेल' नहीं होगा।"
    ),
    QuizQuestion(
        44, "Duality / द्वैत",
        "Is duality required for experience?",
        "क्या अनुभव के लिए द्वैत आवश्यक है?",
        "Yes. To experience 'hot', there must be 'cold'. To experience 'love', there must be a 'lover' and 'beloved'. Duality is the stage for experience.",
        "हाँ। 'गर्मी' का अनुभव करने के लिए 'ठंड' होनी चाहिए। 'प्रेम' का अनुभव करने के लिए 'प्रेमी' और 'प्रेमिका' होनी चाहिए। द्वैत अनुभव का मंच है।"
    ),
    QuizQuestion(
        45, "Non-Duality / अद्वैत",
        "Is non-duality hidden in duality?",
        "क्या द्वैत में अद्वैत छिपा है?",
        "Yes. Just as gold is hidden in all gold ornaments, the one non-dual Consciousness is the hidden reality behind all dualistic forms.",
        "हाँ। जैसे सोने के सभी आभूषणों में सोना छिपा होता है, वैसे ही सभी द्वैतवादी रूपों के पीछे एक अद्वैत चेतना छिपी हुई वास्तविकता है।"
    ),
    QuizQuestion(
        46, "Reality / सत्य",
        "Is creation a veil over truth?",
        "क्या सृष्टि सत्य पर एक पर्दा है?",
        "It acts as both a veil (to the ignorant) and a mirror (to the wise). It hides the Creator but also reflects His glory if seen correctly.",
        "यह एक पर्दा (अज्ञानी के लिए) और दर्पण (ज्ञानी के लिए) दोनों है। यह रचयिता को छिपाता है लेकिन सही दृष्टि से देखने पर उनकी महिमा को भी दर्शाता है।"
    ),
    QuizQuestion(
        47, "Consciousness / चेतना",
        "Can creation exist without observer?",
        "क्या द्रष्टा के बिना सृष्टि का अस्तित्व हो सकता है?",
        "Vedic science says 'Drishti-Srishti' (Perception creates the world). Without Consciousness (the Observer), matter has no independent reality.",
        "वैदिक विज्ञान कहता है 'दृष्टि-सृष्टि'। चेतना (द्रष्टा) के बिना, जड़ पदार्थ की कोई स्वतंत्र वास्तविकता नहीं है।"
    ),
    QuizQuestion(
        48, "Science / विज्ञान",
        "Is consciousness prior to matter?",
        "क्या चेतना पदार्थ से पहले है?",
        "Yes. Consciousness (Chit) is fundamental. Matter is a gross condensation or vibration of consciousness. Brain does not create consciousness; it filters it.",
        "हाँ। चेतना (चित्) मौलिक है। पदार्थ चेतना का स्थूल संघनन या कंपन है। मस्तिष्क चेतना पैदा नहीं करता; यह उसे फिल्टर करता है।"
    ),
    QuizQuestion(
        49, "Science / विज्ञान",
        "Is matter condensed consciousness?",
        "क्या पदार्थ संघनित चेतना है?",
        "Yes. As ice is condensed water/vapor, matter is condensed energy, and energy is the vibration of Consciousness (Shiva-Shakti).",
        "हाँ। जैसे बर्फ संघनित पानी/भाप है, वैसे ही पदार्थ संघनित ऊर्जा है, और ऊर्जा चेतना (शिव-शक्ति) का कंपन है।"
    ),
    QuizQuestion(
        50, "Science / विज्ञान",
        "Is science compatible with creation theory?",
        "क्या विज्ञान सृष्टि सिद्धांत के अनुकूल है?",
        "Modern physics (Quantum Field Theory, Big Bang) aligns closely with Vedic concepts of Spandan (vibration), Cyclic Time, and Energy-Matter equivalence.",
        "आधुनिक भौतिकी (क्वांटम फील्ड थ्योरी, बिग बैंग) वैदिक अवधारणाओं जैसे स्पंदन, चक्रीय समय और ऊर्जा-पदार्थ समानता के साथ निकटता से मेल खाती है।"
    ),
    // --- 51 to 60: Sound, Vibration & Time ---
    QuizQuestion(
        51, "Sound / ध्वनि",
        "Did sound (Om) create the universe?",
        "क्या ध्वनि (ओम) ने ब्रह्मांड की रचना की?",
        "Yes. 'Om' is the Shabda-Brahman (God as Sound). It is the primordial vibration from which all energy, matter, and the worlds manifested.",
        "हाँ। 'ओम' शब्द-ब्रह्म (ध्वनि रूप में ईश्वर) है। यह वह आदिम कंपन है जिससे समस्त ऊर्जा, पदार्थ और लोकों की उत्पत्ति हुई।"
    ),
    QuizQuestion(
        52, "Metaphysics / तत्वमीमांसा",
        "Is vibration fundamental?",
        "क्या कंपन मौलिक है?",
        "Yes. Everything in the universe is 'Spandana' (Vibration). Matter is just slow vibration, and spirit is high vibration. Consciousness is the source of all vibration.",
        "हाँ। ब्रह्मांड में सब कुछ 'स्पंदन' (कंपन) है। पदार्थ केवल धीमा कंपन है, और आत्मा उच्च कंपन है। चेतना सभी कंपनों का स्रोत है।"
    ),
    QuizQuestion(
        53, "Space / आकाश",
        "Is space created or eternal?",
        "क्या आकाश रचित है या शाश्वत?",
        "Physical space (Mahakasha) is created (the first element). However, 'Chidakasha' (Space of Consciousness) is eternal and uncreated.",
        "भौतिक आकाश (महाकाश) रचित है (यह पहला तत्व है)। हालाँकि, 'चिदाकाश' (चेतना का आकाश) शाश्वत और अजन्मा है।"
    ),
    QuizQuestion(
        54, "Metaphysics / तत्वमीमांसा",
        "Is void same as Brahman?",
        "क्या शून्य और ब्रह्म एक ही हैं?",
        "No. A void (Shunya) implies emptiness or nothingness. Brahman is 'Purna' (Fullness) and 'Sat-Chit-Ananda' (Existence-Consciousness-Bliss). It is alive.",
        "नहीं। शून्य का अर्थ है खालीपन या अभाव। ब्रह्म 'पूर्ण' है और 'सच्चिदानंद' (सत-चित-आनंद) है। यह चैतन्य है, खाली नहीं।"
    ),
    QuizQuestion(
        55, "Scripture / शास्त्र",
        "Is creation symbolic or literal?",
        "क्या सृष्टि प्रतीकात्मक है या शाब्दिक?",
        "It is both. The processes described in Puranas are often symbolic of subtle realities, but the existence of the universe as a field of experience is literal.",
        "यह दोनों है। पुराणों में वर्णित प्रक्रियाएं अक्सर सूक्ष्म सत्य का प्रतीक होती हैं, लेकिन अनुभव के क्षेत्र के रूप में ब्रह्मांड का अस्तित्व शाब्दिक है।"
    ),
    QuizQuestion(
        56, "Time / काल",
        "Did creation happen instantly?",
        "क्या सृष्टि तुरंत रची गई?",
        "The Sankalpa (Will) was instant, but manifestation is gradual. It evolves from subtle (energy) to gross (matter) over vast cycles of time.",
        "संकल्प तुरंत था, लेकिन अभिव्यक्ति क्रमिक है। यह विशाल कालचक्रों में सूक्ष्म (ऊर्जा) से स्थूल (पदार्थ) की ओर विकसित होती है।"
    ),
    QuizQuestion(
        57, "Time / काल",
        "Is time relative in creation?",
        "क्या सृष्टि में समय सापेक्ष है?",
        "Yes. Vedic texts explicitly state that time flows differently in different planes (Lokas). What is a year for humans is a day for Devas.",
        "हाँ। वैदिक ग्रंथ स्पष्ट रूप से बताते हैं कि विभिन्न लोकों में समय अलग-अलग गति से चलता है। जो मनुष्यों के लिए एक वर्ष है, वह देवताओं के लिए एक दिन है।"
    ),
    QuizQuestion(
        58, "Cosmology / ब्रह्मांड विज्ञान",
        "Is time different in higher lokas?",
        "क्या उच्च लोकों में समय अलग है?",
        "Yes. In Brahma-Loka, time is incredibly slow relative to Earth. One day of Brahma is 4.32 billion Earth years (Time Dilation).",
        "हाँ। ब्रह्मलोक में, पृथ्वी के सापेक्ष समय अविश्वसनीय रूप से धीमा है। ब्रह्मा का एक दिन 4.32 अरब पृथ्वी वर्षों के बराबर है।"
    ),
    QuizQuestion(
        59, "God / ईश्वर",
        "Does God experience time?",
        "क्या ईश्वर समय का अनुभव करते हैं?",
        "God is 'Kalatita' (Beyond Time). He sees past, present, and future simultaneously as one eternal 'Now'. Time binds the creation, not the Creator.",
        "ईश्वर 'कालातीत' (समय से परे) हैं। वे भूत, भविष्य और वर्तमान को एक शाश्वत 'अब' के रूप में एक साथ देखते हैं। समय सृष्टि को बांधता है, रचयिता को नहीं।"
    ),
    QuizQuestion(
        60, "Cosmology / ब्रह्मांड विज्ञान",
        "Is creation ongoing now?",
        "क्या सृष्टि अब भी चल रही है?",
        "Yes. Creation, Preservation, and Destruction are simultaneous processes happening in every cell and every star at every moment.",
        "हाँ। सृष्टि, स्थिति और प्रलय समकालिक प्रक्रियाएं हैं जो हर क्षण, हर कोशिका और हर तारे में घटित हो रही हैं।"
    ),

    // --- 61 to 70: Dissolution (Pralaya) ---
    QuizQuestion(
        61, "Pralaya / प्रलय",
        "Is dissolution opposite of creation?",
        "क्या प्रलय सृष्टि का विपरीत है?",
        "It is the withdrawal of creation. Just as a spider withdraws its web, God withdraws the universe back into potentiality.",
        "यह सृष्टि की वापसी है। जैसे मकड़ी अपने जाल को वापस खींच लेती है, वैसे ही ईश्वर ब्रह्मांड को वापस संभावना (अव्यक्त) में समेट लेते हैं।"
    ),
    QuizQuestion(
        62, "Pralaya / प्रलय",
        "Does creation rest during pralaya?",
        "क्या प्रलय के दौरान सृष्टि विश्राम करती है?",
        "Yes. It is a cosmic sleep. All activity ceases, and the universe enters a dormant state of equilibrium to rejuvenate for the next cycle.",
        "हाँ। यह एक लौकिक नींद है। सभी गतिविधियां रुक जाती हैं, और ब्रह्मांड अगले चक्र के लिए पुनर्जीवित होने हेतु संतुलन की सुप्त अवस्था में चला जाता है।"
    ),
    QuizQuestion(
        63, "Pralaya / प्रलय",
        "Is pralaya total or partial?",
        "क्या प्रलय पूर्ण होता है या आंशिक?",
        "There are four types. Naimittika (partial, end of Brahma's day), Prakrita (total, end of Brahma's life), Atyantika (Liberation), and Nitya (constant sleep/death).",
        "इसके चार प्रकार हैं: नैमित्तिक (आंशिक, ब्रह्मा के दिन का अंत), प्राकृत (पूर्ण, ब्रह्मा के जीवन का अंत), आत्यन्तिक (मोक्ष), और नित्य (निरंतर नींद/मृत्यु)।"
    ),
    QuizQuestion(
        64, "Souls / जीवात्मा",
        "Do souls rest during pralaya?",
        "क्या प्रलय के दौरान आत्माएं विश्राम करती हैं?",
        "Yes. Unliberated souls merge into 'Prakriti' (Nature) in a suspended state, retaining their causal bodies (seeds of karma).",
        "हाँ। मुक्त न हुई आत्माएं अपने कारण शरीर (कर्म के बीज) को बनाए रखते हुए 'प्रकृति' में एक निलंबित अवस्था में विलीन हो जाती हैं।"
    ),
    QuizQuestion(
        65, "Karma / कर्म",
        "Is memory preserved across creation cycles?",
        "क्या सृष्टि चक्रों के पार स्मृति सुरक्षित रहती है?",
        "Yes. The collective Samskaras (memories/impressions) are stored in the Causal Ocean and re-manifest when the new universe is created.",
        "हाँ। सामूहिक संस्कार (स्मृतियां) कारण समुद्र में संग्रहीत रहते हैं और नया ब्रह्मांड बनने पर पुनः प्रकट होते हैं।"
    ),
    QuizQuestion(
        66, "Soul / जीवात्मा",
        "Is individuality preserved?",
        "क्या व्यक्तित्व सुरक्षित रहता है?",
        "Yes, until Moksha is attained. Even after cosmic dissolution, the 'I-sense' (Ahamkara) remains dormant to sprout again.",
        "हाँ, जब तक मोक्ष प्राप्त नहीं होता। लौकिक प्रलय के बाद भी, 'अहंकार' (मैं-भाव) सुप्त रहता है ताकि वह पुनः अंकुरित हो सके।"
    ),
    QuizQuestion(
        67, "Purpose / उद्देश्य",
        "Does creation aim at liberation?",
        "क्या सृष्टि का लक्ष्य मोक्ष है?",
        "Yes. The entire drama of the universe is designed to act as a school where souls learn, mature, and finally seek freedom from the play.",
        "हाँ। ब्रह्मांड का पूरा नाटक एक विद्यालय के रूप में बनाया गया है जहाँ आत्माएं सीखती हैं, परिपक्व होती हैं और अंततः खेल से मुक्ति चाहती हैं।"
    ),
    QuizQuestion(
        68, "Nature / प्रकृति",
        "Is creation compassionate?",
        "क्या सृष्टि करणामयी है?",
        "Yes. Even suffering is compassion, as it corrects the path of the soul. The universe constantly guides beings toward their true Self.",
        "हाँ। दुख भी करुणा है, क्योंकि यह आत्मा के मार्ग को सुधारता है। ब्रह्मांड निरंतर प्राणियों को उनके वास्तविक स्वरूप की ओर मार्गदर्शन करता है।"
    ),
    QuizQuestion(
        69, "Nature / प्रकृति",
        "Is creation neutral?",
        "क्या सृष्टि तटस्थ है?",
        "The laws of nature (Rta) are neutral and just, like fire which cooks food or burns a hand depending on how it is used. But the intent is benevolent.",
        "प्रकृति के नियम (ऋत) तटस्थ और न्यायपूर्ण हैं, जैसे आग जो खाना पकाती है या हाथ जलाती है, यह इस पर निर्भर करता है कि उसका उपयोग कैसे किया जाता है। लेकिन इसका उद्देश्य कल्याणकारी है।"
    ),
    QuizQuestion(
        70, "Consciousness / चेतना",
        "Is creation meaningless without consciousness?",
        "क्या चेतना के बिना सृष्टि अर्थहीन है?",
        "Absolutely. A movie playing in an empty theater has no meaning. Creation exists only to be experienced by the Conscious Self (Purusha).",
        "बिल्कुल। खाली थिएटर में चल रही फिल्म का कोई अर्थ नहीं है। सृष्टि का अस्तित्व केवल चेतन आत्मा (पुरुष) द्वारा अनुभव किए जाने के लिए है।"
    ),

    // --- 71 to 80: The Nature of Existence ---
    QuizQuestion(
        71, "Inquiry / विचार",
        "Is creation a question itself?",
        "क्या सृष्टि स्वयं एक प्रश्न है?",
        "Yes. The existence of the world acts as a massive koan (puzzle) challenging the soul to ask, 'Who am I?' and 'Where did this come from?'",
        "हाँ। संसार का अस्तित्व एक विशाल पहेली की तरह है जो आत्मा को यह पूछने के लिए चुनौती देता है, 'मैं कौन हूँ?' और 'यह कहाँ से आया?'"
    ),
    QuizQuestion(
        72, "Inquiry / विचार",
        "Is creation answerless?",
        "क्या सृष्टि का कोई उत्तर नहीं है?",
        "Intellectually, yes (it is Anirvachaniya - inexplicable). But experientially, the answer is found when the ego dissolves into the Creator.",
        "बौद्धिक रूप से, हाँ (यह अनिर्वचनीय है)। लेकिन अनुभवजन्य रूप से, उत्तर तब मिलता है जब अहंकार रचयिता में विलीन हो जाता है।"
    ),
    QuizQuestion(
        73, "Metaphysics / तत्वमीमांसा",
        "Is creation self-explaining?",
        "क्या सृष्टि स्वयं-व्याख्यात्मक है?",
        "No. Matter cannot explain itself. It requires a conscious observer to define, measure, and give it meaning.",
        "नहीं। जड़ पदार्थ अपनी व्याख्या नहीं कर सकता। इसे परिभाषित करने, मापने और अर्थ देने के लिए एक चेतन द्रष्टा की आवश्यकता होती है।"
    ),
    QuizQuestion(
        74, "Eternity / अनंतता",
        "Can creation end permanently?",
        "क्या सृष्टि स्थायी रूप से समाप्त हो सकती है?",
        "For the individual, yes (at Moksha). Universally, no. The cycle of manifestation and un-manifestation is eternal.",
        "व्यक्तिगत रूप से, हाँ (मोक्ष पर)। सार्वभौमिक रूप से, नहीं। अभिव्यक्ति और अव्यक्तता का चक्र शाश्वत है।"
    ),
    QuizQuestion(
        75, "Eternity / अनंतता",
        "Is creation beginningless?",
        "क्या सृष्टि अनादि है?",
        "Yes. 'Anadi'. You cannot trace a starting point on a circle. Every creation is a result of the previous cycle's karma.",
        "हाँ। 'अनादि'। आप एक वृत्त पर कोई शुरुआती बिंदु नहीं खोज सकते। प्रत्येक सृष्टि पिछले चक्र के कर्मों का परिणाम है।"
    ),
    QuizQuestion(
        76, "Eternity / अनंतता",
        "Is creation endless?",
        "क्या सृष्टि अनंत है?",
        "Yes. 'Ananta'. As the power of God (Shakti) is infinite, Her expression in the form of universes will never cease.",
        "हाँ। 'अनंत'। चूँकि ईश्वर की शक्ति (शक्ति) अनंत है, ब्रह्मांडों के रूप में उनकी अभिव्यक्ति कभी नहीं रुकेगी।"
    ),
    QuizQuestion(
        77, "Maya / माया",
        "Is creation illusory yet functional?",
        "क्या सृष्टि भ्रमित होते हुए भी कार्यात्मक है?",
        "Yes. Just as dream money works perfectly within a dream to buy dream food, the world works perfectly for the body/mind, though ultimately unreal.",
        "हाँ। जैसे सपने का पैसा सपने का खाना खरीदने के लिए सपने में एकदम सही काम करता है, वैसे ही संसार शरीर/मन के लिए पूरी तरह काम करता है, भले ही अंततः यह असत्य हो।"
    ),
    QuizQuestion(
        78, "Wisdom / ज्ञान",
        "Is creation a teacher?",
        "क्या सृष्टि एक शिक्षक है?",
        "Creation is the Guru in the form of objects and situations. Every pain and pleasure teaches the transient nature of things.",
        "सृष्टि वस्तुओं और परिस्थितियों के रूप में गुरु है। हर सुख और दुख चीजों की नश्वर प्रकृति का पाठ पढ़ाता है।"
    ),
    QuizQuestion(
        79, "Divinity / दिव्यता",
        "Is creation sacred?",
        "क्या सृष्टि पवित्र है?",
        "Yes. Since everything is pervaded by God (Ishavasyam Idam Sarvam), nature, animals, and the elements are worthy of worship.",
        "हाँ। चूँकि सब कुछ ईश्वर से व्याप्त है (ईशावास्यमिदं सर्वं), इसलिए प्रकृति, जानवर और तत्व पूजा के योग्य हैं।"
    ),
    QuizQuestion(
        80, "Reflection / प्रतिबिंब",
        "Is creation a mirror?",
        "क्या सृष्टि एक दर्पण है?",
        "Yes. The world reflects your own inner state. If you are peaceful, the world seems peaceful. If you are hateful, the world seems hostile.",
        "हाँ। संसार आपकी अपनी आंतरिक स्थिति को दर्शाता है। यदि आप शांत हैं, तो दुनिया शांत लगती है। यदि आप घृणा से भरे हैं, तो दुनिया शत्रुतापूर्ण लगती है।"
    ),

    // --- 81 to 90: God's Relationship with Creation ---
    QuizQuestion(
        81, "Expression / अभिव्यक्ति",
        "Is creation divine expression?",
        "क्या सृष्टि ईश्वरीय अभिव्यक्ति है?",
        "Yes. It is 'Svabhava' (Nature). Just as the sun shines not out of duty but because it is its nature, God creates because it is His nature.",
        "हाँ। यह 'स्वभाव' है। जैसे सूर्य कर्तव्य से नहीं चमकता बल्कि इसलिए कि यह उसका स्वभाव है, वैसे ही ईश्वर सृष्टि करता है क्योंकि यह उसका स्वभाव है।"
    ),
    QuizQuestion(
        82, "Freedom / स्वतंत्रता",
        "Is creation optional?",
        "क्या सृष्टि वैकल्पिक है?",
        "For God, yes. He is not compelled by anything outside Himself. He chooses to create freely.",
        "ईश्वर के लिए, हाँ। वे अपने बाहर किसी भी चीज से बाध्य नहीं हैं। वे स्वतंत्र रूप से रचना करना चुनते हैं।"
    ),
    QuizQuestion(
        83, "God / ईश्वर",
        "Could God not create?",
        "क्या ईश्वर सृष्टि नहीं कर सकते थे?",
        "He could remain as pure Consciousness (Shiva without Shakti), but the nature of Consciousness is to be dynamic and creative.",
        "वे शुद्ध चेतना (शक्ति के बिना शिव) के रूप में रह सकते थे, लेकिन चेतना का स्वभाव ही गतिशील और रचनात्मक होना है।"
    ),
    QuizQuestion(
        84, "Unity / एकता",
        "Why did God not remain alone?",
        "ईश्वर अकेले क्यों नहीं रहे?",
        "The Upanishads say: 'Ekaki Na Ramate' (One does not find delight alone). He became many to share the delight of existence.",
        "उपनिषद कहते हैं: 'एकाकी न रमते' (अकेले में आनंद नहीं आता)। अस्तित्व के आनंद को साझा करने के लिए वे एक से अनेक हो गए।"
    ),
    QuizQuestion(
        85, "God / ईश्वर",
        "Is loneliness possible for God?",
        "क्या ईश्वर के लिए अकेलापन संभव है?",
        "No. Loneliness implies 'missing' something else. God is All, so there is nothing else to miss. His 'aloneness' is fullness (Kaivalya).",
        "नहीं। अकेलेपन का अर्थ है किसी और चीज़ की 'कमी'। ईश्वर 'सब कुछ' है, इसलिए याद करने के लिए कुछ और नहीं है। उनका 'एकांत' पूर्णता (कैवल्य) है।"
    ),
    QuizQuestion(
        86, "Love / प्रेम",
        "Is creation an act of love?",
        "क्या सृष्टि प्रेम का एक कृत्य है?",
        "Yes. It gives the souls a chance to exist, experience, and eventually return to the supreme love of the Divine.",
        "हाँ। यह आत्माओं को अस्तित्व में आने, अनुभव करने और अंततः परमात्मा के सर्वोच्च प्रेम में लौटने का अवसर देता है।"
    ),
    QuizQuestion(
        87, "Purpose / उद्देश्य",
        "Is creation an act of curiosity?",
        "क्या सृष्टि जिज्ञासा का कार्य है?",
        "God is omniscient (All-Knowing), so He has no curiosity. However, the souls within creation are driven by curiosity to discover God.",
        "ईश्वर सर्वज्ञ (सब कुछ जानने वाले) हैं, इसलिए उनमें कोई जिज्ञासा नहीं है। हालाँकि, सृष्टि के भीतर की आत्माएं ईश्वर को खोजने की जिज्ञासा से प्रेरित होती हैं।"
    ),
    QuizQuestion(
        88, "Purpose / उद्देश्य",
        "Is creation purposeless?",
        "क्या सृष्टि उद्देश्यहीन है?",
        "From the absolute view, it is a play (Lila) without a 'goal'. From the relative view, the purpose is the evolution of consciousness.",
        "परम दृष्टि से, यह बिना किसी 'लक्ष्य' के एक खेल (लीला) है। सापेक्ष दृष्टि से, इसका उद्देश्य चेतना का विकास है।"
    ),
    QuizQuestion(
        89, "Purpose / उद्देश्य",
        "Is purpose created later?",
        "क्या उद्देश्य बाद में बनता है?",
        "Purpose arises with the ego. The moment 'I' assume I am separate, I create a purpose to return to wholeness.",
        "उद्देश्य अहंकार के साथ उत्पन्न होता है। जिस क्षण 'मैं' मान लेता हूँ कि मैं अलग हूँ, मैं पूर्णता की ओर लौटने का एक उद्देश्य बना लेता हूँ।"
    ),
    QuizQuestion(
        90, "Moksha / मोक्ष",
        "Is creation freedom itself?",
        "क्या सृष्टि ही स्वतंत्रता है?",
        "Creation is the expression of God's freedom (Swatantrya Shakti). He is free to become the rock, the tree, and the human.",
        "सृष्टि ईश्वर की स्वतंत्रता (स्वातंत्र्य शक्ति) की अभिव्यक्ति है। वे चट्टान, वृक्ष और मनुष्य बनने के लिए स्वतंत्र हैं।"
    ),

    // --- 91 to 100: The Trinity & Reality ---
    QuizQuestion(
        91, "Dharma / धर्म",
        "Is creation bound by law?",
        "क्या सृष्टि नियमों से बंधी है?",
        "Yes. Even God follows the laws He sets (Rta/Dharma). The sun cannot rise in the west; gravity cannot repel. Order is divine.",
        "हाँ। ईश्वर भी उन नियमों (ऋत/धर्म) का पालन करते हैं जो उन्होंने बनाए हैं। सूर्य पश्चिम में नहीं उग सकता। व्यवस्था ही दिव्य है।"
    ),
    QuizQuestion(
        92, "Trinity / त्रिमूर्ति",
        "Who maintains creation?",
        "सृष्टि का पालन कौन करता है?",
        "Vishnu (The Preserver). He represents the cohesive force 'Sattva' that holds atoms and galaxies together.",
        "विष्णु (पालनकर्ता)। वे 'सत्व' नामक जोड़ने वाली शक्ति का प्रतिनिधित्व करते हैं जो परमाणुओं और आकाशगंगाओं को एक साथ रखती है।"
    ),
    QuizQuestion(
        93, "Trinity / त्रिमूर्ति",
        "Who dissolves creation?",
        "सृष्टि का लय कौन करता है?",
        "Shiva (The Destroyer/Transformer). He represents 'Tamas' (darkness/inertia) in its aspect of drawing things back into the void.",
        "शिव (संहारक/परिवर्तक)। वे 'तमस' (अंधकार/जड़ता) का प्रतिनिधित्व करते हैं जो चीजों को वापस शून्य में खींच लेता है।"
    ),
    QuizQuestion(
        94, "Trinity / त्रिमूर्ति",
        "Is creation trinity-based?",
        "क्या सृष्टि त्रिमूर्ति पर आधारित है?",
        "Yes. Generator (Brahma), Operator (Vishnu), Destroyer (Shiva) corresponds to G-O-D. These are the three forces of physics: Creation, Equilibrium, Entropy.",
        "हाँ। रचयिता (ब्रह्मा), संचालक (विष्णु), संहारक (शिव)। ये भौतिकी की तीन शक्तियां हैं: सृजन, संतुलन, एन्ट्रापी।"
    ),
    QuizQuestion(
        95, "Trinity / त्रिमूर्ति",
        "Is Brahma essential?",
        "क्या ब्रह्मा आवश्यक हैं?",
        "Without Brahma (Rajas), there would be potential but no kinetic manifestation. No movement, no growth.",
        "ब्रह्मा (रजस) के बिना, संभावना तो होगी लेकिन कोई गतिज अभिव्यक्ति नहीं होगी। न गति, न विकास।"
    ),
    QuizQuestion(
        96, "Trinity / त्रिमूर्ति",
        "Is Vishnu essential?",
        "क्या विष्णु आवश्यक हैं?",
        "Without Vishnu (Sattva), creation would instantly crumble into chaos. He provides the stability for life to exist.",
        "विष्णु (सत्व) के बिना, सृष्टि तुरंत अराजकता में बिखर जाएगी। वे जीवन के अस्तित्व के लिए स्थिरता प्रदान करते हैं।"
    ),
    QuizQuestion(
        97, "Trinity / त्रिमूर्ति",
        "Is Shiva essential?",
        "क्या शिव आवश्यक हैं?",
        "Without Shiva (Tamas), there would be no change, death, or renewal. The universe would be a stagnant, undying cancer.",
        "शिव (तमस) के बिना, कोई परिवर्तन, मृत्यु या नवीनीकरण नहीं होगा। ब्रह्मांड एक स्थिर, कभी न मरने वाला कैंसर बन जाएगा।"
    ),
    QuizQuestion(
        98, "Trinity / त्रिमूर्ति",
        "Are Trideva functional aspects?",
        "क्या त्रिदेव कार्यात्मक पहलू हैं?",
        "Yes. They are not three separate Gods but three faces of the One Brahman, performing different functions required for a cyclic universe.",
        "हाँ। वे तीन अलग-अलग ईश्वर नहीं हैं, बल्कि एक ही ब्रह्म के तीन चेहरे हैं, जो चक्रीय ब्रह्मांड के लिए आवश्यक विभिन्न कार्य करते हैं।"
    ),
    QuizQuestion(
        99, "Vedanta / वेदांत",
        "Is creation ultimately unreal?",
        "क्या सृष्टि अंततः असत्य है?",
        "In the highest state of realization (Turiya), only the Self exists. The names and forms of creation are realized to be just appearances.",
        "आत्म-साक्षात्कार (तुरीय) की सर्वोच्च अवस्था में, केवल 'स्व' का अस्तित्व है। सृष्टि के नाम और रूप केवल आभास मात्र रह जाते हैं।"
    ),
    QuizQuestion(
        100, "Vedanta / वेदांत",
        "Is creation Brahman appearing?",
        "क्या सृष्टि ब्रह्म की प्रतीति है?",
        "Yes. 'Sarvam Khalvidam Brahma'. The world is nothing but Brahman appearing as the world, just as clay appears as a pot.",
        "हाँ। 'सर्वं खल्विदं ब्रह्म'। संसार और कुछ नहीं बल्कि ब्रह्म ही है जो संसार के रूप में प्रकट हो रहा है, ठीक वैसे ही जैसे मिट्टी घड़े के रूप में प्रकट होती है।"
    ),// --- 101 to 110: The Nature of Yugas (Time) ---
    QuizQuestion(
        101, "Time / काल",
        "What is a Yuga?",
        "युग क्या है?",
        "A Yuga is a cosmic age or epoch in Hindu cosmology. It represents a specific era with a distinct moral and physical quality.",
        "युग हिंदू ब्रह्मांड विज्ञान में एक लौकिक काल या दौर है। यह एक विशिष्ट युग का प्रतिनिधित्व करता है जिसकी अपनी नैतिक और भौतिक गुणवत्ता होती है।"
    ),
    QuizQuestion(
        102, "Time / काल",
        "Why are there four Yugas?",
        "चार युग क्यों होते हैं?",
        "They represent the four pillars of Dharma (Truth, Austerity, Cleanliness, Compassion). As time progresses, these pillars decline one by one.",
        "वे धर्म के चार स्तंभों (सत्य, तप, पवित्रता, दया) का प्रतिनिधित्व करते हैं। जैसे-जैसे समय बीतता है, ये स्तंभ एक-एक करके गिरते जाते हैं।"
    ),
    QuizQuestion(
        103, "Dharma / धर्म",
        "Why does Dharma decline each Yuga?",
        "प्रत्येक युग में धर्म का पतन क्यों होता है?",
        "It is the nature of Time (Kala) to cause entropy. Just as a fresh object decays over time, the moral purity of the universe decays as the cycle progresses.",
        "यह समय (काल) का स्वभाव है कि वह विकार उत्पन्न करता है। जैसे कोई ताजी वस्तु समय के साथ सड़ जाती है, वैसे ही चक्र बढ़ने पर ब्रह्मांड की नैतिक पवित्रता क्षीण होती जाती है।"
    ),
    QuizQuestion(
        104, "Cosmic Law / ब्रह्मांडीय नियम",
        "Is decline inevitable?",
        "क्या पतन अपरिहार्य है?",
        "Yes, within the material world, change and decline are inevitable laws. However, spiritual ascent is always possible for the individual.",
        "हाँ, भौतिक जगत में परिवर्तन और पतन अपरिहार्य नियम हैं। हालाँकि, व्यक्ति के लिए आध्यात्मिक उत्थान सदैव संभव है।"
    ),
    QuizQuestion(
        105, "Kali Yuga / कलियुग",
        "Can Dharma rise in Kali Yuga?",
        "क्या कलियुग में धर्म का उदय हो सकता है?",
        "Universally, no (it will decline). But individually, yes. Through 'Nama Sankirtana' (chanting), one can attain the highest Dharma even in this age.",
        "सार्वभौमिक रूप से, नहीं (यह घटेगा)। लेकिन व्यक्तिगत रूप से, हाँ। 'नाम संकीर्तन' के माध्यम से, कोई भी इस युग में भी सर्वोच्च धर्म प्राप्त कर सकता है।"
    ),
    QuizQuestion(
        106, "Kali Yuga / कलियुग",
        "Is Kali Yuga only negative?",
        "क्या कलियुग केवल नकारात्मक है?",
        "No. The Srimad Bhagavatam says Kali has one great quality: Liberation is attained very easily simply by chanting God's name, which required penance in other ages.",
        "नहीं। श्रीमद्भागवतम् कहती है कि कलि में एक महान गुण है: केवल भगवान का नाम जपने से मोक्ष बहुत आसानी से मिल जाता है, जिसके लिए अन्य युगों में तपस्या की आवश्यकता होती थी।"
    ),
    QuizQuestion(
        107, "Spirituality / आध्यात्मिकता",
        "Are spiritual opportunities highest in Kali?",
        "क्या कलि में आध्यात्मिक अवसर सबसे अधिक हैं?",
        "Yes. Because suffering is visible, the urgency to seek God is greater. A small effort yields huge results in Kali Yuga.",
        "हाँ। चूँकि दुख प्रत्यक्ष है, इसलिए ईश्वर को खोजने की तत्परता अधिक होती है। कलियुग में थोड़ा सा प्रयास भी बड़ा परिणाम देता है।"
    ),
    QuizQuestion(
        108, "Satya Yuga / सतयुग",
        "What defines Satya Yuga?",
        "सतयुग की परिभाषा क्या है?",
        "It is the Golden Age of Truth. Dharma stands on all four legs. There is no duality, no hypocrisy, and meditation is the primary practice.",
        "यह सत्य का स्वर्ण युग है। धर्म अपने चारों चरणों पर खड़ा होता है। कोई द्वैत या पाखंड नहीं होता, और ध्यान ही मुख्य साधना है।"
    ),
    QuizQuestion(
        109, "Satya Yuga / सतयुग",
        "Why is Satya Yuga ideal?",
        "सतयुग आदर्श क्यों है?",
        "Because the veil of ignorance is thin. Humans naturally identify with the Spirit rather than the body, leading to peace and longevity.",
        "क्योंकि अज्ञान का पर्दा पतला होता है। मनुष्य स्वाभाविक रूप से शरीर के बजाय आत्मा के साथ पहचान करते हैं, जिससे शांति और दीर्घायु प्राप्त होती है।"
    ),
    QuizQuestion(
        110, "Psychology / मनोविज्ञान",
        "Why does ego increase with time?",
        "समय के साथ अहंकार क्यों बढ़ता है?",
        "As the cycle moves away from the source (Satya), awareness becomes more focused on matter (body/mind), creating a stronger sense of separate ego.",
        "जैसे-जैसे चक्र स्रोत (सत्य) से दूर जाता है, जागरूकता पदार्थ (शरीर/मन) पर अधिक केंद्रित हो जाती है, जिससे पृथक अहंकार की भावना प्रबल हो जाती है।"
    ),

    // --- 111 to 120: Time & Cosmic Cycles ---
    QuizQuestion(
        111, "Time / काल",
        "Is Time moral?",
        "क्या समय नैतिक है?",
        "Time itself is neutral. It is the carrier of Karma. It ripens the seeds of actions, making them appear as 'good' or 'bad' circumstances.",
        "समय स्वयं तटस्थ है। यह कर्म का वाहक है। यह कार्यों के बीजों को पकाता है, जिससे वे 'अच्छी' या 'बुरी' परिस्थितियों के रूप में प्रकट होते हैं।"
    ),
    QuizQuestion(
        112, "Time / काल",
        "Is Time a force?",
        "क्या समय एक शक्ति है?",
        "Yes. Lord Krishna says in the Gita: 'Kalo'smi' (I am Time). It is the unstoppable force of God that moves the universe forward.",
        "हाँ। भगवान कृष्ण गीता में कहते हैं: 'कालोस्मि' (मैं समय हूँ)। यह ईश्वर की वह शक्ति है जो ब्रह्मांड को आगे बढ़ाती है और जिसे रोका नहीं जा सकता।"
    ),
    QuizQuestion(
        113, "God / ईश्वर",
        "Does Time bind God?",
        "क्या समय ईश्वर को बांधता है?",
        "No. God is the master of Time (Mahakala). He exists outside of it, while creation exists within it.",
        "नहीं। ईश्वर समय के स्वामी (महाकाल) हैं। वे इससे बाहर अस्तित्व में हैं, जबकि सृष्टि इसके भीतर है।"
    ),
    QuizQuestion(
        114, "Soul / जीवात्मा",
        "Does Time bind souls?",
        "क्या समय आत्माओं को बांधता है?",
        "It binds the body and mind (which change), but the Atman itself is timeless. We feel bound because we identify with the changing body.",
        "यह शरीर और मन (जो बदलते हैं) को बांधता है, लेकिन आत्मा स्वयं कालातीत है। हम बंधा हुआ महसूस करते हैं क्योंकि हम बदलते शरीर के साथ पहचान करते हैं।"
    ),
    QuizQuestion(
        115, "Cosmology / ब्रह्मांड विज्ञान",
        "Is time experienced differently by Devas?",
        "क्या देवता समय का अनुभव अलग तरह से करते हैं?",
        "Yes. Due to cosmic relativity, 1 year on Earth is equal to 1 day for the Devas (Svarga Loka).",
        "हाँ। लौकिक सापेक्षता के कारण, पृथ्वी पर 1 वर्ष देवताओं (स्वर्ग लोक) के लिए 1 दिन के बराबर होता है।"
    ),
    QuizQuestion(
        116, "Time / काल",
        "What is a Mahayuga?",
        "महायुग क्या है?",
        "A Mahayuga is one cycle of 4 Yugas (Satya, Treta, Dwapara, Kali). It lasts for 4.32 million human years.",
        "एक महायुग 4 युगों (सत्य, त्रेता, द्वापर, कलि) का एक चक्र है। यह 43.2 लाख मानव वर्षों तक रहता है।"
    ),
    QuizQuestion(
        117, "Time / काल",
        "Why is Mahayuga length fixed?",
        "महायुग की लंबाई निश्चित क्यों है?",
        "It follows the rhythmic breathing of the Cosmos. Just as a heartbeat has a fixed rhythm, cosmic cycles follow mathematical precision.",
        "यह ब्रह्मांड की लयबद्ध श्वास का अनुसरण करता है। जैसे दिल की धड़कन की एक निश्चित लय होती है, वैसे ही लौकिक चक्र गणितीय सटीकता का पालन करते हैं।"
    ),
    QuizQuestion(
        118, "Manvantara / मन्वंतर",
        "What is a Manvantara?",
        "मन्वंतर क्या है?",
        "It is the reign of one Manu (progenitor of mankind). One Manvantara equals 71 Mahayugas.",
        "यह एक मनु (मानव जाति के जनक) का शासनकाल है। एक मन्वंतर 71 महायुगों के बराबर होता है।"
    ),
    QuizQuestion(
        119, "Manvantara / मन्वंतर",
        "Why are there 14 Manvantaras?",
        "14 मन्वंतर क्यों होते हैं?",
        "They fit into one day (Kalpa) of Brahma. 14 Manus rule in succession to manage humanity over the vast span of a cosmic day.",
        "वे ब्रह्मा के एक दिन (कल्प) में समाते हैं। एक लौकिक दिन की विशाल अवधि में मानवता का प्रबंधन करने के लिए 14 मनु क्रमशः शासन करते हैं।"
    ),
    QuizQuestion(
        120, "Deities / देवता",
        "Why does each Manvantara have a Manu?",
        "प्रत्येक मन्वंतर में एक मनु क्यों होता है?",
        "Manu is an administrative post (like a King or President) responsible for maintaining the population and Dharma for that specific era.",
        "मनु एक प्रशासनिक पद है (जैसे राजा या राष्ट्रपति) जो उस विशिष्ट युग के लिए जनसंख्या और धर्म को बनाए रखने के लिए जिम्मेदार है।"
    ),

    // --- 121 to 130: Manus and Avatars ---
    QuizQuestion(
        121, "Hierarchy / पद",
        "Is Manu a soul or a role?",
        "क्या मनु एक आत्मा है या एक भूमिका?",
        "It is a role (Adhikara). A highly qualified soul (Jiva) is appointed to the post of Manu by Brahma.",
        "यह एक भूमिका (अधिकार) है। ब्रह्मा द्वारा एक अत्यंत योग्य आत्मा (जीव) को मनु के पद पर नियुक्त किया जाता है।"
    ),
    QuizQuestion(
        122, "Rebirth / पुनर्जन्म",
        "Can the same soul be Manu twice?",
        "क्या एक ही आत्मा दो बार मनु बन सकती है?",
        "Yes, if the soul has the required merit (Punya) and capacity, it can be appointed again, though usually new souls are promoted.",
        "हाँ, यदि आत्मा के पास आवश्यक पुण्य और क्षमता है, तो उसे दोबारा नियुक्त किया जा सकता है, हालाँकि आमतौर पर नई आत्माओं को पदोन्नत किया जाता है।"
    ),
    QuizQuestion(
        123, "Hierarchy / पद",
        "Who appoints Manu?",
        "मनु को कौन नियुक्त करता है?",
        "The Supreme Lord (Vishnu) or Brahma appoints Manu, Indra, and the Saptarishis for each Manvantara.",
        "परम भगवान (विष्णु) या ब्रह्मा प्रत्येक मन्वंतर के लिए मनु, इंद्र और सप्तऋषियों की नियुक्ति करते हैं।"
    ),
    QuizQuestion(
        124, "Free Will / स्वतंत्र इच्छा",
        "Does Manu have free will?",
        "क्या मनु के पास स्वतंत्र इच्छा है?",
        "Yes, but their will is perfectly aligned with the Divine Will. They execute Dharma voluntarily, not out of force.",
        "हाँ, लेकिन उनकी इच्छा ईश्वरीय इच्छा के साथ पूरी तरह से संरेखित होती है। वे जबरदस्ती नहीं, बल्कि स्वेच्छा से धर्म का पालन करते हैं।"
    ),
    QuizQuestion(
        125, "Dharma / धर्म",
        "Are laws different per Manvantara?",
        "क्या प्रत्येक मन्वंतर में कानून अलग होते हैं?",
        "The eternal truth (Sruti) remains same, but social laws (Smriti) are updated by the new Manu to suit the time and capacity of beings.",
        "शाश्वत सत्य (श्रुति) समान रहता है, लेकिन सामाजिक कानूनों (स्मृति) को नए मनु द्वारा प्राणियों के समय और क्षमता के अनुरूप अद्यतन किया जाता है।"
    ),
    QuizQuestion(
        126, "Avatars / अवतार",
        "Do Avatars repeat in Manvantaras?",
        "क्या मन्वंतरों में अवतार दोहराए जाते हैं?",
        "Yes. The major Avatars (like Narasimha, Vamana) appear in specific cycles of every Manvantara/Kalpa to restore balance.",
        "हाँ। प्रमुख अवतार (जैसे नरसिंह, वामन) संतुलन बहाल करने के लिए प्रत्येक मन्वंतर/कल्प के विशिष्ट चक्रों में प्रकट होते हैं।"
    ),
    QuizQuestion(
        127, "Avatars / अवतार",
        "Does Kalki appear every Manvantara?",
        "क्या कल्कि हर मन्वंतर में प्रकट होते हैं?",
        "Kalki appears at the end of the Kali Yuga of the current Mahayuga cycles. The specifics can vary, but the principle of cleansing remains.",
        "कल्कि वर्तमान महायुग चक्रों के कलियुग के अंत में प्रकट होते हैं। विवरण भिन्न हो सकते हैं, लेकिन शुद्धि का सिद्धांत वही रहता है।"
    ),
    QuizQuestion(
        128, "Avatars / अवतार",
        "Has Kalki appeared earlier?",
        "क्या कल्कि पहले प्रकट हो चुके हैं?",
        "In previous cycles (Kalpas), yes. Time is cyclic, so 'future' events have happened infinitely many times in the past.",
        "पिछले चक्रों (कल्पों) में, हाँ। समय चक्रीय है, इसलिए 'भविष्य' की घटनाएं अतीत में अनंत बार घटित हो चुकी हैं।"
    ),
    QuizQuestion(
        129, "History / इतिहास",
        "Why Rama only in 7th Manvantara?",
        "राम केवल 7वें मन्वंतर में क्यों?",
        "We are currently in the 7th (Vaivasvata) Manvantara. The Ramayana we know happened in the 24th Treta Yuga of this specific Manvantara.",
        "हम वर्तमान में 7वें (वैवस्वत) मन्वंतर में हैं। हम जिस रामायण को जानते हैं, वह इसी मन्वंतर के 24वें त्रेता युग में घटित हुई थी।"
    ),
    QuizQuestion(
        130, "History / इतिहास",
        "Why Krishna only in 7th?",
        "कृष्ण केवल 7वें में क्यों?",
        "Krishna appeared in the 28th Dwapara Yuga of the current Manvantara. He is the 'Purna Avatara' who appears once in a Day of Brahma (Kalpa).",
        "कृष्ण वर्तमान मन्वंतर के 28वें द्वापर युग में प्रकट हुए। वे 'पूर्ण अवतार' हैं जो ब्रह्मा के एक दिन (कल्प) में एक बार प्रकट होते हैं।"
    ),

    // --- 131 to 140: Nature of Avatars ---
    QuizQuestion(
        131, "Future / भविष्य",
        "Will future Manvantaras have Avatars?",
        "क्या भविष्य के मन्वंतरों में अवतार होंगे?",
        "Yes. As long as creation exists, Vishnu will incarnate to protect Dharma. The list of future Manus and Avatars is already predicted in Puranas.",
        "हाँ। जब तक सृष्टि है, विष्णु धर्म की रक्षा के लिए अवतार लेंगे। भविष्य के मनुओं और अवतारों की सूची पुराणों में पहले ही बताई गई है।"
    ),
    QuizQuestion(
        132, "Avatars / अवतार",
        "Are Avatars identical or unique?",
        "क्या अवतार एक जैसे होते हैं या अद्वितीय?",
        "They are unique in their Lila (play) suited to the time, but identical in their Tattva (essence/power). Rama and Krishna are the same Spirit.",
        "वे समय के अनुकूल अपनी लीला (खेल) में अद्वितीय हैं, लेकिन अपने तत्व (सार/शक्ति) में एक समान हैं। राम और कृष्ण एक ही आत्मा हैं।"
    ),
    QuizQuestion(
        133, "Divinity / दिव्यता",
        "Do past Avatars exist now?",
        "क्या पिछले अवतार अब भी मौजूद हैं?",
        "Yes. In the spiritual realm (Vaikuntha), all forms of God exist eternally. Rama reigns in Saket Loka, Krishna in Goloka eternally.",
        "हाँ। आध्यात्मिक जगत (वैकुंठ) में, ईश्वर के सभी रूप शाश्वत रूप से विद्यमान हैं। राम साकेत लोक में और कृष्ण गोलोक में सदा विराजते हैं।"
    ),
    QuizQuestion(
        134, "Divinity / दिव्यता",
        "Are Avatars eternal?",
        "क्या अवतार शाश्वत हैं?",
        "Yes. Their forms are not material. They appear and disappear from our vision, just as the sun sets but continues to exist.",
        "हाँ। उनके रूप भौतिक नहीं हैं। वे हमारी दृष्टि से प्रकट और ओझल होते हैं, ठीक वैसे ही जैसे सूर्य अस्त होता है लेकिन अस्तित्व में रहता है।"
    ),
    QuizQuestion(
        135, "Free Will / स्वतंत्र इच्छा",
        "Is Avatar descent voluntary?",
        "क्या अवतार का अवतरण स्वैच्छिक है?",
        "Completely. Unlike souls forced by Karma to take birth, God descends by His own 'Atma-Maya' (Self-Will) out of compassion.",
        "पूर्णतः। कर्म द्वारा जन्म लेने के लिए बाध्य आत्माओं के विपरीत, ईश्वर करुणावश अपनी 'आत्म-माया' (स्व-इच्छा) से अवतरित होते हैं।"
    ),
    QuizQuestion(
        136, "Karma / कर्म",
        "Is Avatar bound by Karma?",
        "क्या अवतार कर्म से बंधा है?",
        "No. 'Na mam karmani limpanti' (Actions do not bind Me - Gita). He acts to set an example, but creates no karmic reaction.",
        "नहीं। 'न मां कर्माणि लिम्पन्ति' (कर्म मुझे नहीं बांधते - गीता)। वे उदाहरण स्थापित करने के लिए कार्य करते हैं, लेकिन कोई कार्मिक प्रतिक्रिया नहीं बनाते।"
    ),
    QuizQuestion(
        137, "Knowledge / ज्ञान",
        "Does Avatar forget divinity?",
        "क्या अवतार दिव्यता को भूल जाता है?",
        "Sometimes, through 'Yoga Maya', to fully play the role of a human (like Rama crying for Sita). But their inner awareness remains unbroken.",
        "कभी-कभी, 'योग माया' के माध्यम से, मानव की भूमिका को पूरी तरह से निभाने के लिए (जैसे राम का सीता के लिए रोना)। लेकिन उनकी आंतरिक जागरूकता अखंड रहती है।"
    ),
    QuizQuestion(
        138, "Suffering / दुख",
        "Do Avatars suffer?",
        "क्या अवतार दुख भोगते हैं?",
        "They appear to suffer physically to share human pain and teach endurance, but internally they remain in Bliss (Ananda).",
        "वे मानवीय पीड़ा को साझा करने और सहनशीलता सिखाने के लिए शारीरिक रूप से पीड़ित दिखाई देते हैं, लेकिन आंतरिक रूप से वे आनंद में रहते हैं।"
    ),
    QuizQuestion(
        139, "Kalpa / कल्प",
        "What is a Kalpa?",
        "कल्प क्या है?",
        "A Kalpa is one Day of Brahma, lasting 4.32 billion years. It contains 1,000 Mahayuga cycles.",
        "कल्प ब्रह्मा का एक दिन है, जो 4.32 अरब वर्षों तक रहता है। इसमें 1,000 महायुग चक्र होते हैं।"
    ),
    QuizQuestion(
        140, "Cosmology / ब्रह्मांड विज्ञान",
        "Is Kalpa one day of Brahma?",
        "क्या कल्प ब्रह्मा का एक दिन है?",
        "Yes. At the end of the Kalpa, Brahma sleeps, and the universe enters a temporary dissolution (Naimittika Pralaya) for an equal night.",
        "हाँ। कल्प के अंत में, ब्रह्मा सो जाते हैं, और ब्रह्मांड एक समान अवधि की रात के लिए अस्थायी प्रलय (नैमित्तिक प्रलय) में चला जाता है।"
    ),

    // --- 141 to 150: Pralaya and Brahma ---
    QuizQuestion(
        141, "Dissolution / प्रलय",
        "Is Brahma's night Pralaya?",
        "क्या ब्रह्मा की रात प्रलय है?",
        "Yes. During his night, the 3 planetary systems (Earth, etc.) are flooded with water, and no life activity occurs.",
        "हाँ। उनकी रात के दौरान, 3 ग्रह मंडल (पृथ्वी आदि) जलमग्न हो जाते हैं, और कोई जीवन गतिविधि नहीं होती है।"
    ),
    QuizQuestion(
        142, "Dissolution / प्रलय",
        "What dissolves at night of Brahma?",
        "ब्रह्मा की रात में क्या विलीन होता है?",
        "The gross manifestations dissolve, but the subtle seeds of creation remain. The stars and planets may remain dormant or submerged.",
        "स्थूल अभिव्यक्तियाँ विलीन हो जाती हैं, लेकिन सृष्टि के सूक्ष्म बीज बचे रहते हैं। तारे और ग्रह सुप्त या जलमग्न हो सकते हैं।"
    ),
    QuizQuestion(
        143, "Soul / जीवात्मा",
        "Do souls sleep in Pralaya?",
        "क्या प्रलय में आत्माएं सोती हैं?",
        "Yes. All unliberated souls merge into the body of Maha-Vishnu in a state of suspended animation, like deep sleep.",
        "हाँ। सभी मुक्त न हुई आत्माएं महाविष्णु के शरीर में प्रसुप्त अवस्था में विलीन हो जाती हैं, जैसे गहरी नींद में।"
    ),
    QuizQuestion(
        144, "Memory / स्मृति",
        "Is memory retained after Pralaya?",
        "क्या प्रलय के बाद स्मृति बनी रहती है?",
        "Yes. When the new day begins, souls wake up with their past karmic account intact to continue their journey.",
        "हाँ। जब नया दिन शुरू होता है, तो आत्माएं अपनी यात्रा जारी रखने के लिए अपने पिछले कर्मों के खाते के साथ जागती हैं।"
    ),
    QuizQuestion(
        145, "Time / काल",
        "Is current Kalpa special?",
        "क्या वर्तमान कल्प विशेष है?",
        "It is called 'Shveta-Varaha Kalpa' (Era of the White Boar). It represents the first day of Brahma's 51st year.",
        "इसे 'श्वेत-वाराह कल्प' (श्वेत वाराह का युग) कहा जाता है। यह ब्रह्मा के 51वें वर्ष के पहले दिन का प्रतिनिधित्व करता है।"
    ),
    QuizQuestion(
        146, "Cosmology / ब्रह्मांड विज्ञान",
        "What is Varaha Kalpa?",
        "वाराह कल्प क्या है?",
        "It is the name of the current epoch. It is named after the Varaha Avatar who lifted the Earth at the beginning of this cycle.",
        "यह वर्तमान युग का नाम है। इसका नाम वाराह अवतार के नाम पर रखा गया है जिन्होंने इस चक्र की शुरुआत में पृथ्वी को उठाया था।"
    ),
    QuizQuestion(
        147, "History / इतिहास",
        "Why do names of Kalpa differ?",
        "कल्प के नाम अलग-अलग क्यों होते हैं?",
        "They are named based on the specific major event or Avatar that marks the beginning of that cosmic day.",
        "उनका नामकरण उस विशिष्ट प्रमुख घटना या अवतार के आधार पर किया जाता है जो उस लौकिक दिन की शुरुआत को चिह्नित करता है।"
    ),
    QuizQuestion(
        148, "Dissolution / प्रलय",
        "What happens after 100 Brahma years?",
        "ब्रह्मा के 100 वर्षों बाद क्या होता है?",
        "This is 'Prakrita Pralaya' (Total Dissolution). The entire universe, including Brahma and the elements, dissolves back into the Absolute.",
        "यह 'प्राकृत प्रलय' (पूर्ण विघटन) है। ब्रह्मा और तत्वों सहित संपूर्ण ब्रह्मांड वापस परब्रह्म में विलीन हो जाता है।"
    ),
    QuizQuestion(
        149, "Deities / देवता",
        "Does Brahma die?",
        "क्या ब्रह्मा की मृत्यु होती है?",
        "His physical role ends. He does not 'die' like mortals but merges into the Supreme Brahman or Vaikuntha at the end of his lifespan.",
        "उनकी भौतिक भूमिका समाप्त हो जाती है। वे नश्वर लोगों की तरह 'मरते' नहीं हैं, बल्कि अपने जीवनकाल के अंत में परब्रह्म या वैकुंठ में विलीन हो जाते हैं।"
    ),
    QuizQuestion(
        150, "Moksha / मोक्ष",
        "Is Brahma liberated?",
        "क्या ब्रह्मा मुक्त हैं?",
        "Usually, yes. Brahma is a pure devotee who attains liberation (Moksha) along with the sages at the end of the universal cycle.",
        "आमतौर पर, हाँ। ब्रह्मा एक शुद्ध भक्त हैं जो ब्रह्मांडीय चक्र के अंत में ऋषियों के साथ मोक्ष प्राप्त करते हैं।"
    ),
    // --- 151 to 160: Brahma & Multiverse Dynamics ---
    QuizQuestion(
        151, "Cosmology / ब्रह्मांड विज्ञान",
        "Does a new Brahma arise?",
        "क्या एक नया ब्रह्मा उत्पन्न होता है?",
        "Yes. When the old Brahma attains liberation at the end of his life (100 years), a new qualified soul takes the post for the next creation cycle.",
        "हाँ। जब पुराने ब्रह्मा अपने जीवन (100 वर्ष) के अंत में मोक्ष प्राप्त करते हैं, तो एक नई योग्य आत्मा अगले सृष्टि चक्र के लिए पद ग्रहण करती है।"
    ),
    QuizQuestion(
        152, "Multiverse / अनंत ब्रह्मांड",
        "Is Brahma different in each universe?",
        "क्या प्रत्येक ब्रह्मांड में ब्रह्मा अलग हैं?",
        "Yes. In the Bhagavatam, Krishna shows that there are infinite Brahmas. Some have 4 heads (like ours), others have 100 or 1000, depending on the universe's size.",
        "हाँ। भागवतम् में, कृष्ण दिखाते हैं कि अनंत ब्रह्मा हैं। कुछ के 4 सिर हैं (हमारे जैसे), दूसरों के 100 या 1000 हैं, जो ब्रह्मांड के आकार पर निर्भर करता है।"
    ),
    QuizQuestion(
        153, "Multiverse / अनंत ब्रह्मांड",
        "Do universes synchronize Kalpas?",
        "क्या ब्रह्मांड कल्पों का समन्वय करते हैं?",
        "Generally, yes. The breathing of Maha-Vishnu (which causes universes to manifest and dissolve) is the master clock for all universes.",
        "आमतौर पर, हाँ। महाविष्णु की श्वास (जिसके कारण ब्रह्मांड प्रकट और विलीन होते हैं) सभी ब्रह्मांडों के लिए मुख्य घड़ी है।"
    ),
    QuizQuestion(
        154, "Time / काल",
        "Is time infinite?",
        "क्या समय अनंत है?",
        "Time is infinite in duration (Anadi-Ananta) but cyclic in nature. It has no beginning or end, only endless repetitions of creation and dissolution.",
        "समय अवधि में अनंत (अनादि-अनंत) है लेकिन प्रकृति में चक्रीय है। इसकी कोई शुरुआत या अंत नहीं है, केवल सृष्टि और प्रलय की अनंत पुनरावृत्ति है।"
    ),
    QuizQuestion(
        155, "Time / काल",
        "Is time cyclical or spiral?",
        "क्या समय चक्रीय है या सर्पिल?",
        "It is spiral. While cycles repeat (Satya to Kali), they are never exactly the same. Each cycle offers a new opportunity for evolution.",
        "यह सर्पिल है। यद्यपि चक्र दोहराते हैं (सत्य से कलि), वे कभी भी बिल्कुल समान नहीं होते हैं। प्रत्येक चक्र विकास के लिए एक नया अवसर प्रदान करता है।"
    ),
    QuizQuestion(
        156, "Metaphysics / तत्वमीमांसा",
        "Is time real or mental?",
        "क्या समय वास्तविक है या मानसिक?",
        "Relatively, it is real (Vyavaharika). Ultimately, it is a projection of the mind. In deep sleep or Samadhi, where the mind stops, time disappears.",
        "सापेक्ष रूप से, यह वास्तविक (व्यावहारिक) है। अंततः, यह मन का प्रक्षेपण है। गहरी नींद या समाधि में, जहाँ मन रुक जाता है, समय गायब हो जाता है।"
    ),
    QuizQuestion(
        157, "Metaphysics / तत्वमीमांसा",
        "Is past real?",
        "क्या अतीत वास्तविक है?",
        "The past exists only as memory (Vasana) in the mind. It has no independent reality in the present moment.",
        "अतीत केवल मन में स्मृति (वासना) के रूप में मौजूद है। वर्तमान क्षण में इसकी कोई स्वतंत्र वास्तविकता नहीं है।"
    ),
    QuizQuestion(
        158, "Karma / कर्म",
        "Is future predetermined?",
        "क्या भविष्य पूर्व-निर्धारित है?",
        "The broad events (Macro) based on collective karma are determined, but the individual's reaction and specific path (Micro) are shaped by free will.",
        "सामूहिक कर्म पर आधारित व्यापक घटनाएं (स्थूल) निर्धारित होती हैं, लेकिन व्यक्ति की प्रतिक्रिया और विशिष्ट मार्ग (सूक्ष्म) स्वतंत्र इच्छा द्वारा आकार लेते हैं।"
    ),
    QuizQuestion(
        159, "Reality / सत्य",
        "Is present all that exists?",
        "क्या केवल वर्तमान का अस्तित्व है?",
        "Yes. The 'Eternal Now' is the only reality. Past is a memory, future is an imagination. Life happens only in the Now.",
        "हाँ। 'शाश्वत अब' ही एकमात्र वास्तविकता है। अतीत एक स्मृति है, भविष्य एक कल्पना है। जीवन केवल 'अब' में घटित होता है।"
    ),
    QuizQuestion(
        160, "Consciousness / चेतना",
        "Is time experienced only by mind?",
        "क्या समय का अनुभव केवल मन द्वारा किया जाता है?",
        "Yes. Time requires 'change' to be felt. The Self (Atman) is changeless and therefore timeless. The mind measures change and calls it time.",
        "हाँ। समय को महसूस करने के लिए 'परिवर्तन' की आवश्यकता होती है। आत्मा (आत्मन) परिवर्तनहीन है और इसलिए कालातीत है। मन परिवर्तन को मापता है और उसे समय कहता है।"
    ),

    // --- 161 to 170: Consciousness vs Time ---
    QuizQuestion(
        161, "Consciousness / चेतना",
        "Does awareness experience time?",
        "क्या जागरूकता समय का अनुभव करती है?",
        "Awareness witnesses time but is not touched by it, just as the screen shows a movie running for 2 hours but does not age itself.",
        "जागरूकता समय की साक्षी है लेकिन उससे प्रभावित नहीं होती, ठीक वैसे ही जैसे स्क्रीन 2 घंटे तक चलने वाली फिल्म दिखाती है लेकिन खुद बूढ़ी नहीं होती।"
    ),
    QuizQuestion(
        162, "Moksha / मोक्ष",
        "Is timelessness possible?",
        "क्या कालातीत होना संभव है?",
        "Yes. In the state of Turiya (Enlightenment), one realizes their identity as the Witness, stepping out of the stream of time.",
        "हाँ। तुरीय (आत्मज्ञान) की अवस्था में, व्यक्ति साक्षी के रूप में अपनी पहचान का एहसास करता है, और समय की धारा से बाहर निकल जाता है।"
    ),
    QuizQuestion(
        163, "Moksha / मोक्ष",
        "Is moksha beyond time?",
        "क्या मोक्ष समय से परे है?",
        "Moksha is not endless time (immortality of body) but the realization of the Timeless Self. It is freedom *from* time.",
        "मोक्ष अनंत समय (शरीर की अमरता) नहीं है, बल्कि कालातीत आत्मा का साक्षात्कार है। यह समय *से* मुक्ति है।"
    ),
    QuizQuestion(
        164, "Moksha / मोक्ष",
        "Is liberation timeless?",
        "क्या मुक्ति कालातीत है?",
        "Yes. It is not an event that happens 'in' time; it is the discovery of what has always been true, irrespective of time.",
        "हाँ। यह कोई ऐसी घटना नहीं है जो समय 'में' घटित होती है; यह उस सत्य की खोज है जो समय की परवाह किए बिना हमेशा सत्य था।"
    ),
    QuizQuestion(
        165, "Rebirth / पुनर्जन्म",
        "Is rebirth time-bound?",
        "क्या पुनर्जन्म समय से बंधा है?",
        "Yes. Rebirth happens within the domain of time and space. Liberation is the exit from this cycle.",
        "हाँ। पुनर्जन्म समय और स्थान के क्षेत्र में होता है। मोक्ष इस चक्र से बाहर निकलना है।"
    ),
    QuizQuestion(
        166, "Sadhana / साधना",
        "Can one exit time?",
        "क्या कोई समय से बाहर निकल सकता है?",
        "One cannot physically exit time, but internally, through meditation, one can anchor oneself in the timeless Witness.",
        "कोई भौतिक रूप से समय से बाहर नहीं निकल सकता, लेकिन आंतरिक रूप से, ध्यान के माध्यम से, व्यक्ति कालातीत साक्षी में स्थिर हो सकता है।"
    ),
    QuizQuestion(
        167, "Yuga Dharma / युग धर्म",
        "Is yuga change physical or moral?",
        "क्या युग परिवर्तन भौतिक है या नैतिक?",
        "Both. The moral decline (Dharma) affects the physical environment, lifespan, and even the size of living beings.",
        "दोनों। नैतिक पतन (धर्म) भौतिक वातावरण, जीवनकाल और यहाँ तक कि जीवित प्राणियों के आकार को भी प्रभावित करता है।"
    ),
    QuizQuestion(
        168, "Evolution / विकास",
        "Does Earth change shape across yugas?",
        "क्या युगों में पृथ्वी का आकार बदलता है?",
        "The geography changes. Scriptures describe shifting continents (Dvipas) and changing oceans with every major cosmic cycle.",
        "भूगोल बदलता है। शास्त्र हर बड़े लौकिक चक्र के साथ महाद्वीपों (द्वीपों) के खिसकने और महासागरों के बदलने का वर्णन करते हैं।"
    ),
    QuizQuestion(
        169, "Evolution / विकास",
        "Do continents change?",
        "क्या महाद्वीप बदलते हैं?",
        "Yes. The Puranic geography (Jambu Dvipa, etc.) describes a different landmass configuration than what we see today, indicating geological drift.",
        "हाँ। पौराणिक भूगोल (जम्बू द्वीप, आदि) आज हम जो देखते हैं उससे अलग भूभाग विन्यास का वर्णन करता है, जो भूगर्भीय बहाव का संकेत देता है।"
    ),
    QuizQuestion(
        170, "Evolution / विकास",
        "Do species change across yugas?",
        "क्या युगों में प्रजातियां बदलती हैं?",
        "Yes. Scriptures mention giant beings in Satya/Treta Yugas. As righteousness decreases, vitality and physical stature also decrease (devolution).",
        "हाँ। शास्त्रों में सत्य/त्रेता युग में विशालकाय प्राणियों का उल्लेख है। जैसे-जैसे धर्म घटता है, जीवन शक्ति और शारीरिक कद भी घटता है (अधोपतन)।"
    ),

    // --- 171 to 180: Humanity Across Ages ---
    QuizQuestion(
        171, "Humanity / मानवता",
        "Were humans different earlier?",
        "क्या पहले मनुष्य अलग थे?",
        "They were spiritually stronger and physically taller. Their communication was telepathic or Sanskrit-based, and they lived much longer.",
        "वे आध्यात्मिक रूप से अधिक मजबूत और शारीरिक रूप से लंबे थे। उनका संचार टेलीपैथिक या संस्कृत आधारित था, और वे बहुत लंबे समय तक जीवित रहते थे।"
    ),
    QuizQuestion(
        172, "Longevity / दीर्घायु",
        "Was lifespan longer in Satya Yuga?",
        "क्या सत्य युग में जीवनकाल लंबा था?",
        "Yes. It is stated that in Satya Yuga, humans could live up to 100,000 years. In Treta 10,000, Dwapara 1,000, and in Kali 100 years.",
        "हाँ। यह कहा गया है कि सत्य युग में मनुष्य 1,00,000 वर्षों तक जीवित रह सकते थे। त्रेता में 10,000, द्वापर में 1,000 और कलि में 100 वर्ष।"
    ),
    QuizQuestion(
        173, "Technology / तकनीक",
        "Did technology exist in past yugas?",
        "क्या पिछले युगों में तकनीक मौजूद थी?",
        "Yes, but it was Mantra-based (Yantra/Tantra). They had Vimanas (flying crafts) and Astras (energy weapons) controlled by sound vibration.",
        "हाँ, लेकिन यह मंत्र-आधारित (यंत्र/तंत्र) थी। उनके पास विमान और अस्त्र (ऊर्जा हथियार) थे जो ध्वनि कंपन द्वारा नियंत्रित होते थे।"
    ),
    QuizQuestion(
        174, "Science / विज्ञान",
        "Is modern science rediscovering ancient knowledge?",
        "क्या आधुनिक विज्ञान प्राचीन ज्ञान की पुनः खोज कर रहा है?",
        "Many concepts like Quantum Mechanics, Time Dilation, and the Age of the Universe align closely with Vedic insights, suggesting a rediscovery.",
        "क्वांटम यांत्रिकी, समय फैलाव और ब्रह्मांड की आयु जैसी कई अवधारणाएं वैदिक अंतर्दृष्टि के साथ निकटता से मेल खाती हैं, जो पुनर्खोज का सुझाव देती हैं।"
    ),
    QuizQuestion(
        175, "Kali Yuga / कलियुग",
        "Is time acceleration occurring now?",
        "क्या अब समय की गति तेज हो रही है?",
        "Subjectively, yes. As the mind becomes more restless and filled with information, the perception of time speeds up.",
        "व्यक्तिपरक रूप से, हाँ। जैसे-जैसे मन अधिक बेचैन और सूचनाओं से भर जाता है, समय की धारणा तेज हो जाती है।"
    ),
    QuizQuestion(
        176, "Kali Yuga / कलियुग",
        "Is Kali Yuga shortening?",
        "क्या कलियुग छोटा हो रहा है?",
        "Some theories suggest we are moving into an ascending cycle (Dwapara), but traditional computation places us firmly in the first phase of Kali.",
        "कुछ सिद्धांत बताते हैं कि हम आरोही चक्र (द्वापर) में जा रहे हैं, लेकिन पारंपरिक गणना हमें दृढ़ता से कलि के पहले चरण में रखती है।"
    ),
    QuizQuestion(
        177, "Kali Yuga / कलियुग",
        "Can Kali Yuga end early?",
        "क्या कलियुग जल्दी समाप्त हो सकता है?",
        "Not cosmically, but internally one can transcend Kali Yuga instantly by taking shelter of the Divine Name, creating a personal Satya Yuga.",
        "लौकिक रूप से नहीं, लेकिन आंतरिक रूप से व्यक्ति दिव्य नाम का आश्रय लेकर तुरंत कलियुग को पार कर सकता है, एक व्यक्तिगत सत्य युग बना सकता है।"
    ),
    QuizQuestion(
        178, "Dharma / धर्म",
        "Is dharma preserved secretly?",
        "क्या धर्म गुप्त रूप से सुरक्षित है?",
        "Yes. In Kali Yuga, true spirituality often goes underground, preserved in the hearts of hidden saints and in the Himalayas (Shambhala/Gyanganj).",
        "हाँ। कलियुग में, सच्ची आध्यात्मिकता अक्सर गुप्त हो जाती है, जो छिपे हुए संतों के दिलों में और हिमालय (शम्भाला/ज्ञानगंज) में सुरक्षित रहती है।"
    ),
    QuizQuestion(
        179, "Sages / ऋषि",
        "Do sages incarnate each yuga?",
        "क्या ऋषि प्रत्येक युग में अवतार लेते हैं?",
        "Yes. The Saptarishis and other great souls (Vibhuti) incarnate to revive knowledge when it is lost due to the influence of time.",
        "हाँ। समय के प्रभाव के कारण ज्ञान खो जाने पर उसे पुनर्जीवित करने के लिए सप्तऋषि और अन्य महान आत्माएं (विभूति) अवतार लेती हैं।"
    ),
    QuizQuestion(
        180, "Vedas / वेद",
        "Do Vedas disappear?",
        "क्या वेद विलुप्त हो जाते हैं?",
        "The written texts may disappear, but the Vedas are 'Shabda' (Sound). They remain latent in the ether (Akasha) and are heard again by Rishis.",
        "लिखित ग्रंथ विलुप्त हो सकते हैं, लेकिन वेद 'शब्द' (ध्वनि) हैं। वे आकाश में सुप्त रहते हैं और ऋषियों द्वारा पुनः सुने जाते हैं।"
    ),

    // --- 181 to 190: Scripture Preservation ---
    QuizQuestion(
        181, "Vedas / वेद",
        "Are Vedas re-revealed?",
        "क्या वेद पुनः प्रकट होते हैं?",
        "Yes. At the beginning of every cycle (Kalpa/Yuga), the Rishis 'see' (Mantra-Drashta) the mantras and give them to humanity again.",
        "हाँ। प्रत्येक चक्र (कल्प/युग) की शुरुआत में, ऋषि मंत्रों को 'देखते' (मंत्र-द्रष्टा) हैं और उन्हें मानवता को पुनः प्रदान करते हैं।"
    ),
    QuizQuestion(
        182, "Guru / गुरु",
        "Who preserves Vedas?",
        "वेदों का संरक्षण कौन करता है?",
        "The Guru-Shishya Parampara (Master-Disciple lineage). It is an unbroken chain of oral transmission that keeps the vibration intact.",
        "गुरु-शिष्य परंपरा। यह मौखिक संचरण की एक अटूट श्रृंखला है जो कंपन को अक्षुण्ण रखती है।"
    ),
    QuizQuestion(
        183, "History / इतिहास",
        "Is Vyasa role eternal?",
        "क्या व्यास की भूमिका शाश्वत है?",
        "Yes. 'Vyasa' is a post (The Compiler). In every Dwapara Yuga, a sage is appointed as Vyasa to divide the Vedas for the coming Kali Yuga.",
        "हाँ। 'व्यास' एक पद (संकलनकर्ता) है। प्रत्येक द्वापर युग में, आने वाले कलियुग के लिए वेदों को विभाजित करने के लिए एक ऋषि को व्यास के रूप में नियुक्त किया जाता है।"
    ),
    QuizQuestion(
        184, "History / इतिहास",
        "Is Vyasa same soul each cycle?",
        "क्या व्यास प्रत्येक चक्र में एक ही आत्मा होते हैं?",
        "No. Different sages occupy the seat. The current Vyasa is Krishna Dvaipayana. Ashwatthama is predicted to be the next Vyasa.",
        "नहीं। अलग-अलग ऋषि इस आसन पर विराजमान होते हैं। वर्तमान व्यास कृष्ण द्वैपायन हैं। अश्वत्थामा के अगले व्यास होने की भविष्यवाणी की गई है।"
    ),
    QuizQuestion(
        185, "Time / काल",
        "Is history repeating?",
        "क्या इतिहास दोहरा रहा है?",
        "Yes. 'Itihasa' means 'Thus it happened'. Because human nature (Gunas) remains similar, patterns of rise and fall repeat in every cycle.",
        "हाँ। 'इतिहास' का अर्थ है 'ऐसा ही हुआ था'। चूंकि मानव स्वभाव (गुण) समान रहता है, इसलिए उत्थान और पतन के पैटर्न हर चक्र में दोहराते हैं।"
    ),
    QuizQuestion(
        186, "Philosophy / दर्शन",
        "Is progress illusion?",
        "क्या प्रगति भ्रम है?",
        "Material progress is often cyclic (rise and fall). True progress is only spiritual evolution, which transcends the cycles.",
        "भौतिक प्रगति अक्सर चक्रीय (उत्थान और पतन) होती है। सच्ची प्रगति केवल आध्यात्मिक विकास है, जो चक्रों से परे है।"
    ),
    QuizQuestion(
        187, "Philosophy / दर्शन",
        "Is degeneration necessary?",
        "क्या अधोपतन आवश्यक है?",
        "It is necessary for the cycle to end and restart. Like a house that must become old to be demolished and rebuilt, the Yuga must decay.",
        "चक्र के समाप्त होने और पुनः आरंभ होने के लिए यह आवश्यक है। जैसे एक घर को गिराकर नया बनाने के लिए उसका पुराना होना जरूरी है, वैसे ही युग का क्षय होना भी जरूरी है।"
    ),
    QuizQuestion(
        188, "Wisdom / ज्ञान",
        "Is time a teacher?",
        "क्या समय एक शिक्षक है?",
        "Yes. Time teaches impermanence. By showing that nothing lasts, Time pushes the soul to seek that which is Eternal.",
        "हाँ। समय नश्वरता सिखाता है। यह दिखाकर कि कुछ भी नहीं टिकता, समय आत्मा को शाश्वत की खोज के लिए प्रेरित करता है।"
    ),
    QuizQuestion(
        189, "Wisdom / ज्ञान",
        "Is time compassionate?",
        "क्या समय करणामय है?",
        "Yes. Time heals wounds and allows memory of pain to fade. It also brings the inevitable end to suffering.",
        "हाँ। समय घावों को भरता है और दर्द की स्मृति को मिटने देता है। यह दुख का अपरिहार्य अंत भी लाता है।"
    ),
    QuizQuestion(
        190, "Time / काल",
        "Is time neutral?",
        "क्या समय तटस्थ है?",
        "Time is unbiased. It moves at the same pace for a king and a beggar. It gives equal opportunity to both to realize the Truth.",
        "समय निष्पक्ष है। यह राजा और भिखारी के लिए समान गति से चलता है। यह दोनों को सत्य का साक्षात्कार करने का समान अवसर देता है।"
    ),

    // --- 191 to 200: Ultimate Reality of Time ---
    QuizQuestion(
        191, "Mind / मन",
        "Is time an illusion of mind?",
        "क्या समय मन का भ्रम है?",
        "Ultimately, yes. Past and Future are mental constructs. When the mind is still (as in Yoga), time ceases to exist.",
        "अंततः, हाँ। भूत और भविष्य मानसिक निर्माण हैं। जब मन स्थिर होता है (जैसे योग में), तो समय का अस्तित्व समाप्त हो जाता है।"
    ),
    QuizQuestion(
        192, "Consciousness / चेतना",
        "Is timeless awareness always present?",
        "क्या कालातीत जागरूकता हमेशा मौजूद है?",
        "Yes. Even while you experience the passing of time, the 'You' who observes it is the stillness behind the movement.",
        "हाँ। जब आप समय के बीतने का अनुभव करते हैं, तब भी 'आप' जो इसे देख रहे हैं, वह गति के पीछे की स्थिरता हैं।"
    ),
    QuizQuestion(
        193, "Reality / सत्य",
        "Is Now the only reality?",
        "क्या 'अब' ही एकमात्र वास्तविकता है?",
        "The Vedas declare 'Sat' (Truth) is that which exists in all three periods of time. The present moment is the gateway to that Eternity.",
        "वेद घोषणा करते हैं कि 'सत' (सत्य) वह है जो तीनों कालों में विद्यमान है। वर्तमान क्षण उस अनंतता का द्वार है।"
    ),
    QuizQuestion(
        194, "Moksha / मोक्ष",
        "Is eternity accessible now?",
        "क्या अनंतता अभी सुलभ है?",
        "Yes. Eternity is not a very long time; it is the absence of time. You can access it right now by stepping back as the Witness.",
        "हाँ। अनंतता बहुत लंबा समय नहीं है; यह समय की अनुपस्थिति है। आप अभी साक्षी के रूप में पीछे हटकर इसे प्राप्त कर सकते हैं।"
    ),
    QuizQuestion(
        195, "Moksha / मोक्ष",
        "Is liberation outside cycles?",
        "क्या मुक्ति चक्रों से बाहर है?",
        "Yes. Liberation (Moksha) is stepping off the wheel of Samsara. The liberated soul is no longer compelled to be born in the Yugas.",
        "हाँ। मोक्ष संसार के चक्र से बाहर निकलना है। मुक्त आत्मा को अब युगों में जन्म लेने के लिए बाध्य नहीं होना पड़ता।"
    ),
    QuizQuestion(
        196, "Karma / कर्म",
        "Is cycle-breaking possible?",
        "क्या चक्र तोड़ना संभव है?",
        "Yes. That is the goal of human life. The cycle of Karma and Time can be broken by Knowledge (Jnana) and Devotion (Bhakti).",
        "हाँ। यही मानव जीवन का लक्ष्य है। कर्म और समय के चक्र को ज्ञान और भक्ति द्वारा तोड़ा जा सकता है।"
    ),
    QuizQuestion(
        197, "Rebirth / पुनर्जन्म",
        "Is rebirth optional?",
        "क्या पुनर्जन्म वैकल्पिक है?",
        "For a liberated soul, yes. They may choose to return to help others (Bodhisattva/Avadhuta), but they are not bound to do so.",
        "मुक्त आत्मा के लिए, हाँ। वे दूसरों की मदद करने के लिए वापस आना चुन सकते हैं (बोधिसत्व/अवधूत), लेकिन वे ऐसा करने के लिए बाध्य नहीं हैं।"
    ),
    QuizQuestion(
        198, "Moksha / मोक्ष",
        "Is liberation inevitable?",
        "क्या मुक्ति अपरिहार्य है?",
        "Yes. Every river must eventually reach the ocean. Every soul will eventually realize its source, though it may take many Kalpas.",
        "हाँ। हर नदी को अंततः समुद्र में मिलना ही है। हर आत्मा अंततः अपने स्रोत को पहचानेगी, भले ही इसमें कई कल्प लग जाएं।"
    ),
    QuizQuestion(
        199, "Truth / सत्य",
        "Is time dissolved in Truth?",
        "क्या सत्य में समय विलीन हो जाता है?",
        "Yes. In the Absolute, there is no change, hence no time. Realization is the waking up from the dream of time.",
        "हाँ। परम सत्य में कोई परिवर्तन नहीं होता, इसलिए कोई समय नहीं होता। आत्म-साक्षात्कार समय के स्वप्न से जागना है।"
    ),
    QuizQuestion(
        200, "Om / ओम",
        "Is Om beyond time?",
        "क्या ओम समय से परे है?",
        "Yes. The Mandukya Upanishad says Om is the Past, Present, Future, and the Turiya (Fourth state) which transcends time.",
        "हाँ। मांडूक्य उपनिषद कहता है कि ओम भूत, वर्तमान, भविष्य और तुरीय (चौथी अवस्था) है जो समय से परे है।"
    ),
    // --- 201 to 210: The Trinity (Trideva) ---
    QuizQuestion(
        201, "Trinity / त्रिमूर्ति",
        "Are Vishnu and Shiva one?",
        "क्या विष्णु और शिव एक हैं?",
        "Yes. The scriptures state 'Shivasya Hridayam Vishnuh, Vishnoscha Hridayam Shivah' (Shiva is the heart of Vishnu, and Vishnu is the heart of Shiva).",
        "हाँ। शास्त्र कहते हैं 'शिवस्य हृदयम् विष्णुः, विष्णोश्च हृदयम् शिवः' (शिव विष्णु के हृदय हैं, और विष्णु शिव के हृदय हैं)।"
    ),
    QuizQuestion(
        202, "Trinity / त्रिमूर्ति",
        "Are differences functional only?",
        "क्या अंतर केवल कार्यात्मक हैं?",
        "Yes. Like the same actor playing different roles, the One Brahman takes the role of Vishnu to preserve and Shiva to transform.",
        "हाँ। जैसे एक ही अभिनेता अलग-अलग भूमिकाएँ निभाता है, वैसे ही एक ब्रह्म पालन करने के लिए विष्णु और परिवर्तन के लिए शिव की भूमिका निभाता है।"
    ),
    QuizQuestion(
        203, "Deities / देवता",
        "Is Brahma inferior?",
        "क्या ब्रह्मा हीन हैं?",
        "Not inferior in essence, but in role. He represents 'Rajas' (passion/activity), which is secondary to 'Sattva' (Vishnu) and 'Tamas' (Shiva) in spiritual liberation.",
        "सार में हीन नहीं, बल्कि भूमिका में। वे 'रजस' (जुनून/क्रिया) का प्रतिनिधित्व करते हैं, जो आध्यात्मिक मुक्ति में 'सत्व' (विष्णु) और 'तमस' (शिव) के बाद आता है।"
    ),
    QuizQuestion(
        204, "Worship / पूजा",
        "Why is Brahma less worshipped?",
        "ब्रह्मा की पूजा कम क्यों की जाती है?",
        "Mythologically, due to a curse by Shiva. Philosophically, because he represents the creation/material desire, and seekers usually want to transcend creation, not stay in it.",
        "पौराणिक रूप से, शिव के श्राप के कारण। दार्शनिक रूप से, क्योंकि वे सृष्टि/भौतिक इच्छा का प्रतिनिधित्व करते हैं, और साधक आमतौर पर सृष्टि से परे जाना चाहते हैं, उसमें रहना नहीं।"
    ),
    QuizQuestion(
        205, "Psychology / मनोविज्ञान",
        "Is Brahma ego-bound?",
        "क्या ब्रह्मा अहंकार से बंधे हैं?",
        "Symbolically, yes. Brahma represents the intellect/ego required to create. Creation cannot happen without the sense of 'I am the doer'.",
        "प्रतीकात्मक रूप से, हाँ। ब्रह्मा बुद्धि/अहंकार का प्रतिनिधित्व करते हैं जो सृजन के लिए आवश्यक है। 'मैं कर्ता हूँ' के भाव के बिना सृष्टि नहीं हो सकती।"
    ),
    QuizQuestion(
        206, "Shakti / शक्ति",
        "Is Saraswati Brahma's power?",
        "क्या सरस्वती ब्रह्मा की शक्ति हैं?",
        "Yes. Creation requires Knowledge. Saraswati is the embodiment of Wisdom (Vidya) without which Brahma cannot create.",
        "हाँ। सृजन के लिए ज्ञान की आवश्यकता होती है। सरस्वती विद्या का अवतार हैं जिसके बिना ब्रह्मा सृष्टि नहीं कर सकते।"
    ),
    QuizQuestion(
        207, "Shakti / शक्ति",
        "Is Lakshmi Vishnu's power?",
        "क्या लक्ष्मी विष्णु की शक्ति हैं?",
        "Yes. Preservation requires Resources. Lakshmi represents wealth, auspiciousness, and the resources needed to sustain life.",
        "हाँ। पालन के लिए संसाधनों की आवश्यकता होती है। लक्ष्मी धन, शुभता और जीवन को बनाए रखने के लिए आवश्यक संसाधनों का प्रतिनिधित्व करती हैं।"
    ),
    QuizQuestion(
        208, "Shakti / शक्ति",
        "Is Parvati Shiva's power?",
        "क्या पार्वती शिव की शक्ति हैं?",
        "Yes. Transformation requires Energy (Shakti). Shiva without Shakti is 'Shava' (Corpse). She is the dynamic power of consciousness.",
        "हाँ। परिवर्तन के लिए ऊर्जा (शक्ति) की आवश्यकता होती है। शक्ति के बिना शिव 'शव' हैं। वह चेतना की गतिशील शक्ति हैं।"
    ),
    QuizQuestion(
        209, "Metaphysics / तत्वमीमांसा",
        "Are Shakti and Shaktiman inseparable?",
        "क्या शक्ति और शक्तिमान अभिन्न हैं?",
        "Yes. Like fire and its heat, or the sun and its light, God (Shaktiman) and His Power (Shakti) are one reality appearing as two.",
        "हाँ। जैसे आग और उसकी गर्मी, या सूर्य और उसका प्रकाश, ईश्वर (शक्तिमान) और उनकी शक्ति एक ही वास्तविकता हैं जो दो के रूप में दिखाई देती हैं।"
    ),
    QuizQuestion(
        210, "Deities / देवता",
        "Are Tridevi universal?",
        "क्या त्रिदेवियाँ सार्वभौमिक हैं?",
        "Yes. Saraswati, Lakshmi, and Parvati are the cosmic feminine principles of Knowledge, Prosperity, and Power present in all universes.",
        "हाँ। सरस्वती, लक्ष्मी और पार्वती सभी ब्रह्मांडों में विद्यमान ज्ञान, समृद्धि और शक्ति के लौकिक स्त्री सिद्धांत हैं।"
    ),

    // --- 211 to 220: Universal Forms & Avatars ---
    QuizQuestion(
        211, "Multiverse / अनंत ब्रह्मांड",
        "Is Lakshmi same in all universes?",
        "क्या सभी ब्रह्मांडों में लक्ष्मी एक ही हैं?",
        "The Principle (Tattva) is one Maha-Lakshmi. However, her manifestation may differ in form across different cosmic eggs (Brahmandas).",
        "सिद्धांत (तत्व) एक महालक्ष्मी है। हालाँकि, विभिन्न ब्रह्मांडों (ब्रह्मांडों) में उनका स्वरूप भिन्न हो सकता है।"
    ),
    QuizQuestion(
        212, "Multiverse / अनंत ब्रह्मांड",
        "Is Vishnu same in all universes?",
        "क्या सभी ब्रह्मांडों में विष्णु एक ही हैं?",
        "The Vishnu within a universe (Garbhodakashayi Vishnu) is a unique expansion for that universe. But all originate from the one Maha-Vishnu.",
        "एक ब्रह्मांड के भीतर विष्णु (गर्भोदकशायी विष्णु) उस ब्रह्मांड के लिए एक विशिष्ट विस्तार है। लेकिन सभी एक महाविष्णु से उत्पन्न होते हैं।"
    ),
    QuizQuestion(
        213, "Multiverse / अनंत ब्रह्मांड",
        "Is Shiva same in all universes?",
        "क्या सभी ब्रह्मांडों में शिव एक ही हैं?",
        "Sadashiva (Eternal Shiva) is beyond the universes. Rudra (the destroyer within a universe) is His manifestation specific to that cosmos.",
        "सदाशिव (शाश्वत शिव) ब्रह्मांडों से परे हैं। रुद्र (ब्रह्मांड के भीतर संहारक) उस ब्रह्मांड के लिए उनका विशिष्ट रूप है।"
    ),
    QuizQuestion(
        214, "Multiverse / अनंत ब्रह्मांड",
        "Is Brahma different in each universe?",
        "क्या प्रत्येक ब्रह्मांड में ब्रह्मा अलग हैं?",
        "Yes. Each universe has its own Brahma, created specifically for that system. They vary in power and number of heads.",
        "हाँ। प्रत्येक ब्रह्मांड का अपना ब्रह्मा होता है, जो विशेष रूप से उस प्रणाली के लिए बनाया गया है। वे शक्ति और सिरों की संख्या में भिन्न होते हैं।"
    ),
    QuizQuestion(
        215, "Avatars / अवतार",
        "Are avatars per universe?",
        "क्या अवतार प्रति ब्रह्मांड होते हैं?",
        "Yes. When Dharma declines in a specific universe, the Lord descends there. Avatars manifest wherever and whenever needed.",
        "हाँ। जब किसी विशिष्ट ब्रह्मांड में धर्म की हानि होती है, तो भगवान वहां अवतरित होते हैं। जहाँ और जब भी आवश्यकता होती है, अवतार प्रकट होते हैं।"
    ),
    QuizQuestion(
        216, "Avatars / अवतार",
        "Are Dashavatara fixed?",
        "क्या दशावतार निश्चित हैं?",
        "The list of 10 (Dashavatara) is the most prominent for our culture, but scriptures list 24 or even innumerable avatars (Ananta).",
        "10 (दशावतार) की सूची हमारी संस्कृति के लिए सबसे प्रमुख है, लेकिन शास्त्रों में 24 या यहाँ तक कि असंख्य अवतारों (अनंत) की सूची है।"
    ),
    QuizQuestion(
        217, "Symbolism / प्रतीकवाद",
        "Are avatars symbolic?",
        "क्या अवतार प्रतीकात्मक हैं?",
        "They carry deep symbolism (e.g., Matsya saving knowledge), but they are also accepted as historical and cosmic events in Sanatana Dharma.",
        "वे गहरे प्रतीकवाद (जैसे मत्स्य का ज्ञान को बचाना) को वहन करते हैं, लेकिन सनातन धर्म में उन्हें ऐतिहासिक और लौकिक घटनाओं के रूप में भी स्वीकार किया जाता है।"
    ),
    QuizQuestion(
        218, "History / इतिहास",
        "Are avatars historical?",
        "क्या अवतार ऐतिहासिक हैं?",
        "Yes. Rama and Krishna walked this earth at specific times in history (Treta and Dwapara Yugas), leaving footprints and lineages.",
        "हाँ। राम और कृष्ण ने इतिहास के विशिष्ट समय (त्रेता और द्वापर युग) में इस धरती पर विचरण किया, और अपने पदचिह्न और वंश छोड़े।"
    ),
    QuizQuestion(
        219, "Avatars / अवतार",
        "Is Buddha an avatar of Vishnu?",
        "क्या बुद्ध विष्णु के अवतार हैं?",
        "In many Puranic lists, yes. He is considered an avatar of silence/compassion to stop animal slaughter and misuse of Vedas.",
        "कई पौराणिक सूचियों में, हाँ। उन्हें पशु वध और वेदों के दुरुपयोग को रोकने के लिए मौन/करुणा का अवतार माना जाता है।"
    ),
    QuizQuestion(
        220, "History / इतिहास",
        "Is Buddha avatar different from Gautama Buddha?",
        "क्या बुद्धावतार गौतम बुद्ध से अलग हैं?",
        "Some traditions distinguish between the Puranic Buddha (born in Kikata) and Siddhartha Gautama (born in Lumbini), while others see them as the same.",
        "कुछ परंपराएं पौराणिक बुद्ध (कीकट में जन्मे) और सिद्धार्थ गौतम (लुम्बिनी में जन्मे) के बीच भेद करती हैं, जबकि अन्य उन्हें एक ही मानते हैं।"
    ),

    // --- 221 to 230: Specific Avatars & Kalki ---
    QuizQuestion(
        221, "Symbolism / प्रतीकवाद",
        "Why did Vishnu incarnate as animal forms?",
        "विष्णु ने पशु रूपों में अवतार क्यों लिया?",
        "To show that God resides in all beings, not just humans. It also follows the order of evolution (Water -> Amphibian -> Land Animal -> Man).",
        "यह दिखाने के लिए कि ईश्वर सभी प्राणियों में निवास करते हैं, केवल मनुष्यों में नहीं। यह विकास के क्रम (जल -> उभयचर -> थल पशु -> मनुष्य) का भी पालन करता है।"
    ),
    QuizQuestion(
        222, "Evolution / विकास",
        "Are animal avatars symbolic of evolution?",
        "क्या पशु अवतार विकासवाद के प्रतीक हैं?",
        "Remarkably, yes. Matsya (Fish), Kurma (Amphibian), Varaha (Mammal), Narasimha (Half-Man), Vamana (Dwarf Man), Rama (Perfect Man) mirrors biological evolution.",
        "उल्लेखनीय रूप से, हाँ। मत्स्य (मछली), कूर्म (उभयचर), वाराह (स्तनपायी), नरसिंह (आधा-मानव), वामन (बौना मानव), राम (पूर्ण मानव) जैविक विकास को दर्शाते हैं।"
    ),
    QuizQuestion(
        223, "Avatars / अवतार",
        "Is Narasimha beyond form?",
        "क्या नरसिंह रूप से परे हैं?",
        "He represents the point where opposites meet (Man/Lion, Day/Night, In/Out). He shows God is beyond all dualistic categories.",
        "वे उस बिंदु का प्रतिनिधित्व करते हैं जहाँ विपरीत मिलते हैं (मानव/सिंह, दिन/रात, अंदर/बाहर)। वे दिखाते हैं कि ईश्वर सभी द्वैतवादी श्रेणियों से परे हैं।"
    ),
    QuizQuestion(
        224, "Avatars / अवतार",
        "Is Vamana cosmic principle?",
        "क्या वामन लौकिक सिद्धांत है?",
        "Yes. Vamana represents the power of 'Humility' that can cover the entire universe (Trivikrama) in three steps.",
        "हाँ। वामन 'विनम्रता' की शक्ति का प्रतिनिधित्व करते हैं जो तीन कदमों में पूरे ब्रह्मांड (त्रिविक्रम) को माप सकती है।"
    ),
    QuizQuestion(
        225, "Avatars / अवतार",
        "Is Rama ideal dharma?",
        "क्या राम आदर्श धर्म हैं?",
        "Yes. Rama is 'Maryada Purushottam'—the Supreme Person who strictly adheres to the boundaries of Dharma and duty, setting the standard for humans.",
        "हाँ। राम 'मर्यादा पुरुषोत्तम' हैं—वह सर्वोच्च पुरुष जो धर्म और कर्तव्य की सीमाओं का सख्ती से पालन करते हैं, और मनुष्यों के लिए मानक स्थापित करते हैं।"
    ),
    QuizQuestion(
        226, "Avatars / अवतार",
        "Is Krishna complete avatar?",
        "क्या कृष्ण पूर्ण अवतार हैं?",
        "Yes. Krishna is 'Purna Avatara'. While others manifest specific qualities (Ansh), Krishna manifests the fullness of the Godhead (Bhagavan Swayam).",
        "हाँ। कृष्ण 'पूर्ण अवतार' हैं। जबकि अन्य विशिष्ट गुणों (अंश) को प्रकट करते हैं, कृष्ण ईश्वरत्व की पूर्णता (भगवान स्वयं) को प्रकट करते हैं।"
    ),
    QuizQuestion(
        227, "Prophecy / भविष्यवाणी",
        "Is Kalki yet to come?",
        "क्या कल्कि का आना बाकी है?",
        "Yes. Kalki is predicted to appear at the end of the Kali Yuga (which is still far away cosmically) to end the age of darkness.",
        "हाँ। कल्कि के कलियुग के अंत में (जो लौकिक रूप से अभी बहुत दूर है) अंधकार के युग को समाप्त करने के लिए प्रकट होने की भविष्यवाणी की गई है।"
    ),
    QuizQuestion(
        228, "Prophecy / भविष्यवाणी",
        "Will Kalki be physical?",
        "क्या कल्कि भौतिक होंगे?",
        "Scriptures describe a physical warrior on a white horse. However, some interpret this as a powerful spiritual force (White Horse = Pure Knowledge).",
        "शास्त्र एक सफेद घोड़े पर एक भौतिक योद्धा का वर्णन करते हैं। हालाँकि, कुछ लोग इसे एक शक्तिशाली आध्यात्मिक शक्ति (सफेद घोड़ा = शुद्ध ज्ञान) के रूप में व्याख्या करते हैं।"
    ),
    QuizQuestion(
        229, "Prophecy / भविष्यवाणी",
        "Will Kalki destroy humanity?",
        "क्या कल्कि मानवता का विनाश करेंगे?",
        "He destroys 'Adharma' (evil) and the wicked, not humanity itself. He clears the path for the Satya Yuga to restart.",
        "वे 'अधर्म' (बुराई) और दुष्टों का विनाश करते हैं, मानवता का नहीं। वे सत्य युग के पुन: आरंभ के लिए मार्ग साफ करते हैं।"
    ),
    QuizQuestion(
        230, "Symbolism / प्रतीकवाद",
        "Is Kalki inner transformation?",
        "क्या कल्कि आंतरिक परिवर्तन है?",
        "Internally, Kalki is the awakening of wisdom that destroys the impurities of the mind (Kali) within the seeker.",
        "आंतरिक रूप से, कल्कि ज्ञान का जागरण है जो साधक के भीतर मन की अशुद्धियों (कलि) को नष्ट कर देता है।"
    ),

    // --- 231 to 240: Nature of Avatarhood ---
    QuizQuestion(
        231, "Avatars / अवतार",
        "Do avatars take birth or appear?",
        "क्या अवतार जन्म लेते हैं या प्रकट होते हैं?",
        "They 'appear' (Prakatya). Even though they simulate birth through a womb, their entry is divine and not forced by karma.",
        "वे 'प्रकट' होते हैं (प्राकट्य)। यद्यपि वे गर्भ के माध्यम से जन्म का अनुकरण करते हैं, उनका प्रवेश दिव्य होता है और कर्म द्वारा बाध्य नहीं होता।"
    ),
    QuizQuestion(
        232, "Avatars / अवतार",
        "Do avatars have childhood ignorance?",
        "क्या अवतारों में बचपन का अज्ञान होता है?",
        "They simulate it as part of their 'Lila' to enjoy parental love (Vatsalya), but they can reveal their cosmic form at will (e.g., Krishna opening his mouth).",
        "वे माता-पिता के प्रेम (वात्सल्य) का आनंद लेने के लिए अपनी 'लीला' के हिस्से के रूप में इसका अनुकरण करते हैं, लेकिन वे इच्छा पर अपना विराट रूप प्रकट कर सकते हैं (जैसे कृष्ण का मुंह खोलना)।"
    ),
    QuizQuestion(
        233, "Avatars / अवतार",
        "Are avatars subject to death?",
        "क्या अवतार मृत्यु के अधीन हैं?",
        "They simulate death (Antardhana) to exit the world, but the body of an Avatar is spiritual (Chinmaya) and does not decay like a human body.",
        "वे दुनिया से बाहर निकलने के लिए मृत्यु (अंतर्धान) का अनुकरण करते हैं, लेकिन अवतार का शरीर आध्यात्मिक (चिन्मय) होता है और मानव शरीर की तरह सड़ता नहीं है।"
    ),
    QuizQuestion(
        234, "Free Will / स्वतंत्र इच्छा",
        "Is avatar birth voluntary?",
        "क्या अवतार का जन्म स्वैच्छिक है?",
        "Yes. 'Sambhavami Atma-Mayaya'. I manifest by My own will power, unlike Jivas who are dragged by Karma.",
        "हाँ। 'संभवामि आत्म-मायया'। मैं अपनी इच्छा शक्ति से प्रकट होता हूँ, जीवात्माओं के विपरीत जो कर्म द्वारा खींचे जाते हैं।"
    ),
    QuizQuestion(
        235, "Karma / कर्म",
        "Do avatars suffer karma?",
        "क्या अवतार कर्म भोगते हैं?",
        "No. An Avatar is like a lotus in water—present in the world of Karma but untouched by it.",
        "नहीं। एक अवतार पानी में कमल की तरह होता है—कर्म की दुनिया में मौजूद होता है लेकिन उससे अछूता रहता है।"
    ),
    QuizQuestion(
        236, "Theodicy / ईश्वर-न्याय",
        "Why do avatars allow injustice temporarily?",
        "अवतार अस्थायी रूप से अन्याय क्यों होने देते हैं?",
        "To allow the plot of the Lila to unfold and to let the wicked fully exhaust their bad karma before the final reckoning.",
        "लीला की कहानी को सामने लाने और अंतिम निर्णय से पहले दुष्टों को अपने बुरे कर्मों को पूरी तरह से समाप्त करने देने के लिए।"
    ),
    QuizQuestion(
        237, "Philosophy / दर्शन",
        "Are avatars role models or cosmic events?",
        "क्या अवतार आदर्श हैं या लौकिक घटनाएं?",
        "Both. Rama is the Role Model (how to act). Krishna is the Cosmic Teacher (how to know). Narasimha is a Cosmic Event (protection).",
        "दोनों। राम आदर्श (कैसे कार्य करें) हैं। कृष्ण जगतगुरु (कैसे जानें) हैं। नरसिंह एक लौकिक घटना (संरक्षण) हैं।"
    ),
    QuizQuestion(
        238, "Power / शक्ति",
        "Can avatars fail?",
        "क्या अवतार असफल हो सकते हैं?",
        "No. Their mission (Dharma Samsthapana) is guaranteed. Apparent setbacks (like Rama losing Sita) are part of the drama to teach lessons.",
        "नहीं। उनका मिशन (धर्म संस्थापना) सुनिश्चित है। स्पष्ट असफलताएं (जैसे राम का सीता को खोना) सबक सिखाने के लिए नाटक का हिस्सा हैं।"
    ),
    QuizQuestion(
        239, "Presence / उपस्थिति",
        "Do avatars exist now invisibly?",
        "क्या अवतार अब अदृश्य रूप से मौजूद हैं?",
        "Yes. The subtle presence of avatars remains accessible to devotees. Krishna says, 'I am always present in the heart of my devotee.'",
        "हाँ। अवतारों की सूक्ष्म उपस्थिति भक्तों के लिए सुलभ रहती है। कृष्ण कहते हैं, 'मैं अपने भक्त के हृदय में सदैव विद्यमान हूँ।'"
    ),
    QuizQuestion(
        240, "God / ईश्वर",
        "Is Narayana beyond avatars?",
        "क्या नारायण अवतारों से परे हैं?",
        "Yes. Narayana is the Source. Avatars are His waves coming to the shore of the material world.",
        "हाँ। नारायण स्रोत हैं। अवतार उनकी लहरें हैं जो भौतिक जगत के तट पर आती हैं।"
    ),

    // --- 241 to 250: Shiva & Shakti Mysteries ---
    QuizQuestion(
        241, "Shiva / शिव",
        "Is Shiva unborn?",
        "क्या शिव अजन्मा हैं?",
        "Yes. Sadashiva is 'Swayambhu' (Self-manifested). He has no parent and no origin.",
        "हाँ। सदाशिव 'स्वयंभू' (स्वयं प्रकट) हैं। उनके कोई माता-पिता नहीं हैं और कोई मूल नहीं है।"
    ),
    QuizQuestion(
        242, "Shiva / शिव",
        "Is Shiva destroyer or transformer?",
        "क्या शिव संहारक हैं या परिवर्तक?",
        "He is the Transformer. Death is merely a change of form. Shiva destroys the limiting form so the spirit can move forward.",
        "वे परिवर्तक हैं। मृत्यु केवल रूप का परिवर्तन है। शिव सीमित रूप को नष्ट कर देते हैं ताकि आत्मा आगे बढ़ सके।"
    ),
    QuizQuestion(
        243, "Shiva / शिव",
        "Is destruction compassionate?",
        "क्या विनाश करणामय है?",
        "Yes. Without destruction, suffering would be eternal. Death releases the soul from a worn-out body to take a fresh one.",
        "हाँ। विनाश के बिना, पीड़ा अनंत होगी। मृत्यु आत्मा को जीर्ण-शीर्ण शरीर से मुक्त करती है ताकि वह नया शरीर धारण कर सके।"
    ),
    QuizQuestion(
        244, "Shiva / शिव",
        "Is Shiva beyond time?",
        "क्या शिव समय से परे हैं?",
        "Yes. He is 'Mahakala' (The Great Time or Conqueror of Time). He devours time itself at the end of the universe.",
        "हाँ। वे 'महाकाल' (महान समय या समय के विजेता) हैं। वे ब्रह्मांड के अंत में समय को ही निगल जाते हैं।"
    ),
    QuizQuestion(
        245, "Shiva / शिव",
        "Is Shiva awareness itself?",
        "क्या शिव साक्षात चेतना हैं?",
        "Yes. In Shaivism, Shiva is Pure Consciousness (Prakasha) and Shakti is the Self-Awareness (Vimarsha) of that Consciousness.",
        "हाँ। शैव धर्म में, शिव शुद्ध चेतना (प्रकाश) हैं और शक्ति उस चेतना की आत्म-जागरूकता (विमर्श) हैं।"
    ),
    QuizQuestion(
        246, "Shakti / शक्ति",
        "Is Parvati energy of consciousness?",
        "क्या पार्वती चेतना की ऊर्जा हैं?",
        "Yes. Parvati is the personification of Adi Shakti—the kinetic energy that brings the static consciousness of Shiva to life.",
        "हाँ। पार्वती आदि शक्ति का मानवीकरण हैं—वह गतिज ऊर्जा जो शिव की स्थिर चेतना को जीवन देती है।"
    ),
    QuizQuestion(
        247, "Shakti / शक्ति",
        "Is Sati same as Parvati?",
        "क्या सती और पार्वती एक ही हैं?",
        "The soul (Shakti) is the same. Sati gave up her body due to her father's insult and was reborn as Parvati (daughter of the Mountain) to reunite with Shiva.",
        "आत्मा (शक्ति) एक ही है। सती ने अपने पिता के अपमान के कारण अपना शरीर त्याग दिया और शिव से पुनर्मिलन के लिए पार्वती (पर्वत की पुत्री) के रूप में पुनर्जन्म लिया।"
    ),
    QuizQuestion(
        248, "Mythology / पौराणिक कथा",
        "Did Sati exist in first Manvantara?",
        "क्या सती प्रथम मन्वंतर में थीं?",
        "Sati is usually associated with the Daksha Yajna which occurred in the early phases of creation (Swayambhuva Manvantara).",
        "सती आमतौर पर दक्ष यज्ञ से जुड़ी हैं जो सृष्टि के प्रारंभिक चरणों (स्वायम्भुव मन्वंतर) में हुआ था।"
    ),
    QuizQuestion(
        249, "Mythology / पौराणिक कथा",
        "Did Parvati exist in 7th Manvantara?",
        "क्या पार्वती 7वें मन्वंतर में थीं?",
        "Yes. The marriage of Shiva and Parvati and the birth of Kartikeya/Ganesha are events that recur in the current eras.",
        "हाँ। शिव और पार्वती का विवाह और कार्तिकेय/गणेश का जन्म ऐसी घटनाएं हैं जो वर्तमान युगों में दोहराई जाती हैं।"
    ),
    QuizQuestion(
        250, "Shakti / शक्ति",
        "Are Sati and Parvati same soul?",
        "क्या सती और पार्वती एक ही आत्मा हैं?",
        "Yes. They are both incarnations of the Supreme Mother (Adi Parashakti). The form changed, but the divinity remained eternal.",
        "हाँ। वे दोनों परम माता (आदि पराशक्ति) के अवतार हैं। रूप बदला, लेकिन दिव्यता शाश्वत रही।"
    ),
    // --- 251 to 260: Shiva's Family & Symbolism ---
    QuizQuestion(
        251, "Deities / देवता",
        "Do Shiva and Parvati have children?",
        "क्या शिव और पार्वती की संतानें हैं?",
        "Yes. Their two main sons are Ganesha (Remover of Obstacles) and Kartikeya (General of the Divine Army). They represent Wisdom and Power.",
        "हाँ। उनके दो मुख्य पुत्र गणेश (विघ्नहर्ता) और कार्तिकेय (देव सेनापति) हैं। वे ज्ञान और शक्ति का प्रतिनिधित्व करते हैं।"
    ),
    QuizQuestion(
        252, "Deities / देवता",
        "Is Ganesha created or born?",
        "क्या गणेश रचित हैं या जन्मे हैं?",
        "He was created by Parvati from the turmeric/clay of her own body, signifying he is 'Earth-born' and represents Mooladhara Chakra (Earth element).",
        "उनकी रचना पार्वती ने अपने शरीर की हल्दी/मिट्टी से की थी, जिसका अर्थ है कि वे 'पृथ्वी-जनित' हैं और मूलाधार चक्र (पृथ्वी तत्व) का प्रतिनिधित्व करते हैं।"
    ),
    QuizQuestion(
        253, "Deities / देवता",
        "Is Kartikeya born naturally?",
        "क्या कार्तिकेय का जन्म स्वाभाविक रूप से हुआ?",
        "No. He was born from the sparks (Tejas) of Shiva's third eye, carried by Agni and Ganga. He is the embodiment of pure concentrated energy.",
        "नहीं। उनका जन्म शिव के तीसरे नेत्र की चिंगारियों (तेज) से हुआ, जिसे अग्नि और गंगा ने धारण किया। वे शुद्ध केंद्रित ऊर्जा के अवतार हैं।"
    ),
    QuizQuestion(
        254, "Symbolism / प्रतीकवाद",
        "Are Shiva's children cosmic forces?",
        "क्या शिव की संतानें लौकिक शक्तियां हैं?",
        "Yes. Ganesha is the force of Gravity and Logic (Buddhi). Kartikeya is the force of Electromagnetic energy and Will (Iccha-Shakti).",
        "हाँ। गणेश गुरुत्वाकर्षण और तर्क (बुद्धि) की शक्ति हैं। कार्तिकेय विद्युत चुम्बकीय ऊर्जा और इच्छा-शक्ति के प्रतीक हैं।"
    ),
    QuizQuestion(
        255, "Symbolism / प्रतीकवाद",
        "Why does Ganesha have an elephant head?",
        "गणेश का सिर हाथी का क्यों है?",
        "The elephant head symbolizes supreme intelligence (large head), ability to discriminate (trunk), and the power to remove heavy obstacles.",
        "हाथी का सिर सर्वोच्च बुद्धिमत्ता (बड़ा सिर), विवेक की क्षमता (सूंड), और भारी बाधाओं को दूर करने की शक्ति का प्रतीक है।"
    ),
    QuizQuestion(
        256, "Devas / देवता",
        "Are Devas immortal?",
        "क्या देवता अमर हैं?",
        "They have 'Amrita' (Nectar) which gives long life, but they are not truly immortal. They dissolve at the end of the cosmic cycle.",
        "उनके पास 'अमृत' है जो लंबी आयु देता है, लेकिन वे वास्तव में अमर नहीं हैं। लौकिक चक्र के अंत में वे विलीन हो जाते हैं।"
    ),
    QuizQuestion(
        257, "Psychology / मनोविज्ञान",
        "Do Devas fear death?",
        "क्या देवता मृत्यु से डरते हैं?",
        "Yes. Because they still have subtle bodies and egos, they fear losing their positions and luxuries, unlike the liberated Sage (Jnani).",
        "हाँ। चूँकि उनके पास अभी भी सूक्ष्म शरीर और अहंकार है, इसलिए वे मुक्त ज्ञानी के विपरीत, अपने पद और विलासिता को खोने से डरते हैं।"
    ),
    QuizQuestion(
        258, "Psychology / मनोविज्ञान",
        "Are Devas bound by ego?",
        "क्या देवता अहंकार से बंधे हैं?",
        "Yes. The Puranas are full of stories where Indra becomes arrogant and is humbled by Shiva or Krishna. High position often breeds subtle ego.",
        "हाँ। पुराण ऐसी कहानियों से भरे हैं जहाँ इंद्र अहंकारी हो जाते हैं और शिव या कृष्ण द्वारा उनका मान मर्दन किया जाता है। उच्च पद अक्सर सूक्ष्म अहंकार को जन्म देता है।"
    ),
    QuizQuestion(
        259, "Moksha / मोक्ष",
        "Do Devas seek liberation?",
        "क्या देवता मोक्ष चाहते हैं?",
        "Yes, eventually. Heavenly enjoyment (Bhoga) is a delay to Moksha. Even Devas pray for human birth to perform the austerity needed for final freedom.",
        "हाँ, अंततः। स्वर्गीय आनंद (भोग) मोक्ष में देरी है। यहाँ तक कि देवता भी अंतिम मुक्ति के लिए आवश्यक तपस्या करने हेतु मानव जन्म की प्रार्थना करते हैं।"
    ),
    QuizQuestion(
        260, "Ethics / नीति",
        "Can Devas fall?",
        "क्या देवताओं का पतन हो सकता है?",
        "Yes. If they commit sins or exhaust their merit (Punya), they fall back to Earth or lower realms. King Nahusha is a famous example.",
        "हाँ। यदि वे पाप करते हैं या उनका पुण्य समाप्त हो जाता है, तो वे वापस पृथ्वी या निचले लोकों में गिर जाते हैं। राजा नहुष इसका प्रसिद्ध उदाहरण हैं।"
    ),

    // --- 261 to 270: Devas vs. Asuras (Good vs. Evil) ---
    QuizQuestion(
        261, "Nature / स्वभाव",
        "Are Asuras evil or ignorant?",
        "क्या असुर बुरे हैं या अज्ञानी?",
        "Primarily ignorant. They are driven by excessive passion (Rajas) and darkness (Tamas), seeking power and immortality for the body/ego.",
        "मुख्य रूप से अज्ञानी। वे अत्यधिक जुनून (रजस) और अंधकार (तमस) से प्रेरित होते हैं, और शरीर/अहंकार के लिए शक्ति और अमरता चाहते हैं।"
    ),
    QuizQuestion(
        262, "Origin / उत्पत्ति",
        "Are Asuras also divine?",
        "क्या असुर भी दिव्य हैं?",
        "Yes. Devas and Asuras are half-brothers, both fathered by Sage Kashyapa. They represent the two opposing forces within consciousness.",
        "हाँ। देवता और असुर सौतेले भाई हैं, दोनों के पिता ऋषि कश्यप हैं। वे चेतना के भीतर दो विरोधी शक्तियों का प्रतिनिधित्व करते हैं।"
    ),
    QuizQuestion(
        263, "Moksha / मोक्ष",
        "Do Asuras get liberation?",
        "क्या असुरों को मुक्ति मिलती है?",
        "Yes. Great devotees born in Asura families (like Prahlada and Bali) attained the highest state. Even enemies killed by God get liberation.",
        "हाँ। असुर कुलों में जन्मे महान भक्त (जैसे प्रह्लाद और बलि) ने सर्वोच्च पद प्राप्त किया। यहाँ तक कि ईश्वर के हाथों मारे गए शत्रुओं को भी मुक्ति मिलती है।"
    ),
    QuizQuestion(
        264, "Symbolism / प्रतीकवाद",
        "Are Rakshasas symbolic?",
        "क्या राक्षस प्रतीकात्मक हैं?",
        "They symbolize the greed, anger, and violence hidden in the human psyche. Ravana represents the intellectual ego that misuses knowledge.",
        "वे मानव मन में छिपे लोभ, क्रोध और हिंसा के प्रतीक हैं। रावण उस बौद्धिक अहंकार का प्रतिनिधित्व करता है जो ज्ञान का दुरुपयोग करता है।"
    ),
    QuizQuestion(
        265, "Cosmic Order / ऋत",
        "Are demons necessary?",
        "क्या राक्षस आवश्यक हैं?",
        "Yes. Without the resistance provided by Asuras, the cosmic drama (Lila) cannot unfold. Resistance strengthens the hero.",
        "हाँ। असुरों द्वारा दिए गए प्रतिरोध के बिना, लौकिक नाटक (लीला) प्रकट नहीं हो सकता। प्रतिरोध नायक को मजबूत करता है।"
    ),
    QuizQuestion(
        266, "Philosophy / दर्शन",
        "Is evil functional?",
        "क्या बुराई कार्यात्मक है?",
        "Yes. In the cosmic design, 'evil' challenges 'good' to rise to its full potential. It forces the restoration of Dharma.",
        "हाँ। लौकिक रचना में, 'बुराई' 'अच्छाई' को उसकी पूर्ण क्षमता तक बढ़ने की चुनौती देती है। यह धर्म की पुनर्स्थापना को अनिवार्य बनाती है।"
    ),
    QuizQuestion(
        267, "Mythology / पौराणिक कथा",
        "Are Jay and Vijay cursed or chosen?",
        "जय और विजय श्रापित हैं या चुने हुए?",
        "They were cursed by the Kumaras, but it was sanctioned by Vishnu to fulfill His desire to fight (Veera Rasa). They are His gatekeepers.",
        "उन्हें कुमारों ने श्राप दिया था, लेकिन यह विष्णु द्वारा लड़ने की इच्छा (वीर रस) को पूरा करने के लिए स्वीकृत था। वे उनके द्वारपाल हैं।"
    ),
    QuizQuestion(
        268, "Rebirth / पुनर्जन्म",
        "Why did they choose enemy births?",
        "उन्होंने शत्रु योनि क्यों चुनी?",
        "Because 3 births as enemies (intense hatred) would reunite them with God faster than 7 births as devotees. Intensity (focus) matters.",
        "क्योंकि भक्तों के रूप में 7 जन्मों की तुलना में शत्रुओं के रूप में 3 जन्म (तीव्र घृणा) उन्हें ईश्वर के साथ जल्दी मिला देंगे। तीव्रता (एकाग्रता) मायने रखती है।"
    ),
    QuizQuestion(
        269, "Avatars / अवतार",
        "Is opposition necessary for Avatar?",
        "क्या अवतार के लिए विरोध आवश्यक है?",
        "Yes. An Avatar descends to destroy miscreants (Vinashaya Cha Dushkritam). Without a Ravana, there is no need for a Rama.",
        "हाँ। अवतार दुष्टों का विनाश करने के लिए अवतरित होता है (विनाशाय च दुष्कृताम्)। रावण के बिना राम की कोई आवश्यकता नहीं है।"
    ),
    QuizQuestion(
        270, "Dharma / धर्म",
        "Is conflict required for Dharma?",
        "क्या धर्म के लिए संघर्ष आवश्यक है?",
        "Dharma is often established through conflict (Dharma-Yuddha) when Adharma refuses to yield. Peace is the goal, but sometimes war is the path.",
        "जब अधर्म झुकने से इनकार करता है, तो अक्सर संघर्ष (धर्म-युद्ध) के माध्यम से धर्म की स्थापना होती है। शांति लक्ष्य है, लेकिन कभी-कभी युद्ध ही मार्ग होता है।"
    ),

    // --- 271 to 280: Internalizing the Deities ---
    QuizQuestion(
        271, "Peace / शांति",
        "Can peace exist without conflict?",
        "क्या संघर्ष के बिना शांति हो सकती है?",
        "True peace (Shanti) transcends conflict. It is not the absence of war, but the presence of inner balance amidst chaos.",
        "सच्ची शांति संघर्ष से परे है। यह युद्ध की अनुपस्थिति नहीं, बल्कि अराजकता के बीच आंतरिक संतुलन की उपस्थिति है।"
    ),
    QuizQuestion(
        272, "Symbolism / प्रतीकवाद",
        "Are Devas and Asuras psychological?",
        "क्या देवता और असुर मनोवैज्ञानिक हैं?",
        "Yes. In the Vedas, Devas are the senses illuminated by light (Knowledge), and Asuras are the senses clouded by darkness (Ignorance).",
        "हाँ। वेदों में, देवता प्रकाश (ज्ञान) द्वारा प्रकाशित इंद्रियाँ हैं, और असुर अंधकार (अज्ञान) से आच्छादित इंद्रियाँ हैं।"
    ),
    QuizQuestion(
        273, "Symbolism / प्रतीकवाद",
        "Is Indra symbolic of ego?",
        "क्या इंद्र अहंकार के प्रतीक हैं?",
        "Yes. 'Indra' relates to 'Indriyas' (Senses). He is the King of the Mind. When the mind is arrogant, Indra is shown as insecure.",
        "हाँ। 'इंद्र' का संबंध 'इंद्रियों' से है। वे मन के राजा हैं। जब मन अहंकारी होता है, तो इंद्र को असुरक्षित दिखाया जाता है।"
    ),
    QuizQuestion(
        274, "Symbolism / प्रतीकवाद",
        "Is Agni consciousness?",
        "क्या अग्नि चेतना है?",
        "Agni represents the fire of Will and Aspiration that carries our prayers (Ghee) to the Higher Truth (God).",
        "अग्नि इच्छाशक्ति और आकांक्षा की आग का प्रतिनिधित्व करती है जो हमारी प्रार्थनाओं (घी) को उच्च सत्य (ईश्वर) तक ले जाती है।"
    ),
    QuizQuestion(
        275, "Symbolism / प्रतीकवाद",
        "Is Varuna moral law?",
        "क्या वरुण नैतिक नियम हैं?",
        "Varuna is the Lord of Vastness and the keeper of 'Rta' (Cosmic Order). He binds those who violate the law with his noose.",
        "वरुण विशालता के स्वामी और 'ऋत' (लौकिक व्यवस्था) के रक्षक हैं। वे कानून का उल्लंघन करने वालों को अपने पाश से बांधते हैं।"
    ),
    QuizQuestion(
        276, "Symbolism / प्रतीकवाद",
        "Is Surya awareness?",
        "क्या सूर्य जागरूकता है?",
        "Yes. The Sun (Surya) represents the Atman (Soul) or the Eye of Wisdom that dispels the darkness of ignorance.",
        "हाँ। सूर्य (सूर्य) आत्मा या ज्ञान के नेत्र का प्रतिनिधित्व करता है जो अज्ञान के अंधकार को दूर करता है।"
    ),
    QuizQuestion(
        277, "Perspective / दृष्टिकोण",
        "Are gods inner faculties?",
        "क्या देवता आंतरिक वृत्तियाँ हैं?",
        "This is the 'Adhyatmik' (Spiritual) view. Each god corresponds to a function in the body/mind (e.g., Sun = Eye, Moon = Mind).",
        "यह 'आध्यात्मिक' दृष्टिकोण है। प्रत्येक देवता शरीर/मन में एक कार्य से मेल खाता है (जैसे, सूर्य = नेत्र, चंद्रमा = मन)।"
    ),
    QuizQuestion(
        278, "Scripture / शास्त्र",
        "Are stories metaphors?",
        "क्या कहानियाँ रूपक हैं?",
        "Puranic stories are metaphors for inner truths, but they are also recorded as literal events in different cosmic cycles (Kalpa Bheda).",
        "पौराणिक कथाएँ आंतरिक सत्यों के लिए रूपक हैं, लेकिन उन्हें विभिन्न लौकिक चक्रों (कल्प भेद) में शाब्दिक घटनाओं के रूप में भी दर्ज किया गया है।"
    ),
    QuizQuestion(
        279, "Perspective / दृष्टिकोण",
        "Are gods external beings?",
        "क्या देवता बाहरी प्राणी हैं?",
        "This is the 'Adhidaivik' (Celestial) view. Just as humans exist, higher beings exist in subtle dimensions with their own hierarchies.",
        "यह 'आधिदैविक' (दिव्य) दृष्टिकोण है। जैसे मनुष्य मौजूद हैं, वैसे ही उच्च प्राणी अपने स्वयं के पदानुक्रम के साथ सूक्ष्म आयामों में मौजूद हैं।"
    ),
    QuizQuestion(
        280, "Truth / सत्य",
        "Can both be true?",
        "क्या दोनों सत्य हो सकते हैं?",
        "Yes. Sanatana Dharma is multi-dimensional. The same reality is an energy inside you, a deity in heaven, and a principle in the universe.",
        "हाँ। सनातन धर्म बहुआयामी है। एक ही वास्तविकता आपके भीतर एक ऊर्जा है, स्वर्ग में एक देवता है, और ब्रह्मांड में एक सिद्धांत है।"
    ),

    // --- 281 to 290: Worship, Idols & Temples ---
    QuizQuestion(
        281, "Temples / मंदिर",
        "Are temples energy centers?",
        "क्या मंदिर ऊर्जा केंद्र हैं?",
        "Yes. Ancient temples were built according to Agama Shastras to concentrate cosmic energy (Prana) through geometry and mantra.",
        "हाँ। प्राचीन मंदिरों का निर्माण आगम शास्त्रों के अनुसार ज्यामिति और मंत्र के माध्यम से लौकिक ऊर्जा (प्राण) को केंद्रित करने के लिए किया गया था।"
    ),
    QuizQuestion(
        282, "Worship / पूजा",
        "Is idol worship symbolic?",
        "क्या मूर्ति पूजा प्रतीकात्मक है?",
        "It is not 'idol' worship but 'Murti' worship. It is the worship of the Formless *through* the Form. The image is a portal, not the end.",
        "यह 'बुत' पूजा नहीं बल्कि 'मूर्ति' पूजा है। यह रूप के *माध्यम* से निराकार की पूजा है। छवि एक द्वार है, अंत नहीं।"
    ),
    QuizQuestion(
        283, "Worship / पूजा",
        "Does God reside in the idol?",
        "क्या ईश्वर मूर्ति में निवास करते हैं?",
        "Through the ritual of 'Prana Pratishtha' (Invoking Life), the subtle presence of the Deity is invited into the physical form for worship.",
        " 'प्राण प्रतिष्ठा' (जीवन का आह्वान) के अनुष्ठान के माध्यम से, देवता की सूक्ष्म उपस्थिति को पूजा के लिए भौतिक रूप में आमंत्रित किया जाता है।"
    ),
    QuizQuestion(
        284, "Bhakti / भक्ति",
        "Is devotion emotional or spiritual?",
        "क्या भक्ति भावनात्मक है या आध्यात्मिक?",
        "It starts as emotion (Bhavana) but matures into a spiritual state where the devotee sees nothing but the Beloved (God) everywhere.",
        "यह भावना (भावना) के रूप में शुरू होती है लेकिन एक आध्यात्मिक अवस्था में परिपक्व होती है जहाँ भक्त को हर जगह अपने प्रियतम (ईश्वर) के अलावा कुछ नहीं दिखता।"
    ),
    QuizQuestion(
        285, "Yoga / योग",
        "Is Bhakti superior to Jnana?",
        "क्या भक्ति ज्ञान से श्रेष्ठ है?",
        "For the majority, yes, because it is easier and safer. But ultimately, Bhakti and Jnana merge. You love what you know; you know what you love.",
        "बहुमत के लिए, हाँ, क्योंकि यह आसान और सुरक्षित है। लेकिन अंततः, भक्ति और ज्ञान मिल जाते हैं। आप उसी से प्रेम करते हैं जिसे आप जानते हैं; आप उसे ही जानते हैं जिससे आप प्रेम करते हैं।"
    ),
    QuizQuestion(
        286, "Yoga / योग",
        "Is Jnana superior to Bhakti?",
        "क्या ज्ञान भक्ति से श्रेष्ठ है?",
        "Jnana is direct but difficult (razor's edge). Krishna says in the Gita that the Jnani is very dear to Him, but the path of unmanifest is hard.",
        "ज्ञान प्रत्यक्ष है लेकिन कठिन (तलवार की धार) है। कृष्ण गीता में कहते हैं कि ज्ञानी उन्हें बहुत प्रिय है, लेकिन अव्यक्त का मार्ग कठिन है।"
    ),
    QuizQuestion(
        287, "Yoga / योग",
        "Is Karma superior?",
        "क्या कर्म श्रेष्ठ है?",
        "Karma Yoga is the foundation. Without selfless action to purify the heart, neither Bhakti nor Jnana can stand firm.",
        "कर्म योग नींव है। हृदय को शुद्ध करने के लिए निस्वार्थ कर्म के बिना, न तो भक्ति और न ही ज्ञान दृढ़ रह सकता है।"
    ),
    QuizQuestion(
        288, "Yoga / योग",
        "Are paths equal?",
        "क्या सभी मार्ग समान हैं?",
        "They lead to the same destination (Moksha) but differ in method. They are meant for different temperaments (Active, Emotional, Intellectual).",
        "वे एक ही गंतव्य (मोक्ष) की ओर ले जाते हैं लेकिन विधि में भिन्न हैं। वे विभिन्न स्वभावों (सक्रिय, भावनात्मक, बौद्धिक) के लिए बने हैं।"
    ),
    QuizQuestion(
        289, "Bhakti / भक्ति",
        "Does God prefer devotion?",
        "क्या ईश्वर भक्ति पसंद करते हैं?",
        "God is neutral, but He responds to love. Krishna says, 'I am conquered only by love, not by study or austerity.'",
        "ईश्वर तटस्थ हैं, लेकिन वे प्रेम का उत्तर देते हैं। कृष्ण कहते हैं, 'मैं केवल प्रेम से जीता जा सकता हूँ, अध्ययन या तपस्या से नहीं।'"
    ),
    QuizQuestion(
        290, "Justice / न्याय",
        "Does God judge?",
        "क्या ईश्वर न्याय करते हैं?",
        "God does not sit as a judge. He established the Law of Karma which automatically judges and delivers results, like gravity.",
        "ईश्वर न्यायाधीश के रूप में नहीं बैठते। उन्होंने कर्म का नियम स्थापित किया जो गुरुत्वाकर्षण की तरह स्वचालित रूप से न्याय करता है और परिणाम देता है।"
    ),

    // --- 291 to 300: Grace & Form ---
    QuizQuestion(
        291, "Grace / कृपा",
        "Is grace arbitrary?",
        "क्या कृपा मनमानी है?",
        "No. Grace (Kripa) is always raining down. Effort is required only to open the umbrella of the heart to receive it.",
        "नहीं। कृपा हमेशा बरस रही है। इसे प्राप्त करने के लिए हृदय का छाता खोलने के लिए केवल प्रयास की आवश्यकता होती है।"
    ),
    QuizQuestion(
        292, "Grace / कृपा",
        "Is grace earned?",
        "क्या कृपा अर्जित की जाती है?",
        "It is a paradox. You strive to become worthy, but the final realization comes only when the ego surrenders and acknowledges it is all Grace.",
        "यह एक विरोधाभास है। आप योग्य बनने का प्रयास करते हैं, लेकिन अंतिम साक्षात्कार तभी होता है जब अहंकार आत्मसमर्पण करता है और स्वीकार करता है कि यह सब कृपा है।"
    ),
    QuizQuestion(
        293, "Grace / कृपा",
        "Is grace inevitable?",
        "क्या कृपा अपरिहार्य है?",
        "Yes. God is the eternal parent. Eventually, He draws all souls back to Himself. No soul is lost forever.",
        "हाँ। ईश्वर शाश्वत माता-पिता हैं। अंततः, वे सभी आत्माओं को वापस अपनी ओर खींचते हैं। कोई भी आत्मा हमेशा के लिए नहीं खोती है।"
    ),
    QuizQuestion(
        294, "Karma / कर्म",
        "Does surrender override karma?",
        "क्या समर्पण कर्म को खत्म कर देता है?",
        "Yes. Krishna promises, 'Abandon all dharmas and surrender to Me; I will release you from all sins (karma).' Pure love burns karma.",
        "हाँ। कृष्ण वादा करते हैं, 'सभी धर्मों को त्याग दो और मेरी शरण में आ जाओ; मैं तुम्हें सभी पापों (कर्म) से मुक्त कर दूँगा।' शुद्ध प्रेम कर्म को जला देता है।"
    ),
    QuizQuestion(
        295, "Theology / धर्मशास्त्र",
        "Is God personal or impersonal?",
        "क्या ईश्वर साकार हैं या निराकार?",
        "Both. He is the Impersonal Brahman (Electricity) and the Personal Bhagavan (Light in the bulb).",
        "दोनों। वे निराकार ब्रह्म (बिजली) और साकार भगवान (बल्ब में प्रकाश) हैं।"
    ),
    QuizQuestion(
        296, "Theology / धर्मशास्त्र",
        "Can God be formless and formed?",
        "क्या ईश्वर निराकार और साकार हो सकते हैं?",
        "Yes. Water is formless, but it becomes ice (form) when cooled. Similarly, the Formless God takes form for the sake of the devotee's love.",
        "हाँ। पानी निराकार है, लेकिन ठंडा होने पर यह बर्फ (रूप) बन जाता है। उसी तरह, निराकार ईश्वर भक्त के प्रेम के लिए रूप धारण करते हैं।"
    ),
    QuizQuestion(
        297, "Philosophy / दर्शन",
        "Is Saguna lower than Nirguna?",
        "क्या सगुण निर्गुण से निम्न है?",
        "No. They are two sides of the same coin. Knowing the fire (Nirguna) and enjoying its warmth (Saguna) are both valid realizations.",
        "नहीं। वे एक ही सिक्के के दो पहलू हैं। आग को जानना (निर्गुण) और उसकी गर्मी का आनंद लेना (सगुण) दोनों ही मान्य साक्षात्कार हैं।"
    ),
    QuizQuestion(
        298, "Philosophy / दर्शन",
        "Is Nirguna inaccessible?",
        "क्या निर्गुण अगम्य है?",
        "It is inaccessible to the mind/senses, but it is the very nature of your Self (Atman). You are That.",
        "यह मन/इंद्रियों के लिए अगम्य है, लेकिन यह आपकी आत्मा का स्वभाव ही है। तुम वही हो।"
    ),
    QuizQuestion(
        299, "Bhakti / भक्ति",
        "Is form a compassion?",
        "क्या रूप करुणा है?",
        "Yes. Because humans have bodies, it is difficult to love void. God takes form (Rama, Krishna) to make it easy for us to love Him.",
        "हाँ। चूँकि मनुष्यों के पास शरीर है, इसलिए शून्य से प्रेम करना कठिन है। ईश्वर रूप (राम, कृष्ण) धारण करते हैं ताकि हम उनसे आसानी से प्रेम कर सकें।"
    ),
    QuizQuestion(
        300, "Polytheism / बहुदेववाद",
        "Why many gods?",
        "इतने सारे देवता क्यों?",
        "They are not many Gods, but many facets of the One God. Just as one person is a father, son, and boss, the One Reality plays many roles.",
        "वे कई ईश्वर नहीं हैं, बल्कि एक ही ईश्वर के कई पहलू हैं। जैसे एक व्यक्ति पिता, पुत्र और बॉस होता है, वैसे ही एक वास्तविकता कई भूमिकाएँ निभाती है।"
    ),
    // --- 301 to 310: Daily Life vs. God (Practical Spirituality) ---
    QuizQuestion(
        301, "Free Will / स्वतंत्र इच्छा",
        "If God controls everything, why effort?",
        "यदि ईश्वर सब कुछ नियंत्रित करते हैं, तो प्रयास क्यों?",
        "God provides the energy and the field (Kshetra), but the direction of the will is yours. Farming requires rain (God), but you must plough the field (Effort).",
        "ईश्वर ऊर्जा और क्षेत्र (क्षेत्र) प्रदान करते हैं, लेकिन इच्छा की दिशा आपकी है। खेती के लिए बारिश (ईश्वर) की आवश्यकता होती है, लेकिन खेत (प्रयास) आपको जोतना होगा।"
    ),
    QuizQuestion(
        302, "Destiny / भाग्य",
        "If everything is destiny, why work?",
        "यदि सब कुछ भाग्य है, तो काम क्यों करें?",
        "Destiny (Prarabdha) is your past karma returning. Effort (Purushartha) is your present karma being created. Your current effort shapes your future destiny.",
        "भाग्य (प्रारब्ध) आपका पिछला कर्म है जो लौट रहा है। प्रयास (पुरुषार्थ) आपका वर्तमान कर्म है जो बनाया जा रहा है। आपका वर्तमान प्रयास आपके भविष्य के भाग्य को आकार देता है।"
    ),
    QuizQuestion(
        303, "Prayer / प्रार्थना",
        "If everything is karma, why pray?",
        "यदि सब कुछ कर्म है, तो प्रार्थना क्यों?",
        "Prayer creates powerful new positive karma. It also changes your internal attitude, giving you the strength to bear the results of past karma with grace.",
        "प्रार्थना शक्तिशाली नया सकारात्मक कर्म बनाती है। यह आपके आंतरिक दृष्टिकोण को भी बदलती है, जिससे आपको पिछले कर्मों के परिणामों को कृपा के साथ सहन करने की शक्ति मिलती है।"
    ),
    QuizQuestion(
        304, "Omniscience / सर्वज्ञता",
        "If God knows future, why test us?",
        "यदि ईश्वर भविष्य जानते हैं, तो हमारी परीक्षा क्यों लेते हैं?",
        "The test is not for God to know your level, but for YOU to know your own level. Hardships reveal our hidden strengths and weaknesses to ourselves.",
        "परीक्षा ईश्वर के लिए नहीं है कि वे आपका स्तर जानें, बल्कि आपके लिए है कि आप अपना स्तर जानें। कठिनाइयाँ हमारी छिपी हुई शक्तियों और कमजोरियों को हमारे सामने प्रकट करती हैं।"
    ),
    QuizQuestion(
        305, "Suffering / दुख",
        "If God is loving, why suffering?",
        "यदि ईश्वर प्रेममय है, तो दुख क्यों?",
        "Suffering is not given by God but by our own choices (Karma). God is the impartial support that allows us to learn from our mistakes through consequence.",
        "दुख ईश्वर द्वारा नहीं बल्कि हमारी अपनी पसंद (कर्म) द्वारा दिया जाता है। ईश्वर वह निष्पक्ष आधार है जो हमें परिणामों के माध्यम से अपनी गलतियों से सीखने की अनुमति देता है।"
    ),
    QuizQuestion(
        306, "Justice / न्याय",
        "Why are people born unequal?",
        "लोग असमान क्यों पैदा होते हैं?",
        "Inequality at birth is the result of actions performed in previous lives. We enter this life exactly where we left off in the script of our journey.",
        "जन्म के समय असमानता पूर्व जन्मों में किए गए कार्यों का परिणाम है। हम इस जीवन में ठीक वहीं प्रवेश करते हैं जहाँ हमने अपनी यात्रा की पटकथा छोड़ी थी।"
    ),
    QuizQuestion(
        307, "Religion / धर्म",
        "Why are religions different?",
        "धर्म अलग-अलग क्यों हैं?",
        "Truth is One; paths are many (Ekam Sat Vipra Bahudha Vadanti). Religions differ to suit the varied cultures, times, and temperaments of humanity.",
        "सत्य एक है; मार्ग अनेक हैं (एकम सत विप्रा बहुधा वदन्ति)। मानवता की विभिन्न संस्कृतियों, समय और स्वभाव के अनुकूल होने के लिए धर्म भिन्न होते हैं।"
    ),
    QuizQuestion(
        308, "Faith / आस्था",
        "Why can't we see God?",
        "हम ईश्वर को क्यों नहीं देख सकते?",
        "Because we use the wrong instrument. Eyes see matter; only the inner eye (Wisdom/Love) sees Spirit. You cannot see the signal, but the radio can play it.",
        "क्योंकि हम गलत उपकरण का उपयोग करते हैं। आँखें पदार्थ देखती हैं; केवल आंतरिक नेत्र (ज्ञान/प्रेम) ही आत्मा को देखते हैं। आप सिग्नल नहीं देख सकते, लेकिन रेडियो उसे बजा सकता है।"
    ),
    QuizQuestion(
        309, "Worship / पूजा",
        "If God is everywhere, why temples?",
        "यदि ईश्वर सर्वत्र है, तो मंदिर क्यों?",
        "Air is everywhere, but you feel it near a fan. God is everywhere, but His presence is concentrated and easily felt in the consecrated atmosphere of a temple.",
        "हवा हर जगह है, लेकिन आप इसे पंखे के पास महसूस करते हैं। ईश्वर सर्वत्र है, लेकिन उसकी उपस्थिति मंदिर के प्रतिष्ठित वातावरण में केंद्रित और आसानी से महसूस की जाती है।"
    ),
    QuizQuestion(
        310, "Sadhana / साधना",
        "Why worship externally?",
        "बाहरी पूजा क्यों?",
        "External worship (Puja) trains the mind to focus. It creates a tangible relationship with the Divine, eventually leading to internal realization.",
        "बाहरी पूजा मन को एकाग्र करने के लिए प्रशिक्षित करती है। यह ईश्वर के साथ एक ठोस संबंध बनाती है, जो अंततः आंतरिक साक्षात्कार की ओर ले जाती है।"
    ),

    // --- 311 to 320: Suffering, Evil & Pain (Theodicy) ---
    QuizQuestion(
        311, "Karma / कर्म",
        "Why do good people suffer?",
        "अच्छे लोग क्यों पीड़ित होते हैं?",
        "They are exhausting the bad karma of past lives. Their current goodness guarantees a bright future, but the debt of the past must be paid.",
        "वे पिछले जन्मों के बुरे कर्मों को समाप्त कर रहे हैं। उनकी वर्तमान अच्छाई उज्ज्वल भविष्य की गारंटी देती है, लेकिन अतीत का कर्ज चुकाना ही होगा।"
    ),
    QuizQuestion(
        312, "Justice / न्याय",
        "Why do criminals live peacefully?",
        "अपराधी शांति से क्यों रहते हैं?",
        "They are enjoying the good karma of their past lives. Once that 'bank balance' is exhausted, the reaction to their current crimes will strike.",
        "वे अपने पिछले जन्मों के अच्छे कर्मों का आनंद ले रहे हैं। एक बार जब वह 'बैंक बैलेंस' समाप्त हो जाएगा, तो उनके वर्तमान अपराधों की प्रतिक्रिया प्रहार करेगी।"
    ),
    QuizQuestion(
        313, "Karma / कर्म",
        "Why are children born sick?",
        "बच्चे बीमार क्यों पैदा होते हैं?",
        "The soul carries its karmic baggage. The infant body is new, but the soul is ancient. It is resolving unfinished karma from a previous embodiment.",
        "आत्मा अपना कार्मिक बोझ ढोती है। शिशु का शरीर नया है, लेकिन आत्मा प्राचीन है। यह पिछले जन्म के अधूरे कर्मों का समाधान कर रही है।"
    ),
    QuizQuestion(
        314, "Nature / प्रकृति",
        "Why do natural disasters kill innocents?",
        "प्राकृतिक आपदाएं निर्दोषों को क्यों मारती हैं?",
        "This is 'Samashti Karma' (Collective Karma). Groups of souls with similar karmic debts are brought together by nature to face a shared destiny.",
        "यह 'समष्टि कर्म' (सामूहिक कर्म) है। समान कार्मिक ऋण वाली आत्माओं के समूहों को प्रकृति द्वारा एक साझा भाग्य का सामना करने के लिए एक साथ लाया जाता है।"
    ),
    QuizQuestion(
        315, "Violence / हिंसा",
        "Why does terrorism exist?",
        "आतंकवाद क्यों मौजूद है?",
        "It is the extreme manifestation of 'Tamas' (darkness) and ego. It shows how distorted the human mind becomes when disconnected from Dharma and Unity.",
        "यह 'तमस' (अंधकार) और अहंकार की चरम अभिव्यक्ति है। यह दिखाता है कि धर्म और एकता से कट जाने पर मानव मन कितना विकृत हो जाता है।"
    ),
    QuizQuestion(
        316, "Society / समाज",
        "Why does rape exist?",
        "बलात्कार क्यों होता है?",
        "It is the grossest abuse of free will and sexual energy. It reflects the deep spiritual sickness of a society that objectifies bodies instead of respecting souls.",
        "यह स्वतंत्र इच्छा और यौन ऊर्जा का सबसे घृणित दुरुपयोग है। यह उस समाज की गहरी आध्यात्मिक बीमारी को दर्शाता है जो आत्माओं का सम्मान करने के बजाय शरीरों को वस्तु मानता है।"
    ),
    QuizQuestion(
        317, "Power / शक्ति",
        "Why doesn't God stop evil instantly?",
        "ईश्वर बुराई को तुरंत क्यों नहीं रोकते?",
        "Because He respects Free Will. If He stopped every wrong action instantly, humans would be robots, not conscious beings capable of moral growth.",
        "क्योंकि वे स्वतंत्र इच्छा का सम्मान करते हैं। यदि वे हर गलत काम को तुरंत रोक देते, तो मनुष्य रोबोट होते, नैतिक विकास में सक्षम चेतन प्राणी नहीं।"
    ),
    QuizQuestion(
        318, "Karma / कर्म",
        "Is suffering punishment?",
        "क्या दुख सजा है?",
        "No, it is consequence and purification. Like fire purifies gold, suffering burns away the impurities of arrogance and attachment.",
        "नहीं, यह परिणाम और शुद्धि है। जैसे आग सोने को शुद्ध करती है, वैसे ही दुख अहंकार और मोह की अशुद्धियों को जला देता है।"
    ),
    QuizQuestion(
        319, "Karma / कर्म",
        "Why suffer despite good deeds?",
        "अच्छे कर्मों के बावजूद दुख क्यों?",
        "Good deeds take time to fructify, like planting a tree. You are currently eating the bitter fruit of a past harvest while planting sweet seeds for tomorrow.",
        "अच्छे कर्मों को फलने-फूलने में समय लगता है, जैसे पेड़ लगाना। आप वर्तमान में पिछली फसल का कड़वा फल खा रहे हैं जबकि कल के लिए मीठे बीज बो रहे हैं।"
    ),
    QuizQuestion(
        320, "Compassion / करुणा",
        "Does God feel pain?",
        "क्या ईश्वर दर्द महसूस करते हैं?",
        "As the Indweller (Antaryami), He experiences everything we feel. He is not indifferent; He is the witness who shares our burden.",
        "अंतर्यामी के रूप में, वे वह सब अनुभव करते हैं जो हम महसूस करते हैं। वे उदासीन नहीं हैं; वे साक्षी हैं जो हमारे बोझ को साझा करते हैं।"
    ),

    // --- 321 to 330: Mind, Ego & Psychology ---
    QuizQuestion(
        321, "Mind / मन",
        "Why is the mind never satisfied?",
        "मन कभी संतुष्ट क्यों नहीं होता?",
        "Because the mind is finite, but it seeks the Infinite (Ananda). It tries to fill a bottomless hole with limited objects, which never works.",
        "क्योंकि मन सीमित है, लेकिन वह अनंत (आनंद) की तलाश करता है। वह सीमित वस्तुओं से एक अथाह गड्ढे को भरने की कोशिश करता है, जो कभी सफल नहीं होता।"
    ),
    QuizQuestion(
        322, "Desire / इच्छा",
        "Why does desire never end?",
        "इच्छा कभी समाप्त क्यों नहीं होती?",
        "Desire is like fire; adding fuel (objects) only makes it burn brighter. It ends only when turned inward toward the Self.",
        "इच्छा आग की तरह है; ईंधन (वस्तुएं) डालने से यह और तेज जलती है। यह तभी समाप्त होती है जब इसे भीतर आत्मा की ओर मोड़ा जाता है।"
    ),
    QuizQuestion(
        323, "Ego / अहंकार",
        "Why is ego difficult to remove?",
        "अहंकार को हटाना मुश्किल क्यों है?",
        "Because the ego is the 'remover' trying to remove itself. You cannot lift the chair you are sitting on. Only witnessing dissolves it.",
        "क्योंकि अहंकार ही वह 'हटाने वाला' है जो खुद को हटाने की कोशिश कर रहा है। आप जिस कुर्सी पर बैठे हैं उसे नहीं उठा सकते। केवल साक्षी भाव ही इसे विलीन करता है।"
    ),
    QuizQuestion(
        324, "Wisdom / ज्ञान",
        "Why does knowledge not remove pain?",
        "ज्ञान दर्द को दूर क्यों नहीं करता?",
        "Intellectual knowledge is not enough. Knowing 'fire burns' is different from not putting your hand in it. Realization (Anubhuti) removes suffering, not mere information.",
        "बौद्धिक ज्ञान पर्याप्त नहीं है। यह जानना कि 'आग जलाती है', इसमें हाथ न डालने से अलग है। अनुभव (अनुभूति) दुख को दूर करता है, केवल जानकारी नहीं।"
    ),
    QuizQuestion(
        325, "Fear / भय",
        "Why do people fear death?",
        "लोग मौत से क्यों डरते हैं?",
        "Because of the mistaken belief that 'I am the body'. If I am the body, death is the end. The soul knows it is immortal, but the ego fears its own dissolution.",
        "इस गलत धारणा के कारण कि 'मैं शरीर हूँ'। यदि मैं शरीर हूँ, तो मृत्यु अंत है। आत्मा जानती है कि वह अमर है, लेकिन अहंकार अपने विलीन होने से डरता है।"
    ),
    QuizQuestion(
        326, "Identity / पहचान",
        "Why cling to identity?",
        "पहचान से क्यों चिपके रहते हैं?",
        "Because without identity (Ego), we feel like 'nothing'. We fear the void. We don't realize that being 'No-thing' is being Everything.",
        "क्योंकि पहचान (अहंकार) के बिना, हम 'कुछ नहीं' जैसा महसूस करते हैं। हम शून्यता से डरते हैं। हमें यह एहसास नहीं है कि 'शून्य' होना ही 'सब कुछ' होना है।"
    ),
    QuizQuestion(
        327, "Psychology / मनोविज्ञान",
        "Why seek validation?",
        "सत्यापन (Validation) क्यों चाहते हैं?",
        "Because we have forgotten our inner fullness (Purnata). We beg for love from outside because we stopped seeing the ocean of love inside.",
        "क्योंकि हम अपनी आंतरिक पूर्णता को भूल गए हैं। हम बाहर से प्यार की भीख मांगते हैं क्योंकि हमने भीतर के प्रेम के सागर को देखना बंद कर दिया है।"
    ),
    QuizQuestion(
        328, "Suffering / दुख",
        "Why does comparison cause pain?",
        "तुलना से दर्द क्यों होता है?",
        "Comparison is the act of rejecting who you are. It insults the unique expression of the Divine that is 'You'.",
        "तुलना स्वयं को अस्वीकार करने का कार्य है। यह ईश्वर की उस अनूठी अभिव्यक्ति का अपमान है जो 'आप' हैं।"
    ),
    QuizQuestion(
        329, "Attachment / मोह",
        "Why does attachment cause pain?",
        "मोह से दर्द क्यों होता है?",
        "Because you are holding onto something that is by nature transient. Trying to hold flowing water in a clenched fist creates tension.",
        "क्योंकि आप किसी ऐसी चीज को पकड़े हुए हैं जो स्वभाव से नश्वर है। बहते पानी को मुट्ठी में बंद करने की कोशिश तनाव पैदा करती है।"
    ),
    QuizQuestion(
        330, "Surrender / समर्पण",
        "Why is letting go difficult?",
        "छोड़ना मुश्किल क्यों है?",
        "Because we trust our limited control more than the Infinite Intelligence of God. Letting go feels like falling, until you realize you are being carried.",
        "क्योंकि हम ईश्वर की अनंत बुद्धिमत्ता से अधिक अपने सीमित नियंत्रण पर भरोसा करते हैं। छोड़ना गिरने जैसा लगता है, जब तक कि आप यह महसूस न करें कि आपको संभाला जा रहा है।"
    ),

    // --- 331 to 340: Spiritual Practice & Confusion ---
    QuizQuestion(
        331, "Paths / मार्ग",
        "Which path is correct?",
        "कौन सा मार्ग सही है?",
        "The one that suits your temperament. If you are emotional, Bhakti; intellectual, Jnana; active, Karma; mystical, Yoga. All lead to the summit.",
        "वह जो आपके स्वभाव के अनुकूल हो। यदि आप भावुक हैं, तो भक्ति; बौद्धिक हैं, तो ज्ञान; सक्रिय हैं, तो कर्म; रहस्यवादी हैं, तो योग। सभी शिखर की ओर ले जाते हैं।"
    ),
    QuizQuestion(
        332, "Sadhana / साधना",
        "Can I follow multiple paths?",
        "क्या मैं कई मार्गों का पालन कर सकता हूँ?",
        "Yes, they are complementary. Shankara (Jnana) wrote devotional hymns. Arjuna (Karma) was a devotee. Integration (Yoga) is the key.",
        "हाँ, वे पूरक हैं। शंकर (ज्ञान) ने भक्ति भजन लिखे। अर्जुन (कर्म) एक भक्त थे। एकीकरण (योग) ही कुंजी है।"
    ),
    QuizQuestion(
        333, "Meditation / ध्यान",
        "Is meditation necessary?",
        "क्या ध्यान आवश्यक है?",
        "Some form of turning inward is necessary. Whether through prayer, inquiry, or silence, you must disconnect from noise to connect with Truth.",
        "अंतर्मुखी होने का कोई न कोई रूप आवश्यक है। चाहे प्रार्थना, विचार या मौन के माध्यम से, सत्य से जुड़ने के लिए आपको शोर से कटना होगा।"
    ),
    QuizQuestion(
        334, "Awakening / जागरण",
        "Why do few awaken?",
        "कम लोग क्यों जागते हैं?",
        "Because most are comfortable in the dream. Awakening requires a burning desire (Mumukshutva) that is stronger than the desire for worldly pleasure.",
        "क्योंकि अधिकांश लोग सपने में ही सहज हैं। जागृति के लिए एक ज्वलंत इच्छा (मुमुक्षुत्व) की आवश्यकता होती है जो सांसारिक सुख की इच्छा से अधिक प्रबल हो।"
    ),
    QuizQuestion(
        335, "Mantra / मंत्र",
        "Is mantra just psychology?",
        "क्या मंत्र केवल मनोविज्ञान है?",
        "No. Mantras are sound formulas that carry specific energies. While they have a psychological calming effect, their vibration physically alters consciousness.",
        "नहीं। मंत्र ध्वनि सूत्र हैं जो विशिष्ट ऊर्जा वहन करते हैं। यद्यपि उनका मनोवैज्ञानिक शांत प्रभाव होता है, उनका कंपन भौतिक रूप से चेतना को बदल देता है।"
    ),
    QuizQuestion(
        336, "Guru / गुरु",
        "Is Guru necessary?",
        "क्या गुरु आवश्यक है?",
        "A map is helpful, but a guide who has walked the path is better. The Guru speeds up the journey and warns of pitfalls.",
        "नक्शा मददगार है, लेकिन एक मार्गदर्शक जिसने उस रास्ते पर यात्रा की हो, बेहतर है। गुरु यात्रा को तेज करता है और खतरों से सावधान करता है।"
    ),
    QuizQuestion(
        337, "Guru / गुरु",
        "Can one awaken without Guru?",
        "क्या बिना गुरु के जागृति हो सकती है?",
        "Yes, if one has intense purity and surrender, God Himself becomes the Guru (Jagadguru) from within. Ramana Maharshi is an example.",
        "हाँ, यदि किसी के पास तीव्र पवित्रता और समर्पण है, तो ईश्वर स्वयं भीतर से गुरु (जगद्गुरु) बन जाते हैं। रमण महर्षि इसका उदाहरण हैं।"
    ),
    QuizQuestion(
        338, "Karma / कर्म",
        "Why spiritual people suffer?",
        "आध्यात्मिक लोग क्यों पीड़ित होते हैं?",
        "Cleaning a dusty room kicks up dust. Intense sadhana accelerates karma burning, so suffering may appear to increase temporarily as it clears out.",
        "धूल भरे कमरे को साफ करने से धूल उड़ती है। तीव्र साधना कर्म जलने की प्रक्रिया को तेज करती है, इसलिए सफाई के दौरान पीड़ा अस्थायी रूप से बढ़ती हुई दिख सकती है।"
    ),
    QuizQuestion(
        339, "Saints / संत",
        "Why do saints face hardship?",
        "संतों को कठिनाइयों का सामना क्यों करना पड़ता है?",
        "They take on the sufferings of others or allow their bodies to exhaust Prarabdha Karma while their minds remain blissfully detached.",
        "वे दूसरों के कष्टों को अपने ऊपर ले लेते हैं या अपने शरीर को प्रारब्ध कर्म समाप्त करने देते हैं जबकि उनका मन आनंदपूर्वक अनासक्त रहता है।"
    ),
    QuizQuestion(
        340, "Failure / विफलता",
        "Can spiritual practice fail?",
        "क्या साधना विफल हो सकती है?",
        "Never. 'Nehabhikrama-nasho'sti' (No effort is ever lost - Gita). Even if incomplete, the merit carries over to the next life.",
        "कभी नहीं। 'नेहाभिक्रम-नाशोऽस्ति' (कोई भी प्रयास कभी व्यर्थ नहीं जाता - गीता)। भले ही अधूरा हो, पुण्य अगले जन्म में साथ जाता है।"
    ),

    // --- 341 to 350: God - Form vs Formless ---
    QuizQuestion(
        341, "Theology / धर्मशास्त्र",
        "Form or Formless?",
        "साकार या निराकार?",
        "Both are true. Ice is form; water is formless. They are the same substance. Worship whichever appeals to your heart.",
        "दोनों सत्य हैं। बर्फ साकार है; पानी निराकार है। वे एक ही पदार्थ हैं। जो आपके दिल को भाए, उसकी पूजा करें।"
    ),
    QuizQuestion(
        342, "Equality / समानता",
        "Are they equal?",
        "क्या वे समान हैं?",
        "Yes. Tulsidas said, 'There is no difference between the Personal and Impersonal'. One is reachable by love, the other by knowledge.",
        "हाँ। तुलसीदास ने कहा, 'सगुनहि अगुनहि नहिं कछु भेदा' (सगुण और निर्गुण में कोई भेद नहीं है)। एक तक प्रेम से पहुँचा जाता है, दूसरे तक ज्ञान से।"
    ),
    QuizQuestion(
        343, "Avatar / अवतार",
        "Why human form?",
        "मानव रूप क्यों?",
        "To become accessible. We are humans, so we relate best to a God who walks, talks, and feels like us, guiding us by example.",
        "सुलभ होने के लिए। हम मनुष्य हैं, इसलिए हम उस ईश्वर से सबसे अच्छा जुड़ते हैं जो हमारी तरह चलता, बोलता और महसूस करता है, और उदाहरण द्वारा हमारा मार्गदर्शन करता है।"
    ),
    QuizQuestion(
        344, "Gender / लिंग",
        "Is God Male or Female?",
        "क्या ईश्वर पुरुष है या स्त्री?",
        "God is both and neither. As Shiva, He is male; as Shakti, She is female. As Ardhanarishvara, God is the perfect union of both.",
        "ईश्वर दोनों है और कोई भी नहीं। शिव के रूप में, वे पुरुष हैं; शक्ति के रूप में, वे स्त्री हैं। अर्धनारीश्वर के रूप में, ईश्वर दोनों का पूर्ण मिलन है।"
    ),
    QuizQuestion(
        345, "Gender / लिंग",
        "Is God beyond gender?",
        "क्या ईश्वर लिंग से परे है?",
        "Yes. The Atman (Soul) and Brahman (Absolute) have no gender. Gender belongs to the body and nature (Prakriti).",
        "हाँ। आत्मा और ब्रह्म का कोई लिंग नहीं है। लिंग शरीर और प्रकृति का होता है।"
    ),
    QuizQuestion(
        346, "Names / नाम",
        "Why many names?",
        "अनेक नाम क्यों?",
        "Because God has infinite qualities. 'Krishna' means All-Attractive. 'Shiva' means Auspicious. Each name opens a different door to the Divine.",
        "क्योंकि ईश्वर के अनंत गुण हैं। 'कृष्ण' का अर्थ है सर्व-आकर्षक। 'शिव' का अर्थ है कल्याणकारी। प्रत्येक नाम ईश्वर के लिए एक अलग द्वार खोलता है।"
    ),
    QuizQuestion(
        347, "Nature / स्वरूप",
        "Personal or Impersonal?",
        "व्यक्तिगत या अव्यक्तिक?",
        "For the devotee, God is a Person (Mother, Father, Friend). For the philosopher, God is a Principle (Truth). Both relationships are valid.",
        "भक्त के लिए, ईश्वर एक व्यक्ति (माता, पिता, मित्र) है। दार्शनिक के लिए, ईश्वर एक सिद्धांत (सत्य) है। दोनों संबंध मान्य हैं।"
    ),
    QuizQuestion(
        348, "Devotion / भक्ति",
        "Does God change with devotion?",
        "क्या भक्ति से ईश्वर बदलते हैं?",
        "God is changeless, but He reciprocates. 'Ye yatha mam prapadyante' (As they surrender to Me, so I reward them). He molds Himself to your love.",
        "ईश्वर परिवर्तनशील नहीं हैं, लेकिन वे प्रतिक्रिया देते हैं। 'ये यथा मां प्रपद्यन्ते' (जो जिस भाव से मेरी शरण में आता है, मैं उसे वैसे ही भजता हूँ)। वे खुद को आपके प्रेम के अनुरूप ढाल लेते हैं।"
    ),
    QuizQuestion(
        349, "Prayer / प्रार्थना",
        "Does God respond to prayers?",
        "क्या ईश्वर प्रार्थनाओं का उत्तर देते हैं?",
        "Yes. Every thought reaches Him. The answer may be 'Yes', 'No', or 'Wait', depending on what is best for your soul's growth.",
        "हाँ। हर विचार उन तक पहुँचता है। उत्तर 'हाँ', 'नहीं', या 'प्रतीक्षा करें' हो सकता है, यह इस पर निर्भर करता है कि आपकी आत्मा के विकास के लिए क्या सबसे अच्छा है।"
    ),
    QuizQuestion(
        350, "Prayer / प्रार्थना",
        "Does God ignore prayers?",
        "क्या ईश्वर प्रार्थनाओं को अनदेखा करते हैं?",
        "Never. But sometimes silence is the answer. Or sometimes, not giving you what you want is His greatest protection.",
        "कभी नहीं। लेकिन कभी-कभी मौन ही उत्तर होता है। या कभी-कभी, आपको वह न देना जो आप चाहते हैं, उनकी सबसे बड़ी सुरक्षा है।"
    ),
    // --- 351 to 360: Cosmos & Universes ---
    QuizQuestion(
        351, "Cosmology / ब्रह्मांड विज्ञान",
        "Are there infinite universes?",
        "क्या अनंत ब्रह्मांड हैं?",
        "Yes. The Puranas compare universes to innumerable mustard seeds in a sack. They float like bubbles from the pores of Maha-Vishnu.",
        "हाँ। पुराणों में ब्रह्मांडों की तुलना बोरी में रखे असंख्य सरसों के दानों से की गई है। वे महाविष्णु के रोमछिद्रों से बुलबुलों की तरह तैरते हैं।"
    ),
    QuizQuestion(
        352, "Creation / सृष्टि",
        "Are universes created simultaneously?",
        "क्या ब्रह्मांड एक साथ रचे जाते हैं?",
        "Yes and no. They all manifest during the exhalation of Maha-Vishnu, but each may be at a different stage of its own time cycle.",
        "हाँ और नहीं। वे सभी महाविष्णु की सांस छोड़ने के दौरान प्रकट होते हैं, लेकिन प्रत्येक अपने स्वयं के समय चक्र के अलग-अलग चरण में हो सकता है।"
    ),
    QuizQuestion(
        353, "Cosmic Law / ब्रह्मांडीय नियम",
        "Are laws of karma same in all universes?",
        "क्या सभी ब्रह्मांडों में कर्म के नियम समान हैं?",
        "The fundamental principle of cause and effect is universal, but the specific physics or environmental laws may differ by universe.",
        "कार्य और कारण का मूल सिद्धांत सार्वभौमिक है, लेकिन विशिष्ट भौतिकी या पर्यावरणीय नियम ब्रह्मांड के अनुसार भिन्न हो सकते हैं।"
    ),
    QuizQuestion(
        354, "Deities / देवता",
        "Do other universes have different gods?",
        "क्या अन्य ब्रह्मांडों में अलग-अलग देवता हैं?",
        "Each universe has its own Trinity (Brahma, Vishnu, Shiva) specific to that system, but they all represent the same Supreme functions.",
        "प्रत्येक ब्रह्मांड की अपनी त्रिमूर्ति (ब्रह्मा, विष्णु, शिव) होती है जो उस प्रणाली के लिए विशिष्ट है, लेकिन वे सभी समान सर्वोच्च कार्यों का प्रतिनिधित्व करते हैं।"
    ),
    QuizQuestion(
        355, "Time / काल",
        "Is time faster in higher lokas?",
        "क्या उच्च लोकों में समय तेज है?",
        "Actually, it is slower relative to Earth. One day in Brahma-loka is billions of years on Earth. Time dilates as you go higher.",
        "वास्तव में, पृथ्वी के सापेक्ष यह धीमा है। ब्रह्मलोक में एक दिन पृथ्वी के अरबों वर्षों के बराबर होता है। जैसे-जैसे आप ऊपर जाते हैं, समय का विस्तार होता है।"
    ),
    QuizQuestion(
        356, "Earth / पृथ्वी",
        "Is Earth the only karma-bhumi?",
        "क्या पृथ्वी एकमात्र कर्मभूमि है?",
        "In this solar system, yes. Earth is the place where new karma is created. Other planes (Heaven/Hell) are mostly for experiencing the results of karma.",
        "इस सौर मंडल में, हाँ। पृथ्वी वह स्थान है जहाँ नया कर्म बनता है। अन्य लोक (स्वर्ग/नरक) मुख्य रूप से कर्मों के परिणाम भोगने के लिए हैं।"
    ),
    QuizQuestion(
        357, "Life / जीवन",
        "Are humans unique in the cosmos?",
        "क्या ब्रह्मांड में मनुष्य अद्वितीय हैं?",
        "The 'human form' exists elsewhere, but Earth humans are unique because they have the perfect balance of pleasure and pain to seek liberation.",
        " 'मानव रूप' अन्यत्र भी मौजूद है, लेकिन पृथ्वी के मनुष्य अद्वितीय हैं क्योंकि उनके पास मोक्ष खोजने के लिए सुख और दुख का सही संतुलन है।"
    ),
    QuizQuestion(
        358, "Life / जीवन",
        "Do aliens exist according to scriptures?",
        "क्या शास्त्रों के अनुसार एलियंस मौजूद हैं?",
        "Yes. Scriptures describe many species (Nagas, Yakshas, Gandharvas, Kimpurushas) living in other dimensions or planets, often with advanced powers.",
        "हाँ। शास्त्र कई प्रजातियों (नाग, यक्ष, गंधर्व, किंपुरुष) का वर्णन करते हैं जो अन्य आयामों या ग्रहों में रहती हैं, अक्सर उन्नत शक्तियों के साथ।"
    ),
    QuizQuestion(
        359, "Soul / जीवात्मा",
        "Can souls travel between universes?",
        "क्या आत्माएं ब्रह्मांडों के बीच यात्रा कर सकती हैं?",
        "Generally, a soul is bound to one universe until liberation. However, liberated souls or special beings (like Narada) can cross boundaries.",
        "आमतौर पर, एक आत्मा मुक्ति तक एक ही ब्रह्मांड से बंधी होती है। हालाँकि, मुक्त आत्माएं या विशेष प्राणी (जैसे नारद) सीमाओं को पार कर सकते हैं।"
    ),
    QuizQuestion(
        360, "Moksha / मोक्ष",
        "Is liberation same in all universes?",
        "क्या सभी ब्रह्मांडों में मुक्ति समान है?",
        "Yes. Liberation is the realization of the Self (Atman), which is the substrate of all universes. The exit door leads to the same Outside.",
        "हाँ। मुक्ति आत्मा के साक्षात्कार (आत्मज्ञान) है, जो सभी ब्रह्मांडों का आधार है। निकास द्वार उसी एक 'बाहर' की ओर ले जाता है।"
    ),

    // --- 361 to 370: Gods & Avatars (People's Doubts) ---
    QuizQuestion(
        361, "Divine Will / ईश्वरीय इच्छा",
        "Why does Vishnu save some and not others?",
        "विष्णु कुछ को क्यों बचाते हैं और दूसरों को क्यों नहीं?",
        "He responds to surrender. 'Ye yatha mam prapadyante'. He saves those who call out to Him. Others are protected by their own karma.",
        "वे समर्पण का उत्तर देते हैं। 'ये यथा मां प्रपद्यन्ते'। वे उन्हें बचाते हैं जो उन्हें पुकारते हैं। अन्य अपने कर्मों द्वारा सुरक्षित रहते हैं।"
    ),
    QuizQuestion(
        362, "Deities / देवता",
        "Why does Shiva bless demons?",
        "शिव राक्षसों को आशीर्वाद क्यों देते हैं?",
        "He is 'Ashutosh' (Easily Pleased). He honors the tapas (austerity) of the devotee, regardless of their nature. He gives power, but karma determines the outcome.",
        "वे 'आशुतोष' (आसानी से प्रसन्न होने वाले) हैं। वे भक्त की तपस्या का सम्मान करते हैं, चाहे उनका स्वभाव कैसा भी हो। वे शक्ति देते हैं, लेकिन कर्म परिणाम निर्धारित करता है।"
    ),
    QuizQuestion(
        363, "Mythology / पौराणिक कथा",
        "Why does Brahma make mistakes?",
        "ब्रह्मा गलतियाँ क्यों करते हैं?",
        "Brahma is a post occupied by a Jiva (Soul). Though highly exalted, he is not yet fully liberated and is subject to subtle ego and errors.",
        "ब्रह्मा एक पद है जिसे एक जीव (आत्मा) धारण करता है। यद्यपि वे अत्यंत उच्च हैं, वे अभी पूरी तरह मुक्त नहीं हैं और सूक्ष्म अहंकार और त्रुटियों के अधीन हैं।"
    ),
    QuizQuestion(
        364, "Mythology / पौराणिक कथा",
        "Why do gods fight among themselves?",
        "देवता आपस में क्यों लड़ते हैं?",
        "These conflicts are often 'Lila' (drama) to teach lessons to humanity or to churn the cosmic ocean to produce nectar (evolution).",
        "ये संघर्ष अक्सर मानवता को सबक सिखाने या अमृत (विकास) उत्पन्न करने के लिए लौकिक सागर को मथने के लिए 'लीला' (नाटक) होते हैं।"
    ),
    QuizQuestion(
        365, "Theology / धर्मशास्त्र",
        "Are gods symbolic or literal beings?",
        "क्या देवता प्रतीकात्मक हैं या शाब्दिक प्राणी?",
        "They are both. Indra is the power of thunder/mind (Symbolic) and also a specific celestial ruler (Literal) in the cosmic hierarchy.",
        "वे दोनों हैं। इंद्र वज्र/मन की शक्ति (प्रतीकात्मक) हैं और लौकिक पदानुक्रम में एक विशिष्ट स्वर्गीय शासक (शाब्दिक) भी हैं।"
    ),
    QuizQuestion(
        366, "Evolution / विकास",
        "Do gods evolve with time?",
        "क्या देवता समय के साथ विकसित होते हैं?",
        "The 'Post' (e.g., Indra) remains the same, but the 'Person' occupying it evolves. When their term ends, they may attain Moksha or take higher posts.",
        " 'पद' (जैसे, इंद्र) वही रहता है, लेकिन उस पर आसीन 'व्यक्ति' विकसित होता है। जब उनका कार्यकाल समाप्त होता है, तो वे मोक्ष प्राप्त कर सकते हैं या उच्च पद ले सकते हैं।"
    ),
    QuizQuestion(
        367, "Faith / आस्था",
        "Are gods affected by human belief?",
        "क्या देवता मानवीय विश्वास से प्रभावित होते हैं?",
        "Gods are nourished by Yajna (worship). The connection is reciprocal; our faith empowers their presence in our lives.",
        "देवताओं का पोषण यज्ञ (पूजा) से होता है। संबंध पारस्परिक है; हमारा विश्वास हमारे जीवन में उनकी उपस्थिति को सशक्त बनाता है।"
    ),
    QuizQuestion(
        368, "Avatars / अवतार",
        "Why do avatars suffer like humans?",
        "अवतार मनुष्यों की तरह दुख क्यों भोगते हैं?",
        "To set an example of endurance (Titiksha). If Rama used magic to solve problems, he would not be an ideal for humans to imitate.",
        "सहनशीलता (तितिक्षा) का उदाहरण स्थापित करने के लिए। यदि राम समस्याओं को हल करने के लिए जादू का उपयोग करते, तो वे मनुष्यों के अनुकरण के लिए आदर्श नहीं होते।"
    ),
    QuizQuestion(
        369, "Ethics / नीति",
        "Why did Krishna allow Mahabharata war?",
        "कृष्ण ने महाभारत युद्ध की अनुमति क्यों दी?",
        "Because surgery is necessary when a limb becomes gangrenous. The warrior caste had become corrupted, and Earth needed to be unburdened.",
        "क्योंकि जब किसी अंग में सड़न (गैंग्रीन) हो जाती है तो सर्जरी आवश्यक होती है। क्षत्रिय जाति भ्रष्ट हो गई थी, और पृथ्वी का भार हल्का करना आवश्यक था।"
    ),
    QuizQuestion(
        370, "Ethics / नीति",
        "Why did Rama suffer exile?",
        "राम ने वनवास क्यों भोगा?",
        "To honor the word (Satya) of his father. He showed that Truth and Duty (Dharma) are more valuable than a kingdom or comfort.",
        "अपने पिता के वचन (सत्य) का मान रखने के लिए। उन्होंने दिखाया कि सत्य और कर्तव्य (धर्म) राज्य या आराम से अधिक मूल्यवान हैं।"
    ),

    // --- 371 to 380: Birth, Death & Rebirth ---
    QuizQuestion(
        371, "Rebirth / पुनर्जन्म",
        "Why are we born without memory of past lives?",
        "हम पिछले जन्मों की स्मृति के बिना क्यों पैदा होते हैं?",
        "It is nature's compassion. If we remembered all past traumas, enemies, and deaths, we would be driven insane and could not function in this life.",
        "यह प्रकृति की करुणा है। यदि हमें पिछले सभी आघात, शत्रु और मृत्यु याद रहतीं, तो हम पागल हो जाते और इस जीवन में कार्य नहीं कर पाते।"
    ),
    QuizQuestion(
        372, "Memory / स्मृति",
        "Can past-life memories be recovered?",
        "क्या पिछले जन्म की यादें वापस पाई जा सकती हैं?",
        "Yes, through deep meditation (Jati Smara) or regression. However, it is usually discouraged unless necessary for spiritual clearing.",
        "हाँ, गहरे ध्यान (जाति स्मर) या रिग्रेशन के माध्यम से। हालाँकि, जब तक आध्यात्मिक शुद्धि के लिए आवश्यक न हो, इसे आमतौर पर हतोत्साहित किया जाता है।"
    ),
    QuizQuestion(
        373, "Rebirth / पुनर्जन्म",
        "Why is rebirth necessary?",
        "पुनर्जन्म क्यों आवश्यक है?",
        "To fulfill unfulfilled desires and learn lessons. One lifetime is too short to experience the full spectrum of duality required for wisdom.",
        "अधूरी इच्छाओं को पूरा करने और सबक सीखने के लिए। ज्ञान के लिए आवश्यक द्वैत के पूर्ण स्पेक्ट्रम का अनुभव करने के लिए एक जीवन बहुत छोटा है।"
    ),
    QuizQuestion(
        374, "Moksha / मोक्ष",
        "Can rebirth be avoided?",
        "क्या पुनर्जन्म से बचा जा सकता है?",
        "Yes, by cutting the root cause: Desire (Kama) and Ignorance (Avidya). This is the goal of Moksha.",
        "हाँ, मूल कारण को काटकर: इच्छा (काम) और अज्ञान (अविद्या)। यही मोक्ष का लक्ष्य है।"
    ),
    QuizQuestion(
        375, "Karma / कर्म",
        "Do animals have karma?",
        "क्या जानवरों का कर्म होता है?",
        "No. Animals are in 'Bhoga-Yoni' (Species of Experience). They only exhaust past karma; they do not create new karma (which requires free will).",
        "नहीं। जानवर 'भोग-योनि' (अनुभव की प्रजाति) में हैं। वे केवल पिछले कर्मों को भोगते हैं; वे नया कर्म नहीं बनाते (जिसके लिए स्वतंत्र इच्छा की आवश्यकता होती है)।"
    ),
    QuizQuestion(
        376, "Soul / जीवात्मा",
        "Can animals attain moksha?",
        "क्या जानवर मोक्ष प्राप्त कर सकते हैं?",
        "Rarely, by the grace of a Saint or God (e.g., Gajendra the elephant). Usually, they must evolve into human form first to practice Dharma.",
        "शायद ही कभी, किसी संत या ईश्वर की कृपा से (जैसे गजेंद्र हाथी)। आमतौर पर, धर्म का पालन करने के लिए उन्हें पहले मानव रूप में विकसित होना पड़ता है।"
    ),
    QuizQuestion(
        377, "Consciousness / चेतना",
        "Do plants have consciousness?",
        "क्या पौधों में चेतना होती है?",
        "Yes. They have a dormant consciousness (Antah-Sanjna). They feel pain and pleasure but cannot express it.",
        "हाँ। उनमें सुप्त चेतना (अंतःसंज्ञा) होती है। वे दर्द और सुख महसूस करते हैं लेकिन इसे व्यक्त नहीं कर सकते।"
    ),
    QuizQuestion(
        378, "Death / मृत्यु",
        "What happens immediately after death?",
        "मृत्यु के तुरंत बाद क्या होता है?",
        "The subtle body (mind/senses) leaves the physical body. It may enter a state of swoon (unconsciousness) before awakening in an astral plane.",
        "सूक्ष्म शरीर (मन/इंद्रियां) भौतिक शरीर को छोड़ देता है। यह सूक्ष्म लोक में जागने से पहले मूर्छा (बेहोशी) की स्थिति में प्रवेश कर सकता है।"
    ),
    QuizQuestion(
        379, "Karma / कर्म",
        "Who decides next birth?",
        "अगला जन्म कौन तय करता है?",
        "Your own Karma and last thought (Anta-kale). Nature creates a new body that perfectly fits the blueprint of your unfulfilled desires.",
        "आपका अपना कर्म और अंतिम विचार (अंत-काले)। प्रकृति एक नया शरीर बनाती है जो आपकी अधूरी इच्छाओं के खाके में बिल्कुल फिट बैठता है।"
    ),
    QuizQuestion(
        380, "Rebirth / पुनर्जन्म",
        "Is rebirth instant or delayed?",
        "क्या पुनर्जन्म तुरंत होता है या देरी से?",
        "It varies. Some souls reincarnate almost immediately, while others stay in Pitru Loka (Ancestor Plane) for years depending on their attachment.",
        "यह भिन्न होता है। कुछ आत्माएं लगभग तुरंत पुनर्जन्म लेती हैं, जबकि अन्य अपने मोह के आधार पर वर्षों तक पितृ लोक (पूर्वज लोक) में रहती हैं।"
    ),

    // --- 381 to 390: Moksha – Practical Doubts ---
    QuizQuestion(
        381, "Moksha / मोक्ष",
        "Is moksha escape from life?",
        "क्या मोक्ष जीवन से पलायन है?",
        "No. Moksha is freedom *in* life. It is the end of the error of seeing oneself as separate. It is living with fullness, not escaping.",
        "नहीं। मोक्ष जीवन *में* स्वतंत्रता है। यह स्वयं को अलग मानने की त्रुटि का अंत है। यह पूर्णता के साथ जीना है, भागना नहीं।"
    ),
    QuizQuestion(
        382, "Psychology / मनोविज्ञान",
        "Does moksha remove emotions?",
        "क्या मोक्ष भावनाओं को खत्म कर देता है?",
        "It removes the *stickiness* of emotions. A liberated person feels compassion, love, and even flashes of anger, but they pass like writing on water.",
        "यह भावनाओं के *चिपचिपेपन* को हटा देता है। एक मुक्त व्यक्ति करुणा, प्रेम और यहाँ तक कि क्रोध की झलक भी महसूस करता है, लेकिन वे पानी पर लिखी लकीर की तरह मिट जाते हैं।"
    ),
    QuizQuestion(
        383, "Relationships / संबंध",
        "Does moksha remove relationships?",
        "क्या मोक्ष रिश्तों को खत्म कर देता है?",
        "It removes 'attachment' and 'need' from relationships. You love others not for what they give you, but because you see the Divine in them.",
        "यह रिश्तों से 'मोह' और 'जरूरत' को हटा देता है। आप दूसरों से इसलिए प्यार नहीं करते कि वे आपको क्या देते हैं, बल्कि इसलिए कि आप उनमें दिव्यता देखते हैं।"
    ),
    QuizQuestion(
        384, "Identity / पहचान",
        "Does moksha remove individuality?",
        "क्या मोक्ष व्यक्तित्व को खत्म कर देता है?",
        "The false ego (separate I) dissolves. The personality remains as a functional tool, but the owner knows he is the Ocean, not the wave.",
        "झूठा अहंकार (पृथक मैं) विलीन हो जाता है। व्यक्तित्व एक कार्यात्मक उपकरण के रूप में रहता है, लेकिन स्वामी जानता है कि वह सागर है, लहर नहीं।"
    ),
    QuizQuestion(
        385, "Lifestyle / जीवनशैली",
        "Can a liberated person live normally?",
        "क्या मुक्त व्यक्ति सामान्य रूप से जी सकता है?",
        "Yes. Janaka was a King; Krishna was a warrior/politician. Liberation is an internal shift, not necessarily an external change of dress or job.",
        "हाँ। जनक एक राजा थे; कृष्ण एक योद्धा/राजनीतिज्ञ थे। मुक्ति एक आंतरिक बदलाव है, जरूरी नहीं कि वह पोशाक या नौकरी का बाहरी बदलाव हो।"
    ),
    QuizQuestion(
        386, "Karma / कर्म",
        "Does a jivanmukta still face karma?",
        "क्या जीवनमुक्त को अभी भी कर्म का सामना करना पड़ता है?",
        "They face Prarabdha (destiny already fired), so the body may get sick or old. But they do not create Agami (new karma) and are not bound by results.",
        "वे प्रारब्ध (पहले से तय भाग्य) का सामना करते हैं, इसलिए शरीर बीमार या बूढ़ा हो सकता है। लेकिन वे आगामी (नया कर्म) नहीं बनाते और परिणामों से बंधे नहीं होते।"
    ),
    QuizQuestion(
        387, "Moksha / मोक्ष",
        "Can moksha be lost?",
        "क्या मोक्ष खो सकता है?",
        "No. Once ignorance is removed, it cannot return. You cannot 'unknow' that the rope is not a snake once you have seen it clearly.",
        "नहीं। एक बार अज्ञान दूर हो जाने पर, वह वापस नहीं आ सकता। एक बार जब आप स्पष्ट रूप से देख लेते हैं कि रस्सी सांप नहीं है, तो आप उसे 'अनदेखा' नहीं कर सकते।"
    ),
    QuizQuestion(
        388, "Philosophy / दर्शन",
        "Is moksha selfish?",
        "क्या मोक्ष स्वार्थी है?",
        "No. You cannot help a drowning person if you are drowning. By saving yourself, you become a lighthouse that naturally guides others.",
        "नहीं। यदि आप डूब रहे हैं तो आप किसी डूबते हुए व्यक्ति की मदद नहीं कर सकते। खुद को बचाकर, आप एक प्रकाशस्तंभ बन जाते हैं जो स्वाभाविक रूप से दूसरों का मार्गदर्शन करता है।"
    ),
    QuizQuestion(
        389, "Compassion / करुणा",
        "Why don’t liberated souls help everyone?",
        "मुक्त आत्माएं सबकी मदद क्यों नहीं करतीं?",
        "They do, by their very vibration. But they also respect the Law of Karma. They cannot take away a student's exam just to save them from stress.",
        "वे अपने कंपन से ही ऐसा करते हैं। लेकिन वे कर्म के नियम का भी सम्मान करते हैं। वे छात्र को तनाव से बचाने के लिए उसकी परीक्षा नहीं छीन सकते।"
    ),
    QuizQuestion(
        390, "Goal / लक्ष्य",
        "Is moksha the final goal?",
        "क्या मोक्ष अंतिम लक्ष्य है?",
        "It is the end of suffering. Some traditions say after liberation, the real service (Lila/Bhakti) begins in the spiritual realm.",
        "यह दुख का अंत है। कुछ परंपराएं कहती हैं कि मुक्ति के बाद, असली सेवा (लीला/भक्ति) आध्यात्मिक जगत में शुरू होती है।"
    ),

    // --- 391 to 400: Ultimate Paradoxes ---
    QuizQuestion(
        391, "Non-Duality / अद्वैत",
        "If everything is God, why ignorance?",
        "यदि सब कुछ ईश्वर है, तो अज्ञान क्यों?",
        "Ignorance creates the 'Individual'. Without it, God remains One alone. He veils Himself to play the game of finding Himself.",
        "अज्ञान 'व्यक्ति' का निर्माण करता है। इसके बिना, ईश्वर अकेला 'एक' रहता है। वह खुद को खोजने का खेल खेलने के लिए खुद को छिपा लेता है।"
    ),
    QuizQuestion(
        392, "Change / परिवर्तन",
        "If everything is perfect, why change?",
        "यदि सब कुछ पूर्ण है, तो परिवर्तन क्यों?",
        "Change is the nature of the manifest. Perfection is not static; it is dynamic. The dance is perfect because it moves.",
        "परिवर्तन व्यक्त का स्वभाव है। पूर्णता स्थिर नहीं है; यह गतिशील है। नृत्य पूर्ण है क्योंकि वह गतिमान है।"
    ),
    QuizQuestion(
        393, "Maya / माया",
        "If nothing is real, why suffering feels real?",
        "यदि कुछ भी वास्तविक नहीं है, तो दुख वास्तविक क्यों लगता है?",
        "Because the dreamer thinks the dream tiger is real. As long as you identify with the dream body, the dream pain is absolutely real to you.",
        "क्योंकि स्वप्न देखने वाला स्वप्न के बाघ को वास्तविक मानता है। जब तक आप स्वप्न के शरीर के साथ पहचान करते हैं, स्वप्न का दर्द आपके लिए बिल्कुल वास्तविक है।"
    ),
    QuizQuestion(
        394, "Truth / सत्य",
        "If truth is one, why confusion?",
        "यदि सत्य एक है, तो भ्रम क्यों?",
        "Confusion exists in the mind, not in Truth. The mind cuts the One Reality into many concepts, creating paradoxes.",
        "भ्रम मन में है, सत्य में नहीं। मन एक वास्तविकता को कई अवधारणाओं में काट देता है, जिससे विरोधाभास पैदा होते हैं।"
    ),
    QuizQuestion(
        395, "Sadhana / साधना",
        "If awareness is natural, why effort?",
        "यदि जागरूकता स्वाभाविक है, तो प्रयास क्यों?",
        "Effort is needed only to remove the distraction of thought. You don't need effort to see the sun; you need effort to remove the clouds.",
        "प्रयास केवल विचारों के भटकाव को दूर करने के लिए आवश्यक है। सूर्य को देखने के लिए प्रयास की आवश्यकता नहीं है; बादलों को हटाने के लिए प्रयास की आवश्यकता है।"
    ),
    QuizQuestion(
        396, "Silence / मौन",
        "If seeking ends in silence, why ask questions?",
        "यदि खोज मौन में समाप्त होती है, तो प्रश्न क्यों पूछें?",
        "Questions exhaust the mind. When the intellect sees it cannot find the answer, it gives up and becomes silent. Questions are the fuel for the fire.",
        "प्रश्न मन को थका देते हैं। जब बुद्धि देखती है कि उसे उत्तर नहीं मिल रहा है, तो वह हार मान लेती है और शांत हो जाती है। प्रश्न आग के लिए ईंधन हैं।"
    ),
    QuizQuestion(
        397, "Realization / साक्षात्कार",
        "If liberation is already here, why not realized?",
        "यदि मुक्ति पहले से ही यहाँ है, तो महसूस क्यों नहीं होती?",
        "Because we are looking for it 'there'. We are like a fish looking for water, or a person wearing glasses looking for their glasses.",
        "क्योंकि हम इसे 'वहाँ' ढूंढ रहे हैं। हम उस मछली की तरह हैं जो पानी ढूंढ रही है, या उस व्यक्ति की तरह जो अपना चश्मा पहने हुए अपना चश्मा ढूंढ रहा है।"
    ),
    QuizQuestion(
        398, "Theodicy / ईश्वर-न्याय",
        "If God is all-powerful, why limitation?",
        "यदि ईश्वर सर्वशक्तिमान है, तो सीमा क्यों?",
        "Limitation is self-imposed to experience the finite. To play the role of a beggar, the King must hide his power.",
        "सीमितता का अनुभव करने के लिए सीमा स्व-आरोपित है। भिखारी की भूमिका निभाने के लिए, राजा को अपनी शक्ति छिपानी होगी।"
    ),
    QuizQuestion(
        399, "Love / प्रेम",
        "If God is love, why fear exists?",
        "यदि ईश्वर प्रेम है, तो भय क्यों है?",
        "Fear is the shadow of separation. The moment we think we are separate from the Whole (God), fear arises. Love dissolves separation.",
        "भय अलगाव की छाया है। जिस क्षण हम सोचते हैं कि हम पूर्ण (ईश्वर) से अलग हैं, भय उत्पन्न होता है। प्रेम अलगाव को घोल देता है।"
    ),
    QuizQuestion(
        400, "Scripture / शास्त्र",
        "If the answer is silence, why scriptures?",
        "यदि उत्तर मौन है, तो शास्त्र क्यों?",
        "Scriptures are the finger pointing to the moon. They are not the moon. They tell you where to look so you can experience the Silence yourself.",
        "शास्त्र चंद्रमा की ओर इशारा करने वाली उंगली हैं। वे चंद्रमा नहीं हैं। वे आपको बताते हैं कि कहाँ देखना है ताकि आप स्वयं मौन का अनुभव कर सकें।"
    ),
    // --- 401 to 410: Inner Experience & Awareness ---
    QuizQuestion(
        401, "Awareness / जागरूकता",
        "Why does awareness feel constant?",
        "जागरूकता स्थिर क्यों महसूस होती है?",
        "Because Awareness (Atman) is the background screen. Thoughts are the movie that changes, but the screen remains the same unchanging witness.",
        "क्योंकि जागरूकता (आत्मा) पृष्ठभूमि की स्क्रीन है। विचार वह फिल्म है जो बदलती है, लेकिन स्क्रीन वही अपरिवर्तनीय साक्षी बनी रहती है।"
    ),
    QuizQuestion(
        402, "Self-Inquiry / आत्म-विचार",
        "Who observes thoughts?",
        "विचारों को कौन देखता है?",
        "You are not the thinker; you are the one aware of the thinking. The 'Seer' (Drishta) is distinct from the 'Seen' (Drishya).",
        "आप विचारक नहीं हैं; आप वह हैं जो सोच के प्रति जागरूक हैं। 'द्रष्टा' (देखने वाला) 'दृश्य' (जो देखा जा रहा है) से अलग है।"
    ),
    QuizQuestion(
        403, "Non-Duality / अद्वैत",
        "Is observer separate from observed?",
        "क्या द्रष्टा दृश्य से अलग है?",
        "Initially, yes (to detach). Ultimately, no. The observer, the observed, and the act of observing dissolve into one pure Consciousness.",
        "प्रारंभ में, हाँ (विरक्त होने के लिए)। अंततः, नहीं। द्रष्टा, दृश्य और देखने की क्रिया एक शुद्ध चेतना में विलीन हो जाते हैं।"
    ),
    QuizQuestion(
        404, "Peace / शांति",
        "Why does silence feel peaceful?",
        "मौन शांतिपूर्ण क्यों लगता है?",
        "Because silence is your true nature. Noise is a disturbance on the surface. When you touch silence, you touch your own Self.",
        "क्योंकि मौन आपका वास्तविक स्वभाव है। शोर सतह पर एक अशांति है। जब आप मौन को छूते हैं, तो आप अपनी ही आत्मा को छूते हैं।"
    ),
    QuizQuestion(
        405, "Emotions / भावनाएं",
        "Is awareness affected by emotions?",
        "क्या जागरूकता भावनाओं से प्रभावित होती है?",
        "No. Awareness lights up anger just as it lights up joy. It remains untouched, just as sunlight is not made wet by rain.",
        "नहीं। जागरूकता क्रोध को वैसे ही प्रकाशित करती है जैसे वह खुशी को प्रकाशित करती है। यह अछूती रहती है, ठीक वैसे ही जैसे सूरज की रोशनी बारिश से गीली नहीं होती।"
    ),
    QuizQuestion(
        406, "Sleep / निद्रा",
        "Does awareness sleep?",
        "क्या जागरूकता सोती है?",
        "No. In deep sleep, the mind shuts down, but Awareness remains to witness the 'nothingness'. That is why you say, 'I slept well.'",
        "नहीं। गहरी नींद में, मन बंद हो जाता है, लेकिन 'शून्यता' का साक्षी बनने के लिए जागरूकता बनी रहती है। इसीलिए आप कहते हैं, 'मैं अच्छी तरह सोया।'"
    ),
    QuizQuestion(
        407, "Mind / मन",
        "Why do thoughts arise uninvited?",
        "बिना बुलाए विचार क्यों आते हैं?",
        "Because of 'Vasanas' (latent tendencies). The mind is a machine that blindly churns out thoughts based on past impressions.",
        " 'वासनाओं' (सुप्त प्रवृत्तियों) के कारण। मन एक मशीन है जो पिछले संस्कारों के आधार पर आँख बंद करके विचार पैदा करती है।"
    ),
    QuizQuestion(
        408, "Consciousness / चेतना",
        "Can awareness exist without thoughts?",
        "क्या विचारों के बिना जागरूकता हो सकती है?",
        "Yes. This is the state of 'Samadhi' or pure presence. It is like a mirror reflecting nothing but its own shine.",
        "हाँ। यह 'समाधि' या शुद्ध उपस्थिति की अवस्था है। यह एक दर्पण की तरह है जो अपनी चमक के अलावा कुछ भी प्रतिबिंबित नहीं करता है।"
    ),
    QuizQuestion(
        409, "Identity / पहचान",
        "Is awareness personal?",
        "क्या जागरूकता व्यक्तिगत है?",
        "No. Thoughts are personal; Awareness is universal. The space in a jar is the same as the space in the room.",
        "नहीं। विचार व्यक्तिगत होते हैं; जागरूकता सार्वभौमिक है। घड़े में जो आकाश (स्थान) है, वही कमरे में भी है।"
    ),
    QuizQuestion(
        410, "Sadhana / साधना",
        "Why does witnessing reduce suffering?",
        "साक्षी भाव दुख को कम क्यों करता है?",
        "Because suffering needs a 'victim' (the ego). When you witness, you step out of the victim role and realize you are just the screen.",
        "क्योंकि दुख को एक 'पीड़ित' (अहंकार) की आवश्यकता होती है। जब आप साक्षी बनते हैं, तो आप पीड़ित की भूमिका से बाहर निकल जाते हैं और महसूस करते हैं कि आप केवल स्क्रीन हैं।"
    ),

    // --- 411 to 420: Meditation & Practice (Deeper) ---
    QuizQuestion(
        411, "Meditation / ध्यान",
        "Why meditation increases restlessness?",
        "ध्यान से बेचैनी क्यों बढ़ती है?",
        "It doesn't increase it; it reveals it. When you stop moving, you finally notice how fast your mind has been running all along.",
        "यह इसे बढ़ाता नहीं है; यह इसे प्रकट करता है। जब आप चलना बंद कर देते हैं, तो आप आखिरकार देखते हैं कि आपका मन हमेशा से कितनी तेजी से दौड़ रहा था।"
    ),
    QuizQuestion(
        412, "Progress / प्रगति",
        "Why does progress feel slow?",
        "प्रगति धीमी क्यों लगती है?",
        "Because spiritual growth is like a tree growing. You cannot see the movement day by day, but over years, the change is massive.",
        "क्योंकि आध्यात्मिक विकास एक पेड़ के बढ़ने जैसा है। आप दिन-प्रतिदिन की गति नहीं देख सकते, लेकिन वर्षों में, परिवर्तन विशाल होता है।"
    ),
    QuizQuestion(
        413, "Insight / अंतर्दृष्टि",
        "Why do insights fade?",
        "अंतर्दृष्टि फीकी क्यों पड़ जाती है?",
        "Because habits (Samskaras) are deep. An insight is a flash of lightning; practice is the sunlight that must become constant to remove darkness.",
        "क्योंकि आदतें (संस्कार) गहरी होती हैं। अंतर्दृष्टि बिजली की चमक है; अभ्यास सूर्य का प्रकाश है जिसे अंधेरे को दूर करने के लिए निरंतर होना चाहिए।"
    ),
    QuizQuestion(
        414, "Sadhana / साधना",
        "Effort or Surrender?",
        "प्रयास या समर्पण?",
        "Effort to quiet the mind; Surrender to drop the effort. You need to row the boat to the middle of the river, then hoist the sail.",
        "मन को शांत करने के लिए प्रयास; प्रयास को छोड़ने के लिए समर्पण। आपको नाव को नदी के बीच तक ले जाने के लिए चप्पू चलाना होगा, फिर पाल फहराना होगा।"
    ),
    QuizQuestion(
        415, "Sadhana / साधना",
        "Can over-effort block realization?",
        "क्या अत्यधिक प्रयास साक्षात्कार को रोक सकता है?",
        "Yes. Spiritual truth is a relaxation, not an achievement. Grasping too tight crushes the delicate flower of peace.",
        "हाँ। आध्यात्मिक सत्य एक विश्राम है, उपलब्धि नहीं। बहुत कसकर पकड़ने से शांति का नाजुक फूल कुचल जाता है।"
    ),
    QuizQuestion(
        416, "Discipline / अनुशासन",
        "Why discipline feels difficult?",
        "अनुशासन कठिन क्यों लगता है?",
        "Because the mind loves the path of least resistance. Discipline is friction against old habits, creating heat (Tapas) which burns impurities.",
        "क्योंकि मन को सबसे कम प्रतिरोध वाला रास्ता पसंद है। अनुशासन पुरानी आदतों के खिलाफ घर्षण है, जो गर्मी (तप) पैदा करता है और अशुद्धियों को जला देता है।"
    ),
    QuizQuestion(
        417, "Focus / एकाग्रता",
        "Is concentration same as awareness?",
        "क्या एकाग्रता जागरूकता के समान है?",
        "No. Concentration is a focused beam (flashlight). Awareness is an open light (sunlight) that includes everything without focusing on anything.",
        "नहीं। एकाग्रता एक केंद्रित किरण (फ्लैशलाइट) है। जागरूकता एक खुली रोशनी (सूरज की रोशनी) है जो किसी भी चीज पर ध्यान केंद्रित किए बिना सब कुछ शामिल करती है।"
    ),
    QuizQuestion(
        418, "Meditation / ध्यान",
        "Why more distractions in silence?",
        "मौन में अधिक विक्षेप क्यों?",
        "When the external noise stops, the internal noise becomes audible. It is the suppressed subconscious releasing its pressure.",
        "जब बाहरी शोर बंद हो जाता है, तो आंतरिक शोर सुनाई देने लगता है। यह दबा हुआ अवचेतन है जो अपना दबाव छोड़ रहा है।"
    ),
    QuizQuestion(
        419, "Lifestyle / जीवनशैली",
        "Can daily life be meditation?",
        "क्या दैनिक जीवन ध्यान हो सकता है?",
        "Yes. Karma Yoga is doing every action with total attention and offering it to the Divine, making life a continuous prayer.",
        "हाँ। कर्म योग हर कार्य को पूर्ण ध्यान के साथ करना और उसे परमात्मा को अर्पित करना है, जिससे जीवन एक निरंतर प्रार्थना बन जाता है।"
    ),
    QuizQuestion(
        420, "Nature / स्वभाव",
        "Is meditation natural?",
        "क्या ध्यान स्वाभाविक है?",
        "Yes. We are trying to 'learn' how to be natural. The mind is a learned habit; meditation is unlearning that habit to return to your nature.",
        "हाँ। हम स्वाभाविक होने का तरीका 'सीखने' की कोशिश कर रहे हैं। मन एक सीखी हुई आदत है; ध्यान उस आदत को भूलना है ताकि आप अपने स्वभाव में लौट सकें।"
    ),

    // --- 421 to 430: Dharma in Modern Life ---
    QuizQuestion(
        421, "Dharma / धर्म",
        "Dharma in competitive world?",
        "प्रतिस्पर्धी दुनिया में धर्म?",
        "Focus on excellence (Yoga), not just winning. Do your best without malice. Competition is the game; Dharma is the rules of fair play.",
        "उत्कृष्टता (योग) पर ध्यान दें, केवल जीतने पर नहीं। द्वेष के बिना अपना सर्वश्रेष्ठ करें। प्रतियोगिता खेल है; धर्म निष्पक्ष खेल के नियम हैं।"
    ),
    QuizQuestion(
        422, "Success / सफलता",
        "Is success against Dharma?",
        "क्या सफलता धर्म के विरुद्ध है?",
        "No. Lakshmi (Wealth) serves Vishnu (Dharma). Success attained through right means allows you to serve society better.",
        "नहीं। लक्ष्मी (धन) विष्णु (धर्म) की सेवा करती हैं। सही साधनों से प्राप्त सफलता आपको समाज की बेहतर सेवा करने की अनुमति देती है।"
    ),
    QuizQuestion(
        423, "Ambition / महत्वाकांक्षा",
        "Can ambition coexist with spirituality?",
        "क्या महत्वाकांक्षा आध्यात्मिकता के साथ रह सकती है?",
        "Yes, if it is 'Seva' (Service). Selfish ambition binds; ambition to contribute to the world liberates.",
        "हाँ, यदि यह 'सेवा' है। स्वार्थी महत्वाकांक्षा बांधती है; दुनिया में योगदान करने की महत्वाकांक्षा मुक्त करती है।"
    ),
    QuizQuestion(
        424, "Money / पैसा",
        "Is money spiritually neutral?",
        "क्या पैसा आध्यात्मिक रूप से तटस्थ है?",
        "Yes. Money is energy. In the hands of a greedy person, it is evil. In the hands of a wise person, it is a tool for Dharma.",
        "हाँ। पैसा ऊर्जा है। एक लालची व्यक्ति के हाथों में, यह बुराई है। एक ज्ञानी व्यक्ति के हाथों में, यह धर्म का एक उपकरण है।"
    ),
    QuizQuestion(
        425, "Wealth / धन",
        "Can wealth be used for Moksha?",
        "क्या धन का उपयोग मोक्ष के लिए किया जा सकता है?",
        "Yes. By practicing 'Dana' (Charity) and non-attachment, wealth becomes a means to purify the heart and detach from greed.",
        "हाँ। 'दान' और अनासक्ति का अभ्यास करके, धन हृदय को शुद्ध करने और लोभ से अलग होने का एक साधन बन जाता है।"
    ),
    QuizQuestion(
        426, "Renunciation / त्याग",
        "Renunciation: Internal or external?",
        "त्याग: आंतरिक या बाहरी?",
        "Internal. You can live in a palace and be a renunciate (like Janaka) if you are not attached. Leaving home is easy; leaving ego is hard.",
        "आंतरिक। यदि आप अनासक्त हैं तो आप महल में रहकर भी त्यागी (जनक की तरह) हो सकते हैं। घर छोड़ना आसान है; अहंकार छोड़ना कठिन है।"
    ),
    QuizQuestion(
        427, "Family / परिवार",
        "Is family a spiritual obstacle?",
        "क्या परिवार एक आध्यात्मिक बाधा है?",
        "No. Family is an intensive yoga. It teaches patience, selflessness, and love. It is the gym where spiritual muscles are tested.",
        "नहीं। परिवार एक गहन योग है। यह धैर्य, निस्वार्थता और प्रेम सिखाता है। यह वह जिम है जहाँ आध्यात्मिक मांसपेशियों का परीक्षण किया जाता है।"
    ),
    QuizQuestion(
        428, "Parenting / पालन-पोषण",
        "Can parenting be a path?",
        "क्या पालन-पोषण एक मार्ग हो सकता है?",
        "Yes. Seeing God in the child (Balagopala) and serving them without expecting them to fulfill your dreams is pure Karma Yoga.",
        "हाँ। बच्चे में ईश्वर (बालगोपाल) को देखना और उनसे अपने सपनों को पूरा करने की अपेक्षा किए बिना उनकी सेवा करना शुद्ध कर्म योग है।"
    ),
    QuizQuestion(
        429, "Pleasure / सुख",
        "Is pleasure opposed to spirituality?",
        "क्या सुख आध्यात्मिकता के विरोधी है?",
        "No, attachment to pleasure is. Pleasure is a shadow of Bliss (Ananda). Enjoy the shadow, but look for the Source.",
        "नहीं, सुख के प्रति आसक्ति विरोधी है। सुख आनंद की छाया है। छाया का आनंद लें, लेकिन स्रोत की तलाश करें।"
    ),
    QuizQuestion(
        430, "Balance / संतुलन",
        "Balance or Austerity?",
        "संतुलन या तपस्या?",
        "Balance. The Gita says, 'Yoga is not for he who eats too much or too little.' The middle path (Sattva) sustains long-term growth.",
        "संतुलन। गीता कहती है, 'योग उसके लिए नहीं है जो बहुत अधिक या बहुत कम खाता है।' मध्यम मार्ग (सत्व) दीर्घकालिक विकास को बनाए रखता है।"
    ),

    // --- 431 to 440: Choice, Responsibility & Freedom ---
    QuizQuestion(
        431, "Habits / आदतें",
        "Why habits persist if I am free?",
        "यदि मैं मुक्त हूँ तो आदतें क्यों बनी रहती हैं?",
        "The momentum of the past (fan spinning after switch off). Awareness is free, but the brain machinery takes time to rewire itself.",
        "अतीत की गति (स्विच बंद होने के बाद पंखे का घूमना)। जागरूकता मुक्त है, लेकिन मस्तिष्क मशीनरी को खुद को फिर से तैयार करने में समय लगता है।"
    ),
    QuizQuestion(
        432, "Responsibility / जिम्मेदारी",
        "Who acts if ego is illusion?",
        "यदि अहंकार भ्रम है तो कार्य कौन करता है?",
        "The Gunas (Nature) act. 'Prakriti' performs actions, but the deluded ego thinks 'I am the doer'.",
        "गुण (प्रकृति) कार्य करते हैं। 'प्रकृति' कार्य करती है, लेकिन भ्रमित अहंकार सोचता है 'मैं कर्ता हूँ'।"
    ),
    QuizQuestion(
        433, "Realization / साक्षात्कार",
        "Is responsibility lost after realization?",
        "क्या साक्षात्कार के बाद जिम्मेदारी खत्म हो जाती है?",
        "No. Response-ability increases. Without egoic filtering, you respond perfectly to the needs of the moment.",
        "नहीं। जिम्मेदारी (प्रतिक्रिया करने की क्षमता) बढ़ जाती है। अहंकारी फ़िल्टरिंग के बिना, आप पल की जरूरतों के लिए पूरी तरह से प्रतिक्रिया करते हैं।"
    ),
    QuizQuestion(
        434, "Ignorance / अज्ञान",
        "Can ignorance be blamed?",
        "क्या अज्ञान को दोषी ठहराया जा सकता है?",
        "Ignorance is the cause of error, but you are responsible for removing it. You can't blame darkness for bumping into a chair; turn on the light.",
        "अज्ञान त्रुटि का कारण है, लेकिन इसे दूर करने के लिए आप जिम्मेदार हैं। आप कुर्सी से टकराने के लिए अंधेरे को दोष नहीं दे सकते; बत्ती जलाएं।"
    ),
    QuizQuestion(
        435, "Free Will / स्वतंत्र इच्छा",
        "Is choice real or conditioned?",
        "क्या चुनाव वास्तविक है या अनुकूलित?",
        "Most choices are conditioned reactions. True choice (Free Will) exists only when you pause and act from awareness, not habit.",
        "अधिकांश विकल्प अनुकूलित प्रतिक्रियाएं हैं। सच्चा चुनाव (स्वतंत्र इच्छा) केवल तभी मौजूद होता है जब आप रुकते हैं और जागरूकता से कार्य करते हैं, आदत से नहीं।"
    ),
    QuizQuestion(
        436, "Change / परिवर्तन",
        "Can conditioning be undone?",
        "क्या अनुकूलन (Conditioning) को मिटाया जा सकता है?",
        "Yes. Through consistent practice (Abhyasa) and detachment (Vairagya), old neural pathways atrophy and new ones form.",
        "हाँ। निरंतर अभ्यास और वैराग्य के माध्यम से, पुराने तंत्रिका मार्ग सूख जाते हैं और नए बनते हैं।"
    ),
    QuizQuestion(
        437, "Freedom / स्वतंत्रता",
        "Is freedom gradual or instant?",
        "क्या स्वतंत्रता क्रमिक है या तत्काल?",
        "Understanding is instant; freedom from habits is gradual. You realize you are not the addict instantly, but the addiction takes time to heal.",
        "समझ तत्काल है; आदतों से मुक्ति क्रमिक है। आपको तुरंत एहसास होता है कि आप नशेड़ी नहीं हैं, लेकिन लत को ठीक होने में समय लगता है।"
    ),
    QuizQuestion(
        438, "Behavior / व्यवहार",
        "Does insight change behavior?",
        "क्या अंतर्दृष्टि व्यवहार बदलती है?",
        "Not automatically. Insight gives you the *power* to change, but you must still apply that power in the moment of temptation.",
        "अपने आप नहीं। अंतर्दृष्टि आपको बदलने की *शक्ति* देती है, लेकिन आपको अभी भी प्रलोभन के क्षण में उस शक्ति का प्रयोग करना होगा।"
    ),
    QuizQuestion(
        439, "Patterns / पैटर्न",
        "Why patterns repeat?",
        "पैटर्न क्यों दोहराते हैं?",
        "Because the lesson hasn't been learned. Life repeats the exam until you pass. Patterns are opportunities to see where you are still asleep.",
        "क्योंकि पाठ अभी सीखा नहीं गया है। जब तक आप पास नहीं हो जाते, जीवन परीक्षा दोहराता है। पैटर्न यह देखने के अवसर हैं कि आप अभी भी कहाँ सोए हुए हैं।"
    ),
    QuizQuestion(
        440, "Acceptance / स्वीकृति",
        "Is acceptance passive?",
        "क्या स्वीकृति निष्क्रिय है?",
        "No. Acceptance is active non-resistance to the *Now*. It creates the clarity needed for right action. Resistance wastes energy.",
        "नहीं। स्वीकृति *वर्तमान* के प्रति सक्रिय गैर-प्रतिरोध है। यह सही कार्रवाई के लिए आवश्यक स्पष्टता पैदा करती है। प्रतिरोध ऊर्जा बर्बाद करता है।"
    ),

    // --- 441 to 450: Relationships & Emotions ---
    QuizQuestion(
        441, "Love / प्रेम",
        "Love without attachment?",
        "आसक्ति के बिना प्रेम?",
        "Yes. Attachment says, 'I love you for what you give me.' True Love says, 'I love you for who you are, regardless of what you do.'",
        "हाँ। आसक्ति कहती है, 'मैं तुमसे प्यार करता हूँ क्योंकि तुम मुझे क्या देते हो।' सच्चा प्यार कहता है, 'मैं तुमसे प्यार करता हूँ कि तुम कौन हो, भले ही तुम कुछ भी करो।'"
    ),
    QuizQuestion(
        442, "Detachment / वैराग्य",
        "Is detachment cold?",
        "क्या वैराग्य रूखा है?",
        "No. Detachment means you are not 'sticky'. You can care deeply, but you don't collapse when things change. It is the highest compassion.",
        "नहीं। वैराग्य का मतलब है कि आप 'चिपचिपे' नहीं हैं। आप गहराई से परवाह कर सकते हैं, लेकिन जब चीजें बदलती हैं तो आप टूटते नहीं हैं। यह सर्वोच्च करुणा है।"
    ),
    QuizQuestion(
        443, "Emotions / भावनाएं",
        "Can a realized person get angry?",
        "क्या ज्ञानी को क्रोध आ सकता है?",
        "Yes, but it is like a line drawn on water. It rises to correct a situation (Dharma) and dissolves instantly without leaving a scar.",
        "हाँ, लेकिन यह पानी पर खींची गई लकीर की तरह है। यह स्थिति को सुधारने के लिए उठता है (धर्म) और बिना कोई निशान छोड़े तुरंत विलीन हो जाता है।"
    ),
    QuizQuestion(
        444, "Sadness / उदासी",
        "Sadness without suffering?",
        "दुख के बिना उदासी?",
        "Yes. You can feel the pure emotion of sadness (e.g., at a loss) without the mental story that says 'This shouldn't have happened.'",
        "हाँ। आप मानसिक कहानी के बिना उदासी की शुद्ध भावना (जैसे, नुकसान पर) महसूस कर सकते हैं जो कहती है 'ऐसा नहीं होना चाहिए था।'"
    ),
    QuizQuestion(
        445, "Empathy / सहानुभूति",
        "Empathy vs Involvement?",
        "सहानुभूति बनाम भागीदारी?",
        "Empathy is feeling *with* them to help. Involvement is drowning *with* them. You need to stay on the shore to pull them out.",
        "सहानुभूति मदद करने के लिए उनके *साथ* महसूस करना है। भागीदारी उनके *साथ* डूबना है। उन्हें बाहर निकालने के लिए आपको किनारे पर रहना होगा।"
    ),
    QuizQuestion(
        446, "Relationships / संबंध",
        "Why relationships trigger us?",
        "रिश्ते हमें क्यों उकसाते हैं?",
        "Because intimacy exposes our deepest wounds and shadows. Partners are mirrors reflecting what we haven't healed in ourselves.",
        "क्योंकि अंतरंगता हमारे गहरे घावों और छायाओं को उजागर करती है। साथी दर्पण हैं जो यह दर्शाते हैं कि हमने खुद में क्या ठीक नहीं किया है।"
    ),
    QuizQuestion(
        447, "Growth / विकास",
        "Relationships accelerate awakening?",
        "रिश्ते जागृति को तेज करते हैं?",
        "Yes. Friction polishes the stone. Navigating conflict with awareness burns ego faster than sitting alone in a cave.",
        "हाँ। घर्षण पत्थर को चमकाता है। जागरूकता के साथ संघर्ष को नेविगेट करना गुफा में अकेले बैठने की तुलना में अहंकार को तेजी से जलाता है।"
    ),
    QuizQuestion(
        448, "Solitude / एकांत",
        "Is solitude necessary?",
        "क्या एकांत आवश्यक है?",
        "Solitude helps you find yourself; relationships help you test yourself. You need periods of solitude to integrate what you learn.",
        "एकांत आपको खुद को खोजने में मदद करता है; रिश्ते आपको खुद को परखने में मदद करते हैं। आपने जो सीखा है उसे एकीकृत करने के लिए आपको एकांत की अवधि की आवश्यकता है।"
    ),
    QuizQuestion(
        449, "Intimacy / अंतरंगता",
        "Intimacy and Freedom?",
        "अंतरंगता और स्वतंत्रता?",
        "True intimacy is only possible between two free people. Dependency is a contract; freedom allows love to flow without fear.",
        "सच्ची अंतरंगता केवल दो स्वतंत्र लोगों के बीच संभव है। निर्भरता एक अनुबंध है; स्वतंत्रता प्यार को बिना किसी डर के बहने देती है।"
    ),
    QuizQuestion(
        450, "Forgiveness / क्षमा",
        "Forgiveness: Forgetting or Understanding?",
        "क्षमा: भूलना या समझना?",
        "Understanding. It is realizing that people act out of their own suffering/ignorance. You forgive not because they deserve it, but because you deserve peace.",
        "समझना। यह महसूस करना है कि लोग अपनी पीड़ा/अज्ञानता से कार्य करते हैं। आप इसलिए क्षमा नहीं करते क्योंकि वे इसके पात्र हैं, बल्कि इसलिए कि आप शांति के पात्र हैं।"
    ),
    // --- 451 to 460: Society, World & Responsibility ---
    QuizQuestion(
        451, "Society / समाज",
        "Engage or Withdraw?",
        "समाज में शामिल हों या हट जाएं?",
        "Engage internally detached, but externally active. Krishna did not ask Arjuna to run to a cave, but to fight for Dharma in the battlefield.",
        "आंतरिक रूप से अनासक्त रहें, लेकिन बाहरी रूप से सक्रिय। कृष्ण ने अर्जुन को गुफा में भागने के लिए नहीं, बल्कि युद्ध के मैदान में धर्म के लिए लड़ने के लिए कहा था।"
    ),
    QuizQuestion(
        452, "Escapism / पलायनवाद",
        "Is withdrawal escapism?",
        "क्या पीछे हटना पलायनवाद है?",
        "If done out of fear of duty, yes (Tamas). If done to find Truth to serve better, no (Sattva). One steps back to jump further.",
        "यदि कर्तव्य के डर से किया जाए, तो हाँ (तमस)। यदि बेहतर सेवा करने के लिए सत्य खोजने हेतु किया जाए, तो नहीं (सत्व)। व्यक्ति आगे छलांग लगाने के लिए पीछे हटता है।"
    ),
    QuizQuestion(
        453, "Activism / सक्रियता",
        "Can activism be spiritual?",
        "क्या सक्रियता आध्यात्मिक हो सकती है?",
        "Yes. When action is performed without hatred for the 'enemy' and without attachment to the result, it becomes Karma Yoga.",
        "हाँ। जब कार्य 'शत्रु' के प्रति घृणा के बिना और परिणाम के प्रति आसक्ति के बिना किया जाता है, तो यह कर्म योग बन जाता है।"
    ),
    QuizQuestion(
        454, "Justice / न्याय",
        "Is injustice karmic?",
        "क्या अन्याय कार्मिक है?",
        "For the victim, it may be past karma. But for the perpetrator, it is a new crime (Agami Karma). You must oppose injustice as your present Dharma.",
        "पीड़ित के लिए, यह पिछला कर्म हो सकता है। लेकिन अपराधी के लिए, यह एक नया अपराध (आगामी कर्म) है। आपको अपने वर्तमान धर्म के रूप में अन्याय का विरोध करना चाहिए।"
    ),
    QuizQuestion(
        455, "Acceptance / स्वीकृति",
        "Should suffering be accepted?",
        "क्या दुख को स्वीकार किया जाना चाहिए?",
        "Accept the *fact* that it has happened (don't deny reality), but take action to alleviate it. Acceptance is mental peace, not physical passivity.",
        "इस *तथ्य* को स्वीकार करें कि यह घटित हुआ है (वास्तविकता को नकारें नहीं), लेकिन इसे कम करने के लिए कार्रवाई करें। स्वीकृति मानसिक शांति है, शारीरिक निष्क्रियता नहीं।"
    ),
    QuizQuestion(
        456, "Dharma / धर्म",
        "Is resistance dharmic?",
        "क्या प्रतिरोध धार्मिक है?",
        "Yes. Resisting Adharma (evil) is the highest duty. 'Ahimsa' (Non-violence) does not mean cowardice in the face of evil.",
        "हाँ। अधर्म (बुराई) का विरोध करना सर्वोच्च कर्तव्य है। 'अहिंसा' का अर्थ बुराई के सामने कायरता नहीं है।"
    ),
    QuizQuestion(
        457, "Anger / क्रोध",
        "Can anger be righteous?",
        "क्या क्रोध उचित हो सकता है?",
        "Yes, 'Manyu' (Righteous Indignation). Like a mother shouting to save her child from fire, it is anger driven by love/protection, not ego.",
        "हाँ, 'मन्यु' (धार्मिक आक्रोश)। जैसे माँ अपने बच्चे को आग से बचाने के लिए चिल्लाती है, यह अहंकार से नहीं, बल्कि प्रेम/सुरक्षा से प्रेरित क्रोध है।"
    ),
    QuizQuestion(
        458, "Non-Violence / अहिंसा",
        "Is Ahimsa absolute?",
        "क्या अहिंसा निरपेक्ष है?",
        "It is the highest ideal, but contextual. Violence to protect the innocent (like a surgeon cutting a patient) is form of Ahimsa.",
        "यह सर्वोच्च आदर्श है, लेकिन संदर्भ के अधीन है। निर्दोष की रक्षा के लिए हिंसा (जैसे सर्जन का मरीज को काटना) अहिंसा का ही एक रूप है।"
    ),
    QuizQuestion(
        459, "Speech / वाणी",
        "Can truth be harsh?",
        "क्या सत्य कठोर हो सकता है?",
        "Ideally, 'Satyam Bruyat Priyam Bruyat' (Speak truth pleasantly). But sometimes, a bitter pill is necessary to cure the disease of ignorance.",
        "आदर्श रूप से, 'सत्यं ब्रूयात प्रियं ब्रूयात' (सत्य बोलो, प्रिय बोलो)। लेकिन कभी-कभी, अज्ञानता के रोग को ठीक करने के लिए कड़वी गोली आवश्यक होती है।"
    ),
    QuizQuestion(
        460, "Silence / मौन",
        "Silence vs Speech?",
        "मौन बनाम वाणी?",
        "Speech informs; Silence transforms. Words reach the mind, but silence reaches the heart. Use words only when they improve upon silence.",
        "वाणी सूचित करती है; मौन परिवर्तन करता है। शब्द मन तक पहुँचते हैं, लेकिन मौन हृदय तक पहुँचता है। शब्दों का प्रयोग तभी करें जब वे मौन से बेहतर हों।"
    ),

    // --- 461 to 470: Science, Logic & Dharma ---
    QuizQuestion(
        461, "Science / विज्ञान",
        "Science vs Spirituality?",
        "विज्ञान बनाम आध्यात्मिकता?",
        "They are partners. Science explores the object (Matter); Spirituality explores the subject (Consciousness). Together, they form complete knowledge.",
        "वे भागीदार हैं। विज्ञान वस्तु (पदार्थ) की खोज करता है; आध्यात्मिकता विषय (चेतना) की खोज करती है। दोनों मिलकर पूर्ण ज्ञान बनाते हैं।"
    ),
    QuizQuestion(
        462, "Consciousness / चेतना",
        "Brain vs Consciousness?",
        "मस्तिष्क बनाम चेतना?",
        "The brain is the hardware; Consciousness is the electricity. Damaging the radio (brain) stops the music, but the signal (consciousness) remains.",
        "मस्तिष्क हार्डवेयर है; चेतना बिजली है। रेडियो (मस्तिष्क) को नुकसान पहुँचाने से संगीत बंद हो जाता है, लेकिन सिग्नल (चेतना) बना रहता है।"
    ),
    QuizQuestion(
        463, "Free Will / स्वतंत्र इच्छा",
        "Is free will scientific?",
        "क्या स्वतंत्र इच्छा वैज्ञानिक है?",
        "Quantum physics allows for probability and observer effect, suggesting consciousness plays a role. Determinism applies to matter, freedom to spirit.",
        "क्वांटम भौतिकी संभावना और पर्यवेक्षक प्रभाव की अनुमति देती है, जो यह सुझाव देती है कि चेतना एक भूमिका निभाती है। नियतिवाद पदार्थ पर लागू होता है, स्वतंत्रता आत्मा पर।"
    ),
    QuizQuestion(
        464, "Evolution / विकास",
        "Spirituality and Evolution?",
        "आध्यात्मिकता और विकासवाद?",
        "Compatible. Biological evolution (Darwin) creates better bodies; Spiritual evolution (Yoga) utilizes those bodies to realize higher truths.",
        "संगत हैं। जैविक विकास (डार्विन) बेहतर शरीर बनाता है; आध्यात्मिक विकास (योग) उन शरीरों का उपयोग उच्च सत्यों को महसूस करने के लिए करता है।"
    ),
    QuizQuestion(
        465, "Measurement / मापन",
        "Is meditation measurable?",
        "क्या ध्यान मापने योग्य है?",
        "Its effects (brain waves, stress reduction) are measurable, but the experience itself (Peace/Self) is subjective and beyond instruments.",
        "इसके प्रभाव (मस्तिष्क तरंगें, तनाव में कमी) मापने योग्य हैं, लेकिन अनुभव स्वयं (शांति/आत्मा) व्यक्तिपरक है और उपकरणों से परे है।"
    ),
    QuizQuestion(
        466, "Knowledge / ज्ञान",
        "Subjective vs Objective?",
        "व्यक्तिपरक बनाम वस्तुनिष्ठ?",
        "Objective knowledge gives power over the world. Subjective knowledge gives power over oneself. Both are valid 'Pramana' (means of knowledge).",
        "वस्तुनिष्ठ ज्ञान दुनिया पर शक्ति देता है। व्यक्तिपरक ज्ञान स्वयं पर शक्ति देता है। दोनों मान्य 'प्रमाण' (ज्ञान के साधन) हैं।"
    ),
    QuizQuestion(
        467, "Logic / तर्क",
        "Can logic reach truth?",
        "क्या तर्क सत्य तक पहुँच सकता है?",
        "Logic can take you to the door, but it cannot open it. Truth is non-dual; logic depends on duality (true/false). You must jump beyond logic.",
        "तर्क आपको दरवाजे तक ले जा सकता है, लेकिन इसे खोल नहीं सकता। सत्य अद्वैत है; तर्क द्वैत (सत्य/असत्य) पर निर्भर करता है। आपको तर्क से परे छलांग लगानी होगी।"
    ),
    QuizQuestion(
        468, "Truth / सत्य",
        "Is paradox essential?",
        "क्या विरोधाभास आवश्यक है?",
        "Yes. When the Infinite tries to fit into finite words, it creates a paradox (e.g., 'Smaller than the smallest, larger than the largest').",
        "हाँ। जब अनंत सीमित शब्दों में समाने की कोशिश करता है, तो यह विरोधाभास पैदा करता है (जैसे, 'अणु से भी छोटा, महान से भी महान')।"
    ),
    QuizQuestion(
        469, "Proof / प्रमाण",
        "Can spirituality be proven?",
        "क्या आध्यात्मिकता साबित की जा सकती है?",
        "It is proven in the laboratory of your own body. If you perform the experiment (Meditation) correctly, you get the result (Peace).",
        "यह आपके अपने शरीर की प्रयोगशाला में सिद्ध होती है। यदि आप प्रयोग (ध्यान) सही ढंग से करते हैं, तो आपको परिणाम (शांति) मिलता है।"
    ),
    QuizQuestion(
        470, "Faith / आस्था",
        "Faith vs Reason?",
        "आस्था बनाम तर्क?",
        "Faith is not blind belief; it is the courage to experiment with the unknown. Reason analyzes the known; Faith explores the beyond.",
        "आस्था अंधविश्वास नहीं है; यह अज्ञात के साथ प्रयोग करने का साहस है। तर्क ज्ञात का विश्लेषण करता है; आस्था परे की खोज करती है।"
    ),

    // --- 471 to 480: Scriptures & Interpretation ---
    QuizQuestion(
        471, "Scripture / शास्त्र",
        "Literal vs Symbolic?",
        "शाब्दिक बनाम प्रतीकात्मक?",
        "Take the essence (Tatparya), not just the letter. 'Kill the enemy' often means 'Destroy the internal vices', though historical context exists too.",
        "सार (तात्पर्य) लें, केवल अक्षर नहीं। 'शत्रु को मारो' का अर्थ अक्सर 'आंतरिक दोषों को नष्ट करो' होता है, हालाँकि ऐतिहासिक संदर्भ भी मौजूद है।"
    ),
    QuizQuestion(
        472, "Validity / वैधता",
        "Outdated scriptures?",
        "पुराने शास्त्र?",
        "Social rules (Smriti) become outdated and change. Eternal truths (Sruti) regarding the nature of the Self never change.",
        "सामाजिक नियम (स्मृति) पुराने हो जाते हैं और बदलते हैं। आत्मा के स्वरूप के बारे में शाश्वत सत्य (श्रुति) कभी नहीं बदलते।"
    ),
    QuizQuestion(
        473, "Authority / अधिकार",
        "Experience vs Scripture?",
        "अनुभव बनाम शास्त्र?",
        "Experience is the final authority. Scripture is the map; Experience is the journey. If the map disagrees with the terrain, trust the terrain.",
        "अनुभव अंतिम अधिकार है। शास्त्र नक्शा है; अनुभव यात्रा है। यदि नक्शा इलाके से मेल नहीं खाता है, तो इलाके पर भरोसा करें।"
    ),
    QuizQuestion(
        474, "Diversity / विविधता",
        "Why sages disagree?",
        "संत असहमत क्यों होते हैं?",
        "They see the same Mountain from different angles. One sees the forest (Dvaita), one sees the stone (Advaita). Both describe the same reality.",
        "वे एक ही पर्वत को अलग-अलग कोणों से देखते हैं। एक जंगल (द्वैत) देखता है, एक पत्थर (अद्वैत) देखता है। दोनों एक ही वास्तविकता का वर्णन करते हैं।"
    ),
    QuizQuestion(
        475, "Evolution / विकास",
        "New truths?",
        "नए सत्य?",
        "Truth is not new. It is eternal (Sanatana). But the *expression* of truth evolves to speak the language of the current age.",
        "सत्य नया नहीं है। यह शाश्वत (सनातन) है। लेकिन सत्य की *अभिव्यक्ति* वर्तमान युग की भाषा बोलने के लिए विकसित होती है।"
    ),
    QuizQuestion(
        476, "Interpretation / व्याख्या",
        "Interpreting correctly?",
        "सही व्याख्या?",
        "Interpretation requires a purified mind. A greedy mind sees greed in scripture; a loving mind sees love. You find what you bring.",
        "व्याख्या के लिए शुद्ध मन की आवश्यकता होती है। लालची मन शास्त्र में लोभ देखता है; प्रेमपूर्ण मन प्रेम देखता है। आप वही पाते हैं जो आप साथ लाते हैं।"
    ),
    QuizQuestion(
        477, "Guidance / मार्गदर्शन",
        "Misleading interpretations?",
        "भ्रामक व्याख्याएं?",
        "Yes, half-knowledge is dangerous. That is why a Guru (Guide) is recommended to unlock the sealed meaning of the texts.",
        "हाँ, अधूरा ज्ञान खतरनाक है। इसीलिए ग्रंथों के मुहरबंद अर्थ को खोलने के लिए गुरु (मार्गदर्शक) की सिफारिश की जाती है।"
    ),
    QuizQuestion(
        478, "Knowledge / ज्ञान",
        "Memory vs Understanding?",
        "स्मृति बनाम समझ?",
        "Memorizing the menu is not eating the food. Reciting Gita verses is merit (Punya), but living one verse is wisdom (Jnana).",
        "मेनू याद करना खाना खाना नहीं है। गीता के श्लोकों का पाठ करना पुण्य है, लेकिन एक श्लोक को जीना ज्ञान है।"
    ),
    QuizQuestion(
        479, "Rituals / अनुष्ठान",
        "Are rituals necessary?",
        "क्या अनुष्ठान आवश्यक हैं?",
        "They are the kindergarten of spirituality. They teach discipline and focus. You grow *through* them, not just reject them.",
        "वे आध्यात्मिकता के बालवाड़ी (kindergarten) हैं। वे अनुशासन और एकाग्रता सिखाते हैं। आप उनके *माध्यम* से बढ़ते हैं, केवल उन्हें अस्वीकार नहीं करते।"
    ),
    QuizQuestion(
        480, "Religion / धर्म",
        "Spirituality without religion?",
        "धर्म के बिना आध्यात्मिकता?",
        "Possible, but religion provides the container and community. Without a container, the water of spirituality may spill and dry up.",
        "संभव है, लेकिन धर्म पात्र और समुदाय प्रदान करता है। पात्र के बिना, आध्यात्मिकता का पानी गिर सकता है और सूख सकता है।"
    ),

    // --- 481 to 490: Identity & Ultimate Inquiry ---
    QuizQuestion(
        481, "Identity / पहचान",
        "Am I body or mind?",
        "मैं शरीर हूँ या मन?",
        "Neither. You observe the body (my leg), you observe the mind (my thought). You are the Observer, distinct from both.",
        "दोनों नहीं। आप शरीर को देखते हैं (मेरा पैर), आप मन को देखते हैं (मेरा विचार)। आप दोनों से अलग, द्रष्टा हैं।"
    ),
    QuizQuestion(
        482, "Ego / अहंकार",
        "Why identity feels solid?",
        "पहचान ठोस क्यों लगती है?",
        "Repetition. You have thought 'I am this body' so many times it feels like rock. Inquiry dissolves this solidified thought.",
        "पुनरावृत्ति। आपने इतनी बार सोचा है 'मैं यह शरीर हूँ' कि यह पत्थर जैसा लगता है। विचार इस ठोस सोच को घोल देता है।"
    ),
    QuizQuestion(
        483, "Fear / भय",
        "Dissolving identity?",
        "पहचान विलीन करना?",
        "It feels like dying because the ego is dying. But it is actually waking up. The butterfly must leave the caterpillar identity to fly.",
        "यह मरने जैसा लगता है क्योंकि अहंकार मर रहा है। लेकिन यह वास्तव में जाग रहा है। तितली को उड़ने के लिए कैटरपिलर की पहचान छोड़नी होगी।"
    ),
    QuizQuestion(
        484, "Fear / भय",
        "Who fears death?",
        "मौत से कौन डरता है?",
        "The Ego fears death. The Self (Atman) knows it is unborn and undying. Fear belongs to the false self, not the Real Self.",
        "अहंकार मृत्यु से डरता है। आत्मा जानती है कि वह अजन्मा और अमर है। डर झूठे 'मैं' का है, वास्तविक 'मैं' का नहीं।"
    ),
    QuizQuestion(
        485, "Ego / अहंकार",
        "Is ego death painful?",
        "क्या अहंकार की मृत्यु दर्दनाक है?",
        "Only if you resist. If you let go, it is blissful relief. It is like putting down a heavy burden you have carried for lifetimes.",
        "केवल तभी जब आप विरोध करते हैं। यदि आप छोड़ देते हैं, तो यह आनंदमय राहत है। यह उस भारी बोझ को नीचे रखने जैसा है जिसे आप जन्मों से ढो रहे हैं।"
    ),
    QuizQuestion(
        486, "Action / कर्म",
        "Function without ego?",
        "अहंकार के बिना कार्य?",
        "Yes. You function better. Just as a dancer performs best when she forgets herself and becomes the dance, life flows perfectly without ego.",
        "हाँ। आप बेहतर कार्य करते हैं। जैसे नर्तकी तब सबसे अच्छा प्रदर्शन करती है जब वह खुद को भूल जाती है और नृत्य बन जाती है, वैसे ही अहंकार के बिना जीवन पूर्णता से बहता है।"
    ),
    QuizQuestion(
        487, "Individuality / व्यक्तित्व",
        "Individuality mistake?",
        "व्यक्तित्व एक गलती?",
        "Separation is the mistake. Uniqueness is the glory. You are a unique wave, but you must realize you are water, not separate from the ocean.",
        "अलगाव गलती है। विशिष्टता महिमा है। आप एक अनोखी लहर हैं, लेकिन आपको यह महसूस करना होगा कि आप पानी हैं, सागर से अलग नहीं।"
    ),
    QuizQuestion(
        488, "Realization / साक्षात्कार",
        "Uniqueness after realization?",
        "साक्षात्कार के बाद विशिष्टता?",
        "The personality remains as a flavor (Visesha), but the sense of separation is gone. Krishna and Rama are both God, but their flavors differ.",
        "व्यक्तित्व एक स्वाद (विशेष) के रूप में रहता है, लेकिन अलगाव की भावना चली जाती है। कृष्ण और राम दोनों भगवान हैं, लेकिन उनके स्वाद अलग हैं।"
    ),
    QuizQuestion(
        489, "Truth / सत्य",
        "Is 'I Am' final?",
        "क्या 'मैं हूँ' अंतिम है?",
        " 'I Am' is the bridge. It is the first name of God. Stay with 'I Am' (Pure Being) to cross over to the Absolute beyond words.",
        " 'मैं हूँ' पुल है। यह ईश्वर का पहला नाम है। शब्दों से परे परम सत्य को पार करने के लिए 'मैं हूँ' (शुद्ध अस्तित्व) के साथ रहें।"
    ),
    QuizQuestion(
        490, "Identity / पहचान",
        "What remains?",
        "क्या शेष रहता है?",
        "When identity drops, what remains cannot be named. It is Silence, Presence, Life itself. It is what you were before you were born.",
        "जब पहचान गिरती है, तो जो बचता है उसका नाम नहीं लिया जा सकता। वह मौन है, उपस्थिति है, स्वयं जीवन है। यह वही है जो आप पैदा होने से पहले थे।"
    ),

    // --- 491 to 500: Liberation – Lived Reality ---
    QuizQuestion(
        491, "Daily Life / दैनिक जीवन",
        "Life after realization?",
        "साक्षात्कार के बाद जीवन?",
        "Zen saying: 'Before enlightenment, chop wood, carry water. After enlightenment, chop wood, carry water.' The action is same, the internal burden is gone.",
        "ज़ेन कहावत: 'ज्ञान से पहले, लकड़ी काटो, पानी ढोओ। ज्ञान के बाद, लकड़ी काटो, पानी ढोओ।' क्रिया वही है, आंतरिक बोझ चला गया है।"
    ),
    QuizQuestion(
        492, "Seeking / खोज",
        "Does seeking end?",
        "क्या खोज समाप्त होती है?",
        "Yes. You stop looking for water because you realize you are the river. The anxious search for happiness ends in the finding of Peace.",
        "हाँ। आप पानी की तलाश बंद कर देते हैं क्योंकि आपको एहसास होता है कि आप ही नदी हैं। खुशी की बेचैन खोज शांति की प्राप्ति में समाप्त होती है।"
    ),
    QuizQuestion(
        493, "Doubts / संदेह",
        "Doubts after awakening?",
        "जागृति के बाद संदेह?",
        "Intellectual questions may arise, but existential doubt ('Am I incomplete?') vanishes forever. You know you are the Whole.",
        "बौद्धिक प्रश्न उठ सकते हैं, लेकिन अस्तित्वगत संदेह ('क्या मैं अपूर्ण हूँ?') हमेशा के लिए गायब हो जाता है। आप जानते हैं कि आप पूर्ण हैं।"
    ),
    QuizQuestion(
        494, "Permanence / स्थायित्व",
        "Is enlightenment permanent?",
        "क्या आत्मज्ञान स्थायी है?",
        "True enlightenment is not a state that comes and goes; it is the realization of the background that is always there. Once seen, it cannot be unseen.",
        "सच्चा आत्मज्ञान कोई अवस्था नहीं है जो आती-जाती है; यह उस पृष्ठभूमि का साक्षात्कार है जो हमेशा वहां है। एक बार देख लेने पर, इसे अनदेखा नहीं किया जा सकता।"
    ),
    QuizQuestion(
        495, "Growth / विकास",
        "Endless deepening?",
        "अनंत गहराई?",
        "Yes. Liberation is the end of ignorance, but the beginning of the infinite unfoldment of Divine Love and Wisdom.",
        "हाँ। मुक्ति अज्ञान का अंत है, लेकिन दिव्य प्रेम और ज्ञान के अनंत प्रकटीकरण की शुरुआत है।"
    ),
    QuizQuestion(
        496, "Preferences / पसंद",
        "Preferences remain?",
        "पसंद बनी रहती है?",
        "Yes. You may still prefer vanilla over chocolate, but you are not attached. If you get chocolate, you are equally happy. Preference without bondage.",
        "हाँ। आप अभी भी चॉकलेट की जगह वनीला पसंद कर सकते हैं, लेकिन आप आसक्त नहीं हैं। यदि आपको चॉकलेट मिलती है, तो आप समान रूप से खुश हैं। बंधन के बिना पसंद।"
    ),
    QuizQuestion(
        497, "Awakening / जागरण",
        "Dramatic or ordinary?",
        "नाटकीय या साधारण?",
        "Often very ordinary. It is just a shift in perspective. Like noticing the space in the room instead of the furniture. It is the Great Normality.",
        "अक्सर बहुत साधारण। यह केवल दृष्टिकोण में बदलाव है। जैसे फर्नीचर के बजाय कमरे में जगह (Space) को नोटिस करना। यह महान सामान्यता है।"
    ),
    QuizQuestion(
        498, "Appearance / उपस्थिति",
        "Do awakened look normal?",
        "क्या जागृत लोग सामान्य दिखते हैं?",
        "Yes. They don't necessarily glow in the dark. They may look like ordinary shopkeepers or teachers, but their presence radiates peace.",
        "हाँ। जरूरी नहीं कि वे अंधेरे में चमकें। वे साधारण दुकानदारों या शिक्षकों की तरह दिख सकते हैं, लेकिन उनकी उपस्थिति शांति बिखेरती है।"
    ),
    QuizQuestion(
        499, "Freedom / स्वतंत्रता",
        "Freedom from questions?",
        "प्रश्नों से मुक्ति?",
        "Liberation is not having all the answers, but the dissolution of the questioner. When the noise stops, the Answer reveals itself as Silence.",
        "मुक्ति का अर्थ सभी उत्तर होना नहीं है, बल्कि प्रश्नकर्ता का विलीन होना है। जब शोर बंद हो जाता है, तो उत्तर स्वयं को मौन के रूप में प्रकट करता है।"
    ),
    QuizQuestion(
        500, "Beginning / आरंभ",
        "End or Beginning?",
        "अंत या शुरुआत?",
        "Moksha is the end of suffering and the beginning of Life. You finally start living as you were meant to—fearless, loving, and free.",
        "मोक्ष दुख का अंत और जीवन की शुरुआत है। आप अंततः वैसे जीना शुरू करते हैं जैसे आपको होना चाहिए था—निडर, प्रेमपूर्ण और मुक्त।"
    ),
    // --- 501 to 510: Awareness & The Self ---
    QuizQuestion(
        501, "Self / आत्म",
        "Why does 'I' feel central?",
        " 'मैं' इतना केंद्रीय क्यों महसूस होता है?",
        "Because the 'I' (Atman) is the center of the universe. It is the Witness around which the entire world of thoughts and objects revolves.",
        "क्योंकि 'मैं' (आत्मा) ब्रह्मांड का केंद्र है। यह वह साक्षी है जिसके चारों ओर विचारों और वस्तुओं का पूरा संसार घूमता है।"
    ),
    QuizQuestion(
        502, "Existence / अस्तित्व",
        "Is 'I exist' learned?",
        "क्या 'मैं हूँ' सीखा गया है?",
        "No. The sense of 'I Am' is spontaneous and natural. It is the first knowledge that arises before you learn language or your name.",
        "नहीं। 'मैं हूँ' का भाव सहज और स्वाभाविक है। यह वह पहला ज्ञान है जो भाषा या अपना नाम सीखने से पहले उत्पन्न होता है।"
    ),
    QuizQuestion(
        503, "Awareness / जागरूकता",
        "Does awareness have boundaries?",
        "क्या जागरूकता की सीमाएं हैं?",
        "No. Boundaries belong to objects perceived *in* awareness. Awareness itself is like space—limitless and containing everything.",
        "नहीं। सीमाएं उन वस्तुओं की होती हैं जो जागरूकता *में* देखी जाती हैं। जागरूकता स्वयं आकाश की तरह है—असीमित और सब कुछ समाहित किए हुए।"
    ),
    QuizQuestion(
        504, "Awareness / जागरूकता",
        "Can awareness observe itself?",
        "क्या जागरूकता खुद को देख सकती है?",
        "It doesn't need to 'look' at itself. It is Self-Luminous (Swayam-Prakasha). The sun does not need a torch to see itself.",
        "इसे खुद को 'देखने' की जरूरत नहीं है। यह स्वयंप्रकाश (स्वयंप्रकाश) है। सूर्य को खुद को देखने के लिए टॉर्च की जरूरत नहीं होती।"
    ),
    QuizQuestion(
        505, "Unity / एकता",
        "Is awareness same in all?",
        "क्या जागरूकता सभी में एक समान है?",
        "Yes. The same sun reflects in infinite pots of water. The reflection looks individual, but the Light is One.",
        "हाँ। एक ही सूर्य पानी के अनंत घड़ों में प्रतिबिंबित होता है। प्रतिबिंब व्यक्तिगत दिखता है, लेकिन प्रकाश एक ही है।"
    ),
    QuizQuestion(
        506, "Individuality / व्यक्तित्व",
        "Why does it feel individual?",
        "यह व्यक्तिगत क्यों महसूस होता है?",
        "Because of the 'Upadhi' (Limiting Adjunct). Space seems to take the shape of the jar it is in. Awareness seems to take the shape of the body/mind.",
        " 'उपाधि' (सीमित करने वाले कारक) के कारण। आकाश उस घड़े का आकार ले लेता है जिसमें वह है। जागरूकता शरीर/मन का आकार लेती हुई प्रतीत होती है।"
    ),
    QuizQuestion(
        507, "Time / काल",
        "Does awareness age?",
        "क्या जागरूकता बूढ़ी होती है?",
        "No. The body ages, the mind matures, but the Witness who sees childhood and old age remains exactly the same.",
        "नहीं। शरीर बूढ़ा होता है, मन परिपक्व होता है, लेकिन वह साक्षी जो बचपन और बुढ़ापे को देखता है, बिल्कुल वैसा ही रहता है।"
    ),
    QuizQuestion(
        508, "Science / विज्ञान",
        "Brain damage affect awareness?",
        "क्या मस्तिष्क की क्षति जागरूकता को प्रभावित करती है?",
        "It affects the *expression* of awareness, not awareness itself. If the radio breaks, the music signal is still in the air, just not playing.",
        "यह जागरूकता की *अभिव्यक्ति* को प्रभावित करता है, जागरूकता को नहीं। यदि रेडियो टूट जाता है, तो संगीत संकेत अभी भी हवा में है, बस बज नहीं रहा है।"
    ),
    QuizQuestion(
        509, "Memory / स्मृति",
        "Awareness without memory?",
        "स्मृति के बिना जागरूकता?",
        "Yes. In moments of awe or shock, memory suspends, but you are vividly aware. You exist as Pure Being without a history.",
        "हाँ। विस्मय या सदमे के क्षणों में, स्मृति रुक जाती है, लेकिन आप स्पष्ट रूप से जागरूक रहते हैं। आप इतिहास के बिना शुद्ध अस्तित्व के रूप में मौजूद रहते हैं।"
    ),
    QuizQuestion(
        510, "Time / काल",
        "Continuous or momentary?",
        "निरंतर या क्षणिक?",
        "Thoughts are momentary flashes. Awareness is the continuous background screen on which thoughts flash.",
        "विचार क्षणिक चमक हैं। जागरूकता वह निरंतर पृष्ठभूमि स्क्रीन है जिस पर विचार चमकते हैं।"
    ),

    // --- 511 to 520: Thought, Memory & Identity ---
    QuizQuestion(
        511, "Mind / मन",
        "Why do thoughts repeat?",
        "विचार क्यों दोहराते हैं?",
        "Because of neural grooves (Samskaras). The mind follows the path of least resistance. Recurring thoughts are just habits of the brain.",
        "तंत्रिकीय खांचों (संस्कारों) के कारण। मन सबसे कम प्रतिरोध वाले रास्ते का अनुसरण करता है। बार-बार आने वाले विचार केवल मस्तिष्क की आदतें हैं।"
    ),
    QuizQuestion(
        512, "Free Will / स्वतंत्र इच्छा",
        "Are thoughts chosen?",
        "क्या विचार चुने जाते हैं?",
        "Most are automatic reactions. True choice is the ability to *not* follow a thought once it arises.",
        "अधिकांश स्वचालित प्रतिक्रियाएं हैं। सच्चा चुनाव एक विचार के उत्पन्न होने पर उसका अनुसरण *न* करने की क्षमता है।"
    ),
    QuizQuestion(
        513, "Identity / पहचान",
        "Memory shapes identity?",
        "स्मृति पहचान को आकार देती है?",
        "Yes. Your 'story' is just a collection of memories. Without memory, you are just conscious presence without a name or history.",
        "हाँ। आपकी 'कहानी' केवल यादों का संग्रह है। स्मृति के बिना, आप बिना नाम या इतिहास के केवल सचेत उपस्थिति हैं।"
    ),
    QuizQuestion(
        514, "Identity / पहचान",
        "Identity without memory?",
        "स्मृति के बिना पहचान?",
        "In deep sleep, you have no memory and no identity, yet you exist peacefully. Identity is a costume worn during the waking state.",
        "गहरी नींद में, आपके पास कोई स्मृति और कोई पहचान नहीं होती, फिर भी आप शांतिपूर्वक मौजूद रहते हैं। पहचान जागृत अवस्था में पहना जाने वाला एक वेश है।"
    ),
    QuizQuestion(
        515, "Karma / कर्म",
        "Why past influences present?",
        "अतीत वर्तमान को क्यों प्रभावित करता है?",
        "Because the past is stored as energy (Karma) in the subconscious. It pushes us to act in familiar ways until we become conscious of it.",
        "क्योंकि अतीत अवचेतन में ऊर्जा (कर्म) के रूप में संग्रहीत है। यह हमें परिचित तरीकों से कार्य करने के लिए प्रेरित करता है जब तक कि हम इसके प्रति सचेत नहीं हो जाते।"
    ),
    QuizQuestion(
        516, "Psychology / मनोविज्ञान",
        "Where is memory stored?",
        "स्मृति कहाँ संग्रहीत होती है?",
        "Physically in the brain; subtly in the 'Chitta' (Storehouse of Consciousness). This is why memories can persist across lives.",
        "भौतिक रूप से मस्तिष्क में; सूक्ष्म रूप से 'चित्त' (चेतना के भंडार) में। यही कारण है कि यादें जन्मों तक बनी रह सकती हैं।"
    ),
    QuizQuestion(
        517, "Emotions / भावनाएं",
        "Why memories feel emotional?",
        "यादें भावनात्मक क्यों लगती हैं?",
        "Because we attach an identity to the event. The event is neutral; the 'I' that was hurt or happy creates the emotional charge.",
        "क्योंकि हम घटना के साथ एक पहचान जोड़ते हैं। घटना तटस्थ है; वह 'मैं' जिसे चोट लगी या खुशी हुई, भावनात्मक चार्ज पैदा करता है।"
    ),
    QuizQuestion(
        518, "Trauma / आघात",
        "Trauma without memory?",
        "स्मृति के बिना आघात?",
        "Yes. The body remembers (Samskara) even if the conscious mind forgets. The vibration of fear can remain in the nervous system.",
        "हाँ। शरीर याद रखता है (संस्कार) भले ही चेतन मन भूल जाए। भय का कंपन तंत्रिका तंत्र में बना रह सकता है।"
    ),
    QuizQuestion(
        519, "Health / स्वास्थ्य",
        "Is forgetting necessary?",
        "क्या भूलना जरूरी है?",
        "Yes. Forgetting is mental hygiene. If we remembered every second of our lives, the noise would make it impossible to function.",
        "हाँ। भूलना मानसिक स्वच्छता है। यदि हमें अपने जीवन का हर सेकंड याद रहता, तो शोर के कारण कार्य करना असंभव हो जाता।"
    ),
    QuizQuestion(
        520, "Moksha / मोक्ष",
        "Memory after realization?",
        "साक्षात्कार के बाद स्मृति?",
        "Memory remains as a functional library, but the emotional sting is gone. You remember the past like reading a book about someone else.",
        "स्मृति एक कार्यात्मक पुस्तकालय के रूप में रहती है, लेकिन भावनात्मक चुभन चली जाती है। आप अतीत को किसी और के बारे में किताब पढ़ने की तरह याद करते हैं।"
    ),

    // --- 521 to 530: Effort, Surrender & Practice ---
    QuizQuestion(
        521, "Sadhana / साधना",
        "Is effort a barrier?",
        "क्या प्रयास एक बाधा है?",
        "Initially, effort is the boat. Finally, you must leave the boat to step onto the land. Effort takes you to the edge of surrender.",
        "प्रारंभ में, प्रयास नाव है। अंत में, आपको जमीन पर उतरने के लिए नाव छोड़नी होगी। प्रयास आपको समर्पण के किनारे तक ले जाता है।"
    ),
    QuizQuestion(
        522, "Surrender / समर्पण",
        "Is surrender passive?",
        "क्या समर्पण निष्क्रिय है?",
        "No. Surrender is the most active state of alertness. It is actively saying 'Yes' to the present moment without resistance.",
        "नहीं। समर्पण सतर्कता की सबसे सक्रिय अवस्था है। यह बिना किसी प्रतिरोध के वर्तमान क्षण को सक्रिय रूप से 'हाँ' कहना है।"
    ),
    QuizQuestion(
        523, "Sadhana / साधना",
        "When to stop effort?",
        "प्रयास कब रोकें?",
        "Effort falls away naturally when meditation becomes effortless. You don't drop the effort; the effort drops you.",
        "जब ध्यान सहज हो जाता है तो प्रयास अपने आप छूट जाता है। आप प्रयास नहीं छोड़ते; प्रयास आपको छोड़ देता है।"
    ),
    QuizQuestion(
        524, "Sadhana / साधना",
        "Can surrender be practiced?",
        "क्या समर्पण का अभ्यास किया जा सकता है?",
        "Yes. By practicing 'Neti Neti' (Not this, Not this) or by constantly offering the sense of doership to the Divine (Karma Yoga).",
        "हाँ। 'नेति नेति' (यह नहीं, यह नहीं) का अभ्यास करके या कर्तापन के भाव को निरंतर परमात्मा को अर्पित करके (कर्म योग)।"
    ),
    QuizQuestion(
        525, "Discipline / अनुशासन",
        "Discipline vs Freedom?",
        "अनुशासन बनाम स्वतंत्रता?",
        "Discipline creates the banks of the river so the water of energy can flow freely to the ocean. Without banks, the water becomes a swamp.",
        "अनुशासन नदी के किनारे बनाता है ताकि ऊर्जा का पानी स्वतंत्र रूप से समुद्र की ओर बह सके। किनारों के बिना, पानी दलदल बन जाता है।"
    ),
    QuizQuestion(
        526, "Bhakti / भक्ति",
        "Devotion without belief?",
        "विश्वास के बिना भक्ति?",
        "Yes. You can be devoted to Truth or Beauty. Awe at the vastness of the universe is a form of devotion without a religious label.",
        "हाँ। आप सत्य या सौंदर्य के प्रति समर्पित हो सकते हैं। ब्रह्मांड की विशालता पर विस्मय धार्मिक लेबल के बिना भक्ति का एक रूप है।"
    ),
    QuizQuestion(
        527, "Inquiry / विचार",
        "Self-inquiry: Effort or observation?",
        "आत्म-विचार: प्रयास या अवलोकन?",
        "It starts as the effort to turn attention inward. It ends as pure observation where the observer dissolves.",
        "यह ध्यान को भीतर की ओर मोड़ने के प्रयास के रूप में शुरू होता है। यह शुद्ध अवलोकन के रूप में समाप्त होता है जहाँ अवलोकनकर्ता विलीन हो जाता है।"
    ),
    QuizQuestion(
        528, "Responsibility / जिम्मेदारी",
        "Surrender remove responsibility?",
        "समर्पण जिम्मेदारी हटाता है?",
        "No. It removes anxiety about the result. You still act, but as an instrument. A pen writes, but the writer is responsible.",
        "नहीं। यह परिणाम के बारे में चिंता को दूर करता है। आप अभी भी कार्य करते हैं, लेकिन एक उपकरण के रूप में। कलम लिखती है, लेकिन लेखक जिम्मेदार है।"
    ),
    QuizQuestion(
        529, "Grace / कृपा",
        "Is grace earned?",
        "क्या कृपा अर्जित की जाती है?",
        "Ramakrishna said: 'The winds of grace are always blowing, but you have to raise the sail.' Effort raises the sail.",
        "रामकृष्ण ने कहा: 'कृपा की हवाएं हमेशा बह रही हैं, लेकिन आपको पाल ऊपर उठाना होगा।' प्रयास पाल को ऊपर उठाता है।"
    ),
    QuizQuestion(
        530, "Karma / कर्म",
        "Can grace contradict karma?",
        "क्या कृपा कर्म का खंडन कर सकती है?",
        "Grace can soften the blow of karma. Like wearing a shoe to walk on thorns—the thorns are there, but the pain is gone.",
        "कृपा कर्म के प्रहार को नरम कर सकती है। जैसे कांटों पर चलने के लिए जूता पहनना—कांटे तो हैं, लेकिन दर्द गायब है।"
    ),

    // --- 531 to 540: Desire, Pleasure & Fulfillment ---
    QuizQuestion(
        531, "Desire / इच्छा",
        "Why desire arises?",
        "इच्छा क्यों उत्पन्न होती है?",
        "Because we feel incomplete. Desire is the symptom of forgetting our true nature which is 'Purnata' (Fullness).",
        "क्योंकि हम अपूर्ण महसूस करते हैं। इच्छा हमारे वास्तविक स्वभाव को भूलने का लक्षण है जो 'पूर्णता' है।"
    ),
    QuizQuestion(
        532, "Desire / इच्छा",
        "Root of desire?",
        "इच्छा की जड़?",
        "The root is the seeking for the Self. We mistakenly think the joy is in the object, but we are actually seeking the joy of our own Being.",
        "जड़ आत्मा की खोज है। हम गलती से सोचते हैं कि खुशी वस्तु में है, लेकिन वास्तव में हम अपने स्वयं के अस्तित्व के आनंद की तलाश कर रहे हैं।"
    ),
    QuizQuestion(
        533, "Suffering / दुख",
        "Desire without suffering?",
        "दुख के बिना इच्छा?",
        "Yes, as 'Preference'. You prefer tea over coffee, but if you don't get tea, you don't suffer. Suffering comes from 'Demand', not desire.",
        "हाँ, 'पसंद' के रूप में। आप कॉफी के बजाय चाय पसंद करते हैं, लेकिन अगर आपको चाय नहीं मिलती है, तो आप दुखी नहीं होते। दुख 'मांग' से आता है, इच्छा से नहीं।"
    ),
    QuizQuestion(
        534, "Joy / आनंद",
        "Pleasure vs Happiness?",
        "सुख बनाम खुशी?",
        "Pleasure is sensory and temporary. Happiness (Joy) is internal and can exist even without sensory stimulation.",
        "सुख संवेदी और अस्थायी है। खुशी (आनंद) आंतरिक है और संवेदी उत्तेजना के बिना भी मौजूद रह सकती है।"
    ),
    QuizQuestion(
        535, "Impermanence / अनित्यता",
        "Why pleasure fades?",
        "सुख फीका क्यों पड़ जाता है?",
        "Because it depends on contact between senses and objects. Both are changing constantly, so the contact cannot be permanent.",
        "क्योंकि यह इंद्रियों और वस्तुओं के बीच संपर्क पर निर्भर करता है। दोनों लगातार बदल रहे हैं, इसलिए संपर्क स्थायी नहीं हो सकता।"
    ),
    QuizQuestion(
        536, "Success / सफलता",
        "Fulfillment without achievement?",
        "उपलब्धि के बिना तृप्ति?",
        "Yes. Achievement satisfies the ego; Contentment (Santosha) satisfies the soul. You can be fulfilled just by breathing.",
        "हाँ। उपलब्धि अहंकार को संतुष्ट करती है; संतोष आत्मा को संतुष्ट करता है। आप केवल सांस लेकर भी तृप्त हो सकते हैं।"
    ),
    QuizQuestion(
        537, "Ambition / महत्वाकांक्षा",
        "Is ambition spiritual?",
        "क्या महत्वाकांक्षा आध्यात्मिक है?",
        "If it is ambition for the welfare of the world (Lokasangraha), it is spiritual. If it is for self-aggrandizement, it is bondage.",
        "यदि यह विश्व कल्याण (लोकसंग्रह) के लिए महत्वाकांक्षा है, तो यह आध्यात्मिक है। यदि यह आत्म-प्रशंसा के लिए है, तो यह बंधन है।"
    ),
    QuizQuestion(
        538, "Desire / इच्छा",
        "Desire end naturally?",
        "इच्छा स्वाभाविक रूप से समाप्त होती है?",
        "Yes. Like a toy drops from a child's hand when he finds a diamond. When you find inner bliss, worldly desires drop naturally.",
        "हाँ। जैसे हीरे को पाकर बच्चे के हाथ से खिलौना गिर जाता है। जब आप आंतरिक आनंद पा लेते हैं, तो सांसारिक इच्छाएं स्वाभाविक रूप से छूट जाती हैं।"
    ),
    QuizQuestion(
        539, "Energy / ऊर्जा",
        "Is desire energy?",
        "क्या इच्छा ऊर्जा है?",
        "Yes, it is 'Kama Shakti'. In Yoga, this same energy is sublimated up the spine to become 'Ojas' (Spiritual Power).",
        "हाँ, यह 'काम शक्ति' है। योग में, इसी ऊर्जा को रीढ़ की हड्डी के ऊपर उठाकर 'ओजस' (आध्यात्मिक शक्ति) में बदल दिया जाता है।"
    ),
    QuizQuestion(
        540, "Realization / साक्षात्कार",
        "Realization end desire?",
        "साक्षात्कार इच्छा को समाप्त करता है?",
        "It ends the *thirst* (Trishna). A realized person may still have desires (to eat, to create), but is not enslaved by them.",
        "यह *प्यास* (तृष्णा) को समाप्त करता है। एक ज्ञानी व्यक्ति की अभी भी इच्छाएं (खाने की, बनाने की) हो सकती हैं, लेकिन वह उनका गुलाम नहीं होता।"
    ),

    // --- 541 to 550: Emotions & Inner Life ---
    QuizQuestion(
        541, "Emotions / भावनाएं",
        "Why emotions arise suddenly?",
        "भावनाएं अचानक क्यों आती हैं?",
        "They are often triggered by unconscious associations. A sound or smell triggers a dormant memory file instantly.",
        "वे अक्सर अचेतन संघों (associations) द्वारा ट्रिगर होती हैं। एक आवाज या गंध तुरंत एक सुप्त स्मृति फ़ाइल को ट्रिगर करती है।"
    ),
    QuizQuestion(
        542, "Science / विज्ञान",
        "Chemical or Conscious?",
        "रासायनिक या सचेत?",
        "Chemicals are the vehicle; Consciousness is the driver. Emotions have a chemical correlate, but the *experiencer* is Consciousness.",
        "रसायन वाहन हैं; चेतना चालक है। भावनाओं का रासायनिक सहसंबंध होता है, लेकिन *अनुभवकर्ता* चेतना है।"
    ),
    QuizQuestion(
        543, "Mind / मन",
        "Why emotions overpower logic?",
        "भावनाएं तर्क पर हावी क्यों हो जाती हैं?",
        "Because emotions are older (evolutionarily) and carry more energy. Logic is a weak rider on a powerful elephant (Emotion).",
        "क्योंकि भावनाएं पुरानी (विकासात्मक रूप से) हैं और अधिक ऊर्जा वहन करती हैं। तर्क एक शक्तिशाली हाथी (भावना) पर बैठा कमजोर सवार है।"
    ),
    QuizQuestion(
        544, "Identity / पहचान",
        "Emotion without identity?",
        "पहचान के बिना भावना?",
        "Yes. You can feel anger arising like a storm, watch it pass, and not say 'I am angry'. You remain the sky watching the storm.",
        "हाँ। आप तूफान की तरह उठते हुए क्रोध को महसूस कर सकते हैं, उसे गुजरते हुए देख सकते हैं, और यह नहीं कह सकते कि 'मैं क्रोधित हूँ'। आप तूफान को देखते हुए आकाश बने रहते हैं।"
    ),
    QuizQuestion(
        545, "Psychology / मनोविज्ञान",
        "Is suppression harmful?",
        "क्या दमन हानिकारक है?",
        "Yes. Suppressed emotions go into the shadow (subconscious) and come out later as disease or explosion. Observation allows release.",
        "हाँ। दमित भावनाएं छाया (अवचेतन) में चली जाती हैं और बाद में बीमारी या विस्फोट के रूप में बाहर आती हैं। अवलोकन मुक्ति की अनुमति देता है।"
    ),
    QuizQuestion(
        546, "Wisdom / ज्ञान",
        "Can emotions be understood?",
        "क्या भावनाओं को समझा जा सकता है?",
        "Only by feeling them fully without reacting. To understand fire, you must observe it, not run from it or feed it.",
        "केवल प्रतिक्रिया किए बिना उन्हें पूरी तरह से महसूस करके। आग को समझने के लिए, आपको उसका निरीक्षण करना होगा, उससे भागना या उसे खिलाना नहीं।"
    ),
    QuizQuestion(
        547, "Expression / अभिव्यक्ति",
        "Do emotions seek expression?",
        "क्या भावनाएं अभिव्यक्ति चाहती हैं?",
        "Energy seeks movement (E-motion = Energy in motion). If blocked, it stagnates. If expressed or watched, it flows through.",
        "ऊर्जा गति चाहती है। यदि अवरुद्ध हो, तो यह स्थिर हो जाती है। यदि व्यक्त या देखा जाए, तो यह बह जाती है।"
    ),
    QuizQuestion(
        548, "Healing / उपचार",
        "Is healing required?",
        "क्या उपचार आवश्यक है?",
        "Yes. Awakening is difficult if the vessel is broken. Emotional healing creates a stable nervous system capable of holding high energy.",
        "हाँ। यदि पात्र टूटा हुआ है तो जागृति कठिन है। भावनात्मक उपचार एक स्थिर तंत्रिका तंत्र बनाता है जो उच्च ऊर्जा को धारण करने में सक्षम होता है।"
    ),
    QuizQuestion(
        549, "Peace / शांति",
        "Peace with strong emotions?",
        "तेज भावनाओं के साथ शांति?",
        "Yes. The ocean has huge waves on the surface but is silent at the depth. You can be the depth while the waves crash.",
        "हाँ। समुद्र की सतह पर विशाल लहरें होती हैं लेकिन गहराई में सन्नाटा होता है। जब लहरें टकराती हैं तो आप गहराई बन सकते हैं।"
    ),
    QuizQuestion(
        550, "Maturity / परिपक्वता",
        "What is emotional maturity?",
        "भावनात्मक परिपक्वता क्या है?",
        "The ability to hold space for your emotions without acting them out or judging them. It is equanimity (Samatvam).",
        "अपनी भावनाओं पर प्रतिक्रिया किए बिना या उनका न्याय किए बिना उन्हें धारण करने की क्षमता। यह समभाव (समत्वम्) है।"
    ),
    // --- 551 to 560: Habit, Conditioning & Change ---
    QuizQuestion(
        551, "Habits / आदतें",
        "Why are habits hard to break?",
        "आदतें छोड़ना मुश्किल क्यों है?",
        "Because they are deep neural and psychic grooves (Samskaras). The mind flows automatically into old channels like water flowing downhill.",
        "क्योंकि वे गहरी तंत्रिका और मानसिक लकीरें (संस्कार) हैं। मन पानी के ढलान की ओर बहने की तरह स्वचालित रूप से पुराने चैनलों में बहता है।"
    ),
    QuizQuestion(
        552, "Awareness / जागरूकता",
        "Conditioning vs Awareness?",
        "अनुकूलन बनाम जागरूकता?",
        "Conditioning is the past controlling the present. Awareness is the light of the present that dissolves the shadow of the past.",
        "अनुकूलन (Conditioning) अतीत द्वारा वर्तमान का नियंत्रण है। जागरूकता वर्तमान का प्रकाश है जो अतीत की छाया को मिटा देता है।"
    ),
    QuizQuestion(
        553, "Transformation / परिवर्तन",
        "Can awareness dissolve habits?",
        "क्या जागरूकता आदतों को खत्म कर सकती है?",
        "Yes. A habit needs unconsciousness to survive. If you watch a habit with total attention, it loses its power and withers away.",
        "हाँ। एक आदत को जीवित रहने के लिए बेहोशी की आवश्यकता होती है। यदि आप पूरी ध्यान से किसी आदत को देखते हैं, तो वह अपनी शक्ति खो देती है और मुरझा जाती है।"
    ),
    QuizQuestion(
        554, "Behavior / व्यवहार",
        "Why understanding doesn't change action?",
        "समझने से कार्य क्यों नहीं बदलता?",
        "Intellectual understanding is superficial. Transformation requires 'Bhava' (feeling) and repetition (Abhyasa) to rewrite the subconscious script.",
        "बौद्धिक समझ सतही है। परिवर्तन के लिए अवचेतन की पटकथा को फिर से लिखने के लिए 'भाव' (महसूस करना) और पुनरावृत्ति (अभ्यास) की आवश्यकता होती है।"
    ),
    QuizQuestion(
        555, "Memory / स्मृति",
        "Where are habits stored?",
        "आदतें कहाँ संग्रहीत होती हैं?",
        "In the 'Chitta' (Memory storehouse of the mind) and physically in the nervous system as synaptic connections.",
        " 'चित्त' (मन के स्मृति भंडार) में और भौतिक रूप से तंत्रिका तंत्र में सिन्वायवीय (synaptic) कनेक्शन के रूप में।"
    ),
    QuizQuestion(
        556, "Identity / पहचान",
        "Habits without identity?",
        "पहचान के बिना आदतें?",
        "Yes. You can drive a car (habit) without thinking 'I am the driver'. Useful habits remain as tools; harmful habits drop when the ego drops.",
        "हाँ। आप 'मैं ड्राइवर हूँ' सोचे बिना कार चला सकते हैं (आदत)। उपयोगी आदतें उपकरण के रूप में रहती हैं; अहंकार गिरने पर हानिकारक आदतें छूट जाती हैं।"
    ),
    QuizQuestion(
        557, "Willpower / इच्छाशक्ति",
        "Is willpower effective?",
        "क्या इच्छाशक्ति प्रभावी है?",
        "Willpower creates conflict (suppression). Awareness creates transformation. Willpower is a dam; Awareness is a new channel for the river.",
        "इच्छाशक्ति संघर्ष (दमन) पैदा करती है। जागरूकता परिवर्तन लाती है। इच्छाशक्ति एक बांध है; जागरूकता नदी के लिए एक नया चैनल है।"
    ),
    QuizQuestion(
        558, "Freedom / स्वतंत्रता",
        "Can conditioning end?",
        "क्या अनुकूलन समाप्त हो सकता है?",
        "Yes. This is 'Nirodha' in Yoga. When the mind ceases to spin in old patterns, it reflects the Self clearly.",
        "हाँ। योग में इसे 'निरोध' कहते हैं। जब मन पुराने पैटर्न में घूमना बंद कर देता है, तो वह आत्मा को स्पष्ट रूप से प्रतिबिंबित करता है।"
    ),
    QuizQuestion(
        559, "Growth / विकास",
        "Is change gradual?",
        "क्या परिवर्तन क्रमिक है?",
        "The preparation is gradual (Gradual Path), but the shift in perspective is often sudden (Direct Path). Like heating water slowly until it suddenly boils.",
        "तैयारी क्रमिक है, लेकिन दृष्टिकोण में बदलाव अक्सर अचानक होता है। जैसे पानी को धीरे-धीरे गर्म करना जब तक कि वह अचानक उबल न जाए।"
    ),
    QuizQuestion(
        560, "Insight / अंतर्दृष्टि",
        "Does insight transform life?",
        "क्या अंतर्दृष्टि जीवन बदल देती है?",
        "Insight opens the door, but you must walk through it. Without integrating insight into daily behavior, it remains a memory.",
        "अंतर्दृष्टि दरवाजा खोलती है, लेकिन आपको उससे गुजरना होगा। दैनिक व्यवहार में अंतर्दृष्टि को एकीकृत किए बिना, यह एक स्मृति बनी रहती है।"
    ),

    // --- 561 to 570: Daily Life & Spirituality ---
    QuizQuestion(
        561, "Lifestyle / जीवनशैली",
        "Spirituality in busy life?",
        "व्यस्त जीवन में आध्यात्मिकता?",
        "Make your work your worship (Karma Yoga). Spirituality is not what you do (rituals), but *how* you do it (with presence and love).",
        "अपने काम को ही पूजा बनाएं (कर्म योग)। आध्यात्मिकता वह नहीं है जो आप करते हैं (अनुष्ठान), बल्कि यह है कि आप इसे *कैसे* करते हैं (उपस्थिति और प्रेम के साथ)।"
    ),
    QuizQuestion(
        562, "Work / कार्य",
        "Can work be practice?",
        "क्या काम साधना हो सकता है?",
        "Yes. If you work without anxiety for the result and offer it to the Divine, every email and meeting becomes an offering (Yajna).",
        "हाँ। यदि आप परिणाम की चिंता किए बिना काम करते हैं और इसे परमात्मा को अर्पित करते हैं, तो हर ईमेल और बैठक एक यज्ञ बन जाती है।"
    ),
    QuizQuestion(
        563, "Routine / दिनचर्या",
        "Routine vs Awareness?",
        "दिनचर्या बनाम जागरूकता?",
        "Routine can dull awareness if done mechanically. But if used as a structure to maintain discipline, it supports awareness.",
        "यदि यंत्रवत किया जाए तो दिनचर्या जागरूकता को कुंद कर सकती है। लेकिन अगर अनुशासन बनाए रखने के लिए एक ढांचे के रूप में उपयोग किया जाए, तो यह जागरूकता का समर्थन करती है।"
    ),
    QuizQuestion(
        564, "Stress / तनाव",
        "Stress and Presence?",
        "तनाव और उपस्थिति?",
        "Stress is resistance to 'what is'. Presence is total acceptance of the moment. You cannot be stressed and present at the same time.",
        "तनाव 'जो है' उसका प्रतिरोध है। उपस्थिति वर्तमान क्षण की पूर्ण स्वीकृति है। आप एक ही समय में तनावग्रस्त और उपस्थित नहीं हो सकते।"
    ),
    QuizQuestion(
        565, "Productivity / उत्पादकता",
        "Is productivity spiritual?",
        "क्या उत्पादकता आध्यात्मिक है?",
        "Efficient action (Yoga Karmasu Kaushalam) is a sign of a clear mind. Laziness (Tamas) is not spiritual. Creating value is dharmic.",
        "कुशल कार्य (योगः कर्मसु कौशलम्) स्पष्ट मन का संकेत है। आलस्य (तमस) आध्यात्मिक नहीं है। मूल्य निर्माण करना धार्मिक है।"
    ),
    QuizQuestion(
        566, "Technology / तकनीक",
        "Technology distraction?",
        "तकनीकी भटकाव?",
        "Technology captures attention. Spirituality is the mastery of attention. Use technology as a tool, do not become its tool.",
        "तकनीक ध्यान खींचती है। आध्यात्मिकता ध्यान (attention) की महारत है। तकनीक को एक उपकरण के रूप में उपयोग करें, इसका उपकरण न बनें।"
    ),
    QuizQuestion(
        567, "Modernity / आधुनिकता",
        "Modern life vs Dharma?",
        "आधुनिक जीवन बनाम धर्म?",
        "The core principles (Truth, Compassion) are timeless. The application changes. You can follow Dharma in a suit just as well as in robes.",
        "मूल सिद्धांत (सत्य, करुणा) कालातीत हैं। अनुप्रयोग बदलता है। आप सूट में भी धर्म का पालन वैसे ही कर सकते हैं जैसे वस्त्रों में।"
    ),
    QuizQuestion(
        568, "Simplicity / सादगी",
        "Simplicity in complexity?",
        "जटिलता में सादगी?",
        "Simplicity is an internal state of non-clutter. You can manage complex systems externally while keeping the internal mind simple and empty.",
        "सादगी अव्यवस्था-मुक्त होने की आंतरिक स्थिति है। आप आंतरिक मन को सरल और खाली रखते हुए बाहरी रूप से जटिल प्रणालियों का प्रबंधन कर सकते हैं।"
    ),
    QuizQuestion(
        569, "Practicality / व्यावहारिकता",
        "Is spirituality impractical?",
        "क्या आध्यात्मिकता अव्यावहारिक है?",
        "No. It is the most practical. It gives you mental clarity, emotional stability, and stress resilience—assets in any field.",
        "नहीं। यह सबसे व्यावहारिक है। यह आपको मानसिक स्पष्टता, भावनात्मक स्थिरता और तनाव से उबरने की क्षमता देता है—जो किसी भी क्षेत्र में संपत्ति हैं।"
    ),
    QuizQuestion(
        570, "Focus / ध्यान",
        "Awareness in chaos?",
        "अराजकता में जागरूकता?",
        "The center of the cyclone is always still. Be the center. Chaos happens on the circumference; peace is at the core.",
        "चक्रवात का केंद्र हमेशा स्थिर होता है। केंद्र बनें। अराजकता परिधि पर होती है; शांति मूल में है।"
    ),

    // --- 571 to 580: Relationships & Society ---
    QuizQuestion(
        571, "Relationships / संबंध",
        "Relationships as mirrors?",
        "रिश्ते दर्पण के रूप में?",
        "Yes. What you hate in others is often a shadow aspect of yourself. Relationships reveal your hidden attachments and triggers.",
        "हाँ। आप दूसरों में जिससे नफरत करते हैं वह अक्सर आपका अपना छाया पक्ष होता है। रिश्ते आपके छिपे हुए जुड़ावों और ट्रिगर्स को प्रकट करते हैं।"
    ),
    QuizQuestion(
        572, "Conflict / संघर्ष",
        "Is conflict useful?",
        "क्या संघर्ष उपयोगी है?",
        "It exposes the ego. If you use conflict to inquire 'Who is hurt?', it becomes a door to awakening. If you blame, it binds.",
        "यह अहंकार को उजागर करता है। यदि आप संघर्ष का उपयोग यह पूछने के लिए करते हैं कि 'किसे चोट लगी है?', तो यह जागृति का द्वार बन जाता है। यदि आप दोष देते हैं, तो यह बांधता है।"
    ),
    QuizQuestion(
        573, "Growth / विकास",
        "Disagreement vs Growth?",
        "असहमति बनाम विकास?",
        "Disagreement forces you to expand your perspective. If everyone agreed with you, you would never learn anything new.",
        "असहमति आपको अपने दृष्टिकोण का विस्तार करने के लिए मजबूर करती है। यदि हर कोई आपसे सहमत होता, तो आप कभी कुछ नया नहीं सीखते।"
    ),
    QuizQuestion(
        574, "Awareness / जागरूकता",
        "Awareness in arguments?",
        "बहस में जागरूकता?",
        "Difficult but powerful. Watch the rising anger, the heat in the body, the desire to be right. Watching dissolves the reactivity.",
        "मुश्किल लेकिन शक्तिशाली। बढ़ते गुस्से, शरीर में गर्मी, सही होने की इच्छा को देखें। देखना प्रतिक्रियाशीलता को घोल देता है।"
    ),
    QuizQuestion(
        575, "Pain / दर्द",
        "Why close ones hurt?",
        "करीबी लोग चोट क्यों पहुँचाते हैं?",
        "Because our defenses are down and expectations are up. We give them the power to define our worth.",
        "क्योंकि हमारी सुरक्षा दीवारें नीचे होती हैं और उम्मीदें ऊपर। हम उन्हें अपने मूल्य को परिभाषित करने की शक्ति देते हैं।"
    ),
    QuizQuestion(
        576, "Love / प्रेम",
        "Love vs Expectation?",
        "प्रेम बनाम अपेक्षा?",
        "Expectation kills love. Love is giving without a bill. Expectation is a trade. True love is freedom for both.",
        "अपेक्षा प्रेम को मार देती है। प्रेम बिना बिल के देना है। अपेक्षा एक व्यापार है। सच्चा प्यार दोनों के लिए स्वतंत्रता है।"
    ),
    QuizQuestion(
        577, "Dependency / निर्भरता",
        "Is dependency natural?",
        "क्या निर्भरता स्वाभाविक है?",
        "For a child, yes. For an adult, spiritual dependency creates suffering. Wholeness lies in realizing your own completeness.",
        "बच्चे के लिए, हाँ। वयस्क के लिए, आध्यात्मिक निर्भरता दुख पैदा करती है। पूर्णता अपनी खुद की पूर्णता को महसूस करने में निहित है।"
    ),
    QuizQuestion(
        578, "Loneliness / अकेलापन",
        "Loneliness vs Solitude?",
        "अकेलापन बनाम एकांत?",
        "Loneliness is the pain of being alone (missing others). Solitude is the glory of being alone (enjoying oneself).",
        "अकेलापन अकेले होने का दर्द है (दूसरों की याद आना)। एकांत अकेले होने की महिमा है (स्वयं का आनंद लेना)।"
    ),
    QuizQuestion(
        579, "Community / समुदाय",
        "Is community essential?",
        "क्या समुदाय आवश्यक है?",
        "Sangha (Community) supports the sapling. But eventually, the tree must stand alone to face the sky. It helps, but the walk is yours.",
        "संघ (समुदाय) पौधे को सहारा देता है। लेकिन अंततः, पेड़ को आकाश का सामना करने के लिए अकेले खड़ा होना पड़ता है। यह मदद करता है, लेकिन चलना आपको ही है।"
    ),
    QuizQuestion(
        580, "Awakening / जागरण",
        "Awakening in relationships?",
        "रिश्तों में जागृति?",
        "Yes. Relationships are the yoga of love. Seeing the Divine in the other and dissolving the ego barrier is high sadhana.",
        "हाँ। रिश्ते प्रेम का योग हैं। दूसरे में ईश्वर को देखना और अहंकार की बाधा को घोलना उच्च साधना है।"
    ),

    // --- 581 to 590: Ethics, Action & Responsibility ---
    QuizQuestion(
        581, "Ethics / नीति",
        "Intuition or Rules?",
        "अंतर्ज्ञान या नियम?",
        "Rules (Dharma Shastras) are for training. Intuition (Inner Voice) is for the master. Follow rules until your intuition is purified.",
        "नियम (धर्म शास्त्र) प्रशिक्षण के लिए हैं। अंतर्ज्ञान (आंतरिक आवाज) गुरु के लिए है। नियमों का पालन तब तक करें जब तक कि आपका अंतर्ज्ञान शुद्ध न हो जाए।"
    ),
    QuizQuestion(
        582, "Morality / नैतिकता",
        "Ethics without God?",
        "ईश्वर के बिना नैतिकता?",
        "Possible based on empathy. 'I do not hurt you because I know how it feels.' But spiritual ethics goes deeper: 'I don't hurt you because you are Me.'",
        "सहानुभूति के आधार पर संभव है। 'मैं तुम्हें चोट नहीं पहुँचाता क्योंकि मैं जानता हूँ कि यह कैसा लगता है।' लेकिन आध्यात्मिक नैतिकता गहरी है: 'मैं तुम्हें चोट नहीं पहुँचाता क्योंकि तुम मैं ही हूँ।'"
    ),
    QuizQuestion(
        583, "Universality / सार्वभौमिकता",
        "Is morality universal?",
        "क्या नैतिकता सार्वभौमिक है?",
        "Core values (Truth, Non-violence) are universal. Social customs vary. Do not confuse custom with conscience.",
        "मूल मूल्य (सत्य, अहिंसा) सार्वभौमिक हैं। सामाजिक रीति-रिवाज भिन्न होते हैं। रीति-रिवाज को अंतरात्मा के साथ भ्रमित न करें।"
    ),
    QuizQuestion(
        584, "Karma / कर्म",
        "Unintentional harm?",
        "अनजाने में नुकसान?",
        "Karma creates reaction based on intent. Unintentional harm (like stepping on an ant) has a much lighter karmic weight than intentional harm.",
        "कर्म इरादे के आधार पर प्रतिक्रिया बनाता है। अनजाने में नुकसान (जैसे चींटी पर पैर रखना) का वजन जानबूझकर किए गए नुकसान की तुलना में बहुत हल्का होता है।"
    ),
    QuizQuestion(
        585, "Intention / इरादा",
        "Intention vs Outcome?",
        "इरादा बनाम परिणाम?",
        "Spiritually, intention (Sankalpa) matters most. You control the intent, not the outcome. A surgeon losing a patient is not a murderer.",
        "आध्यात्मिक रूप से, इरादा (संकल्प) सबसे ज्यादा मायने रखता है। आप इरादे को नियंत्रित करते हैं, परिणाम को नहीं। मरीज को खोने वाला सर्जन हत्यारा नहीं है।"
    ),
    QuizQuestion(
        586, "Unconscious / अचेतन",
        "Unconscious action?",
        "अचेतन कार्य?",
        "Most harm is done unconsciously. 'Forgive them, for they know not what they do.' Awareness transforms unconscious reaction into conscious action.",
        "अधिकांश नुकसान अचेतन रूप से किया जाता है। 'उन्हें क्षमा करें, क्योंकि वे नहीं जानते कि वे क्या कर रहे हैं।' जागरूकता अचेतन प्रतिक्रिया को सचेत कार्य में बदल देती है।"
    ),
    QuizQuestion(
        587, "Accountability / जवाबदेही",
        "Spiritual accountability?",
        "आध्यात्मिक जवाबदेही?",
        "You are accountable to your own Self (Atman). The inner witness knows everything. You cannot cheat the mirror.",
        "आप अपनी आत्मा के प्रति जवाबदेह हैं। आंतरिक साक्षी सब कुछ जानता है। आप दर्पण को धोखा नहीं दे सकते।"
    ),
    QuizQuestion(
        588, "Realization / साक्षात्कार",
        "Does realization change ethics?",
        "क्या साक्षात्कार नैतिकता बदलता है?",
        "The realized person becomes the embodiment of ethics. They do not follow rules; rules follow them.",
        "ज्ञानी व्यक्ति नैतिकता का अवतार बन जाता है। वे नियमों का पालन नहीं करते; नियम उनका पालन करते हैं।"
    ),
    QuizQuestion(
        589, "Wisdom / ज्ञान",
        "Can a realized person act wrongly?",
        "क्या ज्ञानी गलत कार्य कर सकता है?",
        "According to Dharma, no. A realized mind is free of greed and hate, so the root of wrong action is cut.",
        "धर्म के अनुसार, नहीं। एक ज्ञानी मन लोभ और घृणा से मुक्त होता है, इसलिए गलत कार्य की जड़ ही कट जाती है।"
    ),
    QuizQuestion(
        590, "Ethics / नीति",
        "Ethics after awakening?",
        "जागृति के बाद नैतिकता?",
        "Compassion becomes the only law. You act for the good of all (Sarva-bhuta-hite-ratah) automatically, like breathing.",
        "करुणा ही एकमात्र नियम बन जाती है। आप सभी के कल्याण (सर्व-भूत-हिते-रताः) के लिए स्वचालित रूप से कार्य करते हैं, जैसे सांस लेना।"
    ),

    // --- 591 to 600: Time, Death & Impermanence ---
    QuizQuestion(
        591, "Fear / भय",
        "Why impermanence scares?",
        "अनित्यता क्यों डराती है?",
        "Because the ego seeks security in permanence. We try to build stone castles on shifting sands. Fear is the resistance to flow.",
        "क्योंकि अहंकार स्थायित्व में सुरक्षा चाहता है। हम खिसकती रेत पर पत्थर के महल बनाने की कोशिश करते हैं। डर प्रवाह का प्रतिरोध है।"
    ),
    QuizQuestion(
        592, "Death / मृत्यु",
        "Is fear of death universal?",
        "क्या मृत्यु का भय सार्वभौमिक है?",
        "Yes, it is 'Abhinivesha' (clinging to life). It affects even the wise until they realize their true nature is birthless.",
        "हाँ, यह 'अभिनिवेश' (जीवन से चिपके रहना) है। यह ज्ञानियों को भी प्रभावित करता है जब तक कि वे यह महसूस न करें कि उनका वास्तविक स्वरूप अजन्मा है।"
    ),
    QuizQuestion(
        593, "Experience / अनुभव",
        "Conscious death?",
        "सचेत मृत्यु?",
        "Yes. It is possible to leave the body consciously (Mahasamadhi). For the Yogi, death is just casting off old clothes.",
        "हाँ। शरीर को सचेत रूप से छोड़ना संभव है (महासमाधि)। योगी के लिए, मृत्यु केवल पुराने कपड़े उतारना है।"
    ),
    QuizQuestion(
        594, "Transition / संक्रमण",
        "Ending or Transition?",
        "अंत या संक्रमण?",
        "Transition. Nothing in the universe is destroyed, only transformed. The soul moves to a new chapter of experience.",
        "संक्रमण। ब्रह्मांड में कुछ भी नष्ट नहीं होता, केवल परिवर्तित होता है। आत्मा अनुभव के एक नए अध्याय की ओर बढ़ती है।"
    ),
    QuizQuestion(
        595, "Awareness / जागरूकता",
        "Does awareness fear death?",
        "क्या जागरूकता मृत्यु से डरती है?",
        "No. Awareness watches the body die just as it watches the body sleep. The Watcher never dies.",
        "नहीं। जागरूकता शरीर को मरते हुए वैसे ही देखती है जैसे वह शरीर को सोते हुए देखती है। देखने वाला कभी नहीं मरता।"
    ),
    QuizQuestion(
        596, "Acceptance / स्वीकृति",
        "Acceptance remove fear?",
        "स्वीकृति भय को दूर करती है?",
        "Yes. When you accept death as a part of life, the frantic struggle ends. You can finally live fully because you are not afraid to end.",
        "हाँ। जब आप मृत्यु को जीवन के एक हिस्से के रूप में स्वीकार करते हैं, तो उन्मत्त संघर्ष समाप्त हो जाता है। आप अंततः पूरी तरह से जी सकते हैं क्योंकि आप अंत से डरते नहीं हैं।"
    ),
    QuizQuestion(
        597, "Life / जीवन",
        "Is death necessary?",
        "क्या मृत्यु आवश्यक है?",
        "Yes. Without death, there is no renewal. A flower must fall for the fruit to grow. Death is the cleaner of life.",
        "हाँ। मृत्यु के बिना, कोई नवीनीकरण नहीं है। फल उगाने के लिए फूल को गिरना ही होगा। मृत्यु जीवन की सफाई करती है।"
    ),
    QuizQuestion(
        598, "Beauty / सुंदरता",
        "Is impermanence beautiful?",
        "क्या अनित्यता सुंदर है?",
        "Yes. A sunset is beautiful *because* it doesn't last. If it stayed forever, we would ignore it. Mortality gives value to moments.",
        "हाँ। सूर्यास्त सुंदर है *क्योंकि* यह टिकता नहीं है। यदि यह हमेशा रहता, तो हम इसकी उपेक्षा करते। नश्वरता क्षणों को मूल्य देती है।"
    ),
    QuizQuestion(
        599, "Realization / साक्षात्कार",
        "Realization change death?",
        "साक्षात्कार मृत्यु को बदलता है?",
        "It changes the relationship with death. Death becomes a friendly horizon, a merging back into the Source, rather than a black hole.",
        "यह मृत्यु के साथ संबंध बदल देता है। मृत्यु एक ब्लैक होल के बजाय एक मित्रवत क्षितिज, स्रोत में वापस विलय बन जाती है।"
    ),
    QuizQuestion(
        600, "Teacher / शिक्षक",
        "Is death the ultimate teacher?",
        "क्या मृत्यु परम शिक्षक है?",
        "Yes. Thinking of death clarifies priorities instantly. It strips away the trivial and reveals what is truly important.",
        "हाँ। मृत्यु का विचार प्राथमिकताओं को तुरंत स्पष्ट करता है। यह तुच्छ को हटा देता है और जो वास्तव में महत्वपूर्ण है उसे प्रकट करता है।"
    ),
    // --- 601 to 610: Knowledge, Doubt & Certainty ---
    QuizQuestion(
        601, "Intellect / बुद्धि",
        "Is doubt a weakness?",
        "क्या संदेह कमजोरी है?",
        "Honest doubt is strength. It is the fuel for inquiry (Vichara). Only blind doubt (cynicism) blocks the path to Truth.",
        "ईमानदार संदेह ताकत है। यह विचार (आत्म-अन्वेषण) के लिए ईंधन है। केवल अंधा संदेह (निराशावाद) सत्य के मार्ग को रोकता है।"
    ),
    QuizQuestion(
        602, "Faith / श्रद्धा",
        "Doubt vs Faith?",
        "संदेह बनाम श्रद्धा?",
        "They coexist. Faith gives you the courage to walk the path; Doubt keeps you alert so you don't fall into false beliefs.",
        "वे सह-अस्तित्व में हैं। श्रद्धा आपको रास्ते पर चलने का साहस देती है; संदेह आपको सतर्क रखता है ताकि आप झूठे विश्वासों में न पड़ें।"
    ),
    QuizQuestion(
        603, "Certainty / निश्चितता",
        "Certainty in spirituality?",
        "आध्यात्मिकता में निश्चितता?",
        "True certainty comes from experience, not belief. You are certain you exist; you don't need a book to prove it. That is spiritual certainty.",
        "सच्ची निश्चितता अनुभव से आती है, विश्वास से नहीं। आप निश्चित हैं कि आप अस्तित्व में हैं; इसे साबित करने के लिए आपको किसी किताब की जरूरत नहीं है। यही आध्यात्मिक निश्चितता है।"
    ),
    QuizQuestion(
        604, "Ego / अहंकार",
        "Questioning as ego?",
        "अहंकार के रूप में प्रश्न पूछना?",
        "Sometimes. If you ask to prove others wrong, it is ego. If you ask to dissolve your own confusion, it is humility.",
        "कभी-कभी। यदि आप दूसरों को गलत साबित करने के लिए पूछते हैं, तो यह अहंकार है। यदि आप अपने भ्रम को दूर करने के लिए पूछते हैं, तो यह विनम्रता है।"
    ),
    QuizQuestion(
        605, "Silence / मौन",
        "When questioning stops?",
        "प्रश्न पूछना कब रुकता है?",
        "When the questioner dissolves. The mind is a question-making machine. When the mind sinks into the Heart, questions cease.",
        "जब प्रश्नकर्ता विलीन हो जाता है। मन प्रश्न बनाने की मशीन है। जब मन हृदय में डूब जाता है, तो प्रश्न समाप्त हो जाते हैं।"
    ),
    QuizQuestion(
        606, "Wisdom / ज्ञान",
        "Unknowing vs Truth?",
        "अज्ञान बनाम सत्य?",
        "Deep spiritual 'Unknowing' (Agnostos) is higher than intellectual knowing. It is standing in awe of the Mystery without trying to label it.",
        "गहरा आध्यात्मिक 'अज्ञान' (रहस्य) बौद्धिक ज्ञान से ऊंचा है। यह रहस्य को लेबल करने की कोशिश किए बिना विस्मय में खड़े होना है।"
    ),
    QuizQuestion(
        607, "Confusion / भ्रम",
        "Answers create confusion?",
        "उत्तर भ्रम पैदा करते हैं?",
        "Verbal answers often do. They just replace one concept with another. True clarity removes the need for an answer.",
        "मौखिक उत्तर अक्सर ऐसा करते हैं। वे बस एक अवधारणा को दूसरी से बदल देते हैं। सच्ची स्पष्टता उत्तर की आवश्यकता को ही हटा देती है।"
    ),
    QuizQuestion(
        608, "Realization / साक्षात्कार",
        "Clarity: Sudden or Gradual?",
        "स्पष्टता: अचानक या क्रमिक?",
        "Usually, the fog clears gradually, but the moment seeing the sun is sudden. Preparation is time-bound; realization is timeless.",
        "आमतौर पर, कोहरा धीरे-धीरे साफ होता है, लेकिन सूर्य को देखने का क्षण अचानक होता है। तैयारी समयबद्ध है; साक्षात्कार कालातीत है।"
    ),
    QuizQuestion(
        609, "Mystery / रहस्य",
        "Is mystery essential?",
        "क्या रहस्य आवश्यक है?",
        "Yes. If you could fully understand God with logic, He would be smaller than your mind. Mystery preserves the vastness of Truth.",
        "हाँ। यदि आप तर्क से ईश्वर को पूरी तरह समझ सकते, तो वह आपके मन से छोटा होता। रहस्य सत्य की विशालता को सुरक्षित रखता है।"
    ),
    QuizQuestion(
        610, "Truth / सत्य",
        "Can truth be final?",
        "क्या सत्य अंतिम हो सकता है?",
        "Concepts change, but Reality is final. The fire burns the same way today as it did 10,000 years ago. That is finality.",
        "अवधारणाएं बदलती हैं, लेकिन वास्तविकता अंतिम है। आग आज भी वैसे ही जलती है जैसे 10,000 साल पहले जलती थी। वह अंतिमता है।"
    ),

    // --- 611 to 620: God, Belief & Experience ---
    QuizQuestion(
        611, "Experience / अनुभव",
        "Direct experience of God?",
        "ईश्वर का प्रत्यक्ष अनुभव?",
        "Yes. Seeing the Self is seeing God. It is not seeing a figure in the sky, but feeling the Life that animates you.",
        "हाँ। स्वयं को देखना ईश्वर को देखना है। यह आकाश में कोई आकृति देखना नहीं है, बल्कि उस जीवन को महसूस करना है जो आपको चेतना देता है।"
    ),
    QuizQuestion(
        612, "Belief / विश्वास",
        "Belief vs Realization?",
        "विश्वास बनाम साक्षात्कार?",
        "Belief is holding a map. Realization is arriving at the destination. Belief can be shaken; Realization is unshakable.",
        "विश्वास नक्शा पकड़े रहना है। साक्षात्कार गंतव्य पर पहुंचना है। विश्वास को हिलाया जा सकता है; साक्षात्कार अटूट है।"
    ),
    QuizQuestion(
        613, "Atheism / नास्तिकता",
        "Atheists and awakening?",
        "नास्तिक और जागृति?",
        "Yes. You don't need to believe in 'God' to awaken. You just need to be interested in the Truth of what you are. Buddhism is non-theistic awakening.",
        "हाँ। जागने के लिए आपको 'ईश्वर' में विश्वास करने की आवश्यकता नहीं है। आपको बस इस सत्य में रुचि होनी चाहिए कि आप क्या हैं। बौद्ध धर्म गैर-आस्तिक जागृति है।"
    ),
    QuizQuestion(
        614, "Reality / वास्तविकता",
        "God: Concept vs Reality?",
        "ईश्वर: अवधारणा बनाम वास्तविकता?",
        " The word 'God' is a concept. The Reality to which it points is beyond concepts. Don't eat the menu; eat the food.",
        " 'ईश्वर' शब्द एक अवधारणा है। वह वास्तविकता जिसकी ओर यह इशारा करता है, अवधारणाओं से परे है। मेनू मत खाओ; खाना खाओ।"
    ),
    QuizQuestion(
        615, "Scripture / शास्त्र",
        "Knowing without scripture?",
        "शास्त्र के बिना जानना?",
        "Yes. Scriptures are records of others' experiences. You have the same laboratory (your body/mind) to discover the same truths.",
        "हाँ। शास्त्र दूसरों के अनुभवों के रिकॉर्ड हैं। उन्हीं सत्यों को खोजने के लिए आपके पास वही प्रयोगशाला (आपका शरीर/मन) है।"
    ),
    QuizQuestion(
        616, "Memory / स्मृति",
        "Discovery or Remembrance?",
        "खोज या स्मरण?",
        "It is Remembrance (Smriti). You are not becoming something new; you are remembering who you have always been but forgot.",
        "यह स्मरण (स्मृति) है। आप कुछ नया नहीं बन रहे हैं; आप याद कर रहे हैं कि आप हमेशा से कौन थे लेकिन भूल गए थे।"
    ),
    QuizQuestion(
        617, "Grace / कृपा",
        "Gradual revelation?",
        "क्रमिक रहस्योद्घाटन?",
        "God reveals Himself as much as you can handle. Too much light blinds the eye. He removes the veils one by one.",
        "ईश्वर खुद को उतना ही प्रकट करते हैं जितना आप संभाल सकते हैं। बहुत अधिक प्रकाश आंख को अंधा कर देता है। वे एक-एक करके पर्दे हटाते हैं।"
    ),
    QuizQuestion(
        618, "The Absolute / परब्रह्म",
        "Beyond experience?",
        "अनुभव से परे?",
        "Yes. An experience has a beginning and end. God is the Experiencer. You cannot 'experience' the Experiencer; you can only BE it.",
        "हाँ। एक अनुभव की शुरुआत और अंत होता है। ईश्वर अनुभवकर्ता है। आप अनुभवकर्ता का 'अनुभव' नहीं कर सकते; आप केवल 'वह' हो सकते हैं।"
    ),
    QuizQuestion(
        619, "Doubt / संदेह",
        "Honest doubt?",
        "ईमानदार संदेह?",
        "God loves honest doubt more than fake belief. Honest doubt implies a sincere search for truth.",
        "ईश्वर नकली विश्वास से ज्यादा ईमानदार संदेह को पसंद करते हैं। ईमानदार संदेह सत्य के लिए एक सच्ची खोज का संकेत देता है।"
    ),
    QuizQuestion(
        620, "Intimacy / निकटता",
        "God closer than self?",
        "ईश्वर स्वयं से भी निकट?",
        "Yes. He is the 'Ear of the ear, the Mind of the mind'. He is the very awareness listening to this sentence right now.",
        "हाँ। वह 'कान का कान, मन का मन' है। वह वही जागरूकता है जो अभी इस वाक्य को सुन रही है।"
    ),

    // --- 621 to 630: Liberation - Subtle Questions ---
    QuizQuestion(
        621, "Personality / व्यक्तित्व",
        "Personality after liberation?",
        "मुक्ति के बाद व्यक्तित्व?",
        "It continues like a fan spinning after the plug is pulled. It has momentum but no new driving force (ego). It becomes simple and natural.",
        "यह प्लग निकालने के बाद भी घूमते हुए पंखे की तरह जारी रहता है। इसमें गति होती है लेकिन कोई नई प्रेरक शक्ति (अहंकार) नहीं होती। यह सरल और स्वाभाविक हो जाता है।"
    ),
    QuizQuestion(
        622, "Suffering / दुख",
        "End of psychological pain?",
        "मानसिक पीड़ा का अंत?",
        "Yes. Physical pain remains (body), but psychological suffering ('Why me?') ends because there is no 'me' to defend.",
        "हाँ। शारीरिक दर्द रहता है (शरीर), लेकिन मनोवैज्ञानिक पीड़ा ('मैं ही क्यों?') समाप्त हो जाती है क्योंकि बचाव के लिए कोई 'मैं' नहीं है।"
    ),
    QuizQuestion(
        623, "Awakening / जागरण",
        "Accidental awakening?",
        "आकस्मिक जागृति?",
        "It appears accidental, but it is usually the fruit of lifetime of unconscious preparation or grace. 'Grace is an accident, but practice makes you accident-prone.'",
        "यह आकस्मिक प्रतीत होता है, लेकिन यह आमतौर पर जीवन भर की अचेतन तैयारी या कृपा का फल है। 'कृपा एक दुर्घटना है, लेकिन अभ्यास आपको दुर्घटना-प्रवण बनाता है।'"
    ),
    QuizQuestion(
        624, "Permanence / स्थायित्व",
        "Is awakening reversible?",
        "क्या जागृति प्रतिवर्ती है?",
        "No. You can fall back into old habits, but you cannot un-see the Truth. The illusion is broken forever.",
        "नहीं। आप पुरानी आदतों में वापस आ सकते हैं, लेकिन आप सत्य को अनदेखा नहीं कर सकते। भ्रम हमेशा के लिए टूट चुका है।"
    ),
    QuizQuestion(
        625, "Life / जीवन",
        "Awakening destabilize life?",
        "जागृति जीवन को अस्थिर करती है?",
        "Initially, yes. Structures built on lies (ego) collapse. Relationships and jobs may change as you align with Truth.",
        "शुरुआत में, हाँ। झूठ (अहंकार) पर बने ढांचे ढह जाते हैं। जैसे-जैसे आप सत्य के साथ संरेखित होते हैं, रिश्ते और नौकरियां बदल सकती हैं।"
    ),
    QuizQuestion(
        626, "Recognition / पहचान",
        "Visible to others?",
        "दूसरों को दिखाई देता है?",
        "Not always. A realized being leaves no footprints in the air. Only those with eyes to see will notice the stillness.",
        "हमेशा नहीं। एक ज्ञानी हवा में कोई पदचिह्न नहीं छोड़ता। केवल देखने वाली आंखों वाले ही उस स्थिरता को नोटिस करेंगे।"
    ),
    QuizQuestion(
        627, "Ethics / नीति",
        "Moral purity requirement?",
        "नैतिक पवित्रता की आवश्यकता?",
        "Purity quiets the mind, making realization possible. A chaotic, immoral mind is too noisy to hear the whisper of the Self.",
        "पवित्रता मन को शांत करती है, जिससे साक्षात्कार संभव होता है। एक अराजक, अनैतिक मन आत्मा की फुसफुसाहट सुनने के लिए बहुत शोरगुल वाला होता है।"
    ),
    QuizQuestion(
        628, "Lifestyle / जीवनशैली",
        "Ordinary life awakening?",
        "साधारण जीवन में जागृति?",
        "Yes. Most awakened people are not gurus on stages. They are grandmothers, gardeners, and bus drivers living in total presence.",
        "हाँ। अधिकांश जागृत लोग मंचों पर गुरु नहीं होते। वे पूर्ण उपस्थिति में रहने वाली दादी, माली और बस ड्राइवर होते हैं।"
    ),
    QuizQuestion(
        629, "Nature / प्रकृति",
        "Rarity vs Natural?",
        "दुर्लभता बनाम स्वाभाविकता?",
        "It is rare only because we are distracted. In reality, it is the most natural state. Being asleep is the effort; waking up is dropping the effort.",
        "यह केवल इसलिए दुर्लभ है क्योंकि हम विचलित हैं। वास्तव में, यह सबसे स्वाभाविक अवस्था है। सोए रहना प्रयास है; जागना प्रयास छोड़ना है।"
    ),
    QuizQuestion(
        630, "Growth / विकास",
        "End of growth?",
        "विकास का अंत?",
        "End of 'becoming' someone else. Beginning of expanding in love and wisdom. The flower has bloomed; now it spreads fragrance.",
        "कुछ और 'बनने' का अंत। प्रेम और ज्ञान में विस्तार की शुरुआत। फूल खिल चुका है; अब वह सुगंध फैलाता है।"
    ),

    // --- 631 to 640: Paradox & Non-Duality ---
    QuizQuestion(
        631, "Seeking / खोज",
        "Seeking what is here?",
        "जो यहाँ है उसे खोजना?",
        "It is the cosmic joke. You are seeking your glasses while wearing them. The seeking itself creates the distance.",
        "यह एक लौकिक मजाक है। आप अपना चश्मा पहने हुए उसे ढूंढ रहे हैं। खोज ही दूरी पैदा करती है।"
    ),
    QuizQuestion(
        632, "Ego / अहंकार",
        "Who seeks if self is illusion?",
        "यदि स्वयं भ्रम है तो कौन खोजता है?",
        "The dream-ego seeks. When it finds the Truth, the seeker dissolves. The search ends with the disappearance of the searcher.",
        "स्वप्न-अहंकार खोजता है। जब उसे सत्य मिल जाता है, तो साधक विलीन हो जाता है। खोजकर्ता के गायब होने के साथ खोज समाप्त हो जाती है।"
    ),
    QuizQuestion(
        633, "Effort / प्रयास",
        "Effort to effortlessness?",
        "प्रयास से सहजता तक?",
        "You use a thorn to remove a thorn embedded in your foot, then throw both away. You use effort to remove laziness, then drop effort.",
        "आप अपने पैर में गड़े कांटे को निकालने के लिए एक कांटे का उपयोग करते हैं, फिर दोनों को फेंक देते हैं। आप आलस्य को दूर करने के लिए प्रयास का उपयोग करते हैं, फिर प्रयास छोड़ देते हैं।"
    ),
    QuizQuestion(
        634, "Duality / द्वैत",
        "Duality in Non-duality?",
        "अद्वैत में द्वैत?",
        "Non-duality includes duality. The ocean (One) includes millions of waves (Many). It is not 'One against Many', it is 'One appearing as Many'.",
        "अद्वैत में द्वैत शामिल है। महासागर (एक) में लाखों लहरें (अनेक) शामिल हैं। यह 'अनेक के खिलाफ एक' नहीं है, यह 'अनेक के रूप में प्रकट होने वाला एक' है।"
    ),
    QuizQuestion(
        635, "Language / भाषा",
        "Language and Truth?",
        "भाषा और सत्य?",
        "Language cuts reality into pieces (Subject/Object). Truth is whole. Language can only hint at Truth; silence conveys it.",
        "भाषा वास्तविकता को टुकड़ों (विषय/वस्तु) में काटती है। सत्य पूर्ण है। भाषा केवल सत्य का संकेत दे सकती है; मौन इसे व्यक्त करता है।"
    ),
    QuizQuestion(
        636, "Logic / तर्क",
        "Paradox as limitation?",
        "विरोधाभास एक सीमा है?",
        "No, paradox is the hallmark of Truth. Light is both particle and wave. God is both Form and Formless. Paradox breaks the rigid mind.",
        "नहीं, विरोधाभास सत्य की पहचान है। प्रकाश कण और तरंग दोनों है। ईश्वर साकार और निराकार दोनों है। विरोधाभास कठोर मन को तोड़ता है।"
    ),
    QuizQuestion(
        637, "Truth / सत्य",
        "Contradiction pointing to truth?",
        "सत्य की ओर इशारा करता विरोधाभास?",
        "Yes. Zen Koans use contradictions to stop the thinking mind, forcing a leap into intuitive knowing.",
        "हाँ। ज़ेन कोआन सोचने वाले मन को रोकने के लिए विरोधाभासों का उपयोग करते हैं, जिससे अंतर्ज्ञान में छलांग लगाने के लिए मजबूर होना पड़ता है।"
    ),
    QuizQuestion(
        638, "Understanding / समझ",
        "Intellectual vs Experiential?",
        "बौद्धिक बनाम अनुभवजन्य?",
        "Intellect knows the chemical formula of water (H2O). Experience is drinking the water to quench thirst.",
        "बुद्धि पानी के रासायनिक सूत्र (H2O) को जानती है। अनुभव प्यास बुझाने के लिए पानी पीना है।"
    ),
    QuizQuestion(
        639, "Oneness / एकता",
        "Diversity in Oneness?",
        "एकता में विविधता?",
        "Yes. Unity does not mean uniformity. Your hand has five different fingers, but they are all one hand.",
        "हाँ। एकता का अर्थ एकरूपता नहीं है। आपके हाथ में पांच अलग-अलग उंगलियां हैं, लेकिन वे सभी एक ही हाथ हैं।"
    ),
    QuizQuestion(
        640, "Experience / अनुभव",
        "Separation necessary?",
        "अलगाव आवश्यक है?",
        "Yes, for the Lila (Play). You cannot play hide and seek alone. God pretends to be separate to enjoy the relationship.",
        "हाँ, लीला (खेल) के लिए। आप अकेले लुका-छिपी नहीं खेल सकते। ईश्वर संबंध का आनंद लेने के लिए अलग होने का नाटक करते हैं।"
    ),

    // --- 641 to 650: Silence, Stillness & Being ---
    QuizQuestion(
        641, "Stillness / स्थिरता",
        "Familiarity of stillness?",
        "स्थिरता का परिचय?",
        "It feels familiar because it is Home. We have been running away from home for so long that stopping feels strange, yet deeply right.",
        "यह परिचित लगता है क्योंकि यह घर है। हम इतने लंबे समय से घर से भाग रहे हैं कि रुकना अजीब लगता है, फिर भी गहरा सही लगता है।"
    ),
    QuizQuestion(
        642, "Silence / मौन",
        "Empty or full silence?",
        "खाली या भरा हुआ मौन?",
        "It is a full silence (Purna). It is not the absence of noise, but the presence of vibrant awareness. It is pregnant with everything.",
        "यह एक पूर्ण मौन (पूर्ण) है। यह शोर की अनुपस्थिति नहीं है, बल्कि जीवंत जागरूकता की उपस्थिति है। यह सब कुछ से गर्भवती है।"
    ),
    QuizQuestion(
        643, "Silence / मौन",
        "Depth of silence?",
        "मौन की गहराई?",
        "Silence has no bottom. You can fall into it forever. It is the infinite void (Shiva) from which creation springs.",
        "मौन का कोई तल नहीं है। आप इसमें हमेशा के लिए गिर सकते हैं। यह अनंत शून्य (शिव) है जिससे सृष्टि उत्पन्न होती है।"
    ),
    QuizQuestion(
        644, "Truth / सत्य",
        "Communicating truth?",
        "सत्य का संचार?",
        "The highest teaching is silence (Dakshinamurti). Words can be misunderstood; energetic silence transmits the state directly.",
        "सर्वोच्च शिक्षा मौन (दक्षिणामूर्ति) है। शब्दों को गलत समझा जा सकता है; ऊर्जावान मौन सीधे अवस्था को प्रसारित करता है।"
    ),
    QuizQuestion(
        645, "Silence / मौन",
        "Silence in noise?",
        "शोर में मौन?",
        "Yes. True silence is internal. You can be in a market, but if you are the Witness, the internal silence remains unbroken.",
        "हाँ। सच्चा मौन आंतरिक है। आप बाजार में हो सकते हैं, लेकिन यदि आप साक्षी हैं, तो आंतरिक मौन अखंड रहता है।"
    ),
    QuizQuestion(
        646, "Thought / विचार",
        "Background of thought?",
        "विचार की पृष्ठभूमि?",
        "Silence is the canvas; thoughts are the painting. We focus on the painting and miss the canvas. Shift focus to the background.",
        "मौन कैनवास है; विचार पेंटिंग हैं। हम पेंटिंग पर ध्यान केंद्रित करते हैं और कैनवास को याद करते हैं। पृष्ठभूमि पर ध्यान केंद्रित करें।"
    ),
    QuizQuestion(
        647, "Sadhana / साधना",
        "Cultivating silence?",
        "मौन विकसित करना?",
        "You cannot create silence; it is already there. You can only cease the noise. Like clearing mud from a pond to see the water.",
        "आप मौन नहीं बना सकते; यह पहले से ही वहां है। आप केवल शोर को रोक सकते हैं। जैसे पानी देखने के लिए तालाब से कीचड़ साफ करना।"
    ),
    QuizQuestion(
        648, "Peace / शांति",
        "Peacefulness of silence?",
        "मौन की शांति?",
        "It is peaceful because there is no conflict in silence. Conflict needs two thoughts rubbing against each other.",
        "यह शांतिपूर्ण है क्योंकि मौन में कोई संघर्ष नहीं है। संघर्ष के लिए दो विचारों को एक दूसरे से टकराने की आवश्यकता होती है।"
    ),
    QuizQuestion(
        649, "Awareness / जागरूकता",
        "Silence as Awareness?",
        "जागरूकता के रूप में मौन?",
        "They are synonyms. Awareness is silent knowing. It knows without thinking.",
        "वे पर्यायवाची हैं। जागरूकता मौन ज्ञान है। यह बिना सोचे जानता है।"
    ),
    QuizQuestion(
        650, "Teaching / शिक्षा",
        "Final teaching?",
        "अंतिम शिक्षा?",
        " 'Be Still and Know that I am God'. Stillness is the gateway to the Divine.",
        " 'स्थिर रहो और जानो कि मैं ही ईश्वर हूँ'। स्थिरता परमात्मा का द्वार है।"
    ),
    // --- 651 to 660: After Awakening (Life in the World) ---
    QuizQuestion(
        651, "Action / कर्म",
        "Motivation after awakening?",
        "जागृति के बाद प्रेरणा?",
        "Compassion and Lila (Divine Play). The awakened one acts not for personal gain, but for the good of all (Lokasangraha).",
        "करुणा और लीला। जागृत व्यक्ति व्यक्तिगत लाभ के लिए नहीं, बल्कि सबके भले (लोकसंग्रह) के लिए कार्य करता है।"
    ),
    QuizQuestion(
        652, "Ambition / महत्वाकांक्षा",
        "Does ambition survive?",
        "क्या महत्वाकांक्षा बची रहती है?",
        "Selfish ambition dissolves. However, a divine drive to serve or create may remain, but without anxiety about the result.",
        "स्वार्थी महत्वाकांक्षा विलीन हो जाती है। हालाँकि, सेवा या सृजन करने की दिव्य प्रेरणा बनी रह सकती है, लेकिन परिणाम की चिंता किए बिना।"
    ),
    QuizQuestion(
        653, "Attachment / मोह",
        "Goals without attachment?",
        "आसक्ति के बिना लक्ष्य?",
        "Yes. You play the game with full intensity, but if you lose, you smile. The joy is in the playing, not the winning.",
        "हाँ। आप पूरी शिद्दत से खेल खेलते हैं, लेकिन हारने पर मुस्कुराते हैं। आनंद खेलने में है, जीतने में नहीं।"
    ),
    QuizQuestion(
        654, "Simplicity / सादगी",
        "Does awakening simplify life?",
        "क्या जागृति जीवन को सरल बनाती है?",
        "Yes. Internal clutter (wants/fears) drops, so external life naturally becomes simpler and less chaotic.",
        "हाँ। आंतरिक अव्यवस्था (इच्छाएं/डर) कम हो जाती है, इसलिए बाहरी जीवन स्वाभाविक रूप से सरल और कम अराजक हो जाता है।"
    ),
    QuizQuestion(
        655, "Sensitivity / संवेदनशीलता",
        "Does sensitivity increase?",
        "क्या संवेदनशीलता बढ़ती है?",
        "Yes. You feel the pain and joy of others as your own. But you also have the vastness of space to hold it without breaking.",
        "हाँ। आप दूसरों के दर्द और खुशी को अपना महसूस करते हैं। लेकिन आपके पास इसे बिना टूटे धारण करने के लिए आकाश जैसी विशालता भी होती है।"
    ),
    QuizQuestion(
        656, "Fear / भय",
        "Fear removal complete?",
        "भय पूरी तरह समाप्त?",
        "The psychological fear of death and social rejection vanishes because the Ego (the target of fear) is seen as an illusion.",
        "मृत्यु और सामाजिक अस्वीकृति का मनोवैज्ञानिक भय गायब हो जाता है क्योंकि अहंकार (भय का लक्ष्य) एक भ्रम के रूप में देखा जाता है।"
    ),
    QuizQuestion(
        657, "Perfection / पूर्णता",
        "Do awakened make mistakes?",
        "क्या जागृत लोग गलतियाँ करते हैं?",
        "They can make functional mistakes (forgetting keys), but not moral mistakes (acting out of hatred or greed).",
        "वे कार्यात्मक गलतियाँ (चाबी भूलना) कर सकते हैं, लेकिन नैतिक गलतियाँ (घृणा या लोभ से कार्य करना) नहीं।"
    ),
    QuizQuestion(
        658, "Humility / विनम्रता",
        "Is humility natural?",
        "क्या विनम्रता स्वाभाविक है?",
        "Yes. Humility is not an act; it is the absence of the 'I' who claims credit. The awakened one knows 'Power flows through me, it is not mine.'",
        "हाँ। विनम्रता कोई नाटक नहीं है; यह उस 'मैं' की अनुपस्थिति है जो श्रेय लेता है। जागृत व्यक्ति जानता है 'शक्ति मेरे माध्यम से बहती है, यह मेरी नहीं है।'"
    ),
    QuizQuestion(
        659, "Compassion / करुणा",
        "Compassion deepen?",
        "करुणा गहरी होती है?",
        "Yes. True compassion is knowing that the other is You. You don't just 'help' others; you serve your own Self in another form.",
        "हाँ। सच्ची करुणा यह जानना है कि दूसरा 'आप' ही हैं। आप केवल दूसरों की 'मदद' नहीं करते; आप दूसरे रूप में अपनी ही आत्मा की सेवा करते हैं।"
    ),
    QuizQuestion(
        660, "Success / सफलता",
        "Coexist with success?",
        "सफलता के साथ सह-अस्तित्व?",
        "Yes. King Janaka lived in a palace but was liberated. Success is external clothing; liberation is the skin underneath.",
        "हाँ। राजा जनक महल में रहते थे लेकिन मुक्त थे। सफलता बाहरी वस्त्र है; मुक्ति उसके नीचे की त्वचा है।"
    ),

    // --- 661 to 670: Living Truth ---
    QuizQuestion(
        661, "Truth / सत्य",
        "Living without preaching?",
        "उपदेश दिए बिना जीना?",
        "The highest teaching is your vibration. A burning candle does not need to preach about light; it just shines.",
        "सर्वोच्च शिक्षा आपका कंपन (Vibration) है। जलती हुई मोमबत्ती को प्रकाश के बारे में उपदेश देने की आवश्यकता नहीं होती; वह बस चमकती है।"
    ),
    QuizQuestion(
        662, "Teaching / शिक्षा",
        "Living vs Teaching?",
        "जीना बनाम सिखाना?",
        "Being Truth is more powerful than speaking Truth. Words inform; Presence transforms.",
        "सत्य होना सत्य बोलने से अधिक शक्तिशाली है। शब्द सूचित करते हैं; उपस्थिति परिवर्तन करती है।"
    ),
    QuizQuestion(
        663, "Action / कर्म",
        "Unconscious truth?",
        "अचेतन सत्य?",
        "No. Truth requires alertness. A habit of telling the truth is good, but conscious honesty in the moment is spiritual.",
        "नहीं। सत्य के लिए सतर्कता की आवश्यकता होती है। सच बोलने की आदत अच्छी है, लेकिन क्षण में सचेत ईमानदारी आध्यात्मिक है।"
    ),
    QuizQuestion(
        664, "Authenticity / प्रमाणिकता",
        "Is authenticity risky?",
        "क्या प्रमाणिकता जोखिम भरी है?",
        "To the ego, yes. You might lose people who liked your mask. But you gain the freedom of never having to hide.",
        "अहंकार के लिए, हाँ। आप उन लोगों को खो सकते हैं जो आपके मुखौटे को पसंद करते थे। लेकिन आप कभी भी न छिपने की स्वतंत्रता प्राप्त करते हैं।"
    ),
    QuizQuestion(
        665, "Society / समाज",
        "Conflict with social norms?",
        "सामाजिक मानदंडों से संघर्ष?",
        "Often yes. Society follows custom; Truth follows conscience. Prahlad disobeyed his father to follow the Truth.",
        "अक्सर हाँ। समाज रीति-रिवाजों का पालन करता है; सत्य अंतरात्मा का पालन करता है। प्रह्लाद ने सत्य का पालन करने के लिए अपने पिता की अवज्ञा की।"
    ),
    QuizQuestion(
        666, "Dharma / धर्म",
        "Is honesty dharmic?",
        "क्या ईमानदारी धार्मिक है?",
        "Satya (Truth) is the root of Dharma. Without honesty to oneself, no spiritual growth is possible.",
        "सत्य धर्म की जड़ है। स्वयं के प्रति ईमानदारी के बिना, कोई आध्यात्मिक विकास संभव नहीं है।"
    ),
    QuizQuestion(
        667, "Silence / मौन",
        "Silence truer than speech?",
        "मौन वाणी से अधिक सच्चा?",
        "Silence does not distort. Words always limit the limitless. Silence conveys the essence that words miss.",
        "मौन विकृत नहीं करता। शब्द हमेशा असीमित को सीमित करते हैं। मौन वह सार व्यक्त करता है जो शब्द चूक जाते हैं।"
    ),
    QuizQuestion(
        668, "Wisdom / ज्ञान",
        "Is simplicity wisdom?",
        "क्या सादगी बुद्धिमानी है?",
        "Yes. Wisdom sees the essential and ignores the rest. Complexity is often a sign of confusion trying to look smart.",
        "हाँ। बुद्धिमानी आवश्यक को देखती है और बाकी की उपेक्षा करती है। जटिलता अक्सर भ्रम का संकेत है जो स्मार्ट दिखने की कोशिश कर रहा है।"
    ),
    QuizQuestion(
        669, "Joy / आनंद",
        "Joy without reason?",
        "बिना कारण खुशी?",
        "Yes. 'Ahaituki Bhakti'. The nature of the Self is Ananda (Bliss). It does not need an external cause to be happy.",
        "हाँ। 'अहैतुकी भक्ति'। आत्मा का स्वभाव आनंद है। इसे खुश रहने के लिए किसी बाहरी कारण की आवश्यकता नहीं है।"
    ),
    QuizQuestion(
        670, "Presence / उपस्थिति",
        "Is presence enough?",
        "क्या उपस्थिति पर्याप्त है?",
        "Your silent presence can heal others more than your advice. Just being there as a space of love is high service.",
        "आपकी मौन उपस्थिति आपकी सलाह से अधिक दूसरों को ठीक कर सकती है। बस प्रेम के स्थान के रूप में वहां होना ही उच्च सेवा है।"
    ),

    // --- 671 to 680: Final Inquiries ---
    QuizQuestion(
        671, "Life / जीवन",
        "Most essential in life?",
        "जीवन में सबसे आवश्यक?",
        "Self-Knowledge (Atma-Jnana). If you win the whole world but lose your Self, you have gained nothing.",
        "आत्म-ज्ञान। यदि आप पूरी दुनिया जीत लेते हैं लेकिन अपनी आत्मा को खो देते हैं, तो आपने कुछ भी हासिल नहीं किया है।"
    ),
    QuizQuestion(
        672, "Happiness / खुशी",
        "Seeking happiness misguided?",
        "खुशी की खोज गुमराह है?",
        "Seeking it *outside* is misguided. Happiness is your own reflection. Stop chasing the reflection and look at the face.",
        "इसे *बाहर* खोजना गुमराह है। खुशी आपका अपना प्रतिबिंब है। प्रतिबिंब का पीछा करना बंद करें और चेहरे को देखें।"
    ),
    QuizQuestion(
        673, "Peace / शांति",
        "Is peace natural?",
        "क्या शांति स्वाभाविक है?",
        "Yes. Agitation creates noise; Peace is the silence underneath. You don't create peace; you disturb it. Stop disturbing, and it is there.",
        "हाँ। उत्तेजना शोर पैदा करती है; शांति उसके नीचे का मौन है। आप शांति नहीं बनाते; आप इसे बाधित करते हैं। बाधित करना बंद करें, और यह वहां है।"
    ),
    QuizQuestion(
        674, "Trust / विश्वास",
        "Peace in uncertainty?",
        "अनिश्चितता में शांति?",
        "Yes. Peace comes from trusting the Intelligence of the Universe. You don't know the future, but you trust the One who writes it.",
        "हाँ। शांति ब्रह्मांड की बुद्धिमत्ता पर भरोसा करने से आती है। आप भविष्य नहीं जानते, लेकिन आप उस पर भरोसा करते हैं जो इसे लिखता है।"
    ),
    QuizQuestion(
        675, "Refuge / शरण",
        "Awareness ultimate refuge?",
        "जागरूकता अंतिम शरण?",
        "Yes. Empires fall, bodies die, thoughts change. Awareness is the only thing that never changes. It is the solid ground.",
        "हाँ। साम्राज्य गिरते हैं, शरीर मरते हैं, विचार बदलते हैं। जागरूकता ही एकमात्र ऐसी चीज है जो कभी नहीं बदलती। यह ठोस जमीन है।"
    ),
    QuizQuestion(
        676, "Goal / लक्ष्य",
        "Anything to attain?",
        "कुछ प्राप्त करना है?",
        "Nothing to attain, only something to lose (Ignorance). You are already the King dreaming he is a beggar.",
        "प्राप्त करने के लिए कुछ नहीं, केवल खोने के लिए कुछ है (अज्ञान)। आप पहले से ही राजा हैं जो सपना देख रहा है कि वह भिखारी है।"
    ),
    QuizQuestion(
        677, "Completeness / पूर्णता",
        "Is life complete?",
        "क्या जीवन पूर्ण है?",
        " 'Purnam adah, Purnam idam'. That is Full, This is Full. Reality is always complete in this very moment.",
        " 'पूर्णमदः पूर्णमिदं'। वह पूर्ण है, यह पूर्ण है। वास्तविकता इस क्षण में हमेशा पूर्ण है।"
    ),
    QuizQuestion(
        678, "Being / अस्तित्व",
        "Becoming unnecessary?",
        "बनना अनावश्यक है?",
        "Stop trying to 'become' better. Start 'being' who you are. The rose does not try to become a lotus; it is perfect as a rose.",
        "बेहतर 'बनने' की कोशिश बंद करें। जो आप हैं, वह 'होना' शुरू करें। गुलाब कमल बनने की कोशिश नहीं करता; वह गुलाब के रूप में पूर्ण है।"
    ),
    QuizQuestion(
        679, "Being / अस्तित्व",
        "Is Being enough?",
        "क्या 'होना' (Being) पर्याप्त है?",
        "Being is God. Resting in simple Being (Summa Iru) is the highest state.",
        " 'होना' ही ईश्वर है। सरल अस्तित्व (सुम्मा इरूँ) में विश्राम करना सर्वोच्च अवस्था है।"
    ),
    QuizQuestion(
        680, "Now / अब",
        "Is this moment sufficient?",
        "क्या यह क्षण पर्याप्त है?",
        "Yes. Eternity is not a long time; it is this moment found fully. Everything you need is here and now.",
        "हाँ। अनंतकाल बहुत लंबा समय नहीं है; यह पूरी तरह से पाया गया यह क्षण है। आपको जो कुछ भी चाहिए वह यहाँ और अभी है।"
    ),

    // --- 681 to 690: Ultimate Questions (The Observer) ---
    QuizQuestion(
        681, "Consciousness / चेतना",
        "What is before thought?",
        "विचार से पहले क्या है?",
        "Pure Awareness. The silent space from which the sound of thought emerges.",
        "शुद्ध जागरूकता। वह मौन स्थान जिससे विचार की ध्वनि उत्पन्न होती है।"
    ),
    QuizQuestion(
        682, "Meditation / ध्यान",
        "What when attention rests?",
        "जब ध्यान विश्राम करता है तो क्या होता है?",
        "Peace. When the subject (attention) stops chasing objects and rests in its source, that is Samadhi.",
        "शांति। जब विषय (ध्यान) वस्तुओं का पीछा करना बंद कर देता है और अपने स्रोत में विश्राम करता है, तो वह समाधि है।"
    ),
    QuizQuestion(
        683, "Self / आत्म",
        "Who is aware right now?",
        "अभी कौन जागरूक है?",
        "Not a person. Awareness is aware of itself. It is a light that sees itself without a mirror.",
        "कोई व्यक्ति नहीं। जागरूकता स्वयं के प्रति जागरूक है। यह एक प्रकाश है जो दर्पण के बिना खुद को देखता है।"
    ),
    QuizQuestion(
        684, "Observer / द्रष्टा",
        "Is there an observer?",
        "क्या कोई द्रष्टा है?",
        "Ultimately, the observer dissolves into the observing. There is no 'one' watching; there is only Watching (Witnessing).",
        "अंततः, द्रष्टा अवलोकन में विलीन हो जाता है। कोई 'एक' नहीं देख रहा है; केवल देखना (साक्षी भाव) है।"
    ),
    QuizQuestion(
        685, "Existence / अस्तित्व",
        "Is existence self-evident?",
        "क्या अस्तित्व स्वयं-सिद्ध है?",
        "Yes. 'Swayam-Siddha'. You do not need proof that you exist. You ARE the proof.",
        "हाँ। 'स्वयंसिद्ध'। आपको इस बात के प्रमाण की आवश्यकता नहीं है कि आप अस्तित्व में हैं। आप ही प्रमाण हैं।"
    ),
    QuizQuestion(
        686, "Light / प्रकाश",
        "Is awareness self-luminous?",
        "क्या जागरूकता स्वयंप्रकाश है?",
        "Yes. Like the sun, it lights up the world and it lights up itself. It needs no other light to be seen.",
        "हाँ। सूर्य की तरह, यह दुनिया को रोशन करती है और खुद को भी। इसे देखे जाने के लिए किसी अन्य प्रकाश की आवश्यकता नहीं है।"
    ),
    QuizQuestion(
        687, "Knowledge / ज्ञान",
        "Is knowing effortless?",
        "क्या जानना सहज है?",
        "You don't 'try' to hear sound; hearing happens. You don't 'try' to exist; existence happens. Knowing is your nature.",
        "आप ध्वनि सुनने की 'कोशिश' नहीं करते; सुनना घटित होता है। आप अस्तित्व में रहने की 'कोशिश' नहीं करते; अस्तित्व घटित होता है। जानना आपका स्वभाव है।"
    ),
    QuizQuestion(
        688, "Presence / उपस्थिति",
        "Is presence ever absent?",
        "क्या उपस्थिति कभी अनुपस्थित होती है?",
        "Never. Even to say 'I was absent', you must be present to witness the absence. You are the eternal constant.",
        "कभी नहीं। यहाँ तक कि 'मैं अनुपस्थित था' कहने के लिए भी, आपको अनुपस्थिति का गवाह बनने के लिए उपस्थित होना होगा। आप शाश्वत स्थिरांक हैं।"
    ),
    QuizQuestion(
        689, "Truth / सत्य",
        "Is Truth immediate?",
        "क्या सत्य तत्काल है?",
        "Yes. It is closer than your breath, nearer than your jugular vein. It is the very Awareness reading this.",
        "हाँ। यह आपकी सांस से भी करीब है, आपकी गर्दन की नस से भी पास है। यह वही जागरूकता है जो इसे पढ़ रही है।"
    ),
    QuizQuestion(
        690, "Realization / साक्षात्कार",
        "Is realization recognition?",
        "क्या साक्षात्कार पहचान (Recognition) है?",
        "Yes. 'Pratyabhijna'. It is the sudden recognition: 'Oh, it was Me all along.' The seeker was the Sought.",
        "हाँ। 'प्रत्यभिज्ञा'। यह अचानक पहचान है: 'ओह, यह हमेशा से मैं ही था।' साधक ही साध्य था।"
    ),

    // --- 691 to 700: Closing Contemplations ---
    QuizQuestion(
        691, "Sadhana / साधना",
        "Is the search sacred?",
        "क्या खोज पवित्र है?",
        "Yes. The longing for Truth is the call of the Infinite. The hunger itself proves the food exists.",
        "हाँ। सत्य की तड़प अनंत की पुकार है। भूख ही साबित करती है कि भोजन मौजूद है।"
    ),
    QuizQuestion(
        692, "Confusion / भ्रम",
        "Confusion part of awakening?",
        "भ्रम जागृति का हिस्सा है?",
        "Yes. Chaos precedes the new order. The old mind structure must crumble for the new understanding to be built.",
        "हाँ। अराजकता नई व्यवस्था से पहले आती है। नई समझ के निर्माण के लिए पुराने मानसिक ढांचे का टूटना आवश्यक है।"
    ),
    QuizQuestion(
        693, "Patience / धैर्य",
        "Is patience wisdom?",
        "क्या धैर्य बुद्धिमानी है?",
        "Nature does not hurry, yet everything is accomplished. Spiritual patience is trusting the timing of your own blooming.",
        "प्रकृति जल्दबाजी नहीं करती, फिर भी सब कुछ पूरा होता है। आध्यात्मिक धैर्य अपने स्वयं के खिलने के समय पर भरोसा करना है।"
    ),
    QuizQuestion(
        694, "Trust / विश्वास",
        "Trust vs Belief?",
        "भरोसा बनाम मान्यता?",
        "Belief is mental ideas about God. Trust is a visceral relaxation into the Unknown. Belief defends; Trust opens.",
        "मान्यता ईश्वर के बारे में मानसिक विचार है। भरोसा अज्ञात में एक आंतरिक विश्राम है। मान्यता बचाव करती है; भरोसा खोलता है।"
    ),
    QuizQuestion(
        695, "Love / प्रेम",
        "Love: Awareness in action?",
        "प्रेम: क्रिया में जागरूकता?",
        "Yes. Awareness is the static aspect (Shiva); Love is the dynamic connection (Shakti). They are one.",
        "हाँ। जागरूकता स्थिर पहलू (शिव) है; प्रेम गतिशील संबंध (शक्ति) है। वे एक हैं।"
    ),
    QuizQuestion(
        696, "Surrender / समर्पण",
        "Surrender final step?",
        "समर्पण अंतिम कदम?",
        "The ego cannot enter the gate of Truth; it must be left outside. Surrender is the dropping of the separate self.",
        "अहंकार सत्य के द्वार में प्रवेश नहीं कर सकता; इसे बाहर छोड़ना होगा। समर्पण पृथक 'स्व' का गिरना है।"
    ),
    QuizQuestion(
        697, "Wholeness / पूर्णता",
        "Is nothing missing?",
        "क्या कुछ भी गायब नहीं है?",
        "You are the Whole (Brahman). How can the Whole miss anything? The feeling of lack is the illusion.",
        "आप पूर्ण (ब्रह्म) हैं। पूर्ण कुछ भी कैसे खो सकता है? कमी का अहसास ही भ्रम है।"
    ),
    QuizQuestion(
        698, "Tat Tvam Asi / तत्वमसि",
        "Is this already it?",
        "क्या यही वह है?",
        "Tat Tvam Asi. You Are That, right now. You are not going to become God; you are God playing the role of a seeker.",
        "तत्वमसि। तुम वही हो, अभी। तुम ईश्वर बनने नहीं जा रहे हो; तुम ईश्वर हो जो साधक की भूमिका निभा रहा है।"
    ),
    QuizQuestion(
        699, "Inquiry / विचार",
        "Is asking needed?",
        "क्या पूछना जरूरी है?",
        "Only until you realize the Answer is the Silence. Questions are the stick to stir the fire; eventually, throw the stick in too.",
        "केवल तब तक जब तक आप यह महसूस न करें कि उत्तर मौन है। प्रश्न आग को भड़काने के लिए लकड़ी हैं; अंततः, लकड़ी को भी उसमें डाल दें।"
    ),
    QuizQuestion(
        700, "Silence / मौन",
        "Is Silence the answer?",
        "क्या मौन उत्तर है?",
        "It is the only complete answer. Words fragment the Truth; Silence holds it whole.",
        "यह एकमात्र पूर्ण उत्तर है। शब्द सत्य को खंडित करते हैं; मौन इसे पूर्ण रखता है।"
    ),
    // --- 701 to 710: The Vedas (Nature & Authority) ---
    QuizQuestion(
        701, "Scripture / शास्त्र",
        "What are the Vedas?",
        "वेद क्या हैं?",
        "The Vedas are the eternal truths revealed to the Rishis. They are considered the breath of the Supreme Being (Ishvara).",
        "वेद ऋषियों के सामने प्रकट हुए शाश्वत सत्य हैं। उन्हें परमेश्वर (ईश्वर) की श्वास माना जाता है।"
    ),
    QuizQuestion(
        702, "Authority / अधिकार",
        "Are Vedas man-made?",
        "क्या वेद मानव निर्मित हैं?",
        "No. They are 'Apaurusheya' (Not of human origin). The Rishis did not write them; they 'heard' them (Mantra-Drashta) in deep meditation.",
        "नहीं। वे 'अपौरुषेय' (मानव मूल के नहीं) हैं। ऋषियों ने उन्हें लिखा नहीं; उन्होंने गहरे ध्यान में उन्हें 'सुना' (मंत्र-द्रष्टा)।"
    ),
    QuizQuestion(
        703, "Transmission / संचरण",
        "How were Vedas revealed?",
        "वेद कैसे प्रकट हुए?",
        "Through 'Shruti' (That which is heard). They were transmitted orally from Guru to Shishya for thousands of years to preserve the exact sound vibration.",
        " 'श्रुति' (जो सुना गया है) के माध्यम से। सटीक ध्वनि कंपन को संरक्षित करने के लिए उन्हें हजारों वर्षों तक गुरु से शिष्य तक मौखिक रूप से प्रसारित किया गया।"
    ),
    QuizQuestion(
        704, "History / इतिहास",
        "Heard or written first?",
        "पहले सुना गया या लिखा गया?",
        "Heard first. Writing (Smriti) came much later during the Kali Yuga when human memory began to fade. Vyasa compiled them into books.",
        "पहले सुना गया। लेखन (स्मृति) बहुत बाद में कलियुग के दौरान आया जब मानव स्मृति कमजोर होने लगी। व्यास ने उन्हें पुस्तकों में संकलित किया।"
    ),
    QuizQuestion(
        705, "Universality / सार्वभौमिकता",
        "Are Vedas universal?",
        "क्या वेद सार्वभौमिक हैं?",
        "Yes. They deal with eternal laws (Sanatana Dharma) like Karma, Truth, and Consciousness, which apply to all beings, not just Indians.",
        "हाँ। वे कर्म, सत्य और चेतना जैसे शाश्वत नियमों (सनातन धर्म) से संबंधित हैं, जो सभी प्राणियों पर लागू होते हैं, केवल भारतीयों पर नहीं।"
    ),
    QuizQuestion(
        706, "Structure / संरचना",
        "Why are there four Vedas?",
        "चार वेद क्यों हैं?",
        "Sage Vyasa divided the single Veda into four (Rig, Yajur, Sama, Atharva) to make them easier to study as human capacity declined.",
        "महर्षि व्यास ने एकल वेद को चार (ऋग्वेद, यजुर्वेद, सामवेद, अथर्ववेद) में विभाजित किया ताकि मानव क्षमता में गिरावट के साथ उनका अध्ययन करना आसान हो सके।"
    ),
    QuizQuestion(
        707, "Rigveda / ऋग्वेद",
        "Purpose of Rigveda?",
        "ऋग्वेद का उद्देश्य?",
        "It is the Veda of Praise. It contains hymns (Suktas) to cosmic forces (Devas) like Agni, Indra, and Surya, requesting their blessings.",
        "यह स्तुति का वेद है। इसमें अग्नि, इंद्र और सूर्य जैसी लौकिक शक्तियों (देवताओं) के लिए सूक्त (भजन) हैं, जो उनके आशीर्वाद का अनुरोध करते हैं।"
    ),
    QuizQuestion(
        708, "Yajurveda / यजुर्वेद",
        "Role of Yajurveda?",
        "यजुर्वेद की भूमिका?",
        "It is the Veda of Rituals (Karma Kanda). It provides the specific formulas and actions to perform Yajnas (sacrifices) correctly.",
        "यह कर्मकांड (अनुष्ठान) का वेद है। यह यज्ञों को सही ढंग से करने के लिए विशिष्ट सूत्र और क्रियाएं प्रदान करता है।"
    ),
    QuizQuestion(
        709, "Samaveda / सामवेद",
        "Content of Samaveda?",
        "सामवेद की विषय-वस्तु?",
        "It is the Veda of Song. It puts the Rigvedic hymns to music (Chants). It is the origin of Indian classical music and connects devotion to sound.",
        "यह गान का वेद है। यह ऋग्वैदिक मंत्रों को संगीत (जाप) में पिरोता है। यह भारतीय शास्त्रीय संगीत का मूल है और भक्ति को ध्वनि से जोड़ता है।"
    ),
    QuizQuestion(
        710, "Atharvaveda / अथर्ववेद",
        "Difference of Atharvaveda?",
        "अथर्ववेद में अंतर?",
        "It deals with practical life—healing, sciences, statecraft, and protection from negative energies. It bridges the spiritual and the material.",
        "यह व्यावहारिक जीवन से संबंधित है—उपचार, विज्ञान, शासन कला और नकारात्मक ऊर्जाओं से सुरक्षा। यह आध्यात्मिक और भौतिक के बीच का सेतु है।"
    ),

    // --- 711 to 720: Structure of Vedic Literature ---
    QuizQuestion(
        711, "Sections / विभाग",
        "Ritual or Philosophical?",
        "कर्मकांड या दार्शनिक?",
        "Both. The first part (Karma Kanda) deals with rituals for worldly gain. The last part (Jnana Kanda/Upanishads) deals with liberation.",
        "दोनों। पहला भाग (कर्मकांड) सांसारिक लाभ के लिए अनुष्ठानों से संबंधित है। अंतिम भाग (ज्ञानकांड/उपनिषद) मोक्ष से संबंधित है।"
    ),
    QuizQuestion(
        712, "Theology / धर्मशास्त्र",
        "Do Vedas talk about God?",
        "क्या वेद ईश्वर के बारे में बात करते हैं?",
        "Yes. They speak of God both as Devas (functional forces) and as Brahman (the Absolute Reality beyond form).",
        "हाँ। वे ईश्वर के बारे में देवताओं (कार्यात्मक शक्तियों) और ब्रह्म (रूप से परे परम सत्य) दोनों के रूप में बात करते हैं।"
    ),
    QuizQuestion(
        713, "Symbolism / प्रतीकवाद",
        "Symbolic or Literal?",
        "प्रतीकात्मक या शाब्दिक?",
        "Highly symbolic. For example, 'Vritra' (a demon) represents the cloud holding back rain, or ignorance holding back wisdom.",
        "अत्यधिक प्रतीकात्मक। उदाहरण के लिए, 'वृत्र' (एक राक्षस) बारिश को रोकने वाले बादल, या ज्ञान को रोकने वाले अज्ञान का प्रतिनिधित्व करता है।"
    ),
    QuizQuestion(
        714, "Interpretation / व्याख्या",
        "Multiple interpretations?",
        "एकाधिक व्याख्याएं?",
        "Yes. A Mantra can be interpreted Adhyatmically (inner self), Adhidaivically (cosmic deities), and Adhibhautically (ritual/material).",
        "हाँ। एक मंत्र की व्याख्या आध्यात्मिक (आंतरिक स्व), आधिदैविक (लौकिक देवता), और आधिभौतिक (अनुष्ठान/भौतिक) रूप से की जा सकती है।"
    ),
    QuizQuestion(
        715, "Samhitas / संहिता",
        "What are Samhitas?",
        "संहिता क्या हैं?",
        "They are the core collections of Mantras and hymns in the four Vedas.",
        "वे चारों वेदों में मंत्रों और सूक्तों के मूल संग्रह हैं।"
    ),
    QuizQuestion(
        716, "Brahmanas / ब्राह्मण",
        "What are Brahmanas?",
        "ब्राह्मण ग्रंथ क्या हैं?",
        "They are prose commentaries explaining how to perform the rituals mentioned in the Samhitas.",
        "वे गद्य भाष्य हैं जो बताते हैं कि संहिताओं में वर्णित अनुष्ठानों को कैसे किया जाए।"
    ),
    QuizQuestion(
        717, "Aranyakas / आरण्यक",
        "What are Aranyakas?",
        "आरण्यक क्या हैं?",
        "Meaning 'Forest Texts', they bridge the gap between outer rituals and inner philosophy, intended for hermits (Vanaprasthas).",
        "अर्थात् 'वन ग्रंथ', वे बाहरी अनुष्ठानों और आंतरिक दर्शन के बीच की खाई को पाटते हैं, जो वानप्रस्थियों के लिए अभिप्रेत हैं।"
    ),
    QuizQuestion(
        718, "Upanishads / उपनिषद",
        "What are Upanishads?",
        "उपनिषद क्या हैं?",
        "They are the philosophical end-portion of the Vedas (Jnana Kanda), dealing exclusively with the nature of the Self and God.",
        "वे वेदों के दार्शनिक अंतिम भाग (ज्ञानकांड) हैं, जो विशेष रूप से आत्मा और ईश्वर के स्वरूप से संबंधित हैं।"
    ),
    QuizQuestion(
        719, "Vedanta / वेदांत",
        "Why called Vedanta?",
        "वेदांत क्यों कहा जाता है?",
        "Veda-Anta means 'End of the Vedas'. They come at the end of the texts and represent the culmination of Vedic wisdom.",
        "वेद-अंत का अर्थ है 'वेदों का अंत'। वे ग्रंथों के अंत में आते हैं और वैदिक ज्ञान की पराकाष्ठा का प्रतिनिधित्व करते हैं।"
    ),
    QuizQuestion(
        720, "Essence / सार",
        "Essence of Vedas?",
        "वेदों का सार?",
        "The Upanishads. While rituals (Karma) change with time, the wisdom (Jnana) of the Upanishads is eternal.",
        "उपनिषद। जबकि अनुष्ठान (कर्म) समय के साथ बदलते हैं, उपनिषदों का ज्ञान (ज्ञान) शाश्वत है।"
    ),

    // --- 721 to 730: Upanishadic Philosophy ---
    QuizQuestion(
        721, "Scripture / शास्त्र",
        "How many Upanishads?",
        "कितने उपनिषद हैं?",
        "Traditionally 108 are cited in the Muktika Upanishad, but 10-13 are considered 'Mukhya' (Principal).",
        "परंपरागत रूप से मुक्तिका उपनिषद में 108 का उल्लेख है, लेकिन 10-13 को 'मुख्य' माना जाता है।"
    ),
    QuizQuestion(
        722, "Authority / अधिकार",
        "Why 10 Principal?",
        "10 प्रमुख क्यों?",
        "Because Adi Shankaracharya and other great Acharyas wrote commentaries (Bhashyas) specifically on these ten.",
        "क्योंकि आदि शंकराचार्य और अन्य महान आचार्यों ने विशेष रूप से इन दस पर भाष्य लिखे थे।"
    ),
    QuizQuestion(
        723, "Importance / महत्व",
        "Are minor ones less important?",
        "क्या छोटे उपनिषद कम महत्वपूर्ण हैं?",
        "No, but they are often more sectarian (Yoga Upanishads, Sanyasa Upanishads) or specific to certain deities, whereas Principal ones are universal.",
        "नहीं, लेकिन वे अक्सर अधिक संप्रदाय-विशेष (योग उपनिषद, संन्यास उपनिषद) या विशिष्ट देवताओं के लिए होते हैं, जबकि प्रमुख उपनिषद सार्वभौमिक होते हैं।"
    ),
    QuizQuestion(
        724, "Philosophy / दर्शन",
        "Do Upanishads contradict rituals?",
        "क्या उपनिषद कर्मकांड का विरोध करते हैं?",
        "They do not contradict but transcend. They say rituals lead to heaven (temporary), but only Knowledge leads to Moksha (eternal).",
        "वे विरोध नहीं करते बल्कि उनसे परे जाते हैं। वे कहते हैं कि अनुष्ठान स्वर्ग (अस्थायी) की ओर ले जाते हैं, लेकिन केवल ज्ञान मोक्ष (शाश्वत) की ओर ले जाता है।"
    ),
    QuizQuestion(
        725, "Brahman / ब्रह्म",
        "What is Brahman in Upanishads?",
        "उपनिषदों में ब्रह्म क्या है?",
        "The Absolute Reality. It is 'Sat-Chit-Ananda' (Existence-Consciousness-Bliss). It is the screen on which the movie of the universe plays.",
        "परम सत्य। यह 'सच्चिदानंद' (सत-चित-आनंद) है। यह वह स्क्रीन है जिस पर ब्रह्मांड की फिल्म चलती है।"
    ),
    QuizQuestion(
        726, "Atman / आत्मा",
        "What is Atman in Upanishads?",
        "उपनिषदों में आत्मा क्या है?",
        "The Self within the individual. It is the Witness of the waking, dreaming, and deep sleep states.",
        "व्यक्ति के भीतर का स्व। यह जागृत, स्वप्न और गहरी नींद की अवस्थाओं का साक्षी है।"
    ),
    QuizQuestion(
        727, "Unity / एकता",
        "Are Brahman and Atman same?",
        "क्या ब्रह्म और आत्मा एक हैं?",
        "Yes. 'Ayam Atma Brahma' (This Self is Brahman). The individual soul, in its purest state, is identical to the Universal Soul.",
        "हाँ। 'अयम् आत्मा ब्रह्म' (यह आत्मा ही ब्रह्म है)। जीवात्मा, अपनी शुद्धतम अवस्था में, परमात्मा के समान है।"
    ),
    QuizQuestion(
        728, "Mahavakya / महावाक्य",
        "Meaning of 'Tat Tvam Asi'?",
        " 'तत्वमसि' का अर्थ?",
        " 'That Thou Art'. It means you are not the small body/mind you think you are; you are the Supreme Reality itself.",
        " 'वह तुम हो'। इसका मतलब है कि आप वह छोटा शरीर/मन नहीं हैं जो आप सोचते हैं; आप स्वयं परम सत्य हैं।"
    ),
    QuizQuestion(
        729, "Mahavakya / महावाक्य",
        "Meaning of 'Aham Brahmasmi'?",
        " 'अहं ब्रह्मास्मि' का अर्थ?",
        " 'I am Brahman'. It is the declaration of realization, not ego. It dissolves the separation between Creator and Creation.",
        " 'मैं ब्रह्म हूँ'। यह साक्षात्कार की घोषणा है, अहंकार की नहीं। यह रचयिता और रचना के बीच के अलगाव को समाप्त करता है।"
    ),
    QuizQuestion(
        730, "World View / विश्वदृष्टि",
        "Is the world unreal?",
        "क्या जगत् असत्य है?",
        "According to Advaita (Upanishads), the world is 'Mithya'—it has a dependent reality like a pot depends on clay. Only Brahman is independently Real.",
        "अद्वैत (उपनिषदों) के अनुसार, संसार 'मिथ्या' है—इसकी वास्तविकता आश्रित है जैसे घड़ा मिट्टी पर निर्भर करता है। केवल ब्रह्म ही स्वतंत्र रूप से सत्य है।"
    ),

    // --- 731 to 740: Knowledge & Puranas ---
    QuizQuestion(
        731, "Ignorance / अविद्या",
        "What is Avidya in Upanishads?",
        "उपनिषदों में अविद्या क्या है?",
        "Ignorance of one's true nature. It is not lack of book knowledge, but the false identification with the body and mind.",
        "अपने वास्तविक स्वरूप का अज्ञान। यह किताबी ज्ञान की कमी नहीं है, बल्कि शरीर और मन के साथ झूठी पहचान है।"
    ),
    QuizQuestion(
        732, "Moksha / मोक्ष",
        "How is liberation described?",
        "मुक्ति का वर्णन कैसे किया गया है?",
        "As the cutting of the knot of the heart (Hridaya-granthi). The delusion of 'I am the body' is severed by the sword of Knowledge.",
        "हृदय की ग्रंथि (हृदय-ग्रंथि) के कटने के रूप में। 'मैं शरीर हूँ' का भ्रम ज्ञान की तलवार से काट दिया जाता है।"
    ),
    QuizQuestion(
        733, "Sadhana / साधना",
        "Is knowledge superior to rituals?",
        "क्या ज्ञान कर्मकांड से श्रेष्ठ है?",
        "Yes. Rituals (Karma) can give you a better life or heaven, but they keep you within Samsara. Only Knowledge (Jnana) liberates you from Samsara.",
        "हाँ। अनुष्ठान (कर्म) आपको बेहतर जीवन या स्वर्ग दे सकते हैं, लेकिन वे आपको संसार के भीतर रखते हैं। केवल ज्ञान ही आपको संसार से मुक्त करता है।"
    ),
    QuizQuestion(
        734, "Moksha / मोक्ष",
        "Liberation by wisdom alone?",
        "क्या केवल ज्ञान से मुक्ति संभव है?",
        "Yes. Since bondage is due to ignorance, only knowledge can remove it. Darkness goes only by light, not by action.",
        "हाँ। चूँकि बंधन अज्ञान के कारण है, इसलिए केवल ज्ञान ही इसे दूर कर सकता है। अंधेरा केवल प्रकाश से जाता है, क्रिया से नहीं।"
    ),
    QuizQuestion(
        735, "Puranas / पुराण",
        "What are Puranas?",
        "पुराण क्या हैं?",
        "They are ancient narratives that convey the difficult philosophy of the Vedas through easy-to-understand stories, metaphors, and histories.",
        "वे प्राचीन कथाएँ हैं जो वेदों के कठिन दर्शन को समझने में आसान कहानियों, रूपकों और इतिहास के माध्यम से व्यक्त करती हैं।"
    ),
    QuizQuestion(
        736, "Purpose / उद्देश्य",
        "Why were Puranas composed?",
        "पुराणों की रचना क्यों की गई?",
        "Out of compassion. Sage Vyasa realized that in Kali Yuga, people would not understand the abstract Vedas, so he gave the Truth in story form.",
        "करुणावश। महर्षि व्यास ने महसूस किया कि कलियुग में लोग अमूर्त वेदों को नहीं समझ पाएंगे, इसलिए उन्होंने सत्य को कहानी के रूप में दिया।"
    ),
    QuizQuestion(
        737, "Audience / श्रोता",
        "Are Puranas for common people?",
        "क्या पुराण आम लोगों के लिए हैं?",
        "Yes. While Vedas were often restricted to scholars, Puranas were open to everyone—women, lower castes, and the uneducated—to teach Dharma.",
        "हाँ। जबकि वेद अक्सर विद्वानों तक सीमित थे, पुराण धर्म सिखाने के लिए सभी के लिए—महिलाओं, निम्न जातियों और अशिक्षितों के लिए—खुले थे।"
    ),
    QuizQuestion(
        738, "Scripture / शास्त्र",
        "How many Mahapuranas?",
        "कितने महापुराण हैं?",
        "There are 18 Mahapuranas (Great Puranas) and 18 Upa-puranas (Minor Puranas).",
        "18 महापुराण और 18 उप-पुराण हैं।"
    ),
    QuizQuestion(
        739, "Gunas / गुण",
        "Why 18 Puranas?",
        "18 पुराण क्यों?",
        "They are divided by Guna: 6 Sattvic (Vishnu), 6 Rajasic (Brahma), and 6 Tamasic (Shiva/Agni) to suit different human temperaments.",
        "वे गुणों द्वारा विभाजित हैं: 6 सात्विक (विष्णु), 6 राजसिक (ब्रह्मा), और 6 तामसिक (शिव/अग्नि) विभिन्न मानवीय स्वभावों के अनुकूल होने के लिए।"
    ),
    QuizQuestion(
        740, "Upapuranas / उपपुराण",
        "What are Upapuranas?",
        "उपपुराण क्या हैं?",
        "Secondary texts that focus on specific deities (like Ganesha, Surya, Devi) or local traditions not covered fully in Mahapuranas.",
        "गौण ग्रंथ जो विशिष्ट देवताओं (जैसे गणेश, सूर्य, देवी) या स्थानीय परंपराओं पर ध्यान केंद्रित करते हैं जो महापुराणों में पूरी तरह से शामिल नहीं हैं।"
    ),

    // --- 741 to 750: Puranic Cosmology & Nature ---
    QuizQuestion(
        741, "Nature / स्वरूप",
        "Historical or symbolic?",
        "ऐतिहासिक या प्रतीकात्मक?",
        "Puranas are a mix. They contain 'Itihasa' (History of kings/avatars) and purely symbolic cosmic events (Manvantaras).",
        "पुराण एक मिश्रण हैं। उनमें 'इतिहास' (राजाओं/अवतारों का इतिहास) और विशुद्ध रूप से प्रतीकात्मक लौकिक घटनाएं (मन्वंतर) शामिल हैं।"
    ),
    QuizQuestion(
        742, "Consistency / संगति",
        "Do Puranas contradict Vedas?",
        "क्या पुराण वेदों का खंडन करते हैं?",
        "No. They are called 'Upabrahmana'—they expand and illustrate Vedic truths. They may change the *method*, but the *goal* is the same.",
        "नहीं। उन्हें 'उपबृंहण' कहा जाता है—वे वैदिक सत्यों का विस्तार और चित्रण करते हैं। वे *विधि* बदल सकते हैं, लेकिन *लक्ष्य* वही है।"
    ),
    QuizQuestion(
        743, "Cycles / चक्र",
        "Why Puranas repeat stories?",
        "पुराण कहानियों को क्यों दोहराते हैं?",
        "Because creation repeats! This is 'Kalpa Bheda'. A story might happen slightly differently in different cosmic cycles, hence variations in texts.",
        "क्योंकि सृष्टि दोहराती है! यह 'कल्प भेद' है। अलग-अलग लौकिक चक्रों में एक कहानी थोड़ी अलग तरह से घटित हो सकती है, इसलिए ग्रंथों में भिन्नता होती है।"
    ),
    QuizQuestion(
        744, "Adaptability / अनुकूलनशीलता",
        "Are Puranas adaptable?",
        "क्या पुराण अनुकूलनीय हैं?",
        "Yes. Being 'Smriti' (Remembered text), they are designed to be flexible and relevant to the changing times of the Yugas.",
        "हाँ। 'स्मृति' होने के नाते, उन्हें युगों के बदलते समय के लिए लचीला और प्रासंगिक बनाने के लिए डिज़ाइन किया गया है।"
    ),
    QuizQuestion(
        745, "Cosmology / ब्रह्मांड विज्ञान",
        "How Puranas describe universe?",
        "पुराण ब्रह्मांड का वर्णन कैसे करते हैं?",
        "As a Brahmanda (Cosmic Egg) with multiple layers of matter, containing planetary systems (Lokas) arranged vertically.",
        "एक ब्रह्मांड (लौकिक अंडा) के रूप में जिसमें पदार्थ की कई परतें होती हैं, और जिसमें ग्रह मंडल (लोक) लंबवत रूप से व्यवस्थित होते हैं।"
    ),
    QuizQuestion(
        746, "Lokas / लोक",
        "How many Lokas?",
        "कितने लोक हैं?",
        "Typically 14. 7 Higher worlds (Bhuloka to Satyaloka) and 7 Lower worlds (Atala to Patala).",
        "आमतौर पर 14। 7 उच्च लोक (भूलोक से सत्यलोक) और 7 निचले लोक (अतल से पाताल)।"
    ),
    QuizQuestion(
        747, "Lokas / लोक",
        "Are Lokas physical?",
        "क्या लोक भौतिक हैं?",
        "They are dimensions of experience. Some are gross (physical like Earth), others are subtle (astral like Svarga).",
        "वे अनुभव के आयाम हैं। कुछ स्थूल हैं (पृथ्वी की तरह भौतिक), अन्य सूक्ष्म हैं (स्वर्ग की तरह तारकीय)।"
    ),
    QuizQuestion(
        748, "Time / काल",
        "How is time measured?",
        "समय कैसे मापा जाता है?",
        "Through astronomical cycles (Yugas) and divine cycles (Manvantaras, Kalpas), linking human time to cosmic time.",
        "खगोलीय चक्रों (युगों) और दिव्य चक्रों (मन्वंतरों, कल्पों) के माध्यम से, मानव समय को लौकिक समय से जोड़ते हुए।"
    ),
    QuizQuestion(
        749, "Time / काल",
        "Why emphasize cycles?",
        "चक्रों पर जोर क्यों?",
        "To instill 'Vairagya' (Detachment). Seeing the vast scales of time makes human ego and problems seem insignificant.",
        " 'वैराग्य' पैदा करने के लिए। समय के विशाल पैमानों को देखने से मानव अहंकार और समस्याएं तुच्छ लगती हैं।"
    ),
    QuizQuestion(
        750, "Cosmology / ब्रह्मांड विज्ञान",
        "Is Puranic cosmology scientific?",
        "क्या पौराणिक ब्रह्मांड विज्ञान वैज्ञानिक है?",
        "It is metaphysical. While it has astronomical parallels, its primary purpose is to map the levels of consciousness, not just physical geography.",
        "यह आध्यात्मिक है। हालाँकि इसमें खगोलीय समानताएँ हैं, इसका प्राथमिक उद्देश्य चेतना के स्तरों को मैप करना है, न कि केवल भौतिक भूगोल।"
    ),
    // --- 751 to 760: Itihāsa (Rāmāyaṇa & Mahābhārata) ---
    QuizQuestion(
        751, "Itihasa / इतिहास",
        "What is Itihasa?",
        "इतिहास क्या है?",
        "Itihasa means 'Iti-ha-asa' (Thus it happened). Unlike mythology, these are accounts of actual events that occurred in the history of Bharat.",
        "इतिहास का अर्थ है 'इति-ह-आस' (ऐसा ही हुआ था)। पौराणिक कथाओं के विपरीत, ये उन वास्तविक घटनाओं के विवरण हैं जो भारत के इतिहास में घटित हुई थीं।"
    ),
    QuizQuestion(
        752, "History / इतिहास",
        "Are Epics history?",
        "क्या महाकाव्य इतिहास हैं?",
        "Yes. They are factual history recorded by sages (Valmiki & Vyasa) but written in poetic form to convey Dharma.",
        "हाँ। वे ऋषियों (वाल्मीकि और व्यास) द्वारा दर्ज किया गया तथ्यात्मक इतिहास है, लेकिन धर्म को व्यक्त करने के लिए काव्यात्मक रूप में लिखा गया है।"
    ),
    QuizQuestion(
        753, "Scripture / शास्त्र",
        "Why are they sacred?",
        "वे पवित्र क्यों हैं?",
        "Because they show Dharma in action. Vedas are the theory (abstract laws); Itihasa is the practical demonstration of those laws in life.",
        "क्योंकि वे धर्म को क्रियान्वित रूप में दिखाते हैं। वेद सिद्धांत (अमूर्त नियम) हैं; इतिहास जीवन में उन नियमों का व्यावहारिक प्रदर्शन है।"
    ),
    QuizQuestion(
        754, "Rama / राम",
        "Is Rama historical?",
        "क्या राम ऐतिहासिक हैं?",
        "Yes. He was a King of the Solar Dynasty (Ikshvaku Vamsa) who ruled in the Treta Yuga. His lineage is documented in the Puranas.",
        "हाँ। वे सूर्य वंश (इक्ष्वाकु वंश) के राजा थे जिन्होंने त्रेता युग में शासन किया था। उनके वंश का पुराणों में दस्तावेजीकरण किया गया है।"
    ),
    QuizQuestion(
        755, "Krishna / कृष्ण",
        "Is Krishna historical?",
        "क्या कृष्ण ऐतिहासिक हैं?",
        "Yes. He lived at the end of the Dwapara Yuga. Archaeological findings (Dwarka) and astronomical dating support the timeline of the Mahabharata.",
        "हाँ। वे द्वापर युग के अंत में रहे थे। पुरातात्विक निष्कर्ष (द्वारका) और खगोलीय डेटिंग महाभारत की समयसीमा का समर्थन करते हैं।"
    ),
    QuizQuestion(
        756, "Complexity / जटिलता",
        "Why contradictions in Mahabharata?",
        "महाभारत में विरोधाभास क्यों?",
        "Because life is complex. The Mahabharata reflects the 'Gray' areas of Dharma where right and wrong are not easy to distinguish.",
        "क्योंकि जीवन जटिल है। महाभारत धर्म के उन 'धूसर' (Gray) क्षेत्रों को दर्शाता है जहाँ सही और गलत में अंतर करना आसान नहीं होता।"
    ),
    QuizQuestion(
        757, "Symbolism / प्रतीकवाद",
        "Inner war symbol?",
        "आंतरिक युद्ध का प्रतीक?",
        "Yes. Kurukshetra is also the body (Dharmakshetra). Pandavas are the virtues, Kauravas are the vices. The war is the internal struggle.",
        "हाँ। कुरुक्षेत्र शरीर (धर्मक्षेत्र) भी है। पांडव सद्गुण हैं, कौरव दुर्गुण हैं। युद्ध आंतरिक संघर्ष है।"
    ),
    QuizQuestion(
        758, "Gita / गीता",
        "Why Gita inside a war?",
        "युद्ध के बीच में गीता क्यों?",
        "To show that spiritual wisdom is not just for caves. True spirituality must be tested in the heat of life's battle.",
        "यह दिखाने के लिए कि आध्यात्मिक ज्ञान केवल गुफाओं के लिए नहीं है। सच्ची आध्यात्मिकता का परीक्षण जीवन के संघर्ष की गर्मी में किया जाना चाहिए।"
    ),
    QuizQuestion(
        759, "Dharma / धर्म",
        "Is Dharma situational?",
        "क्या धर्म परिस्थितिजन्य है?",
        "In Itihasa, yes. This is 'Apat-Dharma' (Emergency Dharma). Sometimes a lesser wrong (lying to Drona) is done to prevent a greater wrong (Duryodhana's rule).",
        "इतिहास में, हाँ। यह 'आपद-धर्म' (आपातकालीन धर्म) है। कभी-कभी बड़ी गलती (दुर्योधन का शासन) को रोकने के लिए छोटी गलती (द्रोण से झूठ बोलना) की जाती है।"
    ),
    QuizQuestion(
        760, "Purpose / उद्देश्य",
        "Are epics moral teaching?",
        "क्या महाकाव्य नैतिक शिक्षा हैं?",
        "Primarily, yes. They are 'Suhrid-Samhita' (Counsel of a Friend). They teach through example rather than command.",
        "मुख्य रूप से, हाँ। वे 'सुहृद-संहिता' (मित्र की सलाह) हैं। वे आदेश के बजाय उदाहरण के माध्यम से सिखाते हैं।"
    ),

    // --- 761 to 770: Smṛti & Dharmaśāstra (Divine Law) ---
    QuizQuestion(
        761, "Smriti / स्मृति",
        "What is Smriti?",
        "स्मृति क्या है?",
        "Meaning 'That which is remembered'. These are texts on social codes, ethics, and laws, written by sages based on their memory of the Vedas.",
        "अर्थात् 'जो याद रखा गया'। ये सामाजिक संहिताओं, नैतिकता और कानूनों पर ग्रंथ हैं, जो ऋषियों द्वारा वेदों की उनकी स्मृति के आधार पर लिखे गए हैं।"
    ),
    QuizQuestion(
        762, "Distinction / भेद",
        "Smriti vs Sruti?",
        "स्मृति बनाम श्रुति?",
        "Sruti (Vedas) is eternal and unchangeable. Smriti (Laws) changes with time and culture. If they conflict, Sruti is the final authority.",
        "श्रुति (वेद) शाश्वत और अपरिवर्तनीय है। स्मृति (कानून) समय और संस्कृति के साथ बदलती है। यदि उनमें संघर्ष होता है, तो श्रुति अंतिम प्राधिकारी है।"
    ),
    QuizQuestion(
        763, "Manusmriti / मनुस्मृति",
        "Who composed Manusmriti?",
        "मनुस्मृति की रचना किसने की?",
        "It is attributed to Manu, the progenitor of humanity. It was the code of conduct for a specific period in history.",
        "इसका श्रेय मानवता के जनक मनु को दिया जाता है। यह इतिहास के एक विशिष्ट कालखंड के लिए आचार संहिता थी।"
    ),
    QuizQuestion(
        764, "Context / संदर्भ",
        "Is Manusmriti universal?",
        "क्या मनुस्मृति सार्वभौमिक है?",
        "No. It is contextual. Many of its social rules apply to a specific ancient society and are not meant for the modern age.",
        "नहीं। यह संदर्भ-आधारित है। इसके कई सामाजिक नियम एक विशिष्ट प्राचीन समाज पर लागू होते हैं और आधुनिक युग के लिए अभिप्रेत नहीं हैं।"
    ),
    QuizQuestion(
        765, "Diversity / विविधता",
        "Why do Smritis differ?",
        "स्मृतियाँ अलग क्यों हैं?",
        "Because time changes. The laws for Satya Yuga (Parashara Smriti) differ from Kali Yuga. Dharma adjusts to the capacity of the people.",
        "क्योंकि समय बदलता है। सत्य युग (पराशर स्मृति) के नियम कलियुग से भिन्न हैं। धर्म लोगों की क्षमता के अनुसार समायोजित होता है।"
    ),
    QuizQuestion(
        766, "Evolution / विकास",
        "Can Smriti change?",
        "क्या स्मृति बदल सकती है?",
        "Yes. Sanatana Dharma is flexible. New Smritis can be written by self-realized souls to guide society in the current era.",
        "हाँ। सनातन धर्म लचीला है। वर्तमान युग में समाज का मार्गदर्शन करने के लिए आत्म-ज्ञानी आत्माओं द्वारा नई स्मृतियाँ लिखी जा सकती हैं।"
    ),
    QuizQuestion(
        767, "Absolutism / निरपेक्षता",
        "Is Dharma absolute?",
        "क्या धर्म निरपेक्ष है?",
        "Principles (Truth, Non-violence) are absolute. Application is relative. Killing is sin, but killing a terrorist to save lives is Dharma.",
        "सिद्धांत (सत्य, अहिंसा) निरपेक्ष हैं। अनुप्रयोग सापेक्ष है। मारना पाप है, लेकिन जान बचाने के लिए आतंकवादी को मारना धर्म है।"
    ),
    QuizQuestion(
        768, "Application / अनुप्रयोग",
        "Practical Dharma?",
        "व्यावहारिक धर्म?",
        "It was applied through Varnashrama (Duties based on stage of life and aptitude). It aimed to harmonize individual growth with social order.",
        "इसे वर्णाश्रम (जीवन के चरण और योग्यता पर आधारित कर्तव्य) के माध्यम से लागू किया गया था। इसका उद्देश्य व्यक्तिगत विकास को सामाजिक व्यवस्था के साथ सामंजस्य बिठाना था।"
    ),
    QuizQuestion(
        769, "Flexibility / लचीलापन",
        "Is Dharma flexible?",
        "क्या धर्म लचीला है?",
        "Yes. 'Desha-Kala-Patra' (Place, Time, Person). Dharma takes into account where you are, when it is, and who you are.",
        "हाँ। 'देश-काल-पात्र' (स्थान, समय, व्यक्ति)। धर्म इस बात का ध्यान रखता है कि आप कहाँ हैं, कब हैं और आप कौन हैं।"
    ),
    QuizQuestion(
        770, "Authority / प्राधिकारी",
        "Who decides Dharma?",
        "धर्म कौन तय करता है?",
        "In cases of doubt, one follows the example of the 'Mahajanas' (Great Souls) or the collective wisdom of the wise (Sishta).",
        "संदेह के मामलों में, कोई 'महाजनों' (महान आत्माओं) के उदाहरण या ज्ञानियों (शिष्ट) के सामूहिक विवेक का पालन करता है।"
    ),

    // --- 771 to 780: Devatā Concepts (Gods) ---
    QuizQuestion(
        771, "Vedic Gods / वैदिक देवता",
        "Are Vedic gods symbolic?",
        "क्या वैदिक देवता प्रतीकात्मक हैं?",
        "They are forces of nature (Adhibhautik), internal faculties (Adhyatmik), and cosmic administrators (Adhidaivik). Indra is mind/thunder.",
        "वे प्रकृति की शक्तियां (आधिभौतिक), आंतरिक वृत्तियां (आध्यात्मिक), और लौकिक प्रशासक (आधिदैविक) हैं। इंद्र मन/वज्र हैं।"
    ),
    QuizQuestion(
        772, "Existence / अस्तित्व",
        "Are devatas independent?",
        "क्या देवता स्वतंत्र हैं?",
        "Relatively, yes. They are distinct entities with free will, but ultimately they are empowered by the One Brahman.",
        "सापेक्ष रूप से, हाँ। वे स्वतंत्र इच्छा वाले विशिष्ट प्राणी हैं, लेकिन अंततः वे एक ब्रह्म द्वारा सशक्त होते हैं।"
    ),
    QuizQuestion(
        773, "Polytheism / बहुदेववाद",
        "Why many gods mentioned?",
        "अनेक देवताओं का उल्लेख क्यों?",
        "To acknowledge the manifold powers of the One. Just as one sun has many rays, one God has many functional aspects (Agni, Vayu, etc.).",
        "एक की विविध शक्तियों को स्वीकार करने के लिए। जैसे एक सूर्य की अनेक किरणें होती हैं, वैसे ही एक ईश्वर के अनेक कार्यात्मक पहलू (अग्नि, वायु, आदि) होते हैं।"
    ),
    QuizQuestion(
        774, "Hierarchy / पदानुक्रम",
        "Is Indra supreme?",
        "क्या इंद्र सर्वोच्च हैं?",
        "In the Rigveda, he is King of Devas. In Puranas, he becomes a subordinate post. The focus shifts from cosmic forces to the Supreme Being (Ishvara).",
        "ऋग्वेद में, वे देवताओं के राजा हैं। पुराणों में, वे एक अधीनस्थ पद बन जाते हैं। ध्यान लौकिक शक्तियों से हटकर परमेश्वर (ईश्वर) पर केंद्रित हो जाता है।"
    ),
    QuizQuestion(
        775, "Evolution / विकास",
        "Why the shift?",
        "बदलाव क्यों?",
        "As human consciousness evolved from seeking material survival (Vedas) to seeking liberation (Upanishads/Puranas), the deity conception deepened.",
        "जैसे-जैसे मानव चेतना भौतिक अस्तित्व (वेद) की खोज से मुक्ति (उपनिषद/पुराण) की खोज की ओर विकसित हुई, देवता की अवधारणा गहरी होती गई।"
    ),
    QuizQuestion(
        776, "Manifestation / अभिव्यक्ति",
        "Are gods manifestations?",
        "क्या देवता अभिव्यक्तियाँ हैं?",
        "Yes. 'Ekam Sad Vipra Bahudha Vadanti'. The Truth is One; sages call it by many names (Indra, Mitra, Varuna).",
        "हाँ। 'एकम सद विप्रा बहुधा वदन्ति'। सत्य एक है; ऋषि इसे कई नामों (इंद्र, मित्र, वरुण) से पुकारते हैं।"
    ),
    QuizQuestion(
        777, "Trimurti / त्रिमूर्ति",
        "Trimurti concept?",
        "त्रिमूर्ति अवधारणा?",
        "It evolved to simplify the complex Vedic pantheon into three clear functions: Creation (Brahma), Preservation (Vishnu), Dissolution (Shiva).",
        "यह जटिल वैदिक देवमंडल को तीन स्पष्ट कार्यों में सरल बनाने के लिए विकसित हुआ: सृष्टि (ब्रह्मा), स्थिति (विष्णु), प्रलय (शिव)।"
    ),
    QuizQuestion(
        778, "Consistency / संगति",
        "Puranic vs Vedic gods?",
        "पौराणिक बनाम वैदिक देवता?",
        "They are the same but with different emphasis. Rudra in Vedas becomes Shiva in Puranas. Vishnu in Vedas becomes Narayana in Puranas.",
        "वे समान हैं लेकिन अलग-अलग जोर के साथ। वेदों में रुद्र पुराणों में शिव बन जाते हैं। वेदों में विष्णु पुराणों में नारायण बन जाते हैं।"
    ),
    QuizQuestion(
        779, "Anthropomorphism / मानवीकरण",
        "Why gods have human traits?",
        "देवताओं में मानवीय लक्षण क्यों होते हैं?",
        "To make them relatable. We can love a God who gets angry or compassionate like us. It bridges the gap between finite and Infinite.",
        "उन्हें संबंध बनाने योग्य बनाने के लिए। हम ऐसे ईश्वर से प्रेम कर सकते हैं जो हमारी तरह क्रोधित या दयालु होता है। यह सीमित और अनंत के बीच की खाई को पाटता है।"
    ),
    QuizQuestion(
        780, "Function / कार्य",
        "Are gods teaching tools?",
        "क्या देवता शिक्षण उपकरण हैं?",
        "Yes. Ganesha teaches wisdom; Hanuman teaches service. Meditating on a deity installs that specific quality in the devotee.",
        "हाँ। गणेश बुद्धि सिखाते हैं; हनुमान सेवा सिखाते हैं। किसी देवता का ध्यान करने से भक्त में वह विशिष्ट गुण स्थापित हो जाता है।"
    ),

    // --- 781 to 790: Rishis (The Seers) ---
    QuizQuestion(
        781, "Sages / ऋषि",
        "Who were Rishis?",
        "ऋषि कौन थे?",
        "Rishis (Seers) were advanced souls who attained direct realization of Truth. They are the scientists of the inner world.",
        "ऋषि (द्रष्टा) उन्नत आत्माएं थीं जिन्होंने सत्य का प्रत्यक्ष साक्षात्कार प्राप्त किया था। वे आंतरिक जगत के वैज्ञानिक हैं।"
    ),
    QuizQuestion(
        782, "Status / स्थिति",
        "Were Rishis ordinary humans?",
        "क्या ऋषि सामान्य मनुष्य थे?",
        "No. They attained a state of consciousness far beyond the ordinary mind. They could access the 'Akashic Records' (Universal Mind).",
        "नहीं। उन्होंने सामान्य मन से बहुत परे चेतना की एक अवस्था प्राप्त की थी। वे 'आकाशिक रिकॉर्ड' (सार्वभौमिक मन) तक पहुँच सकते थे।"
    ),
    QuizQuestion(
        783, "Method / विधि",
        "How did Rishis receive knowledge?",
        "ऋषियों को ज्ञान कैसे प्राप्त हुआ?",
        "Through 'Tapas' (intense austerity) and 'Samadhi' (absorption). The Vedas were revealed to them in flashes of intuitive light.",
        " 'तप' (तीव्र तपस्या) और 'समाधि' (अवशोषण) के माध्यम से। वेद उन्हें अंतर्ज्ञान के प्रकाश की चमक में प्रकट हुए थे।"
    ),
    QuizQuestion(
        784, "Revelation / रहस्योद्घाटन",
        "Experiential or Auditory?",
        "अनुभवजन्य या श्रवण?",
        "Both. They 'saw' the mantras (Mantra-Drashta) and 'heard' the vibrations (Shruti). It was a sensory and supra-sensory experience.",
        "दोनों। उन्होंने मंत्रों को 'देखा' (मंत्र-द्रष्टा) और कंपनों को 'सुना' (श्रुति)। यह एक संवेदी और अति-संवेदी अनुभव था।"
    ),
    QuizQuestion(
        785, "Worship / पूजा",
        "Why not worship Rishis?",
        "ऋषियों की पूजा क्यों नहीं?",
        "We respect them as teachers (Acharyas) but worship God (Ishvara). They point the way; they do not want us to stop at them.",
        "हम शिक्षकों (आचार्यों) के रूप में उनका सम्मान करते हैं लेकिन ईश्वर (ईश्वर) की पूजा करते हैं। वे रास्ता दिखाते हैं; वे नहीं चाहते कि हम उन पर रुकें।"
    ),
    QuizQuestion(
        786, "Disagreement / असहमति",
        "Did Rishis disagree?",
        "क्या ऋषि असहमत थे?",
        "They debated (Shastrartha) to refine understanding. Disagreement was not conflict but a method to explore Truth from all angles.",
        "उन्होंने समझ को परिष्कृत करने के लिए बहस (शास्त्रार्थ) की। असहमति संघर्ष नहीं थी बल्कि सभी कोणों से सत्य का पता लगाने की एक विधि थी।"
    ),
    QuizQuestion(
        787, "Preservation / संरक्षण",
        "How was tradition preserved?",
        "परंपरा को कैसे संरक्षित किया गया?",
        "Through oral Parampara (Lineage). A father taught his son, or a Guru taught his disciple, ensuring the knowledge survived thousands of years.",
        "मौखिक परंपरा (वंश) के माध्यम से। पिता ने अपने पुत्र को सिखाया, या गुरु ने अपने शिष्य को सिखाया, यह सुनिश्चित करते हुए कि ज्ञान हजारों वर्षों तक जीवित रहे।"
    ),
    QuizQuestion(
        788, "Writing / लेखन",
        "Why was writing avoided?",
        "लेखन से क्यों बचा गया?",
        "Because intonation (Svara) is crucial in mantras. Writing cannot capture the precise pitch and rhythm needed to activate the mantra's power.",
        "क्योंकि मंत्रों में स्वर (Svara) महत्वपूर्ण है। लेखन मंत्र की शक्ति को सक्रिय करने के लिए आवश्यक सटीक पिच और लय को पकड़ नहीं सकता।"
    ),
    QuizQuestion(
        789, "Reliability / विश्वसनीयता",
        "Is oral transmission reliable?",
        "क्या मौखिक संचरण विश्वसनीय है?",
        "Yes. They used complex mathematical chanting methods (Ghana, Jata patha) which acted like error-correction codes to prevent any change.",
        "हाँ। उन्होंने जटिल गणितीय जप विधियों (घन, जटा पाठ) का उपयोग किया जो किसी भी परिवर्तन को रोकने के लिए त्रुटि-सुधार कोड की तरह काम करते थे।"
    ),
    QuizQuestion(
        790, "Access / पहुँच",
        "Access Rishi knowledge today?",
        "आज ऋषि ज्ञान तक पहुँच?",
        "Yes. The scriptures are available. Also, the 'Rishi consciousness' is eternal; one can tune into it through deep meditation even now.",
        "हाँ। शास्त्र उपलब्ध हैं। साथ ही, 'ऋषि चेतना' शाश्वत है; कोई भी अभी भी गहरे ध्यान के माध्यम से इसमें ट्यून कर सकता है।"
    ),

    // --- 791 to 800: Paths (Yoga) ---
    QuizQuestion(
        791, "Karma Yoga / कर्म योग",
        "What is Karma Yoga?",
        "कर्म योग क्या है?",
        "The path of selfless action. You do your duty without attachment to the results, offering the fruit to God. It purifies the heart.",
        "निस्वार्थ कर्म का मार्ग। आप परिणामों के प्रति आसक्ति के बिना अपना कर्तव्य करते हैं, फल ईश्वर को अर्पित करते हैं। यह हृदय को शुद्ध करता है।"
    ),
    QuizQuestion(
        792, "Bhakti Yoga / भक्ति योग",
        "What is Bhakti Yoga?",
        "भक्ति योग क्या है?",
        "The path of love and devotion. By channeling emotions toward God, the ego dissolves in the sweetness of divine relationship.",
        "प्रेम और भक्ति का मार्ग। भावनाओं को ईश्वर की ओर मोड़कर, अहंकार दिव्य संबंध की मिठास में विलीन हो जाता है।"
    ),
    QuizQuestion(
        793, "Jnana Yoga / ज्ञान योग",
        "What is Jnana Yoga?",
        "ज्ञान योग क्या है?",
        "The path of wisdom and inquiry. Using the intellect to distinguish between the Real (Self) and the Unreal (World). 'Who am I?'",
        "ज्ञान और विचार का मार्ग। वास्तविक (आत्मा) और अवास्तविक (संसार) के बीच अंतर करने के लिए बुद्धि का उपयोग करना। 'मैं कौन हूँ?'"
    ),
    QuizQuestion(
        794, "Integration / एकीकरण",
        "Are paths separate?",
        "क्या मार्ग अलग हैं?",
        "They start separately but merge. You cannot love (Bhakti) without knowing (Jnana), and you cannot know without acting (Karma).",
        "वे अलग-अलग शुरू होते हैं लेकिन मिल जाते हैं। आप जाने बिना (ज्ञान) प्यार (भक्ति) नहीं कर सकते, और आप कार्य (कर्म) किए बिना जान नहीं सकते।"
    ),
    QuizQuestion(
        795, "Hierarchy / पदानुक्रम",
        "Which path is highest?",
        "कौन सा मार्ग सर्वोच्च है?",
        "The one that fits *you*. For a fish, swimming is best; for a bird, flying. Scriptures praise all paths to encourage different seekers.",
        "वह जो *आप* पर फिट बैठता है। मछली के लिए तैरना सबसे अच्छा है; पक्षी के लिए उड़ना। शास्त्र विभिन्न साधकों को प्रोत्साहित करने के लिए सभी मार्गों की प्रशंसा करते हैं।"
    ),
    QuizQuestion(
        796, "Preference / वरीयता",
        "Do texts favor paths?",
        "क्या ग्रंथ मार्गों का पक्ष लेते हैं?",
        "Yes. The Gita emphasizes Karma/Bhakti; the Upanishads emphasize Jnana. This is to provide focus for specific types of students.",
        "हाँ। गीता कर्म/भक्ति पर जोर देती है; उपनिषद ज्ञान पर जोर देते हैं। यह विशिष्ट प्रकार के छात्रों के लिए फोकस प्रदान करने के लिए है।"
    ),
    QuizQuestion(
        797, "Flexibility / लचीलापन",
        "Can one switch paths?",
        "क्या कोई मार्ग बदल सकता है?",
        "Yes. Just as you change gears in a car, you may need Karma Yoga to start, Bhakti to sustain, and Jnana to finish.",
        "हाँ। जैसे आप कार में गियर बदलते हैं, वैसे ही आपको शुरू करने के लिए कर्म योग, बनाए रखने के लिए भक्ति और समाप्त करने के लिए ज्ञान की आवश्यकता हो सकती है।"
    ),
    QuizQuestion(
        798, "Suitability / उपयुक्तता",
        "Is one path for all?",
        "क्या एक मार्ग सबके लिए है?",
        "No. Hinduism is not a 'one size fits all' religion. It offers a buffet of options because human temperaments vary widely.",
        "नहीं। हिंदू धर्म 'एक आकार सभी के लिए उपयुक्त' धर्म नहीं है। यह विकल्पों का एक बुफे प्रदान करता है क्योंकि मानवीय स्वभाव व्यापक रूप से भिन्न होते हैं।"
    ),
    QuizQuestion(
        799, "Purpose / उद्देश्य",
        "Why multiple paths?",
        "अनेक मार्ग क्यों?",
        "To ensure no one is left behind. Whether you are active, emotional, or intellectual, there is a valid path for you to reach God.",
        "यह सुनिश्चित करने के लिए कि कोई पीछे न छूटे। चाहे आप सक्रिय हों, भावुक हों या बौद्धिक हों, आपके लिए ईश्वर तक पहुँचने का एक मान्य मार्ग है।"
    ),
    QuizQuestion(
        800, "Goal / लक्ष्य",
        "Is liberation path-dependent?",
        "क्या मुक्ति मार्ग पर निर्भर है?",
        "The destination is the same (Freedom). The scenery along the road differs, but they all arrive at the same mountaintop.",
        "गंतव्य एक ही है (स्वतंत्रता)। सड़क के किनारे के दृश्य अलग-अलग होते हैं, लेकिन वे सभी एक ही पहाड़ की चोटी पर पहुँचते हैं।"
    ),
    // --- 801 to 810: Rituals, Symbols & Practice ---
    QuizQuestion(
        801, "Rituals / अनुष्ठान",
        "Why were Yajnas important?",
        "यज्ञ महत्वपूर्ण क्यों थे?",
        "Yajnas (Fire Sacrifices) were the primary method to connect with cosmic forces (Devas). They symbolize the offering of the individual ego into the fire of Divine Will.",
        "यज्ञ (अग्नि बलिदान) लौकिक शक्तियों (देवताओं) से जुड़ने की प्राथमिक विधि थी। वे ईश्वरीय इच्छा की अग्नि में व्यक्तिगत अहंकार की आहुति का प्रतीक हैं।"
    ),
    QuizQuestion(
        802, "Relevance / प्रासंगिकता",
        "Are rituals necessary today?",
        "क्या आज अनुष्ठान आवश्यक हैं?",
        "They are useful disciplines. Just as a soldier drills to maintain readiness, a seeker performs rituals to maintain spiritual focus and purity.",
        "वे उपयोगी अनुशासन हैं। जैसे एक सैनिक तत्परता बनाए रखने के लिए अभ्यास करता है, वैसे ही एक साधक आध्यात्मिक एकाग्रता और पवित्रता बनाए रखने के लिए अनुष्ठान करता है।"
    ),
    QuizQuestion(
        803, "Symbolism / प्रतीकवाद",
        "Do rituals have inner meaning?",
        "क्या अनुष्ठानों का आंतरिक अर्थ है?",
        "Yes. Breaking a coconut symbolizes breaking the hard ego to reveal the sweet inner self. Every ritual act is a language of the subconscious.",
        "हाँ। नारियल फोड़ना मीठे आंतरिक स्व को प्रकट करने के लिए कठोर अहंकार को तोड़ने का प्रतीक है। प्रत्येक अनुष्ठान क्रिया अवचेतन की एक भाषा है।"
    ),
    QuizQuestion(
        804, "Understanding / समझ",
        "Rituals without understanding?",
        "बिना समझे अनुष्ठान?",
        "They still work to some extent due to the power of sound (Mantra) and atmosphere, but conscious participation makes them infinitely more powerful.",
        "ध्वनि (मंत्र) और वातावरण की शक्ति के कारण वे अभी भी कुछ हद तक काम करते हैं, लेकिन सचेत भागीदारी उन्हें अनंत गुना अधिक शक्तिशाली बनाती है।"
    ),
    QuizQuestion(
        805, "Psychology / मनोविज्ञान",
        "Are symbols psychological tools?",
        "क्या प्रतीक मनोवैज्ञानिक उपकरण हैं?",
        "Yes. The mind cannot easily grasp the abstract Formless. Symbols (Lingam, Om, Lotus) give the mind a handle to hold onto the Infinite.",
        "हाँ। मन अमूर्त निराकार को आसानी से नहीं समझ सकता। प्रतीक (लिंगम, ओम, कमल) मन को अनंत को पकड़ने के लिए एक हैंडल देते हैं।"
    ),
    QuizQuestion(
        806, "Fire / अग्नि",
        "Why fire is central?",
        "अग्नि केंद्रीय क्यों है?",
        "Agni is the 'Messenger'. It transforms gross offerings (Ghee/Grains) into subtle energy (Smoke/Vibration) that reaches the Devas.",
        "अग्नि 'दूत' है। यह स्थूल आहुति (घी/अनाज) को सूक्ष्म ऊर्जा (धुआँ/कंपन) में बदल देती है जो देवताओं तक पहुँचती है।"
    ),
    QuizQuestion(
        807, "Mantra / मंत्र",
        "Are mantras vibrational?",
        "क्या मंत्र कंपन हैं?",
        "Yes. Mantras are not mere poetry; they are 'Sonic Codes'. The specific arrangement of syllables creates vibrations that alter consciousness.",
        "हाँ। मंत्र केवल कविता नहीं हैं; वे 'ध्वनि कोड' हैं। अक्षरों की विशिष्ट व्यवस्था कंपन पैदा करती है जो चेतना को बदल देती है।"
    ),
    QuizQuestion(
        808, "Pronunciation / उच्चारण",
        "Does pronunciation matter?",
        "क्या उच्चारण मायने रखता है?",
        "In Vedic Mantras, yes. The power lies in the sound frequency (Svara). In Bhakti (prayer), the feeling (Bhava) matters more than pronunciation.",
        "वैदिक मंत्रों में, हाँ। शक्ति ध्वनि आवृत्ति (स्वर) में निहित है। भक्ति (प्रार्थना) में, उच्चारण से अधिक भाव (भावना) मायने रखता है।"
    ),
    QuizQuestion(
        809, "Intention / इरादा",
        "Can intention replace ritual?",
        "क्या इरादा अनुष्ठान की जगह ले सकता है?",
        "Yes. This is 'Manasa Puja' (Mental Worship). It is considered higher but more difficult because it requires immense concentration.",
        "हाँ। यह 'मानस पूजा' (मानसिक पूजा) है। इसे उच्च माना जाता है लेकिन अधिक कठिन क्योंकि इसके लिए अत्यधिक एकाग्रता की आवश्यकता होती है।"
    ),
    QuizQuestion(
        810, "Worship / पूजा",
        "Inner vs Outer worship?",
        "आंतरिक बनाम बाहरी पूजा?",
        "Outer worship purifies the environment and senses. Inner worship purifies the mind and heart. Both are steps on the same ladder.",
        "बाहरी पूजा वातावरण और इंद्रियों को शुद्ध करती है। आंतरिक पूजा मन और हृदय को शुद्ध करती है। दोनों एक ही सीढ़ी के पायदान हैं।"
    ),

    // --- 811 to 820: Mokṣa (Liberation) in Scriptures ---
    QuizQuestion(
        811, "Moksha / मोक्ष",
        "Moksha in Vedas?",
        "वेदों में मोक्ष?",
        "It is often described as 'Amritatvam' (Immortality) or reaching the 'Paramam Padam' (Highest Abode) of Vishnu, where there is only Light.",
        "इसे अक्सर 'अमृतत्व' (अमरता) या विष्णु के 'परम पद' (सर्वोच्च धाम) तक पहुंचने के रूप में वर्णित किया जाता है, जहां केवल प्रकाश है।"
    ),
    QuizQuestion(
        812, "Consistency / संगति",
        "Is Moksha same in all texts?",
        "क्या सभी ग्रंथों में मोक्ष समान है?",
        "The state (freedom from suffering) is same, but descriptions differ: merging into light (Sayujya) vs eternal service (Kainkarya).",
        "अवस्था (दुख से मुक्ति) समान है, लेकिन वर्णन भिन्न हैं: प्रकाश में विलीन होना (सायुज्य) बनाम शाश्वत सेवा (कैंकर्य)।"
    ),
    QuizQuestion(
        813, "Nature / स्वरूप",
        "Union or Realization?",
        "मिलन या साक्षात्कार?",
        "Yoga calls it Union (joining individual to cosmic). Vedanta calls it Realization (discovering you were never separate).",
        "योग इसे मिलन (व्यक्तिगत को लौकिक से जोड़ना) कहता है। वेदांत इसे साक्षात्कार (यह खोजना कि आप कभी अलग नहीं थे) कहता है।"
    ),
    QuizQuestion(
        814, "Timing / समय",
        "Reachable in this life?",
        "क्या इस जीवन में प्राप्य है?",
        "Yes. This is 'Jivanmukti' (Liberated while living). You do not have to die to be free; you have to 'die' to your ego.",
        "हाँ। यह 'जीवनमुक्ति' (जीते जी मुक्त) है। मुक्त होने के लिए आपको मरने की जरूरत नहीं है; आपको अपने अहंकार के प्रति 'मरना' होगा।"
    ),
    QuizQuestion(
        815, "Liberated Beings / मुक्त आत्माएं",
        "Do Puranas describe liberated beings?",
        "क्या पुराण मुक्त प्राणियों का वर्णन करते हैं?",
        "Yes. Sages like Shukadeva and Jadabharata are described as wandering in total bliss, indifferent to heat, cold, honor, or insult.",
        "हाँ। शुकदेव और जड़भरत जैसे ऋषियों को पूर्ण आनंद में घूमते हुए, गर्मी, सर्दी, सम्मान या अपमान के प्रति उदासीन वर्णित किया गया है।"
    ),
    QuizQuestion(
        816, "Destinations / गंतव्य",
        "Is Vaikuntha liberation?",
        "क्या वैकुंठ मुक्ति है?",
        "For Vaishnavas, yes. It is a spiritual planet free from anxiety (Kuntha). It is a state of eternal proximity (Samipya) to God.",
        "वैष्णवों के लिए, हाँ। यह चिंता (कुंठ) से मुक्त एक आध्यात्मिक लोक है। यह ईश्वर के शाश्वत निकटता (सामीप्य) की अवस्था है।"
    ),
    QuizQuestion(
        817, "Destinations / गंतव्य",
        "Is Kailasa liberation?",
        "क्या कैलाश मुक्ति है?",
        "It represents the state of absolute stillness and oneness with Shiva. Mythologically, it is the abode of the Yogi of Yogis.",
        "यह पूर्ण स्थिरता और शिव के साथ एकता की अवस्था का प्रतिनिधित्व करता है। पौराणिक रूप से, यह योगियों के योगी का निवास स्थान है।"
    ),
    QuizQuestion(
        818, "Destinations / गंतव्य",
        "Is Brahmaloka liberation?",
        "क्या ब्रह्मलोक मुक्ति है?",
        "It is the highest heaven. Residents there attain 'Krama Mukti' (Gradual Liberation) when the universe dissolves along with Brahma.",
        "यह सर्वोच्च स्वर्ग है। वहां के निवासी 'क्रम मुक्ति' (क्रमिक मुक्ति) प्राप्त करते हैं जब ब्रह्मा के साथ ब्रह्मांड विलीन हो जाता है।"
    ),
    QuizQuestion(
        819, "State / अवस्था",
        "Post-Moksha state?",
        "मोक्ष के बाद की अवस्था?",
        "It is 'Avyakta' (Unmanifest). Words cannot describe it. It is like a salt doll dissolving in the ocean—who is left to describe it?",
        "यह 'अव्यक्त' है। शब्द इसका वर्णन नहीं कर सकते। यह समुद्र में घुलने वाली नमक की गुड़िया की तरह है—इसका वर्णन करने के लिए कौन बचा है?"
    ),
    QuizQuestion(
        820, "Ineffability / अनिर्वचनीयता",
        "Is Moksha beyond description?",
        "क्या मोक्ष वर्णन से परे है?",
        "Yes. Upanishads use 'Neti Neti' (Not this, Not this). It is not void, but it is not 'thing' either. It is pure fullness.",
        "हाँ। उपनिषद 'नेति नेति' (यह नहीं, यह नहीं) का उपयोग करते हैं। यह शून्य नहीं है, लेकिन यह 'वस्तु' भी नहीं है। यह शुद्ध पूर्णता है।"
    ),

    // --- 821 to 830: Contradictions & Interpretation ---
    QuizQuestion(
        821, "Contradictions / विरोधाभास",
        "Why scriptures contradict?",
        "शास्त्र विरोधाभासी क्यों हैं?",
        "Because they address different levels of students (Adhikari Bheda). You tell a child 'Sun rises', but a student 'Earth rotates'. Both are correct in context.",
        "क्योंकि वे छात्रों के विभिन्न स्तरों (अधिकारी भेद) को संबोधित करते हैं। आप बच्चे से कहते हैं 'सूरज उगता है', लेकिन छात्र से 'पृथ्वी घूमती है'। संदर्भ में दोनों सही हैं।"
    ),
    QuizQuestion(
        822, "Pedagogy / शिक्षाशास्त्र",
        "Are contradictions intentional?",
        "क्या विरोधाभास जानबूझकर हैं?",
        "Yes. They force the intellect to stop making rigid concepts and look deeper for the unifying thread (Sutra).",
        "हाँ। वे बुद्धि को कठोर अवधारणाएं बनाना बंद करने और एकीकरण सूत्र (सूत्र) के लिए गहराई से देखने के लिए मजबूर करते हैं।"
    ),
    QuizQuestion(
        823, "Context / संदर्भ",
        "Does context resolve contradictions?",
        "क्या संदर्भ विरोधाभासों को हल करता है?",
        "Always. 'Ahimsa' is the rule for a Sannyasi (Monk), but 'Fight' is the rule for a Kshatriya (Soldier) protecting the nation.",
        "हमेशा। 'अहिंसा' एक संन्यासी (भिक्षु) के लिए नियम है, लेकिन राष्ट्र की रक्षा करने वाले क्षत्रिय (सैनिक) के लिए 'लड़ना' नियम है।"
    ),
    QuizQuestion(
        824, "Authority / अधिकार",
        "Can one scripture override another?",
        "क्या एक शास्त्र दूसरे को रद्द कर सकता है?",
        "Sruti (Vedas) overrides Smriti (Law books). Direct realization overrides reading. The higher truth always subsumes the lower.",
        "श्रुति (वेद) स्मृति (कानून की किताबों) को रद्द करती है। प्रत्यक्ष साक्षात्कार पढ़ने को रद्द करता है। उच्च सत्य हमेशा निम्न को समाहित कर लेता है।"
    ),
    QuizQuestion(
        825, "Vedanta / वेदांत",
        "Is Vedanta final authority?",
        "क्या वेदांत अंतिम अधिकार है?",
        "For the nature of Reality, yes. Ritual texts are authorities on action; Vedanta is the authority on the Actor (The Self).",
        "वास्तविकता के स्वरूप के लिए, हाँ। अनुष्ठान ग्रंथ क्रिया पर अधिकार हैं; वेदांत कर्ता (आत्मा) पर अधिकार है।"
    ),
    QuizQuestion(
        826, "Commentaries / भाष्य",
        "Why commentaries differ?",
        "भाष्य अलग क्यों होते हैं?",
        "Shankara saw the Ocean (Oneness). Ramanuja saw the relationship between Wave and Ocean. Madhva saw the distinction. All are valid viewpoints.",
        "शंकर ने सागर (एकता) को देखा। रामानुज ने लहर और सागर के बीच के संबंध को देखा। मध्व ने भेद को देखा। सभी मान्य दृष्टिकोण हैं।"
    ),
    QuizQuestion(
        827, "Truth / सत्य",
        "Is truth dependent on interpretation?",
        "क्या सत्य व्याख्या पर निर्भर है?",
        "No. Truth IS. Interpretation is just the mental dress we put on Truth. Fire burns regardless of whether you interpret it as chemical or divine.",
        "नहीं। सत्य 'है'। व्याख्या केवल वह मानसिक पोशाक है जो हम सत्य को पहनाते हैं। आग जलती है, चाहे आप इसे रासायनिक मानें या दिव्य।"
    ),
    QuizQuestion(
        828, "Conflict / संघर्ष",
        "Can misunderstanding cause conflict?",
        "क्या गलतफहमी संघर्ष का कारण बन सकती है?",
        "Yes. Taking metaphors literally causes fanaticism. Understanding the spirit behind the letter brings harmony.",
        "हाँ। रूपकों को शाब्दिक रूप से लेने से कट्टरता पैदा होती है। अक्षर के पीछे की भावना को समझने से सामंजस्य आता है।"
    ),
    QuizQuestion(
        829, "Attitude / दृष्टिकोण",
        "Humility in understanding?",
        "समझने में विनम्रता?",
        "Crucial. One must approach scripture with 'Shraddha' (Trust), willing to listen, rather than with a judgment to criticize.",
        "महत्वपूर्ण। किसी को 'श्रद्धा' (विश्वास) के साथ शास्त्र के पास जाना चाहिए, आलोचना करने के निर्णय के बजाय सुनने के लिए तैयार रहना चाहिए।"
    ),
    QuizQuestion(
        830, "Authority / अधिकार",
        "Direct experience above text?",
        "ग्रंथ से ऊपर प्रत्यक्ष अनुभव?",
        "Yes. The Vedas themselves say 'Neti Neti'—Truth is beyond words. Once you taste sugar, you don't need the dictionary definition of 'sweet'.",
        "हाँ। वेद स्वयं कहते हैं 'नेति नेति'—सत्य शब्दों से परे है। एक बार जब आप चीनी चख लेते हैं, तो आपको 'मीठा' की शब्दकोश परिभाषा की आवश्यकता नहीं होती है।"
    ),

    // --- 831 to 840: Relevance Today ---
    QuizQuestion(
        831, "Modernity / आधुनिकता",
        "Are Vedas relevant today?",
        "क्या वेद आज प्रासंगिक हैं?",
        "Gravity applies today just as it did in 5000 BC. Spiritual laws (Karma, Dharma, Unity) are timeless physics of the soul.",
        "गुरुत्वाकर्षण आज भी वैसे ही लागू होता है जैसे 5000 ईसा पूर्व में होता था। आध्यात्मिक नियम (कर्म, धर्म, एकता) आत्मा के कालातीत भौतिकी हैं।"
    ),
    QuizQuestion(
        832, "Guidance / मार्गदर्शन",
        "Can ancient texts guide modern life?",
        "क्या प्राचीन ग्रंथ आधुनिक जीवन का मार्गदर्शन कर सकते हैं?",
        "Yes. Human nature (greed, anger, love, fear) hasn't changed. The cure for the human condition given in Gita is still the cure.",
        "हाँ। मानव स्वभाव (लोभ, क्रोध, प्रेम, भय) नहीं बदला है। गीता में दी गई मानव स्थिति की औषधि आज भी औषधि है।"
    ),
    QuizQuestion(
        833, "Science / विज्ञान",
        "Science replacing scripture?",
        "विज्ञान शास्त्र की जगह ले रहा है?",
        "Science deals with the 'Seen' (Matter). Scripture deals with the 'Seer' (Consciousness). They are complementary eyes, not competitors.",
        "विज्ञान 'दृश्य' (पदार्थ) से संबंधित है। शास्त्र 'द्रष्टा' (चेतना) से संबंधित है। वे पूरक नेत्र हैं, प्रतियोगी नहीं।"
    ),
    QuizQuestion(
        834, "Harmony / सामंजस्य",
        "Can Vedas coexist with science?",
        "क्या वेद विज्ञान के साथ सह-अस्तित्व में रह सकते हैं?",
        "Perfectly. Great physicists like Schrödinger and Tesla found inspiration in Vedanta because it accommodates infinity and consciousness.",
        "पूरी तरह से। श्रोडिंगर और टेस्ला जैसे महान भौतिकविदों ने वेदांत में प्रेरणा पाई क्योंकि यह अनंतता और चेतना को समाहित करता है।"
    ),
    QuizQuestion(
        835, "Evolution / विकास",
        "Is Sanatana Dharma evolving?",
        "क्या सनातन धर्म विकसित हो रहा है?",
        "The Core (Sanatana) is constant. The Custom (Dharma) evolves. It absorbs new truths and discards outdated social habits.",
        "मूल (सनातन) स्थिर है। रिवाज (धर्म) विकसित होता है। यह नए सत्यों को आत्मसात करता है और पुरानी सामाजिक आदतों को त्याग देता है।"
    ),
    QuizQuestion(
        836, "Adaptation / अनुकूलन",
        "Can scriptures adapt?",
        "क्या शास्त्र अनुकूलित हो सकते हैं?",
        "Interpretation adapts. We no longer perform horse sacrifices, but we sacrifice our animalistic ego. The essence remains, the form changes.",
        "व्याख्या अनुकूलित होती है। हम अब अश्वमेध नहीं करते, लेकिन हम अपने पाशविक अहंकार की बलि देते हैं। सार वही रहता है, रूप बदलता है।"
    ),
    QuizQuestion(
        837, "Faith / आस्था",
        "Blind faith warned against?",
        "अंधविश्वास के खिलाफ चेतावनी?",
        "Yes. Krishna tells Arjuna: 'Pariprashnena' (By exhaustive questioning). Blind faith is weak; reasoned faith is strong.",
        "हाँ। कृष्ण अर्जुन से कहते हैं: 'परिप्रश्नेन' (गहन पूछताछ द्वारा)। अंधविश्वास कमजोर है; तर्कपूर्ण विश्वास मजबूत है।"
    ),
    QuizQuestion(
        838, "Inquiry / विचार",
        "Scriptures encourage questioning?",
        "शास्त्र पूछताछ को प्रोत्साहित करते हैं?",
        "Yes. The Upanishads are dialogues (Q&A). Nachiketa questioned Death (Yama). Questioning is the primary tool of Jnana Yoga.",
        "हाँ। उपनिषद संवाद (प्रश्नोत्तरी) हैं। नचिकेता ने मृत्यु (यम) से प्रश्न किए। पूछताछ ज्ञान योग का प्राथमिक उपकरण है।"
    ),
    QuizQuestion(
        839, "Doubt / संदेह",
        "Is doubt respected?",
        "क्या संदेह का सम्मान किया जाता है?",
        "A sincere doubter is a seeker. A cynic is a blocker. Sincere doubt leads to investigation, which leads to discovery.",
        "एक सच्चा संदेह करने वाला साधक होता है। एक निंदक अवरोधक होता है। सच्चा संदेह जांच की ओर ले जाता है, जो खोज की ओर ले जाता है।"
    ),
    QuizQuestion(
        840, "Realization / साक्षात्कार",
        "Is realization the true scripture?",
        "क्या साक्षात्कार सच्चा शास्त्र है?",
        "Yes. The Vedas say: 'For the knower of Brahman, the Vedas are of as much use as a pond in a flooded place.' Realization is the ocean.",
        "हाँ। वेद कहते हैं: 'ब्रह्म ज्ञानी के लिए, वेद उतने ही उपयोगी हैं जितना बाढ़ वाले स्थान में तालाब।' साक्षात्कार सागर है।"
    ),

    // --- 841 to 850: Ultimate Scriptural Inquiry ---
    QuizQuestion(
        841, "The Seeker / साधक",
        "Who is the seeker in scriptures?",
        "शास्त्रों में साधक कौन है?",
        "The Ego (Jiva) is the seeker. It feels incomplete and seeks the Whole. When it finds the Whole, the seeker disappears.",
        "अहंकार (जीव) साधक है। यह अपूर्ण महसूस करता है और पूर्ण की तलाश करता है। जब उसे पूर्ण मिल जाता है, तो साधक गायब हो जाता है।"
    ),
    QuizQuestion(
        842, "The Knower / ज्ञाता",
        "Who is the knower of knowledge?",
        "ज्ञान का ज्ञाता कौन है?",
        "The Self (Atman). The mind thinks, but the Self knows. The Self is the light that illumines both ignorance and knowledge.",
        "आत्मा (आत्मन)। मन सोचता है, लेकिन आत्मा जानती है। आत्मा वह प्रकाश है जो अज्ञान और ज्ञान दोनों को प्रकाशित करती है।"
    ),
    QuizQuestion(
        843, "Description / वर्णन",
        "Is God described?",
        "क्या ईश्वर वर्णित है?",
        "Only pointed to via 'Lakshana' (Pointers). You cannot describe the taste of sugar to someone who hasn't tasted it; you can only compare it.",
        "केवल 'लक्षण' (संकेत) के माध्यम से इशारा किया गया है। आप चीनी का स्वाद उस व्यक्ति को नहीं बता सकते जिसने इसे नहीं चखा है; आप केवल इसकी तुलना कर सकते हैं।"
    ),
    QuizQuestion(
        844, "Silence / मौन",
        "Is silence the final Upanishad?",
        "क्या मौन अंतिम उपनिषद है?",
        "Yes. Where words end, Truth begins. The silence between two thoughts is the face of Brahman.",
        "हाँ। जहाँ शब्द समाप्त होते हैं, सत्य शुरू होता है। दो विचारों के बीच का मौन ब्रह्म का चेहरा है।"
    ),
    QuizQuestion(
        845, "Time / काल",
        "Truth revealed gradually?",
        "सत्य धीरे-धीरे प्रकट होता है?",
        "Understanding is gradual (like cleaning a mirror). Realization is instant (like seeing your reflection once clean).",
        "समझ क्रमिक है (जैसे दर्पण साफ करना)। साक्षात्कार तत्काल है (जैसे साफ होने पर अपना प्रतिबिंब देखना)।"
    ),
    QuizQuestion(
        846, "Discovery / खोज",
        "Liberation taught or discovered?",
        "मुक्ति सिखाई जाती है या खोजी जाती है?",
        "Discovered. You cannot teach a sleeper to be awake; you can only shake him. Scriptures are the shaking.",
        "खोजी जाती है। आप सोने वाले को जागना नहीं सिखा सकते; आप उसे केवल हिला सकते हैं। शास्त्र वह हिलाना हैं।"
    ),
    QuizQuestion(
        847, "Map / नक्शा",
        "Scriptures maps or destinations?",
        "शास्त्र नक्शे हैं या गंतव्य?",
        "Maps. A map of Paris is not Paris. You must travel. Don't worship the book; walk the path it shows.",
        "नक्शे। पेरिस का नक्शा पेरिस नहीं है। आपको यात्रा करनी होगी। किताब की पूजा मत करो; वह जो रास्ता दिखाती है उस पर चलो।"
    ),
    QuizQuestion(
        848, "Experience / अनुभव",
        "Experience final authority?",
        "अनुभव अंतिम अधिकार?",
        " 'Anubhava' (Direct Perception) is the gold standard. Logic and scripture are supporting evidence. Only tasting the fruit proves its sweetness.",
        " 'अनुभव' (प्रत्यक्ष अनुभूति) स्वर्ण मानक है। तर्क और शास्त्र सहायक प्रमाण हैं। केवल फल चखना ही उसकी मिठास साबित करता है।"
    ),
    QuizQuestion(
        849, "Separation / अलगाव",
        "Is reader separate from Truth?",
        "क्या पाठक सत्य से अलग है?",
        "No. 'Tat Tvam Asi'. The Consciousness reading these words is the very Truth the words are talking about.",
        "नहीं। 'तत्वमसि'। इन शब्दों को पढ़ने वाली चेतना वही सत्य है जिसके बारे में शब्द बात कर रहे हैं।"
    ),
    QuizQuestion(
        850, "Goal / लक्ष्य",
        "Goal of all texts?",
        "सभी ग्रंथों का लक्ष्य?",
        "To destroy the darkness of 'I am the body' and reveal the sun of 'I am Spirit'. To set you free.",
        " 'मैं शरीर हूँ' के अंधेरे को नष्ट करना और 'मैं आत्मा हूँ' के सूर्य को प्रकट करना। आपको मुक्त करना।"
    ),
    // --- 851 to 860: Closing Questions (Myth & Poetry) ---
    QuizQuestion(
        851, "Expression / अभिव्यक्ति",
        "Why did sages use poetry?",
        "ऋषियों ने कविता का प्रयोग क्यों किया?",
        "Logic speaks to the head; Poetry speaks to the heart. Truth is not just a fact; it is a feeling (Rasa) that requires the language of beauty.",
        "तर्क सिर से बात करता है; कविता दिल से बात करती है। सत्य केवल एक तथ्य नहीं है; यह एक भावना (रस) है जिसके लिए सुंदरता की भाषा की आवश्यकता होती है।"
    ),
    QuizQuestion(
        852, "Mythology / पौराणिक कथा",
        "Why myths convey truth?",
        "मिथक सत्य को क्यों व्यक्त करते हैं?",
        "Myths bypass the rigid intellect and plant seeds in the subconscious. A story like the churning of the ocean explains spiritual psychology better than a textbook.",
        "मिथक कठोर बुद्धि को दरकिनार कर अवचेतन में बीज बोते हैं। समुद्र मंथन जैसी कहानी पाठ्यपुस्तक की तुलना में आध्यात्मिक मनोविज्ञान को बेहतर ढंग से समझाती है।"
    ),
    QuizQuestion(
        853, "Narrative / आख्यान",
        "Narrative vs Logic?",
        "आख्यान बनाम तर्क?",
        "Logic dissects; Narrative connects. Logic cuts the flower to study it; Narrative smells the flower to enjoy it.",
        "तर्क चीर-फाड़ करता है; आख्यान जोड़ता है। तर्क फूल का अध्ययन करने के लिए उसे काटता है; आख्यान उसका आनंद लेने के लिए उसे सूंघता है।"
    ),
    QuizQuestion(
        854, "Symbolism / प्रतीकवाद",
        "Can symbols bypass intellect?",
        "क्या प्रतीक बुद्धि को दरकिनार कर सकते हैं?",
        "Yes. The Swastika or Om communicates a complex metaphysics instantly to the soul without a single word being spoken.",
        "हाँ। स्वस्तिक या ओम एक शब्द बोले बिना आत्मा को एक जटिल तत्वमीमांसा तुरंत सूचित कर देते हैं।"
    ),
    QuizQuestion(
        855, "Wisdom / ज्ञान",
        "Is devotion wisdom?",
        "क्या भक्ति बुद्धिमानी है?",
        "Yes. It is the wisdom of the heart. Knowing that 'I am small and God is Great' dissolves the ego faster than intellectual gymnastics.",
        "हाँ। यह हृदय की बुद्धिमानी है। यह जानना कि 'मैं छोटा हूँ और ईश्वर महान है', बौद्धिक कसरत की तुलना में अहंकार को तेजी से घोलता है।"
    ),
    QuizQuestion(
        856, "Compassion / करुणा",
        "Is wisdom compassionate?",
        "क्या ज्ञान करणामय है?",
        "Inevitably. When you see yourself in everyone (Sarvatma-bhava), you cannot help but love them. Cruelty is a symptom of ignorance.",
        "अनिवार्य रूप से। जब आप सभी में खुद को देखते हैं (सर्वात्म-भाव), तो आप उनसे प्यार किए बिना नहीं रह सकते। क्रूरता अज्ञानता का लक्षण है।"
    ),
    QuizQuestion(
        857, "Love / प्रेम",
        "Is love central?",
        "क्या प्रेम केंद्रीय है?",
        "Yes. Love is the gravity of the spiritual world. It is the force that pulls the separated soul back to the Source.",
        "हाँ। प्रेम आध्यात्मिक जगत का गुरुत्वाकर्षण है। यह वह शक्ति है जो अलग हुई आत्मा को वापस स्रोत की ओर खींचती है।"
    ),
    QuizQuestion(
        858, "Knowledge / ज्ञान",
        "Fear dissolved by knowledge?",
        "ज्ञान से भय का नाश?",
        "Yes. You fear the rope thinking it is a snake. When the light of knowledge shows it is a rope, fear vanishes instantly.",
        "हाँ। आप रस्सी को सांप समझकर डरते हैं। जब ज्ञान का प्रकाश दिखाता है कि यह रस्सी है, तो डर तुरंत गायब हो जाता है।"
    ),
    QuizQuestion(
        859, "State / अवस्था",
        "Is peace the natural state?",
        "क्या शांति स्वाभाविक अवस्था है?",
        "Yes. Peace is not something you create; it is who you are when you stop disturbing yourself. It is the background of all experience.",
        "हाँ। शांति कोई ऐसी चीज नहीं है जिसे आप बनाते हैं; यह वह है जो आप तब होते हैं जब आप खुद को परेशान करना बंद कर देते हैं। यह सभी अनुभवों की पृष्ठभूमि है।"
    ),
    QuizQuestion(
        860, "Remembrance / स्मरण",
        "Is liberation remembrance?",
        "क्या मुक्ति स्मरण है?",
        "Yes. It is remembering the necklace that was around your neck the whole time you were searching for it.",
        "हाँ। यह उस हार को याद करना है जो आपके गले में उस पूरे समय था जब आप उसे ढूंढ रहे थे।"
    ),

    // --- 861 to 870: Final Vedantic Contemplations ---
    QuizQuestion(
        861, "End of Text / ग्रंथ समाप्ति",
        "What remains when scripture ends?",
        "जब शास्त्र समाप्त होते हैं तो क्या बचता है?",
        "You remain. The pointer assumes silence, and only the Reality pointed to (You) shines alone.",
        "आप बचते हैं। संकेतक (शास्त्र) मौन हो जाता है, और केवल वह वास्तविकता जिसकी ओर इशारा किया गया था (आप) अकेली चमकती है।"
    ),
    QuizQuestion(
        862, "Belief / विश्वास",
        "When belief drops?",
        "जब विश्वास छूटता है?",
        "Direct Knowing (Vijnana) dawns. You no longer 'believe' in God; you 'know' God as your own existence.",
        "प्रत्यक्ष ज्ञान (विज्ञान) का उदय होता है। आप अब ईश्वर में 'विश्वास' नहीं करते; आप ईश्वर को अपने अस्तित्व के रूप में 'जानते' हैं।"
    ),
    QuizQuestion(
        863, "Knowledge / ज्ञान",
        "When knowledge dissolves?",
        "जब ज्ञान विलीन होता है?",
        "You enter 'Vijnana' (Wisdom). Intellectual concepts are thrown away like the raft once the river is crossed.",
        "आप 'विज्ञान' (बुद्धिमत्ता) में प्रवेश करते हैं। नदी पार करने के बाद बेड़े की तरह बौद्धिक अवधारणाओं को फेंक दिया जाता है।"
    ),
    QuizQuestion(
        864, "Seeker / साधक",
        "When seeker disappears?",
        "जब साधक गायब होता है?",
        "The Finding happens. The seeker was the noise preventing the finding. When the 'me' seeking God dies, God remains.",
        "प्राप्ति होती है। साधक वह शोर था जो प्राप्ति को रोक रहा था। जब ईश्वर को खोजने वाला 'मैं' मर जाता है, तो ईश्वर रह जाता है।"
    ),
    QuizQuestion(
        865, "Awareness / जागरूकता",
        "What remains before thought?",
        "विचार से पहले क्या रहता है?",
        "The screen of Awareness. Try to see where the next thought comes from; you will encounter a gap of silence. That gap is You.",
        "जागरूकता की स्क्रीन। यह देखने की कोशिश करें कि अगला विचार कहाँ से आता है; आप मौन के एक अंतराल का सामना करेंगे। वह अंतराल आप हैं।"
    ),
    QuizQuestion(
        866, "Realization / साक्षात्कार",
        "What remains after realization?",
        "साक्षात्कार के बाद क्या बचता है?",
        "Everything remains (body, world, actions), but the burden is gone. The world becomes a painting, beautiful but unable to hurt you.",
        "सब कुछ रहता है (शरीर, संसार, क्रियाएं), लेकिन बोझ चला जाता है। दुनिया एक पेंटिंग बन जाती है, सुंदर लेकिन आपको चोट पहुँचाने में असमर्थ।"
    ),
    QuizQuestion(
        867, "Witness / साक्षी",
        "Is the witness ever bound?",
        "क्या साक्षी कभी बंधता है?",
        "Never. The mirror reflects the fire but does not burn. The Witness reflects the suffering person but does not suffer.",
        "कभी नहीं। दर्पण आग को प्रतिबिंबित करता है लेकिन जलता नहीं है। साक्षी पीड़ित व्यक्ति को प्रतिबिंबित करता है लेकिन पीड़ित नहीं होता।"
    ),
    QuizQuestion(
        868, "Ignorance / अज्ञान",
        "Is awareness ever ignorant?",
        "क्या जागरूकता कभी अज्ञानी होती है?",
        "No. Awareness is always aware. It is the Mind that is ignorant. You are the Awareness watching the ignorant mind.",
        "नहीं। जागरूकता हमेशा जागरूक रहती है। यह मन है जो अज्ञानी है। आप अज्ञानी मन को देखने वाली जागरूकता हैं।"
    ),
    QuizQuestion(
        869, "Truth / सत्य",
        "Is truth self-evident?",
        "क्या सत्य स्वयं-सिद्ध है?",
        "Yes. You never have to ask 'Am I alive?' or 'Do I exist?'. That self-evidence is the shine of Truth.",
        "हाँ। आपको कभी यह पूछने की ज़रूरत नहीं है कि 'क्या मैं जीवित हूँ?' या 'क्या मेरा अस्तित्व है?'। वह स्वयं-सिद्धि ही सत्य की चमक है।"
    ),
    QuizQuestion(
        870, "Brahman / ब्रह्म",
        "Is Brahman ever hidden?",
        "क्या ब्रह्म कभी छिपा होता है?",
        "No. It is the most obvious thing. It is hidden only by our lack of attention, like the glasses sitting on your nose.",
        "नहीं। यह सबसे स्पष्ट चीज है। यह केवल हमारे ध्यान की कमी से छिपा है, जैसे आपकी नाक पर रखा चश्मा।"
    ),

    // --- 871 to 880: The Last Reflections ---
    QuizQuestion(
        871, "Inquiry / विचार",
        "Is the question itself sacred?",
        "क्या प्रश्न ही पवित्र है?",
        "Yes. The question 'Who am I?' is the return ticket Home. It turns the energy from outward to inward.",
        "हाँ। प्रश्न 'मैं कौन हूँ?' घर वापसी का टिकट है। यह ऊर्जा को बाहर से भीतर की ओर मोड़ता है।"
    ),
    QuizQuestion(
        872, "Devotion / भक्ति",
        "Is inquiry devotion?",
        "क्या विचार ही भक्ति है?",
        "The highest devotion. Ramana Maharshi said, 'To seek the source of the I is the best worship of the Supreme.'",
        "सर्वोच्च भक्ति। रमण महर्षि ने कहा, 'मैं के स्रोत को खोजना ही परमात्मा की सर्वोत्तम पूजा है।'"
    ),
    QuizQuestion(
        873, "Guru / गुरु",
        "Is silence the Guru?",
        "क्या मौन गुरु है?",
        "Silence is the original Guru (Dakshinamurti). Human gurus use words to guide you to that Silence.",
        "मौन मूल गुरु (दक्षिणामूर्ति) है। मानव गुरु आपको उस मौन तक ले जाने के लिए शब्दों का उपयोग करते हैं।"
    ),
    QuizQuestion(
        874, "Scripture / शास्त्र",
        "Is awareness the scripture?",
        "क्या जागरूकता ही शास्त्र है?",
        "Yes. Books are printed on paper; the true Veda is printed on your Awareness. Read the book of your own Self.",
        "हाँ। किताबें कागज पर छपी होती हैं; सच्चा वेद आपकी जागरूकता पर छपा है। अपनी खुद की आत्मा की किताब पढ़ें।"
    ),
    QuizQuestion(
        875, "Life / जीवन",
        "Is life the teaching?",
        "क्या जीवन ही शिक्षा है?",
        "Every moment is a Guru. Every situation is perfectly designed to expose your attachments and free you.",
        "हर पल एक गुरु है। हर स्थिति आपके जुड़ावों को उजागर करने और आपको मुक्त करने के लिए पूरी तरह से डिज़ाइन की गई है।"
    ),
    QuizQuestion(
        876, "Existence / अस्तित्व",
        "Is existence the proof?",
        "क्या अस्तित्व ही प्रमाण है?",
        "Existence is the only proof of God. Since something exists instead of nothing, there is a Ground of Being.",
        "अस्तित्व ही ईश्वर का एकमात्र प्रमाण है। चूँकि कुछ नहीं (nothing) के बजाय कुछ (something) मौजूद है, इसलिए अस्तित्व का एक आधार है।"
    ),
    QuizQuestion(
        877, "Love / प्रेम",
        "Is love the conclusion?",
        "क्या प्रेम निष्कर्ष है?",
        "Love is the beginning, middle, and end. It is the gravity that holds the universe and the joy that liberates the soul.",
        "प्रेम आदि, मध्य और अंत है। यह वह गुरुत्वाकर्षण है जो ब्रह्मांड को थामे हुए है और वह आनंद है जो आत्मा को मुक्त करता है।"
    ),
    QuizQuestion(
        878, "Peace / शांति",
        "Is peace the answer?",
        "क्या शांति उत्तर है?",
        "Peace is not an answer to a question; it is the dissolution of the question. When you are at peace, you have no questions.",
        "शांति किसी प्रश्न का उत्तर नहीं है; यह प्रश्न का विघटन है। जब आप शांत होते हैं, तो आपके पास कोई प्रश्न नहीं होता।"
    ),
    QuizQuestion(
        879, "Presence / उपस्थिति",
        "Is presence enough?",
        "क्या उपस्थिति पर्याप्त है?",
        "Presence is everything. Past and future are thoughts. Only Presence (God) is real. To be Present is to be with God.",
        "उपस्थिति ही सब कुछ है। भूत और भविष्य विचार हैं। केवल उपस्थिति (ईश्वर) वास्तविक है। उपस्थित होना ईश्वर के साथ होना है।"
    ),
    QuizQuestion(
        880, "Seeking / खोज",
        "Is seeking finished now?",
        "क्या खोज अब समाप्त हो गई है?",
        "Seeking ends when you realize there is nothing to find, only something to Be. The seeker becomes the Seer.",
        "खोज तब समाप्त होती है जब आपको एहसास होता है कि खोजने के लिए कुछ नहीं है, केवल 'होने' के लिए है। साधक द्रष्टा बन जाता है।"
    ),

    // --- 881 to 890: Final Closure ---
    QuizQuestion(
        881, "Wholeness / पूर्णता",
        "Is nothing missing?",
        "क्या कुछ भी गायब नहीं है?",
        "Absolutely nothing. 'Purnam adah'. The feeling of lack is a lie told by the ego. You are the fullness of life itself.",
        "बिल्कुल कुछ नहीं। 'पूर्णमदः'। कमी का एहसास अहंकार द्वारा बोला गया झूठ है। आप स्वयं जीवन की पूर्णता हैं।"
    ),
    QuizQuestion(
        882, "Now / अब",
        "Is this moment complete?",
        "क्या यह क्षण पूर्ण है?",
        "This moment contains the entire cosmos. It is not a stepping stone to the future; it is the destination.",
        "इस क्षण में संपूर्ण ब्रह्मांड समाहित है। यह भविष्य की ओर जाने वाला पत्थर नहीं है; यह गंतव्य है।"
    ),
    QuizQuestion(
        883, "Reality / वास्तविकता",
        "Is reality already whole?",
        "क्या वास्तविकता पहले से ही पूर्ण है?",
        "Yes. 'Akhanda' (Undivided). We draw lines on the map, but the earth is one. We draw lines in the mind, but Reality is one.",
        "हाँ। 'अखंड'। हम नक्शे पर रेखाएँ खींचते हैं, लेकिन पृथ्वी एक है। हम मन में रेखाएँ खींचते हैं, लेकिन वास्तविकता एक है।"
    ),
    QuizQuestion(
        884, "Moksha / मोक्ष",
        "Is liberation now?",
        "क्या मुक्ति अभी है?",
        "It is always Now. You cannot be liberated in the future because the future never comes. Liberation is a shift in the Now.",
        "यह हमेशा 'अभी' है। आप भविष्य में मुक्त नहीं हो सकते क्योंकि भविष्य कभी नहीं आता। मुक्ति 'अभी' में एक बदलाव है।"
    ),
    QuizQuestion(
        885, "Truth / सत्य",
        "Is truth immediate?",
        "क्या सत्य तत्काल है?",
        "Yes. 'Aparoksha' (Direct). It is not mediated by senses or mind. It is the immediacy of your own Being.",
        "हाँ। 'अपरोक्ष' (प्रत्यक्ष)। यह इंद्रियों या मन की मध्यस्थता से नहीं मिलता। यह आपके अपने अस्तित्व की तत्कालता है।"
    ),
    QuizQuestion(
        886, "All / सर्व",
        "Is awareness all there is?",
        "क्या जागरूकता ही सब कुछ है?",
        "Yes. Matter, thoughts, and emotions are all made of Awareness, just as waves are made of water. Sarvam Khalvidam Brahma.",
        "हाँ। पदार्थ, विचार और भावनाएं सभी जागरूकता से बनी हैं, ठीक वैसे ही जैसे लहरें पानी से बनी होती हैं। सर्वं खल्विदं ब्रह्म।"
    ),
    QuizQuestion(
        887, "Light / प्रकाश",
        "Is the self self-luminous?",
        "क्या आत्मा स्वयंप्रकाश है?",
        "Yes. 'Swayam-Prakasha'. It lights up the sun; the sun does not light It up. It is the Light of lights (Jyotisham Jyotih).",
        "हाँ। 'स्वयंप्रकाश'। यह सूर्य को रोशन करती है; सूर्य इसे रोशन नहीं करता। यह ज्योतियों की ज्योति (ज्योतिषां ज्योतिः) है।"
    ),
    QuizQuestion(
        888, "Brahman / ब्रह्म",
        "Is Brahman obvious?",
        "क्या ब्रह्म स्पष्ट है?",
        "It is the most obvious. It is the Screen on which you are reading these words. We miss it because we are looking at the movie.",
        "यह सबसे स्पष्ट है। यह वह स्क्रीन है जिस पर आप इन शब्दों को पढ़ रहे हैं। हम इसे याद करते हैं क्योंकि हम फिल्म देख रहे हैं।"
    ),
    QuizQuestion(
        889, "Cycle / चक्र",
        "Is the end the beginning?",
        "क्या अंत ही शुरुआत है?",
        "The end of the ego is the beginning of God. The drop disappears to become the Ocean.",
        "अहंकार का अंत ईश्वर की शुरुआत है। बूंद सागर बनने के लिए गायब हो जाती है।"
    ),
    QuizQuestion(
        890, "Silence / मौन",
        "Is silence speaking?",
        "क्या मौन बोल रहा है?",
        "Silence is the loudest voice of God. It is 'Mauna Vyakhya' (Silent Commentary). Listen to the silence between these words.",
        "मौन ईश्वर की सबसे तेज आवाज है। यह 'मौन व्याख्या' है। इन शब्दों के बीच के मौन को सुनें।"
    ),

    // --- 891 to 900: The Ultimate (Om) ---
    QuizQuestion(
        891, "Mystery / रहस्य",
        "Is the mystery eternal?",
        "क्या रहस्य शाश्वत है?",
        "Yes. You can dissolve into the Mystery, but you can never solve it. It is 'Ashcharyam' (Wonder).",
        "हाँ। आप रहस्य में विलीन हो सकते हैं, लेकिन आप इसे कभी सुलझा नहीं सकते। यह 'आश्चर्यम्' (विस्मय) है।"
    ),
    QuizQuestion(
        892, "Knowing / जानना",
        "Is knowing unnecessary?",
        "क्या जानना अनावश्यक है?",
        "Conceptual knowing is unnecessary. Being is the only true Knowing. To be the Self is to know the Self.",
        "वैचारिक ज्ञान अनावश्यक है। होना (Being) ही एकमात्र सच्चा ज्ञान है। आत्मा होना ही आत्मा को जानना है।"
    ),
    QuizQuestion(
        893, "Being / अस्तित्व",
        "Is being sufficient?",
        "क्या होना पर्याप्त है?",
        "Yes. Just being who you are, without adding any label or story, is the highest meditation.",
        "हाँ। बस आप जो हैं वही होना, बिना किसी लेबल या कहानी को जोड़े, सर्वोच्च ध्यान है।"
    ),
    QuizQuestion(
        894, "That / तत्",
        "Is this It?",
        "क्या यही 'वह' है?",
        "Yes. Tat. This ordinary awareness, right here, right now. There is nothing else to find.",
        "हाँ। तत् (वह)। यह साधारण जागरूकता, ठीक यहीं, अभी। खोजने के लिए और कुछ नहीं है।"
    ),
    QuizQuestion(
        895, "Om / ओम",
        "Is Om the final answer?",
        "क्या ओम अंतिम उत्तर है?",
        "Om is the vibration of the Infinite. When all questions dissolve, the vibration that remains is Om.",
        "ओम अनंत का कंपन है। जब सभी प्रश्न विलीन हो जाते हैं, तो जो कंपन शेष रहता है वह ओम है।"
    ),
    QuizQuestion(
        896, "Self-Inquiry / आत्म-विचार",
        "Who am I?",
        "मैं कौन हूँ?",
        "The question that ends all questions. I am not the body, not the mind. I am the Eternal Witness. Shiva Kevaloham.",
        "वह प्रश्न जो सभी प्रश्नों को समाप्त कर देता है। मैं शरीर नहीं हूँ, मन नहीं हूँ। मैं शाश्वत साक्षी हूँ। शिव केवलोहम।"
    ),
    QuizQuestion(
        897, "Location / स्थान",
        "Where is God?",
        "ईश्वर कहाँ है?",
        "God is the 'Where' in which the world appears. God is the Space of Consciousness holding you right now.",
        "ईश्वर वह 'कहाँ' (स्थान) है जिसमें दुनिया दिखाई देती है। ईश्वर चेतना का वह आकाश है जो अभी आपको थामे हुए है।"
    ),
    QuizQuestion(
        898, "Reality / वास्तविकता",
        "What is Real?",
        "वास्तविक क्या है?",
        "That which never changes. Your body changes, mind changes, world changes. The Witness alone is Real.",
        "वह जो कभी नहीं बदलता। आपका शरीर बदलता है, मन बदलता है, दुनिया बदलती है। केवल साक्षी ही वास्तविक है।"
    ),
    QuizQuestion(
        899, "Purpose / उद्देश्य",
        "Why Love?",
        "प्रेम क्यों?",
        "Because Truth is One. Love is simply the recognition of the Oneness in another. It is the emotion of Truth.",
        "क्योंकि सत्य एक है। प्रेम केवल दूसरे में एकता की पहचान है। यह सत्य की भावना है।"
    ),
    QuizQuestion(
        900, "Peace / शांति",
        "The Final Peace?",
        "अंतिम शांति?",
        "Om Shanti, Shanti, Shanti. Peace to the body, Peace to the mind, Peace to the soul. The river has reached the Ocean.",
        "ओम शांति, शांति, शांति। शरीर को शांति, मन को शांति, आत्मा को शांति। नदी सागर में पहुँच गई है।"
    ),
    // --- 901 to 910: Advanced Karma & Dharma ---
    QuizQuestion(
        901, "Karma / कर्म",
        "Can Karma be transferred?",
        "क्या कर्म हस्तांतरित किया जा सकता है?",
        "Yes. A Guru can voluntarily take on the karma of a disciple to speed up their liberation. It is an act of spiritual sacrifice.",
        "हाँ। एक गुरु अपने शिष्य की मुक्ति में तेजी लाने के लिए स्वेच्छा से उसका कर्म अपने ऊपर ले सकते हैं। यह आध्यात्मिक त्याग का कार्य है।"
    ),
    QuizQuestion(
        902, "Karma / कर्म",
        "Collective Karma?",
        "सामूहिक कर्म?",
        "Yes (Samashti Karma). Nations and families share a collective destiny. If a country goes to war, citizens share the karmic result.",
        "हाँ (समष्टि कर्म)। राष्ट्र और परिवार एक सामूहिक भाग्य साझा करते हैं। यदि कोई देश युद्ध करता है, तो नागरिक कार्मिक परिणाम साझा करते हैं।"
    ),
    QuizQuestion(
        903, "Dharma / धर्म",
        "Conflict of Duties?",
        "कर्तव्यों का संघर्ष?",
        "This is 'Dharma-Sankata'. One must choose the higher duty (e.g., duty to Truth over duty to Family). Consult conscience and scripture.",
        "यह 'धर्म-संकट' है। व्यक्ति को उच्च कर्तव्य चुनना चाहिए (जैसे, परिवार के कर्तव्य से ऊपर सत्य का कर्तव्य)। अंतरात्मा और शास्त्र से परामर्श करें।"
    ),
    QuizQuestion(
        904, "Action / कर्म",
        "Action without doer?",
        "कर्ता के बिना कर्म?",
        "This is the highest Karma Yoga. The body acts, but the mind knows 'I do nothing' (Naiva kinchit karomi iti). The Gunas act on Gunas.",
        "यह सर्वोच्च कर्म योग है। शरीर कार्य करता है, लेकिन मन जानता है 'मैं कुछ नहीं करता' (नैव किंचित करोमि इति)। गुण गुणों पर कार्य करते हैं।"
    ),
    QuizQuestion(
        905, "Service / सेवा",
        "Service vs Meditation?",
        "सेवा बनाम ध्यान?",
        "Service purifies the mind (Chitta Shuddhi); Meditation liberates it. You cannot meditate with an impure mind, so start with Service.",
        "सेवा मन को शुद्ध करती है (चित्त शुद्धि); ध्यान इसे मुक्त करता है। आप अशुद्ध मन से ध्यान नहीं कर सकते, इसलिए सेवा से शुरुआत करें।"
    ),
    QuizQuestion(
        906, "Charity / दान",
        "Best form of charity?",
        "दान का सर्वोत्तम रूप?",
        "Jnana Dana (Gift of Knowledge) is highest because it solves the problem forever. Food satisfies hunger for a day; Wisdom satisfies it forever.",
        "ज्ञान दान सर्वोच्च है क्योंकि यह समस्या को हमेशा के लिए हल कर देता है। भोजन एक दिन के लिए भूख मिटाता है; ज्ञान इसे हमेशा के लिए मिटा देता है।"
    ),
    QuizQuestion(
        907, "Non-Attachment / अनासक्ति",
        "Does detachment mean indifference?",
        "क्या अनासक्ति का अर्थ उदासीनता है?",
        "No. Indifference is 'Tamas' (I don't care). Detachment is 'Sattva' (I care, but I am not broken by the result). It is love without glue.",
        "नहीं। उदासीनता 'तमस' है (मुझे परवाह नहीं है)। अनासक्ति 'सत्व' है (मुझे परवाह है, लेकिन मैं परिणाम से टूटता नहीं हूँ)। यह गोंद के बिना प्रेम है।"
    ),
    QuizQuestion(
        908, "Sin / पाप",
        "What is Sin (Paap)?",
        "पाप क्या है?",
        "Sin is not an offense against God (who cannot be hurt); it is an offense against your own Self. It creates a veil that hides your inner light.",
        "पाप ईश्वर के खिलाफ अपराध नहीं है (उन्हें चोट नहीं पहुंचाई जा सकती); यह आपकी अपनी आत्मा के खिलाफ अपराध है। यह एक पर्दा बनाता है जो आपके आंतरिक प्रकाश को छिपा देता है।"
    ),
    QuizQuestion(
        909, "Redemption / प्रायश्चित",
        "Can sin be washed away?",
        "क्या पाप धुल सकता है?",
        "Yes, through 'Prayaschitta' (Atonement) and sincere repentance. The fire of regret and the water of devotion clean the heart.",
        "हाँ, 'प्रायश्चित' और सच्चे पछतावे के माध्यम से। पछतावे की आग और भक्ति का पानी दिल को साफ करते हैं।"
    ),
    QuizQuestion(
        910, "Fate / प्रारब्ध",
        "Can Prarabdha change?",
        "क्या प्रारब्ध बदल सकता है?",
        "Usually not (the arrow has left the bow). But Grace can give you the 'shoes' to walk over the thorns without pain.",
        "आमतौर पर नहीं (तीर धनुष से निकल चुका है)। लेकिन कृपा आपको बिना दर्द के कांटों पर चलने के लिए 'जूते' दे सकती है।"
    ),

    // --- 911 to 920: The Guru Principle (Guru Tattva) ---
    QuizQuestion(
        911, "Guru / गुरु",
        "Is Guru a person?",
        "क्या गुरु एक व्यक्ति है?",
        "The Guru is a Principle (Tattva) acting through a person. The body is not the Guru; the Light shining through that body is the Guru.",
        "गुरु एक व्यक्ति के माध्यम से कार्य करने वाला एक सिद्धांत (तत्व) है। शरीर गुरु नहीं है; उस शरीर के माध्यम से चमकने वाला प्रकाश गुरु है।"
    ),
    QuizQuestion(
        912, "Guru / गुरु",
        "Inner vs Outer Guru?",
        "आंतरिक बनाम बाहरी गुरु?",
        "The Outer Guru guides you to the Inner Guru. Once you find the Inner Guru (Antaryami), the outer form is no longer needed.",
        "बाहरी गुरु आपको आंतरिक गुरु तक ले जाता है। एक बार जब आप आंतरिक गुरु (अंतर्यामी) को पा लेते हैं, तो बाहरी रूप की आवश्यकता नहीं रहती।"
    ),
    QuizQuestion(
        913, "Grace / कृपा",
        "Guru Kripa logic?",
        "गुरु कृपा का तर्क?",
        "Just as a lens focuses sunlight to burn paper, the Guru focuses the infinite Grace of God onto the disciple to burn karma.",
        "जैसे लेंस सूर्य के प्रकाश को कागज जलाने के लिए केंद्रित करता है, वैसे ही गुरु शिष्य के कर्म को जलाने के लिए ईश्वर की अनंत कृपा को केंद्रित करता है।"
    ),
    QuizQuestion(
        914, "Initiation / दीक्षा",
        "What is Diksha?",
        "दीक्षा क्या है?",
        "It is the transmission of spiritual energy. The Guru plants a live seed (Mantra/Shakti) into the disciple's heart.",
        "यह आध्यात्मिक ऊर्जा का संचरण है। गुरु शिष्य के हृदय में एक जीवित बीज (मंत्र/शक्ति) रोपित करता है।"
    ),
    QuizQuestion(
        915, "Obedience / आज्ञापालन",
        "Why obey the Guru?",
        "गुरु की आज्ञा क्यों मानें?",
        "To crush the ego. The ego thrives on 'I like/I dislike'. Surrendering to the Guru's command breaks the ego's spine.",
        "अहंकार को कुचलने के लिए। अहंकार 'मैं पसंद करता हूँ/मैं नापसंद करता हूँ' पर पनपता है। गुरु के आदेश के प्रति समर्पण अहंकार की रीढ़ तोड़ देता है।"
    ),
    QuizQuestion(
        916, "False Guru / पाखंडी गुरु",
        "How to identify false Guru?",
        "पाखंडी गुरु की पहचान कैसे करें?",
        "Check three things: Shastra (Does he follow scripture?), Anubhava (Does he have peace?), and Desire (Does he want your money/body?).",
        "तीन चीजों की जाँच करें: शास्त्र (क्या वह शास्त्र का पालन करता है?), अनुभव (क्या उसके पास शांति है?), और इच्छा (क्या वह आपका पैसा/शरीर चाहता है?)।"
    ),
    QuizQuestion(
        917, "Relationship / संबंध",
        "Relationship with Guru?",
        "गुरु के साथ संबंध?",
        "It is sacred and transcendental. It is not a friendship or a transaction. It is the bond between a sleepwalker and the Awakener.",
        "यह पवित्र और पारलौकिक है। यह कोई दोस्ती या लेन-देन नहीं है। यह नींद में चलने वाले और जगाने वाले के बीच का बंधन है।"
    ),
    QuizQuestion(
        918, "Death / मृत्यु",
        "After Guru's death?",
        "गुरु की मृत्यु के बाद?",
        "The Guru never dies. The physical form drops, but the Guru Tattva remains active and continues to guide the disciple subtly.",
        "गुरु कभी नहीं मरते। भौतिक रूप गिर जाता है, लेकिन गुरु तत्व सक्रिय रहता है और सूक्ष्म रूप से शिष्य का मार्गदर्शन करना जारी रखता है।"
    ),
    QuizQuestion(
        919, "Self-Reliance / आत्मनिर्भरता",
        "Does Guru create dependency?",
        "क्या गुरु निर्भरता पैदा करता है?",
        "A true Guru creates independence. He pushes you to stand on your own feet. He is a bridge, not a crutch.",
        "सच्चा गुरु स्वतंत्रता पैदा करता है। वह आपको अपने पैरों पर खड़ा होने के लिए प्रेरित करता है। वह एक पुल है, बैसाखी नहीं।"
    ),
    QuizQuestion(
        920, "Silence / मौन",
        "Dakshinamurti?",
        "दक्षिणामूर्ति?",
        "The First Guru (Shiva) who taught in silence. It signifies that the highest Truth is beyond words.",
        "प्रथम गुरु (शिव) जिन्होंने मौन में शिक्षा दी। यह दर्शाता है कि सर्वोच्च सत्य शब्दों से परे है।"
    ),

    // --- 921 to 930: Mantra & Sound Science ---
    QuizQuestion(
        921, "Mantra / मंत्र",
        "How Mantras work?",
        "मंत्र कैसे काम करते हैं?",
        "Sound creates form. Mantras create specific thought-forms (Yantras) in the mind that protect it from negativity and align it with God.",
        "ध्वनि रूप बनाती है। मंत्र मन में विशिष्ट विचार-रूप (यंत्र) बनाते हैं जो इसे नकारात्मकता से बचाते हैं और इसे ईश्वर के साथ संरेखित करते हैं।"
    ),
    QuizQuestion(
        922, "Beeja / बीज",
        "What is a Beeja Mantra?",
        "बीज मंत्र क्या है?",
        "A 'Seed' sound (like Lam, Vam, Hreem). It has no dictionary meaning but carries a massive packet of potential energy.",
        "एक 'बीज' ध्वनि (जैसे लं, वं, ह्रीं)। इसका कोई शब्दकोश अर्थ नहीं है लेकिन यह संभावित ऊर्जा का एक विशाल पैकेट वहन करता है।"
    ),
    QuizQuestion(
        923, "Om / ओम",
        "Why chant Om?",
        "ओम का जाप क्यों?",
        "Om is the vibration of the Source. Chanting it tunes your individual frequency to the Universal frequency, bringing peace.",
        "ओम स्रोत का कंपन है। इसका जाप आपकी व्यक्तिगत आवृत्ति को सार्वभौमिक आवृत्ति के साथ ट्यून करता है, जिससे शांति मिलती है।"
    ),
    QuizQuestion(
        924, "Japa / जप",
        "Silent vs Loud Japa?",
        "मौन बनाम जोर से जप?",
        "Loud (Vaikhari) purifies the environment. Whisper (Upamshu) concentrates the mind. Silent (Manasika) is the most powerful for realization.",
        "जोर से (वैखरी) वातावरण को शुद्ध करता है। फुसफुसाना (उपांशू) मन को एकाग्र करता है। मौन (मानसिक) साक्षात्कार के लिए सबसे शक्तिशाली है।"
    ),
    QuizQuestion(
        925, "Sound / ध्वनि",
        "Anahata Nada?",
        "अनाहत नाद?",
        "The 'Unstruck Sound'. It is the cosmic vibration heard internally in deep meditation, not created by two objects striking.",
        " 'बिना चोट का ध्वनि'। यह गहरे ध्यान में आंतरिक रूप से सुना जाने वाला लौकिक कंपन है, जो दो वस्तुओं के टकराने से उत्पन्न नहीं होता है।"
    ),
    QuizQuestion(
        926, "Effect / प्रभाव",
        "Mantra changing destiny?",
        "मंत्र भाग्य बदल सकता है?",
        "Yes. Intense Mantra Shakti creates a protective shield (Kavacha) that can deflect or soften the arrows of bad karma.",
        "हाँ। तीव्र मंत्र शक्ति एक सुरक्षात्मक कवच (कवच) बनाती है जो बुरे कर्मों के तीरों को मोड़ सकती है या नरम कर सकती है।"
    ),
    QuizQuestion(
        927, "Initiation / दीक्षा",
        "Mantra without initiation?",
        "दीक्षा के बिना मंत्र?",
        "General mantras (Om Namah Shivaya, Hare Krishna) can be chanted by anyone. Specific Beeja mantras usually require a Guru's authorization.",
        "सामान्य मंत्र (ओम नमः शिवाय, हरे कृष्ण) का जाप कोई भी कर सकता है। विशिष्ट बीज मंत्रों के लिए आमतौर पर गुरु के प्राधिकरण की आवश्यकता होती है।"
    ),
    QuizQuestion(
        928, "Mind / मन",
        "Mantra vs Thought?",
        "मंत्र बनाम विचार?",
        "A thought creates bondage (Karma). A Mantra is a thought that destroys other thoughts and finally dissolves itself.",
        "एक विचार बंधन (कर्म) पैदा करता है। मंत्र एक ऐसा विचार है जो अन्य विचारों को नष्ट कर देता है और अंततः स्वयं को विलीन कर लेता है।"
    ),
    QuizQuestion(
        929, "Gayatri / गायत्री",
        "Power of Gayatri?",
        "गायत्री की शक्ति?",
        "It prays for the light of the intellect. It aligns the individual intelligence with the Solar Intelligence (Savitur), removing ignorance.",
        "यह बुद्धि के प्रकाश के लिए प्रार्थना है। यह व्यक्तिगत बुद्धि को सौर बुद्धि (सवितुर) के साथ संरेखित करता है, अज्ञान को दूर करता है।"
    ),
    QuizQuestion(
        930, "Silence / मौन",
        "Mantra ending in silence?",
        "मंत्र मौन में समाप्त होता है?",
        "Yes. The goal of the chant is the silence *after* the chant. That silence is pregnant with the presence of God.",
        "हाँ। जप का लक्ष्य जप के *बाद* का मौन है। वह मौन ईश्वर की उपस्थिति से भरा होता है।"
    ),

    // --- 931 to 940: Subtle Body & Chakras ---
    QuizQuestion(
        931, "Subtle Body / सूक्ष्म शरीर",
        "What is Sukshma Sharira?",
        "सूक्ष्म शरीर क्या है?",
        "The Astral Body. It consists of energy (Prana), mind (Manas), and intellect (Buddhi). It survives death and transmigrates.",
        "तारकीय शरीर। इसमें ऊर्जा (प्राण), मन (मानस) और बुद्धि (बुद्धि) शामिल हैं। यह मृत्यु के बाद भी जीवित रहता है और देशांतरगमन करता है।"
    ),
    QuizQuestion(
        932, "Chakras / चक्र",
        "What are Chakras?",
        "चक्र क्या हैं?",
        "They are energy vortices in the subtle body where physical and consciousness functions intersect. There are 7 main ones.",
        "वे सूक्ष्म शरीर में ऊर्जा के भंवर हैं जहाँ भौतिक और चेतना कार्य प्रतिच्छेद करते हैं। मुख्य रूप से 7 हैं।"
    ),
    QuizQuestion(
        933, "Kundalini / कुंडली",
        "What is Kundalini?",
        "कुंडलिनी क्या है?",
        "The dormant spiritual energy coiled at the base of the spine. When awakened, it rushes up to the brain, triggering enlightenment.",
        "रीढ़ के आधार पर कुंडलित सुप्त आध्यात्मिक ऊर्जा। जब यह जागृत होती है, तो यह मस्तिष्क की ओर दौड़ती है, जिससे आत्मज्ञान शुरू होता है।"
    ),
    QuizQuestion(
        934, "Safety / सुरक्षा",
        "Is Kundalini dangerous?",
        "क्या कुंडलिनी खतरनाक है?",
        "If forced prematurely without purity, yes. It can cause nervous breakdowns. It is safe when awakened through devotion and service.",
        "यदि पवित्रता के बिना समय से पहले जोर दिया जाए, तो हाँ। यह नर्वस ब्रेकडाउन का कारण बन सकती है। भक्ति और सेवा के माध्यम से जागृत होने पर यह सुरक्षित है।"
    ),
    QuizQuestion(
        935, "Third Eye / तीसरा नेत्र",
        "What is the Third Eye?",
        "तीसरा नेत्र क्या है?",
        "The Ajna Chakra (between eyebrows). It is the seat of intuition and direct perception beyond the physical senses.",
        "आज्ञा चक्र (भौंहों के बीच)। यह अंतर्ज्ञान और भौतिक इंद्रियों से परे प्रत्यक्ष धारणा का स्थान है।"
    ),
    QuizQuestion(
        936, "Aura / आभा",
        "What is Aura?",
        "आभा क्या है?",
        "The bio-magnetic field radiating from the subtle body. Its color reflects your health, emotions, and spiritual state.",
        "सूक्ष्म शरीर से निकलने वाला जैव-चुंबकीय क्षेत्र। इसका रंग आपके स्वास्थ्य, भावनाओं और आध्यात्मिक स्थिति को दर्शाता है।"
    ),
    QuizQuestion(
        937, "Nadis / नाड़ी",
        "What are Nadis?",
        "नाड़ियाँ क्या हैं?",
        "Channels of Prana (Energy). There are 72,000 nadis. Ida (Cool/Left), Pingala (Hot/Right), and Sushumna (Central) are the main ones.",
        "प्राण (ऊर्जा) के चैनल। 72,000 नाड़ियाँ हैं। इड़ा (ठंडी/बायीं), पिंगला (गर्म/दाहिनी) और सुषुम्ना (केंद्रीय) मुख्य हैं।"
    ),
    QuizQuestion(
        938, "Health / स्वास्थ्य",
        "Prana and Health?",
        "प्राण और स्वास्थ्य?",
        "Blockages in Prana cause disease in the physical body. Pranayama (Breath control) clears these blockages and restores health.",
        "प्राण में रुकावटें भौतिक शरीर में बीमारी का कारण बनती हैं। प्राणायाम (श्वास नियंत्रण) इन रुकावटों को साफ करता है और स्वास्थ्य को बहाल करता है।"
    ),
    QuizQuestion(
        939, "Sahasrara / सहस्रार",
        "What is Sahasrara?",
        "सहस्रार क्या है?",
        "The Crown Chakra (Thousand-petaled Lotus). It is the gateway to the Absolute. Here, the individual consciousness merges with the Cosmic.",
        "क्राउन चक्र (हजार पंखुड़ियों वाला कमल)। यह परम सत्य का द्वार है। यहाँ, व्यक्तिगत चेतना लौकिक चेतना के साथ विलीन हो जाती है।"
    ),
    QuizQuestion(
        940, "Ojas / ओजस",
        "What is Ojas?",
        "ओजस क्या है?",
        "Refined spiritual energy. It is produced when sexual energy (Retas) is sublimated through celibacy and meditation. It fuels the brain.",
        "परिष्कृत आध्यात्मिक ऊर्जा। यह तब उत्पन्न होती है जब यौन ऊर्जा (रेतस) को ब्रह्मचर्य और ध्यान के माध्यम से उदात्त किया जाता है। यह मस्तिष्क को ईंधन देती है।"
    ),

    // --- 941 to 950: The Final State (Videha Mukti) ---
    QuizQuestion(
        941, "Liberation / मुक्ति",
        "Jivanmukti vs Videha Mukti?",
        "जीवनमुक्ति बनाम विदेह मुक्ति?",
        "Jivanmukti is liberation while in the body (ego dead, body alive). Videha Mukti is liberation after the body drops (no return).",
        "जीवनमुक्ति शरीर में रहते हुए मुक्ति है (अहंकार मृत, शरीर जीवित)। विदेह मुक्ति शरीर छूटने के बाद की मुक्ति है (वापसी नहीं)।"
    ),
    QuizQuestion(
        942, "Death / मृत्यु",
        "Death of a Yogi?",
        "योगी की मृत्यु?",
        "A Yogi drops the body voluntarily (Ichha Mrityu). They exit through the crown of the head (Brahmarandhra) into the Light.",
        "एक योगी स्वेच्छा से शरीर त्यागता है (इच्छा मृत्यु)। वे सिर के शिखर (ब्रह्मरंध्र) से निकलकर प्रकाश में प्रवेश करते हैं।"
    ),
    QuizQuestion(
        943, "Destination / गंतव्य",
        "Where do they go?",
        "वे कहाँ जाते हैं?",
        "Nowhere. If a pot breaks, where does the space inside go? It merges with the space outside. The Atman merges with Brahman.",
        "कहीं नहीं। यदि घड़ा टूट जाता है, तो अंदर का आकाश कहाँ जाता है? यह बाहर के आकाश में मिल जाता है। आत्मा ब्रह्म में विलीन हो जाती है।"
    ),
    QuizQuestion(
        944, "Rebirth / पुनर्जन्म",
        "Does a Mukta return?",
        "क्या मुक्त वापस आता है?",
        "Not under compulsion. Some may return as Avadhutas or Teachers out of compassion, but they are never bound by the body.",
        "मजबूरी में नहीं। कुछ करुणावश अवधूत या शिक्षक के रूप में वापस आ सकते हैं, लेकिन वे कभी शरीर से बंधे नहीं होते।"
    ),
    QuizQuestion(
        945, "Void / शून्य",
        "Is the end a Void?",
        "क्या अंत शून्य है?",
        "It is a Void to the ego (nothing to grasp), but a Plenum (Purna) to the Spirit. It is full of Bliss, not emptiness.",
        "अहंकार के लिए यह शून्य है (पकड़ने के लिए कुछ नहीं), लेकिन आत्मा के लिए यह पूर्ण (पूर्ण) है। यह आनंद से भरा है, खालीपन से नहीं।"
    ),
    QuizQuestion(
        946, "Sleep / निद्रा",
        "Samadhi vs Deep Sleep?",
        "समाधि बनाम गहरी नींद?",
        "In deep sleep, you are unconscious of the Truth. In Samadhi, you are fully awake to the Truth. Both are peaceful, but one brings wisdom.",
        "गहरी नींद में, आप सत्य से बेखबर होते हैं। समाधि में, आप सत्य के प्रति पूरी तरह जागृत होते हैं। दोनों शांतिपूर्ण हैं, लेकिन एक ज्ञान लाता है।"
    ),
    QuizQuestion(
        947, "Turiyatita / तुर्यातीत",
        "What is Turiyatita?",
        "तुर्यातीत क्या है?",
        "The state beyond the Fourth. It is the natural state (Sahaja) where the Sage is liberated regardless of whether the body is meditating or acting.",
        "चौथी अवस्था से परे। यह प्राकृतिक अवस्था (सहज) है जहाँ ज्ञानी मुक्त होता है चाहे शरीर ध्यान कर रहा हो या कार्य कर रहा हो।"
    ),
    QuizQuestion(
        948, "Knowledge / ज्ञान",
        "Omniscience?",
        "सर्वज्ञता?",
        "Does a liberated being know everything? They know the Essence of everything. By knowing Clay, they know all pots. Details are irrelevant.",
        "क्या एक मुक्त प्राणी सब कुछ जानता है? वे हर चीज का सार जानते हैं। मिट्टी को जानकर, वे सभी बर्तनों को जानते हैं। विवरण अप्रासंगिक हैं।"
    ),
    QuizQuestion(
        949, "God / ईश्वर",
        "Relationship with God?",
        "ईश्वर के साथ संबंध?",
        "The drop has become the Ocean. The devotee and the Lord have merged. There is no longer a 'relationship', only Oneness.",
        "बूंद सागर बन गई है। भक्त और भगवान मिल गए हैं। अब कोई 'संबंध' नहीं है, केवल एकत्व है।"
    ),
    QuizQuestion(
        950, "Finality / अंतिमता",
        "Is there anything beyond?",
        "क्या इसके आगे कुछ है?",
        "No. 'Anad-anantam'. It is the End of knowledge, the End of seeking, and the Beginning of Eternal Life. Om Tat Sat.",
        "नहीं। 'अनाद-अनंतम'। यह ज्ञान का अंत है, खोज का अंत है, और अनंत जीवन की शुरुआत है। ओम तत् सत्।"
    ),
    // --- 951 to 960: The Absolute (Para-Brahman) ---
    QuizQuestion(
        951, "The Absolute / परब्रह्म",
        "What is Para-Brahman?",
        "परब्रह्म क्या है?",
        "It is the Supreme Reality beyond all names, forms, and attributes. It is the silence before the first vibration (Om) emerges.",
        "यह सभी नामों, रूपों और गुणों से परे सर्वोच्च वास्तविकता है। यह पहले कंपन (ओम) के उभरने से पहले का मौन है।"
    ),
    QuizQuestion(
        952, "Attributes / गुण",
        "Does the Absolute have qualities?",
        "क्या परब्रह्म में गुण हैं?",
        "No. It is 'Nirguna' (Attribute-less). Qualities like 'compassionate' or 'creator' belong to Ishvara (God with Form), not the Absolute.",
        "नहीं। यह 'निर्गुण' (गुण रहित) है। 'दयालु' या 'रचयिता' जैसे गुण ईश्वर (सगुण) के हैं, परब्रह्म के नहीं।"
    ),
    QuizQuestion(
        953, "Void / शून्य",
        "Is Nirguna a void?",
        "क्या निर्गुण शून्य है?",
        "It is a 'Pregnant Void'. It seems empty because it has no 'things', but it is full of potential. It is the fullness of Light.",
        "यह एक 'गर्भित शून्य' है। यह खाली लगता है क्योंकि इसमें कोई 'वस्तु' नहीं है, लेकिन यह संभावनाओं से भरा है। यह प्रकाश की पूर्णता है।"
    ),
    QuizQuestion(
        954, "Knowing / जानना",
        "Can we know Para-Brahman?",
        "क्या हम परब्रह्म को जान सकते हैं?",
        "You cannot 'know' It as an object (like a table). You can only BE It. The drop cannot know the Ocean; it becomes the Ocean.",
        "आप इसे एक वस्तु (जैसे मेज) के रूप में नहीं 'जान' सकते। आप केवल 'वह' हो सकते हैं। बूंद सागर को नहीं जान सकती; वह सागर बन जाती है।"
    ),
    QuizQuestion(
        955, "Location / स्थान",
        "Where is the Absolute?",
        "परब्रह्म कहाँ है?",
        "It is the 'Substratum' (Adhisthana). Just as gold is in every part of the necklace, the Absolute is the substance of everything you see.",
        "यह 'अधिष्ठान' (आधार) है। जैसे सोने के हार के हर हिस्से में सोना होता है, वैसे ही परब्रह्म हर उस चीज़ का सार है जिसे आप देखते हैं।"
    ),
    QuizQuestion(
        956, "Change / परिवर्तन",
        "Does the Absolute change?",
        "क्या परब्रह्म बदलता है?",
        "Never. It is 'Kutastha' (Immovable like an anvil). Worlds come and go like clouds, but the Sky of Brahman remains unchanged.",
        "कभी नहीं। यह 'कूटस्थ' (निहाई की तरह अचल) है। लोक बादलों की तरह आते और जाते हैं, लेकिन ब्रह्म का आकाश अपरिवर्तित रहता है।"
    ),
    QuizQuestion(
        957, "Duality / द्वैत",
        "Brahman vs Ishvara?",
        "ब्रह्म बनाम ईश्वर?",
        "Brahman is the electricity (Energy). Ishvara is the Cosmic Mind that directs that electricity to create the universe. They are one.",
        "ब्रह्म बिजली (ऊर्जा) है। ईश्वर वह लौकिक मन है जो उस बिजली को ब्रह्मांड बनाने के लिए निर्देशित करता है। वे एक हैं।"
    ),
    QuizQuestion(
        958, "Origin / मूल",
        "What created Brahman?",
        "ब्रह्म को किसने बनाया?",
        "Nothing. It is 'Swayambhu' (Self-Existent). A cause is needed only for a created thing. The Eternal has no cause.",
        "कुछ नहीं। यह 'स्वयंभू' (स्वयं-अस्तित्व) है। कारण की आवश्यकता केवल रची गई वस्तु के लिए होती है। शाश्वत का कोई कारण नहीं होता।"
    ),
    QuizQuestion(
        959, "Experience / अनुभव",
        "Is Brahman an experience?",
        "क्या ब्रह्म एक अनुभव है?",
        "No. It is the Experiencer. Experiences begin and end. Brahman is the Witness of the beginning and end of all experiences.",
        "नहीं। यह अनुभवकर्ता है। अनुभव शुरू और खत्म होते हैं। ब्रह्म सभी अनुभवों की शुरुआत और अंत का साक्षी है।"
    ),
    QuizQuestion(
        960, "You / तुम",
        "Relation to Me?",
        "मुझसे संबंध?",
        "It is not related to you; It IS You. 'Aham Brahmasmi'. The 'I' that is aware of reading this is a ray of that Absolute Sun.",
        "इसका आपसे संबंध नहीं है; यह 'आप' ही हैं। 'अहं ब्रह्मास्मि'। वह 'मैं' जो इसे पढ़ने के प्रति जागरूक है, उस परब्रह्म सूर्य की एक किरण है।"
    ),

    // --- 961 to 970: The Experience of Unity (Sarvatma Bhava) ---
    QuizQuestion(
        961, "Vision / दृष्टि",
        "How does a Gnani see?",
        "ज्ञानी कैसे देखता है?",
        "He sees names and forms (Nama-Rupa) just as you do, but he knows they are essentially Brahman, like seeing waves but knowing it is water.",
        "वह नाम और रूपों को वैसे ही देखता है जैसे आप देखते हैं, लेकिन वह जानता है कि वे अनिवार्य रूप से ब्रह्म हैं, जैसे लहरों को देखना लेकिन यह जानना कि यह पानी है।"
    ),
    QuizQuestion(
        962, "Action / कर्म",
        "Does a Gnani act?",
        "क्या ज्ञानी कर्म करता है?",
        "Yes, but without the sense of agency. Actions happen through him spontaneously, like music flowing through a hollow flute.",
        "हाँ, लेकिन कर्तापन के भाव के बिना। उसके माध्यम से क्रियाएं सहज रूप से होती हैं, जैसे खोखली बांसुरी से संगीत बहता है।"
    ),
    QuizQuestion(
        963, "Love / प्रेम",
        "Does a Gnani love?",
        "क्या ज्ञानी प्रेम करता है?",
        "His very nature is Love. But it is not attachment to one person; it is a universal love that flows to all beings equally.",
        "उसका स्वभाव ही प्रेम है। लेकिन यह किसी एक व्यक्ति के प्रति मोह नहीं है; यह एक सार्वभौमिक प्रेम है जो सभी प्राणियों के लिए समान रूप से बहता है।"
    ),
    QuizQuestion(
        964, "Suffering / दुख",
        "Can a Gnani feel pain?",
        "क्या ज्ञानी दर्द महसूस कर सकता है?",
        "The body feels pain, and the nervous system reports it. But the Gnani does not say 'I am in pain'. He says 'There is pain'.",
        "शरीर दर्द महसूस करता है, और तंत्रिका तंत्र इसकी रिपोर्ट करता है। लेकिन ज्ञानी यह नहीं कहता 'मैं दर्द में हूँ'। वह कहता है 'दर्द है'।"
    ),
    QuizQuestion(
        965, "Sleep / निद्रा",
        "Does a Gnani sleep?",
        "क्या ज्ञानी सोता है?",
        "His body sleeps, but his Awareness remains alert (Yoga Nidra). He is the witness of the sleeping body.",
        "उसका शरीर सोता है, लेकिन उसकी जागरूकता सतर्क रहती है (योग निद्रा)। वह सोते हुए शरीर का साक्षी है।"
    ),
    QuizQuestion(
        966, "Equality / समता",
        "Equal vision?",
        "सम दृष्टि?",
        "Yes. 'Sama-darshinah'. He sees the same Consciousness in a learned brahmin, a cow, an elephant, a dog, and an outcast.",
        "हाँ। 'सम-दर्शिनः'। वह एक विद्वान ब्राह्मण, गाय, हाथी, कुत्ते और चांडाल में एक ही चेतना को देखता है।"
    ),
    QuizQuestion(
        967, "Conflict / संघर्ष",
        "Does he fight evil?",
        "क्या वह बुराई से लड़ता है?",
        "If Dharma requires it, yes. Rama fought Ravana. But he fights without hatred, like a surgeon fighting a cancer cell.",
        "यदि धर्म की आवश्यकता हो, तो हाँ। राम ने रावण से युद्ध किया। लेकिन वह बिना घृणा के लड़ता है, जैसे सर्जन कैंसर की कोशिका से लड़ता है।"
    ),
    QuizQuestion(
        968, "Miracles / चमत्कार",
        "Do Gnanis perform miracles?",
        "क्या ज्ञानी चमत्कार करते हैं?",
        "Some do (Siddhis), but most hide their power. The greatest miracle is their ability to grant peace to a restless mind.",
        "कुछ करते हैं (सिद्धियाँ), लेकिन अधिकांश अपनी शक्ति छिपाते हैं। सबसे बड़ा चमत्कार एक बेचैन मन को शांति प्रदान करने की उनकी क्षमता है।"
    ),
    QuizQuestion(
        969, "Death / मृत्यु",
        "How does a Gnani die?",
        "ज्ञानी की मृत्यु कैसे होती है?",
        "Like a pot breaking into the space. The space inside (Atman) merely merges with the space outside (Brahman). No travel, no exit.",
        "जैसे घड़ा टूटकर आकाश में मिल जाता है। अंदर का आकाश (आत्मा) केवल बाहर के आकाश (ब्रह्म) में मिल जाता है। न यात्रा, न निकास।"
    ),
    QuizQuestion(
        970, "Status / स्थिति",
        "Is he God?",
        "क्या वह ईश्वर है?",
        "He has realized he is one with God. The wave has realized it is the Ocean. Worshiping the Knower of Brahman is worshiping Brahman.",
        "उसने महसूस कर लिया है कि वह ईश्वर के साथ एक है। लहर को एहसास हो गया है कि वह सागर है। ब्रह्मज्ञानी की पूजा करना ब्रह्म की पूजा करना है।"
    ),

    // --- 971 to 980: The End of the Path ---
    QuizQuestion(
        971, "Path / मार्ग",
        "Does the path end?",
        "क्या रास्ता खत्म होता है?",
        "Yes. The path is only to remove the ignorance. Once you are home, you stop walking. The raft is left behind.",
        "हाँ। रास्ता केवल अज्ञान को दूर करने के लिए है। एक बार जब आप घर पहुँच जाते हैं, तो आप चलना बंद कर देते हैं। बेड़ा पीछे छूट जाता है।"
    ),
    QuizQuestion(
        972, "Desire / इच्छा",
        "Last desire?",
        "अंतिम इच्छा?",
        "The desire for Moksha (Mumukshutva) is the last desire. It is the fire that burns all other desires and finally burns itself out.",
        "मोक्ष की इच्छा (मुमुक्षुत्व) अंतिम इच्छा है। यह वह आग है जो अन्य सभी इच्छाओं को जला देती है और अंत में खुद भी जल जाती है।"
    ),
    QuizQuestion(
        973, "Ego / अहंकार",
        "Does the ego return?",
        "क्या अहंकार वापस आता है?",
        "Like a burnt rope. It retains the shape of a rope but cannot bind anyone. The 'Burnt Ego' allows the Gnani to function in the world.",
        "जली हुई रस्सी की तरह। यह रस्सी का आकार बनाए रखता है लेकिन किसी को बांध नहीं सकता। 'जला हुआ अहंकार' ज्ञानी को दुनिया में कार्य करने की अनुमति देता है।"
    ),
    QuizQuestion(
        974, "Practice / अभ्यास",
        "Do they still meditate?",
        "क्या वे अभी भी ध्यान करते हैं?",
        "They don't 'do' meditation; they live in meditation (Sahaja Samadhi). Sitting with eyes closed is just for the body's rest.",
        "वे ध्यान 'करते' नहीं हैं; वे ध्यान में 'जीते' हैं (सहज समाधि)। आँखें बंद करके बैठना केवल शरीर के आराम के लिए है।"
    ),
    QuizQuestion(
        975, "Fear / भय",
        "Fear of losing it?",
        "इसे खोने का डर?",
        "No. You can lose something you 'gained', but you cannot lose what you 'are'. Self-realization is irreversible.",
        "नहीं। आप कुछ ऐसा खो सकते हैं जिसे आपने 'हासिल' किया है, लेकिन आप उसे नहीं खो सकते जो आप 'हैं'। आत्म-साक्षात्कार अपरिवर्तनीय है।"
    ),
    QuizQuestion(
        976, "Loneliness / अकेलापन",
        "Is it lonely at the top?",
        "क्या शिखर पर अकेलापन है?",
        "No. Loneliness is the hunger for the 'other'. In Oneness, there is no 'other'. It is the fullness of Solitude (Kaivalya).",
        "नहीं। अकेलापन 'दूसरे' के लिए भूख है। एकता में, कोई 'दूसरा' नहीं है। यह एकांत (कैवल्य) की पूर्णता है।"
    ),
    QuizQuestion(
        977, "Service / सेवा",
        "Why do they serve?",
        "वे सेवा क्यों करते हैं?",
        "Why does your hand scratch your leg? Because it is *your* leg. They serve the world because they feel the world is their own body.",
        "आपका हाथ आपके पैर को क्यों खुजलाता है? क्योंकि यह *आपका* पैर है। वे दुनिया की सेवा करते हैं क्योंकि वे महसूस करते हैं कि दुनिया उनका अपना शरीर है।"
    ),
    QuizQuestion(
        978, "Silence / मौन",
        "Is silence emptiness?",
        "क्या मौन खालीपन है?",
        "No. It is 'Purna' (Fullness). It is a silence that roars with the presence of God. It is bursting with life.",
        "नहीं। यह 'पूर्ण' है। यह एक ऐसा मौन है जो ईश्वर की उपस्थिति से गूंजता है। यह जीवन से लबालब है।"
    ),
    QuizQuestion(
        979, "World / संसार",
        "Does the world disappear?",
        "क्या दुनिया गायब हो जाती है?",
        "The perception of 'names and forms' remains, but the perception of their 'separateness' disappears. The mirage is seen, but known to be waterless.",
        " 'नाम और रूप' की धारणा बनी रहती है, लेकिन उनके 'अलग होने' की धारणा गायब हो जाती है। मृगतृष्णा दिखाई देती है, लेकिन यह ज्ञात होता है कि उसमें पानी नहीं है।"
    ),
    QuizQuestion(
        980, "Finality / अंतिमता",
        "Is this the end?",
        "क्या यह अंत है?",
        "It is the end of the dream and the beginning of Reality. It is the Alpha and the Omega.",
        "यह स्वप्न का अंत और वास्तविकता की शुरुआत है। यह आदि और अंत है।"
    ),

    // --- 981 to 990: Universal Synthesis ---
    QuizQuestion(
        981, "Religion / धर्म",
        "Is Sanatana Dharma inclusive?",
        "क्या सनातन धर्म समावेशी है?",
        "Yes. It accepts all paths as rivers leading to the same Ocean. 'Aano bhadrah kratavo yantu vishwatah' (Let noble thoughts come from everywhere).",
        "हाँ। यह सभी मार्गों को एक ही सागर की ओर जाने वाली नदियों के रूप में स्वीकार करता है। 'आ नो भद्राः क्रतवो यन्तु विश्वतः' (महान विचार सभी दिशाओं से हमारे पास आएं)।"
    ),
    QuizQuestion(
        982, "Future / भविष्य",
        "Future of Dharma?",
        "धर्म का भविष्य?",
        "Dharma is eternal. Forms may change (rituals/customs), but the core truth of Oneness will always guide humanity.",
        "धर्म शाश्वत है। रूप बदल सकते हैं (अनुष्ठान/रिवाज), लेकिन एकता का मूल सत्य हमेशा मानवता का मार्गदर्शन करेगा।"
    ),
    QuizQuestion(
        983, "Synthesis / संश्लेषण",
        "Science and Dharma?",
        "विज्ञान और धर्म?",
        "They will merge. Science is discovering the Unity of Energy; Dharma teaches the Unity of Consciousness. They are approaching the same point.",
        "वे मिल जाएंगे। विज्ञान ऊर्जा की एकता की खोज कर रहा है; धर्म चेतना की एकता सिखाता है। वे एक ही बिंदु की ओर बढ़ रहे हैं।"
    ),
    QuizQuestion(
        984, "Humanity / मानवता",
        "One Religion for all?",
        "सभी के लिए एक धर्म?",
        "No. Variety is the law of nature. There will always be different religions, just as there are different languages. The goal is harmony, not uniformity.",
        "नहीं। विविधता प्रकृति का नियम है। हमेशा अलग-अलग धर्म होंगे, ठीक वैसे ही जैसे अलग-अलग भाषाएँ हैं। लक्ष्य सामंजस्य है, एकरूपता नहीं।"
    ),
    QuizQuestion(
        985, "Conversion / धर्मांतरण",
        "Does Hinduism convert?",
        "क्या हिंदू धर्म धर्मांतरण करता है?",
        "It converts you from a lower understanding to a higher understanding of your own Self. It does not demand a change of label.",
        "यह आपको आपके अपने स्व की निम्न समझ से उच्च समझ में परिवर्तित करता है। यह लेबल बदलने की मांग नहीं करता है।"
    ),
    QuizQuestion(
        986, "Essence / सार",
        "Essence of all spirituality?",
        "सभी आध्यात्मिकता का सार?",
        "To be free from selfishness. To see the Divine in all. To act with love. This is the heart of all true religions.",
        "स्वार्थ से मुक्त होना। सभी में दिव्यता देखना। प्रेम से कार्य करना। यही सभी सच्चे धर्मों का हृदय है।"
    ),
    QuizQuestion(
        987, "Peace / शांति",
        "World Peace?",
        "विश्व शांति?",
        "World peace begins with inner peace. A chaotic mind cannot create a peaceful world. 'Udara Charitanam Tu Vasudhaiva Kutumbakam'.",
        "विश्व शांति की शुरुआत आंतरिक शांति से होती है। एक अराजक मन शांतिपूर्ण दुनिया नहीं बना सकता। 'उदारचरितानां तु वसुधैव कुटुम्बकम्'।"
    ),
    QuizQuestion(
        988, "Environment / पर्यावरण",
        "Nature and Dharma?",
        "प्रकृति और धर्म?",
        "The Earth is Devi (Bhudevi). Harming nature is harming the body of God. Ecology is built into Dharma.",
        "पृथ्वी देवी (भूदेवी) है। प्रकृति को नुकसान पहुँचाना ईश्वर के शरीर को नुकसान पहुँचाना है। पारिस्थितिकी धर्म में अंतर्निहित है।"
    ),
    QuizQuestion(
        989, "Duty / कर्तव्य",
        "Highest duty?",
        "सर्वोच्च कर्तव्य?",
        "To know Thyself. By awakening, you perform the greatest service to the collective consciousness of humanity.",
        "स्वयं को जानना। जागृत होकर, आप मानवता की सामूहिक चेतना की सबसे बड़ी सेवा करते हैं।"
    ),
    QuizQuestion(
        990, "Hope / आशा",
        "Is there hope for Kali Yuga?",
        "क्या कलियुग के लिए आशा है?",
        "Yes. The darker the night, the brighter the stars. In Kali Yuga, even a little righteousness shines brightly and protects.",
        "हाँ। रात जितनी काली होती है, तारे उतने ही चमकीले होते हैं। कलियुग में, थोड़ा सा धर्म भी चमकता है और रक्षा करता है।"
    ),

    // --- 991 to 1000: The Final Word (Purnam) ---
    QuizQuestion(
        991, "Summary / सारांश",
        "What is the summary?",
        "सारांश क्या है?",
        "Brahma Satyam (God is Real), Jagan Mithya (World is relative), Jivo Brahmaiva Naparah (You are essentially God).",
        "ब्रह्म सत्यं (ईश्वर सत्य है), जगन मिथ्या (संसार सापेक्ष है), जीवो ब्रह्मैव नापरः (आप अनिवार्य रूप से ईश्वर हैं)।"
    ),
    QuizQuestion(
        992, "Method / विधि",
        "How to live?",
        "कैसे जियें?",
        "Live as a Lotus leaf in water. Be in the world, do your duty, but do not let the water of attachment wet you.",
        "पानी में कमल के पत्ते की तरह जियें। दुनिया में रहें, अपना कर्तव्य करें, लेकिन मोह के पानी को खुद को गीला न करने दें।"
    ),
    QuizQuestion(
        993, "Refuge / शरण",
        "Final Refuge?",
        "अंतिम शरण?",
        "Surrender to the Divine Will. 'Let Thy will be done'. Drop the burden of 'me and mine' at His feet.",
        "ईश्वरीय इच्छा के प्रति समर्पण। 'तुम्हारी इच्छा पूरी हो'। 'मैं और मेरा' का बोझ उनके चरणों में डाल दें।"
    ),
    QuizQuestion(
        994, "Prayer / प्रार्थना",
        "Best Prayer?",
        "सर्वोत्तम प्रार्थना?",
        "Asato Ma Sad Gamaya (Lead me from Unreal to Real). Tamaso Ma Jyotir Gamaya (From Darkness to Light). Mrityor Ma Amritam Gamaya (From Death to Immortality).",
        "असतो मा सद्गमय (मुझे असत्य से सत्य की ओर ले चलो)। तमसो मा ज्योतिर्गमय (अंधकार से प्रकाश की ओर)। मृत्योर्मा अमृतं गमय (मृत्यु से अमरता की ओर)।"
    ),
    QuizQuestion(
        995, "Secret / रहस्य",
        "The great secret?",
        "महान रहस्य?",
        "You are what you seek. The treasure is buried under your own floor. Stop running and start digging within.",
        "आप वही हैं जिसे आप खोज रहे हैं। खजाना आपके अपने फर्श के नीचे दबा हुआ है। भागना बंद करें और भीतर खुदाई शुरू करें।"
    ),
    QuizQuestion(
        996, "Gift / उपहार",
        "God's greatest gift?",
        "ईश्वर का सबसे बड़ा उपहार?",
        "The desire for liberation (Mumukshutva). If you have the hunger for Truth, know that God has already blessed you.",
        "मुक्ति की इच्छा (मुमुक्षुत्व)। यदि आपके पास सत्य की भूख है, तो जान लें कि ईश्वर ने आपको पहले ही आशीर्वाद दे दिया है।"
    ),
    QuizQuestion(
        997, "Promise / वादा",
        "God's promise?",
        "ईश्वर का वादा?",
        " 'Kaunteya Pratijanihi Na Me Bhaktah Pranashyati'. O Arjuna, declare it boldly: My devotee never perishes.",
        " 'कौन्तेय प्रतिजानीहि न मे भक्तः प्रणश्यति'। हे अर्जुन, निडर होकर घोषणा करो: मेरे भक्त का कभी नाश नहीं होता।"
    ),
    QuizQuestion(
        998, "Blessing / आशीर्वाद",
        "Final Blessing?",
        "अंतिम आशीर्वाद?",
        "May you realize your true nature. May you move from the fear of death to the joy of immortality.",
        "आप अपने वास्तविक स्वरूप को महसूस करें। आप मृत्यु के भय से अमरता के आनंद की ओर बढ़ें।"
    ),
    QuizQuestion(
        999, "Shanti / शांति",
        "Meaning of Shanti?",
        "शांति का अर्थ?",
        "It is the cessation of the noise of the ego. It is the stillness of the ocean after the storm.",
        "यह अहंकार के शोर की समाप्ति है। यह तूफान के बाद समुद्र की स्थिरता है।"
    ),
    QuizQuestion(
        1000, "Completion / पूर्णता",
        "Is it finished?",
        "क्या यह समाप्त हो गया?",
        "Om Purnamadah Purnamidam. That is Full. This is Full. From Fullness comes Fullness. Fullness remains. Om Tat Sat.",
        "ओम पूर्णमदः पूर्णमिदं। वह पूर्ण है। यह पूर्ण है। पूर्णता से पूर्णता आती है। पूर्णता शेष रहती है। ओम तत् सत्।"
    )
)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen() {
    val focusManager = LocalFocusManager.current
    var searchQuery by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    // FILTER LOGIC
    val filteredList = remember(searchQuery) {
        if (searchQuery.isBlank()) quizQuestions
        else quizQuestions.filter {
            it.number.toString() == searchQuery ||
                    it.questionEnglish.contains(searchQuery, true) ||
                    it.questionHindi.contains(searchQuery, true) ||
                    it.answerEnglish.contains(searchQuery, true) ||
                    it.category.contains(searchQuery, true)
        }
    }

    Scaffold(
        containerColor = Color.White,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "BRAHMA GYAN",
                            style = MaterialTheme.typography.labelSmall.copy(
                                letterSpacing = 2.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            "Prashna & Uttara",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color.White)
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Search by Number, Topic, or Text...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = ""; focusManager.clearFocus() }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear", tint = Color.Gray)
                        }
                    }
                },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFFAFAFA),
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Color.Black,
                    unfocusedBorderColor = Color(0xFFE0E0E0)
                ),
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() })
            )

            // Result Counter
            if (searchQuery.isNotEmpty()) {
                Text(
                    "Found ${filteredList.size} result(s)",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // List
            LazyColumn(
                state = listState,
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredList, key = { it.number }) { item ->
                    QuizItemCard(item)
                }
            }
        }
    }
}

@Composable
fun QuizItemCard(item: QuizQuestion) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        onClick = { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFEEEEEE)),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth().animateContentSize()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Header
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(color = Color.Black, shape = RoundedCornerShape(4.dp)) {
                    Text(
                        "Q ${item.number}",
                        color = Color.White,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Text(
                    item.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(12.dp))

            // Questions
            Text(
                item.questionEnglish,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
            Text(
                item.questionHindi,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF424242),
                modifier = Modifier.padding(top = 4.dp)
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 16.dp),
                thickness = 0.5.dp,
                color = Color(0xFFE0E0E0)
            )

            // Answers
            // FIX: Uses verticalAlignment instead of crossAxisAlignment
            Row(verticalAlignment = Alignment.Top) {
                Text(
                    "A.",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                    color = Color(0xFF1565C0),
                    modifier = Modifier.padding(end = 12.dp)
                )
                Column {
                    Text(
                        item.answerEnglish,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black
                    )
                    Spacer(Modifier.height(8.dp))
                    Surface(
                        color = Color(0xFFF5F5F5),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            item.answerHindi,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF37474F),
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}