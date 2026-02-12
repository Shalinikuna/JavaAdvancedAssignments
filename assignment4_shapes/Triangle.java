package assignment4_shapes;

public class Triangle extends Shape {

    private double a;
    private double b;
    private double c;

    // Constructor
    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Getters
    public double getSideA() {
        return a;
    }

    public double getSideB() {
        return b;
    }

    public double getSideC() {
        return c;
    }

    @Override
    public double perimeter() {
        return a + b + c;
    }

    @Override
    public double area() {
        double s = perimeter() / 2; // Heron's formula
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}
