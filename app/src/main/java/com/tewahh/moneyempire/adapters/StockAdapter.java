package com.tewahh.moneyempire.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.models.Stock;
import com.tewahh.moneyempire.utils.MoneyFormatter;

import java.util.List;

public class StockAdapter extends RecyclerView.Adapter<StockAdapter.StockViewHolder> {

    private List<Stock> list;

    public StockAdapter(List<Stock> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public StockViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_stock, parent, false);
        return new StockViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StockViewHolder holder, int position) {
        Stock stock = list.get(position);

        holder.name.setText(stock.getName());
        holder.icon.setImageResource(stock.getImageResId());

        holder.owned.setText("Owned: " + stock.getAmountOwned());

        holder.totalValue.setText(
                MoneyFormatter.formatWithDollar(stock.getTotalValue())
        );

        double profit = stock.getProfitLoss();
        holder.profit.setText(
                MoneyFormatter.formatWithDollar(profit)
        );

        if (profit >= 0) {
            holder.profit.setTextColor(
                    ContextCompat.getColor(holder.itemView.getContext(),
                            R.color.positive));
        } else {
            holder.profit.setTextColor(
                    ContextCompat.getColor(holder.itemView.getContext(),
                            R.color.negative));
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class StockViewHolder extends RecyclerView.ViewHolder {

        ImageView icon;
        TextView name, owned, totalValue, profit;

        public StockViewHolder(@NonNull View itemView) {
            super(itemView);

            icon = itemView.findViewById(R.id.stock_icon);
            name = itemView.findViewById(R.id.stock_name);
            owned = itemView.findViewById(R.id.stock_owned);
            totalValue = itemView.findViewById(R.id.stock_total_value);
            profit = itemView.findViewById(R.id.stock_profit);
        }
    }
}