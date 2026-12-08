package fr.umontpellier.iut.dominion.cards.seaside;

import java.util.ArrayList;
import java.util.List;

import fr.umontpellier.iut.dominion.Button;
import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

/**
 * Carte Village indigène (Native Village)
 * <p>
 * +2 Actions
 * Choisissez : placez la carte du haut de votre pioche, face cachée, sur votre
 * plateau Village indigène (vous pouvez consulter ces cartes à tout moment);
 * ou prenez en main toutes les cartes du plateau.
 */
public class NativeVillage extends Card {
    public NativeVillage() {
        super("Native Village", 2, CardType.ACTION);
    }

    @Override
    public void play(Player p) {
        p.incrementAction(2);
        Button boutonChoix1 = new Button("Mettre la carte au dessus de votre pioche face cachée sur votre plateau village indigène", "add");
        Button boutonChoix2 = new Button("Prendre toutes les cartes de votre plateau village indigène", "take");
        String choix = p.chooseStringFromButtons("Choisissez parmis ces deux options.", List.of(boutonChoix1, boutonChoix2), false);
        if(choix.equals("add")) {
            Card c = p.getCardFromDeck();
            if(c != null) {
                p.getCardsInDrawOriginel().removeLast();
                c.moveTo(p.getCardsOnNativeVillageMatOriginel());
            }
        } else if(choix.equals("take")) {
            List<Card> village = p.getCardsOnNativeVillageMatOriginel();
            for(Card c : new ArrayList<>(village)) {
                c.moveTo(p.getCardsInHandOriginel());
            }
        }
    }
}
