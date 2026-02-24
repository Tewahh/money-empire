package com.tewahh.moneyempire.ui.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.widget.LinearLayout;
import android.graphics.Color;
import android.widget.TextView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.data.GameManager;


public class EarningsFragment extends Fragment {

    private TextView tvNetWorth;
    private TextView tvCash;
    private TextView tvPassiveIncome;
    private TextView tvStockIncome;
    private TextView tvCryptoIncome;
    private TextView tvRealEstateIncome;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_earnings, container, false);

        tvNetWorth = view.findViewById(R.id.tvNetWorth);
        tvCash = view.findViewById(R.id.tvCash);
        tvPassiveIncome = view.findViewById(R.id.tvPassiveIncome);
        tvStockIncome = view.findViewById(R.id.tvStockIncome);
        tvCryptoIncome = view.findViewById(R.id.tvCryptoIncome);
        tvRealEstateIncome = view.findViewById(R.id.tvRealEstateIncome);

        updateUI();

        return view;
    }

    private void updateUI() {

        double cash = GameManager.getMoney();
        double totalIncome = GameManager.calculateTotalIncome();

        double stockIncome = calculateStockIncome();
        double realEstateIncome = calculateRealEstateIncome();
        double cryptoIncome = 0; // add if you implement crypto yield

        double netWorth = calculateNetWorth();

        tvCash.setText("$" + format(cash));
        tvPassiveIncome.setText("$" + format(totalIncome) + " / cycle");
        tvNetWorth.setText("$" + format(netWorth));

        tvStockIncome.setText("$" + format(stockIncome));
        tvCryptoIncome.setText("$" + format(cryptoIncome));
        tvRealEstateIncome.setText("$" + format(realEstateIncome));
    }

    private double calculateStockIncome() {
        return GameManager.calculateTotalIncome(); // if stocks included
    }

    private double calculateRealEstateIncome() {
        return GameManager.calculateTotalIncome();
    }

    private double calculateNetWorth() {
        return GameManager.getMoney(); // expand later with asset values
    }

    private String format(double value) {
        return String.format("%,.2f", value);
    }
}