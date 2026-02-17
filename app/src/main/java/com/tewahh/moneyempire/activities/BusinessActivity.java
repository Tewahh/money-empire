package com.tewahh.moneyempire.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.adapters.BusinessAdapter;
import com.tewahh.moneyempire.managers.BusinessManager;

public class BusinessActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_business);

        BusinessManager.initBusinesses();

        RecyclerView recycler = findViewById(R.id.businessRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(new BusinessAdapter(BusinessManager.businesses));
    }
}
