package SkillBuilder;

public class TestCircle {

    public static void main(String[] args) {

        // Create first circle
        Circle spot = new Circle();
        spot.setRadius(3);

        System.out.println("Circle radius: " + spot.getRadius());
        System.out.println("Circle circumference: " + spot.circumference());

        // Create second circle using constructor
        Circle circle2 = new Circle(5);

        System.out.println(circle2);

        // Display area formula
        Circle.displayAreaFormula();

        // Create third circle
        Circle circle3 = new Circle(5);

        // Test equals method
        System.out.println("Are the circles equal? " + circle2.equals(circle3));

        System.out.println("Are the circles equal? " + spot.equals(circle2));
    }
}
