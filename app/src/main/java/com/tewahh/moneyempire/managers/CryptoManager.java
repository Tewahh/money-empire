package com.tewahh.moneyempire.managers;

import com.tewahh.moneyempire.models.Crypto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CryptoManager {

    private static final Map<String, Double> prices = new HashMap<>();

    public static List<Crypto> cryptos = new ArrayList<>();

    public static void init() {
        cryptos.add(new Crypto("Bitcoin", 30000, 1000));
        cryptos.add(new Crypto("Ethereum", 2000, 200));
        cryptos.add(new Crypto("DogeCoin", 0.15, 0.05));
        cryptos.add(new Crypto("Solana", 45, 10));
    }

    public static void updateMarket() {
        for (Crypto c : cryptos) c.updatePrice();
    }


    private static double volatilityMultiplier = 1.0;

    public static void applyGlobalEvent() {
        // Crypto is more volatile than stocks
        double eventMultiplier = 0.7 + Math.random() * 0.6; // 0.7 → 1.3
        volatilityMultiplier *= eventMultiplier;
    }

    public static double applyVolatility(double baseChange) {
        return baseChange * volatilityMultiplier;
    }

    public static void updatePrice(String asset, double newPrice) {
        prices.put(asset, newPrice);
    }

    public static double getPrice(String asset) {
        return prices.getOrDefault(asset, 0.0);
    }

}
