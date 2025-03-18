package week7;

import java.util.Scanner;

public abstract class Employee
{
    protected String empNumber;
    protected String firstNames;
    protected String Surname;
    protected String speciality;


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
        return Surname;
    }

    public void setSurname(String surname)
    {
        Surname = surname;
    }

    public String getSpeciality()
    {
        return speciality;
    }

    public void setSpeciality(String speciality)
    {
        this.speciality = speciality;
    }

    public void createEmployee(String jobTitle)
    {
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter employee number: ");
     empNumber = sc.nextLine();
     System.out.print("Enter first name: ");
     firstNames = sc.nextLine();
     System.out.print("Enter surname: ");
     Surname = sc.nextLine();
     System.out.print("Enter speciality: ");
     speciality = sc.nextLine();
     setEmpNumber(empNumber);
     setFirstNames(firstNames);
     setSurname(Surname);
     setSpeciality(speciality);

    }
}
