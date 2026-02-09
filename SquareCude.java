/*5. Write a Java program to find the square and cube of a given number. */

import java.util.Scanner;

public class SquareCude {
    public static void main(String[] args) {
        Scanner vishu = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int num = vishu.nextInt();

        int Square = num*num;
        System.out.println("The Number of Square is : "+Square);

        int Cube = num*num*num;
        System.out.println("The Number is Cube is : "+Cube);
    }
}
