package com.tewahh.moneyempire.ui.investing;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.adapters.RealEstateAdapter;
import com.tewahh.moneyempire.models.RealEstate;
import java.util.ArrayList;
import java.util.List;

public class RealEstateFragment extends Fragment {

    private RecyclerView recyclerView;
    private RealEstateAdapter adapter;
    private List<RealEstate> realEstateList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_real_estate, container, false);

        recyclerView = view.findViewById(R.id.realestate_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new RealEstateAdapter(realEstateList);
        recyclerView.setAdapter(adapter);

        return view;
    }
}