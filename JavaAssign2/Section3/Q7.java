public class Q7 {
    public static void main(String[] args) {
        
        System.out.println("=== SCENARIO 1: try-catch only ===");
        try {
            int result = 10 / 0; // This will trigger an ArithmeticException
            System.out.println("Result: " + result); // This line is skipped
        } catch (ArithmeticException e) {
            System.out.println("Catch Block: Cannot divide by zero.");
        }
        
        System.out.println("\n=== SCENARIO 2: try-catch-finally (With Exception) ===");
        try {
            int result = 10 / 0; // Triggers an ArithmeticException
            System.out.println("Result: " + result); // This line is skipped
        } catch (ArithmeticException e) {
            System.out.println("Catch Block: Cannot divide by zero.");
        } finally {
            System.out.println("Finally Block: I execute even if an exception occurs!");
        }
        
        System.out.println("\n=== SCENARIO 3: try-catch-finally (Without Exception) ===");
        try {
            int result = 10 / 2; // Normal division, no exception
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Catch Block: Cannot divide by zero."); // This is skipped
        } finally {
            System.out.println("Finally Block: I execute even when everything goes perfectly!");
        }
    }
}