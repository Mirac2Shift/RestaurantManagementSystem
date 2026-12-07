package Restaurant.Menu;

public class HotAppetizer extends MenuDraft{
    public HotAppetizer(int id, String name, double price, String ingredients){  //kurucu
        super(id, name, price, ingredients); //üst sınıfa erişim sağlamak
        }
        
        @Override
        public String getCategorie(){
            return "Ara Sicaklar";
        }
}