package com.tewahh.moneyempire.ui.investing;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.ui.main.ViewPagerAdapter;
import com.tewahh.moneyempire.ui.items.ItemsFragment;
import com.tewahh.moneyempire.ui.profile.ProfileFragment;
public class InvestingFragment extends Fragment {

    private static final String TAG = "InvestingFragment";

    private ViewPager2 viewPager;
    private TabLayout tabLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        Log.d(TAG, "onCreateView: Inflating layout");
        View root = inflater.inflate(R.layout.fragment_investing, container, false);

        viewPager = root.findViewById(R.id.viewPager);
        tabLayout = root.findViewById(R.id.tabLayout);

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onViewCreated: Setting up ViewPagerAdapter");

        // Use childFragmentManager and view lifecycle
        ViewPagerAdapter adapter = new ViewPagerAdapter(getChildFragmentManager(), getViewLifecycleOwner().getLifecycle());
        viewPager.setAdapter(adapter);

        // Attach TabLayout with ViewPager2
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    switch (position) {
                        case 0: tab.setText("Shares"); break;
                        case 1: tab.setText("Earnings"); break;
                        case 2: tab.setText("Items"); break;
                        case 3: tab.setText("Profile"); break;
                    }
                    Log.d(TAG, "Tab created: position=" + position);
                }).attach();

        Log.d(TAG, "TabLayoutMediator attached");
    }

    // ----------------------------
    // ViewPagerAdapter
    // ----------------------------
    private static class ViewPagerAdapter extends androidx.viewpager2.adapter.FragmentStateAdapter {

        public ViewPagerAdapter(@NonNull FragmentManager fm, @NonNull Lifecycle lifecycle) {
            super(fm, lifecycle);
            Log.d(TAG, "ViewPagerAdapter created");
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            Log.d(TAG, "createFragment called: position=" + position);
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
            return 4; // total tabs
        }
    }
}
