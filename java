import java.util.Scanner;

public class FireDetection {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int temperature;
        int smoke;

        System.out.println("FIRE DETECTION SYSTEM");
        System.out.println("---------------------");

        System.out.print("Enter Temperature: ");
        temperature = sc.nextInt();

        System.out.print("Enter Smoke Level (0-100): ");
        smoke = sc.nextInt();

        if (temperature >= 60 && smoke >= 50) {
            System.out.println("\nWARNING! FIRE DETECTED!");
            System.out.println("Fire Alarm: ON");
            System.out.println("Emergency Alert Sent!");
        }
        else if (temperature >= 60 || smoke >= 50) {
            System.out.println("\nCAUTION! Possible Fire Detected!");
            System.out.println("Check the surrounding area.");
        }
        else {
            System.out.println("\nNo Fire Detected.");
            System.out.println("Fire Alarm: OFF");
        }

        sc.close();
    }
}
