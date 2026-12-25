package org.example;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        HashMap<String,Integer> users = new HashMap<>();

        System.out.println("Welcome to MiniBank");
        Scanner sc = new Scanner(System.in);
        int selectOption = 1;
        while (selectOption != 0){
            System.out.println("1. Create account\n" +
                    "2. Deposit money\n" +
                    "3. Withdraw money\n" +
                    "4. Transfer money\n" +
                    "5. Check balance\n" +
                    "6. Show all accounts\n" +
                    "0. Exit");
            System.out.print("Select an option: ");
            selectOption = sc.nextInt();
            sc.nextLine();

            if (selectOption == 1){
                System.out.println("You choose create an account");
                System.out.print("Creat an username: ");
                String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);

                if (namePrint.isEmpty() ||
                        Character.isDigit(namePrint.charAt(0)) ||
                        namePrint.contains(" ")) {

                    System.out.println("Invalid username!");
                    continue;
                }
                if (users.containsKey(namePrint) == true){
                    System.out.println("Account already exists!");
                }
                else{
                    users.put(namePrint, 0);
                    System.out.println("Account successfully created!");
                    System.out.println("Your balance: " + users.get(namePrint) + "EUR");
                }

            }

            if (selectOption == 2){
                System.out.print("Username : ");
                String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);
                if (users.containsKey(namePrint) == true){
                    System.out.print("Enter deposit amount: ");
                    int amountPrint = sc.nextInt();
                    sc.nextLine();
                    if (amountPrint > 0){
                        users.put(namePrint, users.get(namePrint) + amountPrint);
                        System.out.println("Deposit successful!\n" +
                                "Your balance: " + users.get(namePrint) + "EUR");
                    }
                    else{
                        System.out.println("amount <= 0");
                    }
                }
                else{
                    System.out.println("Username FAILED");
                }
            }
            if (selectOption == 3){
                System.out.print("Username : ");
                String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);
                if (users.containsKey(namePrint) == true){
                    System.out.print("Enter withdrawal amount: ");
                    int amountPrint = sc.nextInt();
                    sc.nextLine();
                    if (amountPrint <= users.get(namePrint)){
                        if (amountPrint > 0){
                            users.put(namePrint, users.get(namePrint) - amountPrint);
                            System.out.println("Withdrawal successful!\n" +
                                    "Your balance: " + users.get(namePrint) + "EUR");
                        }
                        else{
                            System.out.println("Amount <= 0!");
                        }
                    }
                    else{
                        System.out.println("Insufficient funds!");
                    }
                }
                else{
                    System.out.println("Username FAILED");
                }
            }
            if (selectOption == 4){
                System.out.print("Enter sender: ");
                String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);
                if (users.containsKey(namePrint) == true){
                    System.out.print("Enter recipient: ");
                    String namePrint2 = sc.nextLine().toLowerCase(Locale.ROOT);
                    if (users.containsKey(namePrint2) == true){
                        if (!(namePrint2.equals(namePrint))){
                            System.out.print("Enter transfer amount: ");
                            int amountPrint = sc.nextInt();
                            sc.nextLine();
                            if (amountPrint > 0){
                                if (amountPrint <= users.get(namePrint)){
                                    users.put(namePrint, users.get(namePrint) - amountPrint);
                                    users.put(namePrint2, users.get(namePrint2) + amountPrint);
                                    System.out.println("Transfer successful!");
                                    System.out.println("Sender balance: " + users.get(namePrint) + "EUR");
                                    System.out.println("Resipient balance: " + users.get(namePrint2) + "EUR");
                                }
                                else{
                                    System.out.println("Insufficient funds");
                                }
                            }
                            else{
                                System.out.println("Amount < 0");
                            }
                        }
                        else{
                            System.out.println("User cant send money for himself!");
                        }
                    }
                    else{
                        System.out.println("Username FAILED");
                    }
                }
                else{
                    System.out.println("Username FAILED");
                }
            }
            if (selectOption == 5){
                System.out.print("Enter username: ");
                String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);
                if (users.containsKey(namePrint)){
                    System.out.println("Your balance: " + users.get(namePrint) + "EUR");
                }
                else{
                    System.out.println("User non c'e");
                }
            }
            if (selectOption == 6){
                if (!(users.isEmpty())){
                    for (String allAccounts : users.keySet()){
                        System.out.println(allAccounts + ": " + users.get(allAccounts) + "EUR");
                    }
                }
                else{
                    System.out.println("Accounts non ci sono");
                }
            }
        }

    }
}
