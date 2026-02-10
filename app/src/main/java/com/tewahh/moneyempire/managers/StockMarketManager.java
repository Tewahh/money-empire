package com.tewahh.moneyempire.managers;

import com.tewahh.moneyempire.models.Business;
import com.tewahh.moneyempire.models.Stock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StockMarketManager {

    private static double marketMultiplier = 1.0;
    private static final Map<String, Double> prices = new HashMap<>();

    public static List<Stock> stocks = new ArrayList<>();

    public static void init() {
        stocks.add(new Stock("TechCorp", 100, 5));
        stocks.add(new Stock("CryptoX", 250, 15));
        stocks.add(new Stock("GreenEnergy", 80, 3));
        stocks.add(new Stock("MegaBank", 300, 7));
        stocks.add(new Stock("AI Labs", 500, 20));
    }

    public static void updateMarket() {
        for (Stock s : stocks) {
            s.updatePrice();
        }
    }
    public static void applyGlobalEvent() {
        // Example global event logic
        double eventMultiplier = 0.9 + Math.random() * 0.3; // 0.9 → 1.2
        marketMultiplier *= eventMultiplier;
    }

    public static void updatePrice(String asset, double newPrice) {
        prices.put(asset, newPrice);
    }

    public static double getPrice(String asset) {
        return prices.getOrDefault(asset, 0.0);
    }

    private static List<Business> businesses = new ArrayList<>();

    public static List<Business> getBusinesses() {
        return businesses;
    }

}
