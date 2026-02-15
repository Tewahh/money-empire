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
import android.widget.ScrollView;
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
import androidx.core.content.ContextCompat;

import java.text.DecimalFormat;
import java.util.List;
import java.util.function.Supplier;

public class MainActivity extends AppCompatActivity {

    private FrameLayout sectionContainer;
    private BottomNavigationView bottomNav;

    private LinearLayout homeSection, businessSection, stockSection, propertySection;
    private TextView moneyText, incomeText;
    private double displayedMoney = 0;

    private Handler handler = new Handler();
    private ScrollView businessScroll;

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
        sectionContainer.addView(businessScroll);
        sectionContainer.addView(stockSection);
        sectionContainer.addView(propertySection);

        // Initially show only home
        showSection(homeSection);

        // Bottom nav listener
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            showSection(id == R.id.nav_home ? homeSection :
                    id == R.id.nav_businesses ? businessScroll :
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
//        startStockUpdater();
    }

    // --------------------
    // SHOW ONLY ONE SECTION
    // --------------------
    private void showSection(View sectionToShow) {

        View[] sections = {
                homeSection,
                businessScroll,
                stockSection,
                propertySection
        };
        for (View section : sections) {
            if (section == sectionToShow) {

                section.setAlpha(0f);
                section.setVisibility(View.VISIBLE);
                section.animate().alpha(1f).setDuration(250).start();

            } else {
                section.setVisibility(View.GONE);
            }
        }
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
        businessScroll = new ScrollView(this);

        businessSection = new LinearLayout(this);
        businessSection.setOrientation(LinearLayout.VERTICAL);
        businessScroll.addView(businessSection);

        businessSection.setPadding(24,24,24,24);

        String currentCategory = "";

        for(Business b : businesses){

            if(!b.category.equals(currentCategory)){

                currentCategory = b.category;

                TextView header = new TextView(this);
                header.setText(currentCategory.toUpperCase());
                header.setTextColor(Color.parseColor("#00E5FF"));
                header.setTextSize(18f);
                header.setTypeface(null, android.graphics.Typeface.BOLD);
                header.setPadding(0, 32, 0, 16);

                businessSection.addView(header);
            }

            LinearLayout item = createItemLayout(
                    b.name,
                    b::getUpgradeCost,
                    () -> {
                        if(PlayerManager.spendMoney(b.getUpgradeCost())){
                            b.level++;
                            updateUI();
                        }
                    },
                    b::getIncome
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

        for (Stock s : stocks) {

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(32,32,32,32);
            card.setBackgroundColor(Color.parseColor("#171A21"));

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(0,0,0,32);
            card.setLayoutParams(params);

            TextView nameText = new TextView(this);
            nameText.setText(s.name);
            nameText.setTextColor(Color.WHITE);
            nameText.setTextSize(20f);

            TextView priceText = new TextView(this);
            priceText.setTextSize(16f);

            double percent =
                    ((s.price - s.lastPrice) / s.lastPrice) * 100.0;

            priceText.setText("$" + format.format(s.price)
                    + "  (" + String.format("%.2f", percent) + "%)");

            if (percent >= 0) {
                priceText.setTextColor(Color.parseColor("#00E676"));
            } else {
                priceText.setTextColor(Color.parseColor("#FF5252"));
            }

            Button buy = new Button(this);
            buy.setText("Buy Share ($" + format.format(s.price) + ")");
            buy.setOnClickListener(v -> {
                if(PlayerManager.spendMoney(s.price)) {
                    s.ownedShares++;
                    Toast.makeText(this, "Share purchased!", Toast.LENGTH_SHORT).show();
                }
            });

            card.addView(nameText);
            card.addView(priceText);
            card.addView(buy);

            stockSection.addView(card);
        }
    }

    // --------------------
    // PROPERTY SECTION
    // --------------------
    private void setupPropertySection(){

        propertySection = new LinearLayout(this);
        propertySection.setOrientation(LinearLayout.VERTICAL);
        propertySection.setPadding(16,16,16,16);

        for (Property p : properties) {

            LinearLayout item = createItemLayout(
                    p.name,
                    p::getUpgradeCost,
                    null,   // temporary placeholder
                    p::getIncome
            );

            LinearLayout finalItem = item;

            item = createItemLayout(
                    p.name,
                    p::getUpgradeCost,
                    () -> {

                        if (PlayerManager.spendMoney(p.getUpgradeCost())) {

                            p.level++;
                            updateUI();

                            finalItem.animate()
                                    .scaleX(1.05f)
                                    .scaleY(1.05f)
                                    .setDuration(100)
                                    .withEndAction(() ->
                                            finalItem.animate()
                                                    .scaleX(1f)
                                                    .scaleY(1f)
                                                    .setDuration(100)
                                                    .start()
                                    ).start();

                            Toast.makeText(this,
                                    p.name + " upgraded!",
                                    Toast.LENGTH_SHORT).show();

                        } else {
                            Toast.makeText(this,
                                    "Not enough money!",
                                    Toast.LENGTH_SHORT).show();
                        }

                    },
                    p::getIncome
            );

            propertySection.addView(item);
        }
    }



    // --------------------
    // CREATE ITEM LAYOUT
    // --------------------
    private LinearLayout createItemLayout(
            String name,
            Supplier<Double> getCost,
            Runnable onClick,
            Supplier<Double> getIncome
    ) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(32, 32, 32, 32);
        card.setBackgroundColor(Color.parseColor("#171A21"));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);

        params.setMargins(0, 0, 0, 32);
        card.setLayoutParams(params);

        // NAME
        TextView nameText = new TextView(this);
        nameText.setText(name);
        nameText.setTextColor(Color.WHITE);
        nameText.setTextSize(20f);
        nameText.setTypeface(null, android.graphics.Typeface.BOLD);

        // LEVEL
        TextView levelText = new TextView(this);
        levelText.setText("Level 0");
        levelText.setTextColor(Color.parseColor("#9AA4AF"));
        levelText.setTextSize(14f);
        levelText.setPadding(0, 8, 0, 0);

        // INCOME
        TextView incomeText = new TextView(this);
        incomeText.setText("+ $" + format.format(getIncome.get()) + " / sec");
        incomeText.setTextColor(Color.parseColor("#00E676"));
        incomeText.setTextSize(16f);
        incomeText.setPadding(0, 12, 0, 20);

        // BUTTON
        com.google.android.material.button.MaterialButton buyButton =
                new com.google.android.material.button.MaterialButton(this);

        buyButton.setCornerRadius(40);
        buyButton.setRippleColorResource(android.R.color.white);

        buyButton.setText("Upgrade ($" + format.format(getCost.get()) + ")");
        buyButton.setBackgroundColor(Color.parseColor("#00E5FF"));
        buyButton.setTextColor(Color.BLACK);

        buyButton.setOnClickListener(v -> {
            onClick.run();
            levelText.setText("Level Updated");
            incomeText.setText("+ $" + format.format(getIncome.get()) + " / sec");
            buyButton.setText("Upgrade ($" + format.format(getCost.get()) + ")");
        });

        card.addView(nameText);
        card.addView(levelText);
        card.addView(incomeText);
        card.addView(buyButton);

        return card;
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
        if(moneyText != null) animateMoney(PlayerManager.getMoney());
        if(incomeText != null) incomeText.setText("Income/sec: $" + getTotalIncomePerSecond());
    }

    private void animateMoney(double newMoney) {

        android.animation.ValueAnimator animator =
                android.animation.ValueAnimator.ofFloat(
                        (float) displayedMoney,
                        (float) newMoney);

        animator.setDuration(400);

        animator.addUpdateListener(animation -> {
            float value = (float) animation.getAnimatedValue();
            moneyText.setText("$" + format.format(value));
        });

        animator.start();

        displayedMoney = newMoney;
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

    /*private void startStockUpdater() {

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                for (Stock s : stocks) {
                    s.updatePrice();
                }

                showSection(stockSection); // force refresh visuals
                handler.postDelayed(this, 3000);
            }
        }, 3000);
    }*/

}


