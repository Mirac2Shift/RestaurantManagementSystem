package Restaurant.Menu;

public class Drinks extends MenuDraft{
    public Drinks(int id, String name, double price, String ingredients){  //kurucu
        super(id, name, price, ingredients); //üst sınıfa erişim sağlamak
        }
        
        @Override
        public String getCategorie(){
            return "Icecekler";
        }
}