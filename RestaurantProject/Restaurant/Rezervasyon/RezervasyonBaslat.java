package Rezervasyon;

import java.util.Random;
import java.util.Scanner;

public class RezervasyonBaslat {
    public static void main(String[] argumanlar) {
        Scanner okuyucu = new Scanner(System.in);
        int masa = 4;
        String siparis = "1 ayran";

        baslikYaz("MASA REZERVASYONU");
        int saat = sayiOku(okuyucu, "Saat: ");
        if (saat == -1) {
            return;
        }
        int dakika = sayiOku(okuyucu, "Dakika: ");
        if (dakika == -1) {
            return;
        }

        int rezervasyonDakikasi = saat * 60 + dakika;

        Random rastgele = new Random();
        int girisKodu = 1000 + rastgele.nextInt(9000);
        int cikisKodu = 1000 + rastgele.nextInt(9000);
        while (girisKodu == cikisKodu) {
            cikisKodu = 1000 + rastgele.nextInt(9000);
        }

        baslikYaz("REZERVASYON KODLARI");
        System.out.println("Rezervasyon onaylandı. Masa " + masa);
        System.out.println("Giriş kodu: " + girisKodu);
        System.out.println("Çıkış kodu: " + cikisKodu);

        int gelisDakikasi = -1;
        while (gelisDakikasi == -1) {
            int secim = gelisSecimi(okuyucu);
            int gelis;
            if (secim == 0) {
                return;
            } else if (secim == 1) {
                gelis = rezervasyonDakikasi - 10;
            } else if (secim == 2) {
                gelis = rezervasyonDakikasi;
            } else if (secim == 3) {
                gelis = rezervasyonDakikasi + 10;
            } else {
                System.out.println("Geçersiz seçim.");
                continue;
            }

            if (gelis < rezervasyonDakikasi) {
                System.out.println("Erken geldiniz. Rezervasyon saati henüz gelmedi.");
                continue;
            }
            if (gelis >= 1440) {
                System.out.println("Rezervasyon günü sona erdi.");
                continue;
            }
            System.out.printf("Geliş saati: %02d:%02d%n", gelis / 60, gelis % 60);
            int kod = -1;
            while (kod != girisKodu) {
                System.out.print("Giriş kodu: ");
                if (!okuyucu.hasNextLine()) {
                    return;
                }
                kod = sayiOku(okuyucu, "");
                if (kod != girisKodu) {
                    System.out.println("Giriş kodu yanlış. Tekrar dene.");
                }
            }
            gelisDakikasi = gelis;
        }

        baslikYaz("MASA HAZIR");
        System.out.println("Giriş onaylandı. Masa " + masa + " dolu.");
        System.out.println("Ön sipariş: " + siparis);

        int bitisDakikasi = gelisDakikasi + 75;
        while (true) {
            baslikYaz("ÇIKIŞ GİŞESİ");
            System.out.println("1. Çıkış kodunu gir");
            System.out.println("2. Oturumun sonuna geç");
            System.out.println("0. Programı kapat");
            System.out.print("Seçiminiz: ");
            if (!okuyucu.hasNextLine()) {
                return;
            }

            int secim = sayiOku(okuyucu, "");
            if (secim == 0) {
                return;
            }
            if (secim == 1) {
                int kod = sayiOku(okuyucu, "Çıkış kodu: ");
                if (kod == cikisKodu) {
                    baslikYaz("İYİ GÜNLER");
                    System.out.println("Çıkış onaylandı. Masa " + masa + " boş.");
                    return;
                }
                System.out.println("Çıkış kodu yanlış.");
            } else if (secim == 2) {
                baslikYaz("OTURUM SONA ERDİ");
                if (bitisDakikasi >= 1440) {
                    System.out.println("Rezervasyon günü sona erdi. Masa " + masa + " boş.");
                } else {
                    System.out.printf("75 dakika doldu. Saat %02d:%02d. Masa %d boş.%n",
                            bitisDakikasi / 60, bitisDakikasi % 60, masa);
                }
                return;
            } else {
                System.out.println("Geçersiz seçim.");
            }
        }
    }

    private static int gelisSecimi(Scanner okuyucu) {
        baslikYaz("GİRİŞ GİŞESİ");
        System.out.println("1. Erken gel");
        System.out.println("2. Zamanında gel");
        System.out.println("3. Geç gel");
        System.out.println("0. Programı kapat");
        System.out.print("Seçiminiz: ");
        if (!okuyucu.hasNextLine()) {
            return 0;
        }
        return sayiOku(okuyucu, "");
    }

    private static void baslikYaz(String baslik) {
        System.out.println();
        System.out.println("-------o-------");
        System.out.println("  " + baslik);
        System.out.println("-------o-------");
    }

    private static int sayiOku(Scanner okuyucu, String mesaj) {
        System.out.print(mesaj);
        if (!okuyucu.hasNextInt()) {
            if (okuyucu.hasNextLine()) {
                okuyucu.nextLine();
            }
            System.out.println("Bir tam sayı girin.");
            return -1;
        }
        int sayi = okuyucu.nextInt();
        if (okuyucu.hasNextLine()) {
            okuyucu.nextLine();
        }
        return sayi;
    }
}
