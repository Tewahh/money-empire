package com.tewahh.moneyempire.events;

public class LiveEventManager {
    public static double getMultiplier() {
        return Math.random() < 0.2 ? 2.0 : 1.0;
    }
}
