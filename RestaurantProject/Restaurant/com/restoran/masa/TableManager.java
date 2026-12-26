package com.restoran.masa;

import com.restoran.rezervasyon.Reservation;
import java.util.ArrayList;
import java.util.Scanner;

public class TableManager {
    private static final int OTURUM_SURESI_DK = 75;
    private ArrayList<Table> masalar;

    public TableManager() {
        masalar = new ArrayList<>();
        masalariOlustur();
    }

    // 15 adet 2 kişilik, 10 adet 4 kişilik, 5 adet 6 kişilik masa oluşturur (toplam 30 masa)
    private void masalariOlustur() {
        for (int i = 1; i <= 15; i++) {
            String kimlik = (i < 10) ? "K2-0" + i : "K2-" + i;
            masalar.add(new Table(kimlik, i, 2));
        }

        for (int i = 1; i <= 10; i++) {
            String kimlik = (i < 10) ? "K4-0" + i : "K4-" + i;
            masalar.add(new Table(kimlik, i, 4));
        }

        for (int i = 1; i <= 5; i++) {
            String kimlik = "K6-0" + i;
            masalar.add(new Table(kimlik, i, 6));
        }
    }

    // Kişi sayısına göre gereken masa kapasitesini belirler (Örn: 5 kişi -> 6 kişilik)
    public int gerekenKapasite(int kisiSayisi) {
        if (kisiSayisi >= 1 && kisiSayisi <= 2) {
            return 2;
        } else if (kisiSayisi >= 3 && kisiSayisi <= 4) {
            return 4;
        } else if (kisiSayisi >= 5 && kisiSayisi <= 6) {
            return 6;
        }
        return -1;
    }

    // Seçilen tarih ve saatte (75 dk oturum süresine göre) masa boş mu kontrol eder
    public boolean masaMusaitMi(String masaId, String tarih, int baslangicDakika, ArrayList<Reservation> rezervasyonlar) {
        int bitisDakika = baslangicDakika + OTURUM_SURESI_DK;

        for (int i = 0; i < rezervasyonlar.size(); i++) {
            Reservation r = rezervasyonlar.get(i);

            if (r.isAktif() && r.getMasaId().equalsIgnoreCase(masaId) && r.getTarih().equals(tarih)) {
                int rezBaslangic = r.getBaslangicDakika();
                int rezBitis = rezBaslangic + OTURUM_SURESI_DK;

                // Zaman aralığı çakışması varsa masa doludur
                if (rezBaslangic < bitisDakika && rezBitis > baslangicDakika) {
                    return false;
                }
            }
        }
        return true;
    }

    // 2, 4 ve 6 kişilik masaları terminalde yan yana yazdırır
    public void tabloyuGoster(String tarih, int baslangicDakika, ArrayList<Reservation> rezervasyonlar) {
        ArrayList<Table> ikiKisilikler = new ArrayList<>();
        ArrayList<Table> dortKisilikler = new ArrayList<>();
        ArrayList<Table> altiKisilikler = new ArrayList<>();

        for (int i = 0; i < masalar.size(); i++) {
            Table m = masalar.get(i);
            if (m.getKapasite() == 2) {
                ikiKisilikler.add(m);
            } else if (m.getKapasite() == 4) {
                dortKisilikler.add(m);
            } else if (m.getKapasite() == 6) {
                altiKisilikler.add(m);
            }
        }

        System.out.println("\n==================== MASA DURUMU ====================");
        System.out.printf("%-16s | %-16s | %-16s%n", "2 KİŞİLİK", "4 KİŞİLİK", "6 KİŞİLİK");
        System.out.println("-----------------------------------------------------");

        for (int i = 0; i < 15; i++) {
            String col1 = satirMetni(ikiKisilikler, i, tarih, baslangicDakika, rezervasyonlar);
            String col2 = satirMetni(dortKisilikler, i, tarih, baslangicDakika, rezervasyonlar);
            String col3 = satirMetni(altiKisilikler, i, tarih, baslangicDakika, rezervasyonlar);

            System.out.printf("%-16s | %-16s | %-16s%n", col1, col2, col3);
        }
        System.out.println("=====================================================\n");
    }

    private String satirMetni(ArrayList<Table> liste, int index, String tarih, int dakika, ArrayList<Reservation> rezervasyonlar) {
        if (index >= liste.size()) {
            return "";
        }
        Table m = liste.get(index);
        boolean bos = masaMusaitMi(m.getId(), tarih, dakika, rezervasyonlar);
        return m.getId() + (bos ? " [BOŞ]" : " [DOLU]");
    }

    // Kullanıcıdan bilgileri alır, uygun masaları listeler ve Üye 4'e masa kimliğini döndürür
    public String masaSecimEkrani(Scanner scanner, ArrayList<Reservation> rezervasyonlar) {
        System.out.print("Kişi sayısı (1-6): ");
        int kisiSayisi;
        try {
            kisiSayisi = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Lütfen geçerli bir sayı girin.");
            return null;
        }

        int hedefKapasite = gerekenKapasite(kisiSayisi);
        if (hedefKapasite == -1) {
            System.out.println("Geçersiz kişi sayısı. 1 ile 6 arasında bir değer girin.");
            return null;
        }

        System.out.print("Tarih (Örn: 15.12.2026): ");
        String tarih = scanner.nextLine().trim();

        System.out.print("Saat (Örn: 19:30): ");
        String saatMetni = scanner.nextLine().trim();
        int istenenDakika = saatiDakikayaCevir(saatMetni);
        if (istenenDakika == -1) {
            System.out.println("Geçersiz saat formatı. Lütfen SS:DD şeklinde girin (Örn: 19:30).");
            return null;
        }

        tabloyuGoster(tarih, istenenDakika, rezervasyonlar);

        ArrayList<Table> uygunMasalar = new ArrayList<>();
        for (int i = 0; i < masalar.size(); i++) {
            Table m = masalar.get(i);
            if (m.getKapasite() == hedefKapasite && masaMusaitMi(m.getId(), tarih, istenenDakika, rezervasyonlar)) {
                uygunMasalar.add(m);
            }
        }

        if (uygunMasalar.isEmpty()) {
            System.out.println("Bu tarih ve saatte uygun boş masa kalmadı.");
            return null;
        }

        System.out.print(kisiSayisi + " kişi için uygun masalar: ");
        for (int i = 0; i < uygunMasalar.size(); i++) {
            System.out.print(uygunMasalar.get(i).getId() + " ");
        }
        System.out.println();

        System.out.print("Seçmek istediğiniz masa kodu (Örn: K6-02): ");
        String secilenId = scanner.nextLine().trim();

        for (int i = 0; i < uygunMasalar.size(); i++) {
            if (uygunMasalar.get(i).getId().equalsIgnoreCase(secilenId)) {
                return uygunMasalar.get(i).getId();
            }
        }

        System.out.println("Hatalı, dolu veya kişi sayısına uygun olmayan bir masa seçtiniz.");
        return null;
    }

    // "19:30" gibi girilen saati 19*60 + 30 = 1170 dakikaya çevirir
    public int saatiDakikayaCevir(String saat) {
        String[] parcalar = saat.split(":");
        if (parcalar.length != 2) {
            return -1;
        }
        try {
            int sa = Integer.parseInt(parcalar[0].trim());
            int dk = Integer.parseInt(parcalar[1].trim());
            if (sa < 0 || sa > 23 || dk < 0 || dk > 59) {
                return -1;
            }
            return (sa * 60) + dk;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public ArrayList<Table> getMasalar() {
        return masalar;
    }
}