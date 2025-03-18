package week7;

import java.util.Arrays;


public class Nurse extends Employee
{
    private static final String[] NURSE_SPECIALITIES = {"Practitioner", "Obstetrics", "Trauma", "Midwife"};
    public Nurse()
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
        if (Arrays.stream(NURSE_SPECIALITIES).anyMatch(speciality::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid nurse speciality");
        }
    }

    @Override
    public String toString() {
        return "Nurse " + super.toString() + ", specialises in " + speciality;
    }
}
