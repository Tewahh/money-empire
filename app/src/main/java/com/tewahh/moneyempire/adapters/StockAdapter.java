package com.tewahh.moneyempire.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.models.Stock;
import com.tewahh.moneyempire.utils.MoneyFormatter;

import java.util.List;

public class StockAdapter extends RecyclerView.Adapter<StockAdapter.StockViewHolder> {

    private List<Stock> stockList;

    public StockAdapter(List<Stock> stockList) {
        this.stockList = stockList;
    }

    @NonNull
    @Override
    public StockViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.component_stock_item, parent, false);
        return new StockViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StockViewHolder holder, int position) {
        Stock stock = stockList.get(position);
        holder.name.setText(stock.getName());
        holder.totalPrice.setText(MoneyFormatter.formatWithDollar(stock.getTotalValue()));
        holder.amount.setText("Owned: " + stock.getAmountOwned());
        holder.image.setImageResource(stock.getImageResId());

        // Set availability
        if(stock.getAmountOwned() >= stock.getTotalAvailable()) {
            holder.available.setText("Company Sold");
            holder.available.setTextColor(holder.available.getContext().getResources().getColor(R.color.red_loss));
        } else {
            holder.available.setText("Available");
            holder.available.setTextColor(holder.available.getContext().getResources().getColor(R.color.green_profit));
        }
    }

    @Override
    public int getItemCount() {
        return stockList.size();
    }

    static class StockViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, amount, totalPrice, available;

        public StockViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.stock_image);
            name = itemView.findViewById(R.id.stock_name);
            amount = itemView.findViewById(R.id.stock_amount);
            totalPrice = itemView.findViewById(R.id.stock_total_price);
            available = itemView.findViewById(R.id.stock_available);
        }
    }
}