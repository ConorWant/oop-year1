package week5;


import java.util.ArrayList;
import java.util.Collections;

public class CardDeck
{
    private ArrayList<Card> deck;

    public CardDeck()
    {
        deck = new ArrayList<Card>();


        for (int suit = 0; suit < 4; suit++)
        {
            for (int faceValue = 1; faceValue <= 13; faceValue++)
            {
                deck.add(new Card(faceValue, suit));
            }
        }
    }

    public Card dealCard()
    {
        return deck.removeFirst();
    }

    public void shuffleDeck()
    {
        Collections.shuffle(deck);
    }


    @Override
    public String toString()
    {
        for (Card card : deck)
        {
            System.out.println(card);
        }
        return "";

    }
}
