package shapesQ2;

public class RectangleQ2 implements ShapeQ2 {
    private double length;
    private double width;

    // Constructor
    public RectangleQ2(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public double perimeter() {
        return 2 * (length + width);
    }
}