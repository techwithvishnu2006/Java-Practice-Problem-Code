class Students{
    String name;
    int age;
    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }

    Students( Students s2) {
        this.name = name;
        this.age = age;
    }
    Students() {
    } 
}
public class CopyConstructor {
    public static void main(String[] args) {
        Students s1 = new Students();
        s1.name = "Vishnu";
        s1.age = 18;
        Students s2 = new Students(s2);
        s2.printInfo();
    }   
}
