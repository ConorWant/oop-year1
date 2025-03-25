package week8;//********************************************************************
//  Employee.java       Java Foundations
//
//  Represents a general paid employee.
//********************************************************************

public class Employee extends StaffMember
{
   protected String socialSecurityNumber;
   protected double payRate;
   protected int totalAnnualLeave;
   protected int usedAnnualLeave;

   
   //-----------------------------------------------------------------
   //  Constructor: Sets up this employee with the specified
   //  information.
   //-----------------------------------------------------------------
   public Employee(String eName, String eAddress, String ePhone,
                    String socSecNumber, double rate, int totalHoliday, int usedHoliday)
   {
      super(eName, eAddress, ePhone);

      socialSecurityNumber = socSecNumber;
      payRate = rate;
      totalAnnualLeave = totalHoliday;
      usedAnnualLeave = usedHoliday;
   }

   //-----------------------------------------------------------------
   //  Returns information about an employee as a string.
   //-----------------------------------------------------------------
   public String toString()
   {
      String result = super.toString();

      result += "\nSocial Security Number: " + socialSecurityNumber;

      return result;
   }

   //-----------------------------------------------------------------
   //  Returns the pay rate for this employee.
   //-----------------------------------------------------------------
   public double pay()
   {
      return payRate;
   }

   public int totalHoliday()
   {
      return totalAnnualLeave;
   }

   public int usedHoliday()
   {
      return usedAnnualLeave;
   }

   public int currentHoliday()
   {
      return totalAnnualLeave - usedAnnualLeave;
   }

   public String holiday()
   {
      return "Name: " + name;
   }
}
