package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Navigatrice (Sailor)
 * <p>
 * +1 Action
 * Une fois durant ce tour, quand vous recevez une carte Durée (Duration),
 * vous pouvez la jouer.
 * Au début de votre prochain tour, +2 Pièces et vous pouvez écarter une carte
 * de votre main.
 */
public class Sailor extends Card {
    public Sailor() {
        super("Sailor", 4, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        this.setRemainingDurationTurns(1);
        p.incrementAction(1);
        p.setSailor(true);
    }

    @Override
    public void playNextTurn(Player p) {
        p.incrementMoney(2);
        p.setSailor(false);
        Card defausse = p.chooseCardFromHand("Défausser une carte", false);
        if(defausse != null) {
            p.getGame().moveCardToTrash(defausse);
        }
    }
}
