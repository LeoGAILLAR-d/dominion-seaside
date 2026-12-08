package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.SupplyPile;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Ambassadeur (Ambassador)
 * <p>
 * Dévoilez une carte de votre main.
 * Replacez, de votre main, à la réserve, jusqu'à 2 exemplaires de cette carte.
 * Ensuite, tous vos adversaires reçoivent un exemplaire de cette carte.
 */
public class Ambassador extends Card {
    public Ambassador() {
        super("Ambassador", 3, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        Card devoiler = p.chooseCardFromHand("Dévoilez une carte", false); 
        if (devoiler != null ) {
            int compteur = 0;
            boolean continuer = true;
            while(continuer && compteur < 2) {
                Card enlever = p.chooseCardFromHand("Choisissez un même éxemplaire à remettre en réserve", true);
                if(enlever != null) {
                    if(enlever.hasName(devoiler.getName())) {
                        compteur++;
                        SupplyPile pile = p.getGame().getSupplyPile(enlever);
                        if(pile != null) {
                            enlever.moveTo(pile);
                        }
                    } else {
                        continuer = false;
                    }
                } else {
                    continuer = false;
                }
            }
            int nbPlayers = p.getGame().getPlayers().size();
            int index = p.getIndex();
            for (int i = 1; i < nbPlayers; i++) {
                Player suivant = p.getGame().getPlayers().get((index + i) % nbPlayers);
                if (suivant.estProteger()) continue;
                Card carte = suivant.getCardFromSupply(devoiler.getName());
                suivant.gainTo(carte, suivant.getCardsInDiscardOriginel());
            }
        }
    }
}
