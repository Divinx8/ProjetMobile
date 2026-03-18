package com.example.partageservices;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class RechercheServiceActivity extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recherche_service);

        listView = findViewById(R.id.listViewServices);

        List<Service> services = DonneesService.getServices();

        ServiceAdapter adapter = new ServiceAdapter(this, services);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Service serviceChoisi = DonneesService.getServices().get(position);
                Intent intent = new Intent(RechercheServiceActivity.this, DetailServiceActivity.class);
                intent.putExtra("titre", serviceChoisi.getTitre());
                intent.putExtra("resume", serviceChoisi.getResume());
                intent.putExtra("unite", serviceChoisi.getUnite());
                intent.putExtra("cout", serviceChoisi.getCoutUnite());
                startActivity(intent);
            }
        });
    }
}