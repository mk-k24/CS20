package Mastery;

import java.util.Scanner;

public class Excercise2 {

    public static void main(String[] args) {

        Scanner userinput = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = userinput.nextInt();

        Num num = new Num(number);

        char choice = ' ';

        while (choice != 'Q') {

            System.out.println("Show (W)hole number");
            System.out.println("Show (O)nes place");
            System.out.println("Show (T)ens place");
            System.out.println("Show (H)undreds place");
            System.out.println("(Q)uit");

            System.out.print("Enter your choice: ");
            choice = userinput.next().toUpperCase().charAt(0);

            if (choice == 'W') {
                System.out.println("Whole number: " + num.getWholeNumber());
            }
            else if (choice == 'O') {
                System.out.println("Ones digit: " + num.getOnes());
            }
            else if (choice == 'T') {
                System.out.println("Tens digit: " + num.getTens());
            }
            else if (choice == 'H') {
                System.out.println("Hundreds digit: " + num.getHundreds());
            }
            else if (choice == 'Q') {
                System.out.println("Bye Bye");
            }
            else {
                System.out.println("Invalid choice.");
            }
        }

        userinput.close();
    }
}

class Num {

    private int number;

    public Num(int n) {
        number = n;
    }

    public int getWholeNumber() {
        return number;
    }

    public int getOnes() {
        return number % 10;
    }

    public int getTens() {
        return (number / 10) % 10;
    }

    public int getHundreds() {
        return (number / 100) % 10;
    }
}