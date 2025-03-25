package week8.encryptable;

public class Password implements Encryptable
{
    private String pass;
    private boolean encrypted;
    private String key;
    char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();

    public Password(String password)
    {
        pass = password;
        encrypted = false;
        key = "gastroenterology";
    }

    public void key(String key)
    {
        for (int i = 0; i < key.length(); i++)
            for (int j = 0; j < alphabet.length; j++)
            {
                key.charAt(i)
            }
    }
    @Override
    public void encrypt()
    {
        if(!encrypted)
        {
            String masked = "";
            for (int i = 0; i < pass.length(); i++)
            {
                key.charAt(i)
            }

        }
    }

    @Override
    public String decrypt() {
        return "";
    }
}
