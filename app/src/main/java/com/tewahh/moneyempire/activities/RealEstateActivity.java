package com.tewahh.moneyempire.activities;

import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.adapters.PropertyAdapter;
import com.tewahh.moneyempire.economy.PropertyValueEngine;
import com.tewahh.moneyempire.managers.RealEstateManager;

public class RealEstateActivity extends AppCompatActivity {

    PropertyAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_real_estate);

        RealEstateManager.initProperties();
        PropertyValueEngine.start();

        RecyclerView recycler = findViewById(R.id.propertyRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PropertyAdapter(RealEstateManager.properties);
        recycler.setAdapter(adapter);

        startUpdater();
    }

    private void startUpdater() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                adapter.notifyDataSetChanged();
                handler.postDelayed(this, 2000);
            }
        }, 2000);
    }
}
