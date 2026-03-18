package com.example.partageservices;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProposerServiceActivity extends AppCompatActivity {

    EditText etTitre, etResume, etCout;
    Spinner spinnerUnite;
    Button btnCreer, btnAnnuler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proposer_service);

        etTitre = findViewById(R.id.etTitre);
        etResume = findViewById(R.id.etResume);
        etCout = findViewById(R.id.etCout);
        spinnerUnite = findViewById(R.id.spinnerUnite);
        btnCreer = findViewById(R.id.btnCreer);
        btnAnnuler = findViewById(R.id.btnAnnuler);

        // Remplir le Spinner avec Heures / Jours
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Heures", "Jours"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerUnite.setAdapter(adapter);

        btnCreer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String titre = etTitre.getText().toString();
                String resume = etResume.getText().toString();
                String unite = spinnerUnite.getSelectedItem().toString();
                double cout = Double.parseDouble(etCout.getText().toString());

                Service s = new Service(titre, resume, unite, cout);
                DonneesService.ajouterService(s);

                Toast.makeText(ProposerServiceActivity.this,
                        "Service créé !", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        btnAnnuler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
