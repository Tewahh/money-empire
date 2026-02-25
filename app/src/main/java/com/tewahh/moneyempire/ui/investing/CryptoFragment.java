package com.tewahh.moneyempire.ui.investing;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.widget.LinearLayout;
import android.widget.TextView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.ui.adapters.CryptoAdapter;
import com.tewahh.moneyempire.data.GameManager;

public class CryptoFragment extends Fragment {

    private TextView portfolioValue, portfolioChange;
    private RecyclerView recyclerView;
    private CryptoAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_crypto, container, false);

        CardView portfolioCard = root.findViewById(R.id.card_portfolio);
        LinearLayout inner = portfolioCard.findViewById(R.id.card_portfolio_inner);

        portfolioValue = inner.findViewById(R.id.card_value);
        portfolioChange = inner.findViewById(R.id.card_subtext);

        recyclerView = root.findViewById(R.id.crypto_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new CryptoAdapter(GameManager.getMarketCrypto());
        recyclerView.setAdapter(adapter);

        updatePortfolio();

        return root;
    }

    private void updatePortfolio() {

        double totalValue = 0;
        double totalCost = 0;

        for (var c : GameManager.getMarketCrypto()) {
            totalValue += c.getTotalValue();
            totalCost += c.getPricePerUnit() * c.getAmountOwned();
        }

        portfolioValue.setText("Total: " + totalValue);

        double change = totalValue - totalCost;

        portfolioChange.setText("Change: " + change);
    }

    @Override
    public void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
        updatePortfolio();
    }
}