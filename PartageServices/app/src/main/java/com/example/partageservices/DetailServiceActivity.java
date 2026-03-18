package com.example.partageservices;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class DetailServiceActivity extends AppCompatActivity {

    TextView tvTitre, tvResume, tvPrix, tvDate, tvCoutTotal;
    EditText etQuantite;
    Button btnDate, btnDemander, btnAnnuler;

    String titre, resume, unite;
    double cout;
    String dateChoisie = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_service);

        // Récupérer les données envoyées
        titre = getIntent().getStringExtra("titre");
        resume = getIntent().getStringExtra("resume");
        unite = getIntent().getStringExtra("unite");
        cout = getIntent().getDoubleExtra("cout", 0);

        tvTitre = findViewById(R.id.tvTitre);
        tvResume = findViewById(R.id.tvResume);
        tvPrix = findViewById(R.id.tvPrix);
        tvDate = findViewById(R.id.tvDate);
        tvCoutTotal = findViewById(R.id.tvCoutTotal);
        etQuantite = findViewById(R.id.etQuantite);
        btnDate = findViewById(R.id.btnDate);
        btnDemander = findViewById(R.id.btnDemander);
        btnAnnuler = findViewById(R.id.btnAnnuler);

        tvTitre.setText(titre);
        tvResume.setText(resume);
        tvPrix.setText(cout + " € par " + unite);

        // Bouton date
        btnDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar cal = Calendar.getInstance();
                DatePickerDialog dialog = new DatePickerDialog(
                        DetailServiceActivity.this,
                        (view, year, month, day) -> {
                            dateChoisie = day + "-" + (month+1) + "-" + year;
                            tvDate.setText(dateChoisie);
                        },
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH),
                        cal.get(Calendar.DAY_OF_MONTH)
                );
                dialog.show();
            }
        });

        // Calcul du coût total
        btnDemander.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String qtyStr = etQuantite.getText().toString();
                if (qtyStr.isEmpty() || dateChoisie.isEmpty()) {
                    Toast.makeText(DetailServiceActivity.this,
                            "Remplis la date et la quantité !", Toast.LENGTH_SHORT).show();
                    return;
                }
                int quantite = Integer.parseInt(qtyStr);
                double total = cout * quantite;
                tvCoutTotal.setText("Coût de la réservation: " + total + "€");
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