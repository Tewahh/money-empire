package com.moneyempire.app.managers;

import com.moneyempire.app.models.Stock;
import java.util.ArrayList;
import java.util.List;

public class StockMarketManager {

    public static List<Stock> stocks = new ArrayList<>();

        public static void init() {
                stocks.add(new Stock("TechCorp", 100, 5));
                        stocks.add(new Stock("CryptoX", 250, 15));
                                stocks.add(new Stock("GreenEnergy", 80, 3));
                                        stocks.add(new Stock("MegaBank", 300, 7));
                                                stocks.add(new Stock("AI Labs", 500, 20));
                                                    }

                                                        public static void updateMarket() {
                                                                for (Stock s : stocks) {
                                                                            s.updatePrice();
                                                                                    }
                                                                                        }
                                                                                        }