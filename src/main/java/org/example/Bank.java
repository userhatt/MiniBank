package org.example;

import java.util.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Bank {
    public static void createAccount(HashMap<String, Integer>users, Scanner sc){



        System.out.println("You choose create an account");
        System.out.print("Creat an username: ");
        String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);

        if (namePrint.isEmpty() ||
                Character.isDigit(namePrint.charAt(0)) ||
                namePrint.contains(" ")) {

            System.out.println("Invalid username!");
            return;
        }
        if (users.containsKey(namePrint) == true){
            System.out.println("Account already exists!");
            return;
        }
        users.put(namePrint, 0);
        System.out.println("Account successfully created!");
        System.out.println("Your balance: " + users.get(namePrint) + "EUR");

    }


    public static String getCurrentDateTime() {
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

        return now.format(formatter);
    }

    public static void depositMoney(HashMap<String,Integer>users, Scanner sc, ArrayList<String> transactions){
        System.out.print("Username : ");
        String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);
        if (users.containsKey(namePrint) == false) {
            System.out.println("Username FAILED");
            return;
        }

        System.out.print("Enter deposit amount: ");


        int amountPrint;

        try{
            amountPrint = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
            sc.nextLine();
            return;
        }

        if (amountPrint > Integer.MAX_VALUE - users.get(namePrint)) {
            System.out.println("Balance limit exceeded!");
            return;
        }

        if (!(amountPrint > 0)) {
            System.out.println("amount <= 0");
            return;
        }

        users.put(namePrint, users.get(namePrint) + amountPrint);
        System.out.println("Deposit successful!\n" +
                "Your balance: " + users.get(namePrint) + "EUR");

        transactions.add("[" + getCurrentDateTime() + "] " +  namePrint + " deposited " + amountPrint +" EUR");

    }

    public static void withdrawMoney(HashMap<String,Integer> users , Scanner sc, ArrayList<String> transactions){

        System.out.print("Username : ");
        String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);

        if (users.containsKey(namePrint) == false) {
            System.out.println("Username FAILED");
            return;
        }


        int amountPrint;
        System.out.print("Enter withdrawal amount: ");
        try{
            amountPrint = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e){
            System.out.println("Invalid input!");
            sc.nextLine();
            return;
        }

        if (amountPrint > users.get(namePrint)) {
            System.out.println("Insufficient funds!");
            return;
        }

        if (!(amountPrint > 0)) {
            System.out.println("Amount <= 0!");
            return;
        }

        users.put(namePrint, users.get(namePrint) - amountPrint);
        System.out.println("Withdrawal successful!\n" +
                "Your balance: " + users.get(namePrint) + "EUR");

        transactions.add("[" + getCurrentDateTime() + "] " + namePrint + " withdrew " + amountPrint +" EUR");
    }


    public static void transferMoney(HashMap<String, Integer> users, Scanner sc, ArrayList<String> transactions){
        System.out.print("Enter sender: ");
        String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);

        if (users.containsKey(namePrint) == false) {
            System.out.println("Username FAILED");
            return;
        }
        System.out.print("Enter recipient: ");
        String namePrint2 = sc.nextLine().toLowerCase(Locale.ROOT);

        if (users.containsKey(namePrint2) == false){
            System.out.println("Username FAILED");
            return;
        }

        if (namePrint2.equals(namePrint)){
            System.out.println("User cant send money for himself!");
            return;
        }
        System.out.print("Enter transfer amount: ");
        int amountPrint;

        try{
            amountPrint = sc.nextInt();
            sc.nextLine();
        }
        catch (InputMismatchException e){
            System.out.println("Invalid input!");
            sc.nextLine();
            return;
        }

        if (amountPrint > Integer.MAX_VALUE - users.get(namePrint2)) {
            System.out.println("Balance limit exceeded!");
            return;
        }


        if (amountPrint <= 0){
            System.out.println("Amount < 0");
            return;
        }

        if (amountPrint > users.get(namePrint)) {
            System.out.println("Insufficient funds");
        return;
        }

        users.put(namePrint, users.get(namePrint) - amountPrint);
        users.put(namePrint2, users.get(namePrint2) + amountPrint);
        System.out.println("Transfer successful!");
        System.out.println("Sender balance: " + users.get(namePrint) + "EUR");
        System.out.println("Resipient balance: " + users.get(namePrint2) + "EUR");

        transactions.add("[" + getCurrentDateTime() + "] " + namePrint + " sent " + amountPrint + " EUR to " +  namePrint2);
    }

    public static void checkBalance(HashMap<String, Integer> users, Scanner sc){
        System.out.print("Enter username: ");
        String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);
        if (!(users.containsKey(namePrint))){
            System.out.println("User non c'e");
            return;
        }
        System.out.println("Your balance: " + users.get(namePrint) + "EUR");
    }

    public static void showAllAccounts(HashMap<String, Integer> users){
        if (users.isEmpty()){
            System.out.println("Accounts non ci sono");
        }
        for (String allAccounts : users.keySet()){
            System.out.println(allAccounts + ": " + users.get(allAccounts) + "EUR");
        }
    }


    public static void showTransactionHistory(ArrayList<String> transactions) {
        if (transactions.isEmpty() == true){
            System.out.println("No transactions found!");
            return;
        }
        for (String t : transactions){
            System.out.println(t);
        }
    }

    public static void showUserTransactions(HashMap<String,Integer> users, Scanner sc, ArrayList<String> transactions){
        System.out.print("Username: ");
        String namePrint = sc.nextLine().toLowerCase(Locale.ROOT);
        if (!users.containsKey(namePrint)){
            System.out.println("User non c'e");
            return;
        }
        int n = 0;
        for(String t : transactions) {
            String operation= t.substring(t.indexOf("] ") + 2);
            if ((operation.startsWith(namePrint + " ")) || t.endsWith(" to " + namePrint)) {
                n++;
                System.out.println(t);
            }
        }

        if (n == 0) {
            System.out.println("No transactions found!");
            return;
        }
    }


}


