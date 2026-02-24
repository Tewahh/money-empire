package com.tewahh.moneyempire.models;

public class Crypto {

    private String name;
    private double pricePerUnit;
    private int amountOwned;
    private int imageResId;

    private String id;
    public Crypto(String id, String name, double pricePerUnit, int amountOwned, int imageResId) {
        this.id = id;
        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.amountOwned = amountOwned;
        this.imageResId = imageResId;
    }

    public String getId() {
        return id;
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


    public void setAmountOwned(int amountOwned) {
        this.amountOwned = amountOwned;
    }
}