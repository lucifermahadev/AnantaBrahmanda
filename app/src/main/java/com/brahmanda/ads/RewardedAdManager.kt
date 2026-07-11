package com.brahmanda.ads

import android.app.Activity
import android.content.Context
import android.util.Log
import com.brahmanda.ui.screens.donate.BillingHelper
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

object RewardedAdManager {

    private var rewardedAd: RewardedAd? = null
    private var isAdLoading = false
    private const val TAG = "RewardedAdManager"

    private const val AD_UNIT_ID = "ca-app-pub-9218012224365288/7451550302"

    fun loadAd(context: Context) {
        val billingHelper = BillingHelper(context)
        if (billingHelper.isAdsRemoved()) {
            return
        }

        if (isAdLoading || rewardedAd != null) {
            return
        }

        isAdLoading = true
        val adRequest = AdRequest.Builder().build()

        RewardedAd.load(context, AD_UNIT_ID, adRequest, object : RewardedAdLoadCallback() {
            override fun onAdFailedToLoad(adError: LoadAdError) {
                Log.e(TAG, "Ad failed to load: ${adError.message}")
                rewardedAd = null
                isAdLoading = false
            }

            override fun onAdLoaded(ad: RewardedAd) {
                Log.d(TAG, "Ad was loaded.")
                rewardedAd = ad
                isAdLoading = false

                ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                    override fun onAdDismissedFullScreenContent() {
                        Log.d(TAG, "Ad dismissed.")
                        rewardedAd = null
                        loadAd(context)
                    }

                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        Log.e(TAG, "Ad failed to show.")
                        rewardedAd = null
                    }
                }
            }
        })
    }

    fun showAd(activity: Activity, onRewardEarned: () -> Unit) {
        val billingHelper = BillingHelper(activity)
        if (billingHelper.isAdsRemoved()) {
            onRewardEarned()
            return
        }

        if (rewardedAd != null) {
            rewardedAd?.show(activity) { rewardItem ->
                Log.d(TAG, "User earned the reward: ${rewardItem.amount} ${rewardItem.type}")
                onRewardEarned()
            }
        } else {
            Log.d(TAG, "The ad wasn't ready yet. Proceeding anyway.")
            onRewardEarned()
            loadAd(activity)
        }
    }
}