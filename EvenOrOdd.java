/*7. Write a Java program to check whether a given number is even or odd using the modulus operator. */

import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner vishu = new Scanner(System.in);
         
        System.out.println("Enter the Number : ");
        int num = vishu.nextInt();

        //using the modulus operator
        if(num%2 == 0){
            System.out.println("Number is Even : ");
        }
        else{
            System.out.println("Number is Odd : ");
        }
    }
}
