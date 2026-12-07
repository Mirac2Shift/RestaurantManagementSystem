package Restaurant.Menu;
import java.util.Scanner;

public class Menu{
    private StarterCourse[] baslangic = new StarterCourse[]{
        new StarterCourse(1, "Mercimek Corbasi", 90.0, "Mercimek, Zeytinyagi"),
        new StarterCourse(2, "Ezogelin Çorbasi", 95.0, "Kirmizi Mercimek, Bulgur, Pirinc"),
        new StarterCourse(3, "Yayla Corbasi", 80.0, "Yogurt, Pirinc, Un, Yumurta"),
        new StarterCourse(4, "Domates Corbasi", 85.0, "Domates, Yağ, Un")  };

    private MainCourse[] anaYemek = new MainCourse[]{
        new MainCourse(1, "Tavuklu Makarna", 180.0, "Tavuk Gogsu, Krema, Makarna"),
        new MainCourse(2, "Iskender", 400.0, "Et Doner, Tereyagi, Yogurt"),
        new MainCourse(3, "Tavuk Sis", 250.0, "Tavuk, Biber"),
        new MainCourse(4, "Tas Kebabi", 300.0, "Et, Sogan, Patates")  };

    private HotAppetizer[] araSicak = new HotAppetizer[]{
        new HotAppetizer(1, "Patates Kizartmasi", 95.0, "Patates, Yag"),
        new HotAppetizer(2, "Sogan Halkasi", 70.0, "Sogan"),
        new HotAppetizer(3, "Icli Kofte", 120.0, "Kiyma"),
        new HotAppetizer(4, "Kasarli Mantar", 140.0, "Mantar, Kasar Peyniri")  };

    private Desserts[] tatli = new Desserts[]{
        new Desserts(1, "Sutlac", 120.0, "Sut, Pirinc, Seker"),
        new Desserts(2, "Kunefe", 140.0, "Kadayif, Peynir, Serbet"),
        new Desserts(3, "Baklava", 150.0, "Yufka, Antep Fistigi"),
        new Desserts(4, "Kazandibi", 130.0, "Sut, Seker")  };

    private Drinks[] icecek = new Drinks[]{
        new Drinks(1, "Ayran", 25.0, "Ayran"),
        new Drinks(2, "Kola", 40.0, "Kola"),
        new Drinks(3, "Limonata", 30.0, "Limonata"),
        new Drinks(4, "Su", 20.0, "Su")  };

    public Menu(){}
    public StarterCourse[] getBaslangic(){return baslangic;}
    public MainCourse[] getAnaYemek(){return anaYemek;}
    public HotAppetizer[] getAraSicak(){return araSicak;}
    public Desserts[] getTatli(){return tatli;}
    public Drinks[] getIcecek(){return icecek;}
}