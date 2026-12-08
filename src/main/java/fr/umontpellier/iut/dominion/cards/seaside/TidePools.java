package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Marée (Tide Pools)
 * <p>
 * +3 Cartes
 * +1 Action
 * Au début de votre prochain tour, défaussez 2 cartes.
 */
public class TidePools extends Card {
    public TidePools() {
        super("Tide Pools", 4, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        this.setRemainingDurationTurns(1);
        p.incrementAction(1);
        for(int i = 0; i < 3; i++) {
            p.drawToHand();
        }
    }

    @Override
    public void playNextTurn(Player p) {
        for (int i = 0; i < 2; i++) {
            Card c = p.chooseCardFromHand("Défaussez une carte", false);
            c.moveTo(p.getCardsInDiscardOriginel());
        }
    }
}
