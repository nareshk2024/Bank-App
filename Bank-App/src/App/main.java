package App;

import Domain.Customer;
import Domain.Transection;
import Repository.TransactionRepository;
import Service.BankService;
import Service.BankServiceiml;

import java.util.Scanner;

public class main {

    static void main(String[] args) {
        BankService bankService = new BankServiceiml();
        boolean running = true;
        System.out.println("<-------WELCOME TO CONSOLE BANK--------->");
        while (running) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("""
                    1)Open Account
                    2)Deposit
                    3)Withdraw
                    4)Transfer
                    5)Account Statement
                    6)List Accounts
                    7)Search Accounts
                    0)Exit
                    """);
            System.out.print("Choose Option From Above: ");
            String choice = scanner.nextLine().trim();
            System.out.println("Choice: " + choice);

            switch (choice) {
                case "1" -> OpenAccount(scanner, bankService);
                case "2" -> deposit(scanner,bankService);
                case "3" -> withDraw(scanner,bankService);
                case "4" -> transfer(scanner,bankService);
                case "5" -> statement(scanner,bankService);
                case "6" -> Listaccount(scanner, bankService);
                case "7" -> searchAccount(scanner,bankService);
                case "0" -> running = false;


            }
        }

    }

        private static void OpenAccount (Scanner scanner, BankService bankService){
            System.out.println("Customer Name: ");
            String name = scanner.nextLine();
            System.out.println("Customer Email: ");
            String email = scanner.nextLine().trim();
            System.out.println("Account Type (Saving/Current): ");
            String accountType = scanner.nextLine().trim();
            System.out.println("Initial Deposit: ");
            String deposit = scanner.nextLine().trim();
            Double intialDeposit = Double.valueOf(deposit);
            String AccountNumber = bankService.OpenAccount(name,email,accountType);
            if (intialDeposit > 0) {
                bankService.deposit(AccountNumber,intialDeposit,"initialDeposit");
            }
            System.out.println("Account Opened"+  "  Account No: "+AccountNumber);

        }

        private static void deposit (Scanner scanner,BankService bankService){
            System.out.println("Account Number: ");
            String AccountNumber = scanner.nextLine().trim();
            System.out.println("Amount: ");
            Double amount = Double.valueOf(scanner.nextLine().trim());
            System.out.println("Deposited");
            bankService.deposit(AccountNumber,amount,"Deposit");
            System.out.println("Amount Deposited Successfully");
        }

        private static void withDraw (Scanner scanner,BankService bankService){
            System.out.print("Account Number: ");
            String AccountNumber = scanner.nextLine().trim();
            System.out.print("Amount: ");
            Double amount = Double.valueOf(scanner.nextLine().trim());
            bankService.withdraw(AccountNumber,amount,"withdraw");
            System.out.println("Withdraw Successfully");
        }

        private static void transfer (Scanner scanner,BankService bankService){
            System.out.println("From Account: ");
            String fromAcc = scanner.nextLine().trim();
            System.out.println("To Account: ");
            String toAcc = scanner.nextLine().trim();
            System.out.println("Amount: ");
            Double amount = Double.valueOf(scanner.nextLine().trim());
            bankService.transfer(fromAcc,toAcc,amount,"transfer");
            System.out.println("Transfer Successfully");
        }

        private static void statement (Scanner scanner,BankService bankService){
            System.out.println("Account Number: ");
            String AccountNo = scanner.nextLine().trim();
            bankService.getStatement(AccountNo)
                    .forEach(t->{
                        System.out.println(t.getTimeStamp()+" | "+t.getType()+" | "+t.getAmount()+" | "+t.getNote());
                    });

        }

        private static void Listaccount (Scanner scanner, BankService bankService){
            bankService.ListAccounts().forEach(a -> {
                System.out.println(a.getAccountNumber() + " | " + a.getAccountType() + " | " + a.getBalance());
            });
        }

        private static void searchAccount (Scanner scanner,BankService bankService){
            System.out.println("Customer name contains: ");
            String customerName = scanner.nextLine();
            bankService.searchAccountsByCustomerName(customerName)
                    .forEach(a-> System.out.println(a.getAccountNumber()+" | "+
                            a.getAccountType()+" | "+ " | "+a.getBalance()));


        }
    }
