package com.tewahh.moneyempire.ui.investing;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.tewahh.moneyempire.R;

public class RealEstateFragment extends Fragment {

    public RealEstateFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_real_estate, container, false);
    }
}
