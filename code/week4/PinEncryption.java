package week4;

import java.util.Random;
import java.util.Scanner;

public class PinEncryption
{
    public static void main(String[] args)
    {
        int pin;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 4 digit pin to encrypt: ");
        pin = sc.nextInt();
        String hexPin = Integer.toHexString(pin);

        Random rand = new Random();
        int rand1 = rand.nextInt(64537) + 1000;
        int rand2 = rand.nextInt(64537) + 1000;
        String hexRand1 = Integer.toHexString(rand1);
        String hexRand2 = Integer.toHexString(rand2);

        String encryptedPin;
        encryptedPin = hexRand1 +hexPin + hexRand2;
        System.out.println(encryptedPin);
    }
}
