package com.tewahh.moneyempire.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tewahh.moneyempire.domain.model.Stock;
import com.tewahh.moneyempire.domain.model.Crypto;
import com.tewahh.moneyempire.domain.model.RealEstate;
import com.tewahh.moneyempire.R;

import java.lang.reflect.Type;
import java.util.*;

public class GameManager {

    private static final String PREF_NAME = "money_empire_save";
    private static final Gson gson = new Gson();

    // ---------------- PLAYER DATA ----------------

    private static double playerMoney = 1_000_000;

    // Ownership maps
    private static Map<String, Integer> ownedStocks = new HashMap<>();
    private static Map<String, Integer> ownedCrypto = new HashMap<>();
    private static Map<String, Integer> ownedRealEstate = new HashMap<>();

    // ---------------- MARKET DATA ----------------

    private static List<Stock> marketStocks = new ArrayList<>();
    private static List<Crypto> marketCrypto = new ArrayList<>();
    private static List<RealEstate> marketRealEstate = new ArrayList<>();

    // ---------------- INITIALIZE ----------------

    public static void initialize() {

        if (!marketStocks.isEmpty()) return;

        // STOCKS
        marketStocks.add(new Stock(
                "apple",
                "Apple",
                2000,
                0,
                10000,
                R.drawable.stock_apple
        ));

        marketStocks.add(new Stock("google", "Google",2800,0,10000,R.drawable.stock_google));
        marketStocks.add(new Stock("amazon","Amazon",3400,0,10000, R.drawable.stock_amazon));
        marketStocks.add(new Stock("tesla", "Tesla", 700, 0, 10000, R.drawable.stock_tesla));

        // CRYPTO
        marketCrypto.add(new Crypto("btc", "Bitcoin", 45000, 0, R.drawable.crypto_bitcoin));
        marketCrypto.add(new Crypto("eth", "Ethereum", 2500, 0, R.drawable.crypto_ethereum));
        marketCrypto.add(new Crypto("doge", "Dogecoin", 0.08, 0, R.drawable.crypto_dogecoin));

        // REAL ESTATE
        marketRealEstate.add(new RealEstate("apt_01", "Apartment", 500000, 0, 10000, R.drawable.realestate_apartment));
        marketRealEstate.add(new RealEstate("apt_02", "Beach House", 1200000, 0, 5000, R.drawable.realestate_beachhouse));

        syncOwnership();
    }

    // ---------------- MONEY ----------------

    public static double getMoney() {
        return playerMoney;
    }

    public static boolean spendMoney(double amount) {
        if (playerMoney < amount) return false;
        playerMoney -= amount;
        return true;
    }

    public static void addMoney(double amount) {
        playerMoney += amount;
    }

    // ---------------- UNIVERSAL BUY SYSTEM ----------------

    private static boolean buyItem(String name, double price, Map<String, Integer> map) {

        if (!spendMoney(price)) return false;

        int owned = map.getOrDefault(name, 0) + 1;
        map.put(name, owned);

        return true;
    }

    // ---------------- BUY METHODS ----------------

    public static boolean buyStock(Stock stock) {

        boolean success = buyItem(
                stock.getName(),
                stock.getPricePerUnit(),
                ownedStocks
        );

        if (success) {
            stock.setAmountOwned(
                    ownedStocks.get(stock.getName())
            );
        }

        return success;
    }

    public static boolean buyCrypto(Crypto crypto, int amount) {

        double cost = crypto.getPricePerUnit() * amount;
        if (!spendMoney(cost)) return false;

        int owned = ownedCrypto.getOrDefault(crypto.getName(), 0) + amount;
        ownedCrypto.put(crypto.getName(), owned);

        crypto.setAmountOwned(owned);

        return true;
    }

    public static boolean buyRealEstate(RealEstate property) {

        boolean success = buyItem(
                property.getName(),
                property.getPricePerUnit(),
                ownedRealEstate
        );

        if (success) {
            property.setAmountOwned(
                    ownedRealEstate.get(property.getName())
            );
        }

        return success;
    }

    // ---------------- OWNERSHIP SYNC ----------------

    public static void syncOwnership() {

        for (Stock stock : marketStocks) {
            stock.setAmountOwned(
                    ownedStocks.getOrDefault(stock.getName(), 0)
            );
        }

        for (Crypto crypto : marketCrypto) {
            crypto.setAmountOwned(
                    ownedCrypto.getOrDefault(crypto.getName(), 0)
            );
        }

        for (RealEstate property : marketRealEstate) {
            property.setAmountOwned(
                    ownedRealEstate.getOrDefault(property.getName(), 0)
            );
        }
    }

    // ---------------- INCOME SYSTEM ----------------

    public static double calculateTotalIncome() {

        double income = 0;

        for (Stock stock : marketStocks) {
            income += stock.getAmountOwned() * 5; // passive stock income
        }

        for (RealEstate property : marketRealEstate) {
            income += property.getAmountOwned() * property.getMonthlyIncome();
        }

        return income;
    }

    // ---------------- GETTERS ----------------

    public static List<Stock> getMarketStocks() {
        return marketStocks;
    }

    public static List<Crypto> getMarketCrypto() {
        return marketCrypto;
    }

    public static List<RealEstate> getMarketRealEstate() {
        return marketRealEstate;
    }

    // ---------------- SAVE ----------------

    public static void save(Context context) {

        SharedPreferences prefs =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        SharedPreferences.Editor editor = prefs.edit();

        editor.putFloat("money", (float) playerMoney);
        editor.putString("ownedStocks", gson.toJson(ownedStocks));
        editor.putString("ownedCrypto", gson.toJson(ownedCrypto));
        editor.putString("ownedRealEstate", gson.toJson(ownedRealEstate));

        editor.apply();
    }

    // ---------------- LOAD ----------------

    public static void load(Context context) {

        SharedPreferences prefs =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        playerMoney = prefs.getFloat("money", 1_000_000);

        Type mapType = new TypeToken<HashMap<String, Integer>>(){}.getType();

        Map<String, Integer> stocks =
                gson.fromJson(prefs.getString("ownedStocks", null), mapType);

        Map<String, Integer> crypto =
                gson.fromJson(prefs.getString("ownedCrypto", null), mapType);

        Map<String, Integer> real =
                gson.fromJson(prefs.getString("ownedRealEstate", null), mapType);

        if (stocks != null) ownedStocks = stocks;
        if (crypto != null) ownedCrypto = crypto;
        if (real != null) ownedRealEstate = real;

        syncOwnership();
    }
}