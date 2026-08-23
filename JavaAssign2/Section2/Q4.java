import java.util.Scanner;

// Define the functional interface
@FunctionalInterface
interface Calculator {
    int compute(int a, int b);
}

public class Q4 {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for the first number
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();

        // Prompt the user for the second number
        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();

        // 1. Lambda expression for addition
        Calculator addition = (a, b) -> a + b;

        // 2. Lambda expression for subtraction
        Calculator subtraction = (a, b) -> a - b;

        // 3. Lambda expression for multiplication
        Calculator multiplication = (a, b) -> a * b;

        System.out.println("\n--- Results ---");
        
        // Use the compute method from the lambda implementations
        System.out.println("Addition: " + addition.compute(num1, num2));
        System.out.println("Subtraction: " + subtraction.compute(num1, num2));
        System.out.println("Multiplication: " + multiplication.compute(num1, num2));

        // Close the scanner to prevent resource leaks
        scanner.close();
    }
}