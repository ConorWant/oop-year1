package week5;


public class Dealer
{
    public static void main(String[] args)
    {
        System.out.println("////////////////////");
        System.out.println("  Five card Dealer");
        System.out.println("////////////////////\n");
        CardDeck deck = new CardDeck();
        deck.shuffleDeck();

        for (int i = 0; i < 5; i++)
        {
            Card card = deck.dealCard();
            System.out.println("Card " + (i + 1) + ": " + card);
        }

    }
}
