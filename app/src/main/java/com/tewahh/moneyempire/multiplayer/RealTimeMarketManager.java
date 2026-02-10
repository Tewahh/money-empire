package com.tewahh.moneyempire.multiplayer;

import com.google.firebase.firestore.FirebaseFirestore;
import com.tewahh.moneyempire.managers.StockMarketManager;
import com.tewahh.moneyempire.managers.CryptoManager;

public class RealTimeMarketManager {

    private static FirebaseFirestore db = FirebaseFirestore.getInstance();

    public static void syncTrade(String asset, double amount, boolean buy) {
        db.collection("global_market").document(asset)
            .update("demand", buy ? amount : -amount);
    }

    public static void fetchMarketUpdates() {
        db.collection("global_market").addSnapshotListener((snap, err) -> {
            if (snap != null) {
                snap.getDocuments().forEach(doc -> {
                    String asset = doc.getId();
                    double newPrice = doc.getDouble("price");
                    // Update local price for stocks/crypto
                    StockMarketManager.updatePrice(asset, newPrice);
                    CryptoManager.updatePrice(asset, newPrice);
                });
            }
        });
    }
}
