package User;

import java.util.ArrayList;
import java.util.Scanner;

public class Manager extends User {
    private ArrayList<Review> degerlendirmeler;

    public Manager(String adSoyad, String kullaniciAdi, String sifre, ArrayList<Review> degerlendirmeler) {
        super(adSoyad, kullaniciAdi, sifre);
        this.degerlendirmeler = degerlendirmeler;
    }

    public void degerlendirmeleriListele() {
        System.out.println("\n--- MUSTERI DEGERLENDIRMELERI ---");
        if (degerlendirmeler.isEmpty()) {
            System.out.println("Henuz degerlendirme bulunmuyor.");
            return;
        }
        for (int i = 0; i < degerlendirmeler.size(); i++) {
            degerlendirmeler.get(i).yorumYazdir(i + 1);
        }
    }

    @Override
    public void ekraniAc(Scanner klavye) {
        while (true) {
            System.out.println("\n=== YONETICI PANELI (" + getAdSoyad() + ") ===");
            System.out.println("1. Stok Takibi ve Tedarikci Siparisi (5. Uye Modulu)");
            System.out.println("2. Musteri Degerlendirmelerini Goruntule");
            System.out.println("0. Ust Menuye Don");
            Integer secim = tamSayiOku(klavye, "Seciminiz: ");
            if (secim == null) {
                System.out.println("Girdi sonlandirildi. Yonetici panelinden cikiliyor...");
                return;
            }

            switch (secim) {
                case 1:
                    System.out.println("Stok ve tedarik ekrani ilgili modulle baglanacak.");
                    break;
                case 2:
                    degerlendirmeleriListele();
                    break;
                case 0:
                    System.out.println("Yonetici panelinden cikiliyor...");
                    return;
                default:
                    System.out.println("Gecersiz secim!");
            }
        }
    }
}
