package com.tewahh.moneyempire.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.domain.model.Crypto;
import com.tewahh.moneyempire.utils.MoneyFormatter;

import java.util.List;

public class CryptoAdapter extends RecyclerView.Adapter<CryptoAdapter.CryptoViewHolder> {

    private List<Crypto> cryptoList;

    public CryptoAdapter(List<Crypto> cryptoList) {
        this.cryptoList = cryptoList;
    }

    @NonNull
    @Override
    public CryptoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_crypto, parent, false);
        return new CryptoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CryptoViewHolder holder, int position) {
        Crypto crypto = cryptoList.get(position);

        holder.name.setText(crypto.getName());
        holder.price.setText("Price: " +
                MoneyFormatter.formatWithDollar(crypto.getPricePerUnit()));
        holder.owned.setText("Owned: " + crypto.getAmountOwned());
        holder.value.setText("Total Value: " +
                MoneyFormatter.formatWithDollar(crypto.getTotalValue()));
        holder.icon.setImageResource(crypto.getImageResId());
    }

    @Override
    public int getItemCount() {
        return cryptoList.size();
    }

    static class CryptoViewHolder extends RecyclerView.ViewHolder {

        ImageView icon;
        TextView name, price, owned, value;

        public CryptoViewHolder(@NonNull View itemView) {
            super(itemView);

            icon = itemView.findViewById(R.id.crypto_icon);
            name = itemView.findViewById(R.id.crypto_name);
            price = itemView.findViewById(R.id.crypto_price);
            owned = itemView.findViewById(R.id.crypto_owned);
            value = itemView.findViewById(R.id.crypto_total_value);
        }
    }
}