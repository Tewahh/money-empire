package com.tewahh.moneyempire.economy;

import com.google.firebase.firestore.FirebaseFirestore;

public class GlobalMarketSync {

    public static void syncStock(String stock, double tradeVolume) {
        FirebaseFirestore.getInstance()
            .collection("global_market")
            .document(stock)
            .update("demand", tradeVolume);
    }
}
