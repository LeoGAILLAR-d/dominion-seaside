package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Sorcière marine (Sea Witch)
 * <p>
 * +2 Cartes
 * Tous vos adversaires reçoivent une Malédiction (Curse).
 * Au début de votre prochain tour, +2 Cartes, puis défaussez 2 cartes.
 */
public class SeaWitch extends Card {
    public SeaWitch() {
        super("Sea Witch", 5, CardType.ACTION, CardType.DURATION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        setRemainingDurationTurns(1);
        for(int i = 0; i < 2; i++) {
            p.drawToHand();
        };
        int nbPlayers = p.getGame().getPlayers().size();
        int index = p.getIndex();
        for (int i = 1; i < nbPlayers; i++) {
            Player suivant = p.getGame().getPlayers().get((index + i) % nbPlayers);
            if (suivant.estProteger()) continue;
            Card curse = p.getCardFromSupply("Curse");
            suivant.gainTo(curse, suivant.getCardsInDiscardOriginel());
        }
    }

    @Override
    public void playNextTurn(Player p) {
        for(int i = 0; i < 2; i++) {
            p.drawToHand();
        };
        for (int i = 0; i < 2; i++) {
            Card c = p.chooseCardFromHand("Défaussez une carte", false);
            c.moveTo(p.getCardsInDiscardOriginel());
        }
    }
}
