// Import the necessary classes from the java.util package
import java.util.ArrayList;
import java.util.List;

public class Q3 {
    public static void main(String[] args) {
        // 1. Create an ArrayList to store integers
        List<Integer> numbers = new ArrayList<>();

        // 2. Add integers to the list
        numbers.add(10);
        numbers.add(25);
        numbers.add(50);
        numbers.add(75);
        numbers.add(100);

        // 3. Display the entire list at once
        System.out.println("The complete list of integers: " + numbers);

        // 4. Display the integers one by one using a loop
        System.out.println("\nIterating through the list:");
        for (int number : numbers) {
            System.out.println("Value: " + number);
        }
    }
}