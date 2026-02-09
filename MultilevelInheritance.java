

class A{
    void showA(){
        System.out.println("A is Method : ");
    }
}
class B extends A{
    void ShowB(){
        System.out.println("B is Method : ");
    }
}
class C extends A {
    void showC(){
        System.out.println("C is method : " ) ;
    }
}
public class MultilevelInheritance {
    public static void main(String[] args) {
     
      C obj3 = new C();
      obj3.showA();
      obj3.ShowA();
      obj3.showC();  
    }   
}
