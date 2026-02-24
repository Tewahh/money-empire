package com.tewahh.moneyempire.models;

public class RealEstate {

    private String name;
    private double pricePerUnit;
    private int amountOwned;
    private double monthlyIncome;
    private int imageResId;

    public RealEstate(String name, double pricePerUnit,
                      int amountOwned, double monthlyIncome,
                      int imageResId) {
        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.amountOwned = amountOwned;
        this.monthlyIncome = monthlyIncome;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public double getPricePerUnit() { return pricePerUnit; }
    public int getAmountOwned() { return amountOwned; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public int getImageResId() { return imageResId; }

    public double getTotalValue() {
        return pricePerUnit * amountOwned;
    }

    public void setAmountOwned(int amountOwned) {
        this.amountOwned = amountOwned;
    }
}