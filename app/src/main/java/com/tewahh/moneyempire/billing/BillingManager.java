package com.tewahh.moneyempire.billing;

import android.app.Activity;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.PendingPurchasesParams;

public class BillingManager {

    private BillingClient billingClient;

    public BillingManager(Activity activity) {
        billingClient = BillingClient.newBuilder(activity)
                .setListener((billingResult, purchases) -> {
                    // Handle purchase updates here
                })
                .enablePendingPurchases(
                        PendingPurchasesParams.newBuilder()
                                .enableOneTimeProducts() // Required for one-time purchases
                                //.enableSubscriptions() // Uncomment if you sell subscriptions
                                .build()
                )
                .build();
    }

    public void connect() {
        billingClient.startConnection(new BillingClientStateListener() {
            @Override
            public void onBillingSetupFinished(BillingResult result) {
                // Billing ready
            }

            @Override
            public void onBillingServiceDisconnected() {
                // Retry connection
            }
        });
    }
}
