package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Explorateur (Explorer)
 * <p>
 * Vous pouvez dévoiler une Province de votre main. Si vous le faites, recevez
 * un Or (Gold) en main. Sinon, recevez un Argent (Silver) en main.
 */
public class Explorer extends Card {
    public Explorer() {
        super("Explorer", 5, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        Card c = p.chooseCardFromHand("Souhaitez vous révéler une Province ?", true);
        if(c != null ) {
            if(c.hasName("Province")) {
                Card gold = p.getCardFromSupply("Gold");
                if (gold != null ) {
                    gold.moveTo(p.getCardsInHandOriginel());
                } 
            } else {
                Card silver = p.getCardFromSupply("Silver");
                if(silver != null) {
                    silver.moveTo(p.getCardsInHandOriginel());
                }
            }
        } else {
            Card silver = p.getCardFromSupply("Silver");
            if(silver != null) {
                silver.moveTo(p.getCardsInHandOriginel());
            }
        }
    }
}
