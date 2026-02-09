package com.tewahh.moneyempire.managers;

import android.content.Context;
import android.content.SharedPreferences;

public class PlayerManager {

    private static double money = 1000;

    public static void load(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("PlayerData", Context.MODE_PRIVATE);
        money = Double.longBitsToDouble(prefs.getLong("money", Double.doubleToLongBits(1000)));
    }

    public static void save(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("PlayerData", Context.MODE_PRIVATE);
        prefs.edit().putLong("money", Double.doubleToLongBits(money)).apply();
    }

    public static double getMoney() {
        return money;
    }

    public static void addMoney(double amount) {
        money += amount;
    }

    public static boolean spendMoney(double amount) {
        if (money >= amount) {
            money -= amount;
            return true;
        }
        return false;
    }
}
