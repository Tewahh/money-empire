package com.tewahh.moneyempire.models;

public class Crypto {

    private String name;
    private double pricePerUnit;
    private int amountOwned;
    private int imageResId;

    public Crypto(String name, double pricePerUnit, int amountOwned, int imageResId) {
        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.amountOwned = amountOwned;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }

    public double getPricePerUnit() { return pricePerUnit; }

    public int getAmountOwned() { return amountOwned; }

    public int getImageResId() { return imageResId; }

    public double getTotalValue() {
        return pricePerUnit * amountOwned;
    }

    // Optional for future price updates
    public void setPricePerUnit(double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }
}