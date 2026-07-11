package com.brahmanda

import android.Manifest
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.runtime.LaunchedEffect
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.brahmanda.ads.RewardedAdManager
import com.brahmanda.navigation.BrahmandaMainApp
import com.brahmanda.ui.theme.BrahmandaTheme
import com.brahmanda.ui.screens.donate.BillingHelper
import com.brahmanda.ui.screens.kalchakra.LocationFetcher
import com.brahmanda.ui.screens.kalchakra.LocationPrefs
import com.google.android.gms.ads.MobileAds
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private lateinit var billingHelper: BillingHelper

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        billingHelper = BillingHelper(this)

        if (!billingHelper.isAdsRemoved()) {
            CoroutineScope(Dispatchers.IO).launch {
                MobileAds.initialize(this@MainActivity) {
                    runOnUiThread {
                        RewardedAdManager.loadAd(this@MainActivity)
                    }
                }
            }
        }

        enableEdgeToEdge()

        setContent {
            BrahmandaTheme {
                val permissionsToRequest = mutableListOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    permissionsToRequest.add(Manifest.permission.POST_NOTIFICATIONS)
                }

                val permissionLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestMultiplePermissions()
                ) { permissions ->
                    val fineLocation = permissions[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
                    val coarseLocation = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] ?: false

                    if (fineLocation || coarseLocation) {
                        try {
                            LocationFetcher.fetch(this@MainActivity) { lat, lng, city ->
                                LocationPrefs.saveLocation(this@MainActivity, lat, lng, city)
                            }
                        } catch (e: Exception) {
                            Log.e("MainActivity", "Failed to fetch location", e)
                        }
                    }
                }

                LaunchedEffect(Unit) {
                    permissionLauncher.launch(permissionsToRequest.toTypedArray())
                }

                // Call the app without the parameter!
                BrahmandaMainApp()
            }
        }
    }
}