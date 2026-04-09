package problem4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CardDeck {
    private List<Card> cardDeck;
    private String suitArrays [];
    private String faceValueArrays [];
    public CardDeck() {
        cardDeck = new ArrayList<>();
        suitArrays = new String[] {"Hearts" ,"Diamonds", "Spades",  "Clubs"};
        faceValueArrays = new String[] 
        {"Ace", "Jack", "Queen", "King", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten" };
    }

    public void createDeck () {
        for (int i = 0; i < suitArrays.length; i++) {
            for (int j = 0; j < faceValueArrays.length; j++) {
                Card card = new Card(suitArrays[i], faceValueArrays[j]);
                cardDeck.add(card);
            }
        }
    }

    public void shuffle () {
        Collections.shuffle(cardDeck);
    }

    public Card dealCard() {
        if (!cardDeck.isEmpty()) {
            // remove trả về phần tử và xóa nó khỏi list
            return cardDeck.remove(0);
        }
        return null;
    }



}
