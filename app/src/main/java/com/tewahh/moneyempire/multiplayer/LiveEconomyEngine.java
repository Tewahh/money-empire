package com.moneyempire.app.multiplayer;

import com.moneyempire.app.managers.StockMarketManager;
import com.moneyempire.app.managers.CryptoManager;
import com.moneyempire.app.ai.InvestorAI;

public class LiveEconomyEngine {

    public static void tick() {
        // Simulate AI trades
        InvestorAI.simulate();

        // Apply corporate and player trades
        RealTimeMarketManager.fetchMarketUpdates();

        // Apply global events
        StockMarketManager.applyGlobalEvent();
        CryptoManager.applyGlobalEvent();
    }
}
