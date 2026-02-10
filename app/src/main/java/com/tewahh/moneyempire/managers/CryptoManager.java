package com.moneyempire.app.managers;

import com.moneyempire.app.models.Crypto;
import java.util.ArrayList;
import java.util.List;

public class CryptoManager {

    public static List<Crypto> cryptos = new ArrayList<>();

    public static void init() {
        cryptos.add(new Crypto("Bitcoin", 30000, 1000));
        cryptos.add(new Crypto("Ethereum", 2000, 200));
        cryptos.add(new Crypto("DogeCoin", 0.15, 0.05));
        cryptos.add(new Crypto("Solana", 45, 10));
    }

    public static void updateMarket() {
        for (Crypto c : cryptos) c.updatePrice();
    }
}
