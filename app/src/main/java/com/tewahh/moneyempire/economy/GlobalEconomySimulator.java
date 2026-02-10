package com.tewahh.moneyempire.economy;

import com.tewahh.moneyempire.ai.InvestorAI;
import com.tewahh.moneyempire.managers.StockMarketManager;
import com.tewahh.moneyempire.managers.CryptoManager;

public class GlobalEconomySimulator {

    public static void tick() {
        InvestorAI.simulate();
        // Market event multipliers
        StockMarketManager.applyGlobalEvent();
        CryptoManager.applyGlobalEvent();
    }
}
