package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Coupeur de bourse (Cutpurse)
 * <p>
 * +2 Pièces
 * Tous vos adversaires défaussent un Cuivre (Copper) (ou dévoilent une main
 * sans Cuivre).
 */
public class Cutpurse extends Card {
    public Cutpurse() {
        super("Cutpurse", 4, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        p.incrementMoney(2);

        for(Player joueur : p.getGame().getPlayers()) {
            if(joueur == p ) continue;
            if(joueur.estProteger()) continue;
            Card cuivre = null;
            for(Card c : joueur.getCardsInHandOriginel()) {
                if(c.hasName("Copper")) {
                    cuivre = c;
                    break;
                }
            }
            if (cuivre != null) {
            cuivre.moveTo(joueur.getCardsInDiscardOriginel());
            }
        }
    }
}
