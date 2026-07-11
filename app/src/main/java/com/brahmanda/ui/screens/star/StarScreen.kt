package com.brahmanda.ui.screens.star

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.brahmanda.R


// ==========================================
// 1. DATA MODELS & REPOSITORIES
// ==========================================

data class Translatable(
    val en: String,
    val hi: String
)

data class GrahaData(
    val name: Translatable,
    val modernName: Translatable,
    val deity: Translatable,
    val role: Translatable,
    val description: Translatable,
    val isShadow: Boolean = false
)

data class CosmicTerm(val en: String, val hi: String)

data class RichCosmicData(
    val titleEn: String,
    val titleHi: String,
    val attributes: Map<String, String>
)

data class NakshatraData(
    val sequence: Int,
    val name: Translatable,
    val ruler: Translatable,
    val symbol: Translatable,
    val quality: Translatable,
    val description: Translatable
)

data class StellarObjectData(
    val name: Translatable,
    val type: String, // e.g. "Star", "Remnant", "Exotic"
    val scientificDesc: Translatable,
    val vedicParallel: Translatable? = null,
    val temperatureColor: Color
)

data class PhilosophyPoint(
    val title: Translatable,
    val scienceView: String,
    val vedicView: String,
    val icon: ImageVector
)

data class TimeMapping(val fromEn: String, val fromHi: String, val toEn: String, val ratio: Double, val isLifeSpan: Boolean = false)

data class LokaData(
    val name: Translatable,
    val desc: Translatable,
    val isUpper: Boolean
)

data class LokaScale(val nameEn: String, val nameHi: String, val descEn: String, val descHi: String, val forward: List<TimeMapping>, val inverse: List<TimeMapping>)


// --- TIME/MOON FORMATTING UTILS ---

fun getMoonPhaseEmoji(illumination: Int, isWaxing: Boolean): String {
    return when {
        illumination <= 5 -> "🌑" // New Moon
        illumination >= 95 -> "🌕" // Full Moon
        isWaxing -> when {
            illumination < 45 -> "🌒" // Waxing Crescent
            illumination in 45..55 -> "🌓" // First Quarter
            else -> "🌔" // Waxing Gibbous
        }
        else -> when { // Waning
            illumination > 55 -> "🌖" // Waning Gibbous
            illumination in 45..55 -> "🌗" // Last Quarter
            else -> "🌘" // Waning Crescent
        }
    }
}

private fun formatSecs(secs: Double): String {
    val days = secs / 86400.0
    val years = days / 365.25

    return when {
        years >= 1_000_000_000.0 -> {
            String.format("%.2f Arab Yrs", years / 1_000_000_000.0)
        }
        years >= 10_000_000.0 -> {
            String.format("%.2f Crore Yrs", years / 10_000_000.0)
        }
        years >= 100_000.0 -> {
            String.format("%.2f Lakh Yrs", years / 100_000.0)
        }
        else -> {
            String.format("%,.0f Yrs", years)
        }
    }
}

// --- STATIC DATA REPOSITORY ---

object CosmicRepo {

    val navagrahas = listOf(
        GrahaData(
            Translatable("Surya", "सूर्य"),
            Translatable("Sun", "सूरज"),
            Translatable("Aditya / Savitr", "आदित्य / सवितृ"),
            Translatable("Soul, King, Vitality, Authority", "आत्मा, राजा, जीवन शक्ति, सत्ता"),
            Translatable(
                "The center of the solar system and the source of all life. In Vedic astrology, he represents the Soul (Atman), the Father, willpower, government, and fame. He governs the bones, eyes, and the heart.",
                "सौरमंडल का केंद्र और समस्त जीवन का स्रोत। वैदिक ज्योतिष में, वह आत्मा, पिता, इच्छाशक्ति, सरकार और यश का प्रतिनिधित्व करते हैं। वे हड्डियों, आंखों और हृदय पर शासन करते हैं।"
            )
        ),
        GrahaData(
            Translatable("Chandra", "चंद्र"),
            Translatable("Moon", "चांद"),
            Translatable("Soma / Rajanipati", "सोम / रजनीपति"),
            Translatable("Mind, Emotions, Queen, Nurture", "मन, भावनाएं, रानी, पोषण"),
            Translatable(
                "The ruler of the mind, psychology, and emotions. Just as the Moon controls the tides, it controls the blood and fluids in the body. Represents the Mother, peace of mind, and comfort.",
                "मन, मनोविज्ञान और भावनाओं का स्वामी। जैसे चंद्रमा ज्वार को नियंत्रित करता है, वैसे ही यह शरीर में रक्त और तरल पदार्थों को नियंत्रित करता है। माता, मानसिक शांति और सुख का प्रतीक है।"
            )
        ),
        GrahaData(
            Translatable("Mangala", "मंगल"),
            Translatable("Mars", "मंगल"),
            Translatable("Skanda / Kartikeya", "स्कंद / कार्तिकेय"),
            Translatable("Energy, War, Courage, Strength", "ऊर्जा, युद्ध, साहस, शक्ति"),
            Translatable(
                "The celestial commander-in-chief. Represents physical strength, technical skills, siblings (brothers), and the drive to overcome obstacles. Governs the bone marrow and muscular system.",
                "आकाशीय सेनापति। शारीरिक शक्ति, तकनीकी कौशल, भाई-बहनों (भाइयों) और बाधाओं को दूर करने की इच्छाशक्ति का प्रतिनिधित्व करता है। अस्थि मज्जा और मांसपेशियों की प्रणाली को नियंत्रित करता है।"
            )
        ),
        GrahaData(
            Translatable("Budha", "बुध"),
            Translatable("Mercury", "बुध"),
            Translatable("Vishnu", "विष्णु"),
            Translatable("Intellect, Speech, Commerce, Logic", "बुद्धि, वाणी, व्यापार, तर्क"),
            Translatable(
                "The messenger of the gods and the prince of planets. He governs intelligence, communication, mathematics, business, and humor. Represents the skin, nervous system, and maternal uncles.",
                "देवताओं के संदेशवाहक और ग्रहों के राजकुमार। वे बुद्धि, संचार, गणित, व्यापार और हास्य को नियंत्रित करते हैं। त्वचा, तंत्रिका तंत्र और मामा का प्रतिनिधित्व करते हैं।"
            )
        ),
        GrahaData(
            Translatable("Brihaspati", "बृहस्पति"),
            Translatable("Jupiter", "गुरु"),
            Translatable("Indra / Brahmanaspati", "इंद्र / ब्रह्मणस्पति"),
            Translatable("Wisdom, Expansion, Luck, Dharma", "ज्ञान, विस्तार, भाग्य, धर्म"),
            Translatable(
                "The Guru of the Devas and the planet of expansion. He brings luck, spiritual knowledge, philosophy, and children. Represents the liver, fat, and hearing. The most benefic planet.",
                "देवताओं के गुरु और विस्तार के ग्रह। वे भाग्य, आध्यात्मिक ज्ञान, दर्शन और संतान सुख लाते हैं। यकृत, वसा और सुनने की शक्ति का प्रतिनिधित्व करते हैं। सबसे शुभ ग्रह।"
            )
        ),
        GrahaData(
            Translatable("Shukra", "शुक्र"),
            Translatable("Venus", "शुक्र"),
            Translatable("Shukracharya", "शुक्राचार्य"),
            Translatable("Love, Beauty, Luxury, Art", "प्रेम, सौंदर्य, विलासिता, कला"),
            Translatable(
                "The Guru of the Asuras. Represents refinement, romance, artistic talents, vehicles, and material pleasures. Governs the reproductive system, kidneys, and the quality of relationships.",
                "असुरों के गुरु। परिष्कार, रोमांस, कलात्मक प्रतिभा, वाहनों और भौतिक सुखों का प्रतिनिधित्व करते हैं। प्रजनन प्रणाली, गुर्दे और रिश्तों की गुणवत्ता को नियंत्रित करते हैं।"
            )
        ),
        GrahaData(
            Translatable("Shani", "शनि"),
            Translatable("Saturn", "शनि"),
            Translatable("Yama / Kurma", "यम / कूर्म"),
            Translatable("Karma, Discipline, Delay, Justice", "कर्म, अनुशासन, विलंब, न्याय"),
            Translatable(
                "The celestial judge and taskmaster. Represents longevity, sorrow, discipline, servants, and the consequences of past karma. He teaches patience through hardship. Governs legs and nerves.",
                "कर्मफल दाता और न्यायाधीश। यह आयु, दुख, अनुशासन, सेवकों और पिछले कर्मों के परिणामों का प्रतिनिधित्व करता है। यह कठिनाइयों के माध्यम से धैर्य सिखाता है। पैरों और नसों को नियंत्रित करता है।"
            )
        ),
        GrahaData(
            Translatable("Rahu", "राहु"),
            Translatable("North Node", "उत्तरी ध्रुव"),
            Translatable("Durga / Serpent Head", "दुर्गा / सर्प शीर्ष"),
            Translatable("Illusion, Obsession, Innovation", "भ्रम, जुनून, नवाचार"),
            Translatable(
                "A shadow planet responsible for eclipses. It represents worldly desires, foreign lands, sudden changes, and technology. It creates smoke, confusion, and breaking of taboos.",
                "ग्रहण के लिए जिम्मेदार छाया ग्रह। यह सांसारिक इच्छाओं, विदेशी भूमि, अचानक परिवर्तन और तकनीकी का प्रतिनिधित्व करता है। यह धुआं, भ्रम और परंपराओं को तोड़ने का कारक है।"
            ),
            isShadow = true
        ),
        GrahaData(
            Translatable("Ketu", "केतु"),
            Translatable("South Node", "दक्षिणी ध्रुव"),
            Translatable("Ganesha / Serpent Tail", "गणेश / सर्प पूंछ"),
            Translatable("Detachment, Moksha, Intuition", "वैराग्य, मोक्ष, अंतर्ज्ञान"),
            Translatable(
                "The headless shadow planet representing liberation. It creates detachment from the material world, psychic abilities, and spiritual insights. Represents the past and electronics.",
                "मुक्ति का प्रतिनिधित्व करने वाला बिना सिर का छाया ग्रह। यह भौतिक संसार से वैराग्य, मानसिक क्षमताओं और आध्यात्मिक अंतर्दृष्टि पैदा करता है। अतीत और इलेक्ट्रॉनिक्स का प्रतीक है।"
            ),
            isShadow = true
        )
    )

    val nakshatras = listOf(
        NakshatraData(
            1,
            Translatable("Ashwini", "अश्विनी"),
            Translatable("Ketu", "केतु"),
            Translatable("Horse Head", "घोड़े का सिर"),
            Translatable("Swift / Healing", "क्षिप्र / उपचारात्मक"),
            Translatable(
                "Ruled by the Ashwini Kumaras (Physicians of Gods). Represents speed, beginnings, and miraculous healing.",
                "अश्विनी कुमारों (देवताओं के चिकित्सक) द्वारा शासित। गति, नई शुरुआत और चमत्कारी उपचार का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            2,
            Translatable("Bharani", "भरणी"),
            Translatable("Venus", "शुक्र"),
            Translatable("Yoni (Female Organ)", "योनि"),
            Translatable("Fierce / Severe", "उग्र / कठोर"),
            Translatable(
                "Ruled by Yama (God of Death). Represents the cycle of birth and death, struggle, and restraint.",
                "यम (मृत्यु के देवता) द्वारा शासित। जन्म और मृत्यु के चक्र, संघर्ष और संयम का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            3,
            Translatable("Krittika", "कृत्तिका"),
            Translatable("Sun", "सूर्य"),
            Translatable("Knife / Razor", "चाकू / उस्तरा"),
            Translatable("Mixed / Sharp", "मिश्रित / तीक्ष्ण"),
            Translatable(
                "Ruled by Agni (Fire). Represents cutting ties, purification, digestion, and determination.",
                "अग्नि देव द्वारा शासित। संबंधों को काटने, शुद्धि, पाचन और दृढ़ संकल्प का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            4,
            Translatable("Rohini", "रोहिणी"),
            Translatable("Moon", "चंद्र"),
            Translatable("Chariot / Cart", "रथ / गाड़ी"),
            Translatable("Fixed / Growth", "स्थिर / विकास"),
            Translatable(
                "Ruled by Prajapati (Creator). Represents growth, fertility, beauty, and material desire.",
                "प्रजापति (सृष्टिकर्ता) द्वारा शासित। विकास, उर्वरता, सौंदर्य और भौतिक इच्छा का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            5,
            Translatable("Mrigashirsha", "मृगशीर्ष"),
            Translatable("Mars", "मंगल"),
            Translatable("Deer's Head", "हिरण का सिर"),
            Translatable("Soft / Mild", "मृदु / कोमल"),
            Translatable(
                "Ruled by Soma (Moon God). Represents searching, curiosity, wandering, and sensitivity.",
                "सोम (चंद्र देव) द्वारा शासित। खोज, जिज्ञासा, भ्रमण और संवेदनशीलता का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            6,
            Translatable("Ardra", "आर्द्रा"),
            Translatable("Rahu", "राहु"),
            Translatable("Teardrop", "आंसू की बूंद"),
            Translatable("Sharp / Dreadful", "तीक्ष्ण / भयानक"),
            Translatable(
                "Ruled by Rudra (Storm God). Represents destruction, storms, tears, and transformation through pain.",
                "रुद्र (तूफान के देवता) द्वारा शासित। विनाश, तूफान, आंसू और दर्द के माध्यम से परिवर्तन का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            7,
            Translatable("Punarvasu", "पुनर्वसु"),
            Translatable("Jupiter", "गुरु"),
            Translatable("Quiver of Arrows", "बाणों का तरकश"),
            Translatable("Movable / Temporary", "चर / अस्थायी"),
            Translatable(
                "Ruled by Aditi (Mother of Gods). Represents renewal, return of light, safety, and benevolence.",
                "अदिति (देवताओं की माता) द्वारा शासित। नवीनीकरण, प्रकाश की वापसी, सुरक्षा और परोपकार का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            8,
            Translatable("Pushya", "पुष्य"),
            Translatable("Saturn", "शनि"),
            Translatable("Flower / Udder", "फूल / थन"),
            Translatable("Swift / Light", "क्षिप्र / लघु"),
            Translatable(
                "Ruled by Brihaspati. The most auspicious star. Represents nourishment, care, and spiritual knowledge.",
                "बृहस्पति द्वारा शासित। सबसे शुभ नक्षत्र। पोषण, देखभाल और आध्यात्मिक ज्ञान का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            9,
            Translatable("Ashlesha", "अश्लेशा"),
            Translatable("Mercury", "बुध"),
            Translatable("Coiled Serpent", "कुंडलित सर्प"),
            Translatable("Sharp / Dreadful", "तीक्ष्ण / भयानक"),
            Translatable(
                "Ruled by the Nagas (Serpents). Represents clinging, manipulation, Kundalini energy, and mysticism.",
                "नागों द्वारा शासित। चिपके रहने, हेरफेर, कुंडली शक्ति और रहस्यवाद का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            10,
            Translatable("Magha", "मघा"),
            Translatable("Ketu", "केतु"),
            Translatable("Royal Throne", "राज सिंहासन"),
            Translatable("Fierce / Severe", "उग्र / कठोर"),
            Translatable(
                "Ruled by the Pitrs (Ancestors). Represents lineage, authority, pride, and traditional values.",
                "पितरों (पूर्वजों) द्वारा शासित। वंश, अधिकार, गौरव और पारंपरिक मूल्यों का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            11,
            Translatable("Purva Phalguni", "पूर्वा फाल्गुनी"),
            Translatable("Venus", "शुक्र"),
            Translatable("Front Legs of Bed", "बिस्तर के आगे के पैर"),
            Translatable("Fierce / Severe", "उग्र / कठोर"),
            Translatable(
                "Ruled by Bhaga (God of Delight). Represents rest, relaxation, romance, and creative procreation.",
                "भग (आनंद के देवता) द्वारा शासित। विश्राम, रोमांस और रचनात्मक प्रजनन का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            12,
            Translatable("Uttara Phalguni", "उत्तरा फाल्गुनी"),
            Translatable("Sun", "सूर्य"),
            Translatable("Back Legs of Bed", "बिस्तर के पीछे के पैर"),
            Translatable("Fixed / Constant", "स्थिर / ध्रुव"),
            Translatable(
                "Ruled by Aryaman. Represents patronage, kindness, contracts, and happy marriage.",
                "अर्यमन द्वारा शासित। संरक्षण, दया, अनुबंध और सुखी विवाह का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            13,
            Translatable("Hasta", "हस्त"),
            Translatable("Moon", "चंद्र"),
            Translatable("Hand / Fist", "हाथ / मुट्ठी"),
            Translatable("Swift / Light", "क्षिप्र / लघु"),
            Translatable(
                "Ruled by Savitur (Sun God). Represents skill with hands, craftsmanship, laughter, and healing.",
                "सवितुर (सूर्य देव) द्वारा शासित। हाथों की कुशलता, शिल्प कौशल, हंसी और उपचार का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            14,
            Translatable("Chitra", "चित्रा"),
            Translatable("Mars", "मंगल"),
            Translatable("Pearl / Jewel", "मोती / रत्न"),
            Translatable("Soft / Mild", "मृदु / कोमल"),
            Translatable(
                "Ruled by Vishwakarma (Celestial Architect). Represents art, design, beauty, and construction.",
                "विश्वकर्मा (दिव्य वास्तुकार) द्वारा शासित। कला, डिजाइन, सौंदर्य और निर्माण का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            15,
            Translatable("Swati", "स्वाति"),
            Translatable("Rahu", "राहु"),
            Translatable("Shoot of Plant", "पौधे का अंकुर"),
            Translatable("Movable / Temporary", "चर / अस्थायी"),
            Translatable(
                "Ruled by Vayu (Wind). Represents independence, freedom, movement, and scattering like the wind.",
                "वायु देव द्वारा शासित। स्वतंत्रता, गति और हवा की तरह बिखरने का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            16,
            Translatable("Vishakha", "विशाखा"),
            Translatable("Jupiter", "गुरु"),
            Translatable("Triumphal Arch", "विजय तोरण"),
            Translatable("Mixed / Sharp", "मिश्रित / तीक्ष्ण"),
            Translatable(
                "Ruled by Indra and Agni. Represents purpose, ambition, focus, and achieving goals collectively.",
                "इंद्र और अग्नि द्वारा शासित। उद्देश्य, महत्वाकांक्षा, एकाग्रता और सामूहिक रूप से लक्ष्य प्राप्त करने का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            17,
            Translatable("Anuradha", "अनुराधा"),
            Translatable("Saturn", "शनि"),
            Translatable("Lotus / Staff", "कमल / दंड"),
            Translatable("Soft / Mild", "मृदु / कोमल"),
            Translatable(
                "Ruled by Mitra (Friendship). Represents devotion, loyalty, friendship, and success after delay.",
                "मित्र (मित्रता के देवता) द्वारा शासित। भक्ति, वफादारी, दोस्ती और देरी के बाद सफलता का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            18,
            Translatable("Jyeshtha", "ज्येष्ठा"),
            Translatable("Mercury", "बुध"),
            Translatable("Earring / Umbrella", "कुंडल / छाता"),
            Translatable("Sharp / Dreadful", "तीक्ष्ण / भयानक"),
            Translatable(
                "Ruled by Indra (King of Gods). Represents seniority, protection, courage, and overcoming enemies.",
                "इंद्र (देवताओं के राजा) द्वारा शासित। वरिष्ठता, सुरक्षा, साहस और शत्रुओं पर विजय का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            19,
            Translatable("Mula", "मूल"),
            Translatable("Ketu", "केतु"),
            Translatable("Tied Roots", "बंधी हुई जड़ें"),
            Translatable("Sharp / Dreadful", "तीक्ष्ण / भयानक"),
            Translatable(
                "Ruled by Nirriti (Destruction). Represents foundations, getting to the root, and breaking things apart.",
                "निरृति (विनाश की देवी) द्वारा शासित। नींव, जड़ तक पहुंचने और चीजों को तोड़ने का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            20,
            Translatable("Purva Ashadha", "पूर्वाषाढ़ा"),
            Translatable("Venus", "शुक्र"),
            Translatable("Winnowing Fan", "सूप (अनाज साफ करने वाला)"),
            Translatable("Fierce / Severe", "उग्र / कठोर"),
            Translatable(
                "Ruled by Apah (Water). Represents invincibility, emotions, purification, and declaring war.",
                "अपः (जल देवता) द्वारा शासित। अजयता, भावनाओं, शुद्धि और युद्ध की घोषणा का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            21,
            Translatable("Uttara Ashadha", "उत्तराषाढ़ा"),
            Translatable("Sun", "सूर्य"),
            Translatable("Elephant Tusk", "हाथी का दांत"),
            Translatable("Fixed / Constant", "स्थिर / ध्रुव"),
            Translatable(
                "Ruled by the Vishwadevas (Universal Gods). Represents permanent victory, dharma, and leadership.",
                "विश्वदेवों (ब्रह्मांडीय देवता) द्वारा शासित। स्थायी विजय, धर्म और नेतृत्व का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            22,
            Translatable("Shravana", "श्रवण"),
            Translatable("Moon", "चंद्र"),
            Translatable("Ear / Three Footsteps", "कान / तीन पदचिह्न"),
            Translatable("Movable / Temporary", "चर / अस्थायी"),
            Translatable(
                "Ruled by Vishnu. Represents listening, learning, oral tradition, and preserving knowledge.",
                "भगवान विष्णु द्वारा शासित। सुनने, सीखने, मौखिक परंपरा और ज्ञान को संरक्षित करने का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            23,
            Translatable("Dhanishta", "धनिष्ठा"),
            Translatable("Mars", "मंगल"),
            Translatable("Drum / Flute", "ढोल / बांसुरी"),
            Translatable("Movable / Temporary", "चर / अस्थायी"),
            Translatable(
                "Ruled by the Vasus (Elemental Gods). Represents wealth, rhythm, music, and fame.",
                "वसुओं (तत्वों के देवता) द्वारा शासित। धन, लय, संगीत और प्रसिद्धि का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            24,
            Translatable("Shatabhisha", "शतभिषा"),
            Translatable("Rahu", "राहु"),
            Translatable("Empty Circle", "खाली वृत्त"),
            Translatable("Movable / Temporary", "चर / अस्थायी"),
            Translatable(
                "Ruled by Varuna (Ocean God). Represents healing, secrecy, medicines, and 100 physicians.",
                "वरुण (महासागर के देवता) द्वारा शासित। उपचार, गोपनीयता, दवाओं और 100 चिकित्सकों का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            25,
            Translatable("Purva Bhadrapada", "पूर्वा भाद्रपद"),
            Translatable("Jupiter", "गुरु"),
            Translatable("Sword / Two Faces", "तलवार / दो चेहरे"),
            Translatable("Fierce / Severe", "उग्र / कठोर"),
            Translatable(
                "Ruled by Aja Ekapada (One-footed Goat). Represents fire, penance, and spiritual elevation through difficulty.",
                "अज एकपाद (एक पैर वाले बकरे) द्वारा शासित। अग्नि, तपस्या और कठिनाई के माध्यम से आध्यात्मिक उत्थान का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            26,
            Translatable("Uttara Bhadrapada", "उत्तरभाद्रपदा"),
            Translatable("Saturn", "शनि"),
            Translatable("Twins / Snake in Water", "जुड़वाँ / पानी में सांप"),
            Translatable("Fixed / Constant", "स्थिर / ध्रुव"),
            Translatable(
                "Ruled by Ahir Budhnya (Serpent of the Deep). Represents deep wisdom, rain, and kundalini.",
                "अह्र बुध्न्य (गहरे पानी के सर्प) द्वारा शासित। गहरे ज्ञान, वर्षा और कुंडली का प्रतिनिधित्व करता है।"
            )
        ),
        NakshatraData(
            27,
            Translatable("Revati", "रेवती"),
            Translatable("Mercury", "बुध"),
            Translatable("Fish / Drum", "मछली / नगाड़ा"),
            Translatable("Soft / Mild", "मृदु / कोमल"),
            Translatable(
                "Ruled by Pushan (Protector). Represents nourishment, safe travel, wealth, and the final journey.",
                "पूषन (रक्षक) द्वारा शासित। पोषण, सुरक्षित यात्रा, धन और अंतिम यात्रा का प्रतिनिधित्व करता है।"
            )
        )
    )

    val stellarObjects = listOf(
        StellarObjectData(
            Translatable("Nebula", "निहारिका"),
            "Birth",
            Translatable(
                "A giant cloud of dust and gas in space. Gravity pulls the dust and gas together to form stars. It is the cosmic nursery.",
                "अंतरिक्ष में धूल और गैस का एक विशाल बादल। गुरुत्वाकर्षण धूल और गैस को एक साथ खींचकर तारों का निर्माण करता है। यह ब्रह्मांडीय नर्सरी है।"
            ),
            Translatable(
                "Hiranyagarbha (The Golden Womb). The source of all creation described in Rig Veda.",
                "हिरण्यगर्भ (स्वर्ण गर्भ)। ऋग्वेद में वर्णित समस्त सृष्टि का स्रोत।"
            ),
            Color(0xFF8E24AA) // Purple
        ),
        StellarObjectData(
            Translatable("Protostar", "आदितारा"),
            "Formation",
            Translatable(
                "A contracting mass of gas that represents an early stage in the formation of a star, before nucleosynthesis has begun.",
                "गैस का एक सिकुड़ता हुआ द्रव्यमान जो तारे के निर्माण के शुरुआती चरण का प्रतिनिधित्व करता है, इससे पहले कि नाभिकीय संलयन शुरू हो।"
            ),
            null,
            Color(0xFFFF9800) // Orange
        ),
        StellarObjectData(
            Translatable("Main Sequence Star", "मुख्य तारा"),
            "Stable",
            Translatable(
                "A stable star that is fusing hydrogen into helium in its core, releasing massive energy. Our Sun is a prime example.",
                "एक स्थिर तारा जो अपने कोर में हाइड्रोजन को हीलियम में बदल रहा है, जिससे भारी ऊर्जा निकलती है। हमारा सूर्य इसका एक प्रमुख उदाहरण है।"
            ),
            Translatable("Surya / Aditya (The Sustainer)", "सूर्य / आदित्य (पालनकर्ता)"),
            Color(0xFFFFC107) // Amber/Gold
        ),
        StellarObjectData(
            Translatable("Red Giant", "लाल दानव"),
            "Aging",
            Translatable(
                "A dying star in the last stages of stellar evolution. It runs out of hydrogen fuel and expands to a massive size, engulfing planets.",
                "तारकीय विकास के अंतिम चरणों में एक मरता हुआ तारा। इसका हाइड्रोजन ईंधन खत्म हो जाता है और यह विशाल आकार में फैल जाता है, ग्रहों को निगल जाता है।"
            ),
            Translatable("Vriddha Agni (Aged Fire)", "वृद्ध अग्नि"),
            Color(0xFFD32F2F) // Red
        ),
        StellarObjectData(
            Translatable("Supernova", "महाविस्फोट"),
            "Explosion",
            Translatable(
                "A powerful and luminous stellar explosion. This transient astronomical event occurs during the last evolutionary stages of a massive star.",
                "एक शक्तिशाली और चमकदार तारकीय विस्फोट। यह अस्थायी खगोलीय घटना एक विशाल तारे के अंतिम विकास चरणों के दौरान होती है।"
            ),
            Translatable("Pralaya / Rudra Tandava (Dance of Destruction)", "प्रलय / रुद्र तांडव (विनाश का नृत्य)"),
            Color(0xFFC62828) // Deep Red
        ),
        StellarObjectData(
            Translatable("Neutron Star", "न्यूट्रॉन तारा"),
            "Remnant",
            Translatable(
                "Collapsed core of a massive supergiant star. It is incredibly dense; a sugar-cube-sized amount of neutron star material would weigh a billion tons.",
                "एक विशाल महाकाय तारे का ढह गया कोर। यह अविश्वसनीय रूप से घना है; एक चीनी के टुकड़े के आकार के न्यूट्रॉन तारे का वजन एक अरब टन होगा।"
            ),
            Translatable("Vajra (The Indestructible Thunderbolt)", "वज्र (अविनाशी अस्त्र)"),
            Color(0xFF039BE5) // Light Blue
        ),
        StellarObjectData(
            Translatable("Black Hole", "कृष्ण विवर"),
            "Singularity",
            Translatable(
                "A region of spacetime where gravity is so strong that nothing—no particles or even electromagnetic radiation such as light—can escape from it.",
                "स्पेस-टाइम का एक क्षेत्र जहां गुरुत्वाकर्षण इतना मजबूत होता है कि कुछ भी—कोई कण या प्रकाश भी—इससे बच नहीं सकता।"
            ),
            Translatable("Mahakala (The Great Time / The End)", "महाकाल (समय का अंत)"),
            Color(0xFF455A64) // Blue Gray
        ),
        StellarObjectData(
            Translatable("Dark Matter", "अदृश्य पदार्थ"),
            "Invisible",
            Translatable(
                "A hypothetical form of matter that is thought to account for approximately 85% of the matter in the universe. It is invisible but has gravity.",
                "पदार्थ का एक काल्पनिक रूप जो ब्रह्मांड में लगभग 85% पदार्थ का हिस्सा माना जाता है। यह अदृश्य है लेकिन इसमें गुरुत्वाकर्षण है।"
            ),
            Translatable("Maya / Avyakta (The Unmanifest Illusion)", "माया / अव्यक्त (अप्रकट भ्रम)"),
            Color(0xFF607D8B) // Slate
        )
    )

    val philosophy = listOf(
        PhilosophyPoint(
            Translatable("The Multiverse", "अनंत ब्रह्मांड"),
            "Modern Physics (String Theory & Inflation) suggests a 'Landscape' of infinite bubble universes with different physical laws.",
            "The Puranas describe 'Koti Koti Brahmanda' (Billions of Universes) emerging from the pores of Maha-Vishnu like bubbles.",
            Icons.Default.BubbleChart
        ),
        PhilosophyPoint(
            Translatable("Time Relativity", "समय सापेक्षता"),
            "Einstein's Theory of Relativity proves time is not absolute. Time slows down near massive gravity or at high speeds (Time Dilation).",
            "Vedic texts state 1 Day of Brahma = 4.32 Billion Earth Years. The story of King Kakudmi confirms time flows differently in Brahmaloka.",
            Icons.Default.Timelapse
        ),
        PhilosophyPoint(
            Translatable("Consciousness", "चेतना"),
            "Quantum mechanics (Observer Effect) implies consciousness alters reality. Panpsychism suggests the universe itself may be conscious.",
            "Vedanta teaches that the universe is a manifestation of Consciousness (Chit). The primordial vibration 'Om' connects everything.",
            Icons.Default.Psychology
        ),
        PhilosophyPoint(
            Translatable("Cyclic Universe", "चक्रीय ब्रह्मांड"),
            "The Oscillating Universe theory suggests the Big Bang is followed by a Big Crunch, repeating infinitely.",
            "Time is cyclical (Kalachakra). Srishti (Creation) is followed by Pralaya (Dissolution) in an eternal cycle of Brahma's days and nights.",
            Icons.Default.Loop
        )
    )

    val lokas = listOf(
        // --- UPPER WORLDS (URDHVA LOKAS) ---
        LokaData(
            Translatable("Satyaloka", "सत्यलोक"),
            Translatable(
                "The realm of Brahma, the Creator. The highest plane of existence characterized by truth and pure consciousness. One reaches here after intense spiritual evolution.",
                "ब्रह्मा का निवास। सत्य और शुद्ध चेतना से युक्त अस्तित्व का उच्चतम स्तर। गहन आध्यात्मिक विकास के बाद ही कोई यहाँ पहुँचता है।"
            ),
            true
        ),
        LokaData(
            Translatable("Tapoloka", "तपोलोक"),
            Translatable(
                "The realm of Tapas (Penance). Inhabited by immortal sages (Vairagis) who perform intense meditation and are untouched by cosmic destruction.",
                "तपस्या का लोक। यहाँ अमर ऋषि (वैरागी) निवास करते हैं जो कठोर ध्यान करते हैं और ब्रह्मांडीय विनाश से अछूते रहते हैं।"
            ),
            true
        ),
        LokaData(
            Translatable("Janaloka", "जनलोक"),
            Translatable(
                "The realm of the Sons of Brahma (Kumara Sages). A place of immense delight, purity, and celibacy.",
                "ब्रह्मा के पुत्रों (सनत कुमारों) का लोक। यह अपार आनंद, पवित्रता और ब्रह्मचर्य का स्थान है।"
            ),
            true
        ),
        LokaData(
            Translatable("Maharloka", "महर्लोक"),
            Translatable(
                "The abode of great saints and rishis like Markandeya who move here to survive the destruction of the lower worlds.",
                "महान संतों और ऋषियों (जैसे मार्कंडेय) का निवास, जो निचले लोकों के विनाश से बचने के लिए यहाँ चले आते हैं।"
            ),
            true
        ),
        LokaData(
            Translatable("Swargaloka", "स्वर्गलोक"),
            Translatable(
                "Heaven. The realm of Indra and the Devas, filled with celestial gardens (Nandana), nectar (Soma), and sensory pleasures.",
                "स्वर्ग। इंद्र और देवताओं का लोक, जो दिव्य उद्यानों (नंदन), अमृत (सोम) और इंद्रिय सुखों से भरा है।"
            ),
            true
        ),
        LokaData(
            Translatable("Bhuvarloka", "भुवर्लोक"),
            Translatable(
                "The atmospheric space between Earth and the Sun. Abode of semi-divine beings (Siddhas, Yakshas) and spirits.",
                "पृथ्वी और सूर्य के बीच का वायुमंडलीय स्थान। यह सिद्धों, यक्षों और अर्ध-दिव्य प्राणियों का निवास स्थान है।"
            ),
            true
        ),
        LokaData(
            Translatable("Bhuloka", "भूलोक"),
            Translatable(
                "The Earth plane. The realm of physical matter, mortal beings, and the active balance of karma.",
                "पृथ्वी लोक। भौतिक पदार्थ, नश्वर प्राणियों और कर्म के सक्रिय संतुलन का क्षेत्र।"
            ),
            true
        ),

        // --- LOWER WORLDS (ADHO LOKAS) ---
        LokaData(
            Translatable("Atala", "अतल"),
            Translatable(
                "First lower world. Ruled by Bala, son of Maya. A place of seduction, mystic powers, and illusion.",
                "प्रथम पाताल। माया के पुत्र बाला द्वारा शासित। यह मोह, रहस्यमयी शक्तियों और भ्रम का स्थान है।"
            ),
            false
        ),
        LokaData(
            Translatable("Vitala", "वितल"),
            Translatable(
                "Ruled by Lord Shiva as Hatakeshwara. Residents here are adorned with gold from the Hataki river and live in pleasure.",
                "हाटकेश्वर रूप में भगवान शिव द्वारा शासित। यहाँ के निवासी हाटकी नदी के सोने से सजे रहते हैं और विलास में जीते हैं।"
            ),
            false
        ),
        LokaData(
            Translatable("Sutala", "सुतल"),
            Translatable(
                "Ruled by the pious Demon King Bali. It is said to be more opulent than Heaven due to Lord Vishnu's blessing.",
                "पवित्र असुर राजा बलि द्वारा शासित। भगवान विष्णु के आशीर्वाद के कारण इसे स्वर्ग से भी अधिक वैभवशाली कहा जाता है।"
            ),
            false
        ),
        LokaData(
            Translatable("Talatala", "तलातल"),
            Translatable(
                "The realm of the Architect Maya Danava. Known for advanced magic, technology, and sorcery.",
                "वास्तुकार माया दानव का क्षेत्र। यह उन्नत जादू, तकनीक और तंत्र-मंत्र के लिए जाना जाता है।"
            ),
            false
        ),
        LokaData(
            Translatable("Mahatala", "महातल"),
            Translatable(
                "The abode of the great many-hooded Nagas (Serpents) who live in peace and luxury, devoid of fear.",
                "महान बहु-फन वाले नागों का निवास जो बिना किसी भय के शांति और विलासिता में रहते हैं।"
            ),
            false
        ),
        LokaData(
            Translatable("Rasatala", "रसातल"),
            Translatable(
                "Home of the Danavas and Daityas (Demons). They are powerful enemies of the Devas and live in burrows.",
                "दानवों और दैत्यों का घर। वे देवताओं के शक्तिशाली शत्रु हैं और यहाँ बिलों में रहते हैं।"
            ),
            false
        ),
        LokaData(
            Translatable("Patala", "पाताल"),
            Translatable(
                "The lowest realm, ruled by Vasuki, King of Nagas. It is illuminated solely by the gems on the hoods of serpents.",
                "सबसे निचला लोक, नागराज वासुकी द्वारा शासित। यह केवल नागों के फनों पर स्थित मणियों के प्रकाश से प्रकाशित होता है।"
            ),
            false
        )
    )

    val choghadiyaList = listOf(
        CosmicTerm("Amrit (Nectar)", "अमृत - Best"), CosmicTerm("Shubh (Auspicious)", "शुभ - Good"),
        CosmicTerm("Labh (Gain)", "लाभ - Good"), CosmicTerm("Char (Mobile)", "चर - Neutral"),
        CosmicTerm("Udveg (Anxiety)", "उद्वेग - Bad"), CosmicTerm("Rog (Disease)", "रोग - Bad"),
        CosmicTerm("Kaal (Loss)", "काल - Bad")
    )

    val nakshatrasRichList = listOf(
        RichCosmicData("1. Ashwini", "अश्विनी", mapOf("Lord" to "Ketu", "Deity" to "Ashwini Kumaras", "Symbol" to "Horse Head", "Gana" to "Deva", "Animal" to "Male Horse", "Yoni" to "Ashwa", "Nadi" to "Vata", "Varna" to "Vaishya", "Guna" to "Tamas", "Tree" to "Strychnos nux-vomica", "Shakti" to "Power to quickly heal")),
        RichCosmicData("2. Bharani", "भरणी", mapOf("Lord" to "Venus", "Deity" to "Yama", "Symbol" to "Yoni", "Gana" to "Manushya", "Animal" to "Male Elephant", "Yoni" to "Gaja", "Nadi" to "Pitta", "Varna" to "Mleccha", "Guna" to "Rajas", "Tree" to "Emblica officinalis", "Shakti" to "Power to cleanse and remove impurities")),
        RichCosmicData("3. Krittika", "कृत्तिका", mapOf("Lord" to "Sun", "Deity" to "Agni", "Symbol" to "Razor", "Gana" to "Rakshasa", "Animal" to "Female Sheep", "Yoni" to "Mesha", "Nadi" to "Kapha", "Varna" to "Brahmin", "Guna" to "Rajas", "Tree" to "Ficus racemosa", "Shakti" to "Power to burn/purify")),
        RichCosmicData("4. Rohini", "रोहिणी", mapOf("Lord" to "Moon", "Deity" to "Brahma", "Symbol" to "Chariot", "Gana" to "Manushya", "Animal" to "Male Serpent", "Yoni" to "Sarpa", "Nadi" to "Kapha", "Varna" to "Shudra", "Guna" to "Rajas", "Tree" to "Syzygium cumini", "Shakti" to "Power to grow and create")),
        RichCosmicData("5. Mrigashirsha", "मृगशीर्ष", mapOf("Lord" to "Mars", "Deity" to "Soma", "Symbol" to "Deer Head", "Gana" to "Deva", "Animal" to "Female Serpent", "Yoni" to "Sarpa", "Nadi" to "Pitta", "Varna" to "Farmer", "Guna" to "Tamas", "Tree" to "Acacia catechu", "Shakti" to "Power to give fulfillment")),
        RichCosmicData("6. Ardra", "आर्द्रा", mapOf("Lord" to "Rahu", "Deity" to "Rudra", "Symbol" to "Teardrop", "Gana" to "Rakshasa", "Animal" to "Female Dog", "Yoni" to "Shvana", "Nadi" to "Vata", "Varna" to "Butcher", "Guna" to "Tamas", "Tree" to "Aquilaria agallocha", "Shakti" to "Power to make effort")),
        RichCosmicData("7. Punarvasu", "पुनर्वसु", mapOf("Lord" to "Jupiter", "Deity" to "Aditi", "Symbol" to "Bow & Quiver", "Gana" to "Deva", "Animal" to "Female Cat", "Yoni" to "Marjara", "Nadi" to "Vata", "Varna" to "Vaishya", "Guna" to "Sattva", "Tree" to "Bambusa arundinacea", "Shakti" to "Power to gain wealth or substance")),
        RichCosmicData("8. Pushya", "पुष्य", mapOf("Lord" to "Saturn", "Deity" to "Brihaspati", "Symbol" to "Cow Udder", "Gana" to "Deva", "Animal" to "Male Goat", "Yoni" to "Aja", "Nadi" to "Pitta", "Varna" to "Kshatriya", "Guna" to "Tamas", "Tree" to "Ficus religiosa", "Shakti" to "Power to create spiritual energy")),
        RichCosmicData("9. Ashlesha", "आश्लेषा", mapOf("Lord" to "Mercury", "Deity" to "Nagas", "Symbol" to "Serpent", "Gana" to "Rakshasa", "Animal" to "Male Cat", "Yoni" to "Marjara", "Nadi" to "Kapha", "Varna" to "Mleccha", "Guna" to "Sattva", "Tree" to "Mesua ferrea", "Shakti" to "Power to inflict with poison")),
        RichCosmicData("10. Magha", "मघा", mapOf("Lord" to "Ketu", "Deity" to "Pitris", "Symbol" to "Royal Throne", "Gana" to "Rakshasa", "Animal" to "Male Rat", "Yoni" to "Mushika", "Nadi" to "Kapha", "Varna" to "Shudra", "Guna" to "Tamas", "Tree" to "Ficus benghalensis", "Shakti" to "Power to leave the body")),
        RichCosmicData("11. Purva Phalguni", "पूर्व फाल्गुनी", mapOf("Lord" to "Venus", "Deity" to "Bhaga", "Symbol" to "Front Legs of Bed", "Gana" to "Manushya", "Animal" to "Female Rat", "Yoni" to "Mushika", "Nadi" to "Pitta", "Varna" to "Brahmin", "Guna" to "Rajas", "Tree" to "Butea monosperma", "Shakti" to "Power of procreation")),
        RichCosmicData("12. Uttara Phalguni", "उत्तर फाल्गुनी", mapOf("Lord" to "Sun", "Deity" to "Aryaman", "Symbol" to "Back Legs of Bed", "Gana" to "Manushya", "Animal" to "Male Bull", "Yoni" to "Gau", "Nadi" to "Vata", "Varna" to "Kshatriya", "Guna" to "Rajas", "Tree" to "Ficus microcarpa", "Shakti" to "Power of accumulation")),
        RichCosmicData("13. Hasta", "हस्ता", mapOf("Lord" to "Moon", "Deity" to "Savitar", "Symbol" to "Hand or Fist", "Gana" to "Deva", "Animal" to "Female Buffalo", "Yoni" to "Mahisha", "Nadi" to "Vata", "Varna" to "Vaishya", "Guna" to "Rajas", "Tree" to "Jasminum grandiflorum", "Shakti" to "Power to manifest what one seeks")),
        RichCosmicData("14. Chitra", "चित्रा", mapOf("Lord" to "Mars", "Deity" to "Vishvakarma", "Symbol" to "Pearl", "Gana" to "Rakshasa", "Animal" to "Female Tiger", "Yoni" to "Vyaghra", "Nadi" to "Pitta", "Varna" to "Farmer", "Guna" to "Tamas", "Tree" to "Aegle marmelos", "Shakti" to "Power to accumulate merit in life")),
        RichCosmicData("15. Swati", "स्वाती", mapOf("Lord" to "Rahu", "Deity" to "Vayu", "Symbol" to "Shoot of Plant", "Gana" to "Deva", "Animal" to "Male Buffalo", "Yoni" to "Mahisha", "Nadi" to "Kapha", "Varna" to "Butcher", "Guna" to "Tamas", "Tree" to "Terminalia arjuna", "Shakti" to "Power to scatter like the wind")),
        RichCosmicData("16. Vishakha", "विशाखा", mapOf("Lord" to "Jupiter", "Deity" to "Indra/Agni", "Symbol" to "Triumphal Arch", "Gana" to "Rakshasa", "Animal" to "Male Tiger", "Yoni" to "Vyaghra", "Nadi" to "Kapha", "Varna" to "Mleccha", "Guna" to "Sattva", "Tree" to "Feronia elephantum", "Shakti" to "Power to achieve many things")),
        RichCosmicData("17. Anuradha", "अनुराधा", mapOf("Lord" to "Saturn", "Deity" to "Mitra", "Symbol" to "Lotus", "Gana" to "Deva", "Animal" to "Female Deer", "Yoni" to "Mriga", "Nadi" to "Pitta", "Varna" to "Shudra", "Guna" to "Tamas", "Tree" to "Mimusops elengi", "Shakti" to "Power of worship")),
        RichCosmicData("18. Jyeshtha", "ज्येष्ठा", mapOf("Lord" to "Mercury", "Deity" to "Indra", "Symbol" to "Earring", "Gana" to "Rakshasa", "Animal" to "Male Deer", "Yoni" to "Mriga", "Nadi" to "Vata", "Varna" to "Farmer", "Guna" to "Sattva", "Tree" to "Pinus roxburghii", "Shakti" to "Power to rise, conquer, and gain courage")),
        RichCosmicData("19. Mula", "मूल", mapOf("Lord" to "Ketu", "Deity" to "Nirriti", "Symbol" to "Tied Roots", "Gana" to "Rakshasa", "Animal" to "Male Dog", "Yoni" to "Shvana", "Nadi" to "Vata", "Varna" to "Butcher", "Guna" to "Rajas", "Tree" to "Boswellia serrata", "Shakti" to "Power to ruin or destroy")),
        RichCosmicData("20. Purva Ashadha", "पूर्वाषाढ़ा", mapOf("Lord" to "Venus", "Deity" to "Apas", "Symbol" to "Elephant Tusk", "Gana" to "Manushya", "Animal" to "Male Monkey", "Yoni" to "Vanara", "Nadi" to "Pitta", "Varna" to "Brahmin", "Guna" to "Tamas", "Tree" to "Calamus rotang", "Shakti" to "Power of invigoration")),
        RichCosmicData("21. Uttara Ashadha", "उत्तराषाढ़ा", mapOf("Lord" to "Sun", "Deity" to "Vishwadevas", "Symbol" to "Elephant Tusk", "Gana" to "Manushya", "Animal" to "Female Mongoose", "Yoni" to "Nakula", "Nadi" to "Kapha", "Varna" to "Kshatriya", "Guna" to "Sattva", "Tree" to "Artocarpus heterophyllus", "Shakti" to "Power to grant an unchallengeable victory")),
        RichCosmicData("22. Shravana", "श्रवण", mapOf("Lord" to "Moon", "Deity" to "Vishnu", "Symbol" to "Ear", "Gana" to "Deva", "Animal" to "Female Monkey", "Yoni" to "Vanara", "Nadi" to "Kapha", "Varna" to "Mleccha", "Guna" to "Rajas", "Tree" to "Calotropis gigantea", "Shakti" to "Power of connection")),
        RichCosmicData("23. Dhanishta", "धनिष्ठा", mapOf("Lord" to "Mars", "Deity" to "Vasus", "Symbol" to "Drum", "Gana" to "Rakshasa", "Animal" to "Female Lion", "Yoni" to "Simha", "Nadi" to "Pitta", "Varna" to "Farmer", "Guna" to "Tamas", "Tree" to "Prosopis cineraria", "Shakti" to "Power to give abundance and fame")),
        RichCosmicData("24. Shatabhisha", "शतभिषा", mapOf("Lord" to "Rahu", "Deity" to "Varuna", "Symbol" to "Empty Circle", "Gana" to "Rakshasa", "Animal" to "Female Horse", "Yoni" to "Ashwa", "Nadi" to "Vata", "Varna" to "Butcher", "Guna" to "Tamas", "Tree" to "Anthocephalus cadamba", "Shakti" to "Power of healing")),
        RichCosmicData("25. Purva Bhadrapada", "पूर्वभाद्रपदा", mapOf("Lord" to "Jupiter", "Deity" to "Aja Ekapada", "Symbol" to "Swords", "Gana" to "Manushya", "Animal" to "Male Lion", "Yoni" to "Simha", "Nadi" to "Vata", "Varna" to "Brahmin", "Guna" to "Sattva", "Tree" to "Mangifera indica", "Shakti" to "Power of spiritual fire")),
        RichCosmicData("26. Uttara Bhadrapada", "उत्तरभाद्रपदा", mapOf("Lord" to "Saturn", "Deity" to "Ahir Budhyana", "Symbol" to "Twins", "Gana" to "Manushya", "Animal" to "Female Cow", "Yoni" to "Gau", "Nadi" to "Pitta", "Varna" to "Kshatriya", "Guna" to "Tamas", "Tree" to "Azadirachta indica", "Shakti" to "Power to bring rain")),
        RichCosmicData("27. Revati", "रेवती", mapOf("Lord" to "Mercury", "Deity" to "Pushan", "Symbol" to "Fish", "Gana" to "Deva", "Animal" to "Female Elephant", "Yoni" to "Gaja", "Nadi" to "Kapha", "Varna" to "Shudra", "Guna" to "Sattva", "Tree" to "Madhuca longifolia", "Shakti" to "Power of nourishment"))
    )

    val navagrahaList = listOf(
        RichCosmicData("1. Surya (Sun)", "सूर्य", mapOf("Role" to "Soul / King", "Mantra" to "Om Suryaya Namaha", "Color" to "Orange/Red", "Gem" to "Ruby", "Metal" to "Gold", "Direction" to "East")),
        RichCosmicData("2. Chandra (Moon)", "चन्द्र", mapOf("Role" to "Mind / Queen", "Mantra" to "Om Somaya Namaha", "Color" to "White", "Gem" to "Pearl", "Metal" to "Silver", "Direction" to "North-West")),
        RichCosmicData("3. Mangala (Mars)", "मंगल", mapOf("Role" to "Energy / Commander", "Mantra" to "Om Bhaumaya Namaha", "Color" to "Red", "Gem" to "Red Coral", "Metal" to "Copper", "Direction" to "South")),
        RichCosmicData("4. Budha (Mercury)", "बुध", mapOf("Role" to "Intellect / Prince", "Mantra" to "Om Budhaya Namaha", "Color" to "Green", "Gem" to "Emerald", "Metal" to "Brass", "Direction" to "North")),
        RichCosmicData("5. Brihaspati (Jupiter)", "बृहस्पति", mapOf("Role" to "Wisdom / Guru", "Mantra" to "Om Brihaspataye Namaha", "Color" to "Yellow", "Gem" to "Yellow Sapphire", "Metal" to "Gold", "Direction" to "North-East")),
        RichCosmicData("6. Shukra (Venus)", "शुक्र", mapOf("Role" to "Desire / Advisor", "Mantra" to "Om Shukraya Namaha", "Color" to "White/Pink", "Gem" to "Diamond", "Metal" to "Silver", "Direction" to "South-East")),
        RichCosmicData("7. Shani (Saturn)", "शनि", mapOf("Role" to "Karma / Servant", "Mantra" to "Om Shanaye Namaha", "Color" to "Black/Blue", "Gem" to "Blue Sapphire", "Metal" to "Iron", "Direction" to "West")),
        RichCosmicData("8. Rahu (North Node)", "राहु", mapOf("Role" to "Illusion / Shadow", "Mantra" to "Om Rahave Namaha", "Color" to "Smoky", "Gem" to "Hessonite", "Metal" to "Lead", "Direction" to "South-West")),
        RichCosmicData("9. Ketu (South Node)", "केतु", mapOf("Role" to "Liberation / Shadow", "Mantra" to "Om Ketave Namaha", "Color" to "Grey/Multi", "Gem" to "Cat's Eye", "Metal" to "Iron", "Direction" to "Nadir"))
    )

    val officialPlanetsList = listOf(
        RichCosmicData("1. Mercury", "बुध", mapOf("Type" to "Terrestrial", "Distance from Sun" to "57.9M km", "Day" to "59 Earth days", "Year" to "88 Earth days", "Moons" to "0")),
        RichCosmicData("2. Venus", "शुक्र", mapOf("Type" to "Terrestrial", "Distance from Sun" to "108.2M km", "Day" to "243 Earth days", "Year" to "225 Earth days", "Moons" to "0")),
        RichCosmicData("3. Earth", "पृथ्वी", mapOf("Type" to "Terrestrial", "Distance from Sun" to "149.6M km", "Day" to "24 hours", "Year" to "365.25 days", "Moons" to "1")),
        RichCosmicData("4. Mars", "मंगल", mapOf("Type" to "Terrestrial", "Distance from Sun" to "227.9M km", "Day" to "24.6 hours", "Year" to "687 Earth days", "Moons" to "2")),
        RichCosmicData("5. Jupiter", "बृहस्पति", mapOf("Type" to "Gas Giant", "Distance from Sun" to "778.5M km", "Day" to "10 hours", "Year" to "11.8 Earth years", "Moons" to "95")),
        RichCosmicData("6. Saturn", "शनि", mapOf("Type" to "Gas Giant", "Distance from Sun" to "1.4B km", "Day" to "10.7 hours", "Year" to "29.4 Earth years", "Moons" to "146")),
        RichCosmicData("7. Uranus", "अरुण", mapOf("Type" to "Ice Giant", "Distance from Sun" to "2.9B km", "Day" to "17 hours", "Year" to "84 Earth years", "Moons" to "28")),
        RichCosmicData("8. Neptune", "वरुण", mapOf("Type" to "Ice Giant", "Distance from Sun" to "4.5B km", "Day" to "16 hours", "Year" to "165 Earth years", "Moons" to "16"))
    )

    val rashiRichList = listOf(
        RichCosmicData("Mesha (Aries)", "मेष", mapOf("Lord" to "Mars", "Element" to "Fire", "Nature" to "Movable", "Symbol" to "Ram")),
        RichCosmicData("Vrishabha (Taurus)", "वृषभ", mapOf("Lord" to "Venus", "Element" to "Earth", "Nature" to "Fixed", "Symbol" to "Bull")),
        RichCosmicData("Mithuna (Gemini)", "मिथुन", mapOf("Lord" to "Mercury", "Element" to "Air", "Nature" to "Dual", "Symbol" to "Twins")),
        RichCosmicData("Karka (Cancer)", "कर्क", mapOf("Lord" to "Moon", "Element" to "Water", "Nature" to "Movable", "Symbol" to "Crab")),
        RichCosmicData("Simha (Leo)", "सिंह", mapOf("Lord" to "Sun", "Element" to "Fire", "Nature" to "Fixed", "Symbol" to "Lion")),
        RichCosmicData("Kanya (Virgo)", "कन्या", mapOf("Lord" to "Mercury", "Element" to "Earth", "Nature" to "Dual", "Symbol" to "Virgin")),
        RichCosmicData("Tula (Libra)", "तुला", mapOf("Lord" to "Venus", "Element" to "Air", "Nature" to "Movable", "Symbol" to "Scales")),
        RichCosmicData("Vrishchika (Scorpio)", "वृश्चिक", mapOf("Lord" to "Mars/Ketu", "Element" to "Water", "Nature" to "Fixed", "Symbol" to "Scorpion")),
        RichCosmicData("Dhanu (Sagittarius)", "धनु", mapOf("Lord" to "Jupiter", "Element" to "Fire", "Nature" to "Dual", "Symbol" to "Archer")),
        RichCosmicData("Makara (Capricorn)", "मकर", mapOf("Lord" to "Saturn", "Element" to "Earth", "Nature" to "Movable", "Symbol" to "Sea-Goat")),
        RichCosmicData("Kumbha (Aquarius)", "कुम्भ", mapOf("Lord" to "Saturn/Rahu", "Element" to "Air", "Nature" to "Fixed", "Symbol" to "Water-Bearer")),
        RichCosmicData("Mina (Pisces)", "मीन", mapOf("Lord" to "Jupiter", "Element" to "Water", "Nature" to "Dual", "Symbol" to "Fishes"))
    )
}

// ==========================================
// 2. MAIN SCREEN COMPOSABLE
// ==========================================

class StarScreen {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun Content() {
        // --- STATE FOR LANGUAGE TOGGLE ---
        var isHindi by remember { mutableStateOf(false) }

        // Theme Constants
        val bgPrimary = Color(0xFFFAFAFA)
        val textSecondary = Color(0xFF757575)
        val accentColor = Color(0xFF1A237E)

        val scrollState = androidx.compose.foundation.lazy.rememberLazyListState()

        Scaffold(
            containerColor = bgPrimary,
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                "BRAHMANDA",
                                style = MaterialTheme.typography.titleLarge,
                                fontFamily = FontFamily.Serif,
                                letterSpacing = 4.sp,
                                color = accentColor,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                if (isHindi) "ब्रह्मांडीय विश्वकोश" else "COSMIC ENCYCLOPEDIA",
                                style = MaterialTheme.typography.labelSmall,
                                color = textSecondary,
                                letterSpacing = 2.sp
                            )
                        }
                    },
                    actions = {
                        // LANGUAGE TOGGLE BUTTON
                        TextButton(onClick = { isHindi = !isHindi }) {
                            Text(
                                text = if (isHindi) "EN" else "HI",
                                fontWeight = FontWeight.Bold,
                                color = accentColor
                            )
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = Color.White
                    ),
                    modifier = Modifier.shadow(elevation = 4.dp)
                )
            }
        ) { paddingValues ->

            LazyColumn(
                state = scrollState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {

                // --- INTRO & BANNER ---
                item {
                    TopBannerImage()
                    Spacer(modifier = Modifier.height(16.dp))
                    PhilosophyCard(isHindi)
                }

                // --- 1. NAVAGRAHAS ---
                item {
                    SectionHeader(
                        if (isHindi) "नवग्रह" else "NAVAGRAHAS",
                        if (isHindi) "9 ब्रह्मांडीय प्रभावक" else "The 9 Cosmic Influencers"
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    NavagrahaRow(isHindi)
                }

                item {
                    WarningCard(isHindi)
                }

                // --- 2. NAKSHATRAS ---
                item {
                    SectionHeader(
                        if (isHindi) "नक्षत्र" else "NAKSHATRAS",
                        if (isHindi) "27 चंद्र भवन" else "The 27 Lunar Mansions"
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    NakshatraGrid(isHindi)
                }

                // --- NEW DATA ADDITIONS ---

                // NAKSHATRAS RICH LIST
                item {
                    SectionHeader(
                        if (isHindi) "नक्षत्र विस्तृत विवरण" else "NAKSHATRAS RICH DETAILS",
                        if (isHindi) "27 नक्षत्रों की जानकारी" else "Detailed info on 27 Nakshatras"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                items(CosmicRepo.nakshatrasRichList) { n ->
                    RichDetailCard(n, isHindi)
                    Spacer(Modifier.height(8.dp))
                }

                // CHOGHADIYA LIST
                item {
                    SectionHeader(
                        if (isHindi) "चौघड़िया" else "CHOGHADIYA",
                        if (isHindi) "समय स्लॉट" else "Time Slots"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    CosmicTermGridCard(CosmicRepo.choghadiyaList, isHindi)
                }

                // NAVAGRAHA RICH LIST
                item {
                    SectionHeader(
                        if (isHindi) "नवग्रह विस्तृत विवरण" else "NAVAGRAHA RICH DETAILS",
                        if (isHindi) "9 ज्योतिषीय ग्रहों की जानकारी" else "Detailed info on 9 Astrological Planets"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                items(CosmicRepo.navagrahaList) { n ->
                    RichDetailCard(n, isHindi)
                    Spacer(Modifier.height(8.dp))
                }

                // OFFICIAL PLANETS LIST
                item {
                    SectionHeader(
                        if (isHindi) "आधिकारिक ग्रह" else "OFFICIAL PLANETS",
                        if (isHindi) "सौर मंडल के ग्रह (नासा)" else "Solar System Planets (NASA)"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                items(CosmicRepo.officialPlanetsList) { p ->
                    RichDetailCard(p, isHindi)
                    Spacer(Modifier.height(8.dp))
                }

                // RASHI RICH LIST
                item {
                    SectionHeader(
                        if (isHindi) "राशियां" else "RASHIS",
                        if (isHindi) "12 राशियां" else "The 12 Zodiac Signs"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                items(CosmicRepo.rashiRichList) { r ->
                    RichDetailCard(r, isHindi)
                    Spacer(Modifier.height(8.dp))
                }

                // --- 3. NASA vs VEDIC OBJECTS ---
                item {
                    SectionHeader(
                        if (isHindi) "तारकीय वस्तुएं" else "STELLAR OBJECTS",
                        if (isHindi) "नासा विज्ञान और वैदिक समानताएं" else "NASA Science & Vedic Parallels"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    StellarEvolutionList(isHindi)
                }

                // --- 4. COSMOLOGY PHILOSOPHY ---
                item {
                    SectionHeader(
                        if (isHindi) "ब्रह्मांडीय दर्शन" else "COSMIC PHILOSOPHY",
                        if (isHindi) "ब्रह्मांड कैसे सोचता है" else "How the Universe Thinks"
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    PhilosophyGrid(isHindi)
                }

                // --- 5. LOKAS ---
                item {
                    SectionHeader(
                        if (isHindi) "लोक" else "LOKAS",
                        if (isHindi) "वास्तविकता के 14 आयाम" else "The 14 Dimensions of Reality"
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    LokaDiagram(isHindi)
                }

                // --- FOOTER ---
                item {
                    Text(
                        if (isHindi) "\"आप ब्रह्मांड में नहीं हैं। ब्रह्मांड आपके भीतर है।\"" else "\"You are not in the universe. The universe is inside you.\"",
                        modifier = Modifier.fillMaxWidth().padding(top = 32.dp, bottom = 64.dp),
                        textAlign = TextAlign.Center,
                        color = textSecondary,
                        fontStyle = FontStyle.Italic,
                        fontFamily = FontFamily.Serif
                    )
                }
            }
        }
    }

    // ==========================================
    // 3. SUB-COMPOSABLES
    // ==========================================

    @Composable
    private fun SectionHeader(title: String, subtitle: String) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFF1A237E),
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF546E7A)
            )
            Divider(
                color = Color(0xFFE0E0E0),
                thickness = 1.dp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }

    @Composable
    fun TopBannerImage() {
        val isImageExpanded = remember { mutableStateOf(false) }

        if (isImageExpanded.value) {
            Dialog(
                onDismissRequest = { isImageExpanded.value = false },
                properties = DialogProperties(
                    usePlatformDefaultWidth = false, // Critical: Removes default Dialog margins
                    dismissOnClickOutside = true
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.9f))
                        .clickable { isImageExpanded.value = false }, // Close on tap anywhere
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.ayrxqaman9rmt0cw1qkv2we31g),
                        contentDescription = "Banner Expanded",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp), // Keeps it from touching the extreme edges of the screen
                        contentScale = ContentScale.Fit
                    )

                    // Optional: Adds the clean close button to the top right corner
                    IconButton(
                        onClick = { isImageExpanded.value = false },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(16.dp)
                            .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(50))
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.White
                        )
                    }
                }
            }
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clickable { isImageExpanded.value = true }, // Opens image on click
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.ayrxqaman9rmt0cw1qkv2we31g), // Replace with your actual resource
                contentDescription = "Banner",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    }
    @Composable
    fun NebulaImage() {
        Card(modifier = Modifier.fillMaxWidth().height(300.dp), shape = RoundedCornerShape(16.dp)) {
            Image(painter = painterResource(R.drawable._fmjb6ee4xrmw0cw1qsszm30ag), contentDescription = "Nebula", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        }
    }
    @Composable
    fun ProtoStarImage() {
        Card(modifier = Modifier.fillMaxWidth().height(300.dp), shape = RoundedCornerShape(16.dp)) {
            Image(painter = painterResource(R.drawable.k22rfs6bsxrmy0cw1qvbz73v5g), contentDescription = "Protostar", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        }
    }
    @Composable
    fun RedGiantImage() {
        Card(modifier = Modifier.fillMaxWidth().height(300.dp), shape = RoundedCornerShape(16.dp)) {
            Image(painter = painterResource(R.drawable._278mgp67srmt0cw1qwswktxec), contentDescription = "Red Giant", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        }
    }
    @Composable
    fun SuperNovaImage() {
        Card(modifier = Modifier.fillMaxWidth().height(300.dp), shape = RoundedCornerShape(16.dp)) {
            Image(painter = painterResource(R.drawable._09yazfdkhrmw0cw1qybtfzk00), contentDescription = "Supernova", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        }
    }
    @Composable
    fun NeutronStarImage() {
        Card(modifier = Modifier.fillMaxWidth().height(300.dp), shape = RoundedCornerShape(16.dp)) {
            Image(painter = painterResource(R.drawable.gzrspmcb91rmt0cw1r09bt6wv8), contentDescription = "Neutron Star", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        }
    }
    @Composable
    fun BlackHoleImage() {
        Card(modifier = Modifier.fillMaxWidth().height(300.dp), shape = RoundedCornerShape(16.dp)) {
            Image(painter = painterResource(R.drawable._8fcdsrrn9rmt0cw1r2bk2rv10), contentDescription = "Black Hole", modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        }
    }

    @Composable
    private fun PhilosophyCard(isHindi: Boolean) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8EAF6)),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color(0xFF3949AB), modifier = Modifier.size(36.dp))
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        if(isHindi) "दो दृष्टिकोण, एक सत्य" else "Two Views, One Truth",
                        color = Color(0xFF1A237E),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        if(isHindi) "आधुनिक विज्ञान पूछता है: \"यह किस चीज से बना है?\"\nहिंदू ब्रह्मांड विज्ञान पूछता है: \"यह वास्तविकता का कौन सा स्तर है?\""
                        else "Modern Science asks: \"What is it made of?\"\nHindu Cosmology asks: \"What level of reality is it?\"",
                        color = Color(0xFF424242),
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }

    @Composable
    private fun NavagrahaRow(isHindi: Boolean) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            items(CosmicRepo.navagrahas) { graha ->
                GrahaCard(graha, isHindi)
            }
        }
    }

    @Composable
    private fun GrahaCard(graha: GrahaData, isHindi: Boolean) {
        val accentColor = if(graha.isShadow) Color(0xFFD32F2F) else Color(0xFF3F51B5)
        Card(
            modifier = Modifier.width(200.dp).height(270.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp),
            border = BorderStroke(1.dp, Color(0xFFEEEEEE))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(accentColor))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        if(isHindi) graha.name.hi else graha.name.en.uppercase(),
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                Divider(color = Color(0xFFEEEEEE), modifier = Modifier.padding(vertical = 12.dp))

                LabelValue("Name", if(isHindi) graha.modernName.hi else graha.modernName.en)
                LabelValue("Deity", if(isHindi) graha.deity.hi else graha.deity.en)
                LabelValue("Role", if(isHindi) graha.role.hi else graha.role.en, Color(0xFF1565C0))

                Spacer(modifier = Modifier.weight(1f))
                Text(
                    if(isHindi) graha.description.hi else graha.description.en,
                    color = Color(0xFF616161),
                    fontSize = 11.sp,
                    lineHeight = 14.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }

    @Composable
    private fun WarningCard(isHindi: Boolean) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)),
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, Color(0xFFFFCDD2))
        ) {
            Row(modifier = Modifier.padding(12.dp)) {
                Icon(Icons.Filled.Warning, contentDescription = null, tint = Color(0xFFD32F2F))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        if(isHindi) "नोट: राहु और केतु" else "NOTE: Rahu & Ketu",
                        color = Color(0xFFB71C1C),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        if(isHindi) "ये भौतिक ग्रह नहीं हैं, बल्कि छाया ग्रह हैं जहां ग्रहण होते हैं। वैदिक ज्योतिष में ये भौतिक ग्रहों से अधिक शक्तिशाली हैं।"
                        else "These are not physical planets (Grahas), but shadow nodes where eclipses occur. In Vedic astrology, they are more powerful than physical planets.",
                        color = Color(0xFFC62828),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }

    @Composable
    private fun NakshatraGrid(isHindi: Boolean) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                CosmicRepo.nakshatras.forEachIndexed { index, star ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Left: Name
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Text("${star.sequence}.", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.width(24.dp))
                            Column {
                                Text(if(isHindi) star.name.hi else star.name.en, color = Color.Black, fontWeight = FontWeight.SemiBold)
                            }
                        }

                        // Middle: Symbol/Quality
                        Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                            Text(
                                text = if (isHindi) star.symbol.hi else star.symbol.en,
                                color = Color(0xFF7B1FA2),
                                fontSize = 12.sp,
                                textAlign = TextAlign.End
                            )
                            Text(
                                text = if (isHindi) star.quality.hi else star.quality.en,
                                color = Color.Gray,
                                fontSize = 10.sp,
                                textAlign = TextAlign.End
                            )
                        }
                        // Right: Ruler (With proper Translatable Handling)
                        Box(
                            modifier = Modifier
                                .padding(start = 12.dp)
                                .background(Color(0xFFF5F5F5), RoundedCornerShape(4.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if(isHindi) star.ruler.hi else star.ruler.en,
                                color = Color(0xFFE65100),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    if (index < CosmicRepo.nakshatras.size - 1) {
                        Divider(color = Color(0xFFEEEEEE))
                    }
                }
            }
        }
    }

    @Composable
    private fun StellarEvolutionList(isHindi: Boolean) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            CosmicRepo.stellarObjects.forEach { obj ->

                // INJECT IMAGE BASED ON NAME
                when (obj.name.en) {
                    "Nebula" -> NebulaImage()
                    "Protostar" -> ProtoStarImage()
                    "Red Giant" -> RedGiantImage()
                    "Supernova" -> SuperNovaImage()
                    "Neutron Star" -> NeutronStarImage()
                    "Black Hole" -> BlackHoleImage()
                    else -> {} // No image for others
                }

                StellarObjectRow(obj, isHindi)
            }
        }
    }

    @Composable
    private fun StellarObjectRow(obj: StellarObjectData, isHindi: Boolean) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(1.dp),
            border = BorderStroke(1.dp, Color(0xFFE0E0E0)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(16.dp)) {
                Box(modifier = Modifier.width(4.dp).height(60.dp).background(obj.temperatureColor, RoundedCornerShape(2.dp)))
                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(if(isHindi) obj.name.hi else obj.name.en, color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                    Text(
                        text = obj.type.uppercase(),
                        color = obj.temperatureColor,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(if(isHindi) obj.scientificDesc.hi else obj.scientificDesc.en, color = Color(0xFF424242), fontSize = 12.sp)

                    if (obj.vedicParallel != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.Top) {
                            Text("🕉️ ", fontSize = 10.sp, color = Color(0xFF673AB7))
                            Column {
                                Text(
                                    if(isHindi) obj.vedicParallel.hi else obj.vedicParallel.en,
                                    color = Color(0xFF673AB7),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun PhilosophyGrid(isHindi: Boolean) {
        val chunked = CosmicRepo.philosophy.chunked(2)
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            chunked.forEach { rowItems ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    rowItems.forEach { item ->
                        PhilosophyBox(item, Modifier.weight(1f), isHindi)
                    }
                    if (rowItems.size == 1) Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }

    @Composable
    private fun PhilosophyBox(item: PhilosophyPoint, modifier: Modifier, isHindi: Boolean) {
        Card(
            modifier = modifier.height(180.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp),
            border = BorderStroke(1.dp, Color(0xFFEEEEEE))
        ) {
            Column(modifier = Modifier.padding(12.dp).fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                Box(modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Color(0xFFE3F2FD)).padding(8.dp)) {
                    Icon(item.icon, contentDescription = null, tint = Color(0xFF1976D2))
                }

                Column {
                    Text(if(isHindi) item.title.hi else item.title.en, color = Color.Black, fontWeight = FontWeight.Bold)
                }
                Column {
                    Text("🔬 ${item.scienceView}", color = Color(0xFF0097A7), fontSize = 10.sp, lineHeight = 12.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("🕉️ ${item.vedicView}", color = Color(0xFFEF6C00), fontSize = 10.sp, lineHeight = 12.sp)
                }
            }
        }
    }

    @Composable
    private fun LokaDiagram(isHindi: Boolean) {
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            CosmicRepo.lokas.forEachIndexed { index, loka ->
                if (index > 0) {
                    Box(modifier = Modifier.width(2.dp).height(12.dp).background(Color(0xFFBDBDBD)))
                }

                val bgColor = if (loka.isUpper) Color(0xFFFFF9C4).copy(alpha = 0.5f + (0.05f * (7 - index).coerceAtLeast(0)))
                else Color(0xFFD7CCC8).copy(alpha = 0.3f + (0.05f * (index - 6).coerceAtLeast(0)))
                val borderColor = if (loka.isUpper) Color(0xFFFBC02D) else Color(0xFF8D6E63)

                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(bgColor)
                        .border(1.dp, borderColor.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = if(isHindi) loka.name.hi else loka.name.en,
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = if(isHindi) loka.desc.hi else loka.desc.en,
                            color = Color(0xFF424242),
                            fontSize = 10.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                    }
                }
            }
        }
    }

    @Composable
    private fun CosmicTermGridCard(items: List<CosmicTerm>, isHindi: Boolean) {
        if (items.isEmpty()) {
            Text("No results found.", color = Color.Gray, modifier = Modifier.padding(12.dp))
            return
        }

        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFEEEEEE))) {
            Column(modifier = Modifier.padding(12.dp)) {
                items.chunked(2).forEach { rowItems ->
                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        rowItems.forEach { item ->
                            Box(modifier = Modifier.weight(1f).background(Color(0xFFFAFAFA), RoundedCornerShape(6.dp)).padding(8.dp)) {
                                Column {
                                    Text(if(isHindi) item.hi else item.en, style = MaterialTheme.typography.bodySmall, color = Color.Black, fontWeight = FontWeight.SemiBold)
                                    Text(if(isHindi) item.en else item.hi, fontSize = 11.sp, color = Color.Gray)
                                }
                            }
                        }
                        if (rowItems.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }

    @Composable
    fun RichDetailCard(data: RichCosmicData, isHindi: Boolean) {
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color(0xFFEEEEEE))) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(if(isHindi) data.titleHi else data.titleEn, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black, lineHeight = 20.sp)
                HorizontalDivider(Modifier.padding(vertical = 8.dp), color = Color(0xFFEEEEEE))
                data.attributes.forEach { (key, value) ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                        Text("$key: ", fontWeight = FontWeight.SemiBold, fontSize = 12.sp, color = Color.Gray, modifier = Modifier.weight(0.4f))
                        Text(value, fontSize = 12.sp, color = Color.Black, modifier = Modifier.weight(0.6f))
                    }
                }
            }
        }
    }

    @Composable
    private fun LabelValue(label: String, value: String, valueColor: Color = Color.Black) {
        Column(modifier = Modifier.padding(vertical = 2.dp)) {
            Text(label, fontSize = 10.sp, color = Color.Gray)
            Text(value, fontSize = 12.sp, color = valueColor, fontWeight = FontWeight.Medium)
        }
    }
}