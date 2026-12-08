package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Plongeur de perles (Pearl Diver)
 * <p>
 * +1 Carte
 * +1 Action
 * Consultez la carte du bas de votre pioche. Vous pouvez la placer sur le haut.
 */
public class PearlDiver extends Card {
    public PearlDiver() {
        super("Pearl Diver", 2, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.incrementAction(1);
        p.drawToHand();

        Card pioche = null;
        if(!p.getCardsInDrawOriginel().isEmpty()) {
            pioche = p.getCardsInDrawOriginel().getFirst();
        }
        if(pioche != null) {
            String choix = p.chooseStringFromButtons("Souhaitez vous mettre cette carte en haut de votre pioche ?", java.util.List.of(new fr.umontpellier.iut.dominion.Button("oui", "y"), new fr.umontpellier.iut.dominion.Button("non", "n")), true);
            if(choix.equals("y")) {
                p.getCardsInDrawOriginel().remove(pioche);
                p.getCardsInDrawOriginel().add(pioche);
            }
        }
    }
}
