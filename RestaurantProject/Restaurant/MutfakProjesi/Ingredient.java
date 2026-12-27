public class Ingredient {
    // (hepsi private, çünkü dışarıdan erişim olmasını istemeyiz.)
    private String ad;
    private String birim;
    private double miktar;
    private double kritikSeviye;

    // Constructor (4 parametreli)
    public Ingredient(String ad, double miktar, String birim, double kritikSeviye) {
        this.ad = ad;
        this.birim = birim;
        this.kritikSeviye = kritikSeviye;
        setMiktar(miktar); // (setter kullanarak negatif değer kontrolü yaptık.)
    }

    // Constructor (3 parametreli , OVERLOADING yaptık.)
    public Ingredient(String ad, double miktar, String birim) {
        this(ad, miktar, birim, 5.0);//kritik seviye belirlenmezse oto olarak 5.0 alır.)
    }

    // Getter ve Setter (Encapsulation , EXCEPTION )
    public String getAd() {
        return this.ad;
    }

    public double getMiktar() {
        return this.miktar;
    }
  // birimi döndürür string olarsk.
    public String getBirim() {
        return this.birim;
    }

    public double getKritikSeviye() {
        return this.kritikSeviye;
    }
    //depodaki malzeme miktarı değişkendir, set kullandık.
// throw ile hata fırlatma işlemi yaptık. (Exception)
    public void setMiktar(double miktar) {
        if (miktar < 0) {
            throw new IllegalArgumentException("Hata: Stok miktari negatif olamaz");
        }
        this.miktar = miktar;
    }

    // depo işlem metotlari
    public void stokArtir(double eklenenMiktar) {
        if (eklenenMiktar <= 0) {
            throw new IllegalArgumentException("Hata: Eklenecek miktar 0'dan buyuk olmalidir");
        }
        this.miktar += eklenenMiktar;
    }

    public void stokAzalt(double kullanilanMiktar) {
        if (kullanilanMiktar <= 0) {
            throw new IllegalArgumentException("Hata: Kullanilan miktar 0'dan buyuk olmalidir");
        }
        if (kullanilanMiktar > this.miktar) {
            throw new IllegalArgumentException("Hata: Depoda yeterli " + this.ad + " yok");
        }
        this.miktar -= kullanilanMiktar;
    }
public boolean kritikMi() {
        return this.miktar <= this.kritikSeviye;
    }

    public void bilgiYazdir() {
        String durum;
        if (kritikMi()) {
            durum = " (Kritik seviye!)";
        } else {
            durum = " (Yeterli)";
        }
        System.out.println(this.ad + " - " + this.miktar + " " + this.birim + durum);
    }
}