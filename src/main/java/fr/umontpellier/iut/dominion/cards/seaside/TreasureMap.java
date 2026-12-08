package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte aux trésors (Treasure Map)
 * <p>
 * Écartez ceci et une Carte aux trésors de votre main. Si vous avez écarté
 * deux Cartes aux trésors, recevez 4 Ors (Gold) sur votre pioche.
 */
public class TreasureMap extends Card {
    public TreasureMap() {
        super("Treasure Map", 4, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.getGame().moveCardToTrash(this);
        Card carte = null;
        for (Card c : p.getCardsInHand()) {
            if (c.hasName("Treasure Map")) {
                carte = c;
                break;
            }
        }
        if(carte != null) {
            p.getGame().moveCardToTrash(carte);
            for (int i = 0; i < 4; i++) {
                Card gold = p.getCardFromSupply("Gold");
                if (gold != null) {
                    gold.moveTo(p.getCardsInDrawOriginel());
                }
            }
        }
    }
}
