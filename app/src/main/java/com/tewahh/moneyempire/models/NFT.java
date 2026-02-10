package com.tewahh.moneyempire.models;

public class NFT {
    public String name;
    public double value;
    public boolean owned;

    public NFT(String name, double value) {
        this.name = name;
        this.value = value;
        this.owned = false;
    }

    public void fluctuate() {
        value += value * ((Math.random() * 0.3) - 0.15);
        if (value < 10) value = 10;
    }
}
