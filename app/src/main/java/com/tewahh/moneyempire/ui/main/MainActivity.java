package com.tewahh.moneyempire.ui.main;

import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.data.GameManager;
import com.tewahh.moneyempire.ui.business.BusinessFragment;
import com.tewahh.moneyempire.ui.main.EarningsFragment;
import com.tewahh.moneyempire.ui.investing.InvestingFragment;
import com.tewahh.moneyempire.ui.items.ItemsFragment;
import com.tewahh.moneyempire.ui.profile.ProfileFragment;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        // Load default fragment
        loadFragment(new InvestingFragment());

        // Load Game Data
        GameManager.load(this);
        GameManager.initialize();

        Handler handler = new Handler();

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                GameManager.addMoney(
                        GameManager.calculateTotalIncome()
                );

                GameManager.save(MainActivity.this);

                handler.postDelayed(this, 1000);
            }
        }, 1000);


        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected = null;
            int id = item.getItemId();

            if (id == R.id.nav_investing) {
                selected = new InvestingFragment();
            } else if (id == R.id.nav_business) {
                selected = new BusinessFragment();
            } else if (id == R.id.nav_earnings) {
                selected = new EarningsFragment();
            } else if (id == R.id.nav_items) {
                selected = new ItemsFragment();
            } else if (id == R.id.nav_profile) {
                selected = new ProfileFragment();
            }

            if (selected != null) {
                loadFragment(selected);
            }
            return true;
        });
    }
    /**
     * Replace the fragment container with the selected fragment.
     */
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, fragment).commit();
    }

    @Override
    protected void onPause() {
        super.onPause();
        GameManager.save(this);
    }

}
