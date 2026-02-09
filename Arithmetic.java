/*1. write a java program to perform all arirthmetic opertaors(+, -, *, /, %) */
import java.util.Scanner;


public class Arithmetic {
    public static void main(String[] args){
        Scanner vishu = new Scanner(System.in);

        System.out.println("Enter the First Number : ");
        int a = vishu.nextInt();
        System.out.println("Enter the Second Number : ");
        int b = vishu.nextInt();

        //Using Arithmetic Opertaor
        int Sum = a + b;
        int Subtract = a - b;
        int Product = a * b;
        int Divison = a / b;
        int Moduls = a % b;

        System.out.println("Two Number Of Add : " +Sum);
        System.out.println("Two Number Of Subtract : " +Subtract);
        System.out.println("Two number Of Product : " +Product);
        System.out.println("Two number Of Divison : " +Divison);
        System.out.println("Two Number Of moduls : " +Moduls);

    }    
}
