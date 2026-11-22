package b_java_basics.methods_and_call_stack.week2day1;

import java.util.Scanner;

public class secureBankingMenu {
    public static void main(String[] args) {
        // TODO: Initialize Scanner
        Scanner start = new Scanner(System.in);
        int choice;

        // TODO: Create a do-while loop to validate input
        do {
            System.out.println("Display Menu: ");
            System.out.println("1: Check balance");
            System.out.println("2: Deposit funds");
            System.out.println("3: Withdraw cash");
            System.out.println("4: Transfer funds");
            System.out.println("5: Exit");
            System.out.print("Select an option: ");

            choice = start.nextInt();

            if (choice < 1 || choice > 5) {
                System.out.println("Invalid option. Please try again.");
            }
        } while (choice < 1 || choice > 5);

        switch (choice) {
            case 1 -> System.out.println("Displaying account balance...");
            case 2 -> System.out.println("Opening deposit window...");
            case 3 -> System.out.println("Opening withdrawal window...");
            case 4 -> System.out.println("Initiating transfer...");
            case 5 -> System.out.println("Logging out...");
        }

        start.close();
    }
}