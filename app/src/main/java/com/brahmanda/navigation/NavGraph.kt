package com.brahmanda.navigation

import android.app.Activity
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth

import com.brahmanda.ui.screens.auth.LoginScreen
import com.brahmanda.ui.screens.auth.SignUpScreen
import com.brahmanda.ui.screens.home.HomeScreen
import com.brahmanda.ui.screens.AboutScreen
import com.brahmanda.ui.screens.PrivacyTermsScreen
import com.brahmanda.ui.screens.creator.BrahmaDevScreen
import com.brahmanda.ui.screens.creator.CreationScreen
import com.brahmanda.ui.screens.deities.GodScreen
import com.brahmanda.ui.screens.deities.ShivDevScreen
import com.brahmanda.ui.screens.deities.VishnuDevScreen
import com.brahmanda.ui.screens.deities.WorshipScreen
import com.brahmanda.ui.screens.destruction.MahapralayaScreen
import com.brahmanda.ui.screens.dhyan.DhyanScreen
import com.brahmanda.ui.screens.eternalgod.EternalGodScreen
import com.brahmanda.ui.screens.genealogy.GenealogyScreen
import com.brahmanda.ui.screens.hell.NarakScreen
import com.brahmanda.ui.screens.hindicounting.HindiCountingScreen
import com.brahmanda.ui.screens.kalpa.KalpaScreen
import com.brahmanda.ui.screens.loka.LokaScreen
import com.brahmanda.ui.screens.mantra.MantraRepository.MantraScreen
import com.brahmanda.ui.screens.manvantara.ManvantaraScreen
import com.brahmanda.ui.screens.patal.PatalLokaScreen
import com.brahmanda.ui.screens.quiz.QuizScreen
import com.brahmanda.ui.screens.books.SanatanBooksScreen
import com.brahmanda.ui.screens.kalchakra.KalaChakraScreen
import com.brahmanda.ui.screens.star.StarScreen
import com.brahmanda.ui.screens.donate.DonateScreen
import com.brahmanda.ui.screens.donate.BillingHelper
import com.brahmanda.ui.screens.swargloka.SwargaMainScreen

enum class AppRoute(val route: String) {
    AUTH("auth_screen"),
    SIGN_UP("signup_screen"),
    HOME("home_screen"),
    ABOUT("about_screen"),
    PRIVACY("privacy_screen"),
    KALCHAKRA("kalchakra_screen"),
    QUIZ("quiz_screen"),
    DHYAN("dhyan_screen"),
    SANATAN_BOOKS("sanatan_books_screen"),
    GOD_SCREEN("god_screen"),
    BRAHMA_DEV("brahma_dev_screen"),
    VISHNU_DEV("vishnu_dev_screen"),
    SHIV_DEV("shiv_dev_screen"),
    DEVA_SUR_DANAVA("deva_sur_danava_screen"),
    STAR_SCREEN("star_screen"),
    HINDI_COUNTING("hindi_counting_screen"),
    KALPA("kalpa_screen"),
    LOKA("loka_screen"),
    SWARGA_LOKA("swarga_loka_screen"),
    NARAKA_LOKA("naraka_loka_screen"),
    PATAL_LOKA("patal_loka_screen"),
    MANVANTARA("manvantara_screen"),
    CREATION("creation_screen"),
    DESTRUCTION("destruction_screen"),
    WORSHIP("worship_screen"),
    MANTRA("mantra_screen"),
    ETERNAL_GOD("eternal_god_screen"),
    DONATE("donate_screen")
}

data class BottomNavItem(val title: String, val icon: ImageVector, val route: String)

val bottomNavItems = listOf(
    BottomNavItem("Home", Icons.Default.Home, AppRoute.HOME.route),
    BottomNavItem("Kalchakra", Icons.Default.AutoAwesome, AppRoute.KALCHAKRA.route),
    BottomNavItem("Donate", Icons.Default.Favorite, AppRoute.DONATE.route)
)

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun BrahmandaMainApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in bottomNavItems.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BrahmandaBottomBar(navController = navController, currentRoute = currentRoute)
            }
        }
    ) { paddingValues ->
        AppNavGraph(navController = navController, modifier = Modifier.padding(paddingValues))
    }
}

@Composable
fun BrahmandaBottomBar(navController: NavController, currentRoute: String?) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {
        bottomNavItems.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title, fontSize = 10.sp, fontWeight = FontWeight.Bold) },
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    val startDestination = if (FirebaseAuth.getInstance().currentUser != null) {
        AppRoute.HOME.route
    } else {
        AppRoute.AUTH.route
    }

    NavHost(navController = navController, startDestination = startDestination, modifier = modifier) {
        composable(AppRoute.AUTH.route) {
            LoginScreen(
                onLoginSuccess = { navController.navigate(AppRoute.HOME.route) { popUpTo(0) } },
                onNavigateToSignUp = { navController.navigate(AppRoute.SIGN_UP.route) }
            )
        }
        composable(AppRoute.SIGN_UP.route) {
            SignUpScreen(
                onSignUpSuccess = { navController.navigate(AppRoute.HOME.route) { popUpTo(0) } },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }
        composable(AppRoute.HOME.route) { HomeScreen(navController) }
        composable(AppRoute.KALCHAKRA.route) { KalaChakraScreen(navController) }

        composable(AppRoute.DONATE.route) {
            val context = LocalContext.current
            val activity = context as Activity
            val billingHelper = remember { BillingHelper(context) }
            DonateScreen(activity = activity, billingHelper = billingHelper)
        }

        composable(AppRoute.ABOUT.route) { AboutScreen(navController) }
        composable(AppRoute.PRIVACY.route) { PrivacyTermsScreen(navController) }
        composable(AppRoute.SANATAN_BOOKS.route) { SanatanBooksScreen() }
        composable(AppRoute.QUIZ.route) { QuizScreen() }
        composable(AppRoute.DHYAN.route) { DhyanScreen(onBack = { navController.popBackStack() }) }
        composable(AppRoute.STAR_SCREEN.route) { StarScreen().Content() }
        composable(AppRoute.HINDI_COUNTING.route) { HindiCountingScreen(onBackPress = { navController.popBackStack() }) }
        composable(AppRoute.WORSHIP.route) { WorshipScreen(onBackClick = { navController.popBackStack() }) }
        composable(AppRoute.MANTRA.route) { MantraScreen() }
        composable(AppRoute.ETERNAL_GOD.route) { EternalGodScreen(navController) }
        composable(AppRoute.GOD_SCREEN.route) { GodScreen(navController) }
        composable(AppRoute.BRAHMA_DEV.route) { BrahmaDevScreen() }
        composable(AppRoute.VISHNU_DEV.route) { VishnuDevScreen() }
        composable(AppRoute.SHIV_DEV.route) { ShivDevScreen() }
        composable(AppRoute.DEVA_SUR_DANAVA.route) { GenealogyScreen() }
        composable(AppRoute.KALPA.route) { KalpaScreen() }
        composable(AppRoute.LOKA.route) { LokaScreen(onBackPress = { navController.popBackStack() }) }
        composable(AppRoute.SWARGA_LOKA.route) { SwargaMainScreen(navController) }

        composable(AppRoute.MANVANTARA.route) { ManvantaraScreen() }
        composable(AppRoute.PATAL_LOKA.route) { PatalLokaScreen() }
        composable(AppRoute.NARAKA_LOKA.route) { NarakScreen() }
        composable(AppRoute.CREATION.route) { CreationScreen(onBackPress = { navController.popBackStack() }) }
        composable(AppRoute.DESTRUCTION.route) { MahapralayaScreen(onBackPress = { navController.popBackStack() }) }
    }
}