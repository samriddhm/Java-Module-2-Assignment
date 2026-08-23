package shapesQ2;

public class CircleQ2 implements ShapeQ2 {
    private double radius;

    // Constructor
    public CircleQ2(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}