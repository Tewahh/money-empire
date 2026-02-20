package com.tewahh.moneyempire.models;

public class Stock {
    private String name;
    private double pricePerUnit;
    private int amountOwned;
    private int totalAvailable;
    private int imageResId; // drawable resource id

    public Stock(String name, double pricePerUnit, int amountOwned, int totalAvailable, int imageResId) {
        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.amountOwned = amountOwned;
        this.totalAvailable = totalAvailable;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public double getPricePerUnit() { return pricePerUnit; }
    public int getAmountOwned() { return amountOwned; }
    public int getTotalAvailable() { return totalAvailable; }
    public int getImageResId() { return imageResId; }

    public double getTotalValue() { return pricePerUnit * amountOwned; }
}