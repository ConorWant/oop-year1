package cardgame;

public class Card
{
    private int number;
    private int suit;

    private final int SPADES = 0;
    private final int HEARTS = 1;
    private final int CLUBS = 2;
    private final int DIAMONDS = 3;


    public Card(int number, int suit)
    {
        this.number = number;
        this.suit = suit;
    }

    @Override
    public String toString()
    {
        String str = switch(suit)
        {
            case SPADES -> "Spades";
            case HEARTS -> "Hearts";
            case CLUBS -> "Clubs";
            case DIAMONDS -> "Diamonds";
            default -> "NO SUIT";
        };

        return number + " of " + str + "\n";
    }
}
