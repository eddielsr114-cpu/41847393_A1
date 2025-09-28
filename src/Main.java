import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double ta;
        while(true) {
            System.out.println("Enter the temperature in Fahrenheit between -58 F and 41 F: ");ta = input.nextDouble();
            if (ta > -58 && ta < 41) break;
            System.out.println("Error: Temperature must be > -58 and < 41. Please try again.");
        }

        System.out.println("Enter the wind speed miles per hour (must be greater than or equal to 2): ");
        double v = input.nextDouble();
        if (v < 2) {
            System.out.println("Error");
            return;
        }

        double Twc = 35.74 + (0.6215 * ta) - (35.75 * Math.pow(v,0.16)) + (0.4275 * ta * Math.pow(v,0.16));
        System.out.println("The wind chill index is " + Twc);
    }

}