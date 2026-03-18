package com.example.partageservices;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnMesServices, btnMesDemandes, btnChercherService, btnProposerService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMesServices = findViewById(R.id.btnMesServices);
        btnMesDemandes = findViewById(R.id.btnMesDemandes);
        btnChercherService = findViewById(R.id.btnChercherService);
        btnProposerService = findViewById(R.id.btnProposerService);

        btnChercherService.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, RechercheServiceActivity.class);
                startActivity(intent);
            }
        });

        btnProposerService.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ProposerServiceActivity.class);
                startActivity(intent);
            }
        });
    }
}