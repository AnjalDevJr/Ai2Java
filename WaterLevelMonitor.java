import java.util.Scanner;

/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter water level in litres: ");
        int waterLevel = sc.nextInt();
        
        System.out.println(waterLevel > 1000 ? "WARNING: Water level has reached 1000L or more!" : "Status: Normal");
    }
}