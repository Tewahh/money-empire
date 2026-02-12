package com.tewahh.moneyempire.models;

public class Business {
    public String name;
    public double baseCost;
    public double incomePerSecond;
    public int level;
    public String category;

    public Business(String name, double baseCost,
                    double incomePerSecond, String category) {

        this.name = name;
        this.baseCost = baseCost;
        this.incomePerSecond = incomePerSecond;
        this.category = category;
        this.level = 0;
    }


    public double getUpgradeCost() {
    return baseCost * Math.pow(1.7, level);
}


    public double getIncome() {
        return incomePerSecond * level;
    }
}
