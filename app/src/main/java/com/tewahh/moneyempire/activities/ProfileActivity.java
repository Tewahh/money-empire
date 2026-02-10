package com.tewahh.moneyempire.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.tewahh.moneyempire.R;
import com.tewahh.moneyempire.managers.PlayerManager;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView profileText = findViewById(R.id.profileStats);
        profileText.setText(
            "Level: " + PlayerManager.getLevel() +
            "\nMoney: $" + PlayerManager.getMoney() +
            "\nPrestige: " + PlayerManager.getPrestige()
        );
    }
}
