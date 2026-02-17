package com.tewahh.moneyempire.economy;

import com.tewahh.moneyempire.models.Corporation;
import java.util.List;

public class CorporateWarEngine {

    public static void resolveWars(List<Corporation> corps) {
        for (int i = 0; i < corps.size(); i++) {
            for (int j = i + 1; j < corps.size(); j++) {
                Corporation a = corps.get(i);
                Corporation b = corps.get(j);

                if (Math.random() < 0.05) { // 5% chance of conflict
                    if (a.assets > b.assets) a.assets += b.assets * 0.1;
                    else b.assets += a.assets * 0.1;
                }
            }
        }
    }
}
