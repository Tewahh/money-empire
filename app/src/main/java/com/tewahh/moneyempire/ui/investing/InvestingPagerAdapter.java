package com.tewahh.moneyempire.ui.investing;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.tewahh.moneyempire.ui.items.ItemsFragment;
import com.tewahh.moneyempire.ui.profile.ProfileFragment;

public class InvestingPagerAdapter extends FragmentStateAdapter {
    public InvestingPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new SharesFragment();
            case 1: return new EarningsFragment();
            case 2: return new ItemsFragment();
            case 3: return new ProfileFragment();
            default: return new SharesFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
