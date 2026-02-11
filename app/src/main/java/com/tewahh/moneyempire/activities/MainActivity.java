package com.tewahh.moneyempire.activities;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.MobileAds;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.economy.IncomeEngine;
import com.tewahh.moneyempire.managers.BusinessManager;
import com.tewahh.moneyempire.managers.DailyRewardManager;
import com.tewahh.moneyempire.managers.PlayerManager;
import com.tewahh.moneyempire.managers.RealEstateManager;
import com.tewahh.moneyempire.managers.StockMarketManager;
import com.tewahh.moneyempire.models.Business;
import com.tewahh.moneyempire.models.Property;
import com.tewahh.moneyempire.models.Stock;

import java.text.DecimalFormat;
import java.util.List;
import java.util.function.Supplier;

public class MainActivity extends AppCompatActivity {

    private FrameLayout sectionContainer;
    private BottomNavigationView bottomNav;

    private LinearLayout homeSection, businessSection, stockSection, propertySection;
    private TextView moneyText, incomeText;

    private Handler handler = new Handler();

    private List<Business> businesses = BusinessManager.getBusinesses();
    private List<Property> properties = RealEstateManager.getProperties();
    private List<Stock> stocks;


    private DecimalFormat format = new DecimalFormat("#,###.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if(getSupportActionBar() != null) getSupportActionBar().hide();

        // ---- ROOT LAYOUT ----
        RelativeLayout rootLayout = new RelativeLayout(this);
        rootLayout.setLayoutParams(new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.MATCH_PARENT
        ));

        // ---- SECTION CONTAINER ----
        sectionContainer = new FrameLayout(this);
        RelativeLayout.LayoutParams sectionParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.MATCH_PARENT
        );
        sectionParams.addRule(RelativeLayout.ABOVE, 12345); // bottomNav ID
        sectionContainer.setLayoutParams(sectionParams);
        rootLayout.addView(sectionContainer);

        // ---- BOTTOM NAV ----
        bottomNav = new BottomNavigationView(this);
        bottomNav.setId(12345);
        RelativeLayout.LayoutParams navParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        navParams.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM);
        bottomNav.setLayoutParams(navParams);
        bottomNav.inflateMenu(R.menu.bottom_nav);
        rootLayout.addView(bottomNav);

        setContentView(rootLayout);

        // ---- INIT SECTIONS ----
        setupHomeSection();
        setupBusinessSection();
        StockMarketManager.initStocks();
        stocks = StockMarketManager.getStocks();
        setupStockSection();
        setupPropertySection();

        // Add sections to container
        sectionContainer.addView(homeSection);
        sectionContainer.addView(businessSection);
        sectionContainer.addView(stockSection);
        sectionContainer.addView(propertySection);

        // Initially show only home
        showSection(homeSection);

        // Bottom nav listener
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            showSection(id == R.id.nav_home ? homeSection :
                    id == R.id.nav_businesses ? businessSection :
                            id == R.id.nav_stock ? stockSection :
                                    id == R.id.nav_real_estate ? propertySection : homeSection);
            return true;
        });

        // ---- PLAYER & INCOME ----
        PlayerManager.load(this);
        IncomeEngine.start();

        if (DailyRewardManager.canClaim(this)) {
            DailyRewardManager.claim(this);
        }

        MobileAds.initialize(this, initializationStatus -> Log.d("AdMob", "Init complete"));

        startIncomeUpdater();
        startUIUpdater();
    }

    // --------------------
    // SHOW ONLY ONE SECTION
    // --------------------
    private void showSection(LinearLayout sectionToShow){
        homeSection.setVisibility(View.GONE);
        businessSection.setVisibility(View.GONE);
        stockSection.setVisibility(View.GONE);
        propertySection.setVisibility(View.GONE);

        sectionToShow.setVisibility(View.VISIBLE);
    }

    // --------------------
    // HOME SECTION
    // --------------------
    private void setupHomeSection(){
        homeSection = new LinearLayout(this);
        homeSection.setOrientation(LinearLayout.VERTICAL);
        homeSection.setPadding(16,16,16,16);
        homeSection.setBackgroundColor(Color.parseColor("#121212"));

        TextView titleText = new TextView(this);
        titleText.setText("Money Empire");
        titleText.setTextColor(Color.parseColor("#00E5FF"));
        titleText.setTextSize(28f);
        homeSection.addView(titleText);

        moneyText = new TextView(this);
        moneyText.setText("$" + (int)PlayerManager.getMoney());
        moneyText.setTextColor(Color.WHITE);
        moneyText.setTextSize(26f);
        homeSection.addView(moneyText);

        incomeText = new TextView(this);
        incomeText.setText("Income/sec: $" + getTotalIncomePerSecond());
        incomeText.setTextColor(Color.LTGRAY);
        incomeText.setTextSize(16f);
        homeSection.addView(incomeText);

        Button earnButton = new Button(this);
        earnButton.setText("Tap to Earn +$10");
        earnButton.setOnClickListener(v -> {
            PlayerManager.addMoney(10);
            updateUI();
        });
        homeSection.addView(earnButton);
    }

    // --------------------
    // BUSINESS SECTION
    // --------------------
    private void setupBusinessSection(){
        businessSection = new LinearLayout(this);
        businessSection.setOrientation(LinearLayout.VERTICAL);
        businessSection.setPadding(16,16,16,16);

        // Fill section with businesses
        for(Business b : businesses){
            LinearLayout item = createItemLayout(
                    b.name,
                    () -> b.getUpgradeCost(),
                    () -> {
                        if(PlayerManager.spendMoney(b.getUpgradeCost())){
                            b.level++; 
                            updateUI();
                            Toast.makeText(this, b.name + " upgraded!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(this, "Not enough money!", Toast.LENGTH_SHORT).show();
                        }
                    },
                    () -> b.getIncome()
            );
            businessSection.addView(item);
        }
    }

    // --------------------
    // STOCK SECTION
    // --------------------
    private void setupStockSection(){
        stockSection = new LinearLayout(this);
        stockSection.setOrientation(LinearLayout.VERTICAL);
        stockSection.setPadding(16,16,16,16);

        for(Stock s : stocks){
            LinearLayout item = createItemLayout(
                    s.name,
                    () -> s.price,
                    () -> {
                        if(PlayerManager.spendMoney(s.price)){
                            s.ownedShares++;
                            updateUI();
                            Toast.makeText(this, s.name + " purchased!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(this, "Not enough money!", Toast.LENGTH_SHORT).show();
                        }
                    },
                    () -> 0.0
            );
            stockSection.addView(item);
        }
    }

    // --------------------
    // PROPERTY SECTION
    // --------------------
    private void setupPropertySection(){
        propertySection = new LinearLayout(this);
        propertySection.setOrientation(LinearLayout.VERTICAL);
        propertySection.setPadding(16,16,16,16);

        for(Property p : properties){
            LinearLayout item = createItemLayout(
                    p.name,
                    () -> p.getUpgradeCost(),
                    () -> {
                        if(PlayerManager.spendMoney(p.getUpgradeCost())){
                            p.level++;
                            updateUI();
                            Toast.makeText(this, p.name + " upgraded!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(this, "Not enough money!", Toast.LENGTH_SHORT).show();
                        }
                    }, 
                    () -> p.getIncome()
            );
            propertySection.addView(item);
        }
    }


    // --------------------
    // CREATE ITEM LAYOUT
    // --------------------
    private LinearLayout createItemLayout(String name, Supplier<Double> getCost, Runnable onClick, Supplier<Double> getIncome){
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.HORIZONTAL);
        layout.setPadding(8,8,8,8);
        layout.setBackgroundColor(Color.parseColor("#1E2A38"));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0,0,0,16);
        layout.setLayoutParams(params);

        TextView nameText = new TextView(this);
        nameText.setText(name);
        nameText.setTextColor(Color.WHITE);
        nameText.setTextSize(18f);
        nameText.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT,1f));

        TextView incomeText = new TextView(this);
        incomeText.setText("+$" + getIncome.get() + "/sec");
        incomeText.setTextColor(Color.LTGRAY);
        incomeText.setPadding(16,0,16,0);

        Button buyButton = new Button(this);
        buyButton.setText("Buy ($" + getCost.get().intValue() + ")");
        buyButton.setOnClickListener(v -> onClick.run());

        layout.addView(nameText);
        layout.addView(incomeText);
        layout.addView(buyButton);

        return layout;
    }

    // --------------------
    // UI UPDATES
    // --------------------
    private double getTotalIncomePerSecond(){
        double income = 0;
        for(Business b : businesses) income += b.getIncome();
        for(Property p : properties) income += p.getIncome();
        return income;
    }

    private void updateUI(){
        if(moneyText != null) moneyText.setText("$" + (int)PlayerManager.getMoney());
        if(incomeText != null) incomeText.setText("Income/sec: $" + getTotalIncomePerSecond());
    }

    private void startIncomeUpdater(){
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                PlayerManager.addMoney(getTotalIncomePerSecond());
                updateUI();
                handler.postDelayed(this,1000);
            }
        }, 1000);
    }

    private void startUIUpdater() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                updateUI();
                handler.postDelayed(this, 200);
            }
        }, 200);
    }

    @Override
    protected void onPause() {
        super.onPause();
        PlayerManager.save(this);
    }
}
