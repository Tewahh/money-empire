package com.tewahh.moneyempire.core;

import android.os.Handler;
import android.os.Looper;
import com.tewahh.moneyempire.data.MarketRepository;
import com.tewahh.moneyempire.data.PlayerRepository;

public class GameEngine {

    private static final Handler handler =
            new Handler(Looper.getMainLooper());

    private static final Runnable loop = new Runnable() {
        @Override
        public void run() {

            MarketRepository.updatePrices();

            PlayerRepository.addMoney(
                    PlayerRepository.calculateIncome()
            );

            handler.postDelayed(this, 1000);
        }
    };

    public static void start() {
        handler.post(loop);
    }

    public static void stop() {
        handler.removeCallbacks(loop);
    }
}