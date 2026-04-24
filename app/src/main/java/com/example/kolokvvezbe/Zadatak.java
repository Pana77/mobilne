package com.example.kolokvvezbe;

public class Zadatak {
    private String naziv;
    private String vreme;

    public Zadatak(String naziv, String vreme) {
        this.naziv = naziv;
        this.vreme = vreme;
    }

    // Getteri
    public String getNaziv() { return naziv; }
    public String getVreme() { return vreme; }

    // Setteri
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public void setVreme(String vreme) { this.vreme = vreme; }
}
