package com.tewahh.moneyempire.managers;

import com.tewahh.moneyempire.models.Business;
import java.util.ArrayList;
import java.util.List;

public class BusinessManager {

    public static List<Business> businesses = new ArrayList<>();

    public static void init() {
        businesses.add(new Business("Lemonade Stand", 100, 1));
        businesses.add(new Business("Coffee Shop", 500, 5));
        businesses.add(new Business("Tech Startup", 2500, 20));
        businesses.add(new Business("Bank", 10000, 75));
        businesses.add(new Business("Investment Firm", 50000, 250));
    }

    public static double getTotalIncome() {
        double total = 0;
        for (Business b : businesses) {
            total += b.getIncome();
        }
        return total;
    }
}
