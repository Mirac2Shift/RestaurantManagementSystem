package Restaurant.Menu;

public class MainCourse extends MenuDraft{
    public MainCourse(int id, String name, double price, String ingredients){  //kurucu
        super(id, name, price, ingredients); //üst sınıfa erişim sağlamak
        }
        
        @Override
        public String getCategorie(){
            return "Ana Yemek";
        }

}