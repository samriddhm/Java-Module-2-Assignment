import java.util.Scanner;

// 1. Create the custom exception class
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

// 2. Create the main class to demonstrate its use
public class Q8 {
    
    // Method that throws the custom exception if age is less than 18
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            // Throwing the custom exception with a specific message
            throw new InvalidAgeException("Age is " + age + ". Must be at least 18 to proceed.");
        } else {
            System.out.println("Age is " + age + ". Validation successful! Access granted.");
        }
    }

    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter your age: ");
        
        // Read the age entered by the user
        int userAge = scanner.nextInt();

        // Validate the user's input
        try {
            validateAge(userAge);
        } catch (InvalidAgeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            // Close the scanner to prevent resource leaks
            scanner.close();
        }
    }
}