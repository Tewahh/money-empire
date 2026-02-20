package com.tewahh.moneyempire.ui.investing;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.adapters.RealEstateAdapter;
import com.tewahh.moneyempire.models.RealEstate;
import com.tewahh.moneyempire.utils.MoneyFormatter;

import java.util.ArrayList;
import java.util.List;

public class RealEstateFragment extends Fragment {

    private CardView portfolioCard;
    private TextView portfolioValue, portfolioChange, portfolioIncome;

    private CardView marketCard;
    private RecyclerView realEstateRecycler;

    private List<RealEstate> realEstateList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_real_estate, container, false);

        // --- Portfolio Card ---
        portfolioCard = root.findViewById(R.id.card_portfolio);
        LinearLayout portfolioInner = portfolioCard.findViewById(R.id.card_portfolio_inner);
        portfolioValue = portfolioInner.findViewById(R.id.card_value);
        portfolioChange = portfolioInner.findViewById(R.id.card_subtext);
        portfolioIncome = portfolioInner.findViewById(R.id.card_income);

        // --- Real Estate Market Card ---
        marketCard = root.findViewById(R.id.card_market);
        realEstateRecycler = marketCard.findViewById(R.id.real_estate_recycler_view);
        realEstateRecycler.setLayoutManager(new LinearLayoutManager(getContext()));

        setupDummyData();
        updatePortfolio();
        realEstateRecycler.setAdapter(new RealEstateAdapter(realEstateList));

        return root;
    }

    private void setupDummyData() {
        realEstateList = new ArrayList<>();
        realEstateList.add(new RealEstate("Luxury Apartment", 350000.0, 2, 5000, R.drawable.realestate_apartment));
        realEstateList.add(new RealEstate("Beach House", 750000.0, 1, 12000, R.drawable.realestate_beachhouse));
        realEstateList.add(new RealEstate("Downtown Condo", 500000.0, 3, 8000, R.drawable.realestate_condo));
    }

    private void updatePortfolio() {
        double totalValue = 0;
        double totalCost = 0;
        double incomePerMonth = 0; // placeholder

        for(RealEstate r : realEstateList) {
            totalValue += r.getTotalValue();
            totalCost += r.getPricePerUnit() * r.getAmountOwned();
            incomePerMonth += r.getAmountOwned() * r.getMonthlyIncome();
        }

        portfolioValue.setText(MoneyFormatter.formatWithDollar(totalValue));

        if(totalValue >= totalCost)
            portfolioChange.setTextColor(getResources().getColor(R.color.green_profit));
        else
            portfolioChange.setTextColor(getResources().getColor(R.color.red_loss));

        portfolioChange.setText("Change: " + MoneyFormatter.formatWithDollar(totalValue - totalCost));
        portfolioIncome.setText("Income per month: " + MoneyFormatter.formatWithDollar(incomePerMonth));
    }
}