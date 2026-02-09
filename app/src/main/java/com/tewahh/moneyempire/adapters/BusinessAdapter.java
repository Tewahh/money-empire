package com.tewahh.moneyempire.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.managers.PlayerManager;
import com.tewahh.moneyempire.models.Business;

import java.text.DecimalFormat;
import java.util.List;

public class BusinessAdapter extends RecyclerView.Adapter<BusinessAdapter.ViewHolder> {

    List<Business> businesses;
    DecimalFormat format = new DecimalFormat("#,###.00");

    public BusinessAdapter(List<Business> businesses) {
        this.businesses = businesses;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_business, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Business b = businesses.get(position);

        holder.name.setText(b.name);
        holder.level.setText("Level: " + b.level);
        holder.income.setText("Income/sec: $" + format.format(b.getIncome()));

        holder.button.setText(b.level == 0 ?
                "Buy ($" + format.format(b.getUpgradeCost()) + ")" :
                "Upgrade ($" + format.format(b.getUpgradeCost()) + ")");

        holder.button.setOnClickListener(v -> {
            if (PlayerManager.spendMoney(b.getUpgradeCost())) {
                b.level++;
                notifyItemChanged(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return businesses.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, level, income;
        Button button;

        public ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.businessName);
            level = itemView.findViewById(R.id.businessLevel);
            income = itemView.findViewById(R.id.businessIncome);
            button = itemView.findViewById(R.id.buyUpgradeButton);
        }
    }
}
