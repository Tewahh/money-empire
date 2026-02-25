package com.tewahh.moneyempire.ui.investing;

import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;
import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.ui.adapters.StockAdapter;
import com.tewahh.moneyempire.data.MarketRepository;

public class SharesFragment extends Fragment {

    private RecyclerView recyclerView;
    private StockAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_shares, container, false);

        MarketRepository.initialize();

        recyclerView = root.findViewById(R.id.stock_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new StockAdapter(MarketRepository.getStocks());
        recyclerView.setAdapter(adapter);

        return root;
    }
}