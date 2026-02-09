import java.util.Scanner;

class Student{
    int subject1, subject2, subject3, subject4, subject5;
    double average;

    void get(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks of Hindi : ");
        subject1 = sc.nextInt();
        System.out.println("Enter the marks of English : ");
        subject2 = sc.nextInt();
        System.out.println("Enter the marks of Physics : ");
        subject3 = sc.nextInt();
        System.out.println("Enter the marlks of Chemistry : ");
        subject4 = sc.nextInt();
        System.out.println("Enter the marlks of Math  : ");
        subject5 = sc.nextInt();
    }

    void  compute(){
        average = (subject1 + subject2 + subject3 + subject4 + subject5)/5.0;
    }

    void display(){
        System.out.println("Marks Average : "+average+ " % ");
        if(average >= 80){
            System.out.println("Grade A ");
        }else if(average >= 60){
            System.out.println("Grade B ");
        }else if(average >= 40){
            System.out.println("Grade C ");
        }else{
            System.out.println("Grade D ");
        }
    }
}

public class StudentsGrade {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(" <--------------Students Result---------------> ");

        s1.get();
        s1.compute();
        s1.display();
    }
    
}
