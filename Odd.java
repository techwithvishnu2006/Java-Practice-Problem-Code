/*2. Write a program to check if a number is even or odd. */
import java.util.Scanner;

public class Odd {
    public static void main(String[] args) {
        Scanner vishu = new Scanner(System.in);

        System.out.println("Enter the Number : ");
        int num = vishu.nextInt();

        if(num%2 == 0){
            System.out.println("The Number is Even : ");
        }
        else{
            System.out.println("The Number is Odd : ");
        }
    }    
}