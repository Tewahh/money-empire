package com.moneyempire.app.ads;

import android.app.Activity;
import com.google.android.gms.ads.rewarded.*;

public class RewardAdManager {

    private RewardedAd rewardedAd;

    public void load(Activity activity) {
        RewardedAd.load(activity, "YOUR_AD_UNIT_ID",
            new AdRequest.Builder().build(),
            new RewardedAdLoadCallback() {});
    }
}
