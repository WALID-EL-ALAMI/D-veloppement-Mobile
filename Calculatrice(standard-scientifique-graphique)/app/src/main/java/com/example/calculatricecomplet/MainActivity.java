package com.example.calculatricecomplet;

import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Accueil Calculatrice");
        }

        findViewById(R.id.btnGoStandard).setOnClickListener(v -> 
            startActivity(new Intent(this, StandardActivity.class))
        );

        findViewById(R.id.btnGoScientific).setOnClickListener(v -> 
            startActivity(new Intent(this, ScientificActivity.class))
        );

        findViewById(R.id.btnGoGraphical).setOnClickListener(v -> 
            startActivity(new Intent(this, GraphicalActivity.class))
        );
    }
}
