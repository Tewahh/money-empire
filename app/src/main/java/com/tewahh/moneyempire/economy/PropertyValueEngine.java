package com.tewahh.moneyempire.economy;

import android.os.Handler;
import android.os.Looper;

import com.tewahh.moneyempire.managers.RealEstateManager;

public class PropertyValueEngine {

    private static boolean running = false;

    public static void start() {
        if (running) return;
        running = true;

        Handler handler = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                for (var property : RealEstateManager.properties) {
                    property.updateValue();
                }
                handler.postDelayed(this, 5000);
            }
        };
        handler.post(runnable);
    }
}
