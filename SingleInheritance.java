class A{
   void showA(){
        System.out.println("A is Method : ");
    }
}
class B extends A {
    void ShowB(){
        System.out.println("B is Method : ");
    }
}

class SingleInheritance {
    public static void main(String[] args) {
        A obj1 = new A();
        B obj2 = new B();
        obj1.showA();
        obj2.showA();
        obj2.ShowB();                   
    }
}
