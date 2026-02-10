package com.tewahh.moneyempire.managers;

import java.util.HashSet;
import java.util.Set;

public class AchievementManager {

    private static Set<String> unlocked = new HashSet<>();

    public static void unlock(String name) {
        unlocked.add(name);
    }

    public static boolean has(String name) {
        return unlocked.contains(name);
    }
}
