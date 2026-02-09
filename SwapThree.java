/*3. Write a java program to swap two numbner without using a third variable */

import java.util.Scanner;

public class SwapThree {
  
   public static void main(String[] args) {
       Scanner vishu  =  new Scanner(System.in);

       System.out.println("Enter the First number : ");
       int a  = vishu.nextInt();

       System.out.println("Enter the Second number : ");
       int b = vishu.nextInt();

       a  = a + b;
       b = a - b;
       a = a -b;

       System.out.println("After Swapping  : ");
       System.out.println("First number : "+a);
       System.out.println("Second Number : "+b);
   }
}
