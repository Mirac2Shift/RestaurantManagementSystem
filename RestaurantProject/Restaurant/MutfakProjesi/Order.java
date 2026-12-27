import java.util.ArrayList; // değişkenin değişmesi ihtimaline karşı arraylist kullandık.
// bu part -> sipariş fişini tutar, otomatik sipariş numarası verir, masa numarasını check eder, sipariş edilen yemekleri kaydeeder siparişin mutfaktaki durumunu takip eder(Bekliyor, Hazirlaniyor, Hazir)
public class Order {
    //özellikler (hepsi private)
    private static int siparisSayaci = 100; // tüm siparişler için ortak sayaç
    private int siparisNo; //101,102...
    private int masaNo; //1 - 30 arası
    private ArrayList<String> urunler; // sadece metin -string-
    private String durum; // bekliyor, hazirlaniyor, hazir; olarak

    // Constructor , birden fazla ürün listesiyle sipariş açma
    public Order(int masaNo, ArrayList<String> urunler) {
        setMasaNo(masaNo);
        siparisSayaci++;
        this.siparisNo = siparisSayaci;
        this.urunler = new ArrayList<>(urunler); // urunler listesi kopyası oluşturur.
        this.durum = "Bekliyor"; // her yeni sipariş bekliyor olur.
    }

    // constructor,tek bir ürünle hızlı sipariş açma (overloading), sürekli yeni liste açılmasın diye...
    public Order(int masaNo, String tekUrun) {
        setMasaNo(masaNo);
        siparisSayaci++;
        this.siparisNo = siparisSayaci;
        this.urunler = new ArrayList<>();
        this.urunler.add(tekUrun);
        this.durum = "Bekliyor";
    }

    // getter setter metotları
    public int getSiparisNo() {
        return this.siparisNo;
    }

    public int getMasaNo() {
        return this.masaNo;
    }

    public ArrayList<String> getUrunler() {
        return this.urunler;
    }

    public String getDurum() {
        return this.durum;
    }
  //throw ile hata fırlatma işlemi yaptık yine
    public void setMasaNo(int masaNo) {
        if (masaNo < 1 ||/*veya */ masaNo > 30) {
            throw new IllegalArgumentException("Hata: Masa numarasi 1 ile 30 arasinda olmalidir!");
        }
        this.masaNo = masaNo;
    }
  //siparişin durumu (hazir vs.)
    public void setDurum(String yeniDurum) {
        this.durum = yeniDurum;
    }

    //sipariş işlem metotları
    public void urunEkle(String urunAdi) {
        this.urunler.add(urunAdi);
    }

    public void bilgiYazdir() {
        System.out.println("Siparis no: " + this.siparisNo + "  Masa " + this.masaNo + "  Durum: " + this.durum + " Urunler: " + this.urunler);
    }
}