package week5;

import java.util.Random;

public class Card
{
    int faceValue;
    int suit;

    private final int SPADES = 0;
    private final int HEARTS = 1;
    private final int CLUBS = 2;
    private final int DIAMONDS = 3;

    private final int ACE = 1;
    private final int TWO = 2;
    private final int THREE = 3;
    private final int FOUR = 4;
    private final int FIVE = 5;
    private final int SIX = 6;
    private final int SEVEN = 7;
    private final int EIGHT = 8;
    private final int NINE = 9;
    private final int TEN = 10;
    private final int JACK = 11;
    private final int QUEEN = 12;
    private final int KING = 13;

    public Card(int faceValue, int suit)
    {
        this.faceValue = faceValue;
        this.suit = suit;
    }




    @Override
    public String toString()
    {
        String suitString = switch(suit)
        {
            case SPADES -> "Spades";
            case HEARTS -> "Hearts";
            case CLUBS -> "Clubs";
            case DIAMONDS -> "Diamonds";
            default -> "NO SUIT";
        };

        String faceValueString = switch(faceValue)
        {
            case ACE -> "Ace";
            case TWO -> "Two";
            case THREE -> "Three";
            case FOUR -> "Four";
            case FIVE -> "Five";
            case SIX -> "Six";
            case SEVEN -> "Seven";
            case EIGHT -> "Eight";
            case NINE -> "Nine";
            case TEN -> "Ten";
            case JACK -> "Jack";
            case QUEEN -> "Queen";
            case KING -> "King";
            default -> "";
        };

        return faceValueString + " of " + suitString;
    }
}

