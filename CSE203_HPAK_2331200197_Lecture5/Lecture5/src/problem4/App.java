package problem4;

public class App {
    public static void main(String[] args) {
        CardDeck deck = new CardDeck();
        deck.createDeck();
        deck.shuffle();

        CardPlayer player = new CardPlayer();
        for (int i = 0; i < 5; i++) {
            player.addCard(deck.dealCard());
        }
        player.showAllCard();
    }
}
