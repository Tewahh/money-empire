package com.tewahh.moneyempire.domain.model;

public class PlayerItem {

    private String itemId;
    private int amount;

    public PlayerItem(String itemId, int amount) {
        this.itemId = itemId;
        this.amount = amount;
    }

    public String getItemId() { return itemId; }
    public int getAmount() { return amount; }

    public void add(int value) {
        amount += value;
    }
}