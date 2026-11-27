import java.util.Scanner;

public class acp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter the first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter the second number: ");
            double num2 = scanner.nextDouble();

            double result = num1 / num2;

            if (num2 == 0) {
                throw new ArithmeticException("Cannot divide by zero.");
            }

            System.out.println("Result = " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter valid numeric values.");

        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());

        } finally {
            scanner.close();
            System.out.println("Program finished.");
        }
    }
}