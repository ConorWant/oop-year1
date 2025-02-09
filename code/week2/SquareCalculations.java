package week2;

import java.util.Scanner;

public class SquareCalculations
{
    public static void main(String[] args)
    {
        System.out.println("Please enter the length of a side of the square as an integer: ");
        Scanner sc = new Scanner(System.in);
        int side = sc.nextInt();
        int perimeter = side * 4;
        int area = side * side;
        System.out.println("The perimeter of the square is " + perimeter);
        System.out.println("The area of the square is " + area);

    }


}
