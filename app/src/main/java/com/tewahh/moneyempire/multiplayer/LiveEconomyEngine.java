package com.tewahh.moneyempire.multiplayer;

import com.tewahh.moneyempire.managers.StockMarketManager;
import com.tewahh.moneyempire.managers.CryptoManager;
import com.tewahh.moneyempire.ai.InvestorAI;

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
