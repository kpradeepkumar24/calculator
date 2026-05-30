import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {

    // Addition Method
    public static double add(double a, double b) {
        return a + b;
    }

    // Subtraction Method
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Multiplication Method
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Division Method
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char choice;

        do {
            System.out.println("\n===== JAVA CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.print("Choose an operation (1-4): ");

            try {
                int option = sc.nextInt();
                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();
                System.out.print("Enter second number: ");
                double num2 = sc.nextDouble();

                double result;
                switch (option) {
                    case 1:
                        result = add(num1, num2);
                        System.out.println("Result = " + result);
                        break;
                    case 2:
                        result = subtract(num1, num2);
                        System.out.println("Result = " + result);
                        break;
                    case 3:
                        result = multiply(num1, num2);
                        System.out.println("Result = " + result);
                        break;
                    case 4:
                        try {
                            result = divide(num1, num2);
                            System.out.println("Result = " + result);
                        } catch (ArithmeticException ex) {
                            System.out.println("Error: " + ex.getMessage());
                        }
                        break;
                    default:
                        System.out.println("Invalid Choice! Please select 1-4.");
                }
            } catch (InputMismatchException ex) {
                System.out.println("Invalid input. Please enter numeric values and a valid option.");
                sc.nextLine(); // clear invalid input
            }

            System.out.print("\nDo you want another calculation? (Y/N): ");
            choice = sc.next().charAt(0);
            sc.nextLine();
        } while (choice == 'Y' || choice == 'y');

        System.out.println("Calculator Closed.");
        sc.close();
    }
}
