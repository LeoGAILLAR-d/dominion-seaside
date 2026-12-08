package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte marine (Sea Chart)
 * <p>
 * +1 Carte
 * +1 Action
 * Dévoilez la carte du haut de votre pioche. Si vous en avez un exemplaire
 * en jeu, prenez-la en main.
 */
public class SeaChart extends Card {
    public SeaChart() {
        super("Sea Chart", 3, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.incrementAction(1);
        p.drawToHand();
        Card vu = p.getCardFromDeck();
        if(vu == null) {
            return;
        }
        boolean present = false;
        for(Card c : p.getCardsInPlay()) {
            if(c.hasSameNameAs(vu)) {
                present = true;
            }
        }
        if(present) {
            p.getCardsInDrawOriginel().removeLast();
            vu.moveTo(p.getCardsInHandOriginel());
        }
    }
}
