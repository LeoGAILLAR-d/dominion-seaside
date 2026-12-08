package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Havre (Haven)
 * <p>
 * +1 Carte
 * +1 Action
 * Mettez de côté une carte de votre main face cachée (sous cette carte).
 * Au début de votre prochain tour, prenez-la en main.
 */
public class Haven extends Card {
    private Card setAsideCard;

    public Haven() {
        super("Haven", 2, CardType.ACTION, CardType.DURATION);
    }

    @Override
    public void play(Player p) {
        setAsideCard = null;
        this.setRemainingDurationTurns(1);
        p.incrementAction(1);
        p.drawToHand();
        Card c = p.chooseCardFromHand("Choisissez une carte à mettre de côté", true);
        if(c != null) {
            setAsideCard = c;
            c.moveTo(p.getCardsSetAsideOriginel());
        }
    }

    @Override
    public void playNextTurn(Player p) {
        if(setAsideCard != null) {
            setAsideCard.moveTo(p.getCardsInHandOriginel());
        }
    }
}
