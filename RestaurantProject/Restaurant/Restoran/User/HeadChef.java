package User;

import java.util.Scanner;

public class HeadChef extends User {

    public HeadChef(String adSoyad, String kullaniciAdi, String sifre) {
        super(adSoyad, kullaniciAdi, sifre);
    }

    @Override
    public void ekraniAc(Scanner klavye) {
        while (true) {
            System.out.println("\n=== BAS ASCI PANELI (" + getAdSoyad() + ") ===");
            System.out.println("1. Siparis Sirasini ve Masalari Goruntule (5. Uye Modulu)");
            System.out.println("2. Eksik Malzeme Bildir (5. Uye Modulu)");
            System.out.println("0. Ust Menuye Don");
            Integer secim = tamSayiOku(klavye, "Seciminiz: ");
            if (secim == null) {
                System.out.println("Girdi sonlandirildi. Bas Asci panelinden cikiliyor...");
                return;
            }

            switch (secim) {
                case 1:
                    System.out.println("Mutfak siparis sirasi ekrani ilgili modulle baglanacak.");
                    break;
                case 2:
                    System.out.println("Eksik malzeme bildirim ekrani ilgili modulle baglanacak.");
                    break;
                case 0:
                    System.out.println("Bas Asci panelinden cikiliyor...");
                    return;
                default:
                    System.out.println("Gecersiz secim!");
            }
        }
    }
}
