/*9.write  a  java program to find the largest of two number using an if else statement: */

import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        Scanner vishu = new Scanner(System.in);

        System.out.println("Enter the First number : ");
        int a = vishu.nextInt();
        System.out.println("Enter the Second number : ");
        int b = vishu.nextInt();

        if(a > b){
            System.out.println("The  First largest number is : "+a);
        }
        else if(b > a){
            System.out.println("The Second number is largest is : "+b);
        }
        else{
            System.out.println("Both number are equal : ");
        }

        vishu.close();
    }
}
