package Restaurant.Menu;

public class Desserts extends MenuDraft{
    public Desserts(int id, String name, double price, String ingredients){  //kurucu
        super(id, name, price, ingredients); //üst sınıfa erişim sağlamak
        }
        
        @Override
        public String getCategorie(){
            return "Tatlilar";
        }
}