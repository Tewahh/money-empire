package com.tewahh.moneyempire.ui.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.tewahh.moneyempire.ui.investing.CryptoFragment;
import com.tewahh.moneyempire.ui.investing.RealEstateFragment;
import com.tewahh.moneyempire.ui.investing.SharesFragment;

public class InvestingPagerAdapter extends FragmentStateAdapter {

    public InvestingPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new SharesFragment();
            case 1: return new RealEstateFragment();
            case 2: return new CryptoFragment();
            default: return new SharesFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}