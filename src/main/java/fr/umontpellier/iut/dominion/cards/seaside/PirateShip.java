package fr.umontpellier.iut.dominion.cards.seaside;

import fr.umontpellier.iut.dominion.Button;
import fr.umontpellier.iut.dominion.CardType;
import fr.umontpellier.iut.dominion.Player;
import fr.umontpellier.iut.dominion.cards.Card;

import java.util.ArrayList;
import java.util.List;

/**
 * Carte Bateau pirate (Pirate Ship)
 * <p>
 * Choisissez : +1 Pièce par jeton Pièce sur votre plateau Bateau pirate ;
 * ou tous vos adversaires dévoilent les 2 premières cartes de leur pioche,
 * écartent un Trésor (Treasure) dévoilé de votre choix et défaussent le reste,
 * et si au moins un Trésor a été écarté, placez un jeton Pièce sur votre
 * plateau Bateau pirate.
 */
public class PirateShip extends Card {
    public PirateShip() {
        super("Pirate Ship", 4, CardType.ACTION, CardType.ATTACK);
    }

    @Override
    public void play(Player p) {
        List<Button> buttons = new ArrayList<>();
        buttons.add(new Button("+1 Pièce par jeton", "coins"));
        buttons.add(new Button("Attaquer", "attack"));

        String choice = p.chooseStringFromButtons("Choisissez une action :", buttons, false);

        if (choice.equals("coins")) {
            p.incrementMoney(p.getPirateShipTokens());
        } else if (choice.equals("attack")) {
            boolean tresorEcarte = false;
            int nbPlayers = p.getGame().getPlayers().size();
            int index = p.getIndex();
            for (int i = 1; i < nbPlayers; i++) {
                Player suivant = p.getGame().getPlayers().get((index + i) % nbPlayers);
                if (suivant.estProteger()) continue;

                List<Card> revele = new ArrayList<>();
                for (int j = 0; j < 2; j++) {
                    Card c = suivant.getCardFromDeck();
                    if (c != null) {
                        suivant.getDraw().removeLast();
                        revele.add(c);
                    }
                }
                List<Card> tresors = new ArrayList<>();
                for (Card c : revele) {
                    if (c.hasType(CardType.TREASURE)) {
                        tresors.add(c);
                    }
                }
                if (!tresors.isEmpty()) {
                Card aEcarter = null;
                if (tresors.size() == 1) {
                    aEcarter = tresors.get(0);
                } else {
                    aEcarter = p.chooseCardFromButtons("Choisir un trésor à écarter", tresors, false);}
                    if (aEcarter != null) {
                        p.getGame().moveCardToTrash(aEcarter);;
                        revele.remove(aEcarter);
                        tresorEcarte = true;
                    }
                }
                for (Card c : revele) {
                    c.moveTo(suivant.getCardsInDiscardOriginel());
                }
            }
            if (tresorEcarte) {
                p.addPirateShipTokens();
            }
        }
    }
}
