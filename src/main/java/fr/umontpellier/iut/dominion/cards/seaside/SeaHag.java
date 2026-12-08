package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Sorcière de mer (Sea Hag)
 * <p>
 * Tous vos adversaires défaussent la carte du haut de leur pioche, puis 
 * reçoivent une Malédiction (Curse) sur leur pioche.
 */
public class SeaHag extends Card {

    public SeaHag() {
        super("Sea Hag", 4, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        int nbPlayers = p.getGame().getPlayers().size();
        int index = p.getIndex();
        for (int i = 1; i < nbPlayers; i++) {
            Player suivant = p.getGame().getPlayers().get((index + i) % nbPlayers);
            if (suivant.estProteger()) continue;
            Card pioche = suivant.getCardFromDeck();
            if(pioche != null) {
                pioche.moveTo(suivant.getCardsInDiscardOriginel());
            }
            Card curse = p.getCardFromSupply("Curse");
            suivant.gainTo(curse, suivant.getCardsInDrawOriginel());
        }
    }
}
