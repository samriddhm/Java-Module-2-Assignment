import java.io.IOException;
import java.util.Scanner;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

// 1. Create the custom exception class
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class Q9 {
    // Initialize the logger for this class
    private static final Logger logger = Logger.getLogger(Q9.class.getName());

    // Method that throws the custom exception
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("User age is " + age + ". Minimum required age is 18.");
        } else {
            System.out.println("Age is " + age + ". Validation successful!");
        }
    }

    public static void main(String[] args) {
        // 2. Set up the FileHandler to write logs to "error.log"
        try {
            // The 'true' parameter appends to the file if it already exists
            FileHandler fileHandler = new FileHandler("error.log", true);
            fileHandler.setFormatter(new SimpleFormatter()); // Format as plain text
            logger.addHandler(fileHandler);
            
            // Optional: Prevent the logger from printing to the console as well
            logger.setUseParentHandlers(false);
            
        } catch (IOException e) {
            System.out.println("Failed to initialize logger: " + e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your age: ");
        int userAge = scanner.nextInt();

        // 3. Validate age and log the exception if it occurs
        try {
            validateAge(userAge);
        } catch (InvalidAgeException e) {
            System.out.println("Invalid age entered! The error has been logged to 'error.log'.");
            
            // Log the error to the file with a SEVERE level
            logger.log(Level.SEVERE, "An InvalidAgeException was caught", e);
        } finally {
            scanner.close();
        }
    }
}