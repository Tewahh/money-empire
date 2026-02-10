package com.tewahh.moneyempire.firebase;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.tewahh.moneyempire.managers.PlayerManager;

public class LeaderboardManager {

    public static void submitScore() {
        DatabaseReference ref = FirebaseDatabase.getInstance()
            .getReference("leaderboard");

        ref.child("player_" + System.currentTimeMillis())
           .setValue(PlayerManager.getNetWorth());
    }
}
