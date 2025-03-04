package cardgame;

public class CardDeck
{
    private Card[] cards;

    public CardDeck()
    {
        cards = new Card[52];
        int counter = 0;
        for (int suit = 0; suit < 4; suit++)
        {
            for (int number = 1; number <= 13; number++)
            {
                cards[counter] = new Card(number, suit);
                counter++;
            }
        }
    }

    public Card[] getCards()
    {
        return cards;
    }

    @Override
    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        builder.append("CardDeck has " + cards.length + " cards\n");
        for (Card card : cards)
        {
            builder.append(card.toString());
        }

        return builder.toString();
    }
}
