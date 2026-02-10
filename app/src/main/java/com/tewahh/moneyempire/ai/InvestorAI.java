package com.tewahh.moneyempire.ai;

import com.tewahh.moneyempire.managers.StockMarketManager;

public class InvestorAI {

    public static void simulate() {
        for (var stock : StockMarketManager.stocks) {
            if (Math.random() < 0.4) {
                double action = Math.random() * 10;
                stock.price += (Math.random() < 0.5 ? -1 : 1) * action;
            }
        }
    }
}
