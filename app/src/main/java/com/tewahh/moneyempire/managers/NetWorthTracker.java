package com.tewahh.moneyempire.managers;

import java.util.ArrayList;
import java.util.List;

public class NetWorthTracker {

    public static List<Double> history = new ArrayList<>();

    public static void record() {
        history.add(PlayerManager.getNetWorth());
    }
}
// Call this every 10 seconds in MainActivity.
