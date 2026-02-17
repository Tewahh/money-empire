package com.tewahh.moneyempire.economy;

import com.tewahh.moneyempire.managers.CryptoManager;
import com.tewahh.moneyempire.managers.StockMarketManager;

public class MarketEventEngine {

    public static void triggerRandomEvent() {
        if (Math.random() < 0.1) {
            for (var stock : StockMarketManager.stocks)
                stock.price *= (Math.random() < 0.5 ? 0.7 : 1.3);

            for (var crypto : CryptoManager.cryptos)
                crypto.price *= (Math.random() < 0.5 ? 0.5 : 1.5);
        }
    }
}
