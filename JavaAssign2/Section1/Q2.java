import shapesQ2.CircleQ2;
import shapesQ2.RectangleQ2;
import shapesQ2.ShapeQ2;

public class Q2 {
    public static void main(String[] args) {
        // Create instances of CircleQ2 and RectangleQ2 using the ShapeQ2 interface
        ShapeQ2 myCircle = new CircleQ2(5.0);
        ShapeQ2 myRectangle = new RectangleQ2(4.0, 6.0);

        // Test CircleQ2 methods
        System.out.println("--- CircleQ2 (Radius: 5.0) ---");
        System.out.println("Area: " + myCircle.area());
        System.out.println("Perimeter: " + myCircle.perimeter());

        // Test RectangleQ2 methods
        System.out.println("\n--- RectangleQ2 (4.0 x 6.0) ---");
        System.out.println("Area: " + myRectangle.area());
        System.out.println("Perimeter: " + myRectangle.perimeter());
    }
}