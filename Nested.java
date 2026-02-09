/*10.Write a Java program to find the largest among three numbers using nested if-else. */
import java.util.Scanner;

public class Nested {
    public static void main(String[] args){
        Scanner vishu = new Scanner(System.in);

        System.out.println("Enter the  first number : ");
        int num1 = vishu.nextInt();
        System.out.println("Enter teh second number : ");
        int num2 = vishu.nextInt();
        System.out.println("Enter the third number : ");
        int num3 = vishu.nextInt();

        int largest;
        if (num1 >= num2) {
            if (num1 >= num3) {
                largest = num1;
            } else {
                largest = num3;
            }
        } else {
            if (num2 >= num3) {
                largest = num2;
            } else {
                largest = num3;
            }
        }
        
        // Displaying the result
        System.out.println("The largest number is: " + largest);
        
        vishu.close();
        
    }
    
}
