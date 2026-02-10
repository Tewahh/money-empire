package com.tewahh.moneyempire.activities;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.economy.IncomeEngine;
import com.tewahh.moneyempire.managers.PlayerManager;
import com.tewahh.moneyempire.activities.BusinessActivity;
import android.content.Intent;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    TextView moneyText, incomeText;
    DecimalFormat format = new DecimalFormat("#,###.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        moneyText = findViewById(R.id.moneyText);
        incomeText = findViewById(R.id.incomeText);
        Button earnButton = findViewById(R.id.earnButton);

        PlayerManager.load(this);
        IncomeEngine.start();

        earnButton.setOnClickListener(v -> {
            PlayerManager.addMoney(10);
        });

        findViewById(R.id.businessButton).setOnClickListener(v -> {
            startActivity(new Intent(this, BusinessActivity.class));
        });

        findViewById(R.id.stockButton).setOnClickListener(v -> {
    startActivity(new Intent(this, StockMarketActivity.class));
});

findViewById(R.id.realEstateButton).setOnClickListener(v -> {
    startActivity(new Intent(this, RealEstateActivity.class));
});
if (DailyRewardManager.canClaim(this)) {
    DailyRewardManager.claim(this);
}

MobileAds.initialize(this);






        startUIUpdater();
    }

    private void startUIUpdater() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                updateUI();
                handler.postDelayed(this, 200);
            }
        }, 200);
    }

    private void updateUI() {
        moneyText.setText("$" + format.format(PlayerManager.getMoney()));
        incomeText.setText("Income/sec: $" + format.format(IncomeEngine.getIncomePerSecond()));
    }



    @Override
    protected void onPause() {
        super.onPause();
        PlayerManager.save(this);
    }
}


💳 STEP 1 — IN-APP PURCHASES (REMOVE ADS / BUY CASH)
Add Google Billing Dependency
build.gradle

implementation 'com.android.billingclient:billing:6.0.1'

📺 STEP 2 — ADS + REWARDED ADS (ADMOB)
Add Dependency
implementation 'com.google.android.gms:play-services-ads:22.6.0'
