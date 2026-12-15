package User;

import java.util.ArrayList;
import java.util.Scanner;

public class Customer extends User {
    private ArrayList<Review> degerlendirmeler;

    public Customer(String adSoyad, String kullaniciAdi, String sifre, ArrayList<Review> degerlendirmeler) {
        super(adSoyad, kullaniciAdi, sifre);
        this.degerlendirmeler = degerlendirmeler;
    }

    public void degerlendirmeEkle(Scanner klavye) {
        Integer puan = tamSayiOku(klavye, "Restoran puaniniz (1-5 arasi): ", 1, 5);
        if (puan == null) {
            return;
        }

        System.out.print("Yorumunuz: ");
        if (!klavye.hasNextLine()) {
            return;
        }
        String yorum = klavye.nextLine().trim();
        try {
            Review yeniYorum = new Review(getAdSoyad(), getKullaniciAdi(), puan, yorum);
            degerlendirmeler.add(yeniYorum);
            System.out.println("Degerlendirmeniz kaydedildi. Tesekkur ederiz!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void ekraniAc(Scanner klavye) {
        while (true) {
            System.out.println("\n=== MUSTERI PANELI (" + getAdSoyad() + ") ===");
            System.out.println("1. Masa Rezervasyonu ve Yemek Siparisi (3. ve 4. Uye Modulu)");
            System.out.println("2. Restoran Degerlendirmesi Yap");
            System.out.println("0. Ust Menuye Don");
            Integer secim = tamSayiOku(klavye, "Seciminiz: ");
            if (secim == null) {
                System.out.println("Girdi sonlandirildi. Musteri panelinden cikiliyor...");
                return;
            }

            switch (secim) {
                case 1:
                    System.out.println("Rezervasyon ve siparis akisi ilgili modulle baglanacak.");
                    break;
                case 2:
                    degerlendirmeEkle(klavye);
                    break;
                case 0:
                    System.out.println("Musteri panelinden cikiliyor...");
                    return;
                default:
                    System.out.println("Gecersiz secim!");
            }
        }
    }
}
