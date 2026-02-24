package com.tewahh.moneyempire.ui.investing;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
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
import com.tewahh.moneyempire.adapters.StockAdapter;
import com.tewahh.moneyempire.data.GameManager;
import com.tewahh.moneyempire.models.Stock;
import com.tewahh.moneyempire.utils.MoneyFormatter;

import java.util.List;

public class SharesFragment extends Fragment {

    private TextView portfolioValue, portfolioChange, portfolioIncome;
    private RecyclerView recyclerView;
    private StockAdapter adapter;

    private Handler handler = new Handler(Looper.getMainLooper());

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_shares, container, false);

        CardView portfolioCard = root.findViewById(R.id.card_portfolio);
        LinearLayout inner = portfolioCard.findViewById(R.id.card_portfolio_inner);

        portfolioValue = inner.findViewById(R.id.card_value);
        portfolioChange = inner.findViewById(R.id.card_subtext);
        portfolioIncome = inner.findViewById(R.id.card_income);

        recyclerView = root.findViewById(R.id.stock_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new StockAdapter(GameManager.getMarketStocks());
        recyclerView.setAdapter(adapter);

        updatePortfolio();

        return root;
    }

    private void updatePortfolio() {

        List<Stock> stocks = GameManager.getMarketStocks();

        double totalValue = 0;
        double totalCost = 0;

        for (Stock s : stocks) {
            totalValue += s.getTotalValue();
            totalCost += s.getPricePerUnit() * s.getAmountOwned();
        }

        portfolioValue.setText(MoneyFormatter.formatWithDollar(totalValue));

        double change = totalValue - totalCost;

        portfolioChange.setText("Change: " +
                MoneyFormatter.formatWithDollar(change));

        portfolioIncome.setText("Income per hour: " +
                MoneyFormatter.formatWithDollar(
                        GameManager.calculateTotalIncome()
                ));
    }

    @Override
    public void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
        updatePortfolio();
    }
}