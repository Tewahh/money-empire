package com.tewahh.moneyempire.security;

public class CheatDetector {

    public static boolean suspicious(double earned, double expected) {
        return earned > expected * 10;
    }
}
