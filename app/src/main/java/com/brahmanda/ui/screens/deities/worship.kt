package com.brahmanda.ui.screens.deities

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.brahmanda.R

// ====================================================================
// 1. THEME COLORS & DATA MODELS
// ====================================================================

private object WorshipColors {
    val Saffron = Color(0xFFFF9933)
    val LightGold = Color(0xFFFFF8E1)
    val TextDark = Color(0xFF2E2E2E)
    val TextLight = Color(0xFF757575)
    val RudraRed = Color(0xFFD32F2F)
    val AdityaGold = Color(0xFFFFC107)
    val VasuBlue = Color(0xFF0288D1)
    val AshvinGreen = Color(0xFF388E3C)
    val DeepPurple = Color(0xFF673AB7)
    val VishnuCyan = Color(0xFF00BCD4)
    val ShaktiPink = Color(0xFFE91E63)
    val GrahaDark = Color(0xFF455A64)
    val DigpalaBrown = Color(0xFF795548)
}

data class MainDeityData(val nameEn: String, val nameHi: String, val descEn: String, val descHi: String, val imageRes: Int)
data class DeityCategory(val titleEn: String, val titleHi: String, val count: Int, val descriptionEn: String, val descriptionHi: String, val color: Color, val icon: ImageVector, val deities: List<Deity>)
data class Deity(val nameEn: String, val nameHi: String, val aspectEn: String, val aspectHi: String, val descriptionEn: String, val descriptionHi: String)

// ====================================================================
// 2. REPOSITORY
// ====================================================================

object WorshipRepo {
    val mainDeities = listOf(
        MainDeityData(
            "Ardhnareshwar Mahadev",
            "अर्धनारीश्वर महादेव",
            "The composite androgyne form of Lord Shiva and Goddess Parvati, representing the synthesis of masculine and feminine energies of the universe. It illustrates that Purusha (consciousness) and Prakriti (nature) are inseparable, and one cannot exist without the other, forming the root of all creation.",
            "भगवान शिव और माता पार्वती का संयुक्त अर्धनारी स्वरूप, जो ब्रह्मांड की पुरुष और स्त्री ऊर्जा के पूर्ण संतुलन को दर्शाता है। यह सिद्ध करता है कि पुरुष (चेतना) और प्रकृति (ऊर्जा) एक-दूसरे के पूरक हैं और इनके बिना सृष्टि का निर्माण और संचालन असंभव है।",
            R.drawable.fcnxckd4e9rmy0cw2cjvta6mt4
        ),
        MainDeityData(
            "Lord Dattatraya",
            "भगवान दत्तात्रेय",
            "The unified incarnation of the Holy Trinity—Brahma, Vishnu, and Shiva. Revered as the Adi Guru (First Teacher) of the Avadhuta tradition, He teaches the essence of renunciation and learning from nature. He is depicted with three heads, six arms, accompanied by four dogs symbolizing the Vedas, and Mother Earth as a cow.",
            "ब्रह्मा, विष्णु और महेश (त्रिदेव) का अद्वितीय संयुक्त अवतार। अवधूत परंपरा के 'आदि गुरु' के रूप में पूजनीय, वे वैराग्य और प्रकृति से सीखने का संदेश देते हैं। उनके तीन मुख और छह हाथ हैं, और उनके साथ चार वेद रूपी कुत्ते और कामधेनु रूपी गाय (पृथ्वी) सदैव रहते हैं।",
            R.drawable._wa3apvzjhrmy0cw28989466mr
        ),
        MainDeityData(
            "Harihara & Mohini",
            "हरिहर और मोहिनी",
            "The ultimate union of Lord Shiva (Hara) and Lord Vishnu (Hari), symbolizing the non-duality of the Supreme reality. It also encompasses Mohini, the supreme enchantress form of Vishnu, representing cosmic illusion (Maya) used to restore Dharma and distribute the nectar of immortality (Amrita).",
            "भगवान शिव (हर) और भगवान विष्णु (हरि) का परम मिलन, जो परमात्मा की अद्वैत प्रकृति का प्रतीक है। इसमें भगवान विष्णु का मोहिनी रूप भी शामिल है, जो ब्रह्मांडीय माया को दर्शाता है, जिसका उपयोग धर्म की स्थापना और देवताओं को अमृत पान कराने के लिए किया गया था।",
            R.drawable.jxveyvyemhrmw0cw1tn848dxkm
        ),
        MainDeityData(
            "Ganesh Ji",
            "श्री गणेश",
            "The Supreme Lord of intellect, wisdom, and auspicious beginnings. As Vighnaharta (Remover of Obstacles), the son of Shiva and Parvati is invoked first in every Hindu ritual. His elephant head symbolizes boundless wisdom, and his large ears represent the importance of listening and concentration.",
            "बुद्धि, ज्ञान और शुभ शुरुआत के सर्वोच्च देवता। विघ्नहर्ता के रूप में, भगवान शिव और माता पार्वती के पुत्र की किसी भी पूजा या अनुष्ठान में सर्वप्रथम वंदना की जाती है। उनका गजमुख अनंत ज्ञान का और बड़े कान एकाग्रता से सुनने के महत्व का प्रतीक हैं।",
            R.drawable.efhawrgc85rmy0cw2epb5b8ddw
        ),
        MainDeityData(
            "Mata Durga",
            "माता दुर्गा",
            "The invincible Mother Goddess of the universe, embodying pure cosmic energy (Shakti). Riding a fearsome lion and wielding divine weapons in her multiple arms, she destroys demonic forces, dispels ignorance, and offers infinite protection and maternal love to the righteous.",
            "ब्रह्मांड की अजेय मातृ देवी, जो शुद्ध ब्रह्मांडीय ऊर्जा (शक्ति) का साक्षात् रूप हैं। सिंह पर सवार और अपनी कई भुजाओं में दिव्य अस्त्र धारण किए हुए, माँ दुर्गा आसुरी शक्तियों का नाश करती हैं, अज्ञानता को दूर करती हैं और धर्म के मार्ग पर चलने वालों की रक्षा करती हैं।",
            R.drawable.kkjdggwh5nrmy0cw2ens4pkjdg
        ),
        MainDeityData(
            "Lord Shiva",
            "भगवान शिव",
            "The Supreme Yogi, Destroyer of evil, and Transformer within the Trimurti. Dwelling in deep meditation on Mount Kailash, Mahadev transcends time (Mahakal) and forms (Arup). He wields the Trishul, holds the holy Ganga in his matted hair, and represents the eternal cycle of creation and dissolution.",
            "परम योगी, बुराई के विनाशक और त्रिमूर्ति में परिवर्तन के देवता। कैलाश पर्वत पर गहरे ध्यान में लीन रहने वाले महादेव, काल (महाकाल) और रूप (अरूप) से परे हैं। वे त्रिशूल धारण करते हैं, जटाओं में माँ गंगा को समाए हुए हैं, और सृष्टि के जन्म और प्रलय के शाश्वत चक्र का प्रतीक हैं।",
            R.drawable.r01pbhr84hrmt0cw1v1tw5123m
        ),
        MainDeityData(
            "Mata Vaishno Devi",
            "माता वैष्णो देवी",
            "A radiant, combined manifestation of Goddesses Mahakali, Mahalakshmi, and Mahasaraswati. Residing in the holy cave of Trikuta Mountains, she is the ultimate wish-fulfilling Mother who grants spiritual liberation, material prosperity, and dispels the deepest sorrows of her devotees.",
            "माता महाकाली, महालक्ष्मी और महासरस्वती का सम्मिलित और अत्यंत प्रभावशाली स्वरूप। त्रिकुटा पर्वत की पवित्र गुफा में विराजमान, वे मनोकामनाएं पूर्ण करने वाली 'शेरावाली माता' हैं, जो भक्तों को आध्यात्मिक मुक्ति, सुख-समृद्धि देती हैं और उनके सभी दुखों को हर लेती हैं।",
            R.drawable.gemini_generated_image_7mxr6d7mxr6d7mxr_ezremove
        ),
        MainDeityData(
            "Ram Darbar",
            "राम दरबार",
            "The sacred assembly featuring Maryada Purushottam Lord Rama, Mother Sita, Lakshmana, and the supreme devotee Hanuman. It is the ultimate representation of Ram Rajya—symbolizing perfect Dharma, righteous governance, familial devotion, unshakeable loyalty, and the triumph of truth over tyranny.",
            "मर्यादा पुरुषोत्तम भगवान राम, माता सीता, भ्राता लक्ष्मण और परम भक्त हनुमान का अत्यंत पवित्र दरबार। यह 'राम राज्य' का सर्वोच्च प्रतीक है, जो आदर्श धर्म, न्यायपूर्ण शासन, पारिवारिक प्रेम, अटूट निष्ठा और बुराई पर सत्य की अंतिम विजय को दर्शाता है।",
            R.drawable.psnghba4z1rmr0cw289v3v5w30
        ),
        MainDeityData(
            "Radha Krishna",
            "राधा कृष्ण",
            "The supreme manifestation of eternal and unconditional divine love. Krishna represents the Paramatma (Universal Soul), while Radha represents the Jivatma (Individual Soul) and absolute devotion (Bhakti). Together, they signify that God and His highest creative energy are forever one and inseparable.",
            "शाश्वत और निस्वार्थ दिव्य प्रेम का सर्वोच्च स्वरूप। भगवान कृष्ण परमात्मा का और श्री राधा जीवात्मा तथा परम भक्ति का प्रतीक हैं। इनका युगल रूप यह संदेश देता है कि ईश्वर और उनकी सर्वोच्च आह्लादिनी शक्ति (प्रेम ऊर्जा) हमेशा एक हैं और उन्हें कभी अलग नहीं किया जा सकता।",
            R.drawable._7ddxa14shrmw0cw2evtapcvyc
        ),
        MainDeityData(
            "Hanuman Ji",
            "हनुमान जी",
            "The flawless embodiment of physical strength, supreme intellect, and unwavering devotion (Bhakti) to Lord Rama. The 11th Rudra avatar of Shiva and son of the Wind God (Vayu), Bajrangbali is the ultimate protector against negative energies, diseases, and all worldly fears.",
            "अपार शारीरिक बल, सर्वोच्च ज्ञान और भगवान राम के प्रति अटूट भक्ति (दास भाव) के पूर्ण प्रतीक। भगवान शिव के 11वें रुद्रावतार और पवन देव के पुत्र, बजरंगबली नकारात्मक शक्तियों, बीमारियों और सभी प्रकार के सांसारिक भयों को दूर करने वाले परम रक्षक हैं।",
            R.drawable.jx1ccg5gjhrmt0cw28at9ezmh4__1_
        ),
        MainDeityData(
            "Lord Vishnu",
            "भगवान विष्णु",
            "The Supreme Preserver and Protector of the multiverse. Resting on the cosmic serpent Shesha in the Kshira Sagara, Lord Narayana descends into the material world across various Yugas (as Avatars) to annihilate evil, protect the righteous, and re-establish the declining Dharma.",
            "संपूर्ण ब्रह्मांड के सर्वोच्च पालनहार और रक्षक। क्षीर सागर में शेषनाग की शय्या पर विश्राम करने वाले भगवान नारायण, युगों-युगों में धर्म की स्थापना, पापियों के विनाश और सज्जनों की रक्षा के लिए विभिन्न अवतार लेकर पृथ्वी पर आते हैं।",
            R.drawable.kmt30bjtpdrmy0cw1v4b18k8am
        ),
        MainDeityData(
            "Mata Lakshmi",
            "माता लक्ष्मी",
            "The divine Mother of wealth, auspiciousness, material abundance, and spiritual prosperity. As the eternal consort and dynamic energy of Lord Vishnu, she emerges from the churning of the cosmic ocean, blessing hard work, purity, and righteous living with everlasting fortune.",
            "धन, सौभाग्य, ऐश्वर्य और आध्यात्मिक समृद्धि की दिव्य माता। भगवान विष्णु की अर्धांगिनी और उनकी गतिशील ऊर्जा के रूप में, वे समुद्र मंथन से प्रकट हुई थीं। माता लक्ष्मी हमेशा पवित्रता, कठिन परिश्रम और धर्म के मार्ग पर चलने वालों को स्थायी सुख-संपत्ति का आशीर्वाद देती हैं।",
            R.drawable.ysd9hrgerhrmt0cw1v6843r5vg
        ),
        MainDeityData(
            "Mata Saraswati",
            "माता सरस्वती",
            "The serene Goddess of wisdom, learning, music, arts, and speech. Dressed in flawless white and playing the Veena, she represents the pure flow of consciousness and intellect, completely detached from materialism, guiding seekers toward absolute truth and self-realization.",
            "ज्ञान, विद्या, संगीत, कला और वाणी की अत्यंत शांत देवी। श्वेत वस्त्र धारण किए और वीणा बजाती हुईं माता सरस्वती, भौतिक मोह से मुक्त शुद्ध चेतना और बुद्धि का प्रतीक हैं, जो साधकों को सत्य और आत्म-ज्ञान के मार्ग पर ले जाती हैं।",
            R.drawable._21bef67_6cfc_4e75_857e_f7df6d2b278e
        ),
        MainDeityData(
            "Mata Santoshi",
            "माता संतोषी",
            "The beloved Goddess of joy, inner satisfaction, peace, and hope. Venerated as the divine daughter of Lord Ganesha, she teaches that true contentment is the greatest wealth. Fasting for her (on Fridays) is believed to remove all familial disputes and bring uninterrupted harmony.",
            "सुख, परम संतोष, शांति और आशा की अत्यंत प्रिय देवी। भगवान गणेश की पुत्री के रूप में पूजनीय माता संतोषी सिखाती हैं कि जीवन में 'संतोष' ही सबसे बड़ा धन है। शुक्रवार को उनके व्रत-पूजन से पारिवारिक कलह दूर होती है और घर में अखंड शांति आती है।",
            R.drawable.gemini_generated_image_jqsrebjqsrebjqsr_ezremove
        ),
        MainDeityData(
            "Mata Kali",
            "माता काली",
            "The most fierce, awe-inspiring form of the Divine Mother Shakti. She is the dark Goddess of Time (Kala), ultimate transformation, and the destroyer of ego and ignorance. With her terrifying yet protective form, she consumes all evil to grant absolute liberation (Moksha) to her children.",
            "आदि शक्ति का सबसे उग्र और विस्मयकारी रूप। वे काल (समय), परम परिवर्तन, और अहंकार तथा अज्ञानता का नाश करने वाली देवी हैं। अपने भयानक लेकिन अत्यंत रक्षात्मक स्वरूप के माध्यम से, माता काली सभी बुराइयों को निगल कर अपने भक्तों को मोक्ष प्रदान करती हैं।",
            R.drawable.eyc7n9hcgdrmw0cw2etshydw7g
        ),
        MainDeityData(
            "Shani Dev",
            "शनि देव",
            "The supreme Lord of Justice and Karma. Moving slowly through the zodiac, he acts as a strict cosmic judge who delivers the exact fruits of one's past and present deeds (Karma). He punishes arrogance and deceit but deeply rewards patience, discipline, and righteous labor.",
            "न्याय और कर्म के सर्वोच्च देवता (कर्मफल दाता)। राशियों में सबसे धीमी गति से चलने वाले शनि देव एक सख्त न्यायाधीश की तरह कार्य करते हैं, जो व्यक्ति को उसके अच्छे या बुरे कर्मों का सटीक फल देते हैं। वे अहंकार का दंड देते हैं, लेकिन अनुशासन और मेहनत को पुरस्कृत करते हैं।",
            R.drawable._a2sn4rwe9rmw0cw2ewb5kp01c
        ),
        MainDeityData(
            "Surya Dev",
            "सूर्य देव",
            "The resplendent Sun God, the soul of the universe, and the only visible supreme deity (Pratyaksha Devata). Riding a chariot driven by seven horses (representing the days and colors of light), he provides life-giving energy, illuminates the mind, and bestows excellent health and willpower.",
            "अत्यंत तेजमय सूर्य देवता, जो ब्रह्मांड की आत्मा और एकमात्र साक्षात दिखने वाले देवता (प्रत्यक्ष देव) हैं। सात घोड़ों (सप्ताह के दिन और प्रकाश के रंग) के रथ पर सवार होकर, वे जीवनदायी ऊर्जा, मानसिक प्रकाश, उत्तम स्वास्थ्य और दृढ़ इच्छाशक्ति प्रदान करते हैं।",
            R.drawable.gtekvz5k3xrmt0cw2eya5a2jf8
        ),
        MainDeityData(
            "Lord Jagannath",
            "भगवान जगन्नाथ",
            "The Lord of the Universe and a deeply compassionate, abstract form of Lord Krishna, worshipped predominantly in Puri alongside his siblings Subhadra and Balabhadra. His large, unblinking eyes symbolize that he is always watching over his devotees with unconditional love.",
            "संपूर्ण ब्रह्मांड के स्वामी और भगवान श्री कृष्ण का अत्यंत करुणामय रूप, जिनकी पुरी में उनके भाई बलभद्र और बहन सुभद्रा के साथ पूजा होती है। उनकी बड़ी और बिना पलक झपकने वाली आंखें इस बात का प्रतीक हैं कि वे सदैव अपने भक्तों पर प्रेम और कृपा दृष्टि बनाए रखते हैं।",
            R.drawable._81q6km359rmy0cw2ez8c1mm9m
        ),
        MainDeityData(
            "Kartikeya",
            "कार्तिकेय",
            "The fierce God of War, victory, and the supreme commander-in-chief of the Deva's army. Born from the divine spark of Lord Shiva to destroy the demon Tarakasura, Lord Murugan rides a peacock and wields the Vel (spear), symbolizing sharp intellect and the destruction of inner demons.",
            "युद्ध और विजय के उग्र देवता और देवताओं की सेना के सर्वोच्च सेनापति। तारकासुर नामक राक्षस का वध करने के लिए भगवान शिव के तेज से जन्मे भगवान कार्तिकेय (मुरुगन) मोर पर सवार होते हैं और हाथ में भाला (वेल) धारण करते हैं, जो कुशाग्र बुद्धि और बुराइयों के नाश का प्रतीक है।",
            R.drawable._zfp1b1grhrmw0cw2eqa4h0tnr
        )
    )

    private val dashavatar = listOf(
        Deity("Matsya", "मत्स्य", "The Fish", "मछली", "Saved the Vedas & Manu from the deluge.", "प्रलय से वेदों और मनु की रक्षा की।"),
        Deity("Kurma", "कूर्म", "The Tortoise", "कछुआ", "Supported the mountain during Ocean Churning.", "समुद्र मंथन के दौरान पर्वत को धारण किया।"),
        Deity("Varaha", "वराह", "The Boar", "सूअर", "Rescued Earth (Bhudevi) from the cosmic ocean.", "पृथ्वी को ब्रह्मांडीय महासागर से बचाया।"),
        Deity("Narasimha", "नरसिंह", "Man-Lion", "नर-सिंह", "Destroyed the demon Hiranyakashipu.", "राक्षस हिरण्यकशिपु का वध किया।"),
        Deity("Vamana", "वामन", "The Dwarf", "वामन", "Subdued King Bali and covered the universe.", "राजा बलि का अहंकार तोड़ा और ब्रह्मांड नापा।"),
        Deity("Parashurama", "परशुराम", "Warrior Sage", "योद्धा ऋषि", "Rid the earth of tyrannical Kshatriyas.", "पृथ्वी को अत्याचारी क्षत्रियों से मुक्त किया।"),
        Deity("Rama", "राम", "The Perfect Man", "मर्यादा पुरुषोत्तम", "Killed Ravana and established Dharma.", "रावण का वध किया और धर्म की स्थापना की।"),
        Deity("Krishna", "कृष्ण", "Divine Statesman", "लीला पुरुषोत्तम", "Gave the Gita and directed the Mahabharata.", "गीता का उपदेश दिया और महाभारत का संचालन किया।"),
        Deity("Buddha", "बुद्ध", "The Enlightened", "बुद्ध", "Preached non-violence (Ahimsa).", "अहिंसा और करुणा का उपदेश दिया।"),
        Deity("Kalki", "कल्कि", "The Future", "कल्कि", "Will appear to end Kali Yuga.", "कलियुग के अंत में अधर्म का नाश करेंगे।")
    )

    private val navadurga = listOf(
        Deity("Shailaputri", "शैलपुत्री", "Day 1", "प्रथमा", "Daughter of the Mountain.", "हिमालय की पुत्री।"),
        Deity("Brahmacharini", "ब्रह्मचारिणी", "Day 2", "द्वितीया", "The Ascetic Goddess.", "तपस्या करने वाली देवी।"),
        Deity("Chandraghanta", "चंद्रघंटा", "Day 3", "तृतीया", "Bearer of the Moon-Bell.", "चंद्रमा और घंटे वाली देवी।"),
        Deity("Kushmanda", "कूष्माण्डा", "Day 4", "चतुर्थी", "Creator of the Universe.", "ब्रह्मांड की रचनाकार।"),
        Deity("Skandamata", "स्कंदमाता", "Day 5", "पंचमी", "Mother of Skanda (Kartikeya).", "स्कंद (कार्तिकेय) की माता।"),
        Deity("Katyayani", "कात्यायनी", "Day 6", "षष्ठी", "Warrior Goddess.", "महिषासुर मर्दिनी।"),
        Deity("Kalaratri", "कालरात्रि", "Day 7", "सप्तमी", "Destroyer of Darkness.", "अंधकार का नाश करने वाली।"),
        Deity("Mahagauri", "महागौरी", "Day 8", "अष्टमी", "The Radiant White Goddess.", "अत्यंत गौर वर्ण वाली देवी।"),
        Deity("Siddhidatri", "सिद्धिदात्री", "Day 9", "नवमी", "Giver of Supernatural Powers.", "सिद्धियां प्रदान करने वाली।")
    )

    private val navagraha = listOf(
        Deity("Surya", "सूर्य", "Sun", "सूर्य", "Soul, Authority, Health.", "आत्मा, सत्ता और स्वास्थ्य।"),
        Deity("Chandra", "चंद्र", "Moon", "चंद्रमा", "Mind, Emotions, Mother.", "मन, भावनाएं और माता।"),
        Deity("Mangala", "मंगल", "Mars", "मंगल", "Energy, Courage, Siblings.", "ऊर्जा, साहस और भाई-बहन।"),
        Deity("Budha", "बुध", "Mercury", "बुध", "Intellect, Communication.", "बुद्धि और संचार।"),
        Deity("Brihaspati", "बृहस्पति", "Jupiter", "गुरु", "Wisdom, Dharma, Expansion.", "ज्ञान, धर्म और विस्तार।"),
        Deity("Shukra", "शुक्र", "Venus", "शुक्र", "Love, Luxury, Arts.", "प्रेम, विलासिता और कला।"),
        Deity("Shani", "शनि", "Saturn", "शनि", "Discipline, Justice, Delay.", "अनुशासन, न्याय और विलंब।"),
        Deity("Rahu", "राहु", "N. Node", "राहु", "Illusion, Obsession.", "भ्रम और जुनून।"),
        Deity("Ketu", "केतु", "S. Node", "केतु", "Detachment, Liberation.", "वैराग्य और मोक्ष।")
    )

    private val mahavidyas = listOf(
        Deity("Kali", "काली", "Time/Death", "काल", "Ultimate form of Brahman.", "ब्रह्म का अंतिम रूप।"),
        Deity("Tara", "तारा", "Compassion", "तारा", "The Savior Goddess.", "तारने वाली देवी।"),
        Deity("Tripura Sundari", "त्रिपुर सुंदरी", "Beauty", "ललिता", "Beautiful in 3 worlds.", "तीनों लोकों में सबसे सुंदर।"),
        Deity("Bhuvaneshwari", "भुवनेश्वरी", "Space", "ब्रह्मांड", "Queen of the Universe.", "ब्रह्मांड की रानी।"),
        Deity("Bhairavi", "भैरवी", "Destruction", "विनाश", "Fierce warrior.", "उग्र योद्धा देवी।"),
        Deity("Chhinnamasta", "छिन्नमस्ता", "Self-Sacrifice", "आत्म-बलि", "Self-decapitated goddess.", "मस्तक कटी हुई देवी।"),
        Deity("Dhumavati", "धूमावती", "Void/Widow", "शून्य", "The Goddess of loss.", "अभाव और दुख की देवी।"),
        Deity("Bagalamukhi", "बगलामुखी", "Paralysis", "स्तंभन", "Silences enemies.", "शत्रुओं को शांत करने वाली।"),
        Deity("Matangi", "मातंगी", "Arts", "कला", "Tantric Saraswati.", "तांत्रिक सरस्वती।"),
        Deity("Kamala", "कमला", "Wealth", "लक्ष्मी", "Tantric Lakshmi.", "तांत्रिक लक्ष्मी।")
    )

    private val digpalas = listOf(
        Deity("Indra", "इंद्र", "East", "पूर्व", "King of Gods.", "देवताओं के राजा।"),
        Deity("Agni", "अग्नि", "South-East", "आग्नेय", "God of Fire.", "अग्नि देवता।"),
        Deity("Yama", "यम", "South", "दक्षिण", "God of Death.", "मृत्यु के देवता।"),
        Deity("Nirrti", "नैऋत्य", "South-West", "नैऋत्य", "God of Sorrow/Decay.", "दुख और क्षय के देवता।"),
        Deity("Varuna", "वरुण", "West", "पश्चिम", "God of Water.", "जल देवता।"),
        Deity("Vayu", "वायु", "North-West", "वायव्य", "God of Wind.", "वायु देवता।"),
        Deity("Kubera", "कुबेर", "North", "उत्तर", "God of Wealth.", "धन के देवता।"),
        Deity("Ishana", "ईशान", "North-East", "ईशान", "Form of Shiva.", "शिव का रूप।"),
        Deity("Brahma", "ब्रह्मा", "Up (Zenith)", "ऊर्ध्व", "The Creator.", "सृजनकर्ता।"),
        Deity("Ananta", "अनंत", "Down (Nadir)", "अधः", "The Cosmic Serpent.", "शेषनाग।")
    )

    private val vasus = listOf(
        Deity("Dhara (Prithvi)", "धरा", "Earth", "पृथ्वी", "Support of life.", "जीवन का आधार।"),
        Deity("Anala (Agni)", "अनल", "Fire", "अग्नि", "Energy carrier.", "ऊर्जा वाहक।"),
        Deity("Anila (Vayu)", "अनिल", "Wind", "वायु", "Breath of life.", "प्राण।"),
        Deity("Apa (Jala)", "आप", "Water", "जल", "Fluidity.", "तरलता।"),
        Deity("Pratyusha", "प्रत्यूष", "Dawn", "उषा", "Cyclical time.", "समय।"),
        Deity("Prabhasa", "प्रभास", "Light", "प्रकाश", "Radiance.", "चमक।"),
        Deity("Soma", "सोम", "Moon", "चंद्रमा", "Nourisher.", "पोषण।"),
        Deity("Dhruva", "ध्रुव", "Polestar", "ध्रुव", "Constancy.", "स्थिरता।")
    )

    private val rudras = listOf(
        Deity("Hara", "हर", "Destroyer", "विनाशक", "Removes sorrow.", "दुख हरने वाले।"),
        Deity("Bahurupa", "बहुरूप", "Multi-Formed", "बहुरूपी", "Infinite forms.", "अनंत रूप।"),
        Deity("Tryambaka", "त्र्यम्बक", "Three-Eyed", "त्रिनेत्र", "Seer of time.", "काल द्रष्टा।"),
        Deity("Aparajita", "अपराजित", "Invincible", "अजेय", "Unconquerable.", "अपराजित।"),
        Deity("Vrishakapi", "वृषाकपि", "Dharma", "धर्म", "Rewards Dharma.", "धर्म फलदाता।"),
        Deity("Shambhu", "शम्भु", "Benevolent", "कल्याणकारी", "Source of peace.", "शांति।"),
        Deity("Kapardi", "कपर्दी", "Ascetic", "जटाधारी", "Renunciation.", "वैराग्य।"),
        Deity("Raivata", "रैवत", "Motion", "गति", "Cosmic rhythm.", "लय।"),
        Deity("Mrigavyadha", "मृगव्याध", "Hunter", "व्याध", "Protector.", "रक्षक।"),
        Deity("Sarva", "शर्व", "Archer", "धनुर्धर", "Destroyer of evil.", "बुराई का नाश।"),
        Deity("Kapali", "कपाली", "Skull Bearer", "कपाली", "Dissolution.", "प्रलय।")
    )

    private val adityas = listOf(
        Deity("Dhata", "धाता", "Creator", "सृजन", "Order.", "व्यवस्था।"),
        Deity("Aryama", "अर्यमा", "Nobility", "श्रेष्ठता", "Ancestors.", "पितर।"),
        Deity("Mitra", "मित्र", "Friendship", "मित्रता", "Solidarity.", "एकजुटता।"),
        Deity("Varuna", "वरुण", "Moral Law", "नैतिकता", "Cosmic Law.", "नियम।"),
        Deity("Indra", "इंद्र", "King", "देवराज", "Leader.", "नेता।"),
        Deity("Vivasvan", "विवस्वान", "Sun", "सूर्य", "Radiance.", "तेज।"),
        Deity("Pushan", "पूषा", "Nourisher", "पोषक", "Travelers.", "यात्री।"),
        Deity("Parjanya", "पर्जन्य", "Rain", "वर्षा", "Fertility.", "उर्वरता।"),
        Deity("Ansha", "अंश", "Share", "भाग", "Distribution.", "वितरण।"),
        Deity("Bhaga", "भग", "Fortune", "भाग्य", "Prosperity.", "समृद्धि।"),
        Deity("Tvashta", "त्वष्टा", "Architect", "वास्तुकार", "Shapes.", "रूप।"),
        Deity("Vishnu", "विष्णु", "Preserver", "पालनहार", "Pervader.", "व्यापक।")
    )

    private val ashvins = listOf(
        Deity("Nasatya", "नासत्य", "Health", "स्वास्थ्य", "Healing.", "उपचार।"),
        Deity("Dasra", "दस्त्र", "Wisdom", "ज्ञान", "Knowledge.", "ज्ञान।")
    )

    val allCategories = listOf(
        DeityCategory("Dashavatar", "दशावतार (विष्णु)", 10, "10 Incarnations of Vishnu", "विष्णु के १० अवतार", WorshipColors.VishnuCyan, Icons.Default.Public, dashavatar),
        DeityCategory("Navadurga", "नवदुर्गा (शक्ति)", 9, "9 Forms of Durga", "माँ दुर्गा के ९ रूप", WorshipColors.ShaktiPink, Icons.Default.Female, navadurga),
        DeityCategory("Navagraha", "नवग्रह (ज्योतिष)", 9, "9 Cosmic Influencers", "९ आकाशीय पिंड", WorshipColors.GrahaDark, Icons.Default.Public, navagraha),
        DeityCategory("Mahavidyas", "दस महाविद्या (तंत्र)", 10, "10 Tantric Wisdom Goddesses", "१० तांत्रिक देवियां", WorshipColors.ShaktiPink, Icons.Default.AutoAwesome, mahavidyas),
        DeityCategory("Ashta Dikpalas", "अष्ट दिक्पाल (दिशा)", 10, "Guardians of Directions", "दिशाओं के रक्षक", WorshipColors.DigpalaBrown, Icons.Default.Explore, digpalas),
        DeityCategory("8 Vasus", "८ वसु (तत्व)", 8, "Elemental Deities", "तत्व देवता", WorshipColors.VasuBlue, Icons.Default.WaterDrop, vasus),
        DeityCategory("11 Rudras", "११ रुद्र (शिव)", 11, "Forms of Shiva", "शिव के रूप", WorshipColors.RudraRed, Icons.Default.LocalFireDepartment, rudras),
        DeityCategory("12 Adityas", "१२ आदित्य (सौर)", 12, "Solar Deities", "सौर देवता", WorshipColors.AdityaGold, Icons.Default.WbSunny, adityas),
        DeityCategory("2 Ashvins", "२ अश्विनी कुमार", 2, "Divine Physicians", "दिव्य चिकित्सक", WorshipColors.AshvinGreen, Icons.Default.MedicalServices, ashvins)
    )
}

// ====================================================================
// 3. MAIN UI COMPOSABLE
// ====================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorshipScreen(onBackClick: () -> Unit = {}) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Hindu Pantheon", fontWeight = FontWeight.Bold, color = WorshipColors.TextDark)
                        Text("Sanatan Dharma Deities", style = MaterialTheme.typography.labelMedium, color = WorshipColors.TextLight)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = WorshipColors.TextDark)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WorshipColors.LightGold)
            )
        },
        containerColor = Color.White
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // Intro section
            item { IntroCard() }

            // Main Deities Section
            item {
                Text(
                    text = "Popular Deities (प्रमुख देवता)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = WorshipColors.DeepPurple,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
            items(WorshipRepo.mainDeities) { deity ->
                MainDeityCard(deity)
            }

            // Cosmic Hierarchy Section
            item {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Cosmic Hierarchy (दैवीय श्रेणियाँ)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = WorshipColors.Saffron,
                    modifier = Modifier.padding(start = 4.dp)
                )
                Text(
                    text = "Vedic & Puranic Classifications",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
                )
            }
            items(WorshipRepo.allCategories) { category ->
                DeityCategoryCard(category)
            }

            // Footer
            item {
                Text(
                    text = "Source: Vedas, Puranas & Upanishads",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.LightGray,
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

// ====================================================================
// 4. UI COMPONENTS
// ====================================================================

@Composable
fun IntroCard() {
    Card(
        colors = CardDefaults.cardColors(containerColor = WorshipColors.Saffron),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Star, null, tint = Color.White) // Placeholder for TempleHindu if unavailable
                Spacer(Modifier.width(8.dp))
                Text("Deva & Devata", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 16.sp)
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = "From the Supreme Brahman manifest the Deities (Saguna) to help devotees focus. This list covers household deities and Vedic classifications.",
                color = Color.White,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun MainDeityCard(data: MainDeityData) {
    var showFullScreenImage by remember { mutableStateOf(false) }

    if (showFullScreenImage) {
        Dialog(
            onDismissRequest = { showFullScreenImage = false },
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                decorFitsSystemWindows = false,
                dismissOnBackPress = true,
                dismissOnClickOutside = true
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.95f))
                    .clickable { showFullScreenImage = false },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = data.imageRes),
                    contentDescription = data.nameEn,
                    modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
                    contentScale = ContentScale.Fit
                )
                IconButton(
                    onClick = { showFullScreenImage = false },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 48.dp, end = 16.dp)
                        .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                ) {
                    Icon(Icons.Default.Close, "Close full screen image", tint = Color.White)
                }
            }
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth().height(320.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = data.imageRes),
                contentDescription = data.nameEn,
                contentScale = ContentScale.Crop,
                alignment = Alignment.TopCenter,
                modifier = Modifier.height(200.dp).fillMaxWidth().clickable { showFullScreenImage = true }
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = data.nameEn,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = WorshipColors.TextDark
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "(${data.nameHi})",
                        fontSize = 16.sp,
                        color = WorshipColors.DeepPurple,
                        fontWeight = FontWeight.Medium
                    )
                }
                Spacer(Modifier.height(4.dp))
                Text(text = data.descEn, fontSize = 12.sp, color = WorshipColors.TextLight, maxLines = 2, lineHeight = 16.sp)
                Spacer(Modifier.height(2.dp))
                Text(text = data.descHi, fontSize = 12.sp, color = WorshipColors.TextLight, maxLines = 2, lineHeight = 16.sp)
            }
        }
    }
}

@Composable
fun DeityCategoryCard(category: DeityCategory) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(animationSpec = spring(stiffness = Spring.StiffnessLow))
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = WorshipColors.LightGold),
        border = BorderStroke(1.dp, category.color.copy(alpha = 0.3f))
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = category.color.copy(alpha = 0.1f),
                    shape = CircleShape,
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(category.icon, contentDescription = null, tint = category.color)
                    }
                }
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text(category.titleEn, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = WorshipColors.TextDark)
                    Text(category.titleHi, fontSize = 14.sp, color = category.color, fontWeight = FontWeight.Medium)
                }
                Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = Color.Gray)
            }

            if (expanded) {
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = category.color.copy(0.2f))
                category.deities.forEach { deity ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text("•", color = category.color, fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 8.dp))
                        Column {
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(deity.nameEn, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = WorshipColors.TextDark)
                                Spacer(Modifier.width(4.dp))
                                Text("(${deity.nameHi})", fontSize = 12.sp, color = WorshipColors.TextDark)
                            }
                            Text("${deity.aspectEn} / ${deity.aspectHi}", fontSize = 11.sp, color = category.color, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(2.dp))
                            Text(deity.descriptionEn, fontSize = 12.sp, color = WorshipColors.TextLight)
                            Text(deity.descriptionHi, fontSize = 12.sp, color = WorshipColors.TextLight)
                        }
                    }
                }
            }
        }
    }
}