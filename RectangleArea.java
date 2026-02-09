/*4. Write a Java program to calculate the area of a rectangle using length and breadth as input. */

import java.util.Scanner;

public class RectangleArea {
    public static void main(String[] args){
        Scanner vishu = new Scanner(System.in);

        System.out.println("Enter the Lenght of Rectangle : ");
        double lenght = vishu.nextDouble();
        System.out.println("Enter the breath of recatngle : ");
        double breath = vishu.nextDouble();

        double area = lenght * breath;

        System.out.println("The Area of Rectangle is : "+area);

        vishu.close();
    }
}
