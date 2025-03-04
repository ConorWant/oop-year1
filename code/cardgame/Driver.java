package cardgame;

public class Driver
{
    public static void main(String[] args) {
        CardDeck deck = new CardDeck();
        String[] names = {"Abe", "Bob", "Cath", "Dennis"};
        Player[] players = new Player[4];
        for (int i = 0; i < 4; i++) {
            players[i] = new Player(names[i]);
        }

        Dealer dealer = new Dealer(deck);
        dealer.shuffle();

        while (dealer.hasCards())
        {
            for (Player player : players)
            {
                Card card = dealer.dealCard();
                player.addCard(card);
            }
        }

        for (Player player : players)
        {
            System.out.print(player);
        }
    }
}
