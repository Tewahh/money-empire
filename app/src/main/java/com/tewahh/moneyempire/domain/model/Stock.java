package com.tewahh.moneyempire.domain.model;

import com.tewahh.moneyempire.domain.model.MarketItem;
public class Stock extends MarketItem {

    private String id;
    private String name;
    private double pricePerUnit;
    private int amountOwned;
    private int maxSupply;
    private int imageResId;

    public Stock(String id,
                 String name,
                 double pricePerUnit,
                 int amountOwned,
                 int maxSupply,
                 int imageResId) {

        super(id, name, pricePerUnit, amountOwned, imageResId);

        this.id = id;
        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.amountOwned = amountOwned;
        this.maxSupply = maxSupply;
        this.imageResId = imageResId;    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPricePerUnit() { return pricePerUnit; }
    public int getAmountOwned() { return amountOwned; }
    public int getMaxSupply() { return maxSupply; }
    public int getImageResId() { return imageResId; }

    public void setAmountOwned(int amount) {
        this.amountOwned = amount;
    }

    public double getTotalValue() {
        return pricePerUnit * amountOwned;
    }

    public void updatePrice() {
        double changePercent = (Math.random() - 0.5) * 0.1; // ±5%
        pricePerUnit += pricePerUnit * changePercent;

        if (pricePerUnit < 1) pricePerUnit = 1;
    }
}