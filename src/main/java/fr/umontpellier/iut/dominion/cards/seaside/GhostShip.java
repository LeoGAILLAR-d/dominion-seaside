package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Vaisseau fantôme (Ghost Ship)
 * <p>
 * +2 Cartes
 * Tous vos adversaires ayant au moins 4 cartes en main placent des cartes
 * de leur main sur leur pioche jusqu'à avoir 3 cartes en main.
 */
public class GhostShip extends Card {
    public GhostShip() {
        super("Ghost Ship", 5, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        for(int i = 0; i < 2; i++) {
            p.drawToHand();
        }
        int nbPlayers = p.getGame().getPlayers().size();
        int index = p.getIndex();
        for (int i = 1; i < nbPlayers; i++) {
            Player suivant = p.getGame().getPlayers().get((index + i) % nbPlayers);
            if (suivant.estProteger()) continue;
            while(suivant.getCardsInHand().size() > 3) {
                Card c = suivant.chooseCardFromHand("Choisissez une carte à remettre sur votre pioche", false);
                if(c != null) {
                    suivant.getCardsInHandOriginel().remove(c);
                    c.moveTo(suivant.getCardsInDrawOriginel());
                }
            }
        }
    }
}
