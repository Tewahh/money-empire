package com.tewahh.moneyempire.models;

public class PlayerCrypto {

    private String cryptoId;
    private int amountOwned;
    private double totalSpent;

    public PlayerCrypto(String cryptoId) {
        this.cryptoId = cryptoId;
        this.amountOwned = 0;
        this.totalSpent = 0;
    }

    public void add(int amount, double pricePerUnit) {
        amountOwned += amount;
        totalSpent += pricePerUnit * amount;
    }

    public String getCryptoId() {
        return cryptoId;
    }

    public int getAmountOwned() {
        return amountOwned;
    }

    public double getTotalSpent() {
        return totalSpent;
    }
}