package com.example.partageservices;

public class Service {
    private String titre;
    private String resume;
    private String unite; // "Heures" ou "Jours"
    private double coutUnite;

    public Service(String titre, String resume, String unite, double coutUnite) {
        this.titre = titre;
        this.resume = resume;
        this.unite = unite;
        this.coutUnite = coutUnite;
    }

    public String getTitre() { return titre; }
    public String getResume() { return resume; }
    public String getUnite() { return unite; }
    public double getCoutUnite() { return coutUnite; }
}
