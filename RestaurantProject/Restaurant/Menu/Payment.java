package Restaurant.Menu;
import java.util.Scanner;
public class Payment{
    private String cardType;
    private String cardHolder;
    private String cardNumber;

    public Payment(String cardType, String cardHolder, String cardNumber){
        this.cardType = cardType;
        this.cardHolder = cardHolder;
        this.cardNumber = cardNumber;
    }

    public boolean Pay(double amount){
        Scanner scanner = new Scanner(System.in);
        System.out.println(cardType);
        System.out.println("Kart Sahibi: "+cardHolder);
        System.out.println("Kart Numarasi: "+cardNumber);
        System.out.println("Hesap: "+amount+"TL");
        return true;
    }
    
}