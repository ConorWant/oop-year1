package week9.bankaccount;

import java.util.Scanner;


public class AccountDriver
{
    public static void main(String[] args)
    {
        boolean quit = false;
        while (!quit)
        {
            Account account = new Account();
            account.readAccounts("BankAccounts.txt");
            Scanner sc = new Scanner(System.in);
            System.out.println("Select an option");
            System.out.println("1: Create a new account ");
            System.out.println("2: Deposit ");
            System.out.println("3: Withdraw ");
            System.out.println("4: Check Balance ");
            System.out.println("5: Exit");
            String choice = sc.nextLine();

            switch (choice)
            {
                case "1":
                    account.createAccount();
                    break;

                case "2":
                    account.deposit(account.accessAccount());
                    break;

                case "3":
                    account.withdraw(account.accessAccount());
                    break;

                case "4":
                    account.checkBalance(account.accessAccount());

                case "5":
                    quit = true;
                    break;
            }
        }
    }
}
