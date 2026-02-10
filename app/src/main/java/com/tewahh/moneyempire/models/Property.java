package com.moneyempire.app.models;

public class Property {
    public String name;
    public double price;
    public double rentIncome;
    public boolean owned;

    public Property(String name, double price, double rentIncome) {
        this.name = name;
        this.price = price;
        this.rentIncome = rentIncome;
        this.owned = false;
    }

    public void updateValue() {
        double growth = price * (Math.random() * 0.02); // up to +2%
        price += growth;
    }
}
