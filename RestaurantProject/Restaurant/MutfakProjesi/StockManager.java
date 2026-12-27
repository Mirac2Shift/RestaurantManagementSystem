import java.util.ArrayList; //esnek liste yapisi
import java.util.InputMismatchException; // sayi yerine harf girilirse yakalayacak
import java.util.Scanner;

public class StockManager extends BaseManager implements IBildirilebilir {

    // iç içe sinif (inner class): Tedarikçiden verilen her siparişin kaydı
    public class SupplierOrder {
        private String malzemeAdi;
        private double miktar;
        private String tedarikci;

        public SupplierOrder(String malzemeAdi, double miktar, String tedarikci) {
            this.malzemeAdi = malzemeAdi;
            this.miktar = miktar;
            this.tedarikci = tedarikci;
        }

        public void bilgiYazdir() {
            System.out.println("-> Tedarikci: " + this.tedarikci
                    + " | Malzeme: " + this.malzemeAdi
                    + " | Miktar: +" + this.miktar);
        }
    }

    // alanlar (hepsi private)
    private ArrayList<Ingredient> depo;
    private ArrayList<String> eksikBildirimleri;
    private ArrayList<SupplierOrder> tedarikGecmisi;

    // constructor (super ile üst sınıfı başlatır)
    public StockManager() {
        super("Yonetici - Depo ve Tedarik Ekrani");
        this.depo = new ArrayList<>();
        this.eksikBildirimleri = new ArrayList<>();
        this.tedarikGecmisi = new ArrayList<>();
        baslangicStoklariniYukle();
    }

    // depoya başlangıç malzemelerini yükleyen metot
   private void baslangicStoklariniYukle() {
        // Bakliyat ve Kuru Gida
        stokEkle(new Ingredient("Kirmizi Mercimek", 15.0, "kg", 3.0));
        stokEkle(new Ingredient("Bulgur", 12.0, "kg", 3.0));
        stokEkle(new Ingredient("Pirinc", 3.0, "kg", 5.0)); // Bilerek kritik biraktik (test icin)
        stokEkle(new Ingredient("Un", 20.0, "kg", 5.0));
        stokEkle(new Ingredient("Makarna", 15.0, "kg", 4.0));
        stokEkle(new Ingredient("Seker", 10.0, "kg", 3.0));
        stokEkle(new Ingredient("Kadayif", 8.0, "kg", 2.0));
        stokEkle(new Ingredient("Yufka", 10.0, "kg", 2.0));
        stokEkle(new Ingredient("Antep Fistigi", 4.0, "kg", 1.0));
        stokEkle(new Ingredient("Serbet", 10.0, "litre", 3.0));

        // Et ve Tavuk
        stokEkle(new Ingredient("Tavuk Gogsu", 10.0, "kg", 2.0));
        stokEkle(new Ingredient("Tavuk", 12.0, "kg", 3.0));
        stokEkle(new Ingredient("Et Doner", 10.0, "kg", 2.0));
        stokEkle(new Ingredient("Et", 8.0, "kg", 2.0));
        stokEkle(new Ingredient("Kiyma", 6.0, "kg", 2.0));

        // Sut Urunleri ve Yumurta
        stokEkle(new Ingredient("Yogurt", 15.0, "kg", 4.0));
        stokEkle(new Ingredient("Sut", 20.0, "litre", 5.0));
        stokEkle(new Ingredient("Krema", 5.0, "litre", 2.0));
        stokEkle(new Ingredient("Tereyagi", 4.0, "kg", 1.0));
        stokEkle(new Ingredient("Kasar Peyniri", 6.0, "kg", 2.0));
        stokEkle(new Ingredient("Peynir", 5.0, "kg", 2.0));
        stokEkle(new Ingredient("Yumurta", 60.0, "adet", 15.0));

        // Sebzeler
        stokEkle(new Ingredient("Domates", 20.0, "kg", 4.0));
        stokEkle(new Ingredient("Patates", 25.0, "kg", 5.0));
        stokEkle(new Ingredient("Sogan", 15.0, "kg", 4.0));
        stokEkle(new Ingredient("Biber", 8.0, "kg", 2.0));
        stokEkle(new Ingredient("Mantar", 5.0, "kg", 2.0));

        // Yaglar
        stokEkle(new Ingredient("Zeytinyagi", 10.0, "litre", 2.0));
        stokEkle(new Ingredient("Sivi Yag", 15.0, "litre", 3.0));

        // Icecekler
        stokEkle(new Ingredient("Ayran", 50.0, "adet", 10.0));
        stokEkle(new Ingredient("Kola", 50.0, "adet", 10.0));
        stokEkle(new Ingredient("Limonata", 30.0, "adet", 8.0));
        stokEkle(new Ingredient("Su", 80.0, "adet", 20.0));
    }

    // overloading: Depoya yepyeni bir Ingredient nesnesi ekler
    public void stokEkle(Ingredient malzeme) {
        this.depo.add(malzeme);
    }

    // overloading: Var olan malzemenin adına göre miktarını artırır
    public void stokEkle(String malzemeAdi, double eklenenMiktar) {
        Ingredient bulunan = malzemeBul(malzemeAdi);
        if (bulunan == null) {
            throw new IllegalArgumentException("Hata: '" + malzemeAdi + "' depoda bulunamadi!");
        }
        bulunan.stokArtir(eklenenMiktar);
    }

    public Ingredient malzemeBul(String malzemeAdi) {
        for (Ingredient m : this.depo) {
            if (m.getAd().equalsIgnoreCase(malzemeAdi)) {
                return m;
            }
        }
        return null;
    }

    // IBildirilebilir arayüzünden gelen zorunlu metot (override)
    @Override
    public void eksikMalzemeBildir(String malzemeAdi) {
        this.eksikBildirimleri.add(malzemeAdi);
        System.out.println(" Mutfaktan eksik malzeme uyarisi geldi: " + malzemeAdi);
    }

    public void depoListele() {
        System.out.println("\n--- DEPO STOK DURUMU ---");
        for (Ingredient m : this.depo) {
            m.bilgiYazdir();
        }
    }

    public void kritikStoklariGoster() {
        System.out.println("\n--- KRITIK STOKLAR ---");
        boolean kritikVar = false; //başta hiç kritik malzeme yok varsayar
        for (Ingredient m : this.depo) {
            if (m.kritikMi()) {
                m.bilgiYazdir();
                kritikVar = true;
            }
        }
        if (!kritikVar) { // ! ile tersini aldık
            System.out.println("Kritik seviyede malzeme yok.");
        }

        System.out.println("\n--- MUTFAKTAN GELEN EKSIK BILDIRIMLERI ---");
        if (this.eksikBildirimleri.isEmpty()) {
            System.out.println("Mutfaktan bekleyen bildirim yok.");
        } else {
            for (String bildirim : this.eksikBildirimleri) {
                System.out.println("! Eksik Bildirimi: " + bildirim);
            }
        }
    }

    public void tedarikSiparisiVer(String malzemeAdi, double miktar, String tedarikci) {
        stokEkle(malzemeAdi, miktar);
        SupplierOrder yeniKayit = new SupplierOrder(malzemeAdi, miktar, tedarikci);
        this.tedarikGecmisi.add(yeniKayit);
        this.eksikBildirimleri.removeIf(b -> b.equalsIgnoreCase(malzemeAdi));
        System.out.println("Tedarik siparisi alindi ve stok guncellendi!");
    }

    public void tedarikGecmisiniGoster() {
        System.out.println("\n--- TEDARIK SIPARIS GECMISI ---");
        if (this.tedarikGecmisi.isEmpty()) {
            System.out.println("Henuz tedarik siparisi verilmedi.");
            return;
        }
        for (SupplierOrder kayit : this.tedarikGecmisi) {
            kayit.bilgiYazdir();
        }
    }

    // BaseManager'dan gelen zorunlu soyut metot (override)
    @Override
    public void menuGoster() {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean devam = true;

            while (devam) {
            baslikYazdir();
            System.out.println("1 - Tum Depoyu Listele");
            System.out.println("2 - Kritik Stoklar ve Mutfak Bildirimleri");
            System.out.println("3 - Tedarikciden Malzeme Siparis Et");
            System.out.println("4 - Tedarik Gecmisini Gor");
            System.out.println("0 - Cikis / Ust Menuye Don");
            System.out.print("Seciminiz: ");

            try {
                int secim = scanner.nextInt();
                scanner.nextLine(); // enter karakterini temizler

                switch (secim) {
                    case 1:
                        depoListele();
                        break;
                    case 2:
                        kritikStoklariGoster();
                        break;
                    case 3:
                        System.out.print("Malzeme adi (ornek: Pirinc): ");
                        String ad = scanner.nextLine();
                        System.out.print("Siparis miktari: ");
                        double miktar = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Tedarikci adi (ornek: Metro Gida): ");
                        String tedarikci = scanner.nextLine();
                        tedarikSiparisiVer(ad, miktar, tedarikci);
                        break;
                    case 4:
                        tedarikGecmisiniGoster();
                        break;
                    case 0:
                        devam = false;
                        break;
                    default:
                        System.out.println("Gecersiz secim! Lutfen 0-4 arasi bir sayi girin.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Hata: Lutfen harf degil, gecerli bir sayi girin!");
                scanner.nextLine(); // Hatalı girişi temizler
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
}