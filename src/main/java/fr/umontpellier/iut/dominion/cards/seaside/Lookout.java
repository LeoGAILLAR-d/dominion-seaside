package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.ArrayList;
import java.util.List;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Vigie (Lookout)
 * <p>
 * +1 Action
 * Consultez les 3 premières cartes des votre pioche. Écartez-en une.
 * Défaussez-en une. Placez la carte restante sur le haut de votre pioche.
 */
public class Lookout extends Card {
    public Lookout() {
        super("Lookout", 3, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.incrementAction(1);
        List<Card> vu = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Card c = p.getCardFromDeck();
            if(c == null) {
                break;
            }
            p.getDraw().removeLast();
            vu.add(c);
        }
        Card ecarter = p.chooseCardFromButtons("Choisissez la carte à écarter", vu, false);
        vu.remove(ecarter);
        p.getGame().moveCardToTrash(ecarter);

        Card defausse = p.chooseCardFromButtons("Choisissez la carte à défausser", vu, false);
        vu.remove(defausse);
        defausse.moveTo(p.getCardsInDiscardOriginel());

        Card pioche = vu.getFirst();
        pioche.moveTo(p.getCardsInDrawOriginel());
    }
}
