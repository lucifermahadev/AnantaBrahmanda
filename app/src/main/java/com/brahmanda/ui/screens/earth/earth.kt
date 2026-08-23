package com.brahmanda.ui.screens.earth

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ============================================================================
// DATA MODELS
// ============================================================================

data class TimelineStep(
    val stepEn: String,
    val stepHi: String
)

data class CosmicEpoch(
    val timeEn: String,
    val timeHi: String,
    val titleEn: String,
    val titleHi: String,
    val descEn: String,
    val descHi: String,
    val sequenceSteps: List<TimelineStep>
)

// ============================================================================
// THEME COLORS (System Theme Aware)
// ============================================================================

data class CosmicThemeColors(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val accentCyan: Color,
    val accentBlue: Color,
    val accentPurple: Color,
    val lineTracker: Color
)

@Composable
fun getCosmicThemeColors(): CosmicThemeColors {
    val isDark = isSystemInDarkTheme()
    return CosmicThemeColors(
        background = if (isDark) Color(0xFF0B0D17) else Color(0xFFF0F4F8),
        surface = if (isDark) Color(0xFF151B2E) else Color(0xFFFFFFFF),
        surfaceVariant = if (isDark) Color(0xFF1E2640) else Color(0xFFE2E8F0),
        primaryText = if (isDark) Color(0xFFE2E8F0) else Color(0xFF1A202C),
        secondaryText = if (isDark) Color(0xFFA0AEC0) else Color(0xFF4A5568),
        accentCyan = if (isDark) Color(0xFF0BC5EA) else Color(0xFF00B5D8),
        accentBlue = if (isDark) Color(0xFF3182CE) else Color(0xFF2B6CB0),
        accentPurple = if (isDark) Color(0xFF9F7AEA) else Color(0xFF6B46C1),
        lineTracker = if (isDark) Color(0xFF2D3748) else Color(0xFFCBD5E0)
    )
}

// ============================================================================
// DATA REPOSITORY (Exhaustive Dual-Language Scientific History)
// ============================================================================

val universeHistory = listOf(
    CosmicEpoch(
        timeEn = "~13.8 BILLION YEARS AGO", timeHi = "~13.8 अरब वर्ष पूर्व",
        titleEn = "The Big Bang & Early Universe", titleHi = "बिग बैंग और प्रारंभिक ब्रह्मांड",
        descEn = "The observable universe was once in an extremely hot, dense state and has been expanding and cooling for about 13.8 billion years. Cosmic Inflation is the leading early-universe model explaining its rapid expansion. As it cooled, quark-gluon plasma formed fundamental particles. Matter survived over antimatter, allowing protons and neutrons to bond into the first atomic nuclei during Big Bang Nucleosynthesis. After ~380,000 years, the universe cooled enough for electrons to join nuclei (Recombination), forming the first atoms and releasing the Cosmic Microwave Background (CMB) radiation.",
        descHi = "दृश्यमान ब्रह्मांड कभी अत्यंत गर्म और सघन अवस्था में था और लगभग 13.8 अरब वर्षों से इसका विस्तार और शीतलन हो रहा है। 'लौकिक मुद्रास्फीति' (Cosmic Inflation) इसके तीव्र विस्तार को समझाने वाला प्रमुख प्रारंभिक ब्रह्मांड मॉडल है। जैसे-जैसे यह ठंडा हुआ, क्वार्क-ग्लूऑन प्लाज्मा से मौलिक कण बने। एंटीमैटर पर मैटर की जीत हुई, जिससे बिग बैंग न्यूक्लियोसिंथेसिस के दौरान पहले परमाणु नाभिक बने। ~3,80,000 वर्षों के बाद, ब्रह्मांड इतना ठंडा हो गया कि इलेक्ट्रॉन नाभिक से जुड़ गए, जिससे पहले परमाणु बने और कॉस्मिक माइक्रोवेव बैकग्राउंड (CMB) विकिरण मुक्त हुआ।",
        sequenceSteps = listOf(
            TimelineStep("BIG BANG", "बिग बैंग (महाविस्फोट)"),
            TimelineStep("EXTREMELY HOT, DENSE STATE", "अत्यंत गर्म, सघन अवस्था"),
            TimelineStep("COSMIC INFLATION — LEADING EARLY-UNIVERSE MODEL", "ब्रह्मांडीय मुद्रास्फीति — प्रमुख प्रारंभिक ब्रह्मांड मॉडल"),
            TimelineStep("REHEATING", "पुनः तापन (रीहीटिंग)"),
            TimelineStep("QUARK–GLUON PLASMA", "क्वार्क-ग्लूऑन प्लाज्मा"),
            TimelineStep("FUNDAMENTAL PARTICLES", "मौलिक कण"),
            TimelineStep("MATTER–ANTIMATTER ASYMMETRY", "पदार्थ-प्रतिपदार्थ विषमता"),
            TimelineStep("MATTER SURVIVES", "पदार्थ बच जाता है"),
            TimelineStep("PROTONS + NEUTRONS", "प्रोटॉन + न्यूट्रॉन"),
            TimelineStep("BIG BANG NUCLEOSYNTHESIS", "बिग बैंग न्यूक्लियोसिंथेसिस"),
            TimelineStep("HYDROGEN, HELIUM, TRACE LITHIUM", "हाइड्रोजन, हीलियम और सूक्ष्म लिथियम"),
            TimelineStep("UNIVERSE CONTINUES EXPANDING", "ब्रह्मांड का विस्तार जारी रहता है"),
            TimelineStep("UNIVERSE COOLS", "ब्रह्मांड ठंडा होता है"),
            TimelineStep("ATOMIC NUCLEI + ELECTRONS", "परमाणु नाभिक + इलेक्ट्रॉन"),
            TimelineStep("RECOMBINATION (~380,000 YEARS)", "पुनर्संयोजन (~3,80,000 वर्ष बाद)"),
            TimelineStep("FIRST ATOMS", "प्रथम परमाणु"),
            TimelineStep("COSMIC MICROWAVE BACKGROUND", "कॉस्मिक माइक्रोवेव बैकग्राउंड")
        )
    ),
    CosmicEpoch(
        timeEn = "COSMIC MYSTERIES", timeHi = "ब्रह्मांडीय रहस्य",
        titleEn = "Dark Matter & Dark Energy", titleHi = "डार्क मैटर और डार्क एनर्जी",
        descEn = "Ordinary matter makes up only a fraction of the universe. Dark matter provides the gravitational structure that helped ordinary matter collapse into the first cosmic structures (stars and galaxies), though its fundamental nature remains unknown. Dark energy is associated with the accelerating expansion of the universe, and its nature is also entirely unknown.",
        descHi = "सामान्य पदार्थ ब्रह्मांड का केवल एक छोटा सा हिस्सा है। डार्क मैटर ने गुरुत्वाकर्षण संरचना प्रदान की जिससे सामान्य पदार्थ को पहली लौकिक संरचनाओं (तारों और आकाशगंगाओं) में ढहने में मदद मिली, हालांकि इसकी मूलभूत प्रकृति अज्ञात है। डार्क एनर्जी ब्रह्मांड के त्वरित (accelerating) विस्तार से जुड़ी है, और इसकी प्रकृति भी पूरी तरह से अज्ञात है।",
        sequenceSteps = listOf(
            TimelineStep("UNKNOWN: WHAT IS DARK MATTER?", "अज्ञात: डार्क मैटर क्या है?"),
            TimelineStep("~27% OF THE UNIVERSE", "ब्रह्मांड का ~27%"),
            TimelineStep("GRAVITATIONAL EFFECTS OBSERVED", "गुरुत्वाकर्षण प्रभाव देखे गए"),
            TimelineStep("FUNDAMENTAL NATURE / PARTICLE UNKNOWN", "मूलभूत प्रकृति / कण अज्ञात"),
            TimelineStep("UNKNOWN: WHAT IS DARK ENERGY?", "अज्ञात: डार्क एनर्जी क्या है?"),
            TimelineStep("~68% OF THE UNIVERSE", "ब्रह्मांड का ~68%"),
            TimelineStep("ASSOCIATED WITH ACCELERATING COSMIC EXPANSION", "त्वरित ब्रह्मांडीय विस्तार से जुड़ी"),
            TimelineStep("FUNDAMENTAL NATURE UNKNOWN", "मूलभूत प्रकृति अज्ञात")
        )
    ),
    CosmicEpoch(
        timeEn = "COSMIC DARK AGES ONWARD", timeHi = "लौकिक अंधकार युग से आगे",
        titleEn = "Stellar & Galactic Evolution", titleHi = "तारकीय और आकाशगंगा विकास",
        descEn = "Dark matter provided gravitational structure for early galaxies. Stellar nucleosynthesis in the first stars forged heavy elements, later dispersed by Supernovae and neutron-star mergers. Our Milky Way assembled through ancient stellar populations, halo, bulge, and disk formation, interacting with galaxies like the Sagittarius dwarf. Ongoing star formation continues in the Orion Arm, with a Milky Way–Andromeda merger as a future scenario.",
        descHi = "डार्क मैटर ने प्रारंभिक आकाशगंगाओं के लिए गुरुत्वाकर्षण संरचना प्रदान की। पहले तारों में तारकीय न्यूक्लियोसिंथेसिस ने भारी तत्वों का निर्माण किया, जो बाद में सुपरनोवा और न्यूट्रॉन-स्टार विलय द्वारा फैले। हमारी मिल्की वे आकाशगंगा का निर्माण प्राचीन तारकीय आबादी, हेलो, उभार और डिस्क के माध्यम से हुआ। ओरियन आर्म में तारों का निर्माण जारी है, और भविष्य में मिल्की वे-एंड्रोमेडा का विलय संभावित है।",
        sequenceSteps = listOf(
            TimelineStep("COSMIC DARK AGES", "लौकिक अंधकार युग"),
            TimelineStep("DARK MATTER GRAVITATIONAL STRUCTURE", "डार्क मैटर गुरुत्वाकर्षण संरचना"),
            TimelineStep("FIRST STARS & GALAXIES", "प्रथम तारे और आकाशगंगाएँ"),
            TimelineStep("STELLAR NUCLEOSYNTHESIS", "तारकीय न्यूक्लियोसिंथेसिस"),
            TimelineStep("CARBON, OXYGEN, SILICON, IRON", "कार्बन, ऑक्सीजन, सिलिकॉन, लोहा"),
            TimelineStep("SUPERNOVAE & NEUTRON-STAR MERGERS", "सुपरनोवा और न्यूट्रॉन-स्टार विलय"),
            TimelineStep("HEAVY ELEMENTS DISPERSED", "भारी तत्व अंतरिक्ष में फैले"),
            TimelineStep("MILKY WAY EVOLUTION", "मिल्की वे का विकास"),
            TimelineStep("ANCIENT STELLAR POPULATIONS & HALO", "प्राचीन तारकीय आबादी और हेलो"),
            TimelineStep("BULGE & DISK FORMATION", "उभार (Bulge) और डिस्क का निर्माण"),
            TimelineStep("SAGITTARIUS DWARF GALAXY INTERACTIONS", "धनु (Sagittarius) बौनी आकाशगंगा से अंतःक्रिया"),
            TimelineStep("ONGOING STAR FORMATION (ORION ARM)", "निरंतर तारा निर्माण (ओरियन आर्म)"),
            TimelineStep("MILKY WAY–ANDROMEDA FUTURE MERGER SCENARIO", "मिल्की वे-एंड्रोमेडा के भविष्य में विलय का परिदृश्य")
        )
    ),
    CosmicEpoch(
        timeEn = "~4.6 TO 4.54 BILLION YEARS AGO", timeHi = "~4.6 से 4.54 अरब वर्ष पूर्व",
        titleEn = "Birth of the Solar System", titleHi = "सौर मंडल का जन्म",
        descEn = "The Solar System formed from a protoplanetary disk. Dust grew into planetesimals and planetary embryos. The disk's gas dissipated, giant planets migrated, and the early asteroid population, Kuiper Belt, and Oort Cloud took shape. The early molten Earth underwent differentiation, forming a core and mantle. Convection in the liquid outer core created a geodynamo, generating a global magnetic field that shields Earth from solar wind. Theia's giant impact (hypothesis) formed the Moon.",
        descHi = "सौर मंडल एक प्रोटोप्लेनेटरी डिस्क से बना। धूल ग्रहाणुओं (planetesimals) में विकसित हुई। डिस्क की गैस छंट गई, विशाल ग्रहों ने पलायन (migration) किया, और क्षुद्रग्रह, कुइपर बेल्ट व ऊर्ट क्लाउड ने आकार लिया। प्रारंभिक पिघली हुई पृथ्वी की परतें बनीं (कोर और मेंटल)। तरल बाहरी कोर में संवहन (convection) ने जियोडायनेमो बनाया, जिससे एक वैश्विक चुंबकीय क्षेत्र उत्पन्न हुआ जो पृथ्वी को सौर हवाओं से बचाता है। थिया के विशाल टकराव (परिकल्पना) से चंद्रमा का निर्माण हुआ।",
        sequenceSteps = listOf(
            TimelineStep("SOLAR SYSTEM FORMS", "सौर मंडल का निर्माण"),
            TimelineStep("PROTOPLANETARY DISK GAS DISSIPATION", "प्रोटोप्लेनेटरी डिस्क गैस का अपव्यय"),
            TimelineStep("DUST -> PLANETESIMALS -> PLANETARY EMBRYOS", "धूल -> ग्रहाणु -> ग्रहीय भ्रूण"),
            TimelineStep("MIGRATION OF GIANT PLANETS", "विशाल ग्रहों का प्रवास (Migration)"),
            TimelineStep("EARLY ASTEROID POPULATION & KUIPER BELT & OORT CLOUD", "प्रारंभिक क्षुद्रग्रह, कुइपर बेल्ट और ऊर्ट क्लाउड"),
            TimelineStep("EARLY IMPACT BOMBARDMENT", "प्रारंभिक प्रभाव बमबारी (तारे/उल्कापिंड गिरना)"),
            TimelineStep("LATE HEAVY BOMBARDMENT (DEBATED)", "लेट हेवी बॉम्बार्डमेंट (विवादित/Debated)"),
            TimelineStep("EARTH DIFFERENTIATION", "पृथ्वी का विभेदन (परतों में बँटना)"),
            TimelineStep("LIQUID OUTER CORE -> CONVECTION", "तरल बाहरी कोर -> संवहन (Convection)"),
            TimelineStep("GEODYNAMO -> GLOBAL MAGNETIC FIELD", "जियोडायनेमो -> वैश्विक चुंबकीय क्षेत्र"),
            TimelineStep("HELPS SHIELD EARTH FROM SOLAR WIND", "पृथ्वी को सौर हवाओं से बचाने में मदद करता है"),
            TimelineStep("THEIA GIANT-IMPACT HYPOTHESIS", "थिया विशाल-टकराव परिकल्पना"),
            TimelineStep("MOON FORMS", "चंद्रमा का निर्माण")
        )
    ),
    CosmicEpoch(
        timeEn = "HADEAN TO ARCHEAN EON", timeHi = "हैडियन से आर्कियन युग",
        titleEn = "Early Earth & Prebiotic Chemistry", titleHi = "प्रारंभिक पृथ्वी और प्रीबायोटिक रसायन",
        descEn = "Earth's water came from its formation, volcanic outgassing, and asteroid/comet contributions (exact proportions uncertain). As oceans formed, the carbon cycle and tectonic processes began. Prebiotic chemistry produced increasingly complex organic molecules. Several hypotheses attempt to explain how self-replicating systems emerged, but the exact pathway of the origin of life remains unknown. Eventually, the earliest known evidence of life (microbial ecosystems) appeared.",
        descHi = "पृथ्वी का जल इसके निर्माण, ज्वालामुखी गैसों और क्षुद्रग्रह/धूमकेतुओं के योगदान से आया (सटीक अनुपात अनिश्चित है)। महासागरों के बनने से कार्बन चक्र और टेक्टोनिक प्रक्रियाएं शुरू हुईं। प्रीबायोटिक रसायन विज्ञान ने जटिल कार्बनिक अणु बनाए। जीवन की उत्पत्ति का सटीक मार्ग अभी भी अज्ञात है, लेकिन प्रतिकृति प्रणालियों के उभरने की परिकल्पनाएं हैं। अंततः जीवन के सबसे प्रारंभिक ज्ञात साक्ष्य (सूक्ष्मजीव) प्रकट हुए।",
        sequenceSteps = listOf(
            TimelineStep("WATER INCORPORATED DURING EARTH'S FORMATION", "पृथ्वी के निर्माण के दौरान जल शामिल हुआ"),
            TimelineStep("+ VOLCANIC OUTGASSING", "+ ज्वालामुखी से गैसों का उत्सर्जन"),
            TimelineStep("+ WATER-BEARING ASTEROID / COMET CONTRIBUTION", "+ जल युक्त क्षुद्रग्रह / धूमकेतु का योगदान"),
            TimelineStep("WATER RESERVOIRS -> CONDENSATION -> OCEANS", "जल भंडार -> संघनन -> महासागर"),
            TimelineStep("(EXACT PROPORTIONS UNCERTAIN)", "(सटीक अनुपात अनिश्चित)"),
            TimelineStep("CARBON CYCLE & EARLY TECTONIC PROCESSES", "कार्बन चक्र और प्रारंभिक विवर्तनिक प्रक्रियाएं"),
            TimelineStep("PREBIOTIC CHEMISTRY", "प्रीबायोटिक रसायन विज्ञान"),
            TimelineStep("ORGANIC MOLECULES", "कार्बनिक अणु (Organic molecules)"),
            TimelineStep("SELF-ORGANIZATION", "स्वयं-संगठन (Self-organization)"),
            TimelineStep("POSSIBLE REPLICATING SYSTEMS", "संभावित प्रतिकृति प्रणालियां"),
            TimelineStep("??? EXACT PATHWAY UNKNOWN ???", "??? सटीक मार्ग अज्ञात ???"),
            TimelineStep("ORIGIN OF LIFE — UNKNOWN", "जीवन की उत्पत्ति — अज्ञात"),
            TimelineStep("EARLIEST KNOWN EVIDENCE OF LIFE", "जीवन के सबसे प्रारंभिक ज्ञात साक्ष्य"),
            TimelineStep("MICROBIAL MATS (STROMATOLITES)", "माइक्रोबियल मैट्स (स्ट्रोमेटोलाइट्स)")
        )
    ),
    CosmicEpoch(
        timeEn = "ARCHEAN TO PROTEROZOIC", timeHi = "आर्कियन से प्रोटेरोज़ोइक",
        titleEn = "Photosynthesis & Eukaryotes", titleHi = "प्रकाश संश्लेषण और यूकेरियोट्स",
        descEn = "Life began with early non-oxygenic photosynthesis before later evolving oxygenic photosynthesis via cyanobacteria. This led to a long, complex transition called the Great Oxidation Event. Increasing atmospheric O2 allowed substantial stratospheric ozone formation. Through endosymbiosis, early eukaryotes formed, evolving a nucleus, cytoskeleton, internal membranes, larger cell size, cellular specialization, and sexual reproduction (though the exact evolutionary pathway is partially unresolved). Multicellular life eventually emerged, surviving the 'Snowball Earth' hypothesis.",
        descHi = "जीवन की शुरुआत प्रारंभिक गैर-ऑक्सीजन प्रकाश संश्लेषण के साथ हुई, जिसके बाद सायनोबैक्टीरिया द्वारा ऑक्सीजन-युक्त प्रकाश संश्लेषण विकसित हुआ। इससे 'महान ऑक्सीकरण घटना' नामक एक लंबा, जटिल संक्रमण हुआ। वायुमंडलीय O2 बढ़ने से समतापमंडलीय ओजोन का निर्माण हुआ। एंडोसिम्बायोसिस के माध्यम से यूकेरियोट्स बने, जिनमें केंद्रक, साइटोस्केलेटन, और यौन प्रजनन का विकास हुआ (हालांकि सटीक मार्ग आंशिक रूप से अनसुलझा है)। 'स्नोबॉल अर्थ' परिकल्पना से बचते हुए अंततः बहुकोशिकीय जीवन उभरा।",
        sequenceSteps = listOf(
            TimelineStep("EARLY PHOTOSYNTHESIS", "प्रारंभिक प्रकाश संश्लेषण"),
            TimelineStep("NON-OXYGENIC PHOTOSYNTHESIS", "गैर-ऑक्सीजन प्रकाश संश्लेषण"),
            TimelineStep("LATER -> OXYGENIC PHOTOSYNTHESIS", "बाद में -> ऑक्सीजन-युक्त प्रकाश संश्लेषण"),
            TimelineStep("CYANOBACTERIA -> O2 RELEASE", "सायनोबैक्टीरिया -> O2 का विमोचन"),
            TimelineStep("GREAT OXIDATION EVENT (LONG, COMPLEX TRANSITION)", "महान ऑक्सीकरण घटना (लंबा, जटिल संक्रमण)"),
            TimelineStep("INCREASING O2 -> SUBSTANTIAL STRATOSPHERIC OZONE FORMATION", "बढ़ती O2 -> पर्याप्त समतापमंडलीय ओजोन निर्माण"),
            TimelineStep("EARLY EUKARYOTES & ENDOSYMBIOSIS", "प्रारंभिक यूकेरियोट्स और एंडोसिम्बायोसिस"),
            TimelineStep("NUCLEUS, CYTOSKELETON, INTERNAL MEMBRANES", "केंद्रक (Nucleus), साइटोस्केलेटन, आंतरिक झिल्लियां"),
            TimelineStep("LARGER CELL SIZE & MITOCHONDRIA/CHLOROPLASTS", "बड़े सेल आकार और माइटोकॉन्ड्रिया/क्लोरोप्लास्ट"),
            TimelineStep("CELLULAR SPECIALIZATION & SEXUAL REPRODUCTION", "सेलुलर विशेषज्ञता और यौन प्रजनन"),
            TimelineStep("(EXACT PATHWAY PARTIALLY UNRESOLVED)", "(सटीक मार्ग आंशिक रूप से अनसुलझा)"),
            TimelineStep("EARLY MULTICELLULARITY", "प्रारंभिक बहुकोशिकीयता"),
            TimelineStep("\"SNOWBALL EARTH\" HYPOTHESIS", "\"स्नोबॉल अर्थ\" (बर्फ का गोला पृथ्वी) परिकल्पना"),
            TimelineStep("EDIACARAN BIOTA", "एडियाकरन बायोटा (प्रारंभिक बड़े जीव)")
        )
    ),
    CosmicEpoch(
        timeEn = "~539 TO 252 MILLION YEARS AGO", timeHi = "~539 से 252 करोड़ वर्ष पूर्व",
        titleEn = "Paleozoic Era & Big Extinctions", titleHi = "पैलियोजोइक युग और बड़ी विलुप्तियां",
        descEn = "The Cambrian period saw rapid diversification. Fungi and first extensive terrestrial ecosystems appeared. Vertebrates evolved from jawless to jawed fishes (sharks/ray-finned). The amniotic egg allowed early reptiles and synapsids to thrive. Seed plants and conifers created vast forests. Oxygen and climate heavily fluctuated as the supercontinent Pangaea assembled, leading to Permian aridification. This era is marked by three of 'The Big Five' mass extinctions.",
        descHi = "कैम्ब्रियन काल में तेजी से विविधीकरण हुआ। कवक और पहले व्यापक स्थलीय पारिस्थितिक तंत्र प्रकट हुए। जबड़े रहित मछलियों से जबड़े वाली मछलियों का विकास हुआ। एमनियोटिक अंडे (amniotic egg) ने प्रारंभिक सरीसृपों को पनपने में मदद की। बीज वाले पौधों ने विशाल जंगल बनाए। पैंजिया महाद्वीप के निर्माण और पर्मियन शुष्कता के दौरान जलवायु में भारी उतार-चढ़ाव आया। इस युग में 'बिग फाइव' में से तीन प्रमुख विलुप्तियां हुईं।",
        sequenceSteps = listOf(
            TimelineStep("CAMBRIAN ONWARD (DIVERSIFICATION)", "कैम्ब्रियन और उसके बाद (विविधीकरण)"),
            TimelineStep("FIRST FUNGI ON LAND & TERRESTRIAL ECOSYSTEMS", "भूमि पर पहले कवक (Fungi) और स्थलीय पारिस्थितिक तंत्र"),
            TimelineStep("JAWLESS -> JAWED VERTEBRATE DIVERSIFICATION", "जबड़े रहित -> जबड़े वाले कशेरुकाओं का विविधीकरण"),
            TimelineStep("SHARKS / RAY-FINNED FISH", "शार्क / किरण-पंख वाली मछलियाँ"),
            TimelineStep("AMNIOTIC EGG -> SYNAPSIDS & EARLY REPTILES", "उल्बी अंडा (Amniotic egg) -> सिनैप्सिड्स और प्रारंभिक सरीसृप"),
            TimelineStep("SEED PLANTS -> CONIFERS -> FORESTS", "बीज वाले पौधे -> शंकुधारी पेड़ -> विशाल वन"),
            TimelineStep("OXYGEN / CLIMATE CHANGES", "ऑक्सीजन / जलवायु परिवर्तन"),
            TimelineStep("PANGAEA ASSEMBLY", "पैंजिया (Pangaea) महाद्वीप का निर्माण"),
            TimelineStep("PERMIAN ARIDIFICATION", "पर्मियन शुष्कता (Aridification)"),
            TimelineStep("THE BIG FIVE MASS EXTINCTIONS (BEGINNING):", "पांच प्रमुख सामूहिक विलुप्तियां (शुरुआत):"),
            TimelineStep("1. END-ORDOVICIAN (~444 Ma)", "1. एंड-ऑर्डोविशियन (~444 करोड़ वर्ष पूर्व)"),
            TimelineStep("2. LATE DEVONIAN (~372–359 Ma)", "2. लेट डेवोनियन (~372–359 करोड़ वर्ष पूर्व)"),
            TimelineStep("3. END-PERMIAN (~252 Ma)", "3. एंड-पर्मियन (~252 करोड़ वर्ष पूर्व - सबसे बड़ी)")
        )
    ),
    CosmicEpoch(
        timeEn = "~252 TO 66 MILLION YEARS AGO", timeHi = "~252 से 66 करोड़ वर्ष पूर्व",
        titleEn = "Mesozoic Era (Age of Dinosaurs)", titleHi = "मेसोज़ोइक युग (डायनासोर का युग)",
        descEn = "Following the Permian extinction, dinosaurs dominated. The dinosaur–bird evolutionary transition occurred, marked by feathers and dinosaur nesting/eggs. Herbivores diversified, and marine reptiles (which were not dinosaurs) like ammonites filled the seas. Flowering plant–insect interactions blossomed as continental geography drastically changed. The era saw the 4th and 5th major mass extinctions, ending with the Chicxulub asteroid impact. Non-avian dinosaurs went extinct, but birds are surviving dinosaurs.",
        descHi = "पर्मियन विलुप्ति के बाद, डायनासोरों का दबदबा रहा। डायनासोर-पक्षी विकासवादी संक्रमण हुआ, जिसमें पंख और अंडे/घोंसले शामिल थे। शाकाहारियों में विविधता आई, और समुद्री सरीसृप (जो डायनासोर नहीं थे) पनपे। महाद्वीपीय भूगोल में भारी बदलाव के साथ फूलों वाले पौधे और कीड़ों की अंतःक्रियाएं बढ़ीं। इस युग में चौथी और पांचवीं बड़ी सामूहिक विलुप्तियां हुईं। चिक्सुलब प्रभाव के बाद गैर-एवियन डायनासोर विलुप्त हो गए, लेकिन पक्षी आज जीवित डायनासोर हैं।",
        sequenceSteps = listOf(
            TimelineStep("4. END-TRIASSIC MASS EXTINCTION (~201 Ma)", "4. एंड-ट्राइसिक सामूहिक विलुप्ति (~201 करोड़ वर्ष पूर्व)"),
            TimelineStep("DINOSAURS DIVERSIFY", "डायनासोर का विविधीकरण"),
            TimelineStep("DINOSAUR–BIRD EVOLUTIONARY TRANSITION", "डायनासोर-पक्षी विकासवादी संक्रमण"),
            TimelineStep("FEATHERS & DINOSAUR NESTING/EGGS", "पंख और डायनासोर के घोंसले/अंडे"),
            TimelineStep("HERBIVORE DIVERSIFICATION", "शाकाहारी जीवों का विविधीकरण"),
            TimelineStep("MARINE REPTILES (NOT DINOSAURS) & AMMONITES", "समुद्री सरीसृप (वे डायनासोर नहीं थे) और अमोनाइट्स"),
            TimelineStep("CHANGING CONTINENTAL GEOGRAPHY", "बदलता महाद्वीपीय भूगोल"),
            TimelineStep("FLOWERING PLANT–INSECT INTERACTIONS", "फूल वाले पौधों और कीड़ों की अंतःक्रिया"),
            TimelineStep("5. END-CRETACEOUS / K–Pg (66 Ma)", "5. एंड-क्रेटेशियस / K-Pg (66 करोड़ वर्ष पूर्व)"),
            TimelineStep("CHICXULUB IMPACT", "चिक्सुलब क्षुद्रग्रह का टकराव"),
            TimelineStep("NON-AVIAN DINOSAURS EXTINCT", "गैर-एवियन डायनासोर विलुप्त"),
            TimelineStep("BIRDS ARE SURVIVING DINOSAURS", "पक्षी ही जीवित बचे डायनासोर हैं")
        )
    ),
    CosmicEpoch(
        timeEn = "~66 MILLION TO 300,000 YEARS AGO", timeHi = "~66 करोड़ से 3,00,000 वर्ष पूर्व",
        titleEn = "Cenozoic Era & Human Evolution", titleHi = "सेनोज़ोइक युग और मानव विकास",
        descEn = "Mammals diversified into empty ecological niches. Human evolution was a complex branching tree, not a simple straight ladder. Early primates evolved into apes, leading to African ape diversification. Early hominins like australopithecines adopted bipedalism. The early Homo lineage produced Homo erectus (who controlled fire and migrated), Homo heidelbergensis, and eventually archaic humans like Neanderthals and Denisovans, before the emergence of Homo sapiens.",
        descHi = "स्तनधारियों ने खाली पारिस्थितिक स्थानों को भरा। मानव विकास एक जटिल शाखाओं वाला पेड़ था, न कि एक सीधी सीढ़ी। प्रारंभिक प्राइमेट्स से वानर बने। ऑस्ट्रेलोपिथेकस जैसे प्रारंभिक होमिनिन ने दो पैरों पर चलना शुरू किया। होमो वंशावली ने होमो इरेक्टस (जिन्होंने आग को नियंत्रित किया और प्रवास किया), होमो हीडलबर्गेंसिस, और अंततः निएंडरथल और डेनिसोवन जैसे पुरातन मनुष्यों को जन्म दिया, जिसके बाद होमो सेपियन्स का उदय हुआ।",
        sequenceSteps = listOf(
            TimelineStep("MAMMALS DIVERSIFY", "स्तनधारियों का विविधीकरण"),
            TimelineStep("EARLY PRIMATES -> APES", "प्रारंभिक प्राइमेट्स -> वानर (Apes)"),
            TimelineStep("AFRICAN APE DIVERSIFICATION", "अफ्रीकी वानरों का विविधीकरण"),
            TimelineStep("EARLY HOMININS -> AUSTRALOPITHECINES", "प्रारंभिक होमिनिन -> ऑस्ट्रेलोपिथेकस"),
            TimelineStep("EARLY HOMO", "प्रारंभिक होमो प्रजातियां"),
            TimelineStep("HOMO ERECTUS / RELATED POPULATIONS", "होमो इरेक्टस / संबंधित आबादियाँ"),
            TimelineStep("HOMO HEIDELBERGENSIS / RELATED POPULATIONS", "होमो हीडलबर्गेंसिस / संबंधित आबादियाँ"),
            TimelineStep("NEANDERTHALS + DENISOVANS + OTHER ARCHAIC HUMANS", "निएंडरथल + डेनिसोवन + अन्य पुरातन मनुष्य"),
            TimelineStep("HOMO SAPIENS", "होमो सेपियन्स (आधुनिक मानव)")
        )
    ),
    CosmicEpoch(
        timeEn = "~300,000 YEARS AGO TO PRESENT", timeHi = "~3,00,000 वर्ष पूर्व से वर्तमान",
        titleEn = "Civilization & Modern Age", titleHi = "सभ्यता और आधुनिक युग",
        descEn = "Homo sapiens dispersed globally. Agriculture led to permanent settlements and classical civilizations. Humanity rapidly progressed through the Scientific and Industrial Revolutions. In the modern space age, with tools like the James Webb Space Telescope and genomics, the universe has developed a mechanism to understand itself.",
        descHi = "होमो सेपियन्स विश्व स्तर पर फैल गए। कृषि से स्थायी बस्तियां और शास्त्रीय सभ्यताएं बनीं। मानवता ने वैज्ञानिक और औद्योगिक क्रांतियों के माध्यम से तेजी से प्रगति की। आधुनिक अंतरिक्ष युग में, जेम्स वेब स्पेस टेलीस्कोप और जीनोमिक्स जैसे उपकरणों के साथ, ब्रह्मांड ने खुद को समझने का एक तंत्र विकसित कर लिया है।",
        sequenceSteps = listOf(
            TimelineStep("ICE AGE / HUNTER-GATHERER SOCIETIES", "हिमयुग / शिकारी-संग्रहकर्ता समाज"),
            TimelineStep("AGRICULTURE -> CIVILIZATION", "कृषि -> सभ्यता का विकास"),
            TimelineStep("WRITING, STATES, CLASSICAL CIVILIZATIONS", "लेखन, राज्य, शास्त्रीय सभ्यताएं"),
            TimelineStep("SCIENTIFIC & INDUSTRIAL REVOLUTIONS", "वैज्ञानिक और औद्योगिक क्रांतियां"),
            TimelineStep("MODERN SCIENCE, GENOMICS & SPACE AGE", "आधुनिक विज्ञान, जीनोमिक्स और अंतरिक्ष युग")
        )
    ),
    CosmicEpoch(
        timeEn = "FUTURE", timeHi = "भविष्य",
        titleEn = "The Future Earth", titleHi = "भविष्य की पृथ्वी",
        descEn = "Continental drift continues. As the Sun naturally brightens, Earth will become increasingly hostile to complex life in about 1 billion+ years. In roughly 5 billion years, the Sun will leave the main sequence to become a Red Giant, likely destroying or engulfing Mercury and Venus. Earth's final exact fate is uncertain and model-dependent, but ultimately the Sun will shed its outer layers and become a White Dwarf.",
        descHi = "महाद्वीपीय बहाव जारी रहेगा। जैसे-जैसे सूर्य स्वाभाविक रूप से चमकेगा, लगभग 1 अरब+ वर्षों में पृथ्वी जटिल जीवन के लिए तेजी से प्रतिकूल हो जाएगी। लगभग 5 अरब वर्षों में, सूर्य रेड जायंट (लाल दानव) बनने के लिए मुख्य अनुक्रम छोड़ देगा, जो संभवतः बुध और शुक्र को नष्ट या निगल लेगा। पृथ्वी का अंतिम सटीक भाग्य अनिश्चित है, लेकिन अंततः सूर्य अपनी बाहरी परतों को बहा देगा और एक 'सफेद बौना' (White Dwarf) बन जाएगा।",
        sequenceSteps = listOf(
            TimelineStep("PRESENT", "वर्तमान काल"),
            TimelineStep("CONTINENTAL DRIFT CONTINUES", "महाद्वीपीय बहाव (Continental drift) जारी रहेगा"),
            TimelineStep("FUTURE CLIMATE / GEOLOGICAL CHANGE", "भविष्य की जलवायु / भूवैज्ञानिक परिवर्तन"),
            TimelineStep("SUN BRIGHTENS", "सूर्य की चमक बढ़ती है"),
            TimelineStep("~1 BILLION+ YEARS: EARTH BECOMES INCREASINGLY HOSTILE TO COMPLEX LIFE", "~1 अरब+ वर्ष: पृथ्वी जटिल जीवन के लिए तेजी से प्रतिकूल हो जाती है"),
            TimelineStep("~5 BILLION YEARS: SUN LEAVES MAIN SEQUENCE", "~5 अरब वर्ष: सूर्य मुख्य अनुक्रम (Main Sequence) छोड़ देता है"),
            TimelineStep("RED GIANT", "रेड जायंट (लाल दानव तारा)"),
            TimelineStep("MERCURY / VENUS DESTROYED OR ENGULFED", "बुध / शुक्र नष्ट या निगल लिए जाएंगे"),
            TimelineStep("EARTH'S FINAL FATE UNCERTAIN", "पृथ्वी का अंतिम भाग्य अनिश्चित है (मॉडल-निर्भर)"),
            TimelineStep("SUN BECOMES WHITE DWARF", "सूर्य अंततः व्हाइट ड्वार्फ (सफेद बौना) बन जाता है")
        )
    )
)

// ============================================================================
// UI COMPONENTS
// ============================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EarthScreen() {
    val themeColors = getCosmicThemeColors()

    Scaffold(
        containerColor = themeColors.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Scientific History of the Universe",
                            color = themeColors.primaryText,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "ब्रह्मांड का वैज्ञानिक इतिहास",
                            color = themeColors.accentCyan,
                            fontSize = 14.sp
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = themeColors.surface
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(top = 16.dp, bottom = 48.dp, start = 8.dp, end = 16.dp)
        ) {
            itemsIndexed(universeHistory) { index, epoch ->
                TimelineNodeView(
                    epoch = epoch,
                    isLast = index == universeHistory.size - 1,
                    colors = themeColors
                )
            }
        }
    }
}

@Composable
fun TimelineNodeView(epoch: CosmicEpoch, isLast: Boolean, colors: CosmicThemeColors) {
    Row(modifier = Modifier.fillMaxWidth()) {
        // Vertical Timeline Line & Dot
        Box(
            modifier = Modifier
                .width(40.dp)
                .drawBehind {
                    if (!isLast) {
                        drawLine(
                            color = colors.lineTracker,
                            start = Offset(size.width / 2, 32.dp.toPx()),
                            end = Offset(size.width / 2, size.height + 32.dp.toPx()),
                            strokeWidth = 2.dp.toPx()
                        )
                    }
                },
            contentAlignment = Alignment.TopCenter
        ) {
            Box(
                modifier = Modifier
                    .padding(top = 28.dp)
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(colors.accentCyan)
                    .drawBehind {
                        drawCircle(
                            color = colors.accentPurple.copy(alpha = 0.4f),
                            radius = size.width
                        )
                    }
            )
        }

        // Epoch Content Card
        EpochCard(epoch = epoch, colors = colors, modifier = Modifier.weight(1f))
    }
}

@Composable
fun EpochCard(epoch: CosmicEpoch, colors: CosmicThemeColors, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .padding(vertical = 12.dp)
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = colors.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            colors.surface,
                            colors.surfaceVariant.copy(alpha = 0.5f)
                        )
                    )
                )
                .padding(16.dp)
        ) {
            // Time Labels
            Text(
                text = epoch.timeEn,
                color = colors.accentCyan,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Text(
                text = epoch.timeHi,
                color = colors.accentBlue,
                fontSize = 11.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Title Labels
            Text(
                text = epoch.titleEn,
                color = colors.primaryText,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = epoch.titleHi,
                color = colors.secondaryText,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // English Description
            Text(
                text = epoch.descEn,
                color = colors.primaryText.copy(alpha = 0.9f),
                fontSize = 14.sp,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Hindi Description
            Text(
                text = epoch.descHi,
                color = colors.secondaryText.copy(alpha = 0.9f),
                fontSize = 14.sp,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Expand/Collapse Toggle for Granular Timeline Steps
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text(
                    text = if (expanded) "Hide Detailed Steps / विवरण छिपाएं" else "View Detailed Steps / विस्तृत चरण देखें",
                    color = colors.accentCyan,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = colors.accentCyan
                )
            }

            // Animated Granular Steps List
            AnimatedStepContent(expanded = expanded, steps = epoch.sequenceSteps, colors = colors)
        }
    }
}

@Composable
fun AnimatedStepContent(expanded: Boolean, steps: List<TimelineStep>, colors: CosmicThemeColors) {
    Box(modifier = Modifier.animateContentSize(animationSpec = spring(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessLow
    ))) {
        if (expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
                    .background(colors.background.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                steps.forEachIndexed { _, step ->
                    Row(
                        modifier = Modifier.padding(vertical = 6.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "↓",
                            color = colors.accentPurple,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Column {
                            Text(
                                text = step.stepEn,
                                color = colors.primaryText,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = step.stepHi,
                                color = colors.secondaryText,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}