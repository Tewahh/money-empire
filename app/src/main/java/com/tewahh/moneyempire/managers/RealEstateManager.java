package com.tewahh.moneyempire.managers;

import com.tewahh.moneyempire.models.Property;
import java.util.ArrayList;
import java.util.List;

public class RealEstateManager {

    public static List<Property> properties = new ArrayList<>();

    public static void initProperties() {
        properties.add(new Property("Small Apartment", 5000, 25));
        properties.add(new Property("Family House", 15000, 75));
        properties.add(new Property("Luxury Condo", 50000, 250));
        properties.add(new Property("Office Building", 150000, 800));
        properties.add(new Property("Mega Mansion", 500000, 2500));
    } 

    // add in a requirment that doesn't allow you to see the next building 
    // unless you have a certain amount of the building before it built

    

    public static double getTotalRentIncome() {
        double total = 0;
        for (Property p : properties) {
            if (p.owned) total += p.rentIncome;
        }
        return total;
    }

    public static List<Property> getProperties() {
        initProperties();
        return properties;
    }
}
