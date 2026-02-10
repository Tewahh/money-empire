package com.moneyempire.app.billing;

import android.app.Activity;
import com.android.billingclient.api.*;

public class BillingManager {

    private BillingClient billingClient;

    public BillingManager(Activity activity) {
        billingClient = BillingClient.newBuilder(activity)
            .enablePendingPurchases()
            .setListener((billingResult, purchases) -> {})
            .build();
    }

    public void connect() {
        billingClient.startConnection(new BillingClientStateListener() {
            public void onBillingSetupFinished(BillingResult result) {}
            public void onBillingServiceDisconnected() {}
        });
    }
}
