package com.tewahh.moneyempire.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.managers.PlayerManager;
import com.tewahh.moneyempire.models.Stock;

import java.text.DecimalFormat;
import java.util.List;

public class StockAdapter extends RecyclerView.Adapter<StockAdapter.ViewHolder> {

    List<Stock> stocks;
    DecimalFormat format = new DecimalFormat("#,###.00");

    public StockAdapter(List<Stock> stocks) {
        this.stocks = stocks;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_stock, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Stock s = stocks.get(position);

        holder.name.setText(s.name);
        holder.price.setText("Price: $" + format.format(s.price));
        holder.owned.setText("Owned: " + s.ownedShares + " shares");

        holder.buy.setOnClickListener(v -> {
            if (PlayerManager.spendMoney(s.price)) {
                s.ownedShares++;
                notifyItemChanged(position);
            }
        });

        holder.sell.setOnClickListener(v -> {
            if (s.ownedShares > 0) {
                s.ownedShares--;
                PlayerManager.addMoney(s.price);
                notifyItemChanged(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return stocks.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, price, owned;
        Button buy, sell;

        public ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.stockName);
            price = itemView.findViewById(R.id.stockPrice);
            owned = itemView.findViewById(R.id.stockOwned);
            buy = itemView.findViewById(R.id.buyStock);
            sell = itemView.findViewById(R.id.sellStock);
        }
    }
}
