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
import com.tewahh.moneyempire.adapters.CryptoAdapter;
import com.tewahh.moneyempire.models.Crypto;
import com.tewahh.moneyempire.utils.MoneyFormatter;

import java.util.ArrayList;
import java.util.List;

public class CryptoFragment extends Fragment {

    private CardView portfolioCard;
    private TextView portfolioValue, portfolioChange, portfolioIncome;

    private CardView marketCard;
    private RecyclerView cryptoRecycler;

    private List<Crypto> cryptoList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_crypto, container, false);

        // --- Portfolio Card ---
        portfolioCard = root.findViewById(R.id.card_portfolio);
        LinearLayout portfolioInner = portfolioCard.findViewById(R.id.card_portfolio_inner);
        portfolioValue = portfolioInner.findViewById(R.id.card_value);
        portfolioChange = portfolioInner.findViewById(R.id.card_subtext);
        portfolioIncome = portfolioInner.findViewById(R.id.card_income);

        // --- Crypto Market Card ---
        marketCard = root.findViewById(R.id.card_market);
        cryptoRecycler = marketCard.findViewById(R.id.crypto_recycler_view);
        cryptoRecycler.setLayoutManager(new LinearLayoutManager(getContext()));

        setupDummyData();
        updatePortfolio();
        cryptoRecycler.setAdapter(new CryptoAdapter(cryptoList));

        return root;
    }

    private void setupDummyData() {
        cryptoList = new ArrayList<>();
        cryptoList.add(new Crypto("Bitcoin", 40000.0, 0.1, 2000, R.drawable.crypto_bitcoin));
        cryptoList.add(new Crypto("Ethereum", 3000.0, 2.0, 400, R.drawable.crypto_ethereum));
        cryptoList.add(new Crypto("Dogecoin", 0.08, 1000.0, 50, R.drawable.crypto_dogecoin));
    }

    private void updatePortfolio() {
        double totalValue = 0;
        double totalCost = 0;
        double incomePerHour = 0; // placeholder

        for(Crypto c : cryptoList) {
            totalValue += c.getTotalValue();
            totalCost += c.getPricePerUnit() * c.getAmountOwned();
            incomePerHour += c.getAmountOwned() * 0.5; // example hourly gain
        }

        portfolioValue.setText(MoneyFormatter.formatWithDollar(totalValue));

        if(totalValue >= totalCost)
            portfolioChange.setTextColor(getResources().getColor(R.color.green_profit));
        else
            portfolioChange.setTextColor(getResources().getColor(R.color.red_loss));

        portfolioChange.setText("Change: " + MoneyFormatter.formatWithDollar(totalValue - totalCost));
        portfolioIncome.setText("Income per hour: " + MoneyFormatter.formatWithDollar(incomePerHour));
    }
}