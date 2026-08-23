package com.brahmanda.ui.screens.home

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import com.brahmanda.R
import com.brahmanda.ads.InterstitialAdManager
import com.brahmanda.navigation.AppRoute

data class ScreenCard(
    val title: String,
    val titleHi: String,
    val subtitle: String,
    val route: AppRoute
)

data class SacredVerse(
    val sanskrit: String,
    val transliteration: String,
    val hindiMeaning: String,
    val englishMeaning: String
)

@Composable
fun HomeScreen(
    navController: NavController
) {
    val name = "Seeker"
    val context = LocalContext.current
    val activity = remember(context) { context.findActivity() }

    val bluePinkGradient = Brush.horizontalGradient(
        listOf(Color(0xFFFFD6E0), Color(0xFFD6ECFF))
    )

    LaunchedEffect(Unit) {
        activity?.let {
            InterstitialAdManager.loadAd(it)
        }
    }

    // ✅ NO SCAFFOLD: We only provide the content. BrahmandaMainApp handles the UI shell.
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA)),
        contentPadding = PaddingValues(bottom = 80.dp), // Added padding so content isn't hidden by bottom bar
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)) {
                ProfessionalGreetingHeader(name)
                Spacer(Modifier.height(16.dp))
                BannerCard(R.drawable._hp11rn27nrmw0cw28bb18m9wr, "Tridev")
            }
        }

        // TOP SHLOKA CAROUSEL
        item {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(dailyWisdomShloka) { shloka ->
                    ShlokaCard(shloka = shloka, modifier = Modifier.fillParentMaxWidth())
                }
            }
        }

        item {
            Text(
                "EXPLORE THE COSMOS",
                fontWeight = FontWeight.Bold,
                color = Color.Gray,
                modifier = Modifier.padding(start = 20.dp, top = 8.dp),
                fontSize = 12.sp,
                letterSpacing = 1.sp
            )
        }

        items(appScreens) { card ->
            Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                GradientNavigationCard(
                    title = card.title,
                    subtitle = card.subtitle,
                    gradient = bluePinkGradient
                ) {
                    activity?.let {
                        InterstitialAdManager.showAd(it) {
                            navController.navigate(card.route.route)
                        }
                    } ?: navController.navigate(card.route.route)
                }
            }
        }

        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Spacer(Modifier.height(16.dp))
                BannerCard(R.drawable.vwqddpg0qxrmy0cw5389kywycg, "Tridevi")
                Spacer(Modifier.height(24.dp))

                ShlokaCard(shloka = bottomShloka, modifier = Modifier.fillMaxWidth())

                Spacer(Modifier.height(24.dp))
                Text(
                    "Ver. 1.0.0 • Brahmanda",
                    fontSize = 12.sp,
                    color = Color.LightGray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

private val appScreens = listOf(
    ScreenCard("33 Koti Devatas", "३३ कोटि देवता", "Vasus • Rudras • Adityas • Ashvins", AppRoute.WORSHIP),
    ScreenCard("Brahmanda (Universe)", "ब्रह्मांड", "Stars • Galaxies • Black Holes", AppRoute.STAR_SCREEN),
    ScreenCard("Deva, Asur & Danava", "देव, असुर और दानव", "Divine & Demonic Lineages", AppRoute.DEVA_SUR_DANAVA),
    ScreenCard("Dhyāna & Yogic Science", "ध्यान और योग विज्ञान", "Meditation • Indriyas • Chakras", AppRoute.DHYAN),
    ScreenCard("Earth (History)", "पृथ्वी का वैज्ञानिक इतिहास", "Big Bang • Evolution • Future", AppRoute.EARTH),
    ScreenCard("Kalpa", "कल्प (ब्रह्मा का दिन)", "The Cosmic Day", AppRoute.KALPA),
    ScreenCard("Loka", "१४ लोक", "14 Planes of Existence", AppRoute.LOKA),
    ScreenCard("Lord Brahma", "भगवान ब्रह्मा", "The Creator", AppRoute.BRAHMA_DEV),
    ScreenCard("Lord Shiva", "भगवान शिव", "The Destroyer", AppRoute.SHIV_DEV),
    ScreenCard("Lord Vishnu", "भगवान विष्णु", "The Preserver", AppRoute.VISHNU_DEV),
    ScreenCard("Mahapralaya (Destruction)", "महाप्रलय", "The Great Dissolution", AppRoute.DESTRUCTION),
    ScreenCard("Mantras", "मंत्र", "Gayatri • Mahamrityunjaya • Shanti", AppRoute.MANTRA),
    ScreenCard("Manvantara", "मन्वन्तर", "Kings Of Each 72 Kalpa", AppRoute.MANVANTARA),
    ScreenCard("Naraka Loka", "नरक लोक", "The 28 Hells", AppRoute.NARAKA_LOKA),
    ScreenCard("Om", "ॐ (परम सत्य)", "Mahavishnu • Sadashiva • Multiverse", AppRoute.ETERNAL_GOD),
    ScreenCard("Patal Loka", "पाताल लोक", "The 7 Subterranean Worlds", AppRoute.PATAL_LOKA),
    ScreenCard("Philosophy & Wisdom", "दर्शन और ज्ञान", "1000 Questions on Eternal Truths", AppRoute.QUIZ),
    ScreenCard("Planets & Navagraha", "ग्रह और नवग्रह", "Solar System • 9 Cosmic Influencers", AppRoute.PLANETS),
    ScreenCard("Sanatan Books", "सनातन ग्रंथ", "Vedas • Puranas • Upanishads", AppRoute.SANATAN_BOOKS),
    ScreenCard("Sanatan Counting", "सनातन गणना", "Kalpa, Yuga, Varsa Metrics", AppRoute.HINDI_COUNTING),
    ScreenCard("Srishti (Creation)", "सृष्टि (रचना)", "The Cosmic Timeline", AppRoute.CREATION),
    ScreenCard("Swarga Loka", "स्वर्ग लोक", "10 Heavens & 14 Indras", AppRoute.SWARGA_LOKA),
    ScreenCard("Who Is God", "ईश्वर कौन है", "Mahadev • Adi-Shakti • Vishnu • Brahma", AppRoute.GOD_SCREEN)
).sortedBy { it.title } // Sorts the list alphabetically for neat UI rendering

private val dailyWisdomShloka = listOf(
    SacredVerse(
        sanskrit = "कर्मण्येवाधिकारस्ते मा फलेषु कदाचन।\nमा कर्मफलहेतुर्भूर्मा ते सङ्गोऽस्त्वकर्मणि॥",
        transliteration = "Karmanye vadhikaraste Ma Phaleshu Kadachana,\nMa Karmaphalahetur Bhurma Te Sangostvakarmani.",
        hindiMeaning = "कर्म करने में ही तुम्हारा अधिकार है, फल में नहीं। तुम कर्मफल के कारण मत बनो और न ही कर्म न करने में तुम्हारी आसक्ति हो।",
        englishMeaning = "You have a right to perform your prescribed duties, but you are not entitled to the fruits of your actions."
    )
)

private val bottomShloka = SacredVerse(
    sanskrit = "ॐ भूर्भुवः स्वः तत्सवितुर्वरेण्यं\nभर्गो देवस्य धीमहि धियो यो नः प्रचोदयात्॥",
    transliteration = "Om Bhur Bhuvah Svah Tat Savitur Varenyam\nBhargo Devasya Dhimahi Dhiyo Yo Nah Prachodayat.",
    hindiMeaning = "हम उस प्राणस्वरूप, दुःखनाशक, सुखस्वरूप, श्रेष्ठ, तेजस्वी, पापनाशक, देवस्वरूप परमात्मा को अंतरात्मा में धारण करें। वह परमात्मा हमारी बुद्धि को सन्मार्ग में प्रेरित करे।",
    englishMeaning = "We meditate on the glory of that Being who has produced this universe; may He enlighten our minds."
)

// ============================================================
// COMPONENTS
// ============================================================

@Composable
fun BannerCard(resId: Int, contentDesc: String) {
    var showFullImage by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable { showFullImage = true },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Image(
            painter = painterResource(resId),
            contentDescription = contentDesc,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }

    if (showFullImage) {
        Dialog(
            onDismissRequest = { showFullImage = false },
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                dismissOnClickOutside = true
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.9f))
                    .clickable { showFullImage = false },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(resId),
                    contentDescription = contentDesc,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentScale = ContentScale.Fit
                )

                IconButton(
                    onClick = { showFullImage = false },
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
}

@Composable
fun ShlokaCard(shloka: SacredVerse, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = shloka.sanskrit, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1565C0), textAlign = TextAlign.Center, lineHeight = 28.sp, modifier = Modifier.fillMaxWidth())
            HorizontalDivider(color = Color(0xFF90CAF9), thickness = 1.dp, modifier = Modifier.padding(vertical = 12.dp))
            Text(text = shloka.transliteration, fontSize = 14.sp, fontStyle = FontStyle.Italic, color = Color(0xFF455A64), textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))
            Text(text = "अर्थ: ${shloka.hindiMeaning}", color = Color(0xFF2E7D32), fontSize = 13.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text(text = "Meaning: ${shloka.englishMeaning}", color = Color(0xFF424242), fontSize = 13.sp, lineHeight = 18.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun ProfessionalGreetingHeader(userName: String) {
    val bhagwaGradient = Brush.linearGradient(listOf(Color(0xFFFFE0B2), Color(0xFFFFF9C4)))
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), elevation = CardDefaults.cardElevation(4.dp)) {
        Box(modifier = Modifier.background(bhagwaGradient).padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Namaste,", color = Color(0xFFE65100), fontWeight = FontWeight.SemiBold)
                    Text(text = if (userName.isNotBlank()) userName else "Divine Soul", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFFBF360C))
                    Text("Discover the eternal truth of Sanatan Dharma.", color = Color(0xFF5D4037), fontSize = 14.sp)
                }
                Icon(Icons.Default.SelfImprovement, null, tint = Color(0xFFBF360C), modifier = Modifier.size(48.dp))
            }
        }
    }
}

@Composable
fun GradientNavigationCard(title: String, subtitle: String, gradient: Brush, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().height(85.dp), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(2.dp)) {
        Box(modifier = Modifier.fillMaxSize().background(gradient).clickable { onClick() }.padding(horizontal = 20.dp), contentAlignment = Alignment.CenterStart) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column(Modifier.weight(1f)) {
                    Text(title, fontWeight = FontWeight.Bold, color = Color(0xFF263238))
                    Text(subtitle, fontSize = 13.sp, color = Color(0xFF455A64))
                }
                Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, null, tint = Color(0xFF455A64).copy(alpha = 0.5f), modifier = Modifier.size(16.dp))
            }
        }
    }
}

fun Context.findActivity(): Activity? {
    var ctx = this
    while (ctx is ContextWrapper) {
        if (ctx is Activity) return ctx
        ctx = ctx.baseContext
    }
    return null
}