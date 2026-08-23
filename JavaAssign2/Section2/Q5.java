import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q5 {
    public static void main(String[] args) {
        // Create a list of strings
        List<String> fruits = new ArrayList<>(Arrays.asList(
            "Apple", "Mango", "Banana", "Zebra", "Orange"
        ));

        System.out.println("Original list: " + fruits);

        // Sort the list in descending order using a lambda expression
        // s2.compareTo(s1) reverses the natural (ascending) order
        fruits.sort((s1, s2) -> s2.compareTo(s1));

        System.out.println("Sorted list (Descending): " + fruits);
    }
}