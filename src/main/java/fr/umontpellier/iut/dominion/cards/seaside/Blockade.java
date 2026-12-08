package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Blocus (Blockade)
 * <p>
 * Recevez une carte coûtant jusqu'à 4 Pièces, en la mettant de côté.
 * Au début de votre prochain tour, prenez-la en main
 * Tant qu'elle est mise de côté, quand un autre joueur en reçoit un
 * exemplaire durant leur tour, il reçoit une Malédiction (Curse).
 */
public class Blockade extends Card {
    private Card carte;
    private String nom;

    public Blockade() {
        super("Blockade", 4, CardType.ACTION, CardType.DURATION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        this.setRemainingDurationTurns(1);
        Card c = p.chooseCardFromSupply("Choisissez une carte coûtant jusqu'à 4", card -> card.getCost() <= 4, true);
        if (c != null) {
            nom = c.getName();
            carte = c;
            c.moveTo(p.getCardsSetAsideOriginel());
        }
    }

    @Override
    public void playNextTurn(Player p) {
        if (carte != null) {
            carte.moveTo(p.getCardsInHandOriginel());
            carte = null;
            nom = null;
        }
    }

    public String getNom() {
        return nom;
    }
}
