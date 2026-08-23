// Define a functional interface
@FunctionalInterface
interface SquareCalculator {
    int compute(int number);
}

public class Q6 {
    // A static method to find the square of a number
    public static int calculateSquare(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        // Implement the functional interface using a method reference to the static method
        SquareCalculator squareRef = Q6::calculateSquare;

        int numberToSquare = 12;

        // Call the method via the functional interface
        int result = squareRef.compute(numberToSquare);

        System.out.println("The square of " + numberToSquare + " is: " + result);
    }
}