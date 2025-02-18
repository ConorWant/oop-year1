package week3;

public class PunctuationMarks
{
    public static void main(String[] args)
    {
        String poem = "Mary had a little lamb, her fleece was as white as snow, and everywhere Mary went, the lamb" +
                " was sure to go. -that was a nice poem- the end";
        int fullStopCount = 0;
        int exclamationMarkCount = 0;
        int commaCount = 0;
        int singleQuoteCount = 0;
        int doubleQuoteCount = 0;
        int semicolonCount = 0;
        int colonCount = 0;
        int hyphenCount = 0;
        int questionMarkCount = 0;
        int total = 0;

        for (int i = 0; i < poem.length(); i++)
            switch (poem.charAt(i))
            {
                case '.':
                    fullStopCount++;
                    total++;
                    break;
                case '!':
                    exclamationMarkCount++;
                    total++;
                    break;
                case ',':
                    commaCount++;
                    total++;
                    break;
                case '\'':
                    singleQuoteCount++;
                    total++;
                    break;
                case '\"':
                    doubleQuoteCount++;
                    total++;
                    break;
                case ';':
                    semicolonCount++;
                    total++;
                    break;
                case ':':
                    colonCount++;
                    total++;
                    break;
                case '-':
                    hyphenCount++;
                    total++;
                    break;
                case '?':
                    questionMarkCount++;
                    total++;
                    break;
            }
        System.out.println("**************************************");
        System.out.println("\t   PUNCTUATION MARKS TABLE");
        System.out.println("**************************************");
        System.out.println("Punctuation mark\t\tOccurrences");
        System.out.println("Full stop\t\t\t\t" + fullStopCount);
        System.out.println("Exclamation mark\t\t" + exclamationMarkCount);
        System.out.println("Comma\t\t\t\t\t" + commaCount);
        System.out.println("Single quote\t\t\t" + singleQuoteCount);
        System.out.println("Double quote\t\t\t" + doubleQuoteCount);
        System.out.println("Semicolon\t\t\t\t" + semicolonCount);
        System.out.println("Colon\t\t\t\t\t" + colonCount);
        System.out.println("Hyphen\t\t\t\t\t" + hyphenCount);
        System.out.println("Question mark\t\t\t" + questionMarkCount);
        System.out.println("Total\t\t\t\t\t" + total);
    }
}
