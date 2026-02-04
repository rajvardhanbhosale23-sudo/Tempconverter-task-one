import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Temperature Conversion Program ===");
        
        // Input temperature
        System.out.print("Enter the temperature value: ");
        double temp = sc.nextDouble();

        // Input unit
        System.out.print("Enter the unit (C for Celsius, F for Fahrenheit, K for Kelvin): ");
        char unit = sc.next().toUpperCase().charAt(0);

        double celsius = 0, fahrenheit = 0, kelvin = 0;

        switch (unit) {
            case 'C':
                celsius = temp;
                fahrenheit = (temp * 9 / 5) + 32;
                kelvin = temp + 273.15;
                break;

            case 'F':
                fahrenheit = temp;
                celsius = (temp - 32) * 5 / 9;
                kelvin = celsius + 273.15;
                break;

            case 'K':
                kelvin = temp;
                celsius = temp - 273.15;
                fahrenheit = (celsius * 9 / 5) + 32;
                break;

            default:
                System.out.println("Invalid unit entered!");
                sc.close();
                return;
        }

        // Display results
        System.out.println("\nConverted Temperatures:");
        System.out.printf("Celsius    : %.2f °C%n", celsius);
        System.out.printf("Fahrenheit : %.2f °F%n", fahrenheit);
        System.out.printf("Kelvin     : %.2f K%n", kelvin);

        sc.close();
    }
}
