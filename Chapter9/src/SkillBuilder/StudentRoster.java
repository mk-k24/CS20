
package SkillBuilder;

import java.util.Scanner;

public class StudentRoster {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner userinput = new Scanner(System.in);

        // Ask how many students are in the class
        System.out.print("Enter the number of students: ");
        int amount = userinput.nextInt();
        userinput.nextLine();

        // Create an array to store student names
        String[] students = new String[amount];

        // Get each student's name
        for (int i = 0; i < students.length; i++) {
            System.out.print("Enter student name: ");
            students[i] = userinput.nextLine();
        }

        // Display the student roster
        System.out.println("\nStudent Roster");

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        userinput.close();
    }
}
