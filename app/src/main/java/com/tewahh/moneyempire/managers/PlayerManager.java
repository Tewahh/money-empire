package com.tewahh.moneyempire.managers;

import android.content.Context;
import android.content.SharedPreferences;

import com.tewahh.moneyempire.managers.StockMarketManager;
import com.tewahh.moneyempire.managers.RealEstateManager;


public class PlayerManager {

    private static double money = 1000;

    private static int level = 1;
    private static int prestige = 0;

    public static void load(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("PlayerData", Context.MODE_PRIVATE);
        money = Double.longBitsToDouble(prefs.getLong("money", Double.doubleToLongBits(1000)));
        level = prefs.getInt("level", 1);
        prestige = prefs.getInt("prestige", 0);
    }

    public static void save(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("PlayerData", Context.MODE_PRIVATE);
        prefs.edit()
                .putLong("money", Double.doubleToLongBits(money))
                .putInt("level", level)
                .putInt("prestige", prestige)
                .apply();
    }

    public static int getPrestige() { 
        return prestige; 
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

    public static double getNetWorth() {
        double total = money;

        for (var stock : StockMarketManager.stocks) {
            total += stock.ownedShares * stock.price;
        }

        for (var property : RealEstateManager.properties) {
            if (property.owned) total += property.price;
        }

        return total;
    }

    public static void levelUp() {
        level++;
    }

    public static int getLevel() {
        return level;
    }


}
