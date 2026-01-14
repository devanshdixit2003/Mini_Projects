package Mini_Pro_1;

import java.util.List;
import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();
        BankAccount acc;   // ✅ DECLARED ONCE

        while (true) {
            System.out.println("\n--- BANK MANAGEMENT SYSTEM ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Balance Enquiry");
            System.out.println("5. Display Account Details");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    System.out.print("1. Savings 2. Current: ");
                    int type = sc.nextInt();

                    BankAccount account;
                    if (type == 1)
                        account = new SavingsAccount(accNo, name, bal);
                    else
                        account = new CurrentAccount(accNo, name, bal);

                    service.saveAccount(account);
                    System.out.println("Account Created Successfully");
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double amt = sc.nextDouble();

                    List<BankAccount> accounts = service.loadAccounts();
                    boolean found = false;

                    for (BankAccount a : accounts) {
                        if (a.getAccountNumber() == accNo) {
                            a.deposit(amt);
                            found = true;
                            break;
                        }
                    }

                    if (found)
                        service.saveAccount(accounts);
                    else
                        System.out.println("Account Not Found");
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    amt = sc.nextDouble();

                    accounts = service.loadAccounts();
                    found = false;

                    for (BankAccount a : accounts) {
                        if (a.getAccountNumber() == accNo) {
                            a.withdraw(amt);
                            found = true;
                            break;
                        }
                    }

                    if (found)
                        service.saveAccount(accounts);
                    else
                        System.out.println("Account Not Found");
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    acc = service.findAccount(accNo);
                    if (acc != null)
                        System.out.println("Balance: " + acc.getBalance());
                    else
                        System.out.println("Account Not Found");
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    acc = service.findAccount(accNo);
                    if (acc != null)
                        acc.displayAccountDetails();
                    else
                        System.out.println("Account Not Found");
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);
            }
            sc.close();
        }
    }
}
