package cardgame;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Dealer
{
    ArrayList<Card> cards;

    public Dealer(CardDeck deck)
    {
        cards = new ArrayList<Card>(Arrays.asList(deck.getCards()));
    }

    public Card dealCard()
    {
        return cards.removeFirst();
    }

    public void shuffle()
    {
        Collections.shuffle(cards);
    }

    public boolean hasCards()
    {
        return !cards.isEmpty();
    }
}