package Restaurant.Menu;
import java.util.Scanner;
import java.util.InputMismatchException;

public class MenuManager{
    private Menu menu;
    private MenuDraft[] cart;
    private int count;
    private int tableCapasity;
    private int tableNo;
    private String rezervationTime;

    public MenuManager(int tableCapasity, int tableNo, String rezervationTime){
        this.menu = new Menu();
        this.cart = new MenuDraft[20];
        this.count = 0;
        this.tableCapasity = tableCapasity;
        this.tableNo = tableNo;
        this.rezervationTime = rezervationTime;
    }

    public double TakeOrder(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Yemek Turu Seciniz");
        int choice = -1;

        MenuDraft[] starters = menu.getBaslangic();
        while(choice !=0){
            System.out.println("Baslangiclar");
            for(int i=0;i<starters.length;i++){
                System.out.println((i+1)+"."+starters[i].GetName()+"-"+starters[i].GetPrice()+"TL");
            }
            System.out.println("Gecmek icin 0");
            choice = scanner.nextInt();

            if(choice>=1 && choice<=starters.length){
                cart[count] = starters[choice-1];
                count++;
                System.out.println("Sepete Eklendi");
            }
        }

        choice = -1;
        MenuDraft[] mainCourse = menu.getAnaYemek();
        while(choice !=0){
            System.out.println("Ana Yemek");
            for(int i=0;i<mainCourse.length;i++){
                System.out.println((i+1)+"."+mainCourse[i].GetName()+"-"+mainCourse[i].GetPrice()+"TL");
            }
            System.out.println("Gecmek icin 0");
            choice = scanner.nextInt();

            if(choice>=1 && choice<=mainCourse.length){
                cart[count] = mainCourse[choice-1];
                count++;
                System.out.println("Sepete Eklendi");
            }
        }

        choice = -1;
        MenuDraft[] drinks = menu.getIcecek();
        while(choice !=0){
            System.out.println("Icecekler");
            for(int i=0;i<drinks.length;i++){
                System.out.println((i+1)+"."+drinks[i].GetName()+"-"+drinks[i].GetPrice()+"TL");
            }
            System.out.println("Gecmek icin 0");
            choice = scanner.nextInt();

            if(choice>=1 && choice<=drinks.length){
                cart[count] = drinks[choice-1];
                count++;
                System.out.println("Sepete Eklendi");
            }
        }

        choice = -1;
        MenuDraft[] hotAppetaizer = menu.getAraSicak();
        while(choice !=0){
            System.out.println("Ara Sicaklar");
            for(int i=0;i<hotAppetaizer.length;i++){
                System.out.println((i+1)+"."+hotAppetaizer[i].GetName()+"-"+hotAppetaizer[i].GetPrice()+"TL");
            }
            System.out.println("Gecmek icin 0");
            choice = scanner.nextInt();

            if(choice>=1 && choice<=hotAppetaizer.length){
                cart[count] = drinks[choice-1];
                count++;
                System.out.println("Sepete Eklendi");
            }
        }

        choice = -1;
        MenuDraft[] dessert = menu.getTatli();
        while(choice !=0){
            System.out.println("Tatlilar");
            for(int i=0;i<dessert.length;i++){
                System.out.println((i+1)+"."+dessert[i].GetName()+"-"+dessert[i].GetPrice()+"TL");
            }
            System.out.println("Gecmek icin 0");
            choice = scanner.nextInt();

            if(choice>=1 && choice<=dessert.length){
                cart[count] = dessert[choice-1];
                count++;
                System.out.println("Sepete Eklendi");
            }
        }

        double check = 0;
        System.out.print("Toplam Tutar: ");
        for(int i=0;i<count;i++){
            System.out.println(cart[i].GetName()+"-"+cart[i].GetPrice()+"TL");
            check = check + cart[i].GetPrice();
        }
        System.out.println("Hesap: "+check+"TL");
        return check;
    }

    public MenuDraft[] getCart(){return cart;}
    public int getCount(){return count;}
    public int getTableCapacity(){return tableCapasity;}
    public int getTableNo(){return tableNo;}
    public String getRezervationTime(){return rezervationTime;}
}