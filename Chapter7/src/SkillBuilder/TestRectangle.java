package SkillBuilder;

import java.awt.Rectangle;

public class TestRectangle {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(4, 5);
        Rectangle r2 = new Rectangle(10, 15);

        //Get Width and Height
        System.out.println("Rectangle 1 has a length of " + r1.getWidth() + " and a width of " + r1.getHeight());
        
        // Calculated area manually
        double area = r1.getWidth() * r1.getHeight();
        System.out.println("Rectangle r1 area is " + area);

        if (r1.equals(r2)) {
            System.out.println("Rectangles are equal");
        } else {
            System.out.println("Rectangles are not equal");
        }

        System.out.println(r1);
    }
}
