class Janwar{
    void Sound(){
        System.out.println("Animal MAke Sound : ");
    }
}
class Kutta extends Janwar{
    void Sound(){
        System.out.println("Dogs Barks : ");
    }
}
public class TestOverride {
    public static void main(String[] args) {
        Janwar obj = new Kutta();
        obj.Sound();
    }
}
