package problem4;

import java.util.ArrayList;
import java.util.List;

public class CardPlayer {
    private List<Card> cards_On_Hand;

    public CardPlayer() {
        cards_On_Hand = new ArrayList<>();
    }
    
    public void addCard (Card card) {
        cards_On_Hand.add(card);
    }

    public void showAllCard () {
        for (Card card : cards_On_Hand) {
            System.out.println(card);
        }
    }
}
