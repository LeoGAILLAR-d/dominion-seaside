package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Entrepôt (Warehouse)
 * <p>
 * +3 Cartes
 * +1 Action
 * Défaussez 3 cartes.
 */
public class Warehouse extends Card {
    public Warehouse() {
        super("Warehouse", 3, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.incrementAction(1);
        for(int i = 0; i < 3; i++) {
            p.drawToHand();
        }
        for (int i = 0; i < 3; i++) {
            Card c = p.chooseCardFromHand("Défaussez une carte", false);
            c.moveTo(p.getCardsInDiscardOriginel());
        }
    }
}
