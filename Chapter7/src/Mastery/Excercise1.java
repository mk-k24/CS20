package Mastery;

import java.util.Scanner;

public class Excercise1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PiggyBank bank = new PiggyBank();
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n1. Show total in bank.");
            System.out.println("2. Add a penny.");
            System.out.println("3. Add a nickel.");
            System.out.println("4. Add a dime.");
            System.out.println("5. Add a quarter.");
            System.out.println("6. Take money out of bank.");
            System.out.println("Enter 0 to quit.");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.println("Total in bank: $" + bank.getTotal());
            } else if (choice == 2) {
                bank.addPenny();
            } else if (choice == 3) {
                bank.addNickel();
            } else if (choice == 4) {
                bank.addDime();
            } else if (choice == 5) {
                bank.addQuarter();
            } else if (choice == 6) {
                System.out.print("How much money do you want to take out? ");
                double amount = input.nextDouble();
                bank.takeMoney(amount);
            } else if (choice == 0) {
                System.out.println("Bye!");
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}

class PiggyBank {
    private int pennies;
    private int nickels;
    private int dimes;
    private int quarters;

    public PiggyBank() {
        pennies = 0;
        nickels = 0;
        dimes = 0;
        quarters = 0;
    }

    public void addPenny() {
        pennies = pennies + 1;
    }

    public void addNickel() {
        nickels = nickels + 1;
    }

    public void addDime() {
        dimes = dimes + 1;
    }

    public void addQuarter() {
        quarters = quarters + 1;
    }

    public double getTotal() {
        double total = (pennies * 0.01) + (nickels * 0.05) + (dimes * 0.10) + (quarters * 0.25);
        return Math.round(total * 100.0) / 100.0;
    }

    public void takeMoney(double amount) {
        if (amount > getTotal()) {
            System.out.println("You don't have enough money!");
        } else {
            double newTotal = getTotal() - amount;
            int cents = (int) Math.round(newTotal * 100);

            quarters = cents / 25;
            cents = cents % 25;

            dimes = cents / 10;
            cents = cents % 10;

            nickels = cents / 5;
            cents = cents % 5;

            pennies = cents;
        }
    }
}