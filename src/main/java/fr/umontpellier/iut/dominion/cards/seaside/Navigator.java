package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.ArrayList;
import java.util.List;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Navigateur (Navigator)
 * <p>
 * +2 Pièces
 * Consultez les 5 premières cartes de votre pioche.
 * Défaussez-les toutes ou replacez-les sur votre pioche dans l'ordre de
 * votre choix.
 */
public class Navigator extends Card {
    public Navigator() {
        super("Navigator", 4, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.incrementMoney(2);
        List<Card> cartes = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Card c = p.getCardFromDeck();
            if (c == null) {
                break;
            }
            p.getCardsInDrawOriginel().removeLast();
            cartes.add(c);
        }
        if(!cartes.isEmpty()) {
            String choix = p.chooseStringFromButtons("Voulez vous défaussez les cartes ?", java.util.List.of(new fr.umontpellier.iut.dominion.Button("oui", "y"), new fr.umontpellier.iut.dominion.Button("non", "n")), false);
            if(choix.equals("y")) {
                for(Card c : new ArrayList<>(cartes)) {
                    c.moveTo(p.getCardsInDiscardOriginel());
                }
            } else {
                while (!cartes.isEmpty()) {
                    Card c = p.chooseCardFromButtons("Choisissez la prochaine carte à remettre sur la pioche", cartes, false);
                    cartes.remove(c);
                    c.moveTo(p.getCardsInDrawOriginel());
                }
            }
        }
    }
}
