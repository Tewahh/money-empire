package com.tewahh.moneyempire.ui.main;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tewahh.moneyempire.ui.investing.SharesFragment;
import com.tewahh.moneyempire.ui.investing.EarningsFragment;
import com.tewahh.moneyempire.ui.items.ItemsFragment;
import com.tewahh.moneyempire.ui.profile.ProfileFragment;
public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull Fragment fragment) {
        super(fragment); // Important: pass the fragment itself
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
        return 4; // Total tabs
    }
}
