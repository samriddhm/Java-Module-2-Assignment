// Import the MathUtils class from the utilities package
import utilities.MathUtils;

public class Q1 {
    public static void main(String[] args) {
        // Create an instance of MathUtils
        MathUtils math = new MathUtils();
        
        // Use the add method
        int num1 = 15;
        int num2 = 25;
        int sum = math.add(num1, num2);
        
        // Display the result
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
    }
}