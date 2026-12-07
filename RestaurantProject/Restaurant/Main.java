package Restaurant;
import Restaurant.Menu.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Örnek masa ve saat bilgisiyle menü yöneticisini başlatıyoruz
        MenuManager manager = new MenuManager(4, 2, "19:30");
        double total = manager.TakeOrder();

        if (total > 0) {
            System.out.println("\nKart Türünü Seçiniz:");
            System.out.println("1 - Banka Karti");
            System.out.println("2 - Kredi Karti");
            System.out.print("Seçiminiz: ");
            int choice = scanner.nextInt();

            String cardType = "Banka Karti";
            if (choice == 2) {
                cardType = "Kredi Karti";
            }

            System.out.print("Kart Sahibi Adi: ");
            String name = scanner.next();
            System.out.print("Kart Numarasi: ");
            String cardNo = scanner.next();

            Payment payment = new Payment(cardType, name, cardNo);
            boolean success = payment.Pay(total);

            if (success) {
                System.out.println("Ödeme tamamlandi, rezervasyon giriş kodunuz oluşturuluyor...");
            }
        } else {
            System.out.println("Sepet boş olduğu için ödeme alinmadi.");
        }
    }
}