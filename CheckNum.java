/* 3.Write a Java program to check whether a given number is positive, negative, or zero. */
import java.util.Scanner;
public class CheckNum {
    public static void main(String[] args) {
        Scanner vishu = new Scanner(System.in);
        
        System.out.println("Enter the Number : ");
        double num = vishu.nextDouble();

        if(num > 0 ){
            System.out.println("The Number Is positive : ");
        }
        else if(num < 0){
            System.out.println("The number is Negative : ");
        }
        else{
            System.out.println("The Number is Zero : ");
        }
    }
}
