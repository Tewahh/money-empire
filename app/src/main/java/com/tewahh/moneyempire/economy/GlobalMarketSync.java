package com.moneyempire.app.economy;

public class GlobalMarketSync {

    public static void syncStock(String stock, double tradeVolume) {
        FirebaseFirestore.getInstance()
            .collection("global_market")
            .document(stock)
            .update("demand", tradeVolume);
    }
}
