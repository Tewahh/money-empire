package com.tewahh.moneyempire.models;

public class Business {
    public String name;
    public double baseCost;
    public double incomePerSecond;
    public int level;

    public Business(String name, double baseCost, double incomePerSecond) {
        this.name = name;
        this.baseCost = baseCost;
        this.incomePerSecond = incomePerSecond;
        this.level = 0;
    }

    public double getUpgradeCost() {
        return baseCost * Math.pow(1.5, level);
    }

    public double getIncome() {
        return incomePerSecond * level;
    }
}
