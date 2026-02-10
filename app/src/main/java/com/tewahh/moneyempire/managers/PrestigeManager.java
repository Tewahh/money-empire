package com.tewahh.moneyempire.managers;

public class PrestigeManager {

    public static double getPrestigeMultiplier() {
        return 1 + (PlayerManager.getPrestige() * 0.5);
    }

    public static void prestigeReset() {
        PlayerManager.addMoney(-PlayerManager.getMoney());
        PlayerManager.levelUp();
    }
}
