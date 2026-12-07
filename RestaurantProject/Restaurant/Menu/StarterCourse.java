package Restaurant.Menu;

public class StarterCourse extends MenuDraft{
    public StarterCourse(int id, String name, double price, String ingredients){  //kurucu
        super(id, name, price, ingredients); //üst sınıfa erişim sağlamak
        }
        
        @Override
        public String getCategorie(){
            return "Baslangic";
        }
}