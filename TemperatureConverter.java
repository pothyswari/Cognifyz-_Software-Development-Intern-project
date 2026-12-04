import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        double temperature;
        double result;

        do {

            System.out.println("\n==================================");
            System.out.println("       TEMPERATURE CONVERTER");
            System.out.println("==================================");

            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Celsius to Kelvin");
            System.out.println("4. Kelvin to Celsius");
            System.out.println("5. Fahrenheit to Kelvin");
            System.out.println("6. Kelvin to Fahrenheit");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            if (choice >= 1 && choice <= 6) {

                System.out.print("Enter temperature: ");
                temperature = sc.nextDouble();

                switch (choice) {

                    case 1:
                        result = (temperature * 9 / 5) + 32;

                        if (temperature < -273.15) {
                            System.out.println("Invalid temperature!");
                        } else {
                            System.out.printf(
                                "Fahrenheit: %.2f F%n", result);
                        }
                        break;

                    case 2:
                        result = (temperature - 32) * 5 / 9;

                        if (temperature < -459.67) {
                            System.out.println("Invalid temperature!");
                        } else {
                            System.out.printf(
                                "Celsius: %.2f C%n", result);
                        }
                        break;

                    case 3:
                        result = temperature + 273.15;

                        if (temperature < -273.15) {
                            System.out.println("Invalid temperature!");
                        } else {
                            System.out.printf(
                                "Kelvin: %.2f K%n", result);
                        }
                        break;

                    case 4:
                        result = temperature - 273.15;

                        if (temperature < 0) {
                            System.out.println("Invalid temperature!");
                        } else {
                            System.out.printf(
                                "Celsius: %.2f C%n", result);
                        }
                        break;

                    case 5:
                        result = (temperature - 32) * 5 / 9 + 273.15;

                        if (temperature < -459.67) {
                            System.out.println("Invalid temperature!");
                        } else {
                            System.out.printf(
                                "Kelvin: %.2f K%n", result);
                        }
                        break;

                    case 6:
                        result = (temperature - 273.15) * 9 / 5 + 32;

                        if (temperature < 0) {
                            System.out.println("Invalid temperature!");
                        } else {
                            System.out.printf(
                                "Fahrenheit: %.2f F%n", result);
                        }
                        break;
                }

            } else if (choice == 7) {

                System.out.println(
                    "Thank you for using Temperature Converter!");

            } else {

                System.out.println(
                    "Invalid choice! Please select 1 to 7.");

            }

        } while (choice != 7);

        sc.close();
    }
}