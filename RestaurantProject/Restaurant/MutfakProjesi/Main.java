import java.util.InputMismatchException;
import java.util.Scanner;//ana menüde klavye okumak ve hatalı harf girişini yakalamak için

public class Main {
    public static void main(String[] args) {
        StockManager depo = new StockManager();
        KitchenManager mutfak = new KitchenManager(depo); // Mutfak, Depoya bağlandı!

        Scanner scanner = new Scanner(System.in);
        boolean sistemAcik = true;

        while (sistemAcik) {
            System.out.println("\n===============================");
            System.out.println(" RESTORAN MUTFAK & DEPO SISTEMI");
            System.out.println("===============================");
            System.out.println("1 - Bas Asci Ekrani (Mutfak Sirasi)");
            System.out.println("2 - Yonetici Ekrani (Depo ve Tedarik)");
            System.out.println("0 - Programdan Cik");
            System.out.print("Seciminiz: ");

            try {
                int secim = scanner.nextInt();
                scanner.nextLine();

                switch (secim) {
                    case 1:
                        mutfak.menuGoster();
                        break;
                    case 2:
                        depo.menuGoster();
                        break;
                    case 0:
                        sistemAcik = false;
                        System.out.println("Sistem kapatildi. Iyi calismalar!");
                        break;
                    default:
                        System.out.println("Gecersiz secim! Lutfen 0, 1 veya 2 girin.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Hata: Lutfen sadece sayi girin!");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
}