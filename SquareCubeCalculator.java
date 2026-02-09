import java.util.Scanner;

public class SquareCubeCalculator {
    public static void main(String[] args) {
     
        Scanner vishu = new Scanner(System.in);
      
        System.out.print("Enter The Number: ");
        double number = vishu.nextDouble();
  
        double square = Math.pow(number, 2);
        double cube = Math.pow(number, 3);
  
        System.out.println("Square of " + number + " is: " + square);
        System.out.println("Cube of " + number + " is: " + cube);

        vishu.close();
    }
}