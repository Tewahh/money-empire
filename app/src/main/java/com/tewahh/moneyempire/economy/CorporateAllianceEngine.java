package com.tewahh.moneyempire.economy;

import com.tewahh.moneyempire.models.Corporation;

import java.util.List;

public class CorporateAllianceEngine {

    public static void resolveAlliances(List<Corporation> corps) {
        for (var a : corps) {
            for (var b : corps) {
                if (!a.equals(b) && Math.random() < 0.03) {
                    if (a.assets > b.assets) a.assets += b.assets * 0.1;
                    else b.assets += a.assets * 0.1;
                }
            }
        }
    }
}
