package com.tewahh.moneyempire.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.core.EconomyManager;
import com.tewahh.moneyempire.data.PlayerRepository;
import com.tewahh.moneyempire.domain.model.Stock;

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

        int owned = PlayerRepository.getOwnedAmount(stock.getId());
        holder.owned.setText("Owned: " + owned);

        holder.btnBuy.setOnClickListener(v -> {
            if (EconomyManager.buy(stock, 1)) {
                notifyItemChanged(position);
            }
        });

        holder.btnSell.setOnClickListener(v -> {
            if (EconomyManager.sell(stock, 1)) {
                notifyItemChanged(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // ================= VIEW HOLDER =================

    static class StockViewHolder extends RecyclerView.ViewHolder {

        ImageView icon;
        TextView name, owned, totalValue, profit;
        Button btnBuy, btnSell;

        public StockViewHolder(@NonNull View itemView) {
            super(itemView);

            icon = itemView.findViewById(R.id.stock_icon);
            name = itemView.findViewById(R.id.stock_name);
            owned = itemView.findViewById(R.id.stock_owned);
            totalValue = itemView.findViewById(R.id.stock_total_value);
            profit = itemView.findViewById(R.id.stock_profit);

            btnBuy = itemView.findViewById(R.id.btnBuy);
            btnSell = itemView.findViewById(R.id.btnSell);
        }
    }
}