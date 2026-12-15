package User;

import java.util.Scanner;

public abstract class User {
    private String adSoyad;
    private String kullaniciAdi;
    private String sifre;

    public User(String adSoyad, String kullaniciAdi, String sifre) {
        this.adSoyad = adSoyad;
        this.kullaniciAdi = kullaniciAdi;
        this.sifre = sifre;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public boolean sifreDogrula(String girilenSifre) {
        return this.sifre.equals(girilenSifre);
    }

    protected static Integer tamSayiOku(Scanner klavye, String mesaj) {
        while (true) {
            System.out.print(mesaj);
            if (!klavye.hasNextLine()) {
                return null;
            }
            String giris = klavye.nextLine().trim();
            try {
                return Integer.parseInt(giris);
            } catch (NumberFormatException e) {
                System.out.println("Lutfen sayisal bir deger girin.");
            }
        }
    }

    protected static Integer tamSayiOku(Scanner klavye, String mesaj, int enAz, int enCok) {
        while (true) {
            Integer sayi = tamSayiOku(klavye, mesaj);
            if (sayi == null || (sayi >= enAz && sayi <= enCok)) {
                return sayi;
            }
            System.out.println("Lutfen " + enAz + " ile " + enCok + " arasinda bir puan girin.");
        }
    }

    public abstract void ekraniAc(Scanner klavye);
}
