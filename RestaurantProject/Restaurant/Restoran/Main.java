import User.Customer;
import User.HeadChef;
import User.Manager;
import User.Review;
import User.User;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private Main() {
    }

    private static class Kayitlar {
        private ArrayList<Review> yorumlar;
        private ArrayList<User> kullanicilar;

        private Kayitlar() {
            yorumlar = new ArrayList<>();
            kullanicilar = new ArrayList<>();
            kullanicilar.add(new Customer("Ayse Yilmaz", "ayse", "1234", yorumlar));
            kullanicilar.add(new HeadChef("Ali Demir", "asci", "5678"));
            kullanicilar.add(new Manager("Mehmet Kaya", "admin", "9999", yorumlar));
        }
    }

    public static void main(String[] args) {
        Scanner klavye = new Scanner(System.in);
        Kayitlar kayitlar = new Kayitlar();

        while (true) {
            System.out.println("\n=== ANA MENU ===");
            System.out.println("1. Giris yap");
            System.out.println("2. Musteri kaydi");
            System.out.println("0. Cikis");
            String secim = satirOku(klavye, "Seciminiz: ");

            if (secim == null || secim.equals("0")) {
                break;
            }
            if (secim.equals("1")) {
                girisYap(klavye, kayitlar.kullanicilar);
            } else if (secim.equals("2")) {
                musteriKaydet(klavye, kayitlar.kullanicilar, kayitlar.yorumlar);
            } else {
                System.out.println("Gecersiz secim!");
            }
        }
        klavye.close();
    }

    private static void girisYap(Scanner klavye, ArrayList<User> kullanicilar) {
        String kullaniciAdi = satirOku(klavye, "Kullanici adi: ");
        if (kullaniciAdi == null) {
            return;
        }
        String sifre = satirOku(klavye, "Sifre: ");
        if (sifre == null) {
            return;
        }

        User kullanici = kullaniciBul(kullanicilar, kullaniciAdi, sifre);
        if (kullanici != null) {
            kullanici.ekraniAc(klavye);
        } else {
            System.out.println("Kullanici adi veya sifre hatali.");
        }
    }

    private static void musteriKaydet(Scanner klavye, ArrayList<User> kullanicilar,
                                      ArrayList<Review> yorumlar) {
        String adSoyad = satirOku(klavye, "Ad soyad: ");
        if (adSoyad == null) {
            return;
        }
        String kullaniciAdi = satirOku(klavye, "Kullanici adi: ");
        if (kullaniciAdi == null) {
            return;
        }
        String sifre = satirOku(klavye, "Sifre: ");
        if (sifre == null) {
            return;
        }

        if (adSoyad.isEmpty() || kullaniciAdi.isEmpty() || sifre.isEmpty()) {
            System.out.println("Kayit bilgileri bos olamaz.");
        } else if (kullaniciBul(kullanicilar, kullaniciAdi) != null) {
            System.out.println("Bu kullanici adi zaten kullaniliyor.");
        } else {
            kullanicilar.add(new Customer(adSoyad, kullaniciAdi, sifre, yorumlar));
            System.out.println("Musteri kaydi tamamlandi. Giris yapabilirsiniz.");
        }
    }

    private static User kullaniciBul(ArrayList<User> kullanicilar, String kullaniciAdi) {
        for (User kullanici : kullanicilar) {
            if (kullanici.getKullaniciAdi().equals(kullaniciAdi)) {
                return kullanici;
            }
        }
        return null;
    }

    private static User kullaniciBul(ArrayList<User> kullanicilar, String kullaniciAdi, String sifre) {
        User kullanici = kullaniciBul(kullanicilar, kullaniciAdi);
        if (kullanici != null && kullanici.sifreDogrula(sifre)) {
            return kullanici;
        }
        return null;
    }

    private static String satirOku(Scanner klavye, String mesaj) {
        System.out.print(mesaj);
        if (!klavye.hasNextLine()) {
            return null;
        }
        return klavye.nextLine().trim();
    }
}
