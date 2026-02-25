package com.tewahh.moneyempire.data;

import java.util.HashMap;
import java.util.Map;

public class PlayerRepository {

    private static double money = 1_000_000;

    // itemId -> amount owned
    private static final Map<String, Integer> ownership = new HashMap<>();

    // ---------------- MONEY ----------------

    public static double getMoney() {
        return money;
    }

    public static void addMoney(double amount) {
        money += amount;
    }

    public static boolean spendMoney(double amount) {
        if (money < amount) return false;
        money -= amount;
        return true;
    }

    // ---------------- OWNERSHIP ----------------

    public static int getOwnedAmount(String itemId) {
        return ownership.getOrDefault(itemId, 0);
    }

    public static void addItem(String itemId, int amount) {
        int current = getOwnedAmount(itemId);
        ownership.put(itemId, current + amount);
    }

    public static void removeItem(String itemId, int amount) {
        int current = getOwnedAmount(itemId);
        int newAmount = Math.max(0, current - amount);
        ownership.put(itemId, newAmount);
    }

    // ---------------- INCOME ----------------

    public static double calculateIncome() {

        double income = 0;

        // Stocks (example fixed income per unit)
        for (var stock : MarketRepository.getStocks()) {
            int owned = getOwnedAmount(stock.getId());
            income += owned * 5;
        }

        // Real Estate income
        for (var real : MarketRepository.getRealEstate()) {
            int owned = getOwnedAmount(real.getId());
            income += owned * real.getIncomePerHour();
        }

        return income;
    }
}