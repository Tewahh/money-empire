package com.tewahh.moneyempire.domain.model;

public abstract class MarketItem {

    protected String id;
    protected String name;
    protected double pricePerUnit;
    protected int amountOwned;
    protected int imageResId;

    private int maxSupply;

    public MarketItem(String id, String name, double pricePerUnit,
                      int amountOwned, int imageResId) {
        this.id = id;
        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.amountOwned = amountOwned;
        this.imageResId = imageResId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPricePerUnit() { return pricePerUnit; }
    public int getAmountOwned() { return amountOwned; }
    public int getImageResId() { return imageResId; }

    public void setAmountOwned(int amount) {
        this.amountOwned = amount;
    }

    public void decreaseSupply(int amount) {
        if (amount <= 0) return;

        maxSupply -= amount;

        if (maxSupply < 0) {
            maxSupply = 0; // prevent negative supply
        }
    }

    public int getMaxSupply() {
        return maxSupply;
    }

}