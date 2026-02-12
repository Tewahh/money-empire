package com.tewahh.moneyempire.models;

public class Stock {
    public String name;
    public double price;
    public double volatility;
    public int ownedShares;
    public double lastPrice;

    public Stock(String name, double price, double volatility) {
        this.name = name;
        this.price = price;
        this.volatility = volatility;
        this.ownedShares = 0;
        this.lastPrice = price;
    }

    public void updatePrice() {
        lastPrice = price;

        double change = (Math.random() * volatility * 2) - volatility;
        price += change;

        if (price < 1) price = 1;
    }

}
