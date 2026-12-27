package User;

public class Review {
    private String musteriAdi;
    private String musteriKullaniciAdi; 
    private String yorum;
    private int puan;
    
    public Review(String musteriAdi, String musteriKullaniciAdi, int puan, String yorum) {
        if (yorum == null || yorum.isBlank()) {
            throw new IllegalArgumentException("Yorum bos olamaz.");
        }
        this.musteriAdi = musteriAdi;
        this.musteriKullaniciAdi = musteriKullaniciAdi;
        if (puan < 1) {
            this.puan = 1;
        } else if (puan > 5) {
            this.puan = 5;
        } else {
            this.puan = puan;
        }
        this.yorum = yorum;
    }

    public String getMusteriAdi() {
        return musteriAdi;
    }

    public int getPuan() {
        return puan;
    }

    public String getYorum() {
        return yorum;
    }

    public void yorumYazdir() {
        System.out.println("[" + puan + "/5] " + musteriAdi + " (" + musteriKullaniciAdi + ") -> " + yorum);
    }

    public void yorumYazdir(int sira) {
        System.out.print(sira + ". ");
        yorumYazdir();
    }
}
