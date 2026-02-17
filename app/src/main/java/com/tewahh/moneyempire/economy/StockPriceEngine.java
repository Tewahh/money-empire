package com.tewahh.moneyempire.economy;

import android.os.Handler;
import android.os.Looper;

import com.tewahh.moneyempire.managers.StockMarketManager;

public class StockPriceEngine {

    private static boolean running = false;

    public static void start() {
        if (running) return;
        running = true;

        Handler handler = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                StockMarketManager.updateMarket();
                handler.postDelayed(this, 2000);
            }
        };
        handler.post(runnable);
    }
}
