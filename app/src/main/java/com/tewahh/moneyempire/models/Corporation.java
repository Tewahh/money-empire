package com.tewahh.moneyempire.models;

import java.util.ArrayList;
import java.util.List;

public class Corporation {
    public String name;
    public List<String> members = new ArrayList<>();
    public double assets;

    public Corporation(String name) {
        this.name = name;
        this.assets = 0;
    }

    public void addMember(String playerId) { members.add(playerId); }
    public void removeMember(String playerId) { members.remove(playerId); }
    public void invest(double amount) { assets += amount; }
}
