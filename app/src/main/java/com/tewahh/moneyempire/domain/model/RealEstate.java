package com.tewahh.moneyempire.domain.model;

public class RealEstate {
    private String id;

    private String name;
    private double pricePerUnit;
    private int amountOwned;
    private double monthlyIncome;
    private int imageResId;

    public RealEstate(String id, String name, double pricePerUnit,
                      int amountOwned, double monthlyIncome,
                      int imageResId) {

        this.id = id;
        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.amountOwned = amountOwned;
        this.monthlyIncome = monthlyIncome;
        this.imageResId = imageResId;
    }

    public String getId() {
        return id;
    }

    public String getName() { return name; }

    public double getPricePerUnit() { return pricePerUnit; }

    public int getAmountOwned() { return amountOwned; }

    public double getMonthlyIncome() { return monthlyIncome; }

    public int getImageResId() { return imageResId; }

    public double getTotalValue() {
        return pricePerUnit * amountOwned;
    }

    public void setAmountOwned(int amount) {
        this.amountOwned = amount;
    }

    public double getIncomePerHour() {
        return monthlyIncome;
    }

    public void updatePrice() {
        double changePercent = (Math.random() - 0.5) * 0.02;
        pricePerUnit += pricePerUnit * changePercent;

        if (pricePerUnit < 1000) pricePerUnit = 1000;
    }

}