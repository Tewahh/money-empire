package com.tewahh.moneyempire.models;

public class Stock {

    private String name;
    private double pricePerUnit;
    private int amountOwned;
    private int maxSupply;
    private int imageResId;

    public Stock(String name, double pricePerUnit,
                 int amountOwned, int maxSupply,
                 int imageResId) {

        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.amountOwned = amountOwned;
        this.maxSupply = maxSupply;
        this.imageResId = imageResId;
    }

    public Stock(String name, double pricePerUnit, int amountOwned) {
        this(name, pricePerUnit, amountOwned, 100, 0);
    }

    public String getName() { return name; }

    public double getPricePerUnit() { return pricePerUnit; }

    public int getAmountOwned() { return amountOwned; }

    public int getMaxSupply() { return maxSupply; }

    public int getImageResId() { return imageResId; }

    public double getTotalValue() {
        return pricePerUnit * amountOwned;
    }

    public double getMarketValue() {
        return pricePerUnit * maxSupply;
    }

    public double getProfitLoss() {
        double currentValue = getTotalValue();
        double totalSpent = pricePerUnit * amountOwned; // or store actual buy cost
        return currentValue - totalSpent;
    }

    // Increase amount owned
    public void incrementOwned() {
        amountOwned++;
    }

    // Increase by custom amount
    public void addOwned(int amount) {
        amountOwned += amount;
    }

    // Optional: getter for cost tracking
    public void setAmountOwned(int amount) {
        this.amountOwned = amount;
    }
}