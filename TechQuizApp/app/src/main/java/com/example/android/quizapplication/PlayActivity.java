package com.example.android.quizapplication;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.CardView;
import android.view.View;
import android.widget.Toast;

public class PlayActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_play);

        // Mobile Application Development quiz
        CardView phy = findViewById(R.id.phy_card);
        phy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent phyIntent = new Intent(PlayActivity.this, MadActivity.class);
                startActivity(phyIntent);
            }
        });

        // Machine Learning quiz
        CardView chem = findViewById(R.id.chem_card);
        chem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent chemIntent = new Intent(PlayActivity.this, MlActivity.class);
                startActivity(chemIntent);
            }
        });

        // Enterprise Jakarta quiz
        CardView bio = findViewById(R.id.bio_card);
        bio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent bioIntent = new Intent(PlayActivity.this, EjActivity.class);
                startActivity(bioIntent);
            }
        });

        // More topics — coming soon placeholder
        CardView more = findViewById(R.id.more_card);
        more.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Patience is the key", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
