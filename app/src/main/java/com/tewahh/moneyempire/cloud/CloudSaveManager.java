package com.tewahh.moneyempire.cloud;

import com.google.firebase.firestore.FirebaseFirestore;
import com.tewahh.moneyempire.managers.PlayerManager;

import java.util.HashMap;
import java.util.Map;

public class CloudSaveManager {

    public static void save(String userId) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        Map<String, Object> data = new HashMap<>();
        data.put("money", PlayerManager.getMoney());
        data.put("level", PlayerManager.getLevel());
        data.put("prestige", PlayerManager.getPrestige());

        db.collection("players").document(userId).set(data);
    }
}
