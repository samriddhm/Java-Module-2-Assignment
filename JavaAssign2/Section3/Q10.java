import java.util.Scanner;

public class Q10 {

    // 1. The 'throws' keyword is used in the method signature to declare 
    // that this method might throw an IllegalArgumentException.
    public static long calculateFactorial(int number) throws IllegalArgumentException {
        
        if (number < 0) {
            // 2. The 'throw' keyword is used to explicitly throw an instance 
            // of the exception when the invalid condition is met.
            throw new IllegalArgumentException("Factorial is not defined for negative numbers. Received: " + number);
        }

        long factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        
        return factorial;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number to calculate its factorial: ");
        int userInput = scanner.nextInt();

        try {
            // Attempt to calculate the factorial
            long result = calculateFactorial(userInput);
            System.out.println("The factorial of " + userInput + " is: " + result);
            
        } catch (IllegalArgumentException e) {
            // Catch the exception if a negative number was entered
            System.out.println("Exception caught: " + e.getMessage());
            
        } finally {
            scanner.close();
        }
    }
}