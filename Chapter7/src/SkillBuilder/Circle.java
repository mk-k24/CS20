package SkillBuilder;


public class Circle {

    private double radius;

    // Default constructor
    public Circle() {
        radius = 0;
    }

    // Constructor with radius
    public Circle(double r) {
        radius = r;
    }

    // Set radius
    public void setRadius(double r) {
        radius = r;
    }

    // Get radius
    public double getRadius() {
        return radius;
    }

    // Calculate circumference
    public double circumference() {
        return 2 * Math.PI * radius;
    }

    // Display area formula
    public static void displayAreaFormula() {
        System.out.println("Area = PI * radius * radius");
    }

    // Check if two circles are equal
    public boolean equals(Object obj) {
        Circle other = (Circle) obj;

        if (radius == other.radius) {
            return true;
        }
        else {
            return false;
        }
    }

    // Display circle information
    public String toString() {
        return "Circle radius: " + radius;
    }
}
