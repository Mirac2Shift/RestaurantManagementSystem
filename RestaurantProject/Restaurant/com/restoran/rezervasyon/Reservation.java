package com.restoran.rezervasyon;

public class Reservation {
    private String masaId;
    private String tarih;
    private int baslangicDakika;
    private boolean aktif;

    public Reservation(String masaId, String tarih, int baslangicDakika, boolean aktif) {
        this.masaId = masaId;
        this.tarih = tarih;
        this.baslangicDakika = baslangicDakika;
        this.aktif = aktif;
    }

    public String getMasaId() {
        return masaId;
    }

    public String getTarih() {
        return tarih;
    }

    public int getBaslangicDakika() {
        return baslangicDakika;
    }

    public boolean isAktif() {
        return aktif;
    }
}