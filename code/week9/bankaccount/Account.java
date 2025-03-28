package week9.bankaccount;

import java.io.*;
import java.math.BigDecimal;
import java.util.*;

import static java.lang.System.exit;

public class Account
{
    private String surname;
    private String firstname;
    private String dob;
    private String address;
    private String phone;
    private String accountNumber;
    private double Balance;
    private final double INTERESTRATE = 1.03;
    ArrayList<Account> accounts = new ArrayList<>();

    public Account() {}
    public Account(String surname, String firstname, String dob, String address, String phone, double startingBalance, String accountNumber)
    {
        this.surname = surname;
        this.firstname = firstname;
        this.dob = dob;
        this.address = address;
        this.phone = phone;
        this.Balance = startingBalance;
        this.accountNumber = accountNumber;
    }

    public String getSurname()
    {
        return surname;
    }

    public void setSurname(String surname)
    {
        this.surname = surname;
    }

    public String getFirstname()
    {
        return firstname;
    }

    public void setFirstname(String firstname)
    {
        this.firstname = firstname;
    }

    public String getDob()
    {
        return dob;
    }

    public void setDob(String dob)
    {
        this.dob = dob;
    }

    public String getAddress()
    {
        return address;
    }

    public void setAddress(String address)
    {
        this.address = address;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public double getBalance()
    {
        return Balance;
    }

    public void setBalance(double balance)
    {
        this.Balance = balance;
    }

    public String getAccountNumber()
    {
        return accountNumber;
    }
    public void setAccountNumber()
    {
        Random rand = new Random();
        int accNumber = (rand.nextInt(8999) + 1000);
        this.accountNumber = String.valueOf(accNumber);
    }

    public void createAccount()
    {
        if (accounts.size() >= 30)
        {
            System.out.println("Sorry we are not taking any new customers at this time");
            exit(0);
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Surname: ");
        setSurname(sc.nextLine());
        System.out.println("Enter Firstname: ");
        setFirstname(sc.nextLine());
        System.out.println("Enter Date of Birth: ");
        setDob(sc.nextLine());
        System.out.println("Enter Address: ");
        setAddress(sc.nextLine());
        System.out.println("Enter Phone Number: ");
        setPhone(sc.nextLine());
        System.out.println("Enter Starting Balance: ");
        setBalance(sc.nextDouble());

        setAccountNumber();
        ArrayList<String> accNumbers = new ArrayList<>();
        for (Account a : accounts)
        {
            accNumbers.add(a.getAccountNumber());
        }
        while (accNumbers.contains(getAccountNumber())) setAccountNumber();
        System.out.println("Your account number is: " + getAccountNumber());

        accounts.add(this);
        writeAccount("BankAccounts.txt", accounts);
    }

    public void readAccounts(String fileName)
    {
        try
        {
            FileReader fileReader = new FileReader(fileName);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String line;
            String[] acc;
            while (true)
            {
                line = bufferedReader.readLine();
                if (line == null) break;
                acc = line.split("\\|");
                Account a = new Account(acc[0], acc[1], acc[2], acc[3], acc[4], Double.parseDouble(acc[5]),acc[6]);
                accounts.add(a);
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found: " + fileName);
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    public void writeAccount(String fileName, ArrayList<Account> accountData)
    {
        StringBuilder line = new StringBuilder();
        for (Account a: accountData)
        {
            line.append(a).append("\n");
        }
        try
        {
            FileWriter myWriter = new FileWriter(fileName);
            myWriter.write(String.valueOf(line));
            myWriter.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found: " + fileName);
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    public String accessAccount()
    {
        boolean flag = true;
        ArrayList<String> accNumbers = new ArrayList<>();
        for (Account a : accounts)
        {
            accNumbers.add(a.getAccountNumber());
        }

        String accNo = null;
        while (flag)
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Account Number (q to quit): ");
            accNo = sc.nextLine();

            if (accNumbers.contains(accNo))
            {
                flag = false;
            } else if (sc.nextLine().equalsIgnoreCase("q"))
            {
                exit(0);
            } else
            {
                System.out.println("Invalid Account Number");
            }
        }
        return accNo;
    }

    public void deposit(String accountNumber)
    {
        double depositAmount = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("How much would you like to deposit?");
        try
        {
            depositAmount = sc.nextDouble();
        }
        catch (InputMismatchException e)
        {
            System.out.println("Please enter a valid deposit amount");
            exit(0);
        }
        for (Account a : accounts)
        {
            if ((BigDecimal.valueOf(depositAmount).scale() > 2))
            {
                System.out.println("Sorry this is not a valid deposit amount");
                System.out.println("Please try a different amount");
                exit(0);
            }
            else if (accountNumber.equals(a.getAccountNumber()))
            {
                a.setBalance(a.getBalance() + depositAmount);
                System.out.println("Your deposit of " + depositAmount + " has been successful");
                System.out.println("Your new balance is : " + a.getBalance());
                writeAccount("BankAccounts.txt", accounts);
            }
        }
    }

    public void withdraw(String accountNumber)
    {
        double withdrawAmount = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("How much would you like to withdraw?");
        try
        {
            withdrawAmount = sc.nextDouble();
        }
        catch (InputMismatchException e)
        {
            System.out.println("Please enter a valid deposit amount");
            exit(0);
        }
        for (Account a : accounts)
        {
            if (accountNumber.equals(a.getAccountNumber()))
            {
                if (a.getBalance() - withdrawAmount < 0)
                {
                    System.out.println("Sorry you do not have enough funds for this transaction");
                    System.out.println("Please try a different amount");
                    exit(0);
                }
                else if ((BigDecimal.valueOf(withdrawAmount).scale() > 2))
                {
                    System.out.println("Sorry this is not a valid withdrawal amount");
                    System.out.println("Please try a different amount");
                    exit(0);
                }
                else
                {
                    a.setBalance(a.getBalance() - withdrawAmount);
                    System.out.println("Your deposit of " + withdrawAmount + " has been successful");
                    System.out.println("Your new balance is : " + a.getBalance());
                    writeAccount("BankAccounts.txt", accounts);
                }

            }
        }
    }

    public void checkBalance(String accountNumber)
    {
        for (Account a : accounts)
        {
            if (accountNumber.equals(a.getAccountNumber()))
            {
                System.out.println("Your balance is " + a.getBalance());
            }
        }
    }

    public void addInterest() 
    {
        readAccounts("BankAccounts.txt");
        for (Account a : accounts)
        {
            a.setBalance((long) (a.getBalance() * INTERESTRATE));
        }
    }


    @Override
    public String toString()
    {
             return getFirstname() + "|" + getSurname() + "|" + getAddress() + "|" +
                     getDob() + "|" + getPhone() + "|" + getBalance() + "|" + getAccountNumber();
    }
}
