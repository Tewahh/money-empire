package com.tewahh.moneyempire.models;

public class Property {
    public String name;
    public double price;
    public int level; // number of units owned
    public double incomePerSecond;
    public boolean owned;
    public double rentIncome;

    public Property(String name, double price, double incomePerSecond) {
        this.name = name;
        this.price = price;
        this.incomePerSecond = incomePerSecond;
        this.level = 0;
        this.owned = false;
        this.rentIncome = incomePerSecond;
    }


    public double getUpgradeCost() {
        return price * Math.pow(1.7, level);
    }

    public double getIncome() {
        return incomePerSecond * level;
    }

    public void updateValue() {
        double growth = price * (Math.random() * 0.02); // up to +2%
        price += growth;
    }
}

