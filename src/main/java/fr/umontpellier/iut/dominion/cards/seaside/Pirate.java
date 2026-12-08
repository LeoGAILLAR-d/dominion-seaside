package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Pirate
 * <p>
 * Duration : Au début de votre prochain tour, recevez en main un Trésor
 * coûtant jusqu'à 6 Pièces.
 * Réaction : Quand un joueur reçoit un Trésor, vous pouvez jouer cette carte
 * depuis votre main.
 */
public class Pirate extends Card {
    public Pirate() {
        super("Pirate", 5, CardType.ACTION, CardType.DURATION, CardType.REACTION);
    }

    /**
     * Effet immédiat : aucun.
     * La carte reste en jeu en tant que Duration.
     */
    @Override
    public void play(Player p) {
        this.setRemainingDurationTurns(1);
    }

    /**
     * Effet différé (début du prochain tour du propriétaire) :
     * choisir un Trésor coûtant jusqu'à 6 Pièces dans la réserve et le mettre en main.
     */
    @Override
    public void playNextTurn(Player p) {
        Card tresor = p.chooseCardFromSupply("Choisissez une carte trésor coutant moins de 6 pièces.", c -> c.hasType(CardType.TREASURE) && c.getCost() <= 6,false);
        if (tresor != null) {
            p.gainTo(tresor, p.getCardsInHandOriginel());
        }
    }
}