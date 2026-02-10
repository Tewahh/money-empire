package com.moneyempire.app.economy;

import com.moneyempire.app.ai.InvestorAI;
import com.moneyempire.app.managers.StockMarketManager;
import com.moneyempire.app.managers.CryptoManager;

public class GlobalEconomySimulator {

    public static void tick() {
        InvestorAI.simulate();
        // Market event multipliers
        StockMarketManager.applyGlobalEvent();
        CryptoManager.applyGlobalEvent();
    }
}
