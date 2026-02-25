package com.tewahh.moneyempire.core;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class SaveManager {

    private static final FirebaseFirestore db =
            FirebaseFirestore.getInstance();

    private static final String COLLECTION = "players";

    // ================= SAVE MONEY =================

    public static void saveMoney(String playerId, double money) {

        DocumentReference doc =
                db.collection(COLLECTION).document(playerId);

        Map<String, Object> data = new HashMap<>();
        data.put("money", money);

        doc.set(data, com.google.firebase.firestore.SetOptions.merge());
    }

    // ================= LOAD MONEY =================

    public static void loadMoney(String playerId,
                                 OnMoneyLoadedListener listener) {

        db.collection(COLLECTION)
                .document(playerId)
                .get()
                .addOnSuccessListener(snapshot -> {

                    if (snapshot.exists() && snapshot.contains("money")) {
                        double money =
                                snapshot.getDouble("money");
                        listener.onLoaded(money);
                    } else {
                        listener.onLoaded(1_000_000); // default
                    }

                });
    }

    // ================= CALLBACK =================

    public interface OnMoneyLoadedListener {
        void onLoaded(double money);
    }
}