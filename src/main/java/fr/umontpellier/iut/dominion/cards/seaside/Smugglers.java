package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.List;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Contrebandiers (Smugglers)
 * <p>
 * Recevez un exemplaire d'une carte coûtant jusqu'à 6 Pièces que le joueur
 * à votre droite a reçues à son dernier tour.
 */
public class Smugglers extends Card {
    public Smugglers() {
        super("Smugglers", 3, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        Player joueur = p.getGame().getPlayers().get((p.getIndex() + 1 ) % p.getGame().getPlayers().size());
        List<Card> choix = joueur.getDernierTour();
        Card carte = p.chooseCardFromSupply("Choisissez une carte",c -> c.getCost() <= 6 && choix.stream().anyMatch(g -> g.hasName(c.getName())), true);
        if(carte != null) {
            Card vole = p.getCardFromSupply(carte.getName());
            if(vole != null) {
                p.gainTo(vole, p.getCardsInDiscardOriginel());
            }
        }
    }
}
