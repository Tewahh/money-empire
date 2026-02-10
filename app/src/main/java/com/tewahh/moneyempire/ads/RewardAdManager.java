package com.tewahh.moneyempire.ads;

import android.app.Activity;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.*;

public class RewardAdManager {

    private RewardedAd rewardedAd;

    public void load(Activity activity) {
        RewardedAd.load(activity, "ca-app-pub-3940256099942544~3347511713",
            new AdRequest.Builder().build(),
            new RewardedAdLoadCallback() {});
    }
}
