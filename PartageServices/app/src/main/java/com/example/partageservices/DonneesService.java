package com.example.partageservices;
import java.util.ArrayList;
import java.util.List;
public class DonneesService {
    private static List<Service> services = new ArrayList<>();

    static {
        services.add(new Service("Jardinage", "Realise petites taches de jardinage", "Heures", 10.0));
        services.add(new Service("Maçonnerie", "Realise maçonnerie d'intérieur", "Heures", 12.0));
        services.add(new Service("Plomberie", "Realise plomberie", "Jours", 200.0));
    }

    public static List<Service> getServices() {
        return services;
    }

    public static void ajouterService(Service s) {
        services.add(s);
    }

}
