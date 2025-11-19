package com.example.tp7;

public class Offre {
    private int id;
    private String poste;
    private String Description;

    public Offre(int id ,String poste,String Description) {
        this.id = id;
        this.poste=poste;
        this.Description=Description;
    }

    public int getId() {
        return id;
    }

    public String getPoste() {
        return poste;
    }

    public String getDescription() {
        return Description;
    }
}
