public abstract class BaseManager {
    protected String modulAdi; // sadece extends ile ulaşılabilsin diye protected yaptık.

    public BaseManager(String modulAdi) { // cnostructor: üst sınıfın başlatıcısı
        this.modulAdi = modulAdi;
    }

    public String getModulAdi() {
        return this.modulAdi;
    }

    public void baslikYazdir() {
        System.out.println("\n--- " + this.modulAdi + " ---");
    }

    // alt siniflarin kesinlikle override etmesi gereken soyut metot
    public abstract void menuGoster();
}