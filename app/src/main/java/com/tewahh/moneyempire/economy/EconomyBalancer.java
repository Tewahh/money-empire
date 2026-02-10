package com.moneyempire.app.economy;

import com.moneyempire.app.managers.PlayerManager;

public class EconomyBalancer {

    public static double scale(double base) {
        return base * (1 + PlayerManager.getLevel() * 0.1);
    }
}
