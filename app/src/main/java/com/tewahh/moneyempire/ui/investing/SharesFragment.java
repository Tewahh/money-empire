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
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.adapters.StockAdapter;
import com.tewahh.moneyempire.models.Stock;
import com.tewahh.moneyempire.utils.MoneyFormatter;
import java.util.ArrayList;
import java.util.List;

public class SharesFragment extends Fragment {

    private CardView portfolioCard;
    private TextView portfolioValue, portfolioChange, portfolioIncome;

    private LinearLayout marketCard;

    private RecyclerView recyclerView;
    private List<Stock> stockList;

    private StockAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_shares, container, false);

        // --- Portfolio Card ---
        CardView portfolioCard = root.findViewById(R.id.card_portfolio);
        // CardView usually wraps a LinearLayout (or other layout) — find the inner layout
        LinearLayout portfolioInner = portfolioCard.findViewById(R.id.card_portfolio_inner);

        portfolioValue = portfolioInner.findViewById(R.id.card_value);
        portfolioChange = portfolioInner.findViewById(R.id.card_subtext);
        portfolioIncome = portfolioInner.findViewById(R.id.card_income);

        // --- Stock Market Card ---
        CardView marketCard = root.findViewById(R.id.card_market);
        recyclerView = marketCard.findViewById(R.id.stock_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        setupDummyData();

        adapter = new StockAdapter(stockList);
        recyclerView.setAdapter(adapter);

        updatePortfolio();

        return root;
    }

    private void setupDummyData() {
        stockList = new ArrayList<>();
        stockList.add(new Stock("Apple", 150.0, 10, 100, R.drawable.stock_apple));
        stockList.add(new Stock("Google", 2800.0, 2, 50, R.drawable.stock_google));
        stockList.add(new Stock("Amazon", 3400.0, 1, 20, R.drawable.stock_amazon));
        stockList.add(new Stock("Tesla", 700.0, 0, 30, R.drawable.stock_tesla));
    }

    private void updatePortfolio() {
        double totalValue = 0;
        double totalCost = 0;
        double incomePerHour = 0; // placeholder for future

        for (Stock s : stockList) {
            totalValue += s.getTotalValue();
            totalCost += s.getPricePerUnit() * s.getAmountOwned(); // could be cost basis
            incomePerHour += s.getAmountOwned() * 5; // example hourly gain
        }

        portfolioValue.setText(MoneyFormatter.formatWithDollar(totalValue));

        if (totalValue >= totalCost)
            portfolioChange.setTextColor(getResources().getColor(R.color.green_profit));
        else
            portfolioChange.setTextColor(getResources().getColor(R.color.red_loss));

        portfolioChange.setText("Change: " + MoneyFormatter.formatWithDollar(totalValue - totalCost));
        portfolioIncome.setText("Income per hour: " + MoneyFormatter.formatWithDollar(incomePerHour));
    }

    private Handler uiHandler = new Handler(Looper.getMainLooper());

    @Override
    public void onResume() {
        super.onResume();
        startRefreshing();
    }

    private void startRefreshing() {
        uiHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                adapter.notifyDataSetChanged();
                uiHandler.postDelayed(this, 1000);
            }
        }, 1000);
    }
}

//
//
//package com.tewahh.moneyempire.ui.investing;
//
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.LinearLayout;
//import androidx.cardview.widget.CardView;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//import androidx.fragment.app.Fragment;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//
//import com.tewahh.moneyempire.R;
//import com.tewahh.moneyempire.adapters.StockAdapter;
//import com.tewahh.moneyempire.models.Stock;
//import com.tewahh.moneyempire.utils.MoneyFormatter;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class SharesFragment extends Fragment {
//
//    private CardView portfolioCard;
//    private TextView portfolioValue, portfolioChange, portfolioIncome;
//
//    private LinearLayout marketCard;
//    private RecyclerView stockRecyclerView;
//
//    private List<Stock> stockList;
//
//    @Nullable
//    @Override
//    public View onCreateView(@NonNull LayoutInflater inflater,
//                             @Nullable ViewGroup container,
//                             @Nullable Bundle savedInstanceState) {
//
//        View root = inflater.inflate(R.layout.fragment_shares, container, false);
//
//        // --- Portfolio Card ---
//        CardView portfolioCard = root.findViewById(R.id.card_portfolio);
//        // CardView usually wraps a LinearLayout (or other layout) — find the inner layout
//        LinearLayout portfolioInner = portfolioCard.findViewById(R.id.card_portfolio_inner);
//
//        portfolioValue = portfolioInner.findViewById(R.id.card_value);
//        portfolioChange = portfolioInner.findViewById(R.id.card_subtext);
//        portfolioIncome = portfolioInner.findViewById(R.id.card_income);
//
//        // --- Stock Market Card ---
//        CardView marketCard = root.findViewById(R.id.card_market);
//        RecyclerView stockRecyclerView = marketCard.findViewById(R.id.stock_recycler_view);
//        stockRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
//
//        setupDummyData();
//        updatePortfolio();
//        stockRecyclerView.setAdapter(new StockAdapter(stockList));
//
//        return root;
//    }
//
//    private void setupDummyData() {
//        stockList = new ArrayList<>();
//        stockList.add(new Stock("Apple", 150.0, 10, 100, R.drawable.stock_apple));
//        stockList.add(new Stock("Google", 2800.0, 2, 50, R.drawable.stock_google));
//        stockList.add(new Stock("Amazon", 3400.0, 1, 20, R.drawable.stock_amazon));
//        stockList.add(new Stock("Tesla", 700.0, 0, 30, R.drawable.stock_tesla));
//    }
//
//    private void updatePortfolio() {
//        double totalValue = 0;
//        double totalCost = 0;
//        double incomePerHour = 0; // placeholder for future
//
//        for(Stock s : stockList) {
//            totalValue += s.getTotalValue();
//            totalCost += s.getPricePerUnit() * s.getAmountOwned(); // could be cost basis
//            incomePerHour += s.getAmountOwned() * 5; // example hourly gain
//        }
//
//        portfolioValue.setText(MoneyFormatter.formatWithDollar(totalValue));
//
//        if(totalValue >= totalCost)
//            portfolioChange.setTextColor(getResources().getColor(R.color.green_profit));
//        else
//            portfolioChange.setTextColor(getResources().getColor(R.color.red_loss));
//
//        portfolioChange.setText("Change: " + MoneyFormatter.formatWithDollar(totalValue - totalCost));
//        portfolioIncome.setText("Income per hour: " + MoneyFormatter.formatWithDollar(incomePerHour));
//    }
//}