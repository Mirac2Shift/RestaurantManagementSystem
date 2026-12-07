package Restaurant.Menu;    

public abstract class MenuDraft{

    private int id; //yemeklerin numarasi
    private String name; //yemeklerin adi
    private double price; //yemeklerin ucreti
    private String ingredients;

    public MenuDraft(int id, String name, double price, String ingredients){
        this.id = id;
        this.name = name;
        this.price = price;
        this.ingredients = ingredients;
    }
    public int GetId(){ return id; }
    public String GetName(){ return name; }
    public double GetPrice(){ return price; }
    public String getIngredients(){ return ingredients; }

    public abstract String getCategorie();

    public void Print(){
        System.out.println("ID: " + id + " | Kategori: " + getCategorie() + " | Ürün: " + name + " | Fiyat: " + price + " TL");
        System.out.println("Malzemeler: " + ingredients);
    }
}