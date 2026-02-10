package com.moneyempire.app.activities;

import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.moneyempire.app.R;
import com.moneyempire.app.adapters.StockAdapter;
import com.moneyempire.app.economy.StockPriceEngine;
import com.moneyempire.app.managers.StockMarketManager;

public class StockMarketActivity extends AppCompatActivity {

    StockAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stock_market);

        StockMarketManager.init();
        StockPriceEngine.start();

        RecyclerView recycler = findViewById(R.id.stockRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new StockAdapter(StockMarketManager.stocks);
        recycler.setAdapter(adapter);

        startUpdater();
    }

    private void startUpdater() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                adapter.notifyDataSetChanged();
                handler.postDelayed(this, 1000);
            }
        }, 1000);
    }
}
