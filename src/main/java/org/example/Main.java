package org.example;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Locale;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        HashMap<String,Integer> users = new HashMap<>();

        System.out.println("Welcome to MiniBank");
        Scanner sc = new Scanner(System.in);
        int selectOption = 1;
        while (selectOption != 0) {

            Menu.printMenu();

            System.out.print("Select an option: ");
            try {
                selectOption = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input!");
                sc.nextLine();
                continue;
            }

            switch (selectOption) {
                case 1 -> Bank.createAccount(users, sc);
                case 2 -> Bank.depositMoney(users, sc);
                case 3 -> Bank.withdrawMoney(users, sc);
                case 4 -> Bank.transferMoney(users, sc);
                case 5 -> Bank.checkBalance(users, sc);
                case 6 -> Bank.showAllAccounts(users);
                case 0 -> System.out.println("Menu closed");
                default -> System.out.println("Invalid option!");
            }
        }
    }
}
