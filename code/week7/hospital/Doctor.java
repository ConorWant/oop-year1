package week7.hospital;

import java.util.Arrays;
import java.util.Scanner;

public class Doctor extends Employee
{
    private static final String[] DOCTOR_SPECIALITIES = {"neurology", "pediatrics", "gp", "oncology"};

    public Doctor()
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
        if (Arrays.stream(DOCTOR_SPECIALITIES).anyMatch(speciality.toLowerCase()::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid doctor speciality");
        }
    }

    @Override
    public String toString() {
        return "Doctor " + super.toString() + ", specialises in " + speciality;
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
}
