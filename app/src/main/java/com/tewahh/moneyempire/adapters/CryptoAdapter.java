package com.tewahh.moneyempire.adapters;

import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.managers.PlayerManager;
import com.tewahh.moneyempire.models.Crypto;

import java.text.DecimalFormat;
import java.util.List;

public class CryptoAdapter extends RecyclerView.Adapter<CryptoAdapter.ViewHolder> {

    List<Crypto> cryptos;
    DecimalFormat format = new DecimalFormat("#,###.####");

    public CryptoAdapter(List<Crypto> cryptos) {
        this.cryptos = cryptos;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_stock, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int pos) {
        Crypto c = cryptos.get(pos);

        holder.name.setText(c.name);
        holder.price.setText("Price: $" + format.format(c.price));
        holder.owned.setText("Owned: " + format.format(c.ownedAmount));

        holder.buy.setOnClickListener(v -> {
            if (PlayerManager.spendMoney(c.price)) c.ownedAmount += 1;
        });

        holder.sell.setOnClickListener(v -> {
            if (c.ownedAmount >= 1) {
                c.ownedAmount -= 1;
                PlayerManager.addMoney(c.price);
            }
        });
    }

    @Override public int getItemCount() { return cryptos.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, price, owned;
        Button buy, sell;

        ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.stockName);
            price = v.findViewById(R.id.stockPrice);
            owned = v.findViewById(R.id.stockOwned);
            buy = v.findViewById(R.id.buyStock);
            sell = v.findViewById(R.id.sellStock);
        }
    }
}
