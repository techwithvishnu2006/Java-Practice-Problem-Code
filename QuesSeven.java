class Students {
    String name;
    int rollno;

    Students() {
        this.name = "Vishnu Sahu";
        this.rollno = 660;
        System.out.println("Default Constructor called");
    }

    Students(String name, int rollno) {
        this.name = name;
        this.rollno = rollno;
        System.out.println("Parameterized Constructor");
    }

    // Copy constructor
    Students(Students s) {
        this.name = s.name;
        this.rollno = s.rollno;
        System.out.println("Copy Constructor called");
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Rollno: " + rollno);
    }
}

public class QuesSeven {
    public static void main(String[] args) {
        Students s1 = new Students();         // Calls default constructor
        s1.display();

        Students s2 = new Students("Deva", 76); // Calls parameterized constructor
        s2.display();

        Students s3 = new Students(s2);       // Calls copy constructor
        s3.display();
    }
}
