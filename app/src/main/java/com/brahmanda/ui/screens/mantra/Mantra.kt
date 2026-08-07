package com.brahmanda.ui.screens.mantra

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// =================================================================
// 1. THEME & COLORS
// =================================================================

val SaffronLight = Color(0xFFFFE0B2)
val SaffronDark = Color(0xFFE65100)
val DeepBlue = Color(0xFF1A237E)
val CardBg = Color(0xFFFFF8E1)

// =================================================================
// 2. ENUMS & DATA MODELS
// =================================================================

enum class MantraSource(val displayName: String) {
    VEDA("Vedas (Shruti)"),
    UPANISHAD("Upanishads (Vedanta)"),
    PURANA("Puranas (Smriti)"),
    TANTRA("Tantra / Agamas"),
    ITIHASA("Ramayana/Mahabharata"),
    TRADITION("Guru Parampara"),
    SLOKA("Stotra / Sloka"),
    AGAMA("Agama Shastra")
}

enum class MantraPurpose(val label: String, val color: Color) {
    MOKSHA("Liberation", Color(0xFF673AB7)),          // Deep Purple
    PROTECTION("Protection", Color(0xFFD32F2F)),      // Red
    HEALTH("Health", Color(0xFF388E3C)),              // Green
    WEALTH("Wealth", Color(0xFFFBC02D)),              // Gold
    KNOWLEDGE("Knowledge", Color(0xFF1976D2)),        // Blue
    PEACE("Peace", Color(0xFF00BCD4)),                // Cyan
    SUCCESS("Success", Color(0xFFFF5722)),            // Orange
    GRAHA_SHANTI("Planetary", Color(0xFF795548)),     // Brown
    DEVOTION("Bhakti", Color(0xFFE91E63)),            // Pink
    NATURE("Nature/Elements", Color(0xFF8BC34A)),     // Light Green
    SIDDHI("Siddhi/Power", Color(0xFF607D8B)),        // Blue Grey
    VICTORY("Victory", Color(0xFFE64A19)),            // Deep Orange
    REMOVE_OBSTACLES("Obstacles", Color(0xFFFF9800)), // Amber
    REMOVE_FEAR("Fearlessness", Color(0xFF5D4037)),   // Dark Brown
    CREATIVITY("Creativity", Color(0xFF9C27B0)),      // Purple
    STABILITY("Stability", Color(0xFF455A64)),        // Blue Gray
    DISCIPLINE("Discipline", Color(0xFF263238)),      // Dark Slate
    COURAGE("Courage", Color(0xFFBF360C)),            // Rust
    ENERGY("Energy", Color(0xFFFFD600)),              // Sunny Yellow
    MARRIAGE("Marriage", Color(0xFFE91E63)),          // Pink
    PURIFICATION("Purification", Color(0xFF009688)),  // Teal
    HEALING("Healing", Color(0xFF4CAF50)),            // Light Green
    JUSTICE("Justice", Color(0xFF3E2723)),            // Very Dark Brown
    STRENGTH("Strength", Color(0xFFDD2C00)),          // Red Orange
    LOVE("Love", Color(0xFFE040FB)),                  // Magenta
    DHARMA("Dharma", Color(0xFF1A237E)),              // Dark Blue
    POWER("Power", Color(0xFFC2185B))                 // Dark Pink
}

data class MantraEntry(
    val id: String,
    val deity: String,
    val title: String,
    val sanskrit: String,
    val transliteration: String,
    val meaning: String,
    val source: MantraSource,
    val purposes: List<MantraPurpose>,
    val rishi: String? = null,
    val chantingNote: String? = null
)

data class MantraSection(
    val title: String,
    val mantras: List<MantraEntry>
)
// =================================================================
// 3. REPOSITORY (DATA CONTENT)
// =================================================================

object MantraRepository {

    // -----------------------------------------------------------
// SECTION 1: PRIMORDIAL & MAHAVAKYAS (The Great Sayings)
// -----------------------------------------------------------
    private val primordial = listOf(
        MantraEntry(
            id = "om_pranava",
            deity = "Brahman",
            title = "Pranava Mantra (Om)",
            sanskrit = "ॐ",
            transliteration = "AUM",
            meaning = "The primordial sound from which the universe manifests. It represents the waking, dreaming, and deep sleep states, and the Turiya (silence) beyond.",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "maha_prajnanam",
            deity = "Brahman",
            title = "Prajnanam Brahma",
            sanskrit = "प्रज्ञानं ब्रह्म",
            transliteration = "Prajñānaṃ Brahma",
            meaning = "Consciousness is Brahman. The definition of the Ultimate Reality as pure awareness. (Aitareya Upanishad - Rig Veda)",
            source = MantraSource.UPANISHAD,
            purposes = listOf(MantraPurpose.KNOWLEDGE)
        ),
        MantraEntry(
            id = "maha_aham",
            deity = "Self (Atman)",
            title = "Aham Brahmasmi",
            sanskrit = "अहं ब्रह्मास्मि",
            transliteration = "Ahaṃ Brahmāsmi",
            meaning = "I am Brahman. The realization that the individual self is identical to the Absolute. (Brihadaranyaka Upanishad - Yajur Veda)",
            source = MantraSource.UPANISHAD,
            purposes = listOf(MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "maha_tat",
            deity = "Guru-Shishya",
            title = "Tat Tvam Asi",
            sanskrit = "तत् त्वम् असि",
            transliteration = "Tat Tvam Asi",
            meaning = "That Thou Art. The instruction by the Guru realizing that the seeker is the Truth they seek. (Chandogya Upanishad - Sama Veda)",
            source = MantraSource.UPANISHAD,
            purposes = listOf(MantraPurpose.KNOWLEDGE)
        ),
        MantraEntry(
            id = "maha_ayam",
            deity = "Self",
            title = "Ayam Atma Brahma",
            sanskrit = "अयम् आत्मा ब्रह्म",
            transliteration = "Ayam Ātmā Brahma",
            meaning = "This Self is Brahman. The definitive statement that the inner Self (Atman) is the same as the Universal Soul. (Mandukya Upanishad - Atharva Veda)",
            source = MantraSource.UPANISHAD,
            purposes = listOf(MantraPurpose.MOKSHA)
        )
    )

    // -----------------------------------------------------------
// SECTION 2: VEDIC DEITIES (THE COSMIC FORCES)
// -----------------------------------------------------------
    private val vedicGods = listOf(
        MantraEntry(
            id = "vedic_agni",
            deity = "Agni",
            title = "Agni Suktam (First Verse)",
            sanskrit = "ॐ अग्निमीळे पुरोहितं यज्ञस्य देवमृत्विजम्। होतारं रत्नधातमम्॥",
            transliteration = "Om Agnim Ile Purohitam Yajnasya Devam Rritvijam, Hotaram Ratna Dhatamam",
            meaning = "I praise Agni, the chosen Priest, God, and minister of sacrifice, the invoker, the greatest bestower of treasures. (Rig Veda 1.1.1)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "vedic_indra",
            deity = "Indra",
            title = "Indra Prarthana",
            sanskrit = "ॐ इन्द्रं वो विश्वतस्परि हवामहे जनेभ्यः। अस्माकमस्तु केवलः॥",
            transliteration = "Om Indram Vo Vishvatas-Pari Havamahe Janebhyah, Asmakam Astu Kevalah",
            meaning = "We invoke Indra from all directions, from among all people. May He be ours alone (our protector). (Rig Veda 1.7.10)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.WEALTH, MantraPurpose.POWER)
        ),
        MantraEntry(
            id = "vedic_rudra",
            deity = "Rudra",
            title = "Rudra Mantra (Rudram)",
            sanskrit = "ॐ नमस्ते रुद्र मन्यव उतो त इषवे नमः। नमस्ते अस्तु धन्वने बाहुभ्यामुत ते नमः॥",
            transliteration = "Om Namaste Rudra Manyava Uto Ta Ishave Namah, Namaste Astu Dhanvane Bahubhyam Uta Te Namah",
            meaning = "Salutations to your anger, O Rudra, and to your arrow. Salutations to your bow and to your two arms. (Shri Rudram - Yajur Veda)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.PROTECTION, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "vedic_vishnu",
            deity = "Vishnu",
            title = "Vishnu Suktam",
            sanskrit = "ॐ इदं विष्णुर्विचक्रमे त्रेधा निदधे पदम्। समूढमस्य पांसुरे॥",
            transliteration = "Om Idam Vishnur Vichakrame Tredha Nidadhe Padam, Samudham Asya Pamsure",
            meaning = "Vishnu strode through this universe; He placed His foot in three ways. The whole world is gathered in the dust of His feet. (Rig Veda 1.22.17)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "vedic_varuna",
            deity = "Varuna",
            title = "Varuna Mantra",
            sanskrit = "ॐ तत्त्वा यामि ब्रह्मणा वन्दमानस्तदा शास्ते यजमानो हविर्भिः। अहेडमानो वरुणेह बोध्युरुशंस मा न आयुः प्र मोषीः॥",
            transliteration = "Om Tattva Yami Brahmana Vandamanas Tada Shaste Yajamano Havirbhih, Ahedamano Varuneha Bodhyurushamsa Ma Na Ayuh Pra Moshih",
            meaning = "Imploring you with prayers and oblations, O Varuna, I approach you. Do not be angry with us; do not take away our life span. (Rig Veda 1.24.11)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.HEALTH, MantraPurpose.PURIFICATION)
        ),
        MantraEntry(
            id = "vedic_saraswati",
            deity = "Saraswati",
            title = "Saraswati Mantra",
            sanskrit = "ॐ पावका नः सरस्वती वाजेभिर्वाजिनीवती। यज्ञं वष्टु धियावसुः॥",
            transliteration = "Om Pavaka Nah Saraswati Vajebhir Vajinivati, Yajnam Vashtu Dhiyavasuh",
            meaning = "May Saraswati, the purifier, rich in wealth and intellect, the rewarder of worship, accept our sacrifice. (Rig Veda 1.3.10)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "vedic_vayu",
            deity = "Vayu",
            title = "Vayu Prarthana",
            sanskrit = "ॐ वायुरावातु भेषजं शम्भु मयोभु नो हृदे।",
            transliteration = "Om Vayur Avatu Bheshajam Shambhu Mayobhu No Hride",
            meaning = "May Vayu blow his healing medicines to us; may he bring happiness and health to our hearts. (Rig Veda 10.186.1)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.NATURE)
        ),
        MantraEntry(
            id = "vedic_soma",
            deity = "Soma",
            title = "Soma Pavamana",
            sanskrit = "ॐ स्वादिष्ठया मदिष्ठया पवस्व सोम धारया। इन्द्राय पातवे सुतः॥",
            transliteration = "Om Svadishthaya Madishthaya Pavasva Soma Dharaya, Indraya Patave Sutah",
            meaning = "Flow on, O Soma, with your sweetest and most exhilarating stream, pressed for Indra to drink. (Rig Veda 9.1.1)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "vedic_aditi",
            deity = "Aditi",
            title = "Aditi Mantra",
            sanskrit = "ॐ अदितिर्द्यौरदितिरन्तरिक्षमदितिर्माता स पिता स पुत्रः।",
            transliteration = "Om Aditir Dyaur Aditir Antariksham Aditir Mata Sa Pita Sa Putrah",
            meaning = "Aditi is the Heaven, Aditi is mid-air, Aditi is the Mother, the Father, and the Son. She is all the Gods. (Rig Veda 1.89.10)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.PROTECTION)
        ),
        MantraEntry(
            id = "vedic_savitar",
            deity = "Savitar",
            title = "Savitar Mantra",
            sanskrit = "ॐ हिरण्यगर्भः समवर्तताग्रे भूतस्य जातः पतिरेक आसीत्।",
            transliteration = "Om Hiranyagarbhah Samavartatagre Bhutasya Jatah Patireka Asit",
            meaning = "In the beginning was the Golden Womb (Hiranyagarbha); He was the one Lord of all that is created. (Rig Veda 10.121.1)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "vedic_mitra",
            deity = "Mitra",
            title = "Mitra Mantra",
            sanskrit = "ॐ मित्रो जनान् यातयति ब्रुवाणो मित्रो दाधार पृथिवीमुत द्याम्।",
            transliteration = "Om Mitro Janan Yatayati Bruvano Mitro Dadhara Prithivim Uta Dyam",
            meaning = "Mitra, when speaking, stirs men to activity; Mitra supports the earth and the heaven. (Rig Veda 3.59.1)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "vedic_brihaspati",
            deity = "Brihaspati",
            title = "Brihaspati Mantra",
            sanskrit = "ॐ बृहस्पते अति यदर्यो अर्हाद् द्युमद्विभाति क्रतुमज्जनेषु।",
            transliteration = "Om Brihaspate Ati Yadaryo Arhad Dyumad-Vibhati Kratumaj-Janeshu",
            meaning = "O Brihaspati, that which shines brightly among the people and is full of wisdom, that which is desired by the noble ones... (Rig Veda 2.23.15)",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "vedic_ashvini",
            deity = "Ashvini Kumaras",
            title = "Ashvini Mantra",
            sanskrit = "ॐ अश्विनौ तेजसा चक्षू प्राणेन सरस्वती वीर्यम्।",
            transliteration = "Om Ashvinau Tejasa Chakshu Pranena Saraswati Viryam",
            meaning = "May the Ashvins grant us brilliance in our eyes, and Saraswati grant vitality to our breath.",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.HEALTH)
        )
    )

    // -----------------------------------------------------------
// SECTION 3: THE 12 ADITYAS (SOLAR DEITIES & MONTHS)
// -----------------------------------------------------------
    private val adityas = listOf(
        MantraEntry(
            id = "aditya_dhata",
            deity = "Dhata (The Creator)",
            title = "Dhata Aditya Mantra",
            sanskrit = "ॐ धात्रे नमः",
            transliteration = "Om Dhatre Namah",
            meaning = "Salutations to the Creator. As the solar force of the month Chaitra (March-April), He creates and arranges the living beings for the new year.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "aditya_aryaman",
            deity = "Aryaman (The Noble)",
            title = "Aryaman Aditya Mantra",
            sanskrit = "ॐ अर्यम्णे नमः",
            transliteration = "Om Aryamne Namah",
            meaning = "Salutations to the Noble One. Ruling the month Vaishakha (April-May), He represents the nobility, tradition, and the endurance of the sun.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.WEALTH)
        ),
        MantraEntry(
            id = "aditya_mitra",
            deity = "Mitra (The Friend)",
            title = "Mitra Aditya Mantra",
            sanskrit = "ॐ मित्राय नमः",
            transliteration = "Om Mitraya Namah",
            meaning = "Salutations to the Universal Friend. Ruling Jyeshtha (May-June), He organizes the world and calls humanity to activity with compassion.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.NATURE)
        ),
        MantraEntry(
            id = "aditya_varuna",
            deity = "Varuna (The Encompasser)",
            title = "Varuna Aditya Mantra",
            sanskrit = "ॐ वरुणाय नमः",
            transliteration = "Om Varunaya Namah",
            meaning = "Salutations to the Lord of Waters. Ruling Ashadha (June-July), He commands the cosmic ocean and the moral law (Rta) as the solstice begins.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.NATURE, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "aditya_indra",
            deity = "Indra (The King)",
            title = "Indra Aditya Mantra",
            sanskrit = "ॐ इन्द्राय नमः",
            transliteration = "Om Indraya Namah",
            meaning = "Salutations to the King. Ruling Shravana (July-August), He destroys the enemies of the harvest (drought/darkness) using the power of the monsoon sun.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.POWER)
        ),
        MantraEntry(
            id = "aditya_vivasvan",
            deity = "Vivasvan (The Radiant)",
            title = "Vivasvan Aditya Mantra",
            sanskrit = "ॐ विवस्वते नमः",
            transliteration = "Om Vivasvate Namah",
            meaning = "Salutations to the Radiant One. Ruling Bhadrapada (Aug-Sept), He is the first sacrificer and the ancestor of all beings (Father of Manu).",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.HEALTH)
        ),
        MantraEntry(
            id = "aditya_pushan",
            deity = "Pushan (The Nourisher)",
            title = "Pushan Aditya Mantra",
            sanskrit = "ॐ पूष्णे नमः",
            transliteration = "Om Pushne Namah",
            meaning = "Salutations to the Nourisher. Ruling Ashvina (Sept-Oct), He feeds the herds, lights the path for travelers, and recovers lost wealth.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.WEALTH)
        ),
        MantraEntry(
            id = "aditya_parjanya",
            deity = "Parjanya (The Rain)",
            title = "Parjanya Aditya Mantra",
            sanskrit = "ॐ पर्जन्याय नमः",
            transliteration = "Om Parjanyaya Namah",
            meaning = "Salutations to the Rain Giver. Ruling Kartika (Oct-Nov), He represents the solar power that stimulates the clouds to release life-giving water.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.NATURE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "aditya_amsa",
            deity = "Amsa (The Portion)",
            title = "Amsa Aditya Mantra",
            sanskrit = "ॐ अंशाय नमः",
            transliteration = "Om Amshaya Namah",
            meaning = "Salutations to the Divine Portion. Ruling Margashirsha (Nov-Dec), He represents the equitable share of divine merit and luck.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "aditya_bhaga",
            deity = "Bhaga (The Inheritor)",
            title = "Bhaga Aditya Mantra",
            sanskrit = "ॐ भगाय नमः",
            transliteration = "Om Bhagaya Namah",
            meaning = "Salutations to the Bestower of Fortune. Ruling Pausha (Dec-Jan), He is the blind god who distributes wealth and enjoyment impartially.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "aditya_tvashta",
            deity = "Tvashta (The Shaper)",
            title = "Tvashta Aditya Mantra",
            sanskrit = "ॐ त्वष्ट्रे नमः",
            transliteration = "Om Tvashtre Namah",
            meaning = "Salutations to the Divine Architect. Ruling Magha (Jan-Feb), He shapes forms within the womb and crafts the weapons of the gods.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.KNOWLEDGE)
        ),
        MantraEntry(
            id = "aditya_vishnu",
            deity = "Vishnu (The Pervader)",
            title = "Vishnu Aditya Mantra",
            sanskrit = "ॐ विष्णवे नमः",
            transliteration = "Om Vishnave Namah",
            meaning = "Salutations to the All-Pervading One. Ruling Phalguna (Feb-March), He represents the eternal solar power that spans the three worlds.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.MOKSHA, MantraPurpose.PROTECTION)
        )
    )

    // -----------------------------------------------------------
// SECTION 4: THE TRIDEV, AVATARS & DIVINE FORMS
// -----------------------------------------------------------
    private val tridev = listOf(
        MantraEntry(
            id = "brahma_gayatri",
            deity = "Brahma",
            title = "Brahma Gayatri",
            sanskrit = "ॐ वेदात्मनाय विद्महे हिरण्यगर्भाय धीमहि। तन्नो ब्रह्म प्रचोदयात्॥",
            transliteration = "Om Vedatmanaya Vidmahe Hiranyagarbhaya Dhimahi, Tanno Brahma Prachodayat",
            meaning = "We meditate on the Soul of the Vedas, the Golden Womb of creation. May Lord Brahma illuminate our intellect and creativity.",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "vishnu_mool",
            deity = "Vishnu",
            title = "Narayana Mool Mantra",
            sanskrit = "ॐ नमो नारायणाय",
            transliteration = "Om Namo Narayanaya",
            meaning = "I bow to the Supreme Shelter (Narayana), the one who dwells in all beings and in whom all beings dwell. A mantra for liberation.",
            source = MantraSource.AGAMA,
            purposes = listOf(MantraPurpose.MOKSHA, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "shiva_pancha",
            deity = "Shiva",
            title = "Panchakshari Mantra",
            sanskrit = "ॐ नमः शिवाय",
            transliteration = "Om Namah Shivaya",
            meaning = "Salutations to Shiva, the Auspicious One. The five syllables represent the purification of the five elements within the human body.",
            source = MantraSource.VEDA, // Yajur Veda (Rudram)
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "dattatreya",
            deity = "Dattatreya",
            title = "Datta Mool Mantra",
            sanskrit = "ॐ द्रां दत्तात्रेयाय नमः",
            transliteration = "Om Dram Dattatreyaya Namah",
            meaning = "Salutations to Lord Dattatreya, the unified form of the Trinity (Brahma-Vishnu-Shiva) and the Supreme Guru of nature.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.PROTECTION)
        ),
        MantraEntry(
            id = "ayyappa",
            deity = "Ayyappa",
            title = "Harihara Putra Mantra",
            sanskrit = "ॐ स्वामीये शरणम् अयप्पा",
            transliteration = "Om Swamiye Sharanam Ayyappa",
            meaning = "I seek absolute refuge in Lord Ayyappa, the son of Hari (Vishnu) and Hara (Shiva), the upholder of Dharma.",
            source = MantraSource.TRADITION,
            purposes = listOf(MantraPurpose.DEVOTION, MantraPurpose.PROTECTION)
        )
    )

    private val dashavatar = listOf(
        MantraEntry(
            id = "av_matsya",
            deity = "1. Matsya (The Fish)",
            title = "Matsya Mantra",
            sanskrit = "ॐ मत्स्य रूपाय नमः",
            transliteration = "Om Matsya Rupaya Namah",
            meaning = "Salutations to the Fish Avatar, who saved the Vedas and the seeds of creation from the great deluge.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.KNOWLEDGE)
        ),
        MantraEntry(
            id = "av_kurma",
            deity = "2. Kurma (The Tortoise)",
            title = "Kurma Mantra",
            sanskrit = "ॐ कूर्म रूपाय नमः",
            transliteration = "Om Kurma Rupaya Namah",
            meaning = "Salutations to the Tortoise Avatar, the base of stability who supported the mountain during the churning of the cosmic ocean.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.WEALTH)
        ),
        MantraEntry(
            id = "av_varaha",
            deity = "3. Varaha (The Boar)",
            title = "Varaha Mantra",
            sanskrit = "ॐ वराह रूपाय नमः",
            transliteration = "Om Varaha Rupaya Namah",
            meaning = "Salutations to the Boar Avatar, who lifted the Earth from the cosmic depths, representing the restoration of Dharma.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.PROTECTION)
        ),
        MantraEntry(
            id = "av_narasimha",
            deity = "4. Narasimha (Man-Lion)",
            title = "Narasimha Gayatri",
            sanskrit = "ॐ वज्रनखाय विद्महे तीक्ष्णदंष्ट्राय धीमहि। तन्नो नारसिंह प्रचोदयात्॥",
            transliteration = "Om Vajranakhaya Vidmahe Tikshna-Damshtraya Dhimahi, Tanno Narasimha Prachodayat",
            meaning = "We meditate on He with the diamond-hard claws and sharp teeth. May the Man-Lion protect us and inspire our courage.",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.POWER)
        ),
        MantraEntry(
            id = "av_vamana",
            deity = "5. Vamana (The Dwarf)",
            title = "Vamana Mantra",
            sanskrit = "ॐ त्रिविक्रमाय नमः",
            transliteration = "Om Trivikramaya Namah",
            meaning = "Salutations to the One who conquered the three worlds in three steps (Trivikrama), teaching humility and charity.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.WEALTH)
        ),
        MantraEntry(
            id = "av_parashu",
            deity = "6. Parashurama (The Warrior)",
            title = "Parashurama Mantra",
            sanskrit = "ॐ जामदग्न्याय नमः",
            transliteration = "Om Jamadagnyaya Namah",
            meaning = "Salutations to the son of Jamadagni, the wielder of the Axe, who removed tyranny and established justice.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.POWER)
        ),
        MantraEntry(
            id = "av_rama",
            deity = "7. Rama (The Ideal King)",
            title = "Rama Taraka Mantra",
            sanskrit = "श्री राम जय राम जय जय राम",
            transliteration = "Shri Rama Jaya Rama Jaya Jaya Rama",
            meaning = "Victory to Lord Rama. This 'Taraka' mantra is the ferry that carries the soul across the ocean of Samsara (cycle of birth and death).",
            source = MantraSource.TRADITION,
            purposes = listOf(MantraPurpose.MOKSHA, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "av_krishna",
            deity = "8. Krishna (The Divine)",
            title = "Hare Krishna Mahamantra",
            sanskrit = "हरे कृष्ण हरे कृष्ण कृष्ण कृष्ण हरे हरे। हरे राम हरे राम राम राम हरे हरे॥",
            transliteration = "Hare Krishna Hare Krishna Krishna Krishna Hare Hare, Hare Rama Hare Rama Rama Rama Hare Hare",
            meaning = "A plea to the Lord's internal energy (Hare) to engage the soul in the service of the All-Attractive (Krishna) and the Supreme Enjoyer (Rama).",
            source = MantraSource.UPANISHAD, // Kali-Santarana Upanishad
            purposes = listOf(MantraPurpose.DEVOTION, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "av_buddha",
            deity = "9. Buddha (The Enlightened)",
            title = "Buddha Mantra",
            sanskrit = "ॐ मुनि मुनि महामुनये स्वाहा",
            transliteration = "Om Muni Muni Mahamunaye Svaha",
            meaning = "Salutations to the Sage, the Great Sage, the Enlightened One. Represents non-violence and supreme compassion.",
            source = MantraSource.TRADITION,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.KNOWLEDGE)
        ),
        MantraEntry(
            id = "av_kalki",
            deity = "10. Kalki (The Future)",
            title = "Kalki Mantra",
            sanskrit = "ॐ कल्किने नमः",
            transliteration = "Om Kalkine Namah",
            meaning = "Salutations to Kalki, the destroyer of filth (Kali) and the restorer of Satya Yuga, who rides the white horse Devadatta.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.SUCCESS)
        )
    )

    // -----------------------------------------------------------
// SECTION 5: SHAKTI FORMS (MAHAVIDYAS, NAVADURGA, MATRIKAS)
// -----------------------------------------------------------
    private val mahavidyas = listOf(
        MantraEntry(
            id = "mv_kali",
            deity = "1. Kali",
            title = "Dakshina Kali Mantra",
            sanskrit = "ॐ क्रीं काल्यै नमः",
            transliteration = "Om Kreem Kalyai Namah",
            meaning = "Salutations to Kali, the remover of darkness and ego. 'Kreem' is the seed of transformation and liberation.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "mv_tara",
            deity = "2. Tara",
            title = "Neila Tara Mantra",
            sanskrit = "ॐ ह्रीं स्त्रीं हुं फट्",
            transliteration = "Om Hreem Streem Hum Phat",
            meaning = "The Saviour Goddess who guides the soul across the turbulent ocean of existence. Invoked for supreme knowledge.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.PROTECTION)
        ),
        MantraEntry(
            id = "mv_tripura",
            deity = "3. Tripura Sundari (Lalita)",
            title = "Panchadashakshari Mantra",
            sanskrit = "क ए ई ल ह्रीं । ह स क ह ल ह्रीं । स क ल ह्रीं ॥",
            transliteration = "Ka E I La Hreem, Ha Sa Ka Ha La Hreem, Sa Ka La Hreem",
            meaning = "The supreme mantra of Sri Vidya. She is the Beautiful Goddess of the Three Worlds (Waking, Dreaming, Deep Sleep).",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.MOKSHA, MantraPurpose.KNOWLEDGE)
        ),
        MantraEntry(
            id = "mv_bhuvan",
            deity = "4. Bhuvaneshwari",
            title = "Maya Beej Mantra",
            sanskrit = "ॐ ह्रीं भुवनेश्वर्यै नमः",
            transliteration = "Om Hreem Bhuvaneshvaryai Namah",
            meaning = "Salutations to the Queen of the Universe. 'Hreem' is the seed of Maya (Illusion) and cosmic space.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.WEALTH)
        ),
        MantraEntry(
            id = "mv_bhairavi",
            deity = "5. Bhairavi",
            title = "Bhairavi Mantra",
            sanskrit = "ॐ ह्सैं ह्सकरीं ह्सैं",
            transliteration = "Om Hsaim Hsakareem Hsaim",
            meaning = "The Fierce Goddess representing the heat of Tapas (austerity) and the inevitable power of death.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.POWER)
        ),
        MantraEntry(
            id = "mv_chinna",
            deity = "6. Chhinnamasta",
            title = "Prachanda Chandika Mantra",
            sanskrit = "श्रीं ह्रीं क्लीं ऐं वज्रवैरोचनीये हूं हूं फट् स्वाहा",
            transliteration = "Shreem Hreem Kleem Aim Vajra-Vairochaniye Hum Hum Phat Svaha",
            meaning = "The Self-Decapitated Goddess who feeds the world with her own life force. Represents radical self-transcendence.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "mv_dhuma",
            deity = "7. Dhumavati",
            title = "Dhumavati Mantra",
            sanskrit = "ॐ धूं धूमावत्यै नमः",
            transliteration = "Om Dhum Dhumavatyai Namah",
            meaning = "The Widow Goddess of the void and smoke. She reveals the ultimate truth by destroying all false hopes and illusions.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "mv_bagala",
            deity = "8. Bagalamukhi",
            title  = "Bagalamukhi Mool Mantra",
            sanskrit = "ॐ ह्लीं बगलामुख्यै सर्वदुष्टानां वाचं मुखं पदं स्तम्भय जिह्वां कीलय बुद्धिं विनाशय ह्लीं ॐ स्वाहा",
            transliteration = "Om Hleem Bagalamukhyai Sarva Dushtanam Vacham Mukham Padam Stambhaya Jihvam Keelaya Buddhim Vinashaya Hleem Om Svaha",
            meaning = "Om, Hleem to Bagalamukhi. Paralyze the speech, mouth, and feet of all wicked people. Pin (nail) their tongue and destroy their wicked intellect. Hleem Om Svaha.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.VICTORY, MantraPurpose.SIDDHI)
        ),
        MantraEntry(
            id = "mv_matangi",
            deity = "9. Matangi",
            title = "Raja Matangi Mantra",
            sanskrit = "ॐ ह्रीं क्लीं हूं मातंग्यै फट् स्वाहा",
            transliteration = "Om Hreem Kleem Hum Matangyai Phat Svaha",
            meaning = "The Tantric form of Saraswati. She governs speech, music, knowledge, and the arts of the outcast.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "mv_kamala",
            deity = "10. Kamala",
            title = "Kamala Mantra",
            sanskrit = "ॐ श्रीं ह्रीं श्रीं कमले कमलालये प्रसीद प्रसीद श्रीं ह्रीं श्रीं ॐ महालक्ष्म्यै नमः",
            transliteration = "Om Shreem Hreem Shreem Kamale Kamalalaye Prasida Prasida...",
            meaning = "The Tantric Lakshmi. The Lotus Goddess representing material prosperity, fertility, and royal power.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.SUCCESS)
        )
    )

    private val navadurga = listOf(
        MantraEntry(
            id = "nd_1",
            deity = "1. Shailaputri",
            title = "Pratipada Mantra",
            sanskrit = "वन्दे वाञ्छितलाभाय चन्द्रार्धकृतशेखराम्। वृषारूढां शूलधरां शैलपुत्रीं यशस्विनीम्॥",
            transliteration = "Vande Vanchhitalabhaya Chandrardhakritashekharam, Vrisharudham Shuladharam Shailaputrim Yashasvinim",
            meaning = "I worship Mother Shailaputri (Daughter of Mountain), who rides the bull and carries a trident, for the fulfillment of desires.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.STABILITY)
        ),
        MantraEntry(
            id = "nd_2",
            deity = "2. Brahmacharini",
            title = "Dwitiya Mantra",
            sanskrit = "दधाना करपद्माभ्यामक्षमालाकमण्डलू। देवी प्रसीदतु मयि ब्रह्मचारिण्यनुत्तमा॥",
            transliteration = "Dadhana Karapadmabhyam Akshamala Kamandalu, Devi Prasidatu Mayi Brahmacharinyanuttama",
            meaning = "May Goddess Brahmacharini, holding a rosary and water pot, be pleased with me. She represents penance and asceticism.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.DISCIPLINE)
        ),
        MantraEntry(
            id = "nd_3",
            deity = "3. Chandraghanta",
            title = "Tritiya Mantra",
            sanskrit = "पिण्डजप्रवरारूढा चण्डकोपास्त्रकैर्युता। प्रसीदतु नः देवी चन्द्रघण्टेति विश्रुता॥",
            transliteration = "Pindajapravararudha Chandakopastrakairyuta, Prasidatu Nah Devi Chandraghanteti Vishruta",
            meaning = "May Chandraghanta, who rides a tiger and holds many weapons, be propitious. She wears a half-moon shaped like a bell.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.COURAGE)
        ),
        MantraEntry(
            id = "nd_4",
            deity = "4. Kushmanda",
            title = "Chaturthi Mantra",
            sanskrit = "सुरासम्पूर्णकलशं रुधिराप्लुतमेव च। दधाना हस्तपद्माभ्यां कूष्माण्डा शुभदास्तु मे॥",
            transliteration = "Surasampurnakalasham Rudhiraplutameva Cha, Dadhana Hastapadmabhyam Kushmanda Shubhadastu Me",
            meaning = "May Kushmanda, the creator of the cosmic egg, holding a pot of nectar, grant me auspiciousness and health.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.ENERGY)
        ),
        MantraEntry(
            id = "nd_5",
            deity = "5. Skandamata",
            title = "Panchami Mantra",
            sanskrit = "सिंहासनगता नित्यं पद्माश्रितकरद्वया। शुभदास्तु सदा देवी स्कन्दमाता यशस्विनी॥",
            transliteration = "Simhasanagata Nityam Padmashritakaradvaya, Shubhadastu Sada Devi Skandamata Yashasvini",
            meaning = "May Skandamata, the mother of Skanda (Kartikeya), who sits on a lion and holds lotuses, grant us eternal welfare.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "nd_6",
            deity = "6. Katyayani",
            title = "Shashthi Mantra",
            sanskrit = "चन्द्रहासोज्ज्वलकरा शार्दूलवरवाहना। कात्यायनी शुभं दद्याद् देवी दानवघातिनी॥",
            transliteration = "Chandrahasojjvalakara Shardulavaravahana, Katyayani Shubham Dadyad Devi Danavaghatini",
            meaning = "May Katyayani, the slayer of demons, who wields a shining sword and rides a tiger, bestow auspiciousness upon us.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.MARRIAGE)
        ),
        MantraEntry(
            id = "nd_7",
            deity = "7. Kalaratri",
            title = "Saptami Mantra",
            sanskrit = "एकवेणी जपाकर्णपूरा नग्ना खरास्थिता। लम्बोष्ठी कर्णिकाकर्णी तैलाभ्यक्तशरीरिणी॥",
            transliteration = "Ekaveni Japakarnapura Nagna Kharasthita, Lamboshthi Karnikakarni Tailabhyaktasharirini",
            meaning = "Salutations to Kalaratri, the Dark Night, the destroyer of darkness and ignorance, who is fearless and grants fearlessness.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.REMOVE_FEAR)
        ),
        MantraEntry(
            id = "nd_8",
            deity = "8. Mahagauri",
            title = "Ashtami Mantra",
            sanskrit = "श्वेते वृषे समारूढा श्वेताम्बरधरा शुचिः। महागौरी शुभं दद्यान्महादेवप्रमोददा॥",
            transliteration = "Shvete Vrishe Samarudha Shvetambaradhara Shuchih, Mahagauri Shubham Dadyan Mahadeva Pramodada",
            meaning = "May Mahagauri, clad in white, riding a white bull, the delight of Mahadeva (Shiva), grant us purity and peace.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.PURIFICATION)
        ),
        MantraEntry(
            id = "nd_9",
            deity = "9. Siddhidatri",
            title = "Navami Mantra",
            sanskrit = "सिद्धगन्धर्वयक्षाद्यैरसुरैरमरैरपि। सेव्यमाना सदा भूयात् सिद्धिदा सिद्धिदायिनी॥",
            transliteration = "Siddhagandharvayakhsadyair Asurairamarairapi, Sevyamana Sada Bhuyat Siddhida Siddhadayini",
            meaning = "May Siddhidatri, who is worshipped by Siddhas, Gandharvas, Gods, and Demons alike, grant us all perfections (Siddhis).",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.MOKSHA)
        )
    )

    private val matrikas = listOf(
        MantraEntry(
            id = "mat_1",
            deity = "Brahmani",
            title = "Brahmani Mantra",
            sanskrit = "ॐ हंसवाहिन्यै विद्महे वाणीश्वर्यै धीमहि। तन्नो ब्राह्मणी प्रचोदयात्॥",
            transliteration = "Om Hamsavahinyai Vidmahe Vanishvaryai Dhimahi, Tanno Brahmani Prachodayat",
            meaning = "Shakti of Brahma. She rides the swan and represents the creative aspect of the Mother.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.CREATIVITY)
        ),
        MantraEntry(
            id = "mat_2",
            deity = "Maheshwari",
            title = "Maheshwari Mantra",
            sanskrit = "ॐ वृषवाहिन्यै विद्महे शूलहस्तायै धीमहि। तन्नो माहेश्वरी प्रचोदयात्॥",
            transliteration = "Om Vrishavahinyai Vidmahe Shulahastayai Dhimahi, Tanno Maheshvari Prachodayat",
            meaning = "Shakti of Shiva. She rides the bull and wields the trident, representing peace and power.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.PROTECTION)
        ),
        MantraEntry(
            id = "mat_3",
            deity = "Kaumari",
            title = "Kaumari Mantra",
            sanskrit = "ॐ शिखिवाहिन्यै विद्महे शक्तिहस्तायै धीमहि। तन्नो कौमारी प्रचोदयात्॥",
            transliteration = "Om Shikhivahinyai Vidmahe Shaktihastayai Dhimahi, Tanno Kaumari Prachodayat",
            meaning = "Shakti of Kartikeya (Kumara). She rides the peacock and represents vitality and youth.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.ENERGY)
        ),
        MantraEntry(
            id = "mat_4",
            deity = "Vaishnavi",
            title = "Vaishnavi Mantra",
            sanskrit = "ॐ तार्क्ष्यध्वजायै विद्महे चक्रहस्तायै धीमहि। तन्नो वैष्णवी प्रचोदयात्॥",
            transliteration = "Om Tarkshyadhvajayai Vidmahe Chakrahastayai Dhimahi, Tanno Vaishnavi Prachodayat",
            meaning = "Shakti of Vishnu. She rides Garuda and holds the Sudarshana Chakra, protecting the cosmic order.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.WEALTH)
        ),
        MantraEntry(
            id = "mat_5",
            deity = "Varahi",
            title = "Varahi Mantra",
            sanskrit = "ॐ महिषध्वजायै विद्महे दण्डहस्तायै धीमहि। तन्नो वाराही प्रचोदयात्॥",
            transliteration = "Om Mahishadhvajayai Vidmahe Dandahastayai Dhimahi, Tanno Varahi Prachodayat",
            meaning = "Shakti of Varaha. The boar-faced goddess who digs up the truth and destroys ignorance.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.VICTORY)
        ),
        MantraEntry(
            id = "mat_6",
            deity = "Indrani (Aindri)",
            title = "Indrani Mantra",
            sanskrit = "ॐ गजध्वजायै विद्महे वज्रहस्तायै धीमहि। तन्नो इन्द्राणी प्रचोदयात्॥",
            transliteration = "Om Gajadhvajayai Vidmahe Vajrahastayai Dhimahi, Tanno Indrani Prachodayat",
            meaning = "Shakti of Indra. She rides the elephant Airavata and wields the thunderbolt, granting strength.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.POWER)
        ),
        MantraEntry(
            id = "mat_7",
            deity = "Chamunda",
            title = "Chamunda Mantra",
            sanskrit = "ॐ पिशाचध्वजायै विद्महे शूलहस्तायै धीमहि। तन्नो चामुण्डा प्रचोदयात्॥",
            transliteration = "Om Pishachadhvajayai Vidmahe Shulahastayai Dhimahi, Tanno Chamunda Prachodayat",
            meaning = "The Slayer of Chanda and Munda. She represents the destruction of evil tendencies and ultimate protection.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.REMOVE_FEAR)
        )
    )

    // -----------------------------------------------------------
// SECTION 6: DIVINE PROSPERITY (LAKSHMI) & WISDOM (SARASWATI)
// -----------------------------------------------------------
    private val lakshmiForms = listOf(
        MantraEntry(
            id = "lak_adi",
            deity = "1. Adi Lakshmi",
            title = "Adi Lakshmi Mantra",
            sanskrit = "ॐ श्रीं आदि लक्ष्म्यै नमः",
            transliteration = "Om Shreem Adi Lakshmyai Namah",
            meaning = "Salutations to the Primeval Mother. She is the eternal source of all existence and the womb of the universe.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.MOKSHA, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "lak_dhana",
            deity = "2. Dhana Lakshmi",
            title = "Dhana Lakshmi Mantra",
            sanskrit = "ॐ श्रीं ह्रीं क्लीं धन लक्ष्म्यै नमः",
            transliteration = "Om Shreem Hreem Kleem Dhana Lakshmyai Namah",
            meaning = "Salutations to the Goddess of Wealth. She grants tangible wealth (gold, money) and intangible wealth (character, will).",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "lak_dhanya",
            deity = "3. Dhanya Lakshmi",
            title = "Dhanya Lakshmi Mantra",
            sanskrit = "ॐ श्रीं ह्रीं धान्य लक्ष्म्यै नमः",
            transliteration = "Om Shreem Hreem Dhanya Lakshmyai Namah",
            meaning = "Salutations to the Goddess of Nourishment. She ensures the granary is never empty and grants agricultural abundance.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.NATURE)
        ),
        MantraEntry(
            id = "lak_gaja",
            deity = "4. Gaja Lakshmi",
            title = "Gaja Lakshmi Mantra",
            sanskrit = "ॐ श्रीं ह्रीं क्लीं गज लक्ष्म्यै नमः",
            transliteration = "Om Shreem Hreem Kleem Gaja Lakshmyai Namah",
            meaning = "Salutations to the Goddess of Royal Power. Flanked by elephants, She bestows sovereignty, social status, and influence.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.POWER)
        ),
        MantraEntry(
            id = "lak_santana",
            deity = "5. Santana Lakshmi",
            title = "Santana Lakshmi Mantra",
            sanskrit = "ॐ ह्रीं श्रीं सन्तान लक्ष्म्यै नमः",
            transliteration = "Om Hreem Shreem Santana Lakshmyai Namah",
            meaning = "Salutations to the Bestower of Offspring. She grants the continuation of lineage and the well-being of children.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.PROTECTION)
        ),
        MantraEntry(
            id = "lak_veera",
            deity = "6. Veera Lakshmi",
            title = "Veera (Dhairya) Lakshmi Mantra",
            sanskrit = "ॐ श्रीं ह्रीं वीर लक्ष्म्यै नमः",
            transliteration = "Om Shreem Hreem Veera Lakshmyai Namah",
            meaning = "Salutations to the Goddess of Valor. She grants the courage to overcome obstacles and the patience to endure hardship.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.VICTORY)
        ),
        MantraEntry(
            id = "lak_vijaya",
            deity = "7. Vijaya Lakshmi",
            title = "Vijaya Lakshmi Mantra",
            sanskrit = "ॐ क्लीं विजय लक्ष्म्यै नमः",
            transliteration = "Om Kleem Vijaya Lakshmyai Namah",
            meaning = "Salutations to the Goddess of Victory. She grants triumph in debates, legal battles, and spiritual struggles.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.VICTORY)
        ),
        MantraEntry(
            id = "lak_vidya",
            deity = "8. Vidya Lakshmi",
            title = "Vidya Lakshmi Mantra",
            sanskrit = "ॐ ऐं विद्या लक्ष्म्यै नमः",
            transliteration = "Om Aim Vidya Lakshmyai Namah",
            meaning = "Salutations to the Goddess of Knowledge. Unlike Saraswati (pure knowledge), she grants the knowledge that leads to prosperity.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.WEALTH)
        ),
        MantraEntry(
            id = "lak_aish",
            deity = "Aishwarya Lakshmi",
            title = "Aishwarya Lakshmi Mantra",
            sanskrit = "ॐ श्रीं ह्रीं ऐश्वर्य लक्ष्म्यै नमः",
            transliteration = "Om Shreem Hreem Aishwarya Lakshmyai Namah",
            meaning = "Salutations to the Goddess of Opulence. She represents the totality of divine glory and omnipresence.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.POWER)
        )
    )

    private val saraswatiForms = listOf(
        MantraEntry(
            id = "sar_student",
            deity = "Saraswati",
            title = "Saraswati Prarthana",
            sanskrit = "सरस्वति नमस्तुभ्यं वरदे कामरूपिणि। विद्यारम्भं करिष्यामि सिद्धिर्भवतु मे सदा॥",
            transliteration = "Saraswati Namastubhyam Varade Kamarupini, Vidyarambham Karishyami Siddhir Bhavatu Me Sada",
            meaning = "O Saraswati, salutations to You, the giver of boons and fulfiller of wishes. I am beginning my studies; may there always be success for me.",
            source = MantraSource.SLOKA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "sar_maha",
            deity = "Maha Saraswati",
            title = "Maha Saraswati Mantra",
            sanskrit = "ॐ ऐं महासरस्वत्यै नमः",
            transliteration = "Om Aim Mahasarasvatyai Namah",
            meaning = "Salutations to the Great Goddess of Wisdom. 'Aim' is the seed syllable of wisdom, creativity, and the arts.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.CREATIVITY)
        ),
        MantraEntry(
            id = "sar_sharada",
            deity = "Sharada",
            title = "Sharada Bhujangam",
            sanskrit = "नमस्ते शारदे देवी कश्मीरपुरवासिनि। त्वामहं प्रार्थये नित्यं विद्यादानं च देहि मे॥",
            transliteration = "Namaste Sharade Devi Kashmirapura Vasini, Tvam Aham Prarthaye Nityam Vidya Danam Cha Dehi Me",
            meaning = "Salutations to Mother Sharada, who resides in the abode of Kashmir. I pray to you daily, please grant me the gift of knowledge.",
            source = MantraSource.TRADITION,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "sar_gayatri",
            deity = "Gayatri Devi",
            title = "Gayatri Mantra",
            sanskrit = "ॐ भूर्भुवः स्वः तत्सवितुर्वरेण्यं भर्गो देवस्य धीमहि धियो यो नः प्रचोदयात्॥",
            transliteration = "Om Bhur Bhuvah Svah Tat Savitur Varenyam Bhargo Devasya Dhimahi Dhiyo Yo Nah Prachodayat",
            meaning = "The Mother of the Vedas. We meditate on that most adorable, desirable and enchanting luster of the Supreme Lord, who is our source of inspiration.",
            source = MantraSource.VEDA,
            purposes = listOf(
                MantraPurpose.KNOWLEDGE,
                MantraPurpose.MOKSHA,
                MantraPurpose.PURIFICATION
            )
        ),
        MantraEntry(
            id = "sar_hayagriva",
            deity = "Hayagriva",
            title = "Hayagriva Mantra",
            sanskrit = "ॐ ज्ञानानन्दमयं देवं निर्मलस्फटिकाकृतिम्। आधारं सर्वविद्यानां हयग्रीवम् उपास्महे॥",
            transliteration = "Om Jnanananda Mayam Devam Nirmala Sphatika Kritim, Adharam Sarva Vidyanam Hayagrivam Upasmahe",
            meaning = "I worship Lord Hayagriva (Vishnu's Horse-Avatar), who is the embodiment of knowledge and bliss, pure as crystal, and the foundation of all learning.",
            source = MantraSource.SLOKA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.SUCCESS)
        )
    )

    // -----------------------------------------------------------
// SECTION 7: GANESHA, KARTIKEYA & HANUMAN (PROTECTION & SUCCESS)
// -----------------------------------------------------------
    private val ganesha = listOf(
        MantraEntry(
            id = "gan_vak",
            deity = "Ganesha",
            title = "Vakratunda Mahakaya",
            sanskrit = "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ। निर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥",
            transliteration = "Vakratunda Mahakaya Suryakoti Samaprabha, Nirvighnam Kuru Me Deva Sarvakaryeshu Sarvada",
            meaning = "O Lord with the curved trunk and immense body, radiating the brilliance of a million suns, please remove all obstacles from my endeavors always.",
            source = MantraSource.SLOKA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.REMOVE_OBSTACLES)
        ),
        MantraEntry(
            id = "gan_gayatri",
            deity = "Ganesha",
            title = "Ganesha Gayatri",
            sanskrit = "ॐ एकदन्ताय विद्महे वक्रतुण्डाय धीमहि। तन्नो दन्तिः प्रचोदयात्॥",
            transliteration = "Om Ekadantaya Vidmahe Vakratundaya Dhimahi, Tanno Dantih Prachodayat",
            meaning = "We meditate upon the One-Tusked Lord. We contemplate the Lord with the curved trunk. May that Elephant-Faced Lord inspire our intellect.",
            source = MantraSource.VEDA, // Ganapati Upanishad
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "gan_gaja",
            deity = "Gajanan",
            title = "Gajananam Shloka",
            sanskrit = "गजाननं भूतगणादिसेवितं कपित्थजम्बूफलचारुभक्षणम्। उमासुतं शोकविनाशकारकं नमामि विघ्नेश्वरपादपङ्कजम्॥",
            transliteration = "Gajananam Bhutaganadisevitam Kapittha Jambu Phalacharu Bhakshanam, Umasutam Shokavinashakarakam Namami Vighneshwara Padapankajam",
            meaning = "I bow to the lotus feet of the Remover of Obstacles (Vighneshwara), the son of Uma, who has an elephant face, is served by the Ganas, and eats the wood-apple and jamun fruits.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.DEVOTION, MantraPurpose.PEACE)
        )
    )

    private val kartikeya = listOf(
        MantraEntry(
            id = "kar_sub",
            deity = "Subrahmanya",
            title = "Saravanabhava Mantra",
            sanskrit = "ॐ शरवणभवाय नमः",
            transliteration = "Om Saravanabhavaya Namah",
            meaning = "Salutations to the Lord born in the forest of reeds. The six syllables (Sa-Ra-Va-Na-Bha-Va) represent the six faces of the Lord and his control over the five elements plus the mind.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.HEALTH)
        ),
        MantraEntry(
            id = "kar_gayatri",
            deity = "Kartikeya",
            title = "Kartikeya Gayatri",
            sanskrit = "ॐ तत्पुरुषाय विद्महे महासेनाय धीमहि। तन्नो स्कन्दः प्रचोदयात्॥",
            transliteration = "Om Tatpurushaya Vidmahe Mahasenaya Dhimahi, Tanno Skandah Prachodayat",
            meaning = "We meditate on the Supreme Person, the Commander of the Divine Armies. May Lord Skanda inspire our intellect.",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.VICTORY)
        ),
        MantraEntry(
            id = "kar_murugan",
            deity = "Murugan",
            title = "Vetrivel Mantra",
            sanskrit = "ॐ वेल् मुरुकनुक्कु अरोहरा",
            transliteration = "Om Vel Muruganukku Arohara",
            meaning = "'Arohara' means 'To God'. A chant invoking the spear-wielding Lord Murugan to destroy internal and external enemies (Ego, Karma, Maya).",
            source = MantraSource.TRADITION,
            purposes = listOf(MantraPurpose.VICTORY, MantraPurpose.PROTECTION)
        )
    )

    private val hanuman = listOf(
        MantraEntry(
            id = "han_mool",
            deity = "Hanuman",
            title = "Hanuman Mool Mantra",
            sanskrit = "ॐ हं हनुमते नमः",
            transliteration = "Om Ham Hanumate Namah",
            meaning = "Salutations to Hanuman. 'Ham' is the Beej mantra representing the prana (life force) and protection from negativity.",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.HEALTH)
        ),
        MantraEntry(
            id = "han_manojavam",
            deity = "Hanuman",
            title = "Manojavam Shloka",
            sanskrit = "मनोजवं मारुततुल्यवेगं जितेन्द्रियं बुद्धिमतां वरिष्ठम्। वातात्मजं वानरयूथमुख्यं श्रीरामदूतं शरणं प्रपद्ये॥",
            transliteration = "Manojavam Marutatulyavegam Jitendriyam Buddhimatam Varishtham, Vatatmajam Vanarayuthamukhyam Shriramadutam Sharanam Prapadye",
            meaning = "I take refuge in the messenger of Rama, who is swift as the mind and wind, master of the senses, supreme among the wise, and chief of the Vanaras.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.STRENGTH)
        ),
        MantraEntry(
            id = "han_panch",
            deity = "Panchamukhi Hanuman",
            title = "Panchamukhi Raksha Mantra",
            sanskrit = "ॐ नमो भगवते पञ्चवदनाय पूर्व कपिमुखाय सकल शत्रु संहारकाय स्वाहा।",
            transliteration = "Om Namo Bhagavate Panchavadanaya Purva Kapimukhaya Sakala Shatru Samharakaya Svaha",
            meaning = "Salutations to the Five-Faced Lord. I invoke the East-facing Monkey face to destroy all enemies and negativity. (Used for absolute protection).",
            source = MantraSource.TANTRA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.REMOVE_FEAR)
        )
    )

    // -----------------------------------------------------------
// SECTION 8: COSMIC FORCES, RIVERS & GUARDIANS
// -----------------------------------------------------------
    private val cosmic = listOf(
        MantraEntry(
            id = "river_sapta",
            deity = "Holy Rivers (Ganga/Yamuna)",
            title = "Sapta Nadi Snana Mantra",
            sanskrit = "गंगे च यमुने चैव गोदावरि सरस्वति। नर्मदे सिन्धु कावेरि जलेऽस्मिन् सन्निधिं कुरु॥",
            transliteration = "Gange Cha Yamune Chaiva Godavari Saraswati, Narmade Sindhu Kaveri Jalesmin Sannidhim Kuru",
            meaning = "O Holy Rivers Ganga, Yamuna, Godavari, Saraswati, Narmada, Sindhu, and Kaveri, please be present in this water and purify me.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PURIFICATION, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "god_yama",
            deity = "Yama",
            title = "Yama Gayatri",
            sanskrit = "ॐ सूर्यपुत्राय विद्महे महाकालाय धीमहि। तन्नो यमः प्रचोदयात्॥",
            transliteration = "Om Surya-Putraya Vidmahe Mahakalaya Dhimahi, Tanno Yamah Prachodayat",
            meaning = "We meditate on the Son of the Sun, the Great Lord of Time (Death). May Lord Yama guide our intellect toward Dharma.",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.DHARMA)
        ),
        MantraEntry(
            id = "god_kama",
            deity = "Kamadeva",
            title = "Kama Gayatri",
            sanskrit = "ॐ कामदेवाय विद्महे पुष्पबाणाय धीमहि। तन्नो अनंगः प्रचोदयात्॥",
            transliteration = "Om Kamadevaya Vidmahe Pushpabanaya Dhimahi, Tanno Anangah Prachodayat",
            meaning = "We meditate on the God of Love, who holds arrows of flowers. May the Bodiless One (Ananga) inspire our desires toward the divine.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.LOVE)
        ),
        MantraEntry(
            id = "god_vishva",
            deity = "Vishvakarma",
            title = "Vishvakarma Gayatri",
            sanskrit = "ॐ शिल्पहस्ताय विद्महे विश्वकर्मणे धीमहि। तन्नो विश्वकर्मा प्रचोदयात्॥",
            transliteration = "Om Shilpahastaya Vidmahe Vishvakarmane Dhimahi, Tanno Vishvakarma Prachodayat",
            meaning = "We meditate on the Divine Architect who holds the tools of creation. May Vishvakarma inspire our creativity and skill.",
            source = MantraSource.VEDA,
            purposes = listOf(MantraPurpose.SUCCESS, MantraPurpose.CREATIVITY)
        ),
        MantraEntry(
            id = "god_kubera",
            deity = "Kubera",
            title = "Kubera Mantra",
            sanskrit = "ॐ यक्षाय कुबेराय वैश्रवणाय धनधान्याधिपतये धनधान्यसमृद्धिं मे देहि दापय स्वाहा॥",
            transliteration = "Om Yakshaya Kuberaya Vaishravanaya Dhanadhanyadhipataye...",
            meaning = "Salutations to Kubera, the Lord of Yakshas and wealth. Please bless me with abundance of wealth and prosperity.",
            source = MantraSource.AGAMA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "god_dhan",
            deity = "Dhanvantari",
            title = "Dhanvantari Mantra",
            sanskrit = "ॐ नमो भगवते महासुदर्शनाय वासुदेवाय धन्वन्तरये अमृतकलशहस्ताय... आरोग्याय स्वाहा॥",
            transliteration = "Om Namo Bhagavate... Dhanvantaraye Amritakalashahastaya... Arogyaya Svaha",
            meaning = "I bow to Lord Dhanvantari, the holder of the pot of nectar (Amrita), the remover of all diseases. Grant me health.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.HEALING)
        ),
        MantraEntry(
            id = "god_chitra",
            deity = "Chitragupta",
            title = "Chitragupta Prarthana",
            sanskrit = "मसीभाजनसंयुक्तं ध्यायेत्तं च महाबलम्। लेखिनीपट्टिकाहस्तं चित्रगुप्तं नमाम्यहम्॥",
            transliteration = "Masibhajanasamyuktam Dhyayettam Cha Mahabalam, Lekhinipattikahastam Chitraguptam Namamyaham",
            meaning = "I meditate on the powerful Chitragupta, who holds the inkpot and scripture, recording the deeds of all beings.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.JUSTICE)
        )
    )

    // -----------------------------------------------------------
// SECTION 11: SHANTI MANTRAS (UNIVERSAL PEACE)
// -----------------------------------------------------------
    private val shanti = listOf(
        MantraEntry(
            id = "shanti_sarve",
            deity = "Universal",
            title = "Sarve Bhavantu Sukhinah",
            sanskrit = "सर्वे भवन्तु सुखिनः सर्वे सन्तु निरामयाः। सर्वे भद्राणि पश्यन्तु मा कश्चित् दुःखभागभवेत्॥",
            transliteration = "Sarve Bhavantu Sukhinah Sarve Santu Niramayah, Sarve Bhadrani Pashyantu Ma Kaschit Duhkha Bhagbhavet",
            meaning = "May all beings be happy. May all be free from illness. May all see what is auspicious. May no one suffer.",
            source = MantraSource.UPANISHAD,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.HEALTH)
        ),
        MantraEntry(
            id = "shanti_asato",
            deity = "Universal",
            title = "Pavamana Mantra",
            sanskrit = "असतो मा सद्गमय। तमसो मा ज्योतिर्गमय। मृत्योर्मा अमृतं गमय॥ ॐ शान्तिः शान्तिः शान्तिः॥",
            transliteration = "Asato Ma Sadgamaya, Tamaso Ma Jyotirgamaya, Mrityorma Amritam Gamaya",
            meaning = "Lead me from the unreal to the Real. Lead me from darkness to Light. Lead me from death to Immortality. Om Peace, Peace, Peace.",
            source = MantraSource.UPANISHAD, // Brihadaranyaka
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "shanti_purna",
            deity = "Universal (Brahman)",
            title = "Purnamadah Purnamidam",
            sanskrit = "ॐ पूर्णमदः पूर्णमिदं पूर्णात्पूर्णमुदच्यते। पूर्णस्य पूर्णमादाय पूर्णमेवावशिष्यते॥",
            transliteration = "Om Purnamadah Purnamidam Purnat Purnamudachyate, Purnasya Purnamadaya Purnamevavashishyate",
            meaning = "That (Brahman) is infinite, This (Universe) is infinite. From the infinite, the infinite emerges. When the infinite is taken from the infinite, the infinite remains.",
            source = MantraSource.UPANISHAD, // Isha/Brihadaranyaka
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.PEACE)
        ),
        MantraEntry(
            id = "shanti_sahana",
            deity = "Guru-Shishya",
            title = "Sahana Vavatu",
            sanskrit = "ॐ सह नाववतु। सह नौ भुनक्तु। सह वीर्यं करवावहै। तेजस्वि नावधीतमस्तु मा विद्विषावहै॥",
            transliteration = "Om Sahana Vavatu, Sahanau Bhunaktu, Saha Viryam Karavavahai...",
            meaning = "May He protect us both (Teacher & Student). May He nourish us. May we work with energy. May our study be enlightening. May there be no enmity.",
            source = MantraSource.UPANISHAD, // Taittiriya
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.KNOWLEDGE)
        )
    )

    // -----------------------------------------------------------
// SECTION 12: THE NAVAGRAHA (9 PLANETARY DEITIES)
// -----------------------------------------------------------
    private val navagraha = listOf(
        MantraEntry(
            id = "graha_surya",
            deity = "1. Surya (Sun)",
            title = "Surya Mantra",
            sanskrit = "जपाकुसुमसंकाशं काश्यपेयं महाद्युतिम्। तमोऽरिं सर्वपापघ्नं प्रणतोऽस्मि दिवाकरम्॥",
            transliteration = "Japakusuma Samkasham Kashyapeyam Mahadyutim, Tamorim Sarvapapathnam Pranato'smi Divakaram",
            meaning = "I bow to the Sun God, who shines like the red Hibiscus flower, son of Kashyapa, the enemy of darkness and destroyer of all sins.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "graha_chandra",
            deity = "2. Chandra (Moon)",
            title = "Chandra Mantra",
            sanskrit = "दधिशंखतुषाराभं क्षीरोदार्णव सम्भवम्। नमामि शशिनं सोमं शम्भोर्मुकुट भूषणम्॥",
            transliteration = "Dadhishankha Tusharabham Kshirodarnava Sambhavam, Namami Shashinam Somam Shambhor Mukuta Bhushanam",
            meaning = "I bow to the Moon, white as curds, conch, and snow, born from the Ocean of Milk, who adorns the crown of Lord Shiva.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.HEALTH)
        ),
        MantraEntry(
            id = "graha_mangala",
            deity = "3. Mangala (Mars)",
            title = "Mangala Mantra",
            sanskrit = "धरणीगर्भसंभूतं विद्युत्कान्तिसमप्रभम्। कुमारं शक्तिहस्तं तं मंगलं प्रणमाम्यहम्॥",
            transliteration = "Dharanigarbha Sambhutam Vidyut Kanti Samaprabha, Kumaram Shaktihastam Tam Mangalam Pranamamyaham",
            meaning = "I bow to Mars, born of Earth, shining with the brilliance of lightning, the Kumara who holds the spear (Shakti).",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.STRENGTH, MantraPurpose.PROTECTION)
        ),
        MantraEntry(
            id = "graha_budha",
            deity = "4. Budha (Mercury)",
            title = "Budha Mantra",
            sanskrit = "प्रियंगुकलिकाश्यामं रूपेणाप्रतिमं बुधम्। सौम्यं सौम्यगुणोपेतं तं बुधं प्रणमाम्यहम्॥",
            transliteration = "Priyangu Kalika Shyamam Rupena Pratimam Budham, Saumyam Saumya Gunopetam Tam Budham Pranamamyaham",
            meaning = "I bow to Mercury, dark like the bud of the Priyangu flower, of unequaled beauty, gentle and endowed with gentle qualities.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.SUCCESS)
        ),
        MantraEntry(
            id = "graha_guru",
            deity = "5. Brihaspati (Jupiter)",
            title = "Brihaspati Mantra",
            sanskrit = "देवानां च ऋषीणां च गुरुं कांचनसन्निभम्। बुद्धिभूतं त्रिलोकेशं तं नमामि बृहस्पतिम्॥",
            transliteration = "Devanam Cha Rishinam Cha Gurum Kanchana Sannibham, Buddhibhutam Trilokesham Tam Namami Brihaspatim",
            meaning = "I bow to Jupiter, the Guru of Gods and Rishis, shining like gold, the embodiment of intellect and Lord of the three worlds.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.WEALTH)
        ),
        MantraEntry(
            id = "graha_shukra",
            deity = "6. Shukra (Venus)",
            title = "Shukra Mantra",
            sanskrit = "हिमकुन्दमृणालाभं दैत्यानां परमं गुरुम्। सर्वशास्त्रप्रवक्तारं भार्गवं प्रणमाम्यहम्॥",
            transliteration = "Hima Kunda Mrinalabham Daityanam Paramam Gurum, Sarvashastra Pravaktaram Bhargavam Pranamamyaham",
            meaning = "I bow to Venus, white as snow, jasmine, and the lotus stem, the supreme Guru of the demons, and the expounder of all scriptures.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.LOVE)
        ),
        MantraEntry(
            id = "graha_shani",
            deity = "7. Shani (Saturn)",
            title = "Shani Mantra",
            sanskrit = "नीलांजनसमाभासं रविपुत्रं यमाग्रजम्। छायामार्तण्डसम्भूतं तं नमामि शनैश्चरम्॥",
            transliteration = "Nilanjana Samabhasam Raviputram Yamagrajam, Chhaya Martanda Sambhutam Tam Namami Shanaishcharam",
            meaning = "I bow to Saturn, dark like the black collyrium, son of the Sun and brother of Yama, born of Chhaya and Martanda.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.JUSTICE)
        ),
        MantraEntry(
            id = "graha_rahu",
            deity = "8. Rahu (North Node)",
            title = "Rahu Mantra",
            sanskrit = "अर्धकायं महावीर्यं चन्द्रादित्यविमर्दनम्। सिंहिकागर्भसम्भूतं तं राहुं प्रणमाम्यहम्॥",
            transliteration = "Ardha Kayam Mahaviryam Chandraditya Vimardanam, Simhika Garbha Sambhutam Tam Rahum Pranamamyaham",
            meaning = "I bow to Rahu, of half-body and great valor, who eclipses the Sun and Moon, born of the womb of Simhika.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.REMOVE_OBSTACLES)
        ),
        MantraEntry(
            id = "graha_ketu",
            deity = "9. Ketu (South Node)",
            title = "Ketu Mantra",
            sanskrit = "पलाशपुष्पसंकाशं तारकाग्रहमस्तकम्। रौद्रं रौद्रात्मकं घोरं तं केतुं प्रणमाम्यहम्॥",
            transliteration = "Palasha Pushpa Samkasham Taraka Graha Mastakam, Raudram Raudratmakam Ghoram Tam Ketum Pranamamyaham",
            meaning = "I bow to Ketu, resembling the Palasha flower, the head of stars and planets, fierce and terrifying.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.KNOWLEDGE)
        )
    )

    // -----------------------------------------------------------
// SECTION 13: GURU & KNOWLEDGE (THE TEACHER)
// -----------------------------------------------------------
    private val guruParampara = listOf(
        MantraEntry(
            id = "guru_brahma",
            deity = "Guru (Teacher)",
            title = "Guru Stotram",
            sanskrit = "गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः। गुरुः साक्षात् परब्रह्म तस्मै श्रीगुरवे नमः॥",
            transliteration = "Gurur Brahma Gurur Vishnuh Gurur Devo Maheshvarah, Guruh Sakshat Parabrahma Tasmai Shri Gurave Namah",
            meaning = "The Guru is Brahma, the Guru is Vishnu, the Guru is Shiva. The Guru is verily the Supreme Brahman. Salutations to that Guru.",
            source = MantraSource.TRADITION, // Skanda Purana
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.DEVOTION)
        ),
        MantraEntry(
            id = "guru_akhanda",
            deity = "Guru",
            title = "Akhanda Mandalakaram",
            sanskrit = "अखण्डमण्डलाकारं व्याप्तं येन चराचरम्। तत्पदं दर्शितं येन तस्मै श्रीगुरवे नमः॥",
            transliteration = "Akhanda Mandalakaram Vyaptam Yena Characharam, Tatpadam Darshitam Yena Tasmai Shri Gurave Namah",
            meaning = "Salutations to that Guru who showed me the abode of the One who pervades the entire universe of movable and immovable things.",
            source = MantraSource.TRADITION,
            purposes = listOf(MantraPurpose.KNOWLEDGE, MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "guru_dhyana",
            deity = "Guru",
            title = "Dhyana Moolam",
            sanskrit = "ध्यानमूलं गुरोर्मूर्तिः पूजामूलं गुरोः पदम्। मन्त्रमूलं गुरोर्वाक्यं मोक्षमूलं गुरोः कृपा॥",
            transliteration = "Dhyana Moolam Guror Murtih, Puja Moolam Guroh Padam, Mantra Moolam Guror Vakyam, Moksha Moolam Guroh Kripa",
            meaning = "The root of meditation is the Guru's form; the root of worship is the Guru's feet; the root of mantra is the Guru's word; the root of liberation is the Guru's grace.",
            source = MantraSource.TANTRA, // Kularnava Tantra
            purposes = listOf(MantraPurpose.DEVOTION, MantraPurpose.MOKSHA)
        )
    )

    // -----------------------------------------------------------
// SECTION 14: NITYA KARMA (DAILY ROUTINE PRAYERS)
// -----------------------------------------------------------
    private val dailyLife = listOf(
        MantraEntry(
            id = "daily_waking",
            deity = "Hands (Divine Presence)",
            title = "Karagre Vasate Lakshmi",
            sanskrit = "कराग्रे वसते लक्ष्मीः करमध्ये सरस्वती। करमूले तु गोविन्दः प्रभाते करदर्शनम्॥",
            transliteration = "Karagre Vasate Lakshmi Karamadhye Saraswati, Karamule Tu Govindah Prabhate Karadarshanam",
            meaning = "(Upon waking) On the tip of my hands resides Lakshmi (Wealth), in the center Saraswati (Knowledge), and at the base Govinda (God). I look at my hands.",
            source = MantraSource.TRADITION,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.KNOWLEDGE)
        ),
        MantraEntry(
            id = "daily_earth",
            deity = "Bhudevi (Mother Earth)",
            title = "Samudra Vasane Devi",
            sanskrit = "समुद्रवसने देवि पर्वतस्तनमण्डले। विष्णुपत्नि नमस्तुभ्यं पादस्पर्शं क्षमस्व मे॥",
            transliteration = "Samudra Vasane Devi Parvatastana Mandale, Vishnupatni Namastubhyam Padasparsham Kshamasva Me",
            meaning = "(Before stepping on ground) O Mother Earth, draped in oceans with mountains as your bosom, wife of Vishnu, forgive me for touching you with my feet.",
            source = MantraSource.TRADITION,
            purposes = listOf(MantraPurpose.NATURE, MantraPurpose.DEVOTION)
        ),
        MantraEntry(
            id = "daily_eating",
            deity = "Brahman (Food)",
            title = "Bhojana Mantra",
            sanskrit = "ब्रह्मार्पणं ब्रह्म हविर्ब्रह्माग्नौ ब्रह्मणा हुतम्। ब्रह्मैव तेन गन्तव्यं ब्रह्मकर्मसमाधिना॥",
            transliteration = "Brahmarpanam Brahma Havir Brahmagnau Brahmana Hutam, Brahmaiva Tena Gantavyam Brahma Karma Samadhina",
            meaning = "(Before eating) The act of offering is God, the oblation is God, offered by God into the fire of God. God is attained by him who sees God in all actions. (Gita 4.24)",
            source = MantraSource.VEDA, // Bhagavad Gita
            purposes = listOf(MantraPurpose.HEALTH, MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "daily_light",
            deity = "Agni/Lamp",
            title = "Deepam Mantra",
            sanskrit = "शुभं करोति कल्याणं आरोग्यं धनसम्पदा। शत्रुबुद्धिविनाशाय दीपज्योतिर्नमोऽस्तुते॥",
            transliteration = "Shubham Karoti Kalyanam Arogyam Dhanasampada, Shatrubuddhi Vinashaya Deepajyotir Namostute",
            meaning = "(Lighting lamp) Salutations to the light of the lamp, which brings auspiciousness, health, and wealth, and destroys the intellect of the enemy (bad thoughts).",
            source = MantraSource.TRADITION,
            purposes = listOf(MantraPurpose.PROTECTION, MantraPurpose.WEALTH)
        ),
        MantraEntry(
            id = "daily_sleep",
            deity = "Vishnu/Forgiveness",
            title = "Kshamapana Mantra",
            sanskrit = "करचरण कृतं वाक्कायजं कर्मजं वा । श्रवणनयनजं वा मानसं वापराधम् । विहितमविहितं वा सर्वमेतत्क्षमस्व । जय जय करुणाब्धे श्रीमहादेव शम्भो ॥",
            transliteration = "Kara-Charana Kritam Vak-Kayajam Karmajam Va... Sarvametat Kshamasva Jaya Jaya Karunabdhe Shri Mahadeva Shambho",
            meaning = "(Before sleep) Forgive all sins committed by my hands, feet, speech, body, actions, ears, eyes, or mind. Victory to You, O Ocean of Compassion, Lord Mahadeva.",
            source = MantraSource.SLOKA,
            purposes = listOf(MantraPurpose.PEACE, MantraPurpose.PURIFICATION)
        )
    )

    // -----------------------------------------------------------
// SECTION 15: SACRED NATURE
// -----------------------------------------------------------
    private val sacredNature = listOf(
        MantraEntry(
            id = "nature_tulsi",
            deity = "Tulsi Devi",
            title = "Tulsi Pranam",
            sanskrit = "यन्मूले सर्वतीर्थानि यन्मध्ये सर्वदेवताः। यदग्रे सर्ववेदाश्च तुलसीं त्वां नमाम्यहम्॥",
            transliteration = "Yanmule Sarvatirthani Yanmadhye Sarvadevatah, Yadagre Sarvavedashcha Tulasim Tvam Namamyaham",
            meaning = "I bow to Tulsi. At her roots are all holy waters, in her stem are all gods, and at her tip are all the Vedas.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.DEVOTION, MantraPurpose.PURIFICATION)
        ),
        MantraEntry(
            id = "nature_peepal",
            deity = "Ashvattha (Peepal Tree)",
            title = "Ashvattha Mantra",
            sanskrit = "मूलतो ब्रह्मरूपाय मध्यतो विष्णुरूपिणे। अग्रतः शिवरूपाय अश्वत्थाय नमो नमः॥",
            transliteration = "Moolato Brahmarupaya Madhyato Vishnurupine, Agratah Shivarupaya Ashvatthaya Namo Namah",
            meaning = "Salutations to the Peepal tree, whose root is Brahma, middle is Vishnu, and tip is Shiva.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.NATURE, MantraPurpose.MOKSHA)
        ),
        MantraEntry(
            id = "nature_cow",
            deity = "Gau Mata (Cow)",
            title = "Gau Mata Mantra",
            sanskrit = "सर्वकामदुघे देवि सर्वतीर्थीभिषेचिनि। पावने सुरभिश्रेष्ठे देवि तुभ्यं नमोस्तुते॥",
            transliteration = "Sarvakamadughe Devi Sarvatirthibhishechini, Pavane Surabhishreshthe Devi Tubhyam Namostute",
            meaning = "Salutations to the Divine Cow (Surabhi), who fulfills all desires, is bathed in all holy waters, and is the most purifying and excellent of beings.",
            source = MantraSource.PURANA,
            purposes = listOf(MantraPurpose.WEALTH, MantraPurpose.NATURE)
        )
    )

    // -----------------------------------------------------------
// PUBLIC ACCESSOR (UPDATED MASTER LIST)
// -----------------------------------------------------------
    val sections = listOf(
        MantraSection("1. Primordial & Mahavakyas", primordial),
        MantraSection("2. Vedic Deities (Cosmic Forces)", vedicGods),
        MantraSection("3. The 12 Adityas (Solar Gods)", adityas),
        MantraSection("4. Tridev, Avatars & Dattatreya", tridev + dashavatar),
        MantraSection("5. Mahavidyas (Tantric Wisdom)", mahavidyas),
        MantraSection("6. Navadurga & Matrikas", navadurga + matrikas),
        MantraSection("7. Divine Prosperity (Lakshmi)", lakshmiForms),
        MantraSection("8. Divine Wisdom (Saraswati)", saraswatiForms),
        MantraSection("9. Ganesha, Kartikeya & Hanuman", ganesha + kartikeya + hanuman),
        MantraSection("10. Cosmic Forces, Rivers & Guardians", cosmic),
        MantraSection("11. Shanti Mantras (Peace)", shanti),
        MantraSection("12. The Navagraha (9 Planets)", navagraha),
        MantraSection("13. Guru & Knowledge", guruParampara),
        MantraSection("14. Nitya Karma (Daily Routine)", dailyLife),
        MantraSection("15. Sacred Nature (Plants & Animals)", sacredNature)
    )
// =================================================================
// 4. UI SCREEN COMPOSABLE
// =================================================================

    @OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
    @Composable
    fun MantraScreen() {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                "Sacred Mantras",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = DeepBlue
                            )
                            Text(
                                "Vedic & Puranic Chants",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
            },
            containerColor = Color.White
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                // Iterate over the sections from the Repository
                MantraRepository.sections.forEach { section ->

                    // Sticky Header for Sections
                    stickyHeader {
                        SectionHeader(title = section.title)
                    }

                    // List Items
                    items(section.mantras) { mantra ->
                        MantraCard(mantra = mantra)
                    }
                }
            }
        }
    }

    @Composable
    fun SectionHeader(title: String) {
        Surface(
            color = Color.White,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .padding(vertical = 4.dp, horizontal = 16.dp)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(SaffronDark, SaffronLight)
                        ),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(vertical = 12.dp, horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.SelfImprovement,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }

    @OptIn(ExperimentalLayoutApi::class)
    @Composable
    fun MantraCard(mantra: MantraEntry) {
        var expanded by remember { mutableStateOf(false) }
        val clipboardManager = LocalClipboardManager.current

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .clickable { expanded = !expanded },
            colors = CardDefaults.cardColors(containerColor = CardBg),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .animateContentSize(
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessLow
                        )
                    )
            ) {
                // Header Row: Deity Name & Expand Icon
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = mantra.title, // FIXED: Matches MantraEntry.title
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = SaffronDark
                        )
                        Text(
                            text = mantra.deity, // FIXED: Matches MantraEntry.deity
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.Gray
                        )
                    }
                    IconButton(onClick = { expanded = !expanded }) {
                        Icon(
                            imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = "Expand",
                            tint = DeepBlue
                        )
                    }
                }

                // Purpose Chips (Tags)
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    mantra.purposes.forEach { purpose ->
                        SuggestionChip(
                            onClick = { },
                            label = { Text(purpose.label, fontSize = 10.sp, color = Color.White) },
                            colors = SuggestionChipDefaults.suggestionChipColors(containerColor = purpose.color),
                            border = null,
                            modifier = Modifier.height(26.dp)
                        )
                    }
                }

                Divider(modifier = Modifier.padding(vertical = 12.dp), color = SaffronLight)

                // Sanskrit Text (Always Visible)
                Text(
                    text = mantra.sanskrit, // FIXED: Matches MantraEntry.sanskrit
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                // English & Meaning (Collapsible)
                if (expanded) {
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Transliteration:",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = mantra.transliteration,
                        style = MaterialTheme.typography.bodyMedium,
                        color = DeepBlue,
                        fontStyle = FontStyle.Italic,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    Text(
                        text = "Meaning:",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = mantra.meaning,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.DarkGray
                    )

                    // Action Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(
                            onClick = {
                                clipboardManager.setText(AnnotatedString("${mantra.sanskrit}\n\n${mantra.transliteration}"))
                            }
                        ) {
                            Icon(
                                Icons.Default.ContentCopy,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text("Copy", color = DeepBlue)
                        }
                    }
                }
            }
        }
    }
}