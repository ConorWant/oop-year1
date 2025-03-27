package week9.bankaccount;

import java.util.ArrayList;
import java.util.Scanner;

public class Account
{
    private String surname;
    private String firstname;
    private String dob;
    private String address;
    private String phone;
    private int startingBalance;
    private int interestRate;;
    ArrayList<Account> accounts = new ArrayList<>();

    public Account() {}
    public Account(String surname, String firstname, String dob, String address, String phone, int startingBalance)
    {
        this.surname = surname;
        this.firstname = firstname;
        this.dob = dob;
        this.address = address;
        this.phone = phone;
        this.startingBalance = startingBalance;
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

    public int getStartingBalance()
    {
        return startingBalance;
    }

    public void setStartingBalance(int startingBalance)
    {
        this.startingBalance = startingBalance;
    }

    public void createAccount()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Surname: ");
        this.surname = sc.nextLine();
        System.out.println("Enter Firstname: ");
        this.firstname = sc.nextLine();
        System.out.println("Enter Date of Birth: ");
        this.dob = sc.nextLine();
        System.out.println("Enter Address: ");
        this.address = sc.nextLine();
        System.out.println("Enter Phone Number: ");
        this.phone = sc.nextLine();
        System.out.println("Enter Starting Balance: ");
        this.startingBalance = sc.nextInt();

        accounts.add(this);
        for (Account a : accounts) System.out.println(a.toString());
    }
    public void deposit() {}

    public void withdraw() {}

    public void addInterest() {}

    @Override
    public String toString()
    {
             return getFirstname() + " " + getSurname() + " " + getAddress() + " " +
                     getDob() + " " + getPhone() + " " + getStartingBalance();
    }
}
