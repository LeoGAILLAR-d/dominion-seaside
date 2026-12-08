package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Corsaire (Corsair)
 * <p>
 * +2 Pièces
 * Au début de votre prochain tour, +1 Carte. D'ici là, chacun de vos
 * adversaires écarte le premier Argent ou Or qu'il joue à chaque tour.
 */
public class Corsair extends Card {
    public Corsair() {
        super("Corsair", 5, CardType.ACTION, CardType.DURATION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        setRemainingDurationTurns(1);
        p.incrementMoney(2);
        int nbPlayers = p.getGame().getPlayers().size();
        int index = p.getIndex();
        for (int i = 1; i < nbPlayers; i++) {
            Player suivant = p.getGame().getPlayers().get((index + i) % nbPlayers);
            if (suivant.estProteger()) continue;
            suivant.setCorsairActiver(true);
        }
    }

    @Override
    public void playNextTurn(Player p) {
        p.drawToHand();
        for (Player player : p.getGame().getPlayers()) {
            if (player != p) {
                player.setCorsairActiver(false);
            }
        }
    }
}
