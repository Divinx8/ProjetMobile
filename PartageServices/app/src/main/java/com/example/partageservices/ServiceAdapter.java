package com.example.partageservices;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import java.util.List;

public class ServiceAdapter extends ArrayAdapter<Service> {

    public ServiceAdapter(Context context, List<Service> services) {
        super(context, 0, services);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_service, parent, false);
        }

        Service service = getItem(position);

        TextView tvTitre = convertView.findViewById(R.id.tvTitre);
        TextView tvResume = convertView.findViewById(R.id.tvResume);
        TextView tvPrix = convertView.findViewById(R.id.tvPrix);

        tvTitre.setText(service.getTitre());
        tvResume.setText(service.getResume());
        tvPrix.setText(service.getCoutUnite() + " € par " + service.getUnite());

        return convertView;
    }
}
