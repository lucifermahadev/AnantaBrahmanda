package com.brahmanda.ui.screens.deities

import android.R.attr.data
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import com.brahmanda.R
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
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
import androidx.compose.ui.draw.clip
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

// ====================================================================
// 1. THEME & COLORS (Vaikuntha Palette)
// ====================================================================

private object VishnuColors {
    val RoyalBlue = Color(0xFF1A237E)       // Meghashyam (Cloud Blue)
    val PitambarYellow = Color(0xFFFFD700)  // Pitambar (Golden Robes)
    val TulsiGreen = Color(0xFF2E7D32)      // Tulsi (Sacred Basil)
    val LotusPink = Color(0xFFE91E63)       // Padma (Lakshmi's Lotus)
    val OceanCyan = Color(0xFF006064)       // Kshirasagara (Cosmic Ocean)
    val White = Color(0xFFFFFFFF)
    val GoldAccent = Color(0xFFFFAB00)
    val CardBg = Color(0xFFF5F5F6)
    val TextDark = Color(0xFF212121)
    val TextLight = Color(0xFF757575)
    val Gold = Color(0xFFFFD700)
}

data class VishnuTempleData(
    val nameEn: String,
    val nameHi: String,
    val location: String,
    val category: String, // e.g., "Char Dham", "Divya Desam"
    val descriptionEn: String,
    val descriptionHi: String,
    val isLakshmiTemple: Boolean = false // distinctive flag
)
// 1. For the 24 Avatars
data class VishnuAvatarData(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val title: String,
    val yuga: String,
    val timeline: String, // e.g., "7th Manvantara, 24th Treta Yuga"
    val descriptionEn: String,
    val descriptionHi: String,
    val significanceEn: String,
    val significanceHi: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

// 2. For Consorts (Sridevi, Bhudevi, Nila Devi)
data class VishnuConsortData(
    val nameEn: String,
    val nameHi: String,
    val roleEn: String,
    val roleHi: String,
    val descriptionEn: String,
    val descriptionHi: String,
    val color: androidx.compose.ui.graphics.Color
)

data class ManvantaraEpochData(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val timePeriod: String, // Past, Current, Future
    val avatars: List<EpochAvatar> // List of avatars in this specific era
)

data class EpochAvatar(
    val nameEn: String,
    val nameHi: String,
    val descriptionEn: String,
    val descriptionHi: String
)


// 3. For Ashta Lakshmi (The 8 Forms)
data class AshtaLakshmiData(
    val nameEn: String,
    val nameHi: String,
    val aspectEn: String, // e.g., "Wealth"
    val aspectHi: String, // e.g., "धन"
    val descriptionEn: String,
    val descriptionHi: String
)

// 4. For 108 Names (Ashtottara Shatanamavali)
data class NameEntry(
    val id: Int,
    val nameEn: String,
    val nameHi: String,
    val meaning: String // Combined meaning string
)

// 5. For Mantras
data class VishnuMantraData(
    val title: String,
    val sanskrit: String,
    val meaningEn: String,
    val meaningHi: String
)
data class DivineAttributeData(
    val nameEn: String,
    val nameHi: String,
    val type: String, // e.g., "Weapon", "Ornament"
    val symbolismEn: String,
    val symbolismHi: String,
    val icon: ImageVector
)
// ====================================================================
// 3. STATIC REPOSITORY (The Vedas & Puranas)
// ====================================================================

private fun LazyListScope.vishnuAttributesTab() {
    item {
        VishnuHeroCard(
            "Ayudhas & Attributes",
            "आयुध और प्रतीक",
            "Every object held by Vishnu represents a cosmic principle. He holds the cosmos in his hands.",
            VishnuColors.GoldAccent
        )
    }
    items(VishnuRepo.attributes) { attr ->
        AttributeCard(attr)
    }
}

private object VishnuRepo {

    // --- THE MAIN AVATARS (Based on Specific Yuga Cycle) ---
    // --- EXTENDED AVATAR LIST (17 Avatars based on Puranic & Vedic Context) ---
    val dashavatara = listOf(
        VishnuAvatarData(
            1, "Matsya", "मत्स्य", "The Giant Fish",
            "Satya Yuga",
            "Mahāyuga: 1",
            "[Ref: Shatapatha Brahmana | Vishnu, Bhagavat Puran] Appears as a giant fish to save Manu and the Vedas from the cosmic deluge.",
            "[संदर्भ: शतपथ ब्राह्मण | विष्णु, भागवत पुराण] प्रलय से मनु और वेदों की रक्षा के लिए विशाल मछली के रूप में प्रकट हुए।",
            "Protection of Knowledge.",
            "ज्ञान की सुरक्षा।",
            Icons.Default.WaterDrop
        ),

        VishnuAvatarData(
            2, "Kurma", "कूर्म", "The Tortoise",
            "Satya Yuga",
            "Mahāyuga: 2",
            "[Ref: Rigveda Hint | Vishnu, Bhagavat Puran] Supports the Mandara Mountain on His back during the Samudra Manthan.",
            "[संदर्भ: ऋग्वेद संकेत | विष्णु, भागवत पुराण] समुद्र मंथन के दौरान मंदराचल पर्वत को अपनी पीठ पर धारण किया।",
            "Stability.",
            "स्थिरता।",
            Icons.Default.Terrain
        ),

        VishnuAvatarData(
            3, "Varaha", "वराह", "The Boar",
            "Satya Yuga",
            "Mahāyuga: 3",
            "[Ref: Taittiriya Aranyaka | Vishnu, Bhagavat Puran] Rescues the Earth (Bhudevi) from the cosmic ocean by lifting it on His tusks.",
            "[संदर्भ: तैत्तिरीय आरण्यक | विष्णु, भागवत पुराण] पृथ्वी को ब्रह्मांडीय सागर से अपने दांतों पर उठाकर बचाया।",
            "Upliftment.",
            "उद्धार।",
            Icons.Default.Public
        ),

        VishnuAvatarData(
            4, "Narasimha", "नरसिंह", "The Man-Lion",
            "Satya / Treta",
            "Mahāyuga: 4",
            "[Ref: Atharvaveda | Vishnu, Bhagavat Puran] Half-man, half-lion form to protect Prahlada and destroy Hiranyakashipu.",
            "[संदर्भ: अथर्ववेद | विष्णु, भागवत पुराण] प्रह्लाद की रक्षा और हिरण्यकशिपु के वध के लिए नर-सिंह रूप।",
            "Divine Anger.",
            "दिव्य क्रोध।",
            Icons.Default.Pets
        ),

        VishnuAvatarData(
            5, "Vamana", "वामन", "The Dwarf Brahmin",
            "Treta Yuga",
            "Mahāyuga: 7",
            "[Ref: Rigveda (Trivikrama) | Vishnu, Bhagavat Puran] Measured the universe in three steps to subdue King Bali.",
            "[संदर्भ: ऋग्वेद (त्रिविक्रम) | विष्णु, भागवत पुराण] राजा बलि को वश में करने के लिए तीन पग में ब्रह्मांड नापा।",
            "Humility.",
            "विनम्रता।",
            Icons.Default.Height
        ),

        VishnuAvatarData(
            6, "Dattatreya", "दत्तात्रेय", "The Trinity Yogi",
            "Treta Yuga",
            "Mahāyuga: 10",
            "[Ref: Upanishad Hint | Vishnu, Markandeya Puran] The combined form of Brahma, Vishnu, and Shiva; the supreme Guru of Yoga.",
            "[संदर्भ: उपनिषद संकेत | विष्णु, मार्कण्डेय पुराण] ब्रह्मा, विष्णु और शिव का संयुक्त रूप; योग के परम गुरु।",
            "Supreme Knowledge.",
            "ब्रह्म ज्ञान।",
            Icons.Default.SelfImprovement
        ),

        VishnuAvatarData(
            7, "Prithu", "पृथु", "The First King",
            "Satya Yuga",
            "Mahāyuga: 6",
            "[Ref: Rigveda Hint | Vishnu, Bhagavat Puran] The first consecrated King who milked the Earth to restore agriculture and resources.",
            "[संदर्भ: ऋग्वेद संकेत | विष्णु, भागवत पुराण] पहले अभिषेकित राजा जिन्होंने कृषि और संसाधनों को बहाल करने के लिए पृथ्वी का दोहन किया।",
            "Sovereignty & Agriculture.",
            "संप्रभुता और कृषि।",
            Icons.Default.Grass // Represents Agriculture/Earth
        ),

        VishnuAvatarData(
            8, "Rishabhadeva", "ऋषभदेव", "The Jain Tirthankara",
            "Treta Yuga",
            "Mahāyuga: 14",
            "[Ref: Upanishad Hint | Bhagavat Puran] A King who renounced his kingdom to teach the path of detachment (Paramahamsa).",
            "[संदर्भ: उपनिषद संकेत | भागवत पुराण] एक राजा जिन्होंने वैराग्य (परमहंस) का मार्ग सिखाने के लिए अपना राज्य त्याग दिया।",
            "Renunciation.",
            "वैराग्य।",
            Icons.Default.Hiking
        ),

        VishnuAvatarData(
            9, "Mandhata", "मांधाता", "The Emperor",
            "Treta Yuga",
            "Mahāyuga: 15",
            "[Ref: Rigveda Hint | Vishnu, Bhagavat Puran] A chakravarti emperor of the Ikshvaku dynasty known for his strength and righteousness.",
            "[संदर्भ: ऋग्वेद संकेत | विष्णु, भागवत पुराण] इक्ष्वाकु वंश के चक्रवर्ती सम्राट जो अपनी शक्ति और धर्म के लिए जाने जाते थे।",
            "Righteous Rule.",
            "धर्म राज्य।",
            Icons.Default.Shield
        ),

        VishnuAvatarData(
            10, "Kapila Muni", "कपिल मुनि", "Sage of Samkhya",
            "Treta Yuga",
            "Mahāyuga: 17",
            "[Ref: Samkhya Darshan | Bhagavat Puran] The founder of the Samkhya school of philosophy who taught Devahuti about the nature of the soul.",
            "[संदर्भ: सांख्य दर्शन | भागवत पुराण] सांख्य दर्शन के संस्थापक जिन्होंने देवहूति को आत्मा के स्वरूप का ज्ञान दिया।",
            "Philosophy.",
            "दर्शन शास्त्र।",
            Icons.Default.Psychology
        ),

        VishnuAvatarData(
            11, "Parashurama", "परशुराम", "The Warrior Sage",
            "Treta Yuga",
            "Mahāyuga: 19",
            "[Ref: Vishnu, Bhagavat Puran] The warrior sage who cleared the earth of tyrannical Kshatriyas 21 times.",
            "[संदर्भ: विष्णु, भागवत पुराण] योद्धा ऋषि जिन्होंने २१ बार पृथ्वी को अत्याचारी क्षत्रियों से मुक्त किया।",
            "Justice.",
            "न्याय।",
            Icons.Default.Hardware
        ),

        VishnuAvatarData(
            12, "Sri Rama", "श्री राम", "Maryada Purushottam",
            "Treta Yuga",
            "Mahāyuga: 24",
            "[Ref: Valmiki Ramayana] The embodiment of Dharma who killed Ravana and established the ideal kingdom.",
            "[संदर्भ: वाल्मीकि रामायण] धर्म के प्रतीक जिन्होंने रावण का वध किया और आदर्श राज्य की स्थापना की।",
            "Ideal Duty.",
            "मर्यादा।",
            Icons.Default.TempleHindu
        ),

        VishnuAvatarData(
            13, "Dhanvantari", "धन्वंतरि", "The Divine Physician",
            "Dwapara Yuga",
            "Mahāyuga: 27",
            "[Ref: Ayurveda Tradition | Bhagavat Puran] Emerged from the Ocean of Milk holding the pot of Amrita; God of Ayurveda.",
            "[संदर्भ: आयुर्वेद परंपरा | भागवत पुराण] अमृत कलश लेकर समुद्र मंथन से प्रकट हुए; आयुर्वेद के देवता।",
            "Health & Healing.",
            "स्वास्थ्य और उपचार।",
            Icons.Default.MedicalServices
        ),

        VishnuAvatarData(
            14, "Vedavyasa", "वेदव्यास", "The Compiler",
            "Dwapara Yuga",
            "Mahāyuga: 28",
            "[Ref: Vedas | Bhagavat Puran] The literary incarnation who divided the Vedas and wrote the Puranas and Mahabharata.",
            "[संदर्भ: वेद संहिता | भागवत पुराण] साहित्यिक अवतार जिन्होंने वेदों का विभाजन किया और पुराणों व महाभारत की रचना की।",
            "Wisdom.",
            "ज्ञान।",
            Icons.Default.MenuBook
        ),

        VishnuAvatarData(
            15, "Sri Krishna", "श्री कृष्ण", "Purna Avatara",
            "Dwapara Yuga",
            "Mahāyuga: 28",
            "[Ref: Chandogya Up | Mahabharata, Bhagavat] The Supreme Personality who delivered the Gita and directed the Mahabharata war.",
            "[संदर्भ: छांदोग्य उपनिषद | महाभारत, भागवत] पूर्ण अवतार जिन्होंने गीता का उपदेश दिया और महाभारत युद्ध का संचालन किया।",
            "Divine Love & Leela.",
            "प्रेम और लीला।",
            Icons.Default.AutoAwesome
        ),

        VishnuAvatarData(
            16, "Buddha", "बुद्ध", "The Enlightened",
            "Kali Yuga",
            "Mahāyuga: 29",
            "[Ref: Vishnu, Bhagavat Puran] Incarnated to establish non-violence (Ahimsa) and detach people from ritualistic excesses.",
            "[संदर्भ: विष्णु, भागवत पुराण] अहिंसा की स्थापना और लोगों को कर्मकांड की अधिकता से दूर करने के लिए अवतरित हुए।",
            "Compassion.",
            "करुणा।",
            Icons.Default.Spa
        ),

        VishnuAvatarData(
            17, "Kalki", "कल्कि", "The Final Avatar",
            "Kali Yuga",
            "Mahāyuga: 71 (Future)",
            "[Ref: Vishnu, Bhagavat, Kalki Puran] Will appear to destroy evil and restore the Satya Yuga at the end of Kali Yuga.",
            "[संदर्भ: विष्णु, भागवत, कल्कि पुराण] कलियुग के अंत में दुष्टों का नाश करने और सत्य युग की पुनः स्थापना करने के लिए प्रकट होंगे।",
            "Renewal.",
            "नवजीवन।",
            Icons.Default.Bolt
        )
    )
    // --- I. ALL 14 MANVANTARA DETAILED AVATARS ---
    val all14ManvantaraAvatars = listOf(
        // --- 1. SVAYAMBHUVA (PAST) ---
        ManvantaraEpochData(1, "Svayambhuva", "स्वायम्भुव", "Past", listOf(
            EpochAvatar("Yajna", "यज्ञ", "The Lord of Sacrifice, born to Akuti.", "आकूति के पुत्र, यज्ञ के स्वामी।"),
            EpochAvatar("Varaha", "वराह", "Saved the Earth from Hiranyaksha (Early Creation).", "हिरण्याक्ष से पृथ्वी को बचाया।"),
            EpochAvatar("Kapila", "कपिल", "Gave Sankhya Philosophy to Devahuti.", "देवहूति को सांख्य दर्शन दिया।"),
            EpochAvatar("Nara-Narayana", "नर-नारायण", "The twin sages at Badrinath.", "बद्रीनाथ में तप करने वाले जुड़वां ऋषि।")
        )),

        // --- 2. SVAROCHISHA (PAST) ---
        ManvantaraEpochData(2, "Svarochisha", "स्वारोचिष", "Past", listOf(
            EpochAvatar("Vibhu", "विभु", "Born to Veda-shira. He remained a Brahmachari and taught 88,000 sages.", "वेदशिरा के पुत्र। वे ब्रह्मचारी रहे और ८८,००० ऋषियों को उपदेश दिया।")
        )),

        // --- 3. UTTAMA (PAST) ---
        ManvantaraEpochData(3, "Uttama", "उत्तम", "Past", listOf(
            EpochAvatar("Satyasena", "सत्यसेन", "Born to Dharma. He killed the wicked Yakshas and Rakshasas who lied.", "धर्म के पुत्र। उन्होंने झूठ बोलने वाले दुष्ट यक्षों और राक्षसों का वध किया।")
        )),

        // --- 4. TAMASA (PAST) ---
        ManvantaraEpochData(4, "Tamasa", "तामस", "Past", listOf(
            EpochAvatar("Hari", "हरि", "Born to Harimedha. He saved the King of Elephants (Gajendra Moksha).", "हरिमेधा के पुत्र। उन्होंने मगरमच्छ से गजराज की रक्षा की (गजेंद्र मोक्ष)।")
        )),

        // --- 5. RAIVATA (PAST) ---
        ManvantaraEpochData(5, "Raivata", "रैवत", "Past", listOf(
            EpochAvatar("Vaikuntha", "वैकुंठ", "Born to Shubhra. He created the supreme planet Vaikuntha for his devotees.", "शुभ्र के पुत्र। उन्होंने अपने भक्तों के लिए सर्वोच्च लोक वैकुंठ का निर्माण किया।")
        )),

        // --- 6. CHAKSHUSHA (PAST) ---
        ManvantaraEpochData(6, "Chakshusha", "चाक्षुष", "Past", listOf(
            EpochAvatar("Ajita", "अजित", "The Invincible One. He assisted in the Churning of the Ocean.", "अजेय रूप। उन्होंने समुद्र मंथन में सहायता की।"),
            EpochAvatar("Kurma", "कूर्म", "Supported the Mandara mountain during the churning.", "मंथन के दौरान मंदराचल पर्वत को धारण किया।"),
            EpochAvatar("Mohini", "मोहिनी", "Distracted the demons to give nectar to the Devas.", "देवताओं को अमृत पिलाने के लिए असुरों को मोहित किया।"),
            EpochAvatar("Dhanvantari", "धन्वन्तरि", "The Doctor of Gods who brought the Amrita pot.", "अमृत कलश लाने वाले देवताओं के वैद्य।")
        )),

        // --- 7. VAIVASVATA (CURRENT) - The Era of Dashavatar ---
        ManvantaraEpochData(7, "Vaivasvata", "वैवस्वत (वर्तमान)", "Current", listOf(
            EpochAvatar("Vamana", "वामन", "The Manvantara-Avatar. Reclaimed the 3 worlds from Bali.", "इस मन्वंतर के मुख्य अवतार। बलि से ३ लोक पुनः प्राप्त किए।"),
            EpochAvatar("Parashurama", "परशुराम", "19th Treta Yuga. Destroyed corrupt kings.", "१९वें त्रेता युग में। भ्रष्ट राजाओं का नाश किया।"),
            EpochAvatar("Rama", "श्री राम", "24th Treta Yuga. The Ideal King (Maryada Purushottam).", "२४वें त्रेता युग में। मर्यादा पुरुषोत्तम।"),
            EpochAvatar("Krishna", "श्री कृष्ण", "28th Dwapara Yuga. The Supreme Personality.", "२८वें द्वापर युग में। पूर्ण पुरुषोत्तम।"),
            EpochAvatar("Veda Vyasa", "वेद व्यास", "28th Dwapara Yuga. Divided the Vedas.", "२८वें द्वापर युग में। वेदों का विभाजन किया।"),
            EpochAvatar("Buddha", "बुद्ध", "Start of Kali Yuga. Preached non-violence.", "कलियुग की शुरुआत। अहिंसा का उपदेश दिया।"),
            EpochAvatar("Kalki", "कल्कि", "End of Kali Yuga (Future). The final purifier.", "कलियुग का अंत (भविष्य)। अंतिम अवतार।")
        )),

        // --- 8. SAVARNI (FUTURE) ---
        ManvantaraEpochData(8, "Savarni", "सावर्णि", "Future", listOf(
            EpochAvatar("Sarvabhauma", "सार्वभौम", "Son of Devaguhya. He will snatch the kingdom from Indra and give it to King Bali.", "देवगुह्य के पुत्र। वे इंद्र से राज्य छीनकर राजा बलि को सौंप देंगे।")
        )),

        // --- 9. DAKSHA-SAVARNI (FUTURE) ---
        ManvantaraEpochData(9, "Daksha-Savarni", "दक्ष-सावर्णि", "Future", listOf(
            EpochAvatar("Rishabha", "ऋषभ", "Son of Ayushman. A mystic form who will rule this epoch.", "आयुष्मान के पुत्र। इस युग पर शासन करने वाले एक रहस्यमय रूप।")
        )),

        // --- 10. BRAHMA-SAVARNI (FUTURE) ---
        ManvantaraEpochData(10, "Brahma-Savarni", "ब्रह्म-सावर्णि", "Future", listOf(
            EpochAvatar("Vishvaksena", "विष्वक्सेन", "Son of Vishvasrishta. He will be the friend of Shambhu (Indra of that age).", "विश्वसृष्टा के पुत्र। वे शंभु (उस युग के इंद्र) के मित्र होंगे।")
        )),

        // --- 11. DHARMA-SAVARNI (FUTURE) ---
        ManvantaraEpochData(11, "Dharma-Savarni", "धर्म-सावर्णि", "Future", listOf(
            EpochAvatar("Dharmasetu", "धर्मसेतु", "Son of Aryaka. He will uphold the principles of religion.", "आर्यक के पुत्र। वे धर्म के सिद्धांतों को बनाए रखेंगे।")
        )),

        // --- 12. RUDRA-SAVARNI (FUTURE) ---
        ManvantaraEpochData(12, "Rudra-Savarni", "रुद्र-सावर्णि", "Future", listOf(
            EpochAvatar("Sudhama", "सुदामा", "Son of Satyasah. He will maintain the cosmic order.", "सत्यसह के पुत्र। वे ब्रह्मांडीय व्यवस्था को बनाए रखेंगे।")
        )),

        // --- 13. DEVA-SAVARNI (FUTURE) ---
        ManvantaraEpochData(13, "Deva-Savarni", "देव-सावर्णि", "Future", listOf(
            EpochAvatar("Yogeshwara", "योगेश्वर", "Son of Devahotra. Master of Yoga who will guide the sages.", "देवहोत्र के पुत्र। योग के स्वामी जो ऋषियों का मार्गदर्शन करेंगे।")
        )),

        // --- 14. INDRA-SAVARNI (FUTURE) ---
        ManvantaraEpochData(14, "Indra-Savarni", "इंद्र-सावर्णि", "Future", listOf(
            EpochAvatar("Brihadbhanu", "वृहद्भानु", "Son of Satrayana. The final avatar of the Kalpa.", "सत्रायण के पुत्र। कल्प के अंतिम अवतार।")
        ))
    )


    // --- B. LAKSHMI & FAMILY (Detailed & Bilingual) ---
    val consorts = listOf(
        VishnuConsortData(
            "Sridevi (Mahalakshmi)", "महालक्ष्मी (श्रीदेवी)",
            "Wealth & Prosperity", "धन और समृद्धि",
            "She is the principal consort of Lord Vishnu, residing eternally on His chest (Srivatsa). Though She appeared during the Churning of the Ocean (Samudra Manthan) in the Chakshusha Manvantara, She is eternal and inseparable from Vishnu like the sun and its rays. She represents the 'Icca-Shakti' (Will Power) and is the mediator (Purushakara) between the soul and the Lord. She accompanies Vishnu in every avatar: as Sita with Rama in Treta Yuga, and as Rukmini with Krishna in Dwapara Yuga.",
            "वह भगवान विष्णु की मुख्य पत्नी हैं, जो उनके वक्षस्थल (श्रीवत्स) पर सदैव निवास करती हैं। यद्यपि वह चाक्षुष मन्वंतर में समुद्र मंथन के दौरान प्रकट हुई थीं, लेकिन वह सूर्य और उसकी किरणों की तरह विष्णु से अविभाज्य और शाश्वत हैं। वह 'इच्छा-शक्ति' का प्रतिनिधित्व करती हैं और आत्मा और भगवान के बीच मध्यस्थ (पुरुषकार) हैं। वह हर अवतार में विष्णु के साथ जाती हैं: त्रेता युग में राम के साथ सीता के रूप में, और द्वापर युग में कृष्ण के साथ रुक्मिणी के रूप में।",
            VishnuColors.LotusPink
        ),
        VishnuConsortData(
            "Bhudevi (Earth)", "भूदेवी (पृथ्वी)",
            "Fertility & Patience", "उर्वरता और धैर्य",
            "She is the divine embodiment of Mother Earth and the second consort of Vishnu. She was rescued by Lord Varaha in the Svayambhuva Manvantara when the demon Hiranyaksha hid her in the cosmic ocean. Known for her boundless patience, she is the mother of Sita (found in a furrow) and the demon Narakasura. In the 28th Dwapara Yuga, she incarnated as Satyabhama, one of Krishna's queens, to defeat Narakasura. She also appeared as Andal in the Kali Yuga to teach devotion.",
            "वह धरती माता की दिव्य अवतार और विष्णु की दूसरी पत्नी हैं। स्वायम्भुव मन्वंतर में भगवान वराह ने उन्हें बचाया था जब राक्षस हिरण्याक्ष ने उन्हें ब्रह्मांडीय महासागर में छिपा दिया था। अपने असीम धैर्य के लिए जानी जाने वाली, वह सीता (जो एक कुंड में मिली थीं) और राक्षस नरकासुर की माता हैं। २८वें द्वापर युग में, उन्होंने नरकासुर को हराने के लिए कृष्ण की रानियों में से एक, सत्यभामा के रूप में अवतार लिया। उन्होंने कलयुग में भक्ति सिखाने के लिए आंडाल के रूप में भी अवतार लिया।",
            VishnuColors.TulsiGreen
        ),
        VishnuConsortData(
            "Nila Devi", "नीला देवी",
            "Simplicity & Service", "सरलता और सेवा",
            "Nila Devi is the third consort of Vishnu, embodying the cooling aspect of nature, water, and the moon. She makes the supreme Lord accessible and simple (Saulabhya) for devotees. While Sridevi sits on the right and Bhudevi on the left, Nila Devi creates the atmosphere for their leelas. In the 28th Dwapara Yuga, she incarnated as Nappinnai (in South Indian tradition), the daughter of Kumbagan (Yashoda's brother), and was the first to be woken up by the Gopis in the sacred Tiruppavai hymns.",
            "नीला देवी विष्णु की तीसरी पत्नी हैं, जो प्रकृति, जल और चंद्रमा के शीतलन पहलू को मूर्त रूप देती हैं। वह भक्तों के लिए सर्वोच्च भगवान को सुलभ और सरल (सौलभ्य) बनाती हैं। जबकि श्रीदेवी दाईं ओर और भूदेवी बाईं ओर बैठती हैं, नीला देवी उनकी लीलाओं के लिए वातावरण बनाती हैं। २८वें द्वापर युग में, उन्होंने (दक्षिण भारतीय परंपरा में) कुंभगन (यशोदा के भाई) की बेटी नप्पिन्नई के रूप में अवतार लिया, और पवित्र तिरुप्पवै भजनों में गोपियों द्वारा सबसे पहले जगाई गई थीं।",
            VishnuColors.RoyalBlue
        )
    )

    val ashtaLakshmi = listOf(
        AshtaLakshmiData(
            "Adi Lakshmi", "आदि लक्ष्मी",
            "Primal Source", "आदि स्रोत",
            "The primeval form of Lakshmi, representing her eternal nature without beginning or end. She resides with Narayana in Vaikuntha, serving Him. She signifies the realization of the absolute self.",
            "लक्ष्मी का आदिम रूप, जो बिना शुरुआत या अंत के उनके शाश्वत स्वभाव का प्रतिनिधित्व करता है। वह वैकुंठ में नारायण के साथ निवास करती हैं और उनकी सेवा करती हैं। वह पूर्ण आत्म के साक्षात्कार का प्रतीक हैं।"
        ),
        AshtaLakshmiData(
            "Dhana Lakshmi", "धन लक्ष्मी",
            "Wealth", "धन",
            "The Goddess of material wealth, gold, and resources. She fulfills the desire for financial stability, allowing devotees to live a life free from poverty and debt. She holds a pot of gold coins.",
            "भौतिक धन, सोना और संसाधनों की देवी। वह वित्तीय स्थिरता की इच्छा को पूरा करती हैं, जिससे भक्तों को गरीबी और कर्ज से मुक्त जीवन जीने की अनुमति मिलती है। वह सोने के सिक्कों का घड़ा रखती हैं।"
        ),
        AshtaLakshmiData(
            "Dhanya Lakshmi", "धान्य लक्ष्मी",
            "Food/Grain", "अनाज/पोषण",
            "The Goddess of agricultural abundance. She ensures that humanity never suffers from hunger. Dressed in green, she represents the harvest and the nourishment provided by nature.",
            "कृषि प्रचुरता की देवी। वह सुनिश्चित करती हैं कि मानवता कभी भूख से न मरे। हरे रंग के वस्त्र पहने हुए, वह फसल और प्रकृति द्वारा प्रदान किए गए पोषण का प्रतिनिधित्व करती हैं।"
        ),
        AshtaLakshmiData(
            "Gaja Lakshmi", "गज लक्ष्मी",
            "Power/Royalty", "शक्ति/राजसीता",
            "The Goddess of power, royalty, and elephants. Flanked by two elephants showering water on her, she restored the lost wealth of Indra. She grants political power and leadership.",
            "शक्ति, राजसीता और हाथियों की देवी। उन पर जल की वर्षा करने वाले दो हाथियों से घिरी, उन्होंने इंद्र के खोए हुए धन को बहाल किया। वह राजनीतिक शक्ति और नेतृत्व प्रदान करती हैं।"
        ),
        AshtaLakshmiData(
            "Santana Lakshmi", "संतान लक्ष्मी",
            "Progeny", "संतान",
            "The Goddess of offspring and family legacy. She is depicted holding a child on her lap. She grants the joy of parenting and ensures the continuity of the family lineage (Vamsha).",
            "संतान और पारिवारिक विरासत की देवी। उन्हें अपनी गोद में एक बच्चा लिए हुए चित्रित किया गया है। वह पालन-पोषण का आनंद देती हैं और पारिवारिक वंश (वंश) की निरंतरता सुनिश्चित करती हैं।"
        ),
        AshtaLakshmiData(
            "Veera Lakshmi", "वीर लक्ष्मी",
            "Valor/Courage", "वीरता/साहस",
            "The Goddess of courage and strength (also called Dhairya Lakshmi). She grants the mental and physical strength required to overcome the battles of life and defeat inner enemies.",
            "साहस और शक्ति की देवी (जिन्हें धैर्य लक्ष्मी भी कहा जाता है)। वह जीवन की लड़ाई को पार करने और आंतरिक दुश्मनों को हराने के लिए आवश्यक मानसिक और शारीरिक शक्ति प्रदान करती हैं।"
        ),
        AshtaLakshmiData(
            "Vidya Lakshmi", "विद्या लक्ष्मी",
            "Knowledge", "ज्ञान",
            "The Goddess of wisdom and arts. Unlike Dhanalaksmi who gives gold, she gives the wealth of intellect. She is essential for students and seekers of spiritual truth.",
            "ज्ञान और कला की देवी। धनलक्ष्मी के विपरीत जो सोना देती हैं, यह बुद्धि का धन देती हैं। वह छात्रों और आध्यात्मिक सत्य के साधकों के लिए आवश्यक हैं।"
        ),
        AshtaLakshmiData(
            "Vijaya Lakshmi", "विजय लक्ष्मी",
            "Victory", "विजय",
            "The Goddess of victory. She grants success in all endeavors, be it court cases, wars, or personal struggles. She ensures that Dharma always triumphs over Adharma.",
            "जीत की देवी। वह सभी प्रयासों में सफलता प्रदान करती हैं, चाहे वह अदालती मामले हों, युद्ध हों या व्यक्तिगत संघर्ष। वह सुनिश्चित करती हैं कि धर्म हमेशा अधर्म पर विजयी हो।"
        )
    )

    // --- F. TEMPLES ---
    val temples = listOf(
        VishnuTempleData(
            "Badrinath", "बद्रीनाथ", "Uttarakhand", "Char Dham",
            "Located in the Himalayas, this is where Nara-Narayana meditate. It is one of the holiest shrines.",
            "हिमालय में स्थित, यह वह जगह है जहाँ नर-नारायण ध्यान करते हैं। यह सबसे पवित्र तीर्थस्थलों में से एक है।"
        ),
        VishnuTempleData(
            "Jagannath Puri", "जगन्नाथ पुरी", "Odisha", "Char Dham",
            "Here, Krishna is worshipped as the 'Lord of the Universe' with siblings Balabhadra and Subhadra.",
            "यहाँ, कृष्ण को भाई-बहनों बलभद्र और सुभद्रा के साथ 'ब्रह्मांड के स्वामी' के रूप में पूजा जाता है।"
        ),
        VishnuTempleData(
            "Ranganathaswamy", "रंगनाथस्वामी", "Srirangam (TN)", "Divya Desam",
            "The largest functioning Hindu temple in the world. Vishnu rests on Adishesha in the sleeping posture.",
            "दुनिया का सबसे बड़ा क्रियाशील हिंदू मंदिर। विष्णु आदिशेष पर शयन मुद्रा में विश्राम करते हैं।"
        ),
        VishnuTempleData(
            "Tirupati Balaji", "तिरुपति बालाजी", "Andhra Pradesh", "Divya Desam",
            "The richest and most visited temple, dedicated to Lord Venkateswara, the Kali Yuga avatar.",
            "सबसे अमीर और सबसे अधिक देखा जाने वाला मंदिर, भगवान वेंकटेश्वर को समर्पित, जो कलियुग के अवतार हैं।"
        ),
        VishnuTempleData(
            "Padmanabhaswamy", "पद्मनाभस्वामी", "Kerala", "Divya Desam",
            "Famous for its immense hidden vaults of gold. Vishnu is in the Anantashayana (Eternal Sleep) posture.",
            "अपने सोने के विशाल छिपे हुए तहखानों के लिए प्रसिद्ध। विष्णु अनंतशयन मुद्रा में हैं।"
        ),
        VishnuTempleData(
            "Dwarkadhish", "द्वारकाधीश", "Gujarat", "Char Dham",
            "The kingdom of Lord Krishna, now partly submerged. A major pilgrimage site for Krishna devotees.",
            "भगवान कृष्ण का राज्य, जो अब आंशिक रूप से जलमग्न है। कृष्ण भक्तों के लिए एक प्रमुख तीर्थ स्थल।"
        ),
        VishnuTempleData(
            "Guruvayur", "गुरुवायुर", "Kerala", "Bhuloka Vaikuntha",
            "Known as the Vaikuntha on Earth. The idol is said to be the one worshipped by Vasudeva and Krishna.",
            "इसे पृथ्वी पर वैकुंठ के रूप में जाना जाता है। कहा जाता है कि मूर्ति वही है जिसकी पूजा वासुदेव और कृष्ण करते थे।"
        ),
        VishnuTempleData(
            "Udupi Sri Krishna", "उडुपी श्री कृष्ण", "Karnataka", "Matha",
            "Founded by Madhvacharya. The deity is unique as it is worshipped through a window with nine holes (Navagraha Kindi).",
            "मध्वाचार्य द्वारा स्थापित। देवता अद्वितीय हैं क्योंकि उनकी पूजा नौ छेदों वाली खिड़की (नवग्रह किंडी) के माध्यम से की जाती है।"
        ),
        VishnuTempleData(
            "Mahalakshmi Kolhapur", "कोल्हापुर महालक्ष्मी", "Maharashtra", "Shakti Peetha",
            "It is said Lord Vishnu resides here eternally as Lakshmi. It is a major Shakti Peetha.",
            "कहा जाता है कि भगवान विष्णु यहाँ लक्ष्मी के रूप में निवास करते हैं। यह एक प्रमुख शक्ति पीठ है।",
            true
        ),
        VishnuTempleData(
            "Ashtalakshmi Temple", "अष्टलक्ष्मी मंदिर", "Chennai", "Theme Temple",
            "Dedicated to the eight forms of Goddess Lakshmi overlooking the ocean.",
            "देवी लक्ष्मी के आठ रूपों को समर्पित, जो समुद्र की ओर देखते हैं।",
            true
        )
    )

    // --- D. MANTRAS (Comprehensive List) ---
    val mantras = listOf(
        VishnuMantraData(
            "Moola Mantra (Ashtakshara)",
            "ॐ नमो नारायणाय",
            "Salutations to Narayana. The 8-syllable mantra that grants liberation (Moksha).",
            "नारायण को नमन। यह मोक्ष प्रदान करने वाला अष्टाक्षर मंत्र है।"
        ),
        VishnuMantraData(
            "Dwadasakshara Mantra",
            "ॐ नमो भगवते वासुदेवाय",
            "Salutations to the Indweller of all beings (Vasudeva). The 12-syllable Mukti mantra.",
            "वासुदेव (जो सबमें निवास करते हैं) को नमन। यह १२ अक्षरों का महामंत्र है।"
        ),
        VishnuMantraData(
            "Maha Mantra",
            "हरे कृष्ण हरे कृष्ण कृष्ण कृष्ण हरे हरे\nहरे राम हरे राम राम राम हरे हरे",
            "The Great Mantra for deliverance from the clutches of Kali Yuga.",
            "कलियुग के दोषों को हरने वाला और तारने वाला महामंत्र।"
        ),
        VishnuMantraData(
            "Vishnu Gayatri",
            "ॐ नारायणाय विद्महे वासुदेवाय धीमहि\nतन्नो विष्णुः प्रचोदयात्",
            "We meditate on Narayana, may Vasudeva grant us intellect and enlightenment.",
            "हम नारायण का ध्यान करते हैं, वासुदेव हमें बुद्धि प्रदान करें और सन्मार्ग पर प्रेरित करें।"
        ),
        VishnuMantraData(
            "Narasimha Mantra",
            "उग्रं वीरं महाविष्णुं ज्वलन्तं सर्वतोमुखम्।\nनृसिंहं भीषणं भद्रं मृत्युमृत्युं नमाम्यहम्॥",
            "I bow to the ferocious, heroic, burning, all-pervading Narasimha who destroys death itself.",
            "मैं उग्र, वीर और महाविष्णु स्वरूप नृसिंह को नमन करता हूँ जो मृत्यु का भी नाश करते हैं (मृत्युंजय)।"
        ),
        VishnuMantraData(
            "Rama Moola Mantra",
            "ॐ श्री रामाय नमः",
            "Salutations to Lord Rama, the ideal man and Supreme Lord.",
            "मर्यादा पुरुषोत्तम भगवान श्री राम को नमन।"
        ),
        VishnuMantraData(
            "Rama Taraka Mantra",
            "श्री राम जय राम जय जय राम",
            "Victory to Rama. The 'Taraka' mantra that carries the soul across the ocean of samsara.",
            "राम की जय। यह 'तारक' मंत्र है जो जीव को भवसागर से पार उतारता है।"
        ),
        VishnuMantraData(
            "Krishna Moola Mantra",
            "ॐ क्लीं कृष्णाय नमः",
            "Salutations to Krishna. Contains the 'Kleem' seed syllable of attraction and love.",
            "कृष्ण को नमन। इसमें आकर्षण और प्रेम का बीज मंत्र 'क्लीं' समाहित है।"
        ),
        VishnuMantraData(
            "Sudarshana Mantra",
            "ॐ सुदर्शनाय विद्महे महाज्वालाय धीमहि\nतन्नो चक्रः प्रचोदयात्",
            "Gayatri mantra invoking the Sudarshana Chakra for protection from enemies and negativity.",
            "शत्रुओं और नकारात्मकता से रक्षा के लिए भगवान के सुदर्शन चक्र का आह्वान।"
        ),
        VishnuMantraData(
            "Dhanvantari Mantra",
            "ॐ नमो भगवते वासुदेवाय धन्वन्तरये अमृतकलश हस्ताय...",
            "Mantra for health, healing diseases, and longevity. Invokes the Divine Physician.",
            "स्वास्थ्य, रोग निवारण और दीर्घायु के लिए देवताओं के वैद्य धन्वंतरि का मंत्र।"
        ),
        VishnuMantraData(
            "Hayagriva Mantra",
            "ज्ञानानन्दमयं देवं निर्मलस्फटिकाकृतिम्।\nआधारं सर्वविद्यानां हयग्रीवम् उपास्महे॥",
            "I worship Hayagriva, the reservoir of knowledge, pure as crystal, the basis of all learning.",
            "मैं हयग्रीव की उपासना करता हूँ जो ज्ञान का आनंद हैं, स्फटिक के समान निर्मल हैं और सभी विद्याओं के आधार हैं।"
        ),
        VishnuMantraData(
            "Venkateshwara Mantra",
            "ॐ नमो वेंकटेशाय",
            "Salutations to the Lord of Venkata Hill (Tirupati), the destroyer of sins.",
            "वेंकट पहाड़ी (तिरुपति) के स्वामी को नमन, जो पापों का नाश करते हैं।"
        ),
        VishnuMantraData(
            "Lakshmi Beeja Mantra",
            "ॐ श्रीं ह्रीं श्रीं कमले कमलालये प्रसीद प्रसीद...",
            "The powerful Beeja mantra for wealth, abundance, and the grace of Mahalakshmi.",
            "धन, प्रचुरता और महालक्ष्मी की कृपा के लिए शक्तिशाली बीज मंत्र।"
        ),
        VishnuMantraData(
            "Varaha Mantra",
            "ॐ नमो भगवते वराहरूपाय भूभुर्व: स्व: स्यात्...",
            "Mantra for removing obstacles related to land, property, and earth elements.",
            "भूमि, संपत्ति और वास्तु दोष संबंधी बाधाओं को दूर करने के लिए वराह मंत्र।"
        )
    )

    // --- E. 108 NAMES (Complete & Bilingual) ---
    val lakshmi108Names = listOf(
        NameEntry(1, "Prakriti", "प्रकृति", "Nature; The Primal Creative Force. (प्रकृति; मूल रचनात्मक शक्ति)"),
        NameEntry(2, "Vikriti", "विकृति", "Multi-Faceted Nature; Change. (विविध रूप; परिवर्तन)"),
        NameEntry(3, "Vidya", "विद्या", "Wisdom; Knowledge. (ज्ञान; विद्या)"),
        NameEntry(4, "Sarvabhutahitaprada", "सर्वभूतहितप्रदा", "Granter of well-being to all beings. (सभी प्राणियों का कल्याण करने वाली)"),
        NameEntry(5, "Shraddha", "श्रद्धा", "Devotion; Faith. (भक्ति; श्रद्धा)"),
        NameEntry(6, "Vibhuti", "विभूति", "Divine Wealth; Glory. (दिव्य ऐश्वर्य; वैभव)"),
        NameEntry(7, "Surabhi", "सुरभि", "Celestial Fragrance; Cow of Plenty. (दिव्य सुगंध; कामधेनु)"),
        NameEntry(8, "Paramatmika", "परमात्मिका", "The Supreme Soul. (परमात्मा स्वरूप)"),
        NameEntry(9, "Vacha", "वाचा", "Divine Speech. (दिव्य वाणी)"),
        NameEntry(10, "Padmalaya", "पद्मालया", "Residing on the Lotus. (कमल पर निवास करने वाली)"),
        NameEntry(11, "Padma", "पद्मा", "The Lotus. (कमल)"),
        NameEntry(12, "Shuchi", "शुचि", "Embodiment of Purity. (पवित्रता की मूर्ति)"),
        NameEntry(13, "Swaha", "स्वाहा", "Auspicious Offering (Wife of Agni). (अग्नि की पत्नी; आहुति)"),
        NameEntry(14, "Swadha", "स्वधा", "Dispeller of Inauspiciousness. (अशुभ नाशक; पितरों की तृप्ति)"),
        NameEntry(15, "Sudha", "सुधा", "Nectar (Amrita). (अमृत)"),
        NameEntry(16, "Dhanya", "धन्या", "Blessed; Gratitude. (धन्य; कृतज्ञता)"),
        NameEntry(17, "Hiranmayi", "हिरण्मयी", "Golden Appearance. (स्वर्णमयी)"),
        NameEntry(18, "Lakshmi", "लक्ष्मी", "Goddess of Wealth and Fortune. (धन और भाग्य की देवी)"),
        NameEntry(19, "Nitya-Pushta", "नित्यपुष्टा", "Eternally Nourished. (सदा पुष्ट/संतुष्ट)"),
        NameEntry(20, "Vibha", "विभा", "Radiant; Luminous. (दीप्तिमान; चमकदार)"),
        NameEntry(21, "Aditi", "अदिति", "Mother of Gods; Boundless. (देवमाता; असीम)"),
        NameEntry(22, "Deetya", "दीत्य", "Answerer of Prayers. (प्रार्थना सुनने वाली)"),
        NameEntry(23, "Deepta", "दीप्ता", "Flame-like; Shining. (ज्वलंत; चमकीली)"),
        NameEntry(24, "Vasudha", "वसुधा", "Earth; Provider of Wealth. (पृथ्वी; धन प्रदात्री)"),
        NameEntry(25, "Vasudharini", "वसुधारिणी", "Bearer of the Earth. (पृथ्वी को धारण करने वाली)"),
        NameEntry(26, "Kamala", "कमला", "Lotus Goddess. (कमल की देवी)"),
        NameEntry(27, "Kantha", "कान्ता", "Beautiful; Beloved. (सुंदर; प्रिय)"),
        NameEntry(28, "Kamakshi", "कामाक्षी", "One with Attractive Eyes. (सुंदर आंखों वाली)"),
        NameEntry(29, "Kamalasambhava", "कमलासम्भवा", "Born from the Lotus. (कमल से उत्पन्न)"),
        NameEntry(30, "Anugrahaprada", "अनुग्रहप्रदा", "Granter of Boons. (वरदान देने वाली)"),
        NameEntry(31, "Buddhi", "बुद्धि", "Intellect; Wisdom. (बुद्धि; ज्ञान)"),
        NameEntry(32, "Anagha", "अनघा", "Sinless; Pure. (पाप रहित; पवित्र)"),
        NameEntry(33, "Harivallabhi", "हरिवल्लभी", "Beloved of Hari (Vishnu). (हरि की प्रिय)"),
        NameEntry(34, "Ashoka", "अशोका", "Dispeller of Sorrow. (शोक रहित)"),
        NameEntry(35, "Amrita", "अमृता", "Nectar; Immortal. (अमृत; अमर)"),
        NameEntry(36, "Deepa", "दीपा", "Radiant Light. (दीपक; ज्योति)"),
        NameEntry(37, "Lokashokavinashini", "लोकशोकविनाशिनी", "Destroyer of World's Sorrow. (संसार का शोक नाश करने वाली)"),
        NameEntry(38, "Dharmanilaya", "धर्मनिलया", "Abode of Dharma. (धर्म का निवास)"),
        NameEntry(39, "Karuna", "करुणा", "Compassion. (करुणा; दया)"),
        NameEntry(40, "Lokamatri", "लोकमात्रे", "Mother of the World. (जगत जननी)"),
        NameEntry(41, "Padmapriya", "पद्मप्रिया", "Lover of Lotuses. (कमल प्रिय)"),
        NameEntry(42, "Padmahasta", "पद्महस्ता", "Holding a Lotus. (हाथ में कमल धारण करने वाली)"),
        NameEntry(43, "Padmakshi", "पद्माक्षी", "Lotus-Eyed. (कमल नयनी)"),
        NameEntry(44, "Padmasundari", "पद्मसुन्दरी", "Beautiful like a Lotus. (कमल जैसी सुंदर)"),
        NameEntry(45, "Padmodbhava", "पद्मोद्भवा", "Emerged from a Lotus. (कमल से उद्भूत)"),
        NameEntry(46, "Padmamukhi", "पद्ममुखी", "Lotus-Faced. (कमल मुखी)"),
        NameEntry(47, "Padmanabhapriya", "पद्मनाभप्रिया", "Beloved of Padmanabha. (पद्मनाभ की प्रिय)"),
        NameEntry(48, "Rama", "रमा", "Pleasing; Goddess of Fortune. (रमणीय; भाग्य देवी)"),
        NameEntry(49, "Padmamaladhara", "पद्ममालाधरा", "Wearer of Lotus Garland. (कमल की माला पहनने वाली)"),
        NameEntry(50, "Devi", "देवी", "The Goddess. (देवी)"),
        NameEntry(51, "Padmini", "पद्मिनी", "Lotus-like. (कमलिनी)"),
        NameEntry(52, "Padmagandhini", "पद्मगन्धिनी", "Fragrance of a Lotus. (कमल की गंध वाली)"),
        NameEntry(53, "Punyagandha", "पुण्यगन्धा", "Divine Fragrance. (पवित्र सुगंध)"),
        NameEntry(54, "Suprasanna", "सुप्रसन्ना", "Ever Cheerful. (सदा प्रसन्न)"),
        NameEntry(55, "Prasadabhimukhi", "प्रसादाभिमुखी", "Emerging to Grant Boons. (कृपा करने को तत्पर)"),
        NameEntry(56, "Prabha", "प्रभा", "Radiance. (प्रभा; चमक)"),
        NameEntry(57, "Chandravadana", "चंद्रवदना", "Moon-Faced. (चंद्र मुखी)"),
        NameEntry(58, "Chandra", "चंद्रा", "Cool like the Moon. (चंद्रमा जैसी शीतल)"),
        NameEntry(59, "Chandrasahodari", "चंद्रसहोदरी", "Sister of the Moon. (चंद्रमा की बहन)"),
        NameEntry(60, "Chaturbhuja", "चतुर्भुजा", "Four-Armed. (चार भुजाओं वाली)"),
        NameEntry(61, "Chandrarupa", "चंद्ररूपा", "Beautiful like the Moon. (चंद्र रूपी)"),
        NameEntry(62, "Indira", "इन्दिरा", "Radiant like the Sun. (सूर्य जैसी तेजस्वी)"),
        NameEntry(63, "Indusheetala", "इन्दुशीतला", "Cool like the Moon. (चांद जैसी शीतल)"),
        NameEntry(64, "Ahladajanani", "आह्लादजननी", "Source of Joy. (आनंद देने वाली)"),
        NameEntry(65, "Pushti", "पुष्टि", "Health; Nourishment. (पुष्टि; पोषण)"),
        NameEntry(66, "Shiva", "शिवा", "Auspicious. (कल्याणकारी)"),
        NameEntry(67, "Shivakari", "शिवकरी", "Source of Auspiciousness. (शुभ करने वाली)"),
        NameEntry(68, "Satya", "सत्या", "Truth. (सत्य स्वरूप)"),
        NameEntry(69, "Vimala", "विमला", "Pure. (निर्मल)"),
        NameEntry(70, "Vishwajanani", "विश्वजननी", "Mother of the Universe. (विश्व माता)"),
        NameEntry(71, "Pushti", "पुष्टि", "Possessor of Wealth. (संपन्नता)"),
        NameEntry(72, "Daridryanashini", "दारिद्र्यनाशिनी", "Destroyer of Poverty. (दरिद्रता नाशक)"),
        NameEntry(73, "Preeta", "प्रीता", "Affectionate. (प्रेममयी)"),
        NameEntry(74, "Pushkarini", "पुष्करिणी", "One with Lake-like Eyes. (पुष्कर जैसी आँखों वाली)"),
        NameEntry(75, "Shanta", "शान्ता", "Peaceful. (शांत)"),
        NameEntry(76, "Shuklamalyambara", "शुक्लमाल्याम्बरा", "Wearer of White Garlands. (श्वेत माला धारी)"),
        NameEntry(77, "Bhaskari", "भास्करी", "Radiant like the Sun. (सूर्य जैसी दीप्तिमान)"),
        NameEntry(78, "Bilvanilaya", "बिल्वनिलया", "Residing in the Bilva Tree. (बिल्व वृक्ष में निवास)"),
        NameEntry(79, "Vararoha", "वरारोहा", "Ready to Bestow Boons. (वरदान देने वाली)"),
        NameEntry(80, "Yashaswini", "यशस्विनी", "Famous. (यशस्वी)"),
        NameEntry(81, "Vasundhara", "वसुन्धरा", "Daughter of the Earth. (पृथ्वी की पुत्री)"),
        NameEntry(82, "Udaranga", "उदारांगा", "Endowed with Beautiful Limbs. (सुंदर अंगों वाली)"),
        NameEntry(83, "Harini", "हरिणी", "Doe-like. (हिरणी जैसी)"),
        NameEntry(84, "Hemamalini", "हेममालिनी", "Wearer of Golden Garlands. (स्वर्ण माला धारी)"),
        NameEntry(85, "Dhanadhanyakari", "धनधान्यकरी", "Bestower of Wealth and Grains. (धन-धान्य देने वाली)"),
        NameEntry(86, "Siddhi", "सिद्धि", "Perfection. (सिद्धि स्वरूप)"),
        NameEntry(87, "Straina", "स्त्रैण", "Submissive to Love. (प्रेम वश्या)"),
        NameEntry(88, "Saumya", "सौम्या", "Gentle. (सौम्य)"),
        NameEntry(89, "Shubhaprada", "शुभप्रदा", "Granter of Auspiciousness. (शुभ देने वाली)"),
        NameEntry(90, "Nripaveshmagatananda", "नृपवेश्मगतानंदा", "Joy of Palaces. (राजमहलों का आनंद)"),
        NameEntry(91, "Varalakshmi", "वरलक्ष्मी", "Boon-Bestowing Lakshmi. (वरदान देने वाली लक्ष्मी)"),
        NameEntry(92, "Vasuprada", "वसुप्रदा", "Bestower of Wealth. (धन प्रदात्री)"),
        NameEntry(93, "Shubha", "शुभा", "Auspicious One. (शुभ)"),
        NameEntry(94, "Hiranyaprakara", "हिरण्यप्राकारा", "Amidst Gold. (स्वर्ण घेरे में स्थित)"),
        NameEntry(95, "Samudratanaya", "समुद्रतनया", "Daughter of the Ocean. (समुद्र पुत्री)"),
        NameEntry(96, "Jaya", "जया", "Victory. (विजय)"),
        NameEntry(97, "Mangala", "मंगला", "Most Auspicious. (मंगलमय)"),
        NameEntry(98, "Devi", "देवी", "The Deity. (देवी)"),
        NameEntry(99, "Vishnuvakshah", "विष्णुवक्षः", "Residing on Vishnu's Chest. (विष्णु वक्ष स्थिता)"),
        NameEntry(100, "Vishnupatni", "विष्णुपत्नी", "Consort of Vishnu. (विष्णु पत्नी)"),
        NameEntry(101, "Prasannakshi", "प्रसन्नाक्षी", "Lively-Eyed. (प्रसन्न नयना)"),
        NameEntry(102, "Narayana-Samashrita", "नारायणसमाश्रिता", "Sheltered by Narayana. (नारायण की आश्रित)"),
        NameEntry(103, "Daridrya-Dhvamsini", "दारिद्र्यध्वंसिनी", "Destroyer of Poverty. (दरिद्रता नाशक)"),
        NameEntry(104, "Devi", "देवी", "The Goddess. (देवी)"),
        NameEntry(105, "Sarvopadrava-Varini", "सर्वोपद्रववारिणी", "Dispeller of all distress. (सभी उपद्रवों का नाश करने वाली)"),
        NameEntry(106, "Navadurga", "नवदुर्गा", "All Nine Forms of Durga. (नवदुर्गा स्वरूप)"),
        NameEntry(107, "Mahakali", "महाकाली", "The Great Kali. (महाकाली स्वरूप)"),
        NameEntry(108, "Brahma-Vishnu-Shivatmika", "ब्रह्माविष्णुशिवात्मिका", "Essence of Trinity. (त्रिमूर्ति स्वरूप)")
    )

    // --- G. WEAPONS & VEHICLES ---


        val attributes = listOf(
            DivineAttributeData(
                "Sudarshana Chakra", "सुदर्शन चक्र", "Weapon (Discus)",
                "Represents the eternal wheel of time (Kaal-Chakra) and the destruction of the ego (Ahankara). It restores Dharma by cutting through ignorance.",
                "समय के शाश्वत चक्र (काल-चक्र) और अहंकार के विनाश का प्रतीक। यह अज्ञान को काटकर धर्म की स्थापना करता है।",
                Icons.Default.Autorenew // Rotating icon representing Chakra
            ),
            DivineAttributeData(
                "Panchajanya Shankha", "पाञ्चजन्य शंख", "Conch Shell",
                "Represents the primeval sound of creation 'Om'. It symbolizes pure knowledge (Vidya) and the origin of the five elements.",
                "सृष्टि की आदि ध्वनि 'ओम' का प्रतीक। यह शुद्ध ज्ञान (विद्या) और पांच तत्वों की उत्पत्ति को दर्शाता है।",
                Icons.Default.SurroundSound // Sound icon
            ),
            DivineAttributeData(
                "Kaumodaki Gada", "कौमोदकी गदा", "Weapon (Mace)",
                "Symbolizes divine strength, authority, and the power of the intellect (Buddhi) to crush mental impurities.",
                "दिव्य शक्ति, अधिकार और मानसिक अशुद्धियों को कुचलने के लिए बुद्धि की शक्ति का प्रतीक।",
                Icons.Default.Hardware // Hammer/Mace like icon
            ),
            DivineAttributeData(
                "Padma", "पद्म (कमल)", "Flower (Lotus)",
                "Represents purity, spiritual unfolding, and the universe manifesting from the Lord. It is the symbol of beauty and truth.",
                "पवित्रता, आध्यात्मिक विकास और भगवान से प्रकट होने वाले ब्रह्मांड का प्रतीक। यह सुंदरता और सत्य का चिन्ह है।",
                Icons.Default.Spa // Flower icon
            ),
            DivineAttributeData(
                "Kaustubha Mani", "कौस्तुभ मणि", "Gem",
                "The pure consciousness of the individual soul (Jiva) that rests on the Lord's chest, signifying that He cherishes all souls.",
                "जीव की शुद्ध चेतना जो भगवान की छाती पर टिकी है, यह दर्शाती है कि वे सभी आत्माओं को प्रिय मानते हैं।",
                Icons.Default.Diamond
            ),
            DivineAttributeData(
                "Saranga Bow", "सारंग धनुष", "Weapon (Bow)",
                "Represents the cosmic delusion (Maya) and the sensory organs. Vishnu controls Maya through this bow.",
                "ब्रह्मांडीय माया और इंद्रियों का प्रतीक। विष्णु इस धनुष के माध्यम से माया को नियंत्रित करते हैं।",
                Icons.Default.Architecture
            ),
            DivineAttributeData(
                "Vaijayanti Mala", "वैजयंती माला", "Garland",
                "A garland made of 5 precious gems symbolizing the 5 elements (Earth, Water, Fire, Air, Space) surrounding the Lord.",
                "५ रत्नों से बनी माला जो भगवान को घेरने वाले ५ तत्वों (पृथ्वी, जल, अग्नि, वायु, आकाश) का प्रतीक है।",
                Icons.Default.FilterVintage
            )
        )

}
// ====================================================================
// 4. MAIN SCREEN
// ====================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VishnuDevScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }
    // Added "Attributes" to the list so index 4 works
    val tabs = listOf("10 Avatars", "Lakshmi & Family", "Temples", "Mantras", "Attributes")

    Scaffold(
        topBar = {
            Column(Modifier.background(VishnuColors.White)) {
                TopAppBar(
                    title = {
                        Column {
                            Text("Lord Vishnu", fontWeight = FontWeight.Black, color = VishnuColors.RoyalBlue, style = MaterialTheme.typography.headlineMedium)
                            Text("The Preserver (पालनहार)", fontSize = 14.sp, color = VishnuColors.TextLight)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = VishnuColors.White)
                )
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = VishnuColors.White,
                    edgePadding = 16.dp,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                            height = 3.dp,
                            color = VishnuColors.PitambarYellow
                        )
                    },
                    divider = { HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f)) }
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = {
                                Text(
                                    title,
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selectedTab == index) VishnuColors.RoyalBlue else VishnuColors.TextLight
                                )
                            }
                        )
                    }
                }
            }
        },
        containerColor = VishnuColors.CardBg
    ) { paddingValues ->
        Crossfade(
            targetState = selectedTab,
            animationSpec = tween(500),
            modifier = Modifier.padding(paddingValues),
            label = "VishnuTabs"
        ) { index ->
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                when (index) {
                    0 -> vishnuAvatarsTab()
                    1 -> vishnuLakshmiTab()
                    2 -> vishnuTemplesTab()
                    3 -> vishnuMantrasTab()
                    4 -> vishnuAttributesTab()
                }
                item { VishnuFooterNote() }
            }
        }
    }
}

// ====================================================================
// 5. TAB CONTENT EXTENSIONS
// ====================================================================
private fun LazyListScope.vishnuAvatarsTab() {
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
                        painter = painterResource(R.drawable.r5g2ycdkydrmw0cw2dqbzg7jrm),
                        contentDescription = "Lord Vishnu Expanded",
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
                .height(270.dp)
                .clickable { isImageExpanded.value = true },
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.r5g2ycdkydrmw0cw2dqbzg7jrm),
                contentDescription = "Lord Vishnu on Sheshnag",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
    item { VishnuHeroCard("Dashavatara (The 10 Avatars)", "दशावतार", "The principal forms taken to restore Dharma.", VishnuColors.OceanCyan) }
    items(VishnuRepo.dashavatara) { AvatarExpandableCard(it) }
}

private fun LazyListScope.vishnuLakshmiTab() {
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
                        painter = painterResource(R.drawable.dy3mmexygsrmw0cw2cnb9ytcr0),
                        contentDescription = "Mata Lakshmi Expanded",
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
                .clickable { isImageExpanded.value = true }, // Opens image on click
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.dy3mmexygsrmw0cw2cnb9ytcr0),
                contentDescription = "Mata Lakshmi",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
    item { VishnuHeroCard("Maha Lakshmi & Divine Family", "महालक्ष्मी और परिवार", "Lakshmi is the dynamic energy (Shakti) of Vishnu.", VishnuColors.LotusPink) }
    item { SectionHeader("Divine Consorts", "दिव्य पत्नियां", Icons.Default.Favorite) }
    items(VishnuRepo.consorts) { ConsortCard(it) }
    item { SectionHeader("Ashta Lakshmi", "अष्ट लक्ष्मी", Icons.Default.AutoAwesome) }
    items(VishnuRepo.ashtaLakshmi) { AshtaLakshmiCard(it) }
}

private fun LazyListScope.vishnuTemplesTab() {
    item {
        VishnuHeroCard(
            "Sacred Abodes (Dhams)",
            "पवित्र धाम और मंदिर",
            "Earthly embassies of Vaikuntha.",
            VishnuColors.TulsiGreen
        )
    }
    items(VishnuRepo.temples) { temple ->
        TempleCard(temple)
    }
}

private fun LazyListScope.vishnuMantrasTab() {
    item {
        VishnuHeroCard(
            "Mantras & Chants",
            "वैदिक मंत्र और स्तुति",
            "Sound (Shabda Brahman) is the first manifestation.",
            VishnuColors.RoyalBlue
        )
    }
    items(VishnuRepo.mantras) { mantra ->
        MantraCard(mantra)
    }
    item { SectionHeader("108 Names", "अष्टोत्तर शतनामावली", Icons.Default.Stars) }
    item { NamesGrid() }
}


// ====================================================================
// 6. UI COMPONENTS
// ====================================================================

@Composable
fun AttributeCard(data: DivineAttributeData) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = VishnuColors.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(shape = RoundedCornerShape(12.dp), color = VishnuColors.GoldAccent.copy(alpha = 0.15f), modifier = Modifier.size(56.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(imageVector = data.icon, contentDescription = null, tint = VishnuColors.GoldAccent, modifier = Modifier.size(32.dp))
                }
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(text = data.nameEn, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = VishnuColors.TextDark)
                Text(text = data.nameHi, fontSize = 14.sp, color = VishnuColors.RoyalBlue)
                Spacer(Modifier.height(4.dp))
                Surface(color = Color.LightGray.copy(alpha = 0.2f), shape = RoundedCornerShape(4.dp)) {
                    Text(text = data.type.uppercase(), modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                }
                Spacer(Modifier.height(8.dp))
                Text(text = data.symbolismEn, fontSize = 12.sp, color = VishnuColors.TextDark.copy(0.8f))
                Text(text = data.symbolismHi, fontSize = 12.sp, color = VishnuColors.TextLight)
            }
        }
    }
}

@Composable
fun VishnuHeroCard(titleEn: String, titleHi: String, desc: String, color: Color) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = color), elevation = CardDefaults.cardElevation(6.dp)) {
        Column(Modifier.padding(20.dp)) {
            Text(titleHi, style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
            Text(titleEn, style = MaterialTheme.typography.titleMedium, color = Color.White.copy(0.9f))
            Spacer(Modifier.height(8.dp))
            Text(desc, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(0.8f))
        }
    }
}

@Composable
fun AvatarExpandableCard(data: VishnuAvatarData) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).animateContentSize(animationSpec = spring(stiffness = Spring.StiffnessLow)).clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = VishnuColors.White),
        border = BorderStroke(1.dp, if(expanded) VishnuColors.RoyalBlue else Color.LightGray.copy(0.4f))
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = CircleShape, color = VishnuColors.RoyalBlue.copy(alpha = 0.1f), modifier = Modifier.size(48.dp)) {
                    Box(contentAlignment = Alignment.Center) { Icon(data.icon, null, tint = VishnuColors.RoyalBlue) }
                }
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text(data.nameEn, fontWeight = FontWeight.Bold, color = VishnuColors.TextDark, fontSize = 18.sp)
                    Text(data.nameHi, style = MaterialTheme.typography.bodyMedium, color = VishnuColors.RoyalBlue)
                    Text("${data.yuga} | ${data.timeline}", fontSize = 11.sp, color = Color.Gray)
                }
                Icon(if(expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, null, tint = Color.Gray)
            }
            if (expanded) {
                HorizontalDivider(Modifier.padding(vertical = 12.dp), color = Color.LightGray.copy(0.3f))
                Text("Title: ${data.title}", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(data.descriptionEn, style = MaterialTheme.typography.bodyMedium)
                Text(data.descriptionHi, style = MaterialTheme.typography.bodyMedium, color = VishnuColors.TextLight)
                Spacer(Modifier.height(12.dp))
                Surface(color = VishnuColors.PitambarYellow.copy(alpha = 0.1f), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Symbolism / प्रतीक", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = VishnuColors.GoldAccent)
                        Text(data.significanceEn, fontSize = 12.sp)
                        Text(data.significanceHi, fontSize = 12.sp, color = VishnuColors.TextLight)
                    }
                }
            }
        }
    }
}

@Composable
fun ConsortCard(data: VishnuConsortData) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = data.color.copy(0.05f)), border = BorderStroke(1.dp, data.color.copy(0.2f))) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Favorite, null, tint = data.color, modifier = Modifier.size(28.dp))
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(data.nameEn, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(data.nameHi, color = data.color, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(8.dp))
            Text("Role: ${data.roleEn} (${data.roleHi})", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Text(data.descriptionEn, fontSize = 13.sp)
            Text(data.descriptionHi, fontSize = 13.sp, color = VishnuColors.TextLight)
        }
    }
}

@Composable
fun AshtaLakshmiCard(data: AshtaLakshmiData) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = VishnuColors.White), elevation = CardDefaults.cardElevation(2.dp)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Icon(Icons.Default.BrightnessHigh, null, tint = VishnuColors.LotusPink, modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(data.nameEn, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(Modifier.width(8.dp))
                    Text("(${data.nameHi})", color = VishnuColors.LotusPink, fontSize = 14.sp)
                }
                Text("Aspect: ${data.aspectEn} • ${data.aspectHi}", fontSize = 12.sp, color = VishnuColors.GoldAccent)
                Text(data.descriptionEn, fontSize = 13.sp)
                Text(data.descriptionHi, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun TempleCard(data: VishnuTempleData) {
    val tint = if (data.isLakshmiTemple) VishnuColors.LotusPink else VishnuColors.TulsiGreen
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = VishnuColors.White), border = BorderStroke(1.dp, Color.LightGray.copy(0.5f))) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(if (data.isLakshmiTemple) Icons.Default.BrightnessHigh else Icons.Default.TempleHindu, null, tint = tint)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(data.nameEn, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(data.nameHi, color = tint, fontSize = 14.sp)
                }
                Spacer(Modifier.weight(1f))
                Surface(color = tint.copy(0.1f), shape = RoundedCornerShape(4.dp)) {
                    Text(data.category, modifier = Modifier.padding(6.dp), color = tint, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
            Text("📍 ${data.location}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
            Text(data.descriptionEn, fontSize = 13.sp)
            Text(data.descriptionHi, fontSize = 13.sp, color = VishnuColors.TextLight)
        }
    }
}

@Composable
fun MantraCard(data: VishnuMantraData) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = VishnuColors.RoyalBlue.copy(0.05f)), border = BorderStroke(1.dp, VishnuColors.RoyalBlue.copy(0.1f))) {
        Column(Modifier.padding(16.dp)) {
            Text(data.title, fontWeight = FontWeight.Bold, color = VishnuColors.RoyalBlue)
            Text(data.sanskrit, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF1A237E))
            HorizontalDivider(color = VishnuColors.RoyalBlue.copy(0.2f))
            Text(data.meaningEn, fontSize = 13.sp, fontStyle = FontStyle.Italic)
            Text(data.meaningHi, fontSize = 13.sp, color = VishnuColors.TextLight)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NamesGrid() {
    FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        VishnuRepo.lakshmi108Names.forEach { entry ->
            Surface(color = VishnuColors.LotusPink.copy(alpha = 0.05f), shape = RoundedCornerShape(8.dp), border = BorderStroke(1.dp, VishnuColors.LotusPink.copy(0.2f))) {
                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("${entry.id}. ${entry.nameEn}", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text(entry.nameHi, fontSize = 11.sp, color = VishnuColors.LotusPink)
                }
            }
        }
    }
}

@Composable
fun SectionHeader(titleEn: String, titleHi: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)) {
        Icon(icon, null, tint = VishnuColors.RoyalBlue, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(8.dp))
        Column {
            Text(titleEn, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(titleHi, fontSize = 12.sp, color = VishnuColors.TextLight)
        }
    }
}

@Composable
fun VishnuFooterNote() {
    Column(modifier = Modifier.fillMaxWidth().padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(Icons.Default.Spa, null, tint = VishnuColors.TulsiGreen)
        Spacer(Modifier.height(8.dp))
        Text("ॐ नमो नारायणाय", style = MaterialTheme.typography.headlineSmall, color = VishnuColors.RoyalBlue)
        Text("Source: Srimad Bhagavata & Vishnu Purana", fontSize = 10.sp, color = Color.Gray)
    }
}