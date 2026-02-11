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

    public static void initStocks() {

        if (!stocks.isEmpty()) return;

        stocks.add(new Stock("Renault", 120, 5));
        stocks.add(new Stock("Toyota", 180, 5));
        stocks.add(new Stock("Mercedes-Benz", 250, 5));
        stocks.add(new Stock("BMW", 220, 5));
        stocks.add(new Stock("Ford", 90, 5));
        stocks.add(new Stock("Volkswagen", 150, 5));

        stocks.add(new Stock("Netflix", 400, 5));
        stocks.add(new Stock("McDonald's", 320, 5));
        stocks.add(new Stock("NVIDIA", 600, 5));
        stocks.add(new Stock("Amazon", 550, 5));
        stocks.add(new Stock("Intel", 210, 5));
        stocks.add(new Stock("Nike", 280, 5));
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

    public static List<Stock> getStocks() {
        initStocks();
        return stocks;
    }

}
