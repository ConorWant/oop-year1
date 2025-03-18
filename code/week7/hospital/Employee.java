package week7.hospital;

import java.util.Scanner;

public abstract class Employee
{
    protected String empNumber;
    protected String firstNames;
    protected String surname;
    protected String speciality;

    public Employee()
    {
    }

    public String getEmpNumber()
    {
        return empNumber;
    }

    public void setEmpNumber(String empNumber)
    {
        this.empNumber = empNumber;
    }

    public String getFirstNames()
    {
        return firstNames;
    }

    public void setFirstNames(String firstNames)
    {
        this.firstNames = firstNames;
    }

    public String getSurname()
    {
        return surname;
    }

    public void setSurname(String surname)
    {
        this.surname = surname;
    }

    abstract public String getSpeciality();

    abstract public void setSpeciality(String speciality);


    public void createEmployee()
    {
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter employee number: ");
     empNumber = sc.nextLine();
     System.out.print("Enter first name: ");
     firstNames = sc.nextLine();
     System.out.print("Enter surname: ");
     surname = sc.nextLine();
     setEmpNumber(empNumber);
     setFirstNames(firstNames);
     setSurname(surname);
    }


    @Override
    public String toString() {
        return getFirstNames() + " " + getSurname() + ", employee number: " + getEmpNumber();
    }
}
