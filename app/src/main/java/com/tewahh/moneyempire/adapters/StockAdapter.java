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
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class StockViewHolder extends RecyclerView.ViewHolder {

        TextView name;

        public StockViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.stock_name);
        }
    }
}