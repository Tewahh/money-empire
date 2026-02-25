package com.tewahh.moneyempire.data;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.domain.model.Crypto;
import com.tewahh.moneyempire.domain.model.MarketItem;
import com.tewahh.moneyempire.domain.model.RealEstate;
import com.tewahh.moneyempire.domain.model.Stock;

import java.util.ArrayList;
import java.util.List;

public class MarketRepository {
    private static final List<Stock> stocks = new ArrayList<>();
    private static final List<Crypto> crypto = new ArrayList<>();
    private static final List<RealEstate> realEstate = new ArrayList<>();

    private static boolean initialized = false;

    public static void initialize() {
        if (initialized) return;

        // STOCKS
        stocks.add(new Stock("apple", "Apple",2000,0,10000,R.drawable.stock_apple));
        stocks.add(new Stock("google", "Google",2800,0,10000,R.drawable.stock_google));

        // CRYPTO
        crypto.add(new Crypto("crypto_bitcoin", "Bitcoin", 45000, 21000000, R.drawable.crypto_bitcoin));
        crypto.add(new Crypto("crypto_ethereum", "Ethereum", 2500, 100000000, R.drawable.crypto_ethereum));

        // REAL ESTATE
        realEstate.add(new RealEstate("real_apartment",
                "Apartment",
                500000,
                1000,
                2000,
                R.drawable.realestate_apartment));

        realEstate.add(new RealEstate("real_beach",
                "Beach House",
                1200000,
                500,
                5000,
                R.drawable.realestate_beachhouse));

        initialized = true;
    }

    public static List<Stock> getStocks() { return stocks; }
    public static List<Crypto> getCrypto() { return crypto; }
    public static List<RealEstate> getRealEstate() { return realEstate; }

    public static void updatePrices() {
        for (Stock s : stocks) s.updatePrice();
        for (Crypto c : crypto) c.updatePrice();
        for (RealEstate r : realEstate) r.updatePrice();
    }
}