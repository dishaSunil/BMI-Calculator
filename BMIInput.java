
import java.util.Scanner;

public class BMIInput {

    public void input() {

        Scanner sc = new Scanner(System.in);

        double weight = 0;
        double height = 0;
        int weightChoice = 0;
        int heightChoice = 0;

        // ===== WEIGHT INPUT =====
        while (true) {
            System.out.println("Choose weight unit:");
            System.out.println("1. Kilograms (kg)");
            System.out.println("2. Pounds (lb)");
            System.out.print("Enter choice (1 or 2): ");

            if (sc.hasNextInt()) {
                weightChoice = sc.nextInt();

                if (weightChoice == 1 || weightChoice == 2) {
                    break;
                } else {
                    System.out.println("Invalid choice! Please select 1 or 2.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // clear invalid input
            }
        }

        while (true) {
            System.out.print("Enter weight: ");
            if (sc.hasNextDouble()) {
                weight = sc.nextDouble();

                if (weight > 0) {
                    break;
                } else {
                    System.out.println("Weight must be greater than 0.");
                }
            } else {
                System.out.println("Invalid input! Enter numeric value.");
                sc.next();
            }
        }

        // ===== HEIGHT INPUT =====
        while (true) {
            System.out.println("\nChoose height unit:");
            System.out.println("1. Centimeters (cm)");
            System.out.println("2. Feet (ft)");
            System.out.print("Enter choice (1 or 2): ");

            if (sc.hasNextInt()) {
                heightChoice = sc.nextInt();

                if (heightChoice == 1 || heightChoice == 2) {
                    break;
                } else {
                    System.out.println("Invalid choice! Please select 1 or 2.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
            }
        }

        while (true) {
            System.out.print("Enter height: ");
            if (sc.hasNextDouble()) {
                height = sc.nextDouble();

                if (height > 0) {
                    break;
                } else {
                    System.out.println("Height must be greater than 0.");
                }
            } else {
                System.out.println("Invalid input! Enter numeric value.");
                sc.next();
            }
        }

        sc.close();

        // Pass values to conversion method
          conversion(weight, weightChoice, height, heightChoice);
    }

    // Method to pass data to conversion team
    public static void conversion(double weight, int weightUnit,
                                        double height, int heightUnit) {

        System.out.println("\nData successfully validated!");
        System.out.println("Weight: " + weight +
                (weightUnit == 1 ? " kg" : " lb"));
        System.out.println("Height: " + height +
                (heightUnit == 1 ? " cm" : " ft"));

        // Here you will call your teammate's conversion method
        // Example:
        // double convertedWeight = Conversion.convertWeight(weight, weightUnit);
        // double convertedHeight = Conversion.convertHeight(height, heightUnit);
    }
}
