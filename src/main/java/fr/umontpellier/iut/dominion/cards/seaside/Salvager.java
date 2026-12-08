package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

public class Salvager extends Card {
    public Salvager() {
        super("Salvager", 4, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.incrementBuys(1);
        Card c = p.chooseCardFromHand("Choose a card to trash", false);
        if (c != null) {
            p.incrementMoney(c.getCost());
            p.getGame().moveCardToTrash(c);
        }
    }
}