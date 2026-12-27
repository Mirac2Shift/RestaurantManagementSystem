package CodeGenerator;

public class CodeMaker {
    public static String CheckInCode(){
        int code = (int)(Math.random()*90000)+10000;
        return "Giris  Kodu:  "+code;
    }
    public static String CheckOutCode(){
        int code = (int)(Math.random()*90000)+10000;
        return "Cikis Kodu: "+code;
    }
}
