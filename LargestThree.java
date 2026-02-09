/*1. Write a program to find the largest of three numbers. */
import java.util.Scanner;

public class LargestThree {
    public static void main(String[] args) {
        Scanner vishu = new Scanner(System.in);

        System.out.println("Enter the First Number : ");
        int a = vishu.nextInt();
        System.out.println("Enter the  Sceond Number : ");
        int b = vishu.nextInt();
        System.out.println("Enter the third number : ");
        int c = vishu.nextInt();

        int largest;
        if (a >= b) {
            if (a >= c) {
                largest = a;
            } else {
                largest = c;
            }
        } else {
            if (b >= c) {
                largest = b;
            } else {
                largest = c;
            }
        }
        System.out.println("The number is Largest : "+largest);
        
        }
}
