//*****************************************
// Rectangle.java
//
// Represents a rectangle.
//*****************************************
public class Rectangle extends Shape {
    private double length;
    private double width;

    // Constructor
    public Rectangle(double l, double w) {
        super("Rectangle");
        length = l;
        width = w;
    }

    // Returns the area of the rectangle
    public double area() {
        return length * width;
    }

    // Returns the rectangle as a String
    public String toString() {
        return super.toString() + " with length " + length + " and width " + width;
    }
}
