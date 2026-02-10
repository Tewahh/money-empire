package com.tewahh.moneyempire.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.managers.PlayerManager;
import com.tewahh.moneyempire.models.Property;

import java.text.DecimalFormat;
import java.util.List;

public class PropertyAdapter extends RecyclerView.Adapter<PropertyAdapter.ViewHolder> {

    List<Property> properties;
    DecimalFormat format = new DecimalFormat("#,###.00");

    public PropertyAdapter(List<Property> properties) {
        this.properties = properties;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_property, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Property p = properties.get(position);

        holder.name.setText(p.name);
        holder.price.setText("Value: $" + format.format(p.price));
        holder.rent.setText("Rent/sec: $" + format.format(p.rentIncome));

        if (!p.owned) {
            holder.button.setText("Buy ($" + format.format(p.price) + ")");
        } else {
            holder.button.setText("Sell ($" + format.format(p.price) + ")");
        }

        holder.button.setOnClickListener(v -> {
            if (!p.owned) {
                if (PlayerManager.spendMoney(p.price)) {
                    p.owned = true;
                    notifyItemChanged(position);
                }
            } else {
                PlayerManager.addMoney(p.price);
                p.owned = false;
                notifyItemChanged(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return properties.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, price, rent;
        Button button;

        public ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.propertyName);
            price = itemView.findViewById(R.id.propertyPrice);
            rent = itemView.findViewById(R.id.propertyRent);
            button = itemView.findViewById(R.id.propertyButton);
        }
    }
}
