package com.tewahh.moneyempire.economy;

import android.os.Handler;
import android.os.Looper;
import com.tewahh.moneyempire.managers.CryptoManager;

public class CryptoEngine {

    private static boolean running = false;

    public static void start() {
        if (running) return;
        running = true;

        Handler handler = new Handler(Looper.getMainLooper());
        Runnable r = new Runnable() {
            @Override
            public void run() {
                CryptoManager.updateMarket();
                handler.postDelayed(this, 1500);
            }
        };
        handler.post(r);
    }
}
