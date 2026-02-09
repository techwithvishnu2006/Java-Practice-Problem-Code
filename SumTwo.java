/*2. Write a java program to take two number as input and their sum. */

import java.util.Scanner;

public class SumTwo {
    public static void main(String[] args) {
        Scanner vishu = new Scanner(System.in);

        System.out.println("Enter the first number:");
        int A = vishu.nextInt();
        System.out.println("Enter the Second number : ");
        int B =  vishu.nextInt();

        int Sum = A + B;
        int Subtract = A - B;
        int Multiply = A * B;
        int Divide  = A / B;

        System.out.println("Two Number is Sum : "+Sum);
        System.out.println("Two Number is Subtract : "+Subtract);
        System.out.println("Two Number is Multiply : "+Multiply);
        System.out.println("Two Number is Divide : "+Divide);
    }
}
