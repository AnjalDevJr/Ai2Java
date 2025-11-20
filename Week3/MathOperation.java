package Week3;
import java.util.Scanner;

public class MathOperation
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a numeric grade: ");
        int grade = sc.nextInt();
        
        System.out.println(grade >= 40 ? "Pass" : "Fail");
        
        System.out.println("Enter a number: ");
        int second = sc.nextInt();
        int minutes = second/60;
        int hours = minutes/60;
        int day = hours/24;
        System.out.println("minutes: " + minutes + 
                   "\nhours: " + hours + 
                   "\ndays: " + day);
    }
}
