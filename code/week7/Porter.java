package week7;

import java.util.Arrays;


public class Porter extends Employee
{
    private static final String[] PORTER_SPECIALITIES = {"Transport", "Communication", "Maintenance"};

    public Porter()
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
        if (Arrays.stream(PORTER_SPECIALITIES).anyMatch(speciality::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid porter speciality");
        }
    }
    @Override
    public String toString() {
        return "Porter " + super.toString() + ", specialises in " + speciality;
    }
}
