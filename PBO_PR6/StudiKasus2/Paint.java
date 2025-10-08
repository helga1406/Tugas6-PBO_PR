//*****************************************
// Paint.java
//
// Represents a type of paint that has
// a fixed area covered by a gallon.
//*****************************************
public class Paint {
    private double coverage; // number of square feet per gallon

    // Constructor
    public Paint(double c) {
        coverage = c;
    }

    // Returns the amount of paint (in gallons)
    // needed to paint the shape
    public double amount(Shape s) {
        System.out.println("Computing amount for " + s);
        return s.area() / coverage;
    }
}
