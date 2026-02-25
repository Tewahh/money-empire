package com.tewahh.moneyempire.domain.model;

public class Crypto {

    private String id;
    private String name;
    private double pricePerUnit;
    private int amountOwned;
    private int imageResId;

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

    public String getName() {
        return name;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public int getAmountOwned() {
        return amountOwned;
    }

    public int getImageResId() {
        return imageResId;
    }

    public double getTotalValue() {
        return pricePerUnit * amountOwned;
    }

    public void setAmountOwned(int amount) {
        this.amountOwned = amount;
    }

    public void updatePrice() {
        double changePercent = (Math.random() - 0.5) * 0.15; // more volatile
        pricePerUnit += pricePerUnit * changePercent;

        if (pricePerUnit < 0.01) pricePerUnit = 0.01;
    }

}