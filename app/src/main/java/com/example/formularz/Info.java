package com.example.formularz;

import java.util.Date;

public class Info {
    private String imie;
    private String gatunek;
    private String ileLat;
    private String celWizyty;
    private String godzina;

    public Info(String imie, String godzina, String celWizyty, String ileLat, String gatunek) {
        this.imie = imie;
        this.godzina = godzina;
        this.celWizyty = celWizyty;
        this.ileLat = ileLat;
        this.gatunek = gatunek;
    }

    @Override
    public String toString() {
        return
                imie + ", " + gatunek + ", " + ileLat + ", " + celWizyty + ", " + godzina;
    }
}
