package com.tewahh.moneyempire.managers;

import android.content.Context;
import android.content.SharedPreferences;

public class DailyRewardManager {

    public static boolean canClaim(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("DailyRewards", Context.MODE_PRIVATE);
        long last = prefs.getLong("lastClaim", 0);
        return System.currentTimeMillis() - last > 86400000;
    }

    public static void claim(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("DailyRewards", Context.MODE_PRIVATE);
        prefs.edit().putLong("lastClaim", System.currentTimeMillis()).apply();
        PlayerManager.addMoney(5000);
    }
}
