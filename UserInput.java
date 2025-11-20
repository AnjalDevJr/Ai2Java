import java.util.Scanner;

/**
 * Write a description of class UserInput here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class UserInput
{
    public static void main(String[] arg) {
        /*
         * We use scanner to take input from user 
         * It is built-in type class
        */
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int firstNumber = sc.nextInt();
        
        System.out.println("Enter the second number");
        int secondNumber = sc.nextInt();
        
        int sum = firstNumber + secondNumber;
        System.out.println("sum of two numbers is: "  + sum);
        
        int bigger = (firstNumber > secondNumber) ? firstNumber : secondNumber;
        System.out.println("Greater number is: " + bigger);
    }
}