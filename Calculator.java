import java.util.Scanner;

/**
 * Write a description of class Calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 * 
 */

public class Calculator
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first input");
        int firstInput = sc.nextInt();
        
        System.out.println("Enter second input");
        int secondInput = sc.nextInt();
        
        int sum = firstInput + secondInput;
        System.out.println("Sum of two inputs is: "+sum);
    }
}