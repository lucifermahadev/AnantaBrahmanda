package com.brahmanda.ui.screens.genealogy

import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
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
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ====================================================================
// 1. THEME & COLORS
// ====================================================================

private object GenealogyColors {
    val MainBg = Color.White
    val CardBg = Color(0xFFF9F9F9)
    val Border = Color(0xFFE0E0E0)

    val Gold = Color(0xFFF57F17)
    val Saffron = Color(0xFFE65100)
    val CosmicBlue = Color(0xFF1565C0)
    val AsuraRed = Color(0xFFC62828)
    val NatureGreen = Color(0xFF2E7D32)
    val MysticPurple = Color(0xFF6A1B9A)
    val HumanBrown = Color(0xFF795548)
    val GhostGrey = Color(0xFF607D8B)
    val CelestialPink = Color(0xFFE91E63)
    val DinoBrown = Color(0xFF4E342E) // Added for Dinosaurs

    val TextBlack = Color(0xFF212121)
    val TextGray = Color(0xFF616161)
    val EvoBrown = Color(0xFF6D4C41) // Added for Human Evolution
    val PrimordialTeal = Color(0xFF00796B) // Added for primordial oceans/cells
}

// ====================================================================
// 2. DATA MODELS
// ====================================================================

private data class PrajapatiModel(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val origin: String,
    val detailsEn: String,
    val detailsHi: String
)

private data class BeingTypeModel(
    val category: String,
    val nameEn: String,
    val nameHi: String,
    val detailsEn: String,
    val detailsHi: String,
    val color: Color,
    val icon: ImageVector
)

private data class ManuModel(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val status: String,
    val detailsEn: String,
    val detailsHi: String
)

private data class LokapalaModel(
    val direction: String,
    val deityEn: String,
    val deityHi: String,
    val vehicle: String,
    val detailsEn: String,
    val detailsHi: String
)

// ====================================================================
// 3. DATA REPOSITORY
// ====================================================================

private val prajapatisList = listOf(
    PrajapatiModel(1, "Marichi", "मरीचि", "Mind-born",
        "Marichi is the eldest of the mind-born sons of Lord Brahma and the leader of the Maruts. His name signifies a 'Ray of Light' or a 'Mirage'. He is best known as the father of Sage Kashyapa, making him the grandfather of almost all living beings. In the Vedas, he is associated with the preservation of universal laws. His wife is Sambhuti. He represents the solar force of creation. He is one of the Saptarishis of the first Manvantara, symbolizing mental focus.",
        "मरीचि भगवान ब्रह्मा के सबसे बड़े मानस पुत्र हैं। उनके नाम का अर्थ है 'प्रकाश की किरण' या 'मृगतृष्णा'। वे ऋषि कश्यप के पिता के रूप में सबसे प्रसिद्ध हैं, जो उन्हें लगभग सभी जीवित प्राणियों का दादा बनाता है। वेदों में, वे सार्वभौमिक नियमों के संरक्षण से जुड़े हैं। उनकी पत्नी संभूति हैं। वे सृजन की सौर शक्ति का प्रतिनिधित्व करते हैं और पहले मन्वंतर के सप्तर्षियों में से एक हैं।"
    ),
    PrajapatiModel(2, "Atri", "अत्रि", "Mind-born",
        "Atri is a sage of immense spiritual power and the seer of the fifth Mandala of the Rigveda. He is married to Sati Anasuya, whose devotion was so powerful she turned the Holy Trinity into infants. These deities were born as Soma, Dattatreya, and Durvasa. Atri represents detachment. Legend states that when the Sun was swallowed by Rahu, Atri used his spiritual light to illuminate the universe. His ashram is in Chitrakoot.",
        "अत्रि अपार आध्यात्मिक शक्ति के ऋषि हैं और ऋग्वेद के पांचवें मंडल के दृष्टा हैं। उनका विवाह सती अनसूया से हुआ था, जिनकी भक्ति इतनी शक्तिशाली थी कि उन्होंने त्रिदेवों को शिशुओं में बदल दिया। ये देवता सोम, दत्तात्रेय और दुर्वासा के रूप में पैदा हुए थे। अत्रि वैराग्य का प्रतिनिधित्व करते हैं। जब राहु ने सूर्य को निगल लिया था, तो अत्रि ने ब्रह्मांड को रोशन करने के लिए अपने प्रकाश का उपयोग किया था।"
    ),
    PrajapatiModel(3, "Angiras", "अंगिरस", "Mind-born",
        "Angiras is a fierce sage associated with the fire element and the Atharva Veda. He is the father of Brihaspati (Guru of the Gods). The Angirasas were warrior-priests known for magical rites and Atharvan rituals. He played a crucial role in recovering stolen celestial cows from the Panis. He represents the illuminating power of intelligence and ritual fire, serving as the mediator between the human realm and the divine.",
        "अंगिरस एक उग्र ऋषि हैं जो अग्नि तत्व और अथर्ववेद से जुड़े हैं। वे बृहस्पति (देवताओं के गुरु) के पिता हैं। अंगिरस योद्धा-पुजारी थे जो जादुई संस्कारों और अथर्वण अनुष्ठानों के लिए जाने जाते थे। उन्होंने पणियों से चोरी हुई दिव्य गायों को वापस लाने में महत्वपूर्ण भूमिका निभाई। वे बुद्धि की प्रकाशमान शक्ति और अनुष्ठानिक अग्नि का प्रतिनिधित्व करते हैं।"
    ),
    PrajapatiModel(4, "Pulastya", "पुलस्त्य", "Mind-born",
        "Pulastya is a powerful Prajapati through whom ancient Puranas were revealed. He is the father of Sage Vishrava and the grandfather of the Yaksha King Kubera and the Rakshasa King Ravana. His lineage contains both protectors of treasures and great demons, symbolizing nature's duality. He received the Vishnu Purana from Brahma and passed it to Parashara. His descendants were known for physical strength and magical capabilities.",
        "पुलस्त्य एक शक्तिशाली प्रजापति हैं जिनके माध्यम से प्राचीन पुराण प्रकट हुए थे। वे ऋषि विश्रवा के पिता और यक्ष राज कुबेर और राक्षस राज रावण के दादा हैं। उनके वंश में खजाने के रक्षक और महान राक्षस दोनों शामिल हैं, जो प्रकृति के द्वंद्व का प्रतीक हैं। उन्होंने ब्रह्मा से विष्णु पुराण प्राप्त किया और इसे पराशर को दिया। उनके वंशज शारीरिक शक्ति के लिए जाने जाते थे।"
    ),
    PrajapatiModel(5, "Pulaha", "पुलह", "Mind-born",
        "Pulaha is responsible for creating various animal species, including lions, tigers, wolves, and Kimpurushas. He married Kshama (Forgiveness), emphasizing patience to tame wild aspects of nature. Described as having the fierce radiance of a lion but the composure of a saint. His ashram is located near the Gandaki River. He represents the divinity within the beastly kingdoms, ensuring the ecological balance of the cosmos.",
        "पुलह शेर, बाघ, भेड़िये और किंपुरुष सहित विभिन्न जानवरों की प्रजातियों के निर्माण के लिए जिम्मेदार हैं। उन्होंने क्षमा से विवाह किया, जो प्रकृति के जंगली पहलुओं को वश में करने के लिए धैर्य पर जोर देता है। उन्हें शेर के तेज लेकिन संत के संयम वाले के रूप में वर्णित किया गया है। उनका आश्रम गंडकी नदी के पास है। वे जानवरों के साम्राज्य के भीतर दिव्यता का प्रतिनिधित्व करते हैं।"
    ),
    PrajapatiModel(6, "Kratu", "क्रतु", "Mind-born",
        "Kratu represents the intelligence behind Vedic rituals. He married Kriya (Action) and fathered 60,000 thumb-sized sages known as the Valakhilyas. These tiny sages fly in front of the Sun God's chariot, absorbing intense heat to protect the universe. Kratu signifies that action without intelligence yields no fruit. He is often invoked at the beginning of a Yajna to ensure the correct performance of sacred rites.",
        "क्रतु वैदिक अनुष्ठानों के पीछे की बुद्धि का प्रतिनिधित्व करते हैं। उन्होंने क्रिया से विवाह किया और ६०,००० अंगूठे के आकार के ऋषियों को जन्म दिया जिन्हें वालखिल्य कहा जाता है। ये छोटे ऋषि ब्रह्मांड की रक्षा के लिए सूर्य देव के रथ के सामने उड़ते हैं। क्रतु दर्शाते हैं कि बुद्धि के बिना क्रिया कोई फल नहीं देती है। पवित्र अनुष्ठानों को सुनिश्चित करने के लिए यज्ञ की शुरुआत में उनका आह्वान किया जाता है।"
    ),
    PrajapatiModel(7, "Vashistha", "वसिष्ठ", "Mind-born",
        "Vashistha is one of the most revered Saptarishis, symbolizing absolute control over the senses. He possesses the divine cow, Kamadhenu. As the Royal Preceptor of the Ikshvaku Dynasty, he guided kings like Lord Rama. His rivalry with Vishvamitra highlights the superiority of spiritual power over military might. He married Arundhati, representing marital fidelity. Despite Vishvamitra killing his 100 sons, Vashistha forgave him.",
        "वसिष्ठ सबसे सम्मानित सप्तर्षियों में से एक हैं, जो इंद्रियों पर नियंत्रण का प्रतीक हैं। उनके पास दिव्य गाय, कामधेनु है। इक्ष्वाकु वंश के राज-गुरु के रूप में, उन्होंने भगवान राम जैसे राजाओं का मार्गदर्शन किया। विश्वामित्र के साथ उनकी प्रतिद्वंद्विता सैन्य शक्ति पर आध्यात्मिक शक्ति की श्रेष्ठता को उजागर करती है। उन्होंने अरुंधति से विवाह किया। विश्वामित्र द्वारा उनके १०० पुत्रों को मारने के बावजूद, उन्होंने उन्हें क्षमा कर दिया।"
    ),
    PrajapatiModel(8, "Daksha", "दक्ष", "Thumb-born",
        "Daksha was born from the right thumb of Brahma, representing practical generative power. In his first life, he fathered Sati and the 27 Nakshatras. He is infamous for the Daksha Yajna, where he insulted Shiva, causing Sati's death. In his second incarnation, he fathered 60 daughters, giving them to various sages to populate the universe with all species. He is considered the chief of the Prajapatis due to his vast progeny.",
        "दक्ष ब्रह्मा के दाहिने अंगूठे से पैदा हुए थे, जो व्यावहारिक उत्पादक शक्ति का प्रतिनिधित्व करते हैं। अपने पहले जीवन में, उन्होंने सती और २७ नक्षत्रों को जन्म दिया। वे दक्ष यज्ञ के लिए कुख्यात हैं, जहाँ उन्होंने शिव का अपमान किया था। अपने दूसरे अवतार में, उन्होंने ६० पुत्रियों को जन्म दिया, जिन्हें उन्होंने ब्रह्मांड को बसाने के लिए विभिन्न ऋषियों को दिया। विशाल संतान के कारण उन्हें प्रजापतियों का मुखिया माना जाता है।"
    ),
    PrajapatiModel(9, "Bhrigu", "भृगु", "Heart-born",
        "Bhrigu is born from the heart of Brahma and founded the Bhargava clan. He is the father of Shukracharya (Guru of Asuras) and Goddess Lakshmi, linking him to demons and Vishnu. He is known for the 'Test of the Trinity', where he kicked Vishnu's chest to test his patience. Vishnu's humility calmed Bhrigu. He authored the Bhrigu Samhita, a massive treatise containing the horoscopes of all people.",
        "भृगु ब्रह्मा के हृदय से पैदा हुए हैं और भार्गव वंश के संस्थापक हैं। वे शुक्राचार्य (असुरों के गुरु) और देवी लक्ष्मी के पिता हैं, जो उन्हें राक्षसों और विष्णु से जोड़ते हैं। वे 'त्रिदेवों की परीक्षा' के लिए जाने जाते हैं, जहां उन्होंने विष्णु के धैर्य का परीक्षण करने के लिए उनकी छाती पर लात मारी थी। उन्होंने भृगु संहिता की रचना की, जिसमें सभी लोगों की कुंडली है।"
    ),
    PrajapatiModel(10, "Narada", "नारद", "Lap-born",
        "Narada is the eternal celestial musician and devotee of Lord Vishnu. Born from Brahma's lap, he is a 'Devarishi' who travels freely between worlds. He plays the Veena 'Mahathi'. Though called 'Kalaha-priya' for instigating conflicts, his actions always lead to the restoration of Dharma. He inspired Valmiki to write the Ramayana and guided Dhruva. He authored the Narada Bhakti Sutras.",
        "नारद शाश्वत दिव्य संगीतकार और भगवान विष्णु के भक्त हैं। ब्रह्मा की गोद से जन्मे, वे एक 'देवर्षि' हैं जो लोकों के बीच स्वतंत्र रूप से यात्रा करते हैं। वे 'महती' वीणा बजाते हैं। हालांकि संघर्ष भड़काने के लिए उन्हें 'कलह-प्रिय' कहा जाता है, उनके कार्य हमेशा धर्म की बहाली की ओर ले जाते हैं। उन्होंने वाल्मीकि को रामायण लिखने के लिए प्रेरित किया और नारद भक्ति सूत्र की रचना की।"
    )
)

// --- B. 84 LAKH YONIS & TYPES OF BEINGS (Categorized Cosmic System) ---
private val beingTypesList = listOf(

    // ==========================================
    // 🌟 CORE ESSENCE (The Foundation)
    // ==========================================
    BeingTypeModel("🌟 Core Essence", "84 Lakh Yoniya (8.4 Million Species)", "८४ लाख योनियां",
        "According to the Padma Purana, the cycle of birth and death (Samsara) consists of exactly 8.4 million (84 Lakh) different species or life forms (Yonis) through which a soul must evolve before attaining a human birth. This massive classification is deeply scientific and spiritual, broken down systematically: \n\n1. Jalchar (Aquatic): 900,000 species.\n2. Sthavar (Plants/Trees): 2,000,000 species.\n3. Krimayo (Insects/Reptiles): 1,100,000 species.\n4. Pakshinam (Birds): 1,000,000 species.\n5. Pashavah (Animals/Beasts): 3,000,000 species.\n6. Manavah (Human-like): 400,000 species.\n\nThe soul journeys from the lowest aquatic life to the highest human consciousness, propelled entirely by its natural evolution and karma. Human birth is considered extremely rare and precious because it is the only 'Karma Yoni'—the only state where the soul has the conscious free will to generate new karma and strive for Moksha (liberation). All other species exist in a 'Bhoga Yoni', where they merely experience the fruits of past actions. Wasting a human life on purely animalistic desires means the soul risks falling back into the lower species to repeat this arduous cycle.",
        "पद्म पुराण के अनुसार, जन्म और मृत्यु (संसार) के चक्र में 84 लाख विभिन्न प्रजातियां या जीवन रूप (योनियां) शामिल हैं, जिनसे होकर एक आत्मा को मानव जन्म प्राप्त करने से पहले गुजरना पड़ता है। यह विशाल वर्गीकरण अत्यधिक वैज्ञानिक और आध्यात्मिक है:\n\n१. जलचर (जलीय): ९ लाख प्रजातियां।\n२. स्थावर (पौधे/पेड़): २० लाख प्रजातियां।\n३. कृमयो (कीड़े/सरीसृप): ११ लाख प्रजातियां।\n४. पक्षिणाम (पक्षी): १० लाख प्रजातियां।\n५. पशवः (जानवर): ३० लाख प्रजातियां।\n६. मानवः (मानव): ४ लाख प्रजातियां।\n\nआत्मा अपने प्राकृतिक विकास और कर्म से प्रेरित होकर सबसे निचले जलीय जीवन से उच्चतम मानव चेतना तक यात्रा करती है। मानव जन्म को अत्यंत दुर्लभ और अनमोल माना जाता है क्योंकि यह एकमात्र 'कर्म योनि' है—एकमात्र अवस्था जहां आत्मा को नए कर्म उत्पन्न करने और मोक्ष के लिए प्रयास करने की स्वतंत्र इच्छा होती है। अन्य सभी प्रजातियां 'भोग योनि' में मौजूद हैं, जहां वे केवल पिछले कर्मों के फल का अनुभव करती हैं। एक मानव जीवन को व्यर्थ करने का अर्थ है इस कठिन चक्र को दोहराने के लिए निचली योनियों में वापस गिरना।",
        GenealogyColors.Gold, Icons.Default.AllInclusive
    ),
    BeingTypeModel("🌟 Core Essence", "Jiva / Atman (The Individual Soul)", "जीव / आत्मा",
        "The Jiva is the immortal, indestructible individual soul that serves as the absolute core and main character of the entire cosmic system. Without the Jiva, the 84 lakh yonis, Swarga, and Naraka hold no purpose. It is a tiny, eternal spark of the Supreme Consciousness (Brahman), neither created nor destroyed by time or weapons. Driven by its desires (Vasanas) and actions (Karmas), the Jiva wears physical bodies like garments, traveling seamlessly through the cosmic hierarchy. Depending entirely on its spiritual merit, a single Jiva can occupy the body of an insect, a human, an Asura, or even elevate itself to hold the position of Lord Indra. The ultimate, final goal of the Jiva is to exhaust all its karmic debts, realize its true divine nature, and attain Moksha (liberation), thereby breaking free from the endless cycle of Samsara and returning to the Supreme.",
        "जीव वह अमर, अविनाशी व्यक्तिगत आत्मा है जो संपूर्ण लौकिक व्यवस्था के पूर्ण मूल और मुख्य पात्र के रूप में कार्य करती है। जीव के बिना, ८४ लाख योनियों, स्वर्ग और नरक का कोई उद्देश्य नहीं है। यह सर्वोच्च चेतना (ब्रह्म) की एक छोटी, शाश्वत चिंगारी है, जिसे न तो समय द्वारा बनाया गया है और न ही हथियारों द्वारा नष्ट किया जा सकता है। अपनी इच्छाओं (वासनाओं) और कार्यों (कर्मों) से प्रेरित होकर, जीव भौतिक शरीरों को वस्त्रों की तरह पहनता है, और लौकिक पदानुक्रम के माध्यम से यात्रा करता है। अपनी आध्यात्मिक योग्यता के आधार पर, एक जीव एक कीट, एक मानव, एक असुर के शरीर पर कब्जा कर सकता है, या यहां तक कि भगवान इंद्र का पद भी धारण कर सकता है। जीव का अंतिम लक्ष्य अपने सभी कर्म ऋणों को समाप्त करना, अपनी सच्ची दिव्य प्रकृति का एहसास करना और मोक्ष प्राप्त करना है, जिससे संसार के अंतहीन चक्र से मुक्त होकर परमात्मा में वापस लौटना है।",
        GenealogyColors.Saffron, Icons.Default.Brightness1
    ),
    // ==========================================
    // 🦠 PRIMORDIAL LIFE (The First Earthly Ancestors)
    // ==========================================
    BeingTypeModel(
        category = "🦠 Primordial Life",
        nameEn = "Single-Celled Organisms (Bacteria & Microbes)",
        nameHi = "एककोशिकीय जीव और जीवाणु (स्थलीय जीवन की उत्पत्ति)",
        detailsEn = "Billions of years ago, the very first physical life forms on Earth did not begin as complex animals, but as microscopic single-celled and double-celled organisms (bacteria, archaea, and early eukaryotes) thriving in the primordial oceans. Over immense eons, these microscopic water-dwelling ancestors multiplied and mutated. The evolutionary journey naturally progressed outward: from the oceans (fish and aquatic life), to the shores (amphibians), onto the land (reptiles, dinosaurs, and mammals), and eventually into the sky (birds). Therefore, strictly biologically, these ancient microbes are the ultimate physical ancestors of all earthly life forms—every plant, animal, bird, and human body shares this single terrestrial origin. This scientific progression flawlessly mirrors the Vedic 'Dashavatara' sequence, which begins entirely in water (Matsya), transitions to amphibious (Kurma), and then to land (Varaha, Narasimha). \n\n" +
                "Crucial Cosmic Distinction: While these cells are the foundational ancestors of Earth's biological '84 Lakh Yonis', they are absolutely NOT the ancestors of the Devas (Gods), Asuras, Gandharvas, Yakshas, or Prajapatis. Those celestial entities belong to higher-dimensional realms (Swarga, Patala). They were manifested directly from cosmic mind-energy (Manasputras) or divine lineages (like Kashyapa), possessing bodies made of pure light, sound, and subtle energy (Tejas), completely entirely bypassing Earth's carbon-based microbial evolution.",
        detailsHi = "अरबों साल पहले, पृथ्वी पर पहला भौतिक जीवन जटिल जानवरों के रूप में नहीं, बल्कि आदिम महासागरों में पनपने वाले सूक्ष्म एककोशिकीय और द्विकोशिकीय जीवों (जीवाणु/बैक्टीरिया) के रूप में शुरू हुआ था। अनगिनत युगों में, ये सूक्ष्म जल-निवासी पूर्वज कई गुना बढ़ गए और परिवर्तित हो गए। विकासवादी यात्रा स्वाभाविक रूप से बाहर की ओर बढ़ी: महासागरों (मछलियों और जलीय जीवन) से, तटों (उभयचरों) तक, भूमि (सरीसृप, डायनासोर और स्तनधारियों) पर, और अंततः आकाश (पक्षियों) में। इसलिए, जैविक रूप से, ये प्राचीन रोगाणु सभी सांसारिक जीवन रूपों के अंतिम भौतिक पूर्वज हैं—हर पौधा, जानवर, पक्षी और मानव शरीर इसी स्थलीय उत्पत्ति को साझा करता है। यह वैज्ञानिक प्रगति पूरी तरह से वैदिक 'दशावतार' क्रम को दर्शाती है, जो पानी (मत्स्य) से शुरू होता है, उभयचर (कूर्म) में बदलता है, और फिर भूमि (वराह, नृसिंह) की ओर बढ़ता है।\n\n" +
                "महत्वपूर्ण लौकिक अंतर: जबकि ये कोशिकाएं पृथ्वी की जैविक '84 लाख योनियों' के मूलभूत भौतिक पूर्वज हैं, वे देवताओं, असुरों, गंधर्वों, यक्षों या प्रजापतियों के पूर्वज बिल्कुल नहीं हैं। वे खगोलीय संस्थाएं उच्च-आयामी लोकों (स्वर्ग, पाताल) की हैं। वे सीधे ब्रह्मांडीय मन-ऊर्जा (मानसपुत्र) या दिव्य वंश (जैसे कश्यप) से प्रकट हुए थे, जिनके पास शुद्ध प्रकाश और सूक्ष्म ऊर्जा (तेज) से बने शरीर हैं, जो पृथ्वी के कार्बन-आधारित सूक्ष्मजीव विकास से पूरी तरह से अलग और ऊपर हैं।",
        color = GenealogyColors.PrimordialTeal,
        icon = Icons.Default.BubbleChart // Perfect icon representing cells/microbes
    ),

    // ==========================================
    // ☀️ DIVINE LAYER (The Administrators)
    // ==========================================
    BeingTypeModel("☀️ Divine Layer", "Dev / Deva / Sura", "देव / सुर",
        "Celestial beings or demigods representing cosmic order (Rita), light, and righteousness. They dwell in Swarga Loka (the heavenly realms) and are primarily the children of Goddess Aditi and Sage Kashyapa. The Devas do not possess fleshy bodies; instead, they are composed of pure light, energy, and subtle elements. Their primary duty is administrative—managing natural and cosmic forces such as rain and thunder (Indra), fire (Agni), and wind (Vayu). Unlike humans, Devas exist in a 'Bhoga Yoni' (realm of immense pleasure), experiencing the rewards of past pious deeds. However, they are not immortal in the absolute sense; their positions are temporary cosmic posts. Nourished by sacrificial offerings (Yajna) made by humans, they remain in constant warfare against the Asuras to maintain the delicate balance of the three worlds.",
        "ब्रह्मांडीय व्यवस्था (ऋत), प्रकाश और धार्मिकता का प्रतिनिधित्व करने वाले दिव्य प्राणी या देवता। वे स्वर्ग लोक में निवास करते हैं और मुख्य रूप से देवी अदिति और ऋषि कश्यप की संतान हैं। देवताओं के पास मांसल शरीर नहीं होते हैं; इसके बजाय, वे शुद्ध प्रकाश और सूक्ष्म तत्वों से बने होते हैं। उनका प्राथमिक कर्तव्य प्रशासनिक है- वर्षा (इंद्र), अग्नि (अग्नि), और वायु (वायु) जैसी प्राकृतिक शक्तियों का प्रबंधन करना। मनुष्यों के विपरीत, देवता 'भोग योनि' में मौजूद हैं, जो पिछले पवित्र कर्मों के पुरस्कार का अनुभव करते हैं। हालांकि, वे पूर्ण अर्थों में अमर नहीं हैं; उनके पद अस्थायी लौकिक पद हैं। मनुष्यों द्वारा किए गए यज्ञ की आहुति से पोषित, वे तीनों लोकों का संतुलन बनाए रखने के लिए असुरों के खिलाफ निरंतर युद्ध में रहते हैं।",
        GenealogyColors.CosmicBlue, Icons.Default.WbSunny
    ),
    BeingTypeModel("☀️ Divine Layer", "Siddha (Perfected Beings)", "सिद्ध",
        "Siddhas are highly elevated, perfected spiritual beings who have entirely transcended human limitations through extreme Yoga, meditation, and Tapasya (austerities). Residing in higher realms like Tapoloka, Janaloka, or the hidden earthly realm of Siddhashrama, they act as the crucial bridge between mortal humans and the divine Devas. Siddhas naturally possess the 'Ashta Siddhis' (eight primary supernatural powers), allowing them to shrink to the size of an atom (Anima), become infinitely large (Mahima), control gravity, or manifest objects at will. Unlike Devas who rely on cosmic administration, Siddhas have attained perfection from within through rigorous discipline. They occasionally guide worthy human ascetics and impart supreme esoteric knowledge, remaining untouched by earthly sorrow or the petty wars of the heavens.",
        "सिद्ध अत्यधिक उन्नत, पूर्ण आध्यात्मिक प्राणी हैं जिन्होंने चरम योग, ध्यान और तपस्या के माध्यम से मानवीय सीमाओं को पूरी तरह से पार कर लिया है। तपोलोक, जनलोक, या सिद्धाश्रम के छिपे हुए सांसारिक क्षेत्र में रहने वाले, वे नश्वर मनुष्यों और दिव्य देवताओं के बीच महत्वपूर्ण पुल के रूप में कार्य करते हैं। सिद्धों के पास स्वाभाविक रूप से 'अष्ट सिद्धियां' (आठ प्राथमिक अलौकिक शक्तियां) होती हैं, जिससे वे एक परमाणु के आकार में सिकुड़ सकते हैं (अणिमा), असीम रूप से बड़े हो सकते हैं (महिमा), या इच्छानुसार वस्तुओं को प्रकट कर सकते हैं। लौकिक प्रशासन पर भरोसा करने वाले देवताओं के विपरीत, सिद्धों ने कठोर अनुशासन के माध्यम से भीतर से पूर्णता प्राप्त की है। वे कभी-कभी योग्य मानव तपस्वियों का मार्गदर्शन करते हैं और सांसारिक दुःख से अछूते रहते हैं।",
        Color(0xFFFF9800), Icons.Default.Star
    ),

    // ==========================================
    // ⚔️ OPPOSING FORCES (Chaos & Ambition)
    // ==========================================
    BeingTypeModel("⚔️ Opposing Forces", "Asur / Daitya (Power-Driven)", "असुर / दैत्य",
        "Powerful, ambitious beings who constantly compete with the Devas for cosmic supremacy. Daityas (children of Diti) are driven by immense ego, physical strength, and a relentless political drive to usurp the throne of Swarga. They frequently perform unimaginably severe austerities to gain boons of near-invincibility from Brahma or Shiva, only to misuse them to conquer the universe. However, their fatal flaw is their arrogance. Despite their antagonistic role, they follow strict rules of warfare and possess a strong code of honor. This lineage includes tyrant kings like Hiranyakashipu, but also unique examples of supreme spiritual devotion like Prahlada and King Mahabali, proving that one's true nature is a choice, not just a product of birth.",
        "शक्तिशाली, महत्वाकांक्षी प्राणी जो ब्रह्मांडीय वर्चस्व के लिए देवताओं के साथ प्रतिस्पर्धा करते हैं। दैत्य (दिति की संतान) अपार अहंकार, शारीरिक शक्ति और स्वर्ग के सिंहासन को हड़पने के लिए प्रेरित होते हैं। वे अक्सर ब्रह्मा या शिव से अजेयता का वरदान प्राप्त करने के लिए कठोर तपस्या करते हैं, केवल ब्रह्मांड को जीतने के लिए उनका दुरुपयोग करते हैं। हालाँकि, उनकी घातक खामी उनका अहंकार है। अपनी विरोधी भूमिका के बावजूद, वे युद्ध के नियमों का पालन करते हैं। इस वंश में हिरण्यकशिपु जैसे अत्याचारी राजा शामिल हैं, लेकिन प्रह्लाद और राजा महाबली जैसे सर्वोच्च आध्यात्मिक भक्ति के अनूठे उदाहरण भी हैं, जो साबित करते हैं कि किसी की सच्ची प्रकृति एक विकल्प है, केवल जन्म का उत्पाद नहीं।",
        GenealogyColors.AsuraRed, Icons.Default.Whatshot
    ),
    BeingTypeModel("⚔️ Opposing Forces", "Danav / Dānava (Illusionists)", "दानव",
        "A highly advanced, distinct clan of Asuras descending from mother Danu. While Daityas rely on brute force and severe penance, Danavas are unparalleled masters of 'Maya' (magical illusions), deceptive warfare, and highly sophisticated technological architecture. They utilize profound occult science and sorcery to challenge the cosmic order. Their greatest architect, Maya Danava, constructed the mesmerizing 'Mayasabha' (Hall of Illusions) for the Pandavas and the legendary three flying cities of Tripura. Danavas usually inhabit the deepest parts of the oceans or the opulent subterranean realms (Patala Loka). They symbolize human intellect and material sciences when used purely for selfish, ego-driven domination rather than for spiritual upliftment.",
        "माता दनु से उत्पन्न असुरों का एक अत्यधिक उन्नत, विशिष्ट वंश। जबकि दैत्य पाशविक शक्ति पर भरोसा करते हैं, दानव 'माया' (जादुई भ्रम), भ्रामक युद्ध और परिष्कृत तकनीकी वास्तुकला के अद्वितीय स्वामी हैं। वे लौकिक व्यवस्था को चुनौती देने के लिए विज्ञान और जादू टोना का उपयोग करते हैं। उनके सबसे महान वास्तुकार, मय दानव ने पांडवों के लिए 'मायासभा' (भ्रम का हॉल) और त्रिपुरा के पौराणिक उड़ने वाले शहरों का निर्माण किया। दानव आमतौर पर महासागरों के सबसे गहरे हिस्सों या पाताल लोक में रहते हैं। वे मानव बुद्धि और भौतिक विज्ञान का प्रतीक हैं जब इसका उपयोग आध्यात्मिक उत्थान के बजाय विशुद्ध रूप से स्वार्थी प्रभुत्व के लिए किया जाता है।",
        GenealogyColors.MysticPurple, Icons.Default.Settings
    ),
    BeingTypeModel("⚔️ Opposing Forces", "Rakshas / Rakshasa", "राक्षस",
        "A fierce, primal group of beings originally created by Lord Brahma to protect the primordial waters ('Rakshama' means to protect). However, they evolved into untamed, highly aggressive entities driven entirely by raw, tamasic urges—hunger, lust, and violent territorial dominance. Often equated with man-eating nocturnal demons (Nishacharas), they inhabit dark forests and earthly kingdoms like Lanka. Unlike Asuras who seek to rule the heavens through political conquest, Rakshasas are infamous for disrupting Vedic sacrifices, spreading terror, and shape-shifting into horrifying forms. The legendary Ravana highlights their duality: despite his violent, demonic nature, he possessed profound Vedic knowledge and unmatched devotion to Lord Shiva.",
        "भगवान ब्रह्मा द्वारा मूल रूप से आदिम जल की रक्षा के लिए बनाए गए प्राणियों का एक भयंकर समूह ('रक्षाम' का अर्थ है रक्षा करना)। हालाँकि, वे पूरी तरह से कच्ची, तामसिक इच्छाओं- भूख, वासना और हिंसक क्षेत्रीय प्रभुत्व से प्रेरित आक्रामक संस्थाओं में विकसित हुए। अक्सर आदमखोर निशाचर राक्षसों के साथ समान, वे अंधेरे जंगलों और लंका जैसे सांसारिक राज्यों में रहते हैं। राजनीतिक विजय के माध्यम से स्वर्ग पर शासन करने की चाह रखने वाले असुरों के विपरीत, राक्षस वैदिक यज्ञों को बाधित करने, आतंक फैलाने और भयानक रूप धारण करने के लिए कुख्यात हैं। पौराणिक रावण उनके द्वंद्व को उजागर करता है: अपने हिंसक स्वभाव के बावजूद, उनके पास गहरा वैदिक ज्ञान था।",
        Color(0xFF5D4037), Icons.Default.VisibilityOff
    ),

    // ==========================================
    // 🌌 SEMI-DIVINE & NATURE (Art & Wilderness)
    // ==========================================
    BeingTypeModel("🌌 Semi-Divine & Nature", "Gandharva & Apsara", "गंधर्व और अप्सरा",
        "Gandharvas (males) and Apsaras (females) are the breathtaking celestial artists, musicians, and dancers of Indra's heavenly court. Gandharvas, holding lutes (Veenas), are the absolute masters of melody and also serve as fierce guardians of the sacred Soma Rasa. Apsaras, originating from the Samudra Manthan, possess unearthly beauty, elegance, and mastery in classical dance. They are beings of pure aesthetics and romance, unburdened by administrative cosmic duties. Indra frequently deploys prominent Apsaras like Menaka and Urvashi to Earth to strategically break the intense meditation of powerful sages, ensuring their generated heat does not threaten the heavenly balance. Together, they embody the ultimate, intoxicating allure of the physical senses and divine art.",
        "गंधर्व (पुरुष) और अप्सराएं (महिलाएं) इंद्र के स्वर्गीय दरबार के लुभावने दिव्य कलाकार, संगीतकार और नर्तक हैं। गंधर्व, वीणा पकड़े हुए, माधुर्य के पूर्ण स्वामी हैं और पवित्र सोम रस के भयंकर रक्षक के रूप में भी काम करते हैं। समुद्र मंथन से उत्पन्न अप्सराओं में अलौकिक सुंदरता, लालित्य और शास्त्रीय नृत्य में महारत होती है। वे शुद्ध सौंदर्यशास्त्र और रोमांस के प्राणी हैं। इंद्र अक्सर शक्तिशाली ऋषियों के गहन ध्यान को रणनीतिक रूप से तोड़ने के लिए मेनका और उर्वशी जैसी प्रमुख अप्सराओं को पृथ्वी पर तैनात करते हैं, यह सुनिश्चित करते हुए कि उनकी उत्पन्न गर्मी स्वर्गीय संतुलन को खतरे में न डाले। साथ में, वे भौतिक इंद्रियों और दिव्य कला के अंतिम आकर्षण का प्रतीक हैं।",
        GenealogyColors.CelestialPink, Icons.Default.MusicNote
    ),
    BeingTypeModel("🌌 Semi-Divine & Nature", "Yaksha & Kinnara", "यक्ष और किन्नर",
        "Yakshas are powerful, robust nature spirits who serve as the caretakers of the natural world, strictly guarding the Earth's hidden roots, minerals, and underground treasures. Ruled by Lord Kubera, the God of Wealth, they are generally benevolent but highly protective of their wild domains. Kinnaras and Kimpurushas, often found alongside them in the Himalayas, are exotic celestial musicians possessing hybrid forms (e.g., a human body with a horse's head). Renowned for their flawlessly sweet voices and eternal devotion to their mates, Kinnaras form the celestial choir in Kubera's opulent court. Both groups deeply represent the untamed, wealthy, and harmonious aspects of Mother Nature.",
        "यक्ष शक्तिशाली, मजबूत प्रकृति की आत्माएं हैं जो प्राकृतिक दुनिया की देखभाल करने वालों के रूप में काम करते हैं, जो पृथ्वी की छिपी हुई जड़ों, खनिजों और खजाने की सख्ती से रक्षा करते हैं। धन के देवता भगवान कुबेर द्वारा शासित, वे आम तौर पर परोपकारी होते हैं, लेकिन अपने जंगली डोमेन के अत्यधिक सुरक्षात्मक होते हैं। हिमालय में अक्सर उनके साथ पाए जाने वाले किन्नर और किंपुरुष, विदेशी दिव्य संगीतकार हैं जिनके संकर रूप हैं (जैसे, घोड़े के सिर वाला मानव शरीर)। अपनी निर्दोष मधुर आवाज़ों के लिए प्रसिद्ध, किन्नर कुबेर के भव्य दरबार में दिव्य गायक मंडली बनाते हैं। दोनों समूह प्रकृति के अदम्य, धनी और सामंजस्यपूर्ण पहलुओं का गहराई से प्रतिनिधित्व करते हैं।",
        Color(0xFF8D6E63), Icons.Default.Park
    ),
    BeingTypeModel("🌌 Semi-Divine & Nature", "Naga & Vidyadhara", "नाग और विद्याधर",
        "Nagas are a mystical, highly intelligent race of part-human, part-serpent beings residing in the opulent, gem-lit subterranean realm of Patal Loka (specifically Bhogavati). Led by the cosmic serpent Lord Shesha, Nagas are the guardians of esoteric spiritual knowledge and deep-water treasures. Conversely, Vidyadharas ('Bearers of Wisdom') are supernatural super-humans inhabiting majestic floating cities in the sky. They are the absolute masters of the magical arts, occult sciences, and rare weaponry. Vidyadharas are physically flawless beings capable of wingless flight, who occasionally descend to impart secret mantras or magical swords to worthy earthly heroes. Both represent the hidden, magical layers of the cosmos.",
        "नाग आंशिक रूप से मानव, आंशिक रूप से सर्प प्राणियों की एक रहस्यमय, अत्यधिक बुद्धिमान जाति है जो पाताल लोक के भव्य, रत्न-जड़ित भूमिगत क्षेत्र में रहती है। लौकिक सर्प भगवान शेष के नेतृत्व में, नाग गुप्त आध्यात्मिक ज्ञान और गहरे पानी के खजाने के संरक्षक हैं। इसके विपरीत, विद्याधर ('ज्ञान के वाहक') अलौकिक महामानव हैं जो आकाश में तैरते शहरों में रहते हैं। वे जादुई कलाओं, गुप्त विज्ञानों और दुर्लभ हथियारों के पूर्ण स्वामी हैं। विद्याधर शारीरिक रूप से निर्दोष प्राणी हैं जो बिना पंखों के उड़ने में सक्षम हैं, जो कभी-कभी योग्य सांसारिक नायकों को गुप्त मंत्र या जादुई तलवारें प्रदान करने के लिए उतरते हैं।",
        Color(0xFF009688), Icons.Default.MenuBook
    ),
    BeingTypeModel("🌌 Semi-Divine & Nature", "Vanara", "वानर",
        "Vanaras are an extraordinary, highly civilized race of forest-dwelling beings created by the Devas. While possessing distinct monkey-like physical features and immense agility, they exhibit incredible superhuman strength, human-like speech, strategic intellect, and a profound devotion to Dharma. They were specifically incarnated on Earth to form a massive army to assist Lord Rama in His cosmic war against Ravana. Residing in the mighty kingdom of Kishkindha, iconic figures like Lord Hanuman (an avatar of Shiva), King Sugriva, and Angada showcase their divine heritage. Vanaras can uproot mountains and leap across oceans, perfectly blending primal, untamed animal power with the highest levels of spiritual consciousness.",
        "वानर देवताओं द्वारा बनाए गए वन-निवासी प्राणियों की एक असाधारण, अत्यधिक सभ्य जाति हैं। बंदर जैसी शारीरिक विशेषताओं और अपार चपलता के बावजूद, वे अलौकिक शक्ति, मानव जैसी वाणी, रणनीतिक बुद्धि और धर्म के प्रति गहन भक्ति प्रदर्शित करते हैं। वे विशेष रूप से रावण के खिलाफ अपने लौकिक युद्ध में भगवान राम की सहायता करने के लिए पृथ्वी पर अवतार लिए थे। किष्किंधा के शक्तिशाली राज्य में रहने वाले, भगवान हनुमान, राजा सुग्रीव और अंगद जैसी प्रतिष्ठित हस्तियां अपनी दिव्य विरासत को प्रदर्शित करती हैं। वानर पहाड़ों को उखाड़ सकते हैं और महासागरों को पार कर सकते हैं, जो आध्यात्मिक चेतना के उच्चतम स्तर के साथ आदिम पशु शक्ति का सम्मिश्रण करते हैं।",
        GenealogyColors.Saffron,
        Icons.Default.Forest
    ),
    // ==========================================
    // 🧬 HUMAN EVOLUTION (Extinct Species)
    // ==========================================
    BeingTypeModel(
        category = "🧬 Human Evolution (Extinct)",
        nameEn = "1. Earliest Ancestors (Pre-Homo to Australopithecus)",
        nameHi = "१. सबसे शुरुआती पूर्वज (प्रारंभिक होमिनिड्स)",
        detailsEn = "Around 7 to 3 million years ago, the very first major evolutionary step toward humanity occurred: bipedalism (walking upright). This era was defined by early primate-like ancestors such as Sahelanthropus tchadensis (~7M years ago), Orrorin tugenensis (~6M years ago), and Ardipithecus ramidus (~4.4M years ago). Eventually, the Australopithecus genus (including afarensis and africanus) emerged, representing beings that walked on two legs but still possessed ape-like facial features and small brains. In the Vedic framework of the 84 Lakh Yonis, this phase represents a monumental shift for the Jiva (soul). The soul was slowly transitioning out of the purely instinctual 'Pashavah' (animal/beast) consciousness and preparing the biological foundation required to house higher intellect. These early beings lived in complete subjection to raw nature. They were not yet 'Karma Yonis' (capable of creating new spiritual destiny), but highly advanced 'Bhoga Yonis' acting as stepping stones in the grand cosmic cycle of physical and spiritual evolution.",
        detailsHi = "लगभग 70 से 30 लाख वर्ष पहले, मानवता की दिशा में पहला बड़ा विकासवादी कदम उठा: द्विपादवाद (सीधे चलना)। इस युग को साहेलेंथ्रोपस (~70 लाख वर्ष पूर्व), ओरोरिन (~60 लाख वर्ष पूर्व), और आर्डिपिथेकस (~44 लाख वर्ष पूर्व) जैसे प्रारंभिक पूर्वजों द्वारा परिभाषित किया गया था। अंततः, ऑस्ट्रेलोपिथेकस जीनस (अफरेन्सिस और अफ्रीकानस) का उदय हुआ, जो दो पैरों पर चलते थे लेकिन उनमें अभी भी वानर जैसी विशेषताएं और छोटे दिमाग थे। 84 लाख योनियों के वैदिक ढांचे में, यह चरण जीव (आत्मा) के लिए एक स्मारकीय बदलाव का प्रतिनिधित्व करता है। आत्मा धीरे-धीरे पूरी तरह से 'पशवः' (जानवर) चेतना से बाहर निकल रही थी और उच्च बुद्धि को रखने के लिए आवश्यक जैविक आधार तैयार कर रही थी। ये शुरुआती प्राणी पूरी तरह से कच्ची प्रकृति के अधीन रहते थे। वे अभी तक 'कर्म योनि' नहीं थे, बल्कि शारीरिक और आध्यात्मिक विकास के भव्य लौकिक चक्र में एक अत्यंत उन्नत 'भोग योनि' के रूप में कार्य कर रहे थे।",
        color = GenealogyColors.EvoBrown,
        icon = Icons.Default.DirectionsWalk
    ),
    BeingTypeModel(
        category = "🧬 Human Evolution (Extinct)",
        nameEn = "2. Early & Expanding Genus Homo (The Fire Masters)",
        nameHi = "२. होमो जीनस का विस्तार (अग्नि के स्वामी)",
        detailsEn = "The emergence of the 'Homo' genus marked the true beginning of human-like beings on Earth. Homo habilis and Homo rudolfensis were among the first to systematically craft and use stone tools, accompanied by a significant increase in brain size. Following them, Homo erectus and Homo ergaster made one of the greatest leaps in terrestrial history: the mastery of fire, advanced tool-making, and the first major migrations out of Africa. The mastery of fire provided warmth, protection from predators, and cooked food, which drastically accelerated brain development. From a Sanatana perspective, the Jiva within these vessels was beginning to experience the early sparks of 'Agni' (fire/intellect) and 'Kriya' (purposeful, transformative action). They were no longer just surviving; they were actively altering their environment. This era mirrors the middle stages of the Dashavatara (like Varaha and Narasimha), showing the divine progression from wild nature to expanding, self-aware consciousness.",
        detailsHi = "'होमो' जीनस के उद्भव ने पृथ्वी पर मानव जैसे प्राणियों की सच्ची शुरुआत को चिह्नित किया। होमो हैबिलिस और होमो रूडोल्फेंसिस व्यवस्थित रूप से पत्थर के औजार बनाने और उपयोग करने वाले पहले जीवों में से थे, जिनके मस्तिष्क का आकार भी बड़ा था। उनके बाद, होमो इरेक्टस और होमो एर्गास्टर ने स्थलीय इतिहास में सबसे बड़ी छलांग लगाई: आग पर नियंत्रण, उन्नत उपकरण बनाना और अफ्रीका से बाहर पहला बड़ा प्रवासन। आग के नियंत्रण ने गर्मी, शिकारियों से सुरक्षा और पका हुआ भोजन प्रदान किया, जिससे मस्तिष्क के विकास में काफी तेजी आई। सनातन दृष्टिकोण से, इन शरीरों के भीतर का जीव 'अग्नि' (बुद्धि) और 'क्रिया' (उद्देश्यपूर्ण कार्य) की शुरुआती चिंगारी का अनुभव कर रहा था। वे अब केवल जीवित नहीं रह रहे थे; वे अपने पर्यावरण को बदल रहे थे। यह युग दशावतार (जैसे वराह और नृसिंह) के मध्य चरणों को दर्शाता है, जो जंगली प्रकृति से आत्म-जागरूक चेतना की ओर दिव्य प्रगति को दर्शाता है।",
        color = GenealogyColors.EvoBrown,
        icon = Icons.Default.LocalFireDepartment
    ),
    BeingTypeModel(
        category = "🧬 Human Evolution (Extinct)",
        nameEn = "3. Advanced & Island Extinct Humans",
        nameHi = "३. उन्नत और विलुप्त द्वीप मानव",
        detailsEn = "Before Homo sapiens became the sole surviving human species, the Earth was shared with highly advanced relatives. The Middle Human species like Homo heidelbergensis and Homo antecessor paved the way for the famous Neanderthals and Denisovans. These advanced extinct humans possessed brains as large as ours, created complex tools, buried their dead, had distinct cultures, and likely possessed rudimentary language. Additionally, unique evolutionary branches occurred in isolated island environments, producing species like Homo floresiensis (often called 'hobbits' due to their small size), Homo naledi, and Homo luzonensis. Hindu cosmology fully embraces the concept of multiple parallel creations and localized physical variations. In the vast cycles of Srishti (Creation) and Pralaya (Dissolution), nature experiments with countless physical forms. All these highly evolved hominids eventually went extinct, leaving only Homo sapiens to carry the evolutionary torch forward.",
        detailsHi = "होमो सेपियन्स के एकमात्र जीवित मानव प्रजाति बनने से पहले, पृथ्वी को अत्यधिक उन्नत रिश्तेदारों के साथ साझा किया गया था। होमो हाइडेलबर्गेंसिस और होमो एंटेसेसर जैसी मध्य मानव प्रजातियों ने प्रसिद्ध निएंडरथल और डेनिसोवन का मार्ग प्रशस्त किया। इन उन्नत विलुप्त इंसानों के पास हमारे जितने बड़े दिमाग थे, उन्होंने जटिल उपकरण बनाए, अपने मृतकों को दफनाया, उनकी अलग संस्कृतियां थीं और संभवतः उनके पास प्रारंभिक भाषा थी। इसके अतिरिक्त, अलग-अलग द्वीप वातावरणों में अद्वितीय विकासवादी शाखाएं उत्पन्न हुईं, जिससे होमो फ्लोरेसेंसिस (जिन्हें अक्सर 'हॉबिट्स' कहा जाता है), होमो नलेडी और होमो लूज़ोनेंसिस जैसी प्रजातियां पैदा हुईं। हिंदू ब्रह्मांड विज्ञान कई समानांतर रचनाओं और स्थानीयकृत भौतिक विविधताओं की अवधारणा को पूरी तरह से स्वीकार करता है। सृष्टि और प्रलय के विशाल चक्रों में, प्रकृति अनगिनत भौतिक रूपों के साथ प्रयोग करती है। ये सभी अत्यधिक विकसित होमिनिड्स अंततः विलुप्त हो गए।",
        color = GenealogyColors.EvoBrown,
        icon = Icons.Default.GroupWork
    ),
    BeingTypeModel(
        category = "🧬 Human Evolution (Extinct)",
        nameEn = "4. Homo Sapiens & The Extinct Tree (Vedic Context)",
        nameHi = "४. होमो सेपियन्स और विलुप्त वंश वृक्ष",
        detailsEn = "Today, a profound and solitary fact remains: out of the sprawling, complex evolutionary tree of hominids, ONLY ONE human species exists today—Homo sapiens. All others—from Sahelanthropus to Australopithecus, to Homo habilis, Erectus, Neanderthals, and Denisovans—are entirely extinct. How does this scientific reality align with the Vedas? The Vedic texts describe the ultimate goal of the universe as the realization of 'Brahman' (Supreme Truth). To achieve this, the Jiva required a biological vessel with a sufficiently advanced nervous system, capable of deep philosophical inquiry, complex language (Sanskrit/Vak), and the capacity for Yoga. Nature refined this vessel over millions of years through the 84 Lakh Yonis. The extinct human branches were essential, developmental Yonis. Today, Homo sapiens stands alone at the apex of earthly evolution as the ultimate 'Karma Yoni'—the only species bearing the supreme responsibility of Dharma and the capability of attaining Moksha.",
        detailsHi = "आज, एक गहरा और एकांत तथ्य बना हुआ है: होमिनिड्स के विशाल, जटिल विकासवादी वृक्ष में से, आज केवल एक मानव प्रजाति मौजूद है—होमो सेपियन्स। अन्य सभी—साहेलेंथ्रोपस से लेकर ऑस्ट्रेलोपिथेकस, होमो हैबिलिस, इरेक्टस, निएंडरथल और डेनिसोवन तक—पूरी तरह से विलुप्त हो चुके हैं। यह वैज्ञानिक वास्तविकता वेदों के साथ कैसे मेल खाती है? वैदिक ग्रंथ ब्रह्मांड के अंतिम लक्ष्य को 'ब्रह्म' (परम सत्य) की प्राप्ति के रूप में वर्णित करते हैं। इसे प्राप्त करने के लिए, जीव को एक ऐसे जैविक शरीर की आवश्यकता थी जिसमें पर्याप्त रूप से उन्नत तंत्रिका तंत्र हो, जो गहन दार्शनिक जांच, जटिल भाषा (संस्कृत/वाक्) और योग की क्षमता रखता हो। प्रकृति ने 84 लाख योनियों के माध्यम से लाखों वर्षों में इस शरीर को परिष्कृत किया। विलुप्त मानव शाखाएं आवश्यक, विकासात्मक योनियां थीं। आज, होमो सेपियन्स अंतिम 'कर्म योनि' के रूप में सांसारिक विकास के शिखर पर अकेला खड़ा है।",
        color = GenealogyColors.EvoBrown,
        icon = Icons.Default.AccountTree
    ),
    // ==========================================
    // 🦕 ANCIENT / EXTINCT (The Primal Giants)
    // ==========================================
    BeingTypeModel(
        category = "🦕 Ancient / Extinct",
        nameEn = "Dinosaurs (Terrestrial, Avian, Aquatic)",
        nameHi = "डायनासोर (विशाल प्राचीन जीव)",
        detailsEn = "Dinosaurs, including massive non-flying terrestrial behemoths (like T-Rex), towering aquatic reptiles (Mosasaurs), and gigantic flying avians (Pterosaurs), ruled the Earth millions of years ago. A common question arises: Why are they not explicitly mentioned by name in Sanatana Dharma texts like the Vedas, Upanishads, or Puranas?\n\n" +
                "The answer lies in the fundamental purpose, scale, and language of these scriptures:\n\n" +
                "1. Spiritual, Not Zoological Manuals: The Vedas and Upanishads are texts of 'Brahma Vidya' (science of consciousness) focused on human Dharma, Karma, and Moksha. They are not meant to be exhaustive paleontological encyclopedias of every beast that ever walked the earth.\n" +
                "2. The Cosmic Timeline (Pralaya): Hindu cosmology operates on billions of years. Dinosaurs went extinct roughly 65 million years ago, which aligns with previous 'Manvantaras' (cosmic eras). The Puranas primarily record histories relevant to the current human civilization (Vaivasvata Manvantara). The asteroid impact that wiped out dinosaurs perfectly mirrors a minor 'Pralaya' (natural dissolution), clearing the stage for mammalian and human evolution.\n" +
                "3. Absence of the Word, Not the Creature: The word 'Dinosaur' was coined in 1842 from Greek roots meaning 'terrible lizard'. Ancient Sanskrit naturally wouldn't use this modern term. Instead, scriptures frequently describe colossal, terrifying creatures roaming the ancient Earth and oceans—using terms like 'Maha-Nagas' (giant reptilian serpents), 'Makaras' (massive hybrid beasts), and 'Timingilas' (ocean monsters capable of swallowing whales).\n" +
                "4. The 84 Lakh Yonis: In the Vedic framework, dinosaurs are not missing; they are perfectly accounted for within the 8.4 million species. They seamlessly fall under the broad categories of Jalchar (aquatic), Krimayo (creeping/reptilian), Pakshinam (avian), and Pashavah (beasts).\n\n" +
                "Ultimately, dinosaurs were simply temporary physical vessels for the Jiva (soul) during a specific, violent prehistoric era of Earth, fulfilling their karmic cycle before a cosmic reset.",
        detailsHi = "डायनासोर, जिनमें जमीन पर चलने वाले विशाल जीव (जैसे टी-रेक्स), पानी के भयानक सरीसृप (मोसासॉर) और उड़ने वाले विशाल पक्षी (टेरोसॉर) शामिल हैं, ने लाखों साल पहले पृथ्वी पर राज किया था। अक्सर एक सामान्य सवाल उठता है: सनातन धर्म के ग्रंथों (वेद, उपनिषद या पुराणों) में उनका नाम लेकर स्पष्ट उल्लेख क्यों नहीं है?\n\n" +
                "इसका उत्तर इन शास्त्रों के मूल उद्देश्य, समय-चक्र और भाषा में छिपा है:\n\n" +
                "१. आध्यात्मिक ग्रंथ, जीव विज्ञान नहीं: वेद और उपनिषद 'ब्रह्म विद्या' (चेतना विज्ञान) के ग्रंथ हैं जो मानव धर्म, कर्म और मोक्ष पर केंद्रित हैं। वे पृथ्वी पर रहने वाले हर जानवर का जीवाश्म रिकॉर्ड रखने के लिए नहीं लिखे गए थे।\n" +
                "२. लौकिक समयरेखा (प्रलय): हिंदू ब्रह्मांड विज्ञान अरबों वर्षों में काम करता है। डायनासोर लगभग 6.5 करोड़ साल पहले विलुप्त हो गए थे, जो पिछले 'मन्वंतरों' (लौकिक युगों) से पूरी तरह मेल खाता है। पुराण मुख्य रूप से वर्तमान मानव सभ्यता (वैवस्वत मन्वंतर) के लिए प्रासंगिक इतिहास दर्ज करते हैं। जिस उल्कापिंड ने डायनासोर को नष्ट किया, वह एक प्रकार का 'प्रलय' ही था, जिसने मानव विकास के लिए मंच तैयार किया।\n" +
                "३. शब्द का अभाव, जीव का नहीं: 'डायनासोर' शब्द 1842 में ग्रीक भाषा ('भयानक छिपकली') से गढ़ा गया था। इसलिए प्राचीन संस्कृत में यह आधुनिक शब्द नहीं है। इसके बजाय, पुराणों में अक्सर प्राचीन पृथ्वी और महासागरों में घूमने वाले विशालकाय, भयानक जीवों का वर्णन मिलता है—जैसे कि 'महा-नाग' (विशाल सरीसृप), 'मकर' (विशाल संकर जानवर), और 'तिमिंगिल' (व्हेल को निगलने वाले समुद्री राक्षस)।\n" +
                "४. ८४ लाख योनियां: वैदिक ढांचे में, डायनासोर गायब नहीं हैं; वे 84 लाख योनियों के अंतर्गत पूरी तरह से आते हैं। वे जलचर (जलीय), कृमयो (सरीसृप), पक्षिणाम (पक्षी) और पशवः (जानवर) की श्रेणियों में आते हैं।\n\n" +
                "अंततः, डायनासोर पृथ्वी के एक विशिष्ट प्रागैतिहासिक युग के दौरान जीव (आत्मा) के लिए केवल अस्थायी भौतिक शरीर थे, जिन्होंने लौकिक प्रलय (Cosmic Reset) से पहले अपना कर्म चक्र पूरा किया।",
        color = GenealogyColors.DinoBrown,
        icon = Icons.Default.Public
    ),

    // ==========================================
    // 🦅 SKY / AVIAN BEINGS (The Winged Forces)
    // ==========================================
    BeingTypeModel("🦅 Sky / Avian Beings", "Garuda (The Great Eagle)", "गरुड़",
        "Garuda is the undisputed King of all Birds and the mighty, eternal vehicle (Vahana) of Lord Vishnu. Born to Sage Kashyapa and Vinata, he is a colossal, radiant divine being possessing a golden body, a white face, and massive red wings that can block out the sun. Garuda embodies immense speed, martial prowess, and supreme devotion. He famously stole the Nectar of Immortality (Amrita) from heaven to free his mother from slavery. As the sworn, natural enemy of the entire Naga (serpent) race, his mere presence drives away venomous entities. He represents the soaring power of the Vedas and the triumph of the soul over earthly, creeping attachments.",
        "गरुड़ सभी पक्षियों के निर्विवाद राजा और भगवान विष्णु के शक्तिशाली, शाश्वत वाहन हैं। ऋषि कश्यप और विनता से जन्मे, वे एक विशाल, दीप्तिमान दिव्य प्राणी हैं जिनके पास एक सुनहरा शरीर, एक सफेद चेहरा और बड़े लाल पंख हैं जो सूरज को रोक सकते हैं। गरुड़ अपार गति, युद्ध कौशल और सर्वोच्च भक्ति का प्रतीक हैं। उन्होंने अपनी माँ को गुलामी से मुक्त करने के लिए स्वर्ग से अमरत्व का अमृत चुराया था। संपूर्ण नाग जाति के शाश्वत शत्रु के रूप में, उनकी मात्र उपस्थिति विषैली संस्थाओं को दूर भगाती है। वे वेदों की बढ़ती शक्ति और सांसारिक आसक्तियों पर आत्मा की जीत का प्रतिनिधित्व करते हैं।",
        Color(0xFFD84315), Icons.Default.Flight
    ),
    BeingTypeModel("🦅 Sky / Avian Beings", "Jatayu & Sampati", "जटायु और सम्पाती",
        "Jatayu and Sampati are two deeply revered, divine vulture-kings, the nephews of Garuda, and the sons of Aruna (the Sun's charioteer). Jatayu exemplifies the ultimate standard of selfless Dharma; he fearlessly fought the immensely powerful demon king Ravana to his very last breath in a valiant attempt to rescue Goddess Sita. Sampati, the elder brother, sacrificed his own wings to shield a young Jatayu from the scorching, lethal rays of the Sun during a childhood flight. Later, a wingless Sampati provided the crucial intelligence to Lord Hanuman's search party, pointing them towards Lanka. Together, these brothers represent absolute courage, brotherhood, and the willingness to sacrifice oneself for truth.",
        "जटायु और सम्पाती दो गहराई से पूजनीय, दिव्य गिद्ध-राजा हैं, गरुड़ के भतीजे और अरुण (सूर्य के सारथी) के पुत्र हैं। जटायु निस्वार्थ धर्म के अंतिम मानक का उदाहरण देते हैं; उन्होंने देवी सीता को बचाने के एक बहादुर प्रयास में अपनी आखिरी सांस तक राक्षस राजा रावण से निडर होकर लड़ाई लड़ी। सम्पाती, बड़े भाई ने बचपन की उड़ान के दौरान एक युवा जटायु को सूर्य की चिलचिलाती किरणों से बचाने के लिए अपने पंखों का बलिदान कर दिया। बाद में, एक पंखहीन सम्पाती ने भगवान हनुमान की खोज दल को महत्वपूर्ण जानकारी प्रदान की। साथ में, ये भाई पूर्ण साहस, भाईचारे और सत्य के लिए खुद को बलिदान करने की इच्छा का प्रतिनिधित्व करते हैं।",
        Color(0xFFA1887F), Icons.Default.Favorite
    ),
    BeingTypeModel("🦅 Sky / Avian Beings", "Hamsa (The Cosmic Swan)", "हंस",
        "The Hamsa is the sacred, highly exalted cosmic swan, serving as the majestic vehicle of Lord Brahma (the Creator) and Goddess Saraswati (the deity of wisdom). The Hamsa is revered for its purity, grace, and spiritual transcendence, floating gracefully on water without its feathers ever getting wet, symbolizing living in the world without being attached to it. Its most famous attribute is 'Neer-Ksheer Viveka'—the mythical ability to drink pure milk from a mixture of milk and water. This profound trait represents absolute spiritual discernment, the power of a highly evolved mind to perfectly separate eternal truth (reality) from illusion (Maya).",
        "हंस पवित्र, अत्यधिक उन्नत लौकिक हंस है, जो भगवान ब्रह्मा (निर्माता) और देवी सरस्वती (ज्ञान की देवता) के राजसी वाहन के रूप में कार्य करता है। हंस को उसकी पवित्रता, अनुग्रह और आध्यात्मिक पारगमन के लिए पूजा जाता है, जो अपने पंखों को गीला किए बिना पानी पर तैरता है, जो दुनिया में बिना जुड़े रहने का प्रतीक है। इसकी सबसे प्रसिद्ध विशेषता 'नीर-क्षीर विवेक' है - दूध और पानी के मिश्रण से शुद्ध दूध पीने की पौराणिक क्षमता। यह गहरा गुण पूर्ण आध्यात्मिक विवेक का प्रतिनिधित्व करता है, जो शाश्वत सत्य (वास्तविकता) को भ्रम (माया) से पूरी तरह से अलग करने के लिए एक अत्यधिक विकसित दिमाग की शक्ति है।",
        Color(0xFFE0E0E0), Icons.Default.Air
    ),
    BeingTypeModel("🦅 Sky / Avian Beings", "Mayura (The Celestial Peacock)", "मयूर",
        "The Mayura is the magnificent, iridescent celestial peacock, most famously serving as the chosen vehicle of Lord Kartikeya (Murugan), the fierce Commander-in-Chief of the Deva army. The peacock represents regal splendor, immense martial beauty, and fearlessness. In Hindu mythology, the peacock is the natural destroyer of poisonous serpents. Its ability to consume toxic snakes and supposedly convert their deadly venom into the brilliant, vibrant colors of its magnificent plumage symbolizes the transmutation of negativity, anger, and worldly toxins into spiritual wisdom, joy, and enlightenment. It dances wildly at the onset of rain, celebrating the arrival of life-giving storms.",
        "मयूर शानदार, इंद्रधनुषी दिव्य मोर है, जो मुख्य रूप से देव सेना के भयंकर कमांडर-इन-चीफ भगवान कार्तिकेय (मुरुगन) के चुने हुए वाहन के रूप में कार्य करता है। मोर शाही वैभव, अपार युद्ध सौंदर्य और निडरता का प्रतिनिधित्व करता है। हिंदू पौराणिक कथाओं में, मोर जहरीले सांपों का प्राकृतिक विनाशक है। जहरीले सांपों का सेवन करने और उनके घातक जहर को अपने शानदार पंखों के चमकीले रंगों में बदलने की इसकी क्षमता, नकारात्मकता और क्रोध को आध्यात्मिक ज्ञान और खुशी में बदलने का प्रतीक है। यह बारिश की शुरुआत में बेतहाशा नृत्य करता है, जीवन देने वाले तूफानों के आगमन का जश्न मनाता है।",
        Color(0xFF00ACC1), Icons.Default.Brush
    ),

    // ==========================================
    // 🌊 AQUATIC / COSMIC WATER (The Deep Forces)
    // ==========================================
    BeingTypeModel("🌊 Aquatic / Cosmic Water", "Matsya (The Giant Fish)", "मत्स्य",
        "Matsya is the momentous first Avatar of Lord Vishnu, manifesting as a colossal, golden, single-horned fish. He appeared at the end of the previous epoch to issue a dire warning to the pious King Manu about the impending 'Maha Pralaya' (the Great Cosmic Deluge) that would submerge the entire planet. Matsya instructed Manu to build a massive ark, gathering all species of plants, animals, and the Saptarishis. As the torrential floods consumed the earth, Matsya used the giant serpent Vasuki as a rope, tied to his golden horn, to safely tow the ark through the catastrophic waters. Matsya represents divine salvation, the preservation of Vedic knowledge, and the very origin of biological evolution from water.",
        "मत्स्य भगवान विष्णु का पहला अवतार है, जो एक विशाल, सुनहरी, एक सींग वाली मछली के रूप में प्रकट होता है। वे पिछले युग के अंत में पवित्र राजा मनु को आसन्न 'महा प्रलय' (महान लौकिक प्रलय) के बारे में गंभीर चेतावनी देने के लिए प्रकट हुए थे। मत्स्य ने मनु को पौधों, जानवरों और सप्तर्षियों की सभी प्रजातियों को इकट्ठा करते हुए एक विशाल नाव बनाने का निर्देश दिया। जैसे ही मूसलाधार बाढ़ ने पृथ्वी को भस्म कर दिया, मत्स्य ने अपने सुनहरे सींग से बंधे विशाल सर्प वासुकी को रस्सी के रूप में इस्तेमाल किया, ताकि विनाशकारी पानी के माध्यम से नाव को सुरक्षित रूप से खींचा जा सके। मत्स्य दिव्य उद्धार और पानी से जैविक विकास की उत्पत्ति का प्रतिनिधित्व करता है।",
        Color(0xFF00E5FF), Icons.Default.Waves
    ),
    BeingTypeModel("🌊 Aquatic / Cosmic Water", "Kurma (The Cosmic Tortoise)", "कूर्म",
        "Kurma is the majestic second Avatar of Lord Vishnu, taking the form of an unimaginably massive cosmic tortoise. During the legendary 'Samudra Manthan' (Churning of the Cosmic Ocean), the Devas and Asuras used Mount Mandara as a churning rod to extract the Nectar of Immortality. However, the heavy mountain began to sink disastrously into the soft ocean floor. Lord Vishnu instantly manifested as Kurma, diving to the very bottom of the cosmic ocean, and offered his vast, indestructible shell as the foundational pivot to support the mountain. Kurma signifies stability, immense endurance, the solid foundation required for spiritual churning, and the withdrawal of the senses from worldly chaos.",
        "कूर्म भगवान विष्णु का राजसी दूसरा अवतार है, जो एक अकल्पनीय रूप से विशाल लौकिक कछुए का रूप धारण करता है। पौराणिक 'समुद्र मंथन' के दौरान, देवताओं और असुरों ने अमरता का अमृत निकालने के लिए मंदार पर्वत का उपयोग मंथन छड़ी के रूप में किया। हालाँकि, भारी पहाड़ नरम समुद्र तल में विनाशकारी रूप से डूबने लगा। भगवान विष्णु तुरंत कूर्म के रूप में प्रकट हुए, लौकिक महासागर के बहुत नीचे गोता लगाते हुए, और पहाड़ को सहारा देने के लिए अपने विशाल, अविनाशी खोल को आधार के रूप में पेश किया। कूर्म स्थिरता, अपार धीरज और सांसारिक अराजकता से इंद्रियों की वापसी का प्रतीक है।",
        Color(0xFF827717), Icons.Default.Home
    ),
    BeingTypeModel("🌊 Aquatic / Cosmic Water", "Makara (The Sea Monster)", "मकर",
        "The Makara is a highly formidable, hybrid mythological sea creature of immense power. It is traditionally depicted with the gaping jaws of a crocodile, the strong trunk of an elephant, the scales of a giant fish, and a sweeping aquatic tail. The Makara serves as the majestic mount (Vahana) for Varuna, the God of the Oceans, and for Goddess Ganga, representing the purifying yet dangerously powerful force of river currents. In Hindu astrology, Makara corresponds to the zodiac sign of Capricorn. It acts as a fierce guardian of gateways to subterranean kingdoms and Hindu temples, symbolizing the raw, unpredictable, and untamed emotional energy inherent in deep waters.",
        "मकर अपार शक्ति का एक अत्यधिक दुर्जेय, संकर पौराणिक समुद्री प्राणी है। इसे पारंपरिक रूप से एक मगरमच्छ के जबड़े, एक हाथी की मजबूत सूंड, एक विशाल मछली के तराजू और एक विशाल जलीय पूंछ के साथ चित्रित किया जाता है। मकर महासागरों के देवता वरुण और देवी गंगा के राजसी वाहन (वाहन) के रूप में कार्य करता है, जो नदी की धाराओं की शुद्ध करने वाली लेकिन खतरनाक रूप से शक्तिशाली शक्ति का प्रतिनिधित्व करता है। हिंदू ज्योतिष में, मकर मकर राशि से मेल खाता है। यह हिंदू मंदिरों के प्रवेश द्वारों के भयंकर संरक्षक के रूप में कार्य करता है, जो गहरे पानी में निहित कच्ची, अप्रत्याशित ऊर्जा का प्रतीक है।",
        Color(0xFF009688), Icons.Default.Build
    ),
    BeingTypeModel("🌊 Aquatic / Cosmic Water", "Shesha (Ananta Shesha)", "शेष / अनंत",
        "Ananta Shesha is the supreme king of all Nagas and a primordial cosmic serpent of unparalleled magnitude. He resides in the eternal Ksheera Sagara (The Ocean of Milk). His massive, coiled body serves as the serene resting bed for Lord Vishnu, while his thousands of protective hoods fan out like a canopy over the Supreme Lord. Shesha literally means 'that which remains'—when the entire universe is destroyed during Maha Pralaya, Shesha remains completely unaffected in the cosmic waters. He holds all the planets and galaxies securely on his numerous heads. His incarnations, including Lord Lakshmana and Lord Balarama, represent perfect, unyielding service and support to the Divine.",
        "अनंत शेष सभी नागों के सर्वोच्च राजा और अद्वितीय परिमाण के आदिम लौकिक सर्प हैं। वे शाश्वत क्षीर सागर (दूध का महासागर) में निवास करते हैं। उनका विशाल, कुंडलित शरीर भगवान विष्णु के लिए शांत विश्राम बिस्तर के रूप में कार्य करता है, जबकि उनके हजारों सुरक्षात्मक फन सर्वोच्च भगवान के ऊपर एक छतरी की तरह फैलते हैं। शेष का शाब्दिक अर्थ है 'वह जो शेष रहता है' - जब महा प्रलय के दौरान पूरे ब्रह्मांड को नष्ट कर दिया जाता है, तो शेष लौकिक जल में पूरी तरह से अप्रभावित रहते हैं। वे सभी ग्रहों को अपने सिर पर सुरक्षित रखते हैं। उनके अवतार, भगवान लक्ष्मण और बलराम सहित, परमात्मा की पूर्ण सेवा का प्रतिनिधित्व करते हैं।",
        Color(0xFF673AB7), Icons.Default.Share
    ),
    BeingTypeModel("🌊 Aquatic / Cosmic Water", "Varuna (Lord of Waters)", "वरुण",
        "Lord Varuna is the majestic sovereign of the Cosmic Waters, encompassing all oceans, rivers, and the deep unknown. Before Indra's rise, Varuna was revered as the supreme deity of the ancient Vedic pantheon. He is the ultimate keeper of 'Rita' (the moral and cosmic order) and possesses a thousand eyes to witness all human actions. Riding upon the ferocious Makara, Varuna wields the Pasha (Noose) to bind those who speak falsehoods or break solemn oaths. Despite his strict adherence to justice, he is also the primary deity of forgiveness when approached with genuine repentance. He controls the rains in tandem with Indra, keeping the world nourished and spiritually pure.",
        "भगवान वरुण लौकिक जल के राजसी संप्रभु हैं, जिसमें सभी महासागर, नदियां और गहरे अज्ञात शामिल हैं। इंद्र के उदय से पहले, वरुण को प्राचीन वैदिक देवताओं के सर्वोच्च देवता के रूप में पूजा जाता था। वे 'ऋत' (नैतिक और लौकिक व्यवस्था) के अंतिम रक्षक हैं और सभी मानवीय कार्यों को देखने के लिए एक हजार आंखें रखते हैं। क्रूर मकर पर सवार होकर, वरुण झूठ बोलने वालों या गंभीर शपथ तोड़ने वालों को बांधने के लिए पाश धारण करते हैं। न्याय के प्रति उनके सख्त पालन के बावजूद, जब सच्चे पश्चाताप के साथ संपर्क किया जाता है तो वे क्षमा के प्राथमिक देवता भी हैं। वे इंद्र के साथ बारिश को नियंत्रित करते हैं।",
        Color(0xFF01579B), Icons.Default.Waves
    ),

    // ==========================================
    // 🌍 INTERMEDIATE / EARTHLY (The Moral Realm)
    // ==========================================
    BeingTypeModel("🌍 Intermediate / Earthly", "Manusya / Manava (Humans)", "मनुष्य / मानव",
        "Human beings represent the terrestrial, conscious life forms on Earth (Bhuloka). Descended from Manu, humans hold a uniquely privileged and critical position in the entire cosmic hierarchy. While Devas and Asuras exist in 'Bhoga Yonis' (experiencing the rewards or punishments of past deeds without free will), humans exist in the sole 'Karma Yoni'. This means humans alone possess the conscious free will to perform new actions, generate new karma, and alter their spiritual destiny. Bound by physical bodies and a short lifespan, humans must navigate Dharma, Artha, Kama, and ultimately Moksha. Through intense spiritual practice, a human can elevate their soul to become a Deva, or break the cycle of rebirth entirely.",
        "मनुष्य, पृथ्वी (भूलोक) पर स्थलीय, जागरूक जीवन रूपों का प्रतिनिधित्व करते हैं। मनु के वंशज, मनुष्य लौकिक पदानुक्रम में एक विशिष्ट रूप से विशेषाधिकार प्राप्त और महत्वपूर्ण स्थान रखते हैं। जबकि देवता और असुर 'भोग योनि' में मौजूद हैं, मनुष्य एकमात्र 'कर्म योनि' में मौजूद हैं। इसका मतलब है कि केवल मनुष्यों के पास नए कर्म करने और अपने आध्यात्मिक भाग्य को बदलने की स्वतंत्र इच्छा है। भौतिक शरीर और छोटे जीवनकाल से बंधे, मनुष्यों को धर्म, अर्थ, काम, और अंततः मोक्ष को नेविगेट करना चाहिए। गहन आध्यात्मिक अभ्यास के माध्यम से, एक इंसान अपनी आत्मा को देवता बनने के लिए ऊपर उठा सकता है, या पुनर्जन्म के चक्र को पूरी तरह से तोड़ सकता है।",
        GenealogyColors.HumanBrown, Icons.Default.Face
    ),
    BeingTypeModel("🌍 Intermediate / Earthly", "Pitru (The Ancestors)", "पितृ",
        "The Pitrus are the sacred, conscious souls of departed ancestors who dwell in the subtle, intermediate realm known as Pitru Loka, heavily governed by Lord Yama and Lord Aryaman. Unlike lost ghosts, the Pitrus are highly respected entities who actively watch over, bless, and protect their earthly descendants. Their continued peace and spiritual progression heavily depend on the 'Shraddha' (memorial rites) and 'Tarpan' (water offerings) performed by their living family members on Earth. If a family strictly upholds Dharma and offers timely respect, the Pitrus grant immense prosperity, healthy progeny, and harmony. When a soul's time in Pitru Loka is complete, they proceed to their next destined birth.",
        "पितृ दिवंगत पूर्वजों की पवित्र, जागरूक आत्माएं हैं जो पितृ लोक नामक सूक्ष्म, मध्यवर्ती क्षेत्र में निवास करती हैं, जो भगवान यम और भगवान अर्यमा द्वारा शासित है। खोए हुए भूतों के विपरीत, पितृ अत्यधिक सम्मानित संस्थाएं हैं जो अपने सांसारिक वंशजों की सक्रिय रूप से निगरानी, आशीर्वाद और रक्षा करते हैं। उनकी निरंतर शांति और आध्यात्मिक प्रगति पृथ्वी पर उनके जीवित परिवार के सदस्यों द्वारा किए गए 'श्राद्ध' और 'तर्पण' (जल प्रसाद) पर बहुत अधिक निर्भर करती है। यदि कोई परिवार धर्म का कड़ाई से पालन करता है, तो पितृ अपार समृद्धि, स्वस्थ संतान और सद्भाव प्रदान करते हैं। जब पितृ लोक में आत्मा का समय पूरा हो जाता है, तो वे अपने अगले जन्म के लिए आगे बढ़ते हैं।",
        Color(0xFF795548), Icons.Default.Group
    ),
    BeingTypeModel("🌍 Intermediate / Earthly", "Bhuta (Elemental Spirits)", "भूत",
        "While the term 'Bhuta' is commonly misused in modern times to simply mean 'ghost', in classical Vedic cosmology, Bhutas are actually elemental nature spirits intimately connected to the 'Pancha Mahabhuta' (the five great elements: Earth, Water, Fire, Air, and Space). They are the subtle forces that animate the physical environment. Lord Shiva is famously known as 'Bhutanatha' (Lord of the Bhutas), symbolizing his absolute mastery over all earthly elements and fringe spirits. They exist on a plane slightly out of phase with human perception, usually haunting specific natural locations, old trees, or crossroads. They are generally neutral but can be agitated if their natural habitats are disrespected or defiled.",
        "जबकि आधुनिक समय में 'भूत' शब्द का आमतौर पर अर्थ केवल डरावने प्रेत से लगाया जाता है, शास्त्रीय वैदिक ब्रह्मांड विज्ञान में, भूत वास्तव में 'पंच महाभूत' (पांच महान तत्व: पृथ्वी, जल, अग्नि, वायु और अंतरिक्ष) से घनिष्ठ रूप से जुड़े मौलिक प्रकृति की आत्माएं हैं। वे सूक्ष्म शक्तियां हैं जो भौतिक वातावरण को चेतन करती हैं। भगवान शिव को 'भूतनाथ' के रूप में जाना जाता है, जो सभी सांसारिक तत्वों पर उनकी पूर्ण महारत का प्रतीक है। वे मानव धारणा के साथ चरण से थोड़ा बाहर एक विमान पर मौजूद हैं, आमतौर पर विशिष्ट प्राकृतिक स्थानों या पुराने पेड़ों को परेशान करते हैं। वे आम तौर पर तटस्थ होते हैं लेकिन यदि उनके आवास का अपमान किया जाता है तो वे उत्तेजित हो सकते हैं।",
        Color(0xFF9E9E9E), Icons.Default.Cloud
    ),

    // ==========================================
    // 🌑 LOWER LAYER (Tamasic Entities)
    // ==========================================
    BeingTypeModel("🌑 Lower Layer", "Pishacha / Preta (Hungry Spirits)", "पिशाच / प्रेत",
        "Pishachas and Pretas form the lowest rung of supernatural entities, categorized strictly as malicious, highly tamasic ghouls and restless dark spirits. Pishachas are flesh-eating entities born from Krodha (Anger) that haunt cremation grounds, darkness, and thrive off human filth, fear, and negativity. Pretas are specifically 'hungry ghosts'—the deeply tormented souls of humans who died with extreme, unfulfilled earthly attachments (greed, lust) or whose proper funeral rites (Antyesti) were completely neglected. Pretas suffer endlessly from an insatiable, burning hunger and thirst that can never be quenched. They starkly represent the dire, horrifying spiritual consequences of living a life consumed entirely by gross materialism and ignorance.",
        "पिशाच और प्रेत अलौकिक संस्थाओं का सबसे निचला स्तर बनाते हैं, जिन्हें दुर्भावनापूर्ण, अत्यधिक तामसिक भूतों और बेचैन अंधेरी आत्माओं के रूप में वर्गीकृत किया जाता है। पिशाच क्रोध (क्रोध) से पैदा हुए मांस खाने वाले जीव हैं जो श्मशान घाटों को परेशान करते हैं और मानव भय और नकारात्मकता पर पनपते हैं। प्रेत विशेष रूप से 'भूखे भूत' हैं - उन मनुष्यों की गहराई से पीड़ित आत्माएं जिनकी अत्यधिक, अधूरी सांसारिक आसक्तियों के साथ मृत्यु हो गई थी या जिनके उचित अंतिम संस्कार की उपेक्षा की गई थी। प्रेत एक अतृप्त, जलती हुई भूख और प्यास से अंतहीन रूप से पीड़ित हैं। वे सकल भौतिकवाद और अज्ञानता से भस्म जीवन जीने के भयानक आध्यात्मिक परिणामों का प्रतिनिधित्व करते हैं।",
        GenealogyColors.GhostGrey, Icons.Default.Warning
    )
)

// --- C. MANUS (The 14 Rulers of Time) ---
private val manusList = listOf(
    ManuModel(1, "Svayambhuva", "स्वायम्भुव", "Past",
        "Svayambhuva is the first Manu, born directly from the mind of Lord Brahma to populate the newly created universe. He married Shatarupa, and from them, the first human lineages began, notably through their sons Priyavrata and Uttanapada (the father of the great devotee Dhruva). He is the legendary author of the 'Manu Smriti', establishing the original code of conduct, societal structure, and Dharma for humanity. During his reign, Lord Vishnu incarnated as Yajna (Sacrifice) to protect the world and establish the importance of selfless offerings. His era set the foundational cosmic blueprint for all subsequent ages, establishing the division of species and the rules of earthly administration.",
        "स्वायम्भुव पहले मनु हैं, जो नव निर्मित ब्रह्मांड को बसाने के लिए सीधे भगवान ब्रह्मा के मन से पैदा हुए थे। उन्होंने शतरूपा से विवाह किया, और उनसे पहले मानव वंश की शुरुआत हुई, विशेष रूप से उनके पुत्रों प्रियव्रत और उत्तानपाद (महान भक्त ध्रुव के पिता) के माध्यम से। वे 'मनु स्मृति' के पौराणिक लेखक हैं, जिन्होंने मानवता के लिए आचरण, सामाजिक संरचना और धर्म की मूल संहिता की स्थापना की। उनके शासनकाल के दौरान, भगवान विष्णु ने दुनिया की रक्षा करने और निस्वार्थ प्रसादों के महत्व को स्थापित करने के लिए यज्ञ (बलिदान) के रूप में अवतार लिया। उनके युग ने बाद के सभी युगों के लिए आधारभूत लौकिक खाका तैयार किया, प्रजातियों के विभाजन और सांसारिक प्रशासन के नियमों की स्थापना की।"
    ),
    ManuModel(2, "Svarocisha", "स्वारोचिष", "Past",
        "Svarocisha was the son of Agni (The Fire God), renowned for his immense radiance, fiery temperament, and strict adherence to cosmic law. During his Manvantara, the primary gods were known as the Tushitas, and the title of Indra was held by Rochana. This specific era saw the massive expansion of agricultural knowledge and the development of textiles and earthly comforts for the growing human population. Lord Vishnu appeared as the Avatar Vibhu to teach the world the path of renunciation and self-control. Legends state that Svarocisha focused heavily on the prosperity of household life (Grihastha Dharma) and ensuring that human civilization thrived materially while maintaining deep spiritual roots.",
        "स्वारोचिष अग्नि (अग्नि देव) के पुत्र थे, जो अपने अपार तेज, उग्र स्वभाव और लौकिक कानून के सख्त पालन के लिए प्रसिद्ध थे। उनके मन्वंतर के दौरान, प्राथमिक देवताओं को तुषित के रूप में जाना जाता था, और इंद्र की उपाधि रोचन के पास थी। इस विशिष्ट युग में कृषि ज्ञान का बड़े पैमाने पर विस्तार और बढ़ती मानव आबादी के लिए वस्त्रों और सांसारिक सुख-सुविधाओं का विकास देखा गया। भगवान विष्णु ने दुनिया को त्याग और आत्म-नियंत्रण का मार्ग सिखाने के लिए अवतार विभु के रूप में प्रकट हुए। किंवदंतियों का कहना है कि स्वारोचिष ने गृहस्थ जीवन की समृद्धि पर बहुत ध्यान केंद्रित किया और यह सुनिश्चित किया कि गहरी आध्यात्मिक जड़ों को बनाए रखते हुए मानव सभ्यता भौतिक रूप से पनपे।"
    ),
    ManuModel(3, "Uttama", "उत्तम", "Past",
        "Uttama was the illustrious son of King Priyavrata and Queen Suruchi. His reign was defined by an absolute, unwavering adherence to truth, but it was also a volatile time marked by the growing, bitter divide between the Devas (gods) and Asuras (demons). The Indra of this era was Satyajit, and the ruling deities were the Satyas, Vedas, and Bhadras. Lord Vishnu incarnated as Satyasena specifically to eliminate wicked Yakshas and Rakshasas who were terrorizing the innocent realms. Uttama’s life and governance taught the ultimate lesson that a ruler must treat all subjects equally and dispense unbiased justice, regardless of their origin. It was an era of establishing firm political and moral boundaries.",
        "उत्तम राजा प्रियव्रत और रानी सुरुचि के शानदार पुत्र थे। उनका शासनकाल सत्य के प्रति पूर्ण, अटूट पालन द्वारा परिभाषित किया गया था, लेकिन यह देवताओं और असुरों के बीच बढ़ती, कड़वी खाई द्वारा चिह्नित एक अस्थिर समय भी था। इस युग के इंद्र सत्यजीत थे, और शासक देवता सत्य, वेद और भद्र थे। भगवान विष्णु ने विशेष रूप से निर्दोष लोकों को आतंकित करने वाले दुष्ट यक्षों और राक्षसों को खत्म करने के लिए सत्यसेन के रूप में अवतार लिया। उत्तम के जीवन और शासन ने यह अंतिम सबक सिखाया कि एक शासक को सभी प्रजा के साथ समान व्यवहार करना चाहिए और उनकी उत्पत्ति की परवाह किए बिना निष्पक्ष न्याय करना चाहिए। यह दृढ़ राजनीतिक और नैतिक सीमाएं स्थापित करने का युग था।"
    ),
    ManuModel(4, "Tamasa", "तामस", "Past",
        "Tamasa, the brother of Uttama, ruled the fourth Manvantara, an era historically celebrated for the profound event of 'Gajendra Moksha' (The Liberation of the Elephant King). When the great devotee elephant Gajendra was caught in a death grip by an ancient crocodile, Lord Vishnu incarnated as Hari, riding upon Garuda, to save him. This era emphasized that pure devotion (Bhakti) and total surrender are vastly superior to rigid rituals or physical strength. The Indra of this period was Trishikha. Tamasa represents the crucial cosmic turning point where the path of loving devotion began to supersede the strict, mechanical ritualistic practices of the earlier ages, bringing grace to both humans and animals.",
        "उत्तम के भाई तामस ने चौथे मन्वंतर पर शासन किया, यह एक ऐसा युग था जो ऐतिहासिक रूप से 'गजेंद्र मोक्ष' की गहन घटना के लिए मनाया जाता था। जब महान भक्त हाथी गजेंद्र को एक प्राचीन मगरमच्छ ने मौत की पकड़ में पकड़ लिया था, तो भगवान विष्णु ने उसे बचाने के लिए गरुड़ पर सवार होकर हरि के रूप में अवतार लिया। इस युग ने इस बात पर जोर दिया कि शुद्ध भक्ति और पूर्ण समर्पण कठोर अनुष्ठानों या शारीरिक शक्ति से काफी श्रेष्ठ हैं। इस काल के इंद्र त्रिशिख थे। तामस उस महत्वपूर्ण लौकिक मोड़ का प्रतिनिधित्व करते हैं जहां प्रेमपूर्ण भक्ति का मार्ग पहले के युगों की सख्त, यांत्रिक अनुष्ठानिक प्रथाओं का स्थान लेने लगा, जिससे मनुष्यों और जानवरों दोनों को कृपा मिली।"
    ),
    ManuModel(5, "Raivata", "रैवत", "Past",
        "Raivata was the twin brother of Tamasa. His epoch is highly credited with major advancements in cosmic astronomy, the ordering of the stars, and the precise calculation of time. At the earnest request of Goddess Lakshmi, Lord Vishnu established the spiritual planet of Vaikuntha within the material universe so that earthly devotees could glimpse the divine abode. The Indra was Vibhu, and the Avatar of Vishnu was Vaikuntha himself, manifesting to demonstrate the perfect structure of the divine realms. This era was characterized by a deep, meditative study of the celestial bodies, ensuring the perfect synchronization of earthly time (Karma) with cosmic time (Kala).",
        "रैवत तामस के जुड़वां भाई थे। उनके युग को ब्रह्मांडीय खगोल विज्ञान, सितारों की व्यवस्था और समय की सटीक गणना में बड़ी प्रगति का श्रेय दिया जाता है। देवी लक्ष्मी के हार्दिक अनुरोध पर, भगवान विष्णु ने भौतिक ब्रह्मांड के भीतर वैकुंठ के आध्यात्मिक ग्रह की स्थापना की ताकि सांसारिक भक्त दिव्य निवास की झलक पा सकें। इंद्र विभु थे, और विष्णु के अवतार स्वयं वैकुंठ थे, जो दिव्य लोकों की सही संरचना को प्रदर्शित करने के लिए प्रकट हुए थे। इस युग की विशेषता खगोलीय पिंडों का गहरा, ध्यानपूर्ण अध्ययन था, जो लौकिक समय (काल) के साथ सांसारिक समय (कर्म) का सही तालमेल सुनिश्चित करता था।"
    ),
    ManuModel(6, "Chakshusha", "चाक्षुष", "Past",
        "Chakshusha, the son of Sage Chakshu, presided over what is arguably the most dynamic and chaotic Manvantara in the past. His reign hosted the epic 'Samudra Manthan' (The Great Churning of the Cosmic Ocean). This monumental event required Devas and Asuras to collaborate, ultimately producing the Nectar of Immortality (Amrita), the deadly poison Halahala, and the emergence of Goddess Lakshmi. Lord Vishnu took the form of the Kurma (Tortoise) Avatar to support Mount Mandara during the churning, and the Ajita Avatar to assist the exhausted gods. The Indra was Mantradruma. This era permanently defined the hierarchy of the universe, granting conditional immortality to the Devas.",
        "ऋषि चक्षु के पुत्र चाक्षुष ने अतीत में सबसे अधिक गतिशील और अराजक मन्वंतर की अध्यक्षता की। उनके शासनकाल ने महाकाव्य 'समुद्र मंथन' की मेजबानी की। इस स्मारकीय घटना के लिए देवताओं और असुरों को सहयोग करने की आवश्यकता थी, अंततः अमरता का अमृत, घातक विष हलाहल और देवी लक्ष्मी का उदय हुआ। भगवान विष्णु ने मंथन के दौरान मंदार पर्वत को सहारा देने के लिए कूर्म (कछुआ) अवतार का रूप लिया, और थके हुए देवताओं की सहायता के लिए अजित अवतार लिया। इंद्र मंत्रद्रुम थे। इस युग ने ब्रह्मांड के पदानुक्रम को स्थायी रूप से परिभाषित किया, जिससे देवताओं को सशर्त अमरता मिली।"
    ),
    ManuModel(7, "Vaivasvata", "वैवस्वत", "Present",
        "We are currently living in the 7th Manvantara, ruled by Vaivasvata Manu (Shraddhadeva), the son of Vivasvan (The Sun God) and Sanjana. He is the famous survivor of the Great Cosmic Deluge (Pralaya), having been warned and saved by Lord Vishnu in the Matsya (Fish) Avatar, who guided his massive boat (the Ark) safely through the apocalyptic floodwaters. He is the direct progenitor of the current human race. The illustrious Solar Dynasty (Ikshvaku Vamsha, which includes Lord Rama) and the Lunar Dynasty (Chandra Vamsha, which includes Lord Krishna) both descend directly from his children. The events of the Ramayana and Mahabharata took place during his ongoing reign. The current Indra is Purandara.",
        "हम वर्तमान में विवस्वान (सूर्य देव) और संजना के पुत्र वैवस्वत मनु (श्राद्धदेव) द्वारा शासित 7वें मन्वंतर में रह रहे हैं। वे महान लौकिक प्रलय के प्रसिद्ध उत्तरजीवी हैं, जिन्हें भगवान विष्णु ने मत्स्य (मछली) अवतार में चेतावनी दी थी और बचाया था, जिन्होंने उनकी विशाल नाव का सुरक्षित रूप से मार्गदर्शन किया था। वे वर्तमान मानव जाति के प्रत्यक्ष पूर्वज हैं। शानदार सूर्य वंश (इक्ष्वाकु वंश, जिसमें भगवान राम शामिल हैं) और चंद्र वंश (जिसमें भगवान कृष्ण शामिल हैं) दोनों सीधे उनके बच्चों से आते हैं। रामायण और महाभारत की घटनाएं उनके चल रहे शासनकाल के दौरान हुईं। वर्तमान इंद्र पुरंदर हैं।"
    ),
    ManuModel(8, "Savarni", "सावर्णि", "Future",
        "Savarni Manu is the son of Surya (The Sun) and Chhaya (The Shadow), making him the half-brother of Shani (Saturn) and Yama (God of Death). In this upcoming future era, the righteous Asura King Mahabali (currently waiting patiently in the subterranean realm of Sutala) will be rewarded for his supreme devotion to the Vamana Avatar by being crowned as the new Indra. The seven immortals (Chiranjeevis), including Ashwatthama, Parashurama, Kripacharya, and Vyasa, will ascend to the prestigious position of the Saptarishis. Lord Vishnu will incarnate as Sarvabhauma. This era represents the ultimate cosmic triumph of patience, showing that unwavering devotion guarantees the highest celestial rewards.",
        "सावर्णि मनु सूर्य और छाया के पुत्र हैं, जो उन्हें शनि और यम (मृत्यु के देवता) का सौतेला भाई बनाता है। इस आगामी भविष्य के युग में, धर्मी असुर राजा महाबली को वामन अवतार के प्रति उनकी सर्वोच्च भक्ति के लिए नए इंद्र के रूप में ताज पहनाकर पुरस्कृत किया जाएगा। अश्वत्थामा, परशुराम, कृपाचार्य और व्यास सहित सात अमर (चिरंजीवी) सप्तर्षियों के प्रतिष्ठित पद पर आसीन होंगे। भगवान विष्णु सार्वभौम के रूप में अवतार लेंगे। यह युग धैर्य की अंतिम लौकिक जीत का प्रतिनिधित्व करता है, यह दर्शाता है कि अटूट भक्ति उच्चतम खगोलीय पुरस्कारों की गारंटी देती है।"
    ),
    ManuModel(9, "Daksha-Savarni", "दक्ष-सावर्णि", "Future",
        "Daksha-Savarni is the son of Varuna (The God of Cosmic Waters). His future Manvantara is prophesied to be a period of immense mental power and unparalleled scientific and mystical advancement, where physical boundaries will be effortlessly transcended by psychic abilities. The title of Indra will be held by Adbhuta. Lord Vishnu will incarnate as Rishabha to teach the ultimate path of detachment and self-realization to a highly advanced society that might become too dangerously attached to its own magical powers. The strict distinction between the material and spiritual worlds will blur, and Dharma will be upheld purely through internalized wisdom rather than external rituals.",
        "दक्ष-सावर्णि वरुण (लौकिक जल के देवता) के पुत्र हैं। उनके भविष्य के मन्वंतर की अपार मानसिक शक्ति और अद्वितीय वैज्ञानिक और रहस्यमय प्रगति की अवधि होने की भविष्यवाणी की गई है, जहां मानसिक क्षमताओं द्वारा भौतिक सीमाओं को आसानी से पार कर लिया जाएगा। इंद्र की उपाधि अद्भुत के पास होगी। भगवान विष्णु ऋषभ के रूप में उस अत्यधिक उन्नत समाज को वैराग्य और आत्म-साक्षात्कार का अंतिम मार्ग सिखाने के लिए अवतार लेंगे जो अपनी जादुई शक्तियों से बहुत अधिक जुड़ सकता है। भौतिक और आध्यात्मिक दुनिया के बीच का सख्त अंतर धुंधला हो जाएगा, और धर्म को बाहरी अनुष्ठानों के बजाय विशुद्ध रूप से आंतरिक ज्ञान के माध्यम से कायम रखा जाएगा।"
    ),
    ManuModel(10, "Brahma-Savarni", "ब्रह्म-सावर्णि", "Future",
        "Brahma-Savarni is the son of Upashloka. This tenth era is predicted to be a utopian time of supreme peace, harmony, and high spiritual learning. It is said that the Vedas will be chanted continuously by the entire population, naturally resonating through the ether without effort. The Indra of this age will be Shambhu. Lord Vishnu will appear as the Avatar Vishvaksena to effortlessly maintain the absolute purity of the worlds. There will be no wars, jealousy, or poverty, and destructive weapons will become entirely obsolete. Humanity will exist in a state of semi-divine consciousness, living in perfect, unbroken harmony with cosmic laws.",
        "ब्रह्म-सावर्णि उपश्लोक के पुत्र हैं। इस दसवें युग के सर्वोच्च शांति, सद्भाव और उच्च आध्यात्मिक शिक्षा का एक आदर्श समय होने की भविष्यवाणी की गई है। ऐसा कहा जाता है कि पूरी आबादी द्वारा वेदों का निरंतर जाप किया जाएगा, जो बिना किसी प्रयास के ईथर के माध्यम से गूंजेंगे। इस युग के इंद्र शंभू होंगे। भगवान विष्णु लोकों की पूर्ण पवित्रता को बनाए रखने के लिए अवतार विष्वक्सेन के रूप में प्रकट होंगे। कोई युद्ध, ईर्ष्या या गरीबी नहीं होगी, और विनाशकारी हथियार पूरी तरह से अप्रचलित हो जाएंगे। मानवता ब्रह्मांडीय नियमों के साथ पूर्ण, अटूट सद्भाव में रहते हुए, अर्ध-दिव्य चेतना की स्थिति में मौजूद रहेगी।"
    ),
    ManuModel(11, "Dharma-Savarni", "धर्म-सावर्णि", "Future",
        "Dharma-Savarni is self-manifested (Svayambhu) and represents the absolute, flawless restoration of cosmic righteousness. In this eleventh era, Dharma will stand firmly on all four of its legs: Truth (Satya), Austerity (Tapas), Cleanliness (Shaucha), and Compassion (Daya). It is described as an era where temples, ashrams, and places of worship will manifest naturally from the earth without requiring human labor. The Indra will be Vaidhrita. Lord Vishnu will incarnate as Dharmasetu ('The Bridge of Dharma') to protect the interconnected worlds. It serves as a true 'Golden Age' (Satya Yuga equivalent) within the larger cycle, offering a long respite from any cosmic degradation.",
        "धर्म-सावर्णि स्वयंभू हैं और लौकिक धार्मिकता की पूर्ण, निर्दोष बहाली का प्रतिनिधित्व करते हैं। इस ग्यारहवें युग में, धर्म अपने चारों चरणों: सत्य, तपस्या, स्वच्छता और करुणा पर मजबूती से खड़ा होगा। इसे एक ऐसे युग के रूप में वर्णित किया गया है जहां मंदिर, आश्रम और पूजा स्थल मानव श्रम की आवश्यकता के बिना स्वाभाविक रूप से पृथ्वी से प्रकट होंगे। इंद्र वैधृत होंगे। भगवान विष्णु परस्पर जुड़े लोकों की रक्षा के लिए धर्मसेतु ('धर्म का पुल') के रूप में अवतार लेंगे। यह बड़े चक्र के भीतर एक सच्चे 'स्वर्ण युग' के रूप में कार्य करता है, जो किसी भी लौकिक पतन से लंबी राहत प्रदान करता है।"
    ),
    ManuModel(12, "Rudra-Savarni", "रुद्र-सावर्णि", "Future",
        "Rudra-Savarni is the powerful son of Lord Rudra (Shiva). His impending reign will be heavily marked by intense asceticism, severe yogic practices, and a direct, palpable connection with the transformative and regenerative forces of Shiva. The physical geography and atmosphere of the earth will change drastically as the planet prepares for the final phases of the Kalpa. The Indra of this period will be Ritudhama. Lord Vishnu will incarnate as Svadhama. The human population will possess fierce mental determination and immense spiritual fire (Tapas), focusing entirely on absolute liberation (Moksha) rather than any form of material enjoyment or earthly expansion.",
        "रुद्र-सावर्णि भगवान रुद्र (शिव) के शक्तिशाली पुत्र हैं। उनके आसन्न शासनकाल को गहन तपस्या, कठोर योग प्रथाओं और शिव की परिवर्तनकारी और पुनर्योजी शक्तियों के साथ एक सीधा संबंध द्वारा चिह्नित किया जाएगा। पृथ्वी का भौतिक भूगोल और वायुमंडल काफी बदल जाएगा क्योंकि ग्रह कल्प के अंतिम चरणों की तैयारी कर रहा है। इस काल के इंद्र ऋतुधामा होंगे। भगवान विष्णु स्वधामा के रूप में अवतार लेंगे। मानव आबादी के पास भयंकर मानसिक दृढ़ संकल्प और अपार आध्यात्मिक अग्नि (तप) होगी, जो भौतिक आनंद के बजाय पूर्ण मुक्ति (मोक्ष) पर पूरी तरह से ध्यान केंद्रित करेगी।"
    ),
    ManuModel(13, "Deva-Savarni", "देव-सावर्णि", "Future",
        "Deva-Savarni (also known as Raucya) is the son of Sage Satyasaha. This thirteenth epoch is described as a deeply mystic era where the veil between the physical realm and the astral/heavenly worlds becomes incredibly thin. Humans will naturally possess the eight great Siddhis (supernatural powers), such as telepathy, levitation, and the ability to manifest objects at will. The Indra will be Divaspati. Lord Vishnu will incarnate as Yogeshwara (The Lord of Yoga) to teach the final, highest principles of cosmic union with the divine. It is the penultimate stage of the Kalpa, where life becomes highly ethereal and largely independent of gross physical matter.",
        "देव-सावर्णि (जिन्हें रौच्य भी कहा जाता है) ऋषि सत्यसह के पुत्र हैं। इस तेरहवें युग को एक गहरे रहस्यमय युग के रूप में वर्णित किया गया है जहाँ भौतिक क्षेत्र और सूक्ष्म/स्वर्गीय लोकों के बीच का पर्दा अविश्वसनीय रूप से पतला हो जाता है। मनुष्यों के पास स्वाभाविक रूप से आठ महान सिद्धियाँ (अलौकिक शक्तियाँ) होंगी, जैसे टेलीपैथी, और अपनी इच्छानुसार वस्तुओं को प्रकट करने की क्षमता। इंद्र दिवस्पति होंगे। भगवान विष्णु परमात्मा के साथ लौकिक मिलन के अंतिम, उच्चतम सिद्धांतों को सिखाने के लिए योगेश्वर (योग के भगवान) के रूप में अवतार लेंगे। यह कल्प का अंतिम चरण है, जहाँ जीवन अत्यधिक ईथर बन जाता है।"
    ),
    ManuModel(14, "Indra-Savarni", "इन्द्र-सावर्णि", "Future",
        "Indra-Savarni (also known as Bhautya) is the 14th and absolute final Manu of the current Day of Brahma. He oversees the solemn 'Twilight of the Kalpa', the period marking the gradual winding down and dissolution of the entire universe before Lord Brahma goes to sleep (Maha Pralaya). The final Indra will be Shuchi. Lord Vishnu will incarnate as Brihadbhanu to grant sweeping final liberation to all remaining pure souls and to safely store the unmanifested seeds of creation for the next cosmic cycle. The activity of the universe slows to a halt, and deep, silent meditation becomes the natural state of all existing beings as the cosmic day concludes.",
        "इन्द्र-सावर्णि (जिन्हें भौत्य भी कहा जाता है) ब्रह्मा के वर्तमान दिन के 14वें और पूर्ण अंतिम मनु हैं। वे 'कल्प की सांझ' की देखरेख करते हैं, यह अवधि भगवान ब्रह्मा के सोने (महा प्रलय) से पहले पूरे ब्रह्मांड के धीरे-धीरे बंद होने और विघटन को चिह्नित करती है। अंतिम इंद्र शुचि होंगे। भगवान विष्णु सभी शेष शुद्ध आत्माओं को अंतिम मुक्ति प्रदान करने और अगले लौकिक चक्र के लिए सृजन के अव्यक्त बीजों को सुरक्षित रूप से संग्रहीत करने के लिए बृहद्भानु के रूप में अवतार लेंगे। ब्रह्मांड की गतिविधि रुक जाती है, और गहरा ध्यान सभी मौजूदा प्राणियों की प्राकृतिक अवस्था बन जाता है।"
    )
)

// --- D. LOKAPALAS (Guardians of the Directions / Ashta Dikpalas) ---
private val lokapalasList = listOf(
    LokapalaModel("East (Purva)", "Indra", "इन्द्र", "Airavata (White Elephant)",
        "Lord Indra is the sovereign King of the Devas and the chief guardian of the Eastern direction. He is the dynamic deity of rain, thunder, storms, and the flow of rivers, ensuring the fertility and nourishment of the Earth. He wields the invincible Vajra (Thunderbolt), crafted from the ultimate sacrifice of Sage Dadhichi's bones, which he used to slay the drought-demon Vritra. He rides the majestic, four-tusked white elephant, Airavata, and resides in the golden city of Amaravati. As the ruler of Swarga, he represents the active, ruling power (Kshatriya Dharma) and the strength of the mind, constantly defending the heavens from Asura invasions.",
        "भगवान इंद्र देवताओं के संप्रभु राजा और पूर्व दिशा के मुख्य संरक्षक हैं। वे बारिश, गड़गड़ाहट, तूफान और नदियों के प्रवाह के गतिशील देवता हैं, जो पृथ्वी की उर्वरता और पोषण सुनिश्चित करते हैं। वे अजेय वज्र धारण करते हैं, जिसे ऋषि दधीचि की हड्डियों के अंतिम बलिदान से तैयार किया गया था, जिसका उपयोग उन्होंने सूखा-राक्षस वृत्र को मारने के लिए किया था। वे राजसी, चार दांतों वाले सफेद हाथी, ऐरावत की सवारी करते हैं, और अमरावती के सुनहरे शहर में रहते हैं। स्वर्ग के शासक के रूप में, वे सक्रिय, शासक शक्ति और मन की शक्ति का प्रतिनिधित्व करते हैं, जो लगातार असुरों के आक्रमणों से स्वर्ग की रक्षा करते हैं।"
    ),
    LokapalaModel("South-East (Agneya)", "Agni", "अग्नि", "Ram (Male Sheep)",
        "Agni is the supreme God of Fire and the designated guardian of the South-East. He is the indispensable mediator between humanity and the divine, carrying all sacrificial offerings (Havis) directly to the respective deities in heaven. He is depicted as ever-young, vibrant, and purifying, possessing two faces, three legs, and seven tongues of flame. His vehicle is a fast and aggressive Ram, symbolizing the impulsive, spreading force of fire. Residing in the city of Tejobati, Agni is the eternal witness (Sakshi) to all sacred vows, especially marriages. He represents the brilliant light of knowledge, the spark of life, and the ultimate transformation of matter.",
        "अग्नि आग के सर्वोच्च देवता और दक्षिण-पूर्व के नामित संरक्षक हैं। वे मानवता और परमात्मा के बीच अपरिहार्य मध्यस्थ हैं, जो सभी यज्ञ प्रसादों (हवि) को सीधे स्वर्ग में संबंधित देवताओं तक ले जाते हैं। उन्हें हमेशा युवा, जीवंत और शुद्ध करने वाले के रूप में चित्रित किया जाता है, जिनके दो चेहरे, तीन पैर और लौ की सात जीभ हैं। उनका वाहन एक तेज और आक्रामक मेढ़ा है, जो आग की आवेगी, फैलने वाली शक्ति का प्रतीक है। तेजोवती शहर में रहने वाले, अग्नि सभी पवित्र व्रतों, विशेष रूप से विवाह के शाश्वत साक्षी हैं। वे ज्ञान के शानदार प्रकाश, जीवन की चिंगारी और पदार्थ के अंतिम परिवर्तन का प्रतिनिधित्व करते हैं।"
    ),
    LokapalaModel("South (Dakshina)", "Yama", "यम", "Paundraka (Black Buffalo)",
        "Yama is the formidable Lord of Death and the guardian of the Southern direction, which is traditionally associated with the ancestors (Pitrs). As Dharma-raja, he is the supreme, unbiased judge of all souls, dispensing justice based purely on the exact record of their earthly Karma, maintained by his scribe Chitragupta. He holds a Danda (Staff of Punishment) and a Pasha (Noose) used to extract the soul at the appointed time of death. He rides a massive, dark buffalo named Paundraka. Despite his fearsome reputation, Yama is highly respected as the embodiment of perfect righteousness, discipline, and the inescapable truth of mortality.",
        "यम मृत्यु के दुर्जेय स्वामी और दक्षिण दिशा के संरक्षक हैं, जो पारंपरिक रूप से पूर्वजों (पितरों) से जुड़ी है। धर्म-राज के रूप में, वे सभी आत्माओं के सर्वोच्च, निष्पक्ष न्यायाधीश हैं, जो विशुद्ध रूप से उनके सांसारिक कर्म के सटीक रिकॉर्ड के आधार पर न्याय करते हैं, जिसे उनके मुंशी चित्रगुप्त द्वारा बनाए रखा जाता है। वे मौत के नियत समय पर आत्मा को निकालने के लिए एक दंड (सजा का डंडा) और एक पाश रखते हैं। वे पॉण्ड्रक नामक एक विशाल, काले भैंस की सवारी करते हैं। अपनी भयानक प्रतिष्ठा के बावजूद, यम को पूर्ण धार्मिकता, अनुशासन और मृत्यु दर के अपरिहार्य सत्य के अवतार के रूप में अत्यधिक सम्मानित किया जाता है।"
    ),
    LokapalaModel("South-West (Nairritya)", "Nirrti", "निऋति", "Nara (Man / Corpse)",
        "Nirrti is the dark and mysterious deity presiding over the South-West direction. Representing the unavoidable forces of decay, dissolution, sorrow, and entropy, Nirrti is the necessary destructive counterpart to creation. Often depicted as a fierce goddess (Alakshmi) or an imposing Rakshasa, this deity commands the energies that break down the old to make way for the new. The vehicle of Nirrti is a man or a corpse, deeply symbolizing the absolute domination of time over mortal life. In traditional Vastu Shastra, this direction is kept heavy and enclosed to block negative forces, but spiritually, Nirrti protects the cosmos by absorbing corruption.",
        "निऋति दक्षिण-पश्चिम दिशा की अध्यक्षता करने वाले अंधेरे और रहस्यमय देवता हैं। क्षय, विघटन, दुःख और एन्ट्रापी की अपरिहार्य शक्तियों का प्रतिनिधित्व करते हुए, निऋति सृजन के लिए आवश्यक विनाशकारी समकक्ष हैं। अक्सर एक भयंकर देवी (अलक्ष्मी) या एक आकर्षक राक्षस के रूप में चित्रित, यह देवता उन ऊर्जाओं को नियंत्रित करता है जो नए के लिए रास्ता बनाने के लिए पुराने को तोड़ देते हैं। निऋति का वाहन एक आदमी या एक लाश है, जो नश्वर जीवन पर समय के पूर्ण प्रभुत्व का गहराई से प्रतीक है। पारंपरिक वास्तु शास्त्र में, इस दिशा को नकारात्मक शक्तियों को रोकने के लिए भारी और बंद रखा जाता है।"
    ),
    LokapalaModel("West (Paschima)", "Varuna", "वरुण", "Makara (Sea Monster)",
        "Varuna is the majestic Lord of the Cosmic Waters, the oceans, and the guardian of the Western direction. Before the rise of Indra, Varuna was considered the supreme deity of the Vedic pantheon, the strict enforcer of 'Rita' (the moral and cosmic order). He possesses a thousand eyes, watching over all human oaths, contracts, and deeds. He wields a mystical Pasha (Noose) to bind those who speak falsehoods or break their promises. His mount is the Makara, a mythical aquatic creature. Residing in the underwater city of Shraddhavati, Varuna represents the unfathomable depths of wisdom, truth, and is the ultimate deity of forgiveness.",
        "वरुण लौकिक जल, महासागरों के राजसी स्वामी और पश्चिम दिशा के संरक्षक हैं। इंद्र के उदय से पहले, वरुण को प्राचीन वैदिक देवताओं के सर्वोच्च देवता माना जाता था, 'ऋत' (नैतिक और लौकिक व्यवस्था) का सख्त प्रवर्तक। उनके पास एक हजार आंखें हैं, जो सभी मानवीय शपथ, अनुबंध और कर्मों पर नजर रखती हैं। वे झूठ बोलने वालों या अपने वादे तोड़ने वालों को बांधने के लिए एक रहस्यमय पाश धारण करते हैं। उनका वाहन मकर, एक पौराणिक जलीय प्राणी है। पानी के नीचे के शहर श्रद्धावती में रहने वाले, वरुण ज्ञान, सत्य की अथाह गहराई का प्रतिनिधित्व करते हैं, और क्षमा के अंतिम देवता हैं।"
    ),
    LokapalaModel("North-West (Vayavya)", "Vayu", "वायु", "Antelope (Deer)",
        "Vayu is the powerful Lord of the Wind and the guardian of the North-West. He is the physical manifestation of 'Prana', the vital life-breath that sustains all living entities in the universe. Known as 'Sada-gati' (The Ever-Moving), he is incredibly swift, formless, and cannot be captured. He carries a divine flag that dictates the flow of the winds. His vehicle is a lightning-fast antelope, perfectly symbolizing untamed speed and agility. Vayu is famous as the spiritual father of two of the greatest epic warriors: Hanuman and Bhima. He represents the restless human mind, the invisible life force, and the carrier of divine fragrances.",
        "वायु पवन के शक्तिशाली स्वामी और उत्तर-पश्चिम के संरक्षक हैं। वे 'प्राण' की भौतिक अभिव्यक्ति हैं, जो ब्रह्मांड में सभी जीवित संस्थाओं को बनाए रखने वाली महत्वपूर्ण जीवन-सांस है। 'सदा-गति' (हमेशा चलने वाले) के रूप में जाने जाने वाले, वे अविश्वसनीय रूप से तेज, निराकार हैं, और उन्हें पकड़ा नहीं जा सकता है। वे एक दिव्य झंडा लेकर चलते हैं जो हवाओं के प्रवाह को निर्देशित करता है। उनका वाहन एक बिजली की तेजी वाला मृग है, जो पूरी तरह से अदम्य गति और चपलता का प्रतीक है। वायु दो महानतम महाकाव्य योद्धाओं: हनुमान और भीम के आध्यात्मिक पिता के रूप में प्रसिद्ध हैं। वे बेचैन मानव मन का प्रतिनिधित्व करते हैं।"
    ),
    LokapalaModel("North (Uttara)", "Kubera", "कुबेर", "Nara (Man) / Mongoose",
        "Lord Kubera is the God of Wealth, the King of the Yakshas, and the highly auspicious guardian of the North. He serves as the chief treasurer of the heavenly realms, safeguarding the 'Nava Nidhis' (nine cosmic treasures) of the universe. He resides in the legendary golden city of Alakapuri, situated in the Himalayas near Mount Kailash, maintaining a close, devoted friendship with Lord Shiva. Depicted with a plump, prosperous physique, he carries a heavy money bag and a magical mongoose that spits precious jewels. Kubera represents material abundance, prosperity, and the responsible distribution of the earth's natural resources.",
        "भगवान कुबेर धन के देवता, यक्षों के राजा और उत्तर के अत्यधिक शुभ संरक्षक हैं। वे स्वर्गीय लोकों के मुख्य कोषाध्यक्ष के रूप में कार्य करते हैं, जो ब्रह्मांड की 'नव निधियों' (नौ लौकिक खजाने) की रक्षा करते हैं। वे कैलाश पर्वत के पास हिमालय में स्थित अलकापुरी के प्रसिद्ध सुनहरे शहर में रहते हैं, और भगवान शिव के साथ एक घनिष्ठ, समर्पित मित्रता बनाए रखते हैं। एक गोल-मटोल, समृद्ध शरीर के साथ चित्रित, वे एक भारी पैसे की थैली और एक जादुई नेवला रखते हैं जो कीमती गहने थूकता है। कुबेर भौतिक प्रचुरता, समृद्धि और पृथ्वी के प्राकृतिक संसाधनों के जिम्मेदार वितरण का प्रतिनिधित्व करते हैं।"
    ),
    LokapalaModel("North-East (Ishana)", "Ishana (Shiva)", "ईशान", "Nandi (Sacred Bull)",
        "Ishana is a highly revered, benevolent aspect of Lord Shiva that presides over the North-East direction, considered the most sacred and spiritually charged zone in Vastu Shastra. While Shiva has destructive forms, Ishana represents the calm, all-knowing, and teaching form (Sadashiva) who grants supreme knowledge (Vidya) and liberation (Moksha). He holds the Trishula (Trident) representing the three Gunas, and rides the loyal white bull, Nandi. The North-East corner is traditionally kept entirely clean, open, and reserved for prayer rooms, as Ishana continually showers the household with pure spiritual energy, divine wisdom, and perfect cosmic balance.",
        "ईशान भगवान शिव का एक अत्यधिक श्रद्धेय, परोपकारी पहलू है जो उत्तर-पूर्व दिशा की अध्यक्षता करता है, जिसे वास्तु शास्त्र में सबसे पवित्र और आध्यात्मिक रूप से आवेशित क्षेत्र माना जाता है। जबकि शिव के विनाशकारी रूप हैं, ईशान शांत, सर्वज्ञ और शिक्षण रूप (सदाशिव) का प्रतिनिधित्व करते हैं जो सर्वोच्च ज्ञान (विद्या) और मुक्ति (मोक्ष) प्रदान करते हैं। वे त्रिशूल धारण करते हैं जो तीन गुणों का प्रतिनिधित्व करता है, और वफादार सफेद बैल, नंदी की सवारी करते हैं। उत्तर-पूर्व कोने को पारंपरिक रूप से पूरी तरह से साफ, खुला और प्रार्थना कक्षों के लिए आरक्षित रखा जाता है, क्योंकि ईशान घर को शुद्ध आध्यात्मिक ऊर्जा से नहलाते हैं।"
    )
)

// ====================================================================
// 4. MAIN SCREEN UI
// ====================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenealogyScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Prajapatis", "84 Lakh Yonis & Beings", "Manus", "Lokapalas")

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text("Cosmic Genealogy", fontWeight = FontWeight.Bold, color = GenealogyColors.TextBlack)
                            Text("Vamsha Vriksha (Family Tree)", style = MaterialTheme.typography.labelSmall, color = GenealogyColors.Gold)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = GenealogyColors.MainBg)
                )
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = GenealogyColors.MainBg,
                    edgePadding = 16.dp,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            height = 3.dp, color = GenealogyColors.Gold
                        )
                    },
                    divider = { HorizontalDivider(color = Color.Black.copy(alpha = 0.1f)) }
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = {
                                Text(title, fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selectedTab == index) GenealogyColors.Gold else GenealogyColors.TextGray)
                            }
                        )
                    }
                }
            }
        },
        containerColor = GenealogyColors.MainBg
    ) { paddingValues ->
        Crossfade(targetState = selectedTab, animationSpec = tween(400), label = "TabContent", modifier = Modifier.padding(paddingValues)) { tabIndex ->
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                when (tabIndex) {
                    0 -> prajapatiContent()
                    1 -> beingTypesContent()
                    2 -> manuContent()
                    3 -> lokapalaContent()
                }
                item { FooterDisclaimer() }
            }
        }
    }
}

// ====================================================================
// 5. CONTENT SECTIONS
// ====================================================================

private fun androidx.compose.foundation.lazy.LazyListScope.prajapatiContent() {
    item { IntroCard("The 10 Prajapatis", "दश प्रजापति", "Brahma created 10 mental sons (Manasputras) to populate the universe. They are the forefathers of all gods, demons, humans, and animals.") }
    items(prajapatisList) { item -> ExpandablePrajapatiCard(item) }
}

private fun androidx.compose.foundation.lazy.LazyListScope.beingTypesContent() {
    item {
        IntroCard(
            "Cosmic Entities & Species", "लौकिक संस्थाएं और प्रजातियां",
            "Explore the 8.4 million species (Yonis) and the 14 primary categories of conscious beings that inhabit the cosmic realms, from radiant Devas to terrifying Rakshasas, and even ancient extinct giants."
        )
    }
    items(beingTypesList) { item -> ExpandableBeingCard(item) }
}

private fun androidx.compose.foundation.lazy.LazyListScope.manuContent() {
    item { IntroCard("The 14 Manus", "१४ मनु", "A Kalpa (Day of Brahma) is divided into 14 Manvantaras. Each era is ruled by a Manu who acts as the progenitor for humanity.") }
    items(manusList) { item -> ExpandableManuCard(item) }
}

private fun androidx.compose.foundation.lazy.LazyListScope.lokapalaContent() {
    item { IntroCard("The Dikpalas", "अष्ट दिक्पाल", "The guardians of the directions who uphold the laws of the universe. They govern specific aspects of nature and karma.") }
    items(lokapalasList.chunked(2)) { rowItems ->
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            rowItems.forEach { item -> Box(Modifier.weight(1f)) { LokapalaCard(item) } }
            if (rowItems.size == 1) Spacer(Modifier.weight(1f))
        }
    }
}

// ====================================================================
// 6. COMPONENT WIDGETS
// ====================================================================

@Composable
private fun IntroCard(titleEn: String, titleHi: String, desc: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, GenealogyColors.Border)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(titleEn, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = GenealogyColors.Gold)
            Text(titleHi, style = MaterialTheme.typography.titleMedium, color = GenealogyColors.TextGray)
            Spacer(Modifier.height(8.dp))
            Text(desc, style = MaterialTheme.typography.bodyMedium, color = GenealogyColors.TextBlack, lineHeight = 20.sp)
        }
    }
}

@Composable
private fun ExpandablePrajapatiCard(data: PrajapatiModel) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = GenealogyColors.CardBg),
        border = BorderStroke(1.dp, if(expanded) GenealogyColors.Saffron else GenealogyColors.Border)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = CircleShape, color = GenealogyColors.Saffron.copy(alpha = 0.1f), modifier = Modifier.size(48.dp), border = BorderStroke(1.dp, GenealogyColors.Saffron.copy(0.3f))) {
                    Box(contentAlignment = Alignment.Center) { Text("${data.id}", fontWeight = FontWeight.Bold, color = GenealogyColors.Saffron) }
                }
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text(data.nameEn, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = GenealogyColors.TextBlack)
                    Text(data.nameHi, style = MaterialTheme.typography.bodyMedium, color = GenealogyColors.TextGray)
                    Text(data.origin, style = MaterialTheme.typography.labelSmall, color = GenealogyColors.Saffron)
                }
                Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = Color.Gray)
            }
            if (expanded) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color.Black.copy(0.05f))
                Text("History:", fontWeight = FontWeight.Bold, color = GenealogyColors.Gold, fontSize = 12.sp)
                Text(data.detailsEn, style = MaterialTheme.typography.bodyMedium, color = GenealogyColors.TextBlack.copy(0.8f), lineHeight = 22.sp)
                Spacer(Modifier.height(12.dp))
                Text("इतिहास:", fontWeight = FontWeight.Bold, color = GenealogyColors.Gold, fontSize = 12.sp)
                Text(data.detailsHi, style = MaterialTheme.typography.bodyMedium, color = GenealogyColors.TextGray, lineHeight = 22.sp)
            }
        }
    }
}

@Composable
private fun ExpandableBeingCard(data: BeingTypeModel) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = GenealogyColors.CardBg),
        border = BorderStroke(1.dp, if(expanded) data.color else GenealogyColors.Border)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(data.icon, null, tint = data.color, modifier = Modifier.size(36.dp))
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text(data.nameEn, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = GenealogyColors.TextBlack)
                    Text(data.nameHi, style = MaterialTheme.typography.bodyMedium, color = data.color)
                    Text(data.category, style = MaterialTheme.typography.labelSmall, color = GenealogyColors.TextGray)
                }
                Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = Color.Gray)
            }
            if (expanded) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color.Black.copy(0.05f))
                Text("Description:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = data.color)
                Spacer(Modifier.height(4.dp))
                Text(data.detailsEn, style = MaterialTheme.typography.bodyMedium, color = GenealogyColors.TextBlack.copy(0.8f), lineHeight = 22.sp)
                Spacer(Modifier.height(12.dp))
                Text("विवरण:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = data.color)
                Spacer(Modifier.height(4.dp))
                Text(data.detailsHi, style = MaterialTheme.typography.bodyMedium, color = GenealogyColors.TextGray, lineHeight = 22.sp)
            }
        }
    }
}

@Composable
private fun ExpandableManuCard(data: ManuModel) {
    var expanded by remember { mutableStateOf(false) }
    val isPresent = data.status == "Present"
    val borderColor = if(isPresent) GenealogyColors.CosmicBlue else if(expanded) GenealogyColors.Gold else GenealogyColors.Border

    Card(
        modifier = Modifier.fillMaxWidth().animateContentSize().clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = GenealogyColors.CardBg),
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = CircleShape, color = if(isPresent) GenealogyColors.CosmicBlue else Color.Black.copy(0.05f), modifier = Modifier.size(36.dp)) {
                    Box(contentAlignment = Alignment.Center) { Text("${data.id}", fontWeight = FontWeight.Bold, color = if(isPresent) Color.White else GenealogyColors.Gold) }
                }
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text(data.nameEn, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = GenealogyColors.TextBlack)
                    Text(data.nameHi, style = MaterialTheme.typography.bodyMedium, color = GenealogyColors.TextGray)
                }
                if(isPresent) {
                    Surface(color = GenealogyColors.CosmicBlue, shape = RoundedCornerShape(4.dp)) {
                        Text("NOW", fontSize = 10.sp, color = Color.White, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), fontWeight = FontWeight.Bold)
                    }
                }
            }
            if (expanded) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color.Black.copy(0.05f))
                Text(data.detailsEn, style = MaterialTheme.typography.bodyMedium, color = GenealogyColors.TextBlack.copy(0.8f), lineHeight = 20.sp)
                Spacer(Modifier.height(8.dp))
                Text(data.detailsHi, style = MaterialTheme.typography.bodyMedium, color = GenealogyColors.TextGray, lineHeight = 20.sp)
            }
        }
    }
}

@Composable
private fun LokapalaCard(data: LokapalaModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0)),
        border = BorderStroke(1.dp, GenealogyColors.Border)
    ) {
        Column(Modifier.padding(12.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(data.direction, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = GenealogyColors.Gold)
                Icon(Icons.Default.Explore, null, tint = Color.Gray, modifier = Modifier.size(12.dp))
            }
            Spacer(Modifier.height(8.dp))
            Text(data.deityEn, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = GenealogyColors.TextBlack)
            Text(data.deityHi, fontSize = 12.sp, color = GenealogyColors.TextGray)
            Spacer(Modifier.height(8.dp))
            HorizontalDivider(color = Color.Black.copy(0.05f))
            Spacer(Modifier.height(8.dp))
            Text("Vahana: ${data.vehicle}", fontSize = 11.sp, color = GenealogyColors.Saffron, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(data.detailsEn, fontSize = 11.sp, lineHeight = 14.sp, color = GenealogyColors.TextGray)
        }
    }
}

@Composable
private fun FooterDisclaimer() {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 48.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(Icons.Default.Spa, null, tint = GenealogyColors.Gold)
        Spacer(Modifier.height(8.dp))
        Text("Dharmo Rakshati Rakshitah", style = MaterialTheme.typography.labelMedium, color = GenealogyColors.TextGray)
    }
}