package week7;

import java.util.Scanner;

public class Doctor extends Employee
{
    private String medicalSchool;

    public String getMedicalSchool()
    {
        return medicalSchool;
    }

    public void setMedicalSchool(String medicalSchool)
    {
        this.medicalSchool = medicalSchool;
    }

    @Override
    public void createEmployee(String jobTitle)
    {
        Scanner sc = new Scanner(System.in);
        super.createEmployee(jobTitle);
        System.out.println("Enter medical school: ");
        String medicalSchool = sc.nextLine();
        setMedicalSchool(medicalSchool);
    }
}
