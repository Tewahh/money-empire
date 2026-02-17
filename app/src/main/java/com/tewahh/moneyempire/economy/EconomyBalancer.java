package com.tewahh.moneyempire.economy;

import com.tewahh.moneyempire.managers.PlayerManager;

public class EconomyBalancer {

    public static double scale(double base) {
        return base * (1 + PlayerManager.getLevel() * 0.1);
    }
}
