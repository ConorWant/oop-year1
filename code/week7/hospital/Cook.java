package week7.hospital;

import java.util.Arrays;
import java.util.Scanner;


public class Cook extends Employee
{
    private static final String[] COOK_SPECIALITIES = {"breakfast", "lunch", "tea"};

    public Cook()
    {
    }

    @Override
    public String getSpeciality()
    {
        return speciality;
    }

    @Override
    public void setSpeciality(String speciality)
    {
        if (Arrays.stream(COOK_SPECIALITIES).anyMatch(speciality.toLowerCase()::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid cook speciality");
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
