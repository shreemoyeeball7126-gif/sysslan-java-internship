import java.util.*;
public class TemperatureConverter {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter temperature in Celsius: ");
            double c = sc.nextDouble();
            double f = (c * 9.0 / 5) + 32;
            System.out.println(c + " °C = " + f + " °F");
        } else if (choice == 2) {
            System.out.print("Enter temperature in Fahrenheit: ");
            double f = sc.nextDouble();
            double c = (f - 32) * 5.0 / 9;
            System.out.println(f + " °F = " + c + " °C");
        } else {
            System.out.println("Invalid choice");
        }

        

	}

}
