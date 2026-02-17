package com.tewahh.moneyempire.models;

public class Crypto {
    public String name;
    public double price;
    public double volatility;
    public double ownedAmount;

    public Crypto(String name, double price, double volatility) {
        this.name = name;
        this.price = price;
        this.volatility = volatility;
        this.ownedAmount = 0;
    }

    public void updatePrice() {
        double change = (Math.random() * volatility * 2) - volatility;
        price += change;
        if (price < 0.01) price = 0.01;
    }
}
