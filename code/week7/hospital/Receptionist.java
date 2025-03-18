package week7.hospital;

import java.util.Arrays;
import java.util.Scanner;


public class Receptionist extends Employee
{
    private static final String[] RECEPTIONIST_SPECIALITIES = {"records", "queries", "appointments"};

    public Receptionist()
    {
        super();
    }

    @Override
    public String getSpeciality()
    {
        return speciality;
    }

    @Override
    public void setSpeciality(String speciality)
    {
        if (Arrays.stream(RECEPTIONIST_SPECIALITIES).anyMatch(speciality.toLowerCase()::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid receptionist speciality");
        }
    }

    @Override
    public void createEmployee()
    {
        super.createEmployee();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter speciality: ");
        speciality = sc.nextLine();
        setSpeciality(speciality);
    }

    @Override
    public String toString() {
        return "Cook " + super.toString() + ", specialises in " + speciality;
    }

}
