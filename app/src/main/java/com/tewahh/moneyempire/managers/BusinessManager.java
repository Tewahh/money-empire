package com.tewahh.moneyempire.managers;

import com.tewahh.moneyempire.models.Business;
import java.util.ArrayList;
import java.util.List;

public class BusinessManager {

    public static List<Business> businesses = new ArrayList<>();

    public static void initBusinesses() {

        if (!businesses.isEmpty()) return;

        businesses.add(new Business("Local Shop", 1000, 5, "1"));
        businesses.add(new Business("Small Chain of Shops", 5000, 25, "1"));
        businesses.add(new Business("Large Chain of Shops", 20000, 120, "1"));

        businesses.add(new Business("Taxi Company", 15000, 75, "1"));
        businesses.add(new Business("Shipping Company", 50000, 300, "1"));

        businesses.add(new Business("Small Factory", 75000, 500, "1"));
        businesses.add(new Business("Large Factory", 250000, 1500, "1"));

        businesses.add(new Business("Construction Company", 500000, 3000, "1"));
        businesses.add(new Business("Car Dealership", 750000, 4500, "1"));
        businesses.add(new Business("IT Company", 1000000, 6000, "1"));
        businesses.add(new Business("Bank", 5000000, 25000, "1"));

        businesses.add(new Business("Soccer Club", 8000000, 40000, "1"));
        businesses.add(new Business("Basketball Club", 12000000, 65000, "1"));
        businesses.add(new Business("Baseball Club", 18000000, 90000, "1"));
        businesses.add(new Business("Football Club", 25000000, 120000, "1"));
        businesses.add(new Business("Hockey Club", 30000000, 150000, "1"));

        businesses.add(new Business("Oil & Gas Company", 50000000, 300000, "1"));
    }


    public static double getTotalIncome() {
        double total = 0;
        for (Business b : businesses) {
            total += b.getIncome();
        }
        return total;
    }

    public static List<Business> getBusinesses() {
        initBusinesses();
        return businesses;
    }
}
