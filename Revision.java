class car{
    String Color;
    void drive(){
        System.out.println("Car is Driving : ");
    }
}
public class Revision{
    public static void main(String[] args) {
        car mycar = new car();
        mycar.Color = "Red";
        mycar.drive();
    }
}