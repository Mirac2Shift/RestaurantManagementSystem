import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class KitchenManager extends BaseManager {
    private ArrayList<Order> siparisSirasi;
    private IBildirilebilir depoBildirimHatti;

    // constructor: super ile üst sınıfı başlatır, depoya bağlanır
    public KitchenManager(IBildirilebilir depoBildirimHatti) {
        super("Bas Asci - Mutfak ve Siparis Ekrani");
        this.siparisSirasi = new ArrayList<>();
        this.depoBildirimHatti = depoBildirimHatti;
        ornekSiparisleriYukle(); // Mutfak açıldığında test edebilmek için örnek siparişler
    }

    // Mutfak açıldığında test edebilmek için örnek siparişler
    private void ornekSiparisleriYukle() {
        Order s1 = new Order(5, "Iskender");
        s1.urunEkle("Ayran");
        siparisEkle(s1);

        Order s2 = new Order(12, "Tavuklu Makarna");
        s2.urunEkle("Kola");
        siparisEkle(s2);
    }

    //overloading: Hazır bir Order nesnesini sıraya ekler
    public void siparisEkle(Order yeniSiparis) {
        this.siparisSirasi.add(yeniSiparis);
    }

    // overloading : Masa no ve tek yemek adıyla hızlı sipariş ekler
    public void siparisEkle(int masaNo, String tekUrun) {
        Order yeniSiparis = new Order(masaNo, tekUrun);
        this.siparisSirasi.add(yeniSiparis);
    }

    public void siparisSirasiniGoster() {
        System.out.println("\n--- MUTFAK SIPARIS SIRASI ---");
        if (this.siparisSirasi.isEmpty()) {
            System.out.println("Bekleyen siparis yok.");
            return;
        }
        for (Order s : this.siparisSirasi) {
            s.bilgiYazdir();
        }
    }

    public void masaSiparisleriniGoster(int masaNo) {
        System.out.println("\n--- MASA " + masaNo + " SIPARISLERI ---");
        boolean bulundu = false; // Masa numarasına ait sipariş bulunup bulunmadığını kontrol etmek için
        for (Order s : this.siparisSirasi) {
            if (s.getMasaNo() == masaNo) {
                s.bilgiYazdir();
                bulundu = true;
            }
        }
        if (!bulundu) { // sipariş bulunmadiysa
            System.out.println("Masa " + masaNo + " icin kayitli siparis yok.");
        }
    }

    public void siparisDurumuGuncelle(int siparisNo, String yeniDurum) {
        for (Order s : this.siparisSirasi) {
            if (s.getSiparisNo() == siparisNo) {
                s.setDurum(yeniDurum);
                System.out.println("Siparis #" + siparisNo + " durumu '" + yeniDurum + "' olarak guncellendi.");
                return;
            }
        }
        throw new IllegalArgumentException("Hata: #" + siparisNo + " numarali siparis bulunamadi!"); // Sipariş bulunamadıysa hata fırlat
    }

    // mutfaktan depoya eksik malzeme alarmı gönderir
    public void eksikMalzemeIste(String malzemeAdi) {
        this.depoBildirimHatti.eksikMalzemeBildir(malzemeAdi);
    }

    // BaseManager'dan gelen zorunlu soyut metot (Override)
    @Override
    public void menuGoster() {
        Scanner scanner = new Scanner(System.in);
        boolean devam = true;

        while (devam) {
            baslikYazdir();
            System.out.println("1 - Tum Siparis Sirasini Gor");
            System.out.println("2 - Masa Numarasina Gore Siparis Ara");
            System.out.println("3 - Siparis Durumunu Guncelle");
            System.out.println("4 - Yeni Siparis Ekle");
            System.out.println("5 - Depoya Eksik Malzeme Bildir");
            System.out.println("0 - Ust Menuye Don");
            System.out.print("Seciminiz: ");

            try {
                int secim = scanner.nextInt();
                scanner.nextLine();

                switch (secim) {
                    case 1:
                        siparisSirasiniGoster();
                        break;
                    case 2:
                        System.out.print("Hangi masa (1-30)?: ");
                        int arananMasa = scanner.nextInt();
                        scanner.nextLine();
                        masaSiparisleriniGoster(arananMasa);
                        break;
                    case 3:
                        System.out.print("Siparis No (ornek: 101): ");
                        int siparisNo = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Yeni Durum (Hazirlaniyor / Hazir): ");
                        String yeniDurum = scanner.nextLine();
                        siparisDurumuGuncelle(siparisNo, yeniDurum);
                        break;
                    case 4:
                        System.out.print("Masa No (1-30): ");
                        int masaNo = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Yemek Adi (ornek: Domates Corbasi): ");
                        String yemek = scanner.nextLine();
                        siparisEkle(masaNo, yemek);
                        System.out.println("Siparis mutfak sirasina eklendi!");
                        break;
                    case 5:
                        System.out.print("Eksik olan malzeme adi (ornek: Domates): ");
                        String eksikMalzeme = scanner.nextLine();
                        eksikMalzemeIste(eksikMalzeme);
                        break;
                    case 0:
                        devam = false;
                        break;
                    default:
                        System.out.println("Gecersiz secim! Lutfen 0-5 arasi bir sayi girin.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Hata: Lutfen harf degil, gecerli bir sayi girin!");
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}