package com.tewahh.moneyempire.core;

import com.tewahh.moneyempire.data.PlayerRepository;
import com.tewahh.moneyempire.domain.model.MarketItem;

public class EconomyManager {

    public static boolean buy(MarketItem item, int amount) {

        if (amount <= 0) return false;

        double cost = item.getPricePerUnit() * amount;

        if (!PlayerRepository.spendMoney(cost))
            return false;

        PlayerRepository.addItem(item.getId(), amount);

        item.decreaseSupply(amount);

        return true;
    }

    public static boolean sell(MarketItem item, int amount) {

        if (amount <= 0) return false;

        int owned = PlayerRepository.getOwnedAmount(item.getId());

        if (owned < amount) return false;

        double revenue = item.getPricePerUnit() * amount;

        PlayerRepository.addMoney(revenue);
        PlayerRepository.removeItem(item.getId(), amount);

        return true;
    }

    public static double calculateIncome() {
        return PlayerRepository.calculateIncome();
    }
}