package week8.encryptable;

import java.util.ArrayList;

public class Password implements Encryptable
{
    private String pass;
    private boolean encrypted;
    private String key;
    private final char[] ALPHABET = "abcdefghijklmnopqrstuvwxyz".toCharArray();
    private ArrayList<Integer> shift = new ArrayList<Integer>();

    public Password(String password)
    {
        pass = password;
        encrypted = false;
        key = "gastroenterology";
    }

    public void key()
    {
        for (int i = 0; i < key.length(); i++)
            for (int j = 0; j < ALPHABET.length; j++)
            {
                if (key.charAt(i) == ALPHABET[j]) shift.add(j+1);
            }
    }
    @Override
    public void encrypt()
    {
        key();
        if(!encrypted)
        {
            StringBuilder masked = new StringBuilder();
            for (int i = 0; i < pass.length(); i++)
            {
                masked.append((char) (pass.charAt(i) + shift.get(i)));
            }
            pass = masked.toString();
            encrypted = true;
        }
    }

    @Override
    public String decrypt()
    {
        key();
        StringBuilder unMasked = new StringBuilder();
        if (encrypted)
        {
            for (int i = 0; i < pass.length(); i++)
            {
                unMasked.append((char) (pass.charAt(i) - shift.get(i)));
            }
            pass = unMasked.toString();
            encrypted = false;
        }
        return unMasked.toString();
    }

    @Override
    public String toString()
    {
        if (encrypted) return "Encrypted Password: " + pass;
        else return "Unencrypted Password: " + pass;
    }
}
