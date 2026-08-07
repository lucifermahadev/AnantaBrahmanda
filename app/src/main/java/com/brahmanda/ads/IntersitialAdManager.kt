package com.brahmanda.ads

import android.app.Activity
import android.content.Context
import android.util.Log
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

object InterstitialAdManager {

    private var interstitialAd: InterstitialAd? = null
    private var isAdLoading = false

    private const val TAG = "InterstitialAdManager"

    private const val AD_UNIT_ID = "ca-app-pub-9218012224365288/7640264945"

    fun loadAd(context: Context) {
        if (isAdLoading || interstitialAd != null) {
            return
        }

        isAdLoading = true

        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            context,
            AD_UNIT_ID,
            adRequest,
            object : InterstitialAdLoadCallback() {

                override fun onAdLoaded(ad: InterstitialAd) {
                    Log.d(TAG, "Interstitial loaded.")

                    interstitialAd = ad
                    isAdLoading = false

                    ad.fullScreenContentCallback = object : FullScreenContentCallback() {

                        override fun onAdDismissedFullScreenContent() {
                            Log.d(TAG, "Interstitial dismissed.")
                            interstitialAd = null
                            loadAd(context)
                        }

                        override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                            Log.e(TAG, "Failed to show: ${adError.message}")
                            interstitialAd = null
                            loadAd(context)
                        }

                        override fun onAdShowedFullScreenContent() {
                            interstitialAd = null
                        }
                    }
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    Log.e(TAG, "Failed to load: ${loadAdError.message}")
                    interstitialAd = null
                    isAdLoading = false
                }
            }
        )
    }

    fun showAd(activity: Activity, onAdClosed: () -> Unit) {

        Log.d(TAG, "showAd() called")

        if (interstitialAd != null) {

            Log.d(TAG, "Showing interstitial")

            interstitialAd?.fullScreenContentCallback =
                object : FullScreenContentCallback() {

                    override fun onAdShowedFullScreenContent() {
                        Log.d(TAG, "Ad showed")
                        interstitialAd = null
                    }

                    override fun onAdDismissedFullScreenContent() {
                        Log.d(TAG, "Ad dismissed")
                        loadAd(activity)
                        onAdClosed()
                    }

                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        Log.e(TAG, "Show failed: ${adError.message}")
                        loadAd(activity)
                        onAdClosed()
                    }
                }

            interstitialAd?.show(activity)

        } else {

            Log.d(TAG, "Ad not loaded yet")

            loadAd(activity)

            // Continue without blocking
            onAdClosed()
        }
    }
}