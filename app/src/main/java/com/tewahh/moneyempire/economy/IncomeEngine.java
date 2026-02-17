package com.tewahh.moneyempire.economy;

import android.os.Handler;
import android.os.Looper;

import com.tewahh.moneyempire.managers.PlayerManager;
import com.tewahh.moneyempire.managers.BusinessManager;
import com.tewahh.moneyempire.managers.RealEstateManager;
import com.tewahh.moneyempire.managers.PrestigeManager;

public class IncomeEngine {

    private static double incomePerSecond = 5;
    private static boolean running = false;

    public static void start() {
        if (running) return;
        running = true;

        Handler handler = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                PlayerManager.addMoney(incomePerSecond);
                handler.postDelayed(this, 1000);
            }
        };
        handler.post(runnable);
    }

    public static void increaseIncome(double amount) {
        incomePerSecond += amount;
    }



public static double getIncomePerSecond() {
    return (incomePerSecond 
        + BusinessManager.getTotalIncome()
        + RealEstateManager.getTotalRentIncome())
        * PrestigeManager.getPrestigeMultiplier();
}



}
