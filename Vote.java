
/*8.write  a  java program to check if a person is eligible to vote (age>=18). */
import java.util.Scanner;

public class Vote {
    public static void main(String[] args) {
        Scanner vishu = new Scanner(System.in);
        
        System.out.println("Enter the Age : ");
        int age = vishu.nextInt();

        if(age >= 18){
            System.out.println("You are eligible to vote");
        }
        else{
            System.out.println("You are not  eligible to vote");
        }
        vishu.close();
    }
}
