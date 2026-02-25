package com.tewahh.moneyempire.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.domain.model.RealEstate;
import com.tewahh.moneyempire.utils.MoneyFormatter;

import java.util.List;

public class RealEstateAdapter extends RecyclerView.Adapter<RealEstateAdapter.ViewHolder> {

    private List<RealEstate> list;

    public RealEstateAdapter(List<RealEstate> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_real_estate, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RealEstate item = list.get(position);

        holder.name.setText(item.getName());
        holder.price.setText("Price: " +
                MoneyFormatter.formatWithDollar(item.getPricePerUnit()));
        holder.owned.setText("Owned: " + item.getAmountOwned());
        holder.value.setText("Total Value: " +
                MoneyFormatter.formatWithDollar(item.getTotalValue()));
        holder.icon.setImageResource(item.getImageResId());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView icon;
        TextView name, price, owned, value;

        ViewHolder(@NonNull View itemView) {
            super(itemView);

            icon = itemView.findViewById(R.id.realestate_icon);
            name = itemView.findViewById(R.id.realestate_name);
            price = itemView.findViewById(R.id.realestate_price);
            owned = itemView.findViewById(R.id.realestate_owned);
            value = itemView.findViewById(R.id.realestate_total_value);
        }
    }
}