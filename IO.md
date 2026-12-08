# Entrées / sorties

Les instructions de l'utilisateur sont transmises au programme sous la forme de chaînes de caractères. Le programme exécute les instructions de la partie et s'arrête à chaque fois qu'il attend une instruction de l'utilisateur (choix à faire par un joueur).

Le joueur peut entrer ses instructions de différentes manières :

- dans le terminal, en tapant les instructions au clavier ;
- dans l'interface graphique en entrant les instructions dans l'élément `input` prévu à cet effet (au dessus du log) et en validant avec la touche _Entrée_ (identique à une entrée dans le terminal) ;
- en cliquant sur les éléments de l'interface graphique :
    - cliquer sur une carte face visible dans la main du joueur envoie `"HAND:"` suivi du nom de la carte ;
    - cliquer sur une pile de réserve (zone en haut de l'interface graphique) envoie `"SUPPLY:"` suivi du nom de la carte correspondante ;
    - cliquer sur le bouton _Pass_ (juste en dessous de l'instruction affichée) envoie la chaîne de caractères vide `""`.
    - cliquer sur un bouton affiché à l'aide de la méthode `player.choose(...)` (paramètre `buttons`) envoie la chaîne de caractères `"BUTTON:"` suivi de la valeur du bouton.

**Indication :** Lorsque vous utilisez l'interface graphique dans le navigateur, vous pouvez ouvrir la console du navigateur qui affichera tous les messages envoyés au programme lorsque vous cliquez sur les différents éléments.

## Utilisation de la méthode `choose` de la classe `Player`

Pour demander à l'utilisateur de faire un choix dans le jeu, vous devriez toujours utiliser la méthode `choose` de la classe `Player`, ou une des variantes simplifiées proposées (`Player.chooseCardFromHand`, `Player.chooseCardFromSupply`, `Player.chooseCardFromButtons` ou `Player.chooseStringFromButtons`). La méthode `Player.choose` attend 4 arguments :

- `String instruction` : affiche un message à l'utilisateur pour indiquer la nature du choix ;
- `List<String> choices` : une liste de `String` contenant les choix possibles de type `"HAND:..."` ou `"SUPPLY:..."` attendus ;
- `List<Button> buttons` : une liste de boutons à afficher dans l'interface graphique pour proposer des choix supplémentaires qui ne peuvent pas être faits en cliquant sur des éléments de l'interface graphique ;
- `boolean canPass` : un booléen qui indique si le joueur a le droit de passer (entrer `""`).

**Remarque :** Afin d'éviter les blocages, si la liste des choix proposés est vide (aucun élément ni dans `choices`, ni dans `buttons`) alors la fonction `choose` accepte le choix `""` indépendamment de la valeur de `canPass`. Cela signifie que lorsqu'on demande à l'utilisateur de choisir parmi une liste sans l'autoriser à passer, il est tout de même possible que le choix final soit `""` si la liste des choix proposés était vide.

Bien qu'un peu complexe à appréhender au début, cette méthode permet de gérer de manière uniforme toutes les interactions avec l'utilisateur.

### Exemple d'utilisation

Supposons que l'on veuille faire choisir au joueur une carte parmi les cartes _Action_ qu'il a en main. On peut utiliser la méthode `choose` en lui fournissant la liste des `String` `"HAND:..."` correspondant aux cartes de la manière suivante :

```java
// préparation des choix
List<String> choices = new ArrayList<>();
for (Card card : hand) {
    if (card.hasType(CardType.ACTION)) {
        choices.add("HAND:" + card.getName());
    }
}
// appel de choose pour faire choisir le joueur
String choice = choose("Choose an action card in hand", choices, new ArrayList<>(), false);

// interprétation du choix
if (choice.equals("")) {
    // le joueur n'avait aucune carte Action en main et a passé
    ...
} else {
    // le joueur a choisi une carte en renvoyant "HAND:<nom de la carte>"
    String cardName = choice.split(":")[1]; // nom de la carte après "HAND:"
    ...
}
```

Ici, on ne propose pas de boutons donc le troisième argument de `choose` est un `ArrayList` vide. Par ailleurs, on veut forcer le joueur à choisir une carte, sans qu'il puisse passer sans choisir, donc le dernier argument est `false`.

Lorsque la méthode `choose` est exécutée, le programme va lire les entrées de l'utilisateur (soit depuis le terminal, soit depuis l'interface graphique) jusqu'à ce qu'il reçoive une entrée valide, c'est-à-dire une entrée qui est égale à un des choix proposés. Tant que le choix de l'utilisateur n'est pas valide, la méthode continue d'attendre une entrée du joueur.

La valeur renvoyée par la fonction est donc le premier choix valide de l'utilisateur et il est garanti que cette valeur est bien dans la liste des choix proposés (ou éventuellement la valeur `""`, même si `canPass` est `false` s'il n'y a aucune option valide parce que le joueur n'a aucune carte _Action_ en main).

Si l'on voulait maintenant proposer au joueur de choisir parmi deux options possibles (par exemple `"y"` ou `"n"`) à l'aide de boutons affichés dans l'interface graphique, on pourrait utiliser le code suivant :

```java
// préparation des boutons
List<Bouton> buttons = new ArrayList<>();
buttons.add(new Bouton("Yes", "y"));
buttons.add(new Bouton("No", "n"));
// demande de choix au joueur
String choice = choisir("Do you want to play this card?", new ArrayList<>(), buttons, false);
// traitement du choix
if (choice.equals("BUTTON:y")) {
    // le joueur a cliqué sur le bouton Yes
    ...
} else if (choice.equals("BUTTON:n")) {
    // le joueur a cliqué sur le bouton No
    ...
}
```

Ici les seuls choix possibles correspondent aux boutons passés en 3e argument (le second argument `choices` est une liste vide). Le premier bouton a pour étiquette "_Yes_" (texte affiché sur le bouton dans l'interface) et comme valeur `"y"` ce qui signifie que cliquer dessus dans l'interface graphique correspond à envoyer `"BUTTTON:y"`. Le second a l'étiquette "_No_" et il envoie `"BUTTON:n"` lorsqu'il est cliqué. Ici encore le joueur n'est pas autorisé à passer (`canPass` est `false`), mais dans ce cas comme on a explicitement donné la liste des boutons on sait qu'il n'est pas possible qu'il n'y ait aucun choix valide et donc `""` ne peut pas être renvoyé par la méthode `choose`.

### Fonctions simplifiées pour les choix courants

Bien qu'il soit possible d'utiliser uniquement la méthode `choose` pour gérer tous les choix de l'utilisateur, la classe `Player` propose également 4 méthodes simplifiées pour les choix les plus courants :

#### `chooseCardFromHand`

La méthode `Player.chooseCardFromHand(String instruction, Predicate<Card> filter, boolean canPass)` permet de choisir une carte dans la main du joueur en filtrant les cartes proposées à l'aide d'un prédicat. Les choix possibles sont de la forme `"HAND:<nom de la carte>"` pour les cartes de la main qui satisfont le prédicat.

La méthode renvoie directement une carte (il est toujours attendu que le joueur envoie `HAND:<nom de la carte>` pour faire son choix mais une fois le choix reçu la méthode va automatiquement chercher une carte en main ayant le nom correspondant) ou `null` si le joueur a passé (soit parce que `canPass` est `true`, soit parce qu'il n'y avait aucune carte en main satisfaisant le prédicat).

Par exemple, pour faire choisir une carte _Action_ dans la main du joueur, on peut utiliser le code suivant :

```java
Card chosenCard = player.chooseCardFromHand("Choose an action card in hand", c -> c.hasType(CardType.ACTION), false);

if (chosenCard == null) {
    // le joueur n'avait aucune carte Action en main et a passé
    ...
} else {
    // le joueur a choisi une carte Action
    ...
}
```

#### `chooseCardFromSupply`

De manière similaire à `chooseCardFromHand`, la méthode `Player.chooseCardFromSupply(String instruction, Predicate<Card> filter, boolean canPass)` permet de choisir une carte dans la liste des cartes disponibles dans la réserve (la méthode fait appel à `Game.getAvailableSupplyCards()`), filtrées à l'aide d'un prédicat. Les choix possibles sont de la forme `"SUPPLY:<nom de la carte>"` pour les cartes du stock qui satisfont le prédicat, mais la fonction renvoie directement la carte du dessus de la pile de réserve correspondant au choix du joueur, ou `null` si le joueur a passé.

Par exemple, pour choisir une carte de la réserve coûtant 4 pièces ou moins, on peut utiliser le code suivant :

```java
Card chosenCard = player.chooseCardFromSupply("Choose a card from the supply costing 4 or less", c -> c.getCost() <= 4, false);

if (chosenCard == null) {
    // le joueur a passé car aucune carte de coût 4 ou moins n'était disponible dans la réserve
    ...
} else {
    // chosenCard est la carte du dessus de la pile de réserve choisie
    ...
}
```

#### `chooseCardFromButtons`

Il arrive parfois que le joueur doive choisir une carte parmi des cartes qui ne sont ni dans sa main ni dans la réserve (par exemple la carte _Lookout_ dévoile trois cartes de la pioche et demande à l'utilisateur de choisir parmi ces cartes laquelle doit être écartée et laquelle doit être défaussée). Dans ce cas, on peut faire choisir l'utilisateur en proposant des boutons dont les étiquettes sont les noms des cartes parmi lesquelles choisir.

Ainsi, la méthode `Player.chooseCardFromButtons(String instruction, List<Card> cards, boolean canPass)` qui prend en second argument une liste de cartes, va automatiquement proposer au joueur autant de boutons que de cartes dans la liste. Cliquer sur un de ces boutons envoie le message `"BUTTON:<nom de la carte>"`, puis la fonction lit ce message et renvoie automatiquement la première carte de la liste ayant le nom correspondant (ou null si le joueur a passé, soit parce que `canPass` est `true`, soit parce que la liste de cartes proposées était vide).

Par exemple, pour faire choisir une carte parmi une liste de cartes révélées, on peut utiliser le code suivant :

```java
List<Card> revealedCards = ...; // liste de cartes révélées
Card chosenCard = player.chooseCardFromButtons("Choose a card to trash", revealedCards, false);
if (chosenCard == null) {
    // le joueur a passé car aucune carte n'était révélée
    ...
} else {
    // le joueur a choisi une carte parmi les cartes révélées
    ...
}
```

#### `chooseStringFromButtons`

La dernière fonction utilitaire de choix est la méthode `Player.chooseStringFromButtons(String instruction, List<Button> buttons, boolean canPass)` qui permet de proposer directement une liste de boutons à l'utilisateur et renvoie la valeur du bouton choisi (sans le préfixe `"BUTTON:"`) ou `null` si le joueur a passé.

Par exemple, pour faire choisir une option parmi deux, on peut utiliser le code suivant :

```java
List<Button> buttons = new ArrayList<>();
buttons.add(new Button("Trash the card", "trash"));
buttons.add(new Button("Discard the card", "discard"));
String choice = player.chooseStringFromButtons("What do you want to do with the card?", buttons, false);
// remarque: le message envoyé au jeu est "BUTTON:trash" ou  "BUTTON:discard", 
// mais la fonction renvoie directement "trash" ou "discard"

if (choice.equals("trash")) {
    // le joueur a choisi de se débarrasser de la carte
    ...
} else if (choice.equals("discard")) {
    // le joueur a choisi de défausser la carte
    ...
}
```


## Détail des interactions pour les cartes à implémenter

### Astrolabe (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Astrolabe.jpg" alt="Astrolabe" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

### Bazaar (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Bazaar.jpg" alt="Bazaar" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

### Blockade (***)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Blockade.jpg" alt="Blockade" width="150" />

Le joueur doit choisir la carte qu'il souhaite gagner dans la réserve (`"SUPPLY:<nom de la carte>"`). Les autres effets de la carte sont exécutés automatiquement.

### Ambassador (**)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Ambassador.jpg" alt="Ambassador" width="150" />

Le joueur doit d'abord choisir une carte de sa main à dévoiler (`"HAND:<nom de la carte>"`). Si la main est vide, l'effet s'arrête là. Ensuite, il peut choisir jusqu'à 2 exemplaires de cette même carte dans sa main à replacer dans la réserve (`"HAND:<nom de la carte>"`), en pouvant passer à tout moment (`canPass = true`). Les adversaires reçoivent automatiquement un exemplaire de la carte dévoilée (depuis la réserve).

### Caravan (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Caravan.jpg" alt="Caravan" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

### Corsair (**)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Corsair.jpg" alt="Corsair" width="150" />

L'effet est exécuté automatiquement, sans intervention du joueur (le premier _Silver_ ou _Gold_ joué par chaque adversaire pendant son tour est écarté automatiquement).

### Cutpurse (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Cutpurse.jpg" alt="Cutpurse" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur. Chaque adversaire défausse automatiquement le premier _Copper_ trouvé dans sa main.

Si le joueur n'a pas de _Copper_ en main, vous pouvez afficher un message dans le log qui affiche le nom des cartes que le joueur a en main, ce qui correspond à _révéler_ sa main (mais c'est optionnel, les messages dans le log ne seront pas évalués).

### Embargo (***)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Embargo.jpg" alt="Embargo" width="150" />

La carte est automatiquement écartée et le joueur gagne +2 Pièces. Il doit ensuite choisir une pile de la réserve sur laquelle placer un jeton Embargo (`"SUPPLY:<nom de la carte>"`).

**Remarques :**

- Le joueur doit obligatoirement choisir une pile à laquelle ajouter le jeton.
- Le joueur a le droit de placer le jeton sur une pile vide, ou sur une pile contenant déjà un jeton.
- Si une pile a plusieurs jetons _Embargo_, lorsqu'un joueur achète une carte de cette pile il gagne autant de _Curse_ qu'il y a de jetons sur la pile.
- Un joueur ne gagne un _Curse_ que s'il _achète_ une carte de la pile (gagnée pendant la boucle principale du tour, en dépensant des pièces et en utilisant un _achat_), mais pas s'il gagne une carte de la pile d'une autre manière (par exemple par l'effet d'une autre carte).

### Explorer (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Explorer.jpg" alt="Explorer" width="150" />

Le joueur peut choisir une _Province_ de sa main (`"HAND:Province"`) s'il en a une ou passer (`""`). La carte gagnée (_Gold_ ou _Silver_) est automatiquement prise de la réserve et mise dans la main du joueur.

**Remarques :**

- Le joueur peut choisir de passer même s'il a une _Province_ en main.

### Fishing Village (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/FishingVillage.jpg" alt="Fishing Village" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

### Ghost Ship (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/GhostShip.jpg" alt="Ghost Ship" width="150" />

Chaque adversaire (dans l'ordre du tour en commençant par celui qui est juste après le joueur courant) doit choisir une carte de sa main à mettre sur sa pioche (`"HAND:<nom de la carte>"`) tant qu'il a 4 cartes ou plus en main.

### Haven (**)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Haven.jpg" alt="Haven" width="150" />

Le joueur doit choisir une carte de sa main à mettre de côté (`"HAND:<nom de la carte>"`). La carte mise de côté est automatiquement reprise en main au début du prochain tour.

### Island (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Island.jpg" alt="Island" width="150" />

Le joueur doit choisir une carte de sa main (`"HAND:<nom de la carte>"`). La carte _Island_ jouée et la carte choisie sont placées sur le plateau Île (_Island mat_).

### Lighthouse (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Lighthouse.jpg" alt="Lighthouse" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

### Lookout (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Lookout.jpg" alt="Lookout" width="150" />

Le joueur doit choisir une carte à écarter (_trash_) parmi les trois cartes du dessus de sa pioche. Le choix est fait à l'aide de boutons (`"BUTTON:<nom de la carte>"`) car les cartes ne sont ni dans la main du joueur ni dans la réserve. Puis il doit choisir une carte à défausser parmi les cartes restantes à l'aide de boutons également. La troisième carte est automatiquement replacée sur le dessus de la pioche.

**Remarques :**

- Si le joueur a moins de 3 cartes dans sa pioche mais qu'il a des cartes dans la défausse, la défausse est mélangée pour reconstituer une pioche après avoir pris les cartes disponibles dans la pioche.
- Si le joueur a moins de 3 cartes au total dans sa pioche et sa défausse, il doit choisir une carte à écarter parmi les cartes disponibles (possiblement moins de 3) ou passer (`""`) s'il n'a révélé aucune carte, puis choisir une carte à défausser parmi les cartes restantes (possiblement moins que 2) ou passer s'il n'y a plus de carte à défausser. Dans tous les cas le joueur doit tout de même faire 2 choix.

### Merchant Ship (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/MerchantShip.jpg" alt="Merchant Ship" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

### Monkey (***)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Monkey.jpg" alt="Monkey" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

### Native Village (**)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/NativeVillage.jpg" alt="Native Village" width="150" />

Le joueur doit choisir entre les deux options `"add"` ou `"take"` à l'aide de boutons (donc il doit envoyer `"BUTTON:add"` ou `"BUTTON:take"`). S'il choisit `"add"` la carte du dessus de sa pioche est ajoutée au plateau _Native Village_. S'il choisit `"take"` il prend reçoit en main toutes les cartes du plateau _Native Village_.

**Remarques :**

- Si vous le souhaitez vous pouvez afficher le nom de la carte mise sur le plateau _Native Village_ dans le log ce qui permet au joueur de connaître les cartes qui sont sur le plateau (mais c'est optionnel, les messages du log ne seront pas évalués).

### Navigator (**)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Navigator.jpg" alt="Navigator" width="150" />

Le joueur doit choisir s'il veut défausser les 5 cartes du dessus de sa pioche (`"y"`) ou les remettre sur sa pioche (`"n"`) à l'aide de boutons (donc il envoie `"BUTTON:y"` ou `"BUTTON:n"`).

Si le joueur choisit de défausser les cartes (`"y"`), les cartes sont automatiquement défaussées sans intervention de sa part. S'il choisit de les remettre sur sa pioche, il doit choisir une carte parmi les cartes révélées à l'aide de boutons (`"BUTTON:<nom de la carte>"`). La carte choisie est remise sur le dessus de la pioche et il doit continuer à choisir une nouvelle carte jusqu'à ce qu'il n'y ait plus de cartes à choisir (les cartes sont donc remises sur la pioche dans l'ordre inverse de l'ordre dans lequel elles sont choisies, la dernière choisie étant placée au sommet de la pioche).

**Remarques :**
- S'il y a moins de 5 cartes au total dans la pioche et la défausse le joueur doit faire son choix parmi les cartes disponibles (possiblement moins de 5). Il doit tout de même choisir s'il veut les défausser ou les remettre sur sa pioche (`"BUTTON:y"` ou `"BUTTON:n"`) même si aucune carte n'a été révélée.

### Outpost (***)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Outpost.jpg" alt="Outpost" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

### Pearl Diver (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/PearlDiver.jpg" alt="Pearl Diver" width="150" />

Si le joueur a au moins une carte dans sa pioche ou dans sa défausse, il doit choisir s'il veut mettre la carte du dessous de sa pioche sur le dessus de sa pioche en choisissant `"y"` ou `"n"` à l'aide de boutons (donc il envoie `"BUTTON:y"` ou `"BUTTON:n"`).

S'il choisit `"y"`, la carte du dessous de sa pioche est automatiquement déplacée sur le dessus de sa pioche. S'il choisit `"n"`, aucune carte n'est déplacée.

**Remarques :**
- Si le joueur n'a aucune carte dans sa pioche mais qu'il a des cartes dans sa défausse, la défausse est mélangée pour reconstituer une pioche avant de choisir s'il veut déplacer la carte du dessous de sa pioche.
- Si le joueur n'a aucune carte dans sa pioche ni dans sa défausse la carte n'a aucun effet (et le joueur n'a pas à faire de choix).

### Pirate (***)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Pirate.jpg" alt="Pirate" width="150" />

Au début du prochain tour du joueur, il doit choisir un Trésor coûtant jusqu'à 6 Pièces dans la réserve à recevoir en main (`"SUPPLY:<nom de la carte>"`).

Par ailleurs, lorsqu'un joueur gagne un Trésor, tous les joueurs qui ont un _Pirate_ en main doivent choisir soit de jouer cette carte depuis leur main (`"HAND:Pirate"`) soit de passer (`""`).

**Remarques :**

- Un joueur qui n'a pas de _Pirate_ en main lorsqu'un adversaire gagne un Trésor n'a pas à faire de choix.
- Si un joueur a un _Pirate_ en main lorsqu'il gagne lui même un Trésor, il doit choisir de jouer le _Pirate_ ou de passer. S'il choisit de jouer le _Pirate_, celui-ci est joué pendant son tour et son effet _Duration_ s'exécutera au début du tour prochain.
- Si plusieurs joueurs ont un _Pirate_ en main lorsqu'un joueur gagne un Trésor, chacun des joueurs ayant un _Pirate_ en main doit choisir s'il joue son _Pirate_ ou s'il passe, dans l'ordre du tour en commençant par le joueur dont c'est actuellement le tour.
- Si un joueur a plusieurs _Pirate_ en main lorsqu'un joueur gagne un Trésor, il peut en jouer autant qu'il le souhaite : tant qu'il lui reste un _Pirate_ en main et qu'il n'a pas passé, il peut choisir un de ses _Pirate_ (`"HAND:Pirate"`) ou passer (`""`).

### Pirate Ship (**)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/PirateShip.jpg" alt="Pirate Ship" width="150" />

Le joueur doit d'abord choisir entre les deux options `"coins"` ou `"attack"` à l'aide de boutons (`"BUTTON:coins"` ou `"BUTTON:attack"`).  

S'il choisit `"coins"` il gagne automatiquement le nombre de Pièces correspondant au nombre de jetons sur son plateau _Pirate Ship_ et la carte n'a pas d'autre effet.

S'il choisit `"attack"` il attaque tous les adversaires (dans l'ordre du tour en commençant par celui qui est juste après le joueur courant) :

- Pour chaque adversaire :
    
    - Les deux premières cartes de la pioche sont sélectionnées (éventuellement en mélangeant la défausse pour reconstituer la pioche si nécessaire).
    - Si au moins une carte révélée est un _Trésor_ le joueur qui attaque doit choisir une des cartes _Trésor_ révélées à l'aide de boutons (`"BUTTON:<nom de la carte>"`). La carte choisie est écartée (_trash_) et les autres sont automatiquement défaussées.

- Si au moins une carte _Trésor_ a été écartée chez les adversaires, un jeton est automatiquement ajouté sur le plateau _Pirate Ship_ du joueur qui a attaqué.

**Remarques :**

- Si un adversaire a moins de deux cartes au total dans sa pioche et sa défausse, il révèle autant de cartes que possible (0, 1 ou 2) et le joueur qui attaque choisit une carte _Trésor_ parmi les cartes révélées s'il y en a.

- S'il n'y a aucun Trésor parmi les cartes révélées chez un adversaire le joueur qui attaque n'a pas à faire de choix.

- Si un joueur choisit de gagner des Pièces (`"coins"`), le nombre de jetons sur son plateau _Pirate Ship_ n'est pas modifié (et il peut choisir de gagner des pièces même s'il n'a aucun jeton sur son plateau _Pirate Ship_).

### Sailor (***)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Sailor.jpg" alt="Sailor" width="150" />

Au début de son prochain tour, le joueur doit choisir une carte de sa main à écarter (_trash_) (`"HAND:<nom de la carte>"`) ou passer (`""`).

Par ailleurs, pendant son tour, lorsque le joueur gagne une carte _Duration_ il peut choisir s'il veut la jouer immédiatement en choisissant `"y"` ou `"n"` à l'aide de boutons (`"BUTTON:y"` ou `"BUTTON:n"`). S'il choisit de la jouer (`"y"`), la carte est placée dans la zone en jeu (_in play_) et son effet est exécuté.

**Remarques :**
- Le joueur ne peut jouer qu'une seule carte _Duration_ gagnée par carte _Sailor_ jouée. S'il a joué plusieurs _Sailor_ il peut jouer autant de cartes _Duration_ gagnées que de _Sailor_ joués.
- Si le joueur ne peut plus jouer de carte _Duration_ avec les _Sailor_ qu'il a en jeu (parce qu'il a déjà utilisé leur effet) il n'a pas à faire de choix lorsqu'il gagne une carte _Duration_.
- Si le joueur choisit de ne pas jouer une carte _Duration_ gagnée (`"n"`), il pourra choisir de jouer une autre carte _Duration_ gagnée plus tard dans le tour (l'effet du _Sailor_ n'est pas utilisé).
- Si un joueur joue un _Sailor_ puis gagne un autre _Sailor_ pendant son tour, il peut jouer le second _Sailor_ immédiatement (effet du premier), ce qui lui permet de jouer un autre carte _Duration_ gagnée pendant ce tour grâce au second _Sailor_.

### Salvager (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Salvager.jpg" alt="Salvager" width="150" />

Le joueur doit choisir une carte de sa main à écarter (_trash_) (`"HAND:<nom de la carte>"`) et gagne automatiquement autant de Pièces que le coût de la carte écartée.

**Remarques :**

- Le joueur doit obligatoirement choisir une carte de sa main s'il en a au moins une. S'il n'a aucune carte en main il est autorisé à passer.

### Sea Chart (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/SeaChart.jpg" alt="Sea Chart" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

### Sea Hag (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/SeaHag.jpg" alt="Sea Hag" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

### Sea Witch (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/SeaWitch.jpg" alt="Sea Witch" width="150" />

L'effet d'attaque au moment où la carte est jouée est exécuté automatiquement, sans aucune intervention du joueur.

Au début du prochain tour du joueur, il pioche automatiquement +2 Cartes, puis doit choisir 2 cartes de sa main à défausser une par une (`"HAND:<nom de la carte>"`).

**Remarques :**

- Si le joueur n'a pas de carte en main il n'a pas à faire de choix pour la défausse (ça peut arriver s'il n'a pas de carte en main au début du tour ni de carte à piocher dans sa pioche et sa défausse). S'il n'a qu'une seule carte en main il doit choisir cette carte pour la défausser (`"HAND:<nom de la carte>"`) mais il n'a pas à faire de second choix puisqu'il n'a alors plus de carte en main.

### Smugglers (**)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Smugglers.jpg" alt="Smugglers" width="150" />

Le joueur doit choisir une carte de la réserve à recevoir (`"SUPPLY:<nom de la carte>"`) qui correspond à une carte gagnée par le joueur précédent lors de son dernier tour coûtant au plus 6 Pièces.

**Remarques :**

- Si aucune carte ne correspond (soit parce que le joueur précédent n'a pas gagné de carte coûtant 6 Pièces ou moins, soit parce que les cartes gagnées par le joueur précédent ne sont plus disponibles dans la réserve), le joueur doit tout de même choisir mais il est alors obligé de passer (`""`).

- Attention, si un joueur joue deux tours de suite (par exemple grâce à un _Outpost_) et qu'il joue un _Smugglers_ pendant son second tour, il doit choisir une carte qui a été gagnée par le joueur qui le précède dans l'ordre de rotation du jeu lors de son dernier tour et non pas une carte qu'il aurait lui-même gagnée pendant son tour précédent.

### Tactician (**)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Tactician.jpg" alt="Tactician" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

**Remarques :**

- Si le joueur n'a aucune carte en main lorsqu'il joue un _Tactician_, la carte n'a aucun effet. Dans ce cas, comme la carte n'a pas d'effet au prochain tour, elle est défaussée pendant la phase de nettoyage (_clean-up_) comme une carte _action_ normale.

### Tide Pools (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/TidePools.jpg" alt="Tide Pools" width="150" />

L'effet au moment où la carte est jouée est exécuté automatiquement, sans aucune intervention du joueur.

Au début de son prochain tour, le joueur doit choisir 2 cartes de sa main à défausser une par une (`"HAND:<nom de la carte>"`). S'il n'a pas de carte en main (après avoir pioché +3 cartes) il n'a pas à faire de choix pour la défausse. S'il n'a qu'une seule carte en main il doit choisir cette carte pour la défausser (`"HAND:<nom de la carte>"`) mais il n'a pas à faire de second choix puisqu'il n'a alors plus de carte en main.

### Treasure Map (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/TreasureMap.jpg" alt="Treasure Map" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

**Remarques :**

- Si le joueur a une autre carte _Treasure Map_ en main lorsqu'il joue la première, les deux cartes _Treasure Map_ sont écartées (_trash_) et le joueur gagne 4 _Gold_ de la réserve qui sont automatiquement mis sur sa pioche.

- Si le joueur n'a pas de carte _Treasure Map_ en main lorsqu'il joue la première, la carte jouée est quand même écartée mais sans aucun effet supplémentaire.

### Treasury (**)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Treasury.jpg" alt="Treasury" width="150" />

L'effet de la carte au moment où elle est jouée est exécuté automatiquement, sans aucune intervention du joueur.

Lorsque la carte est retirée de la zone en jeu (_in play_) à la fin du tour du joueur (_clean-up_), si le joueur n'a pas gagné de carte Victoire durant ce tour, il doit choisir à l'aide de boutons (`"y"` ou `"n"`) s'il veut replacer la carte _Treasury_ sur le dessus de sa pioche. S'il choisit `y` (en envoyant `"BUTTON:y"`) la carte est replacée sur le dessus de sa pioche. Sinon la carte est défaussée normalement.

**Remarques :**

- Si le joueur a plusieurs _Treasury_ en jeu à la fin de son tour, il doit faire ce choix pour chacun des _Treasury_ qu'il a en jeu (dans l'ordre dans lequel ils ont été joués).
- Si le joueur a gagné au moins une carte Victoire pendant son tour, les cartes _Treasury_ en jeu sont défaussées normalement sans que le joueur ait à faire de choix.

### Warehouse (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Warehouse.jpg" alt="Warehouse" width="150" />

Après avoir pioché +3 cartes, le joueur doit choisir 3 cartes de sa main à défausser une par une (`"HAND:<nom de la carte>"`). Si à un moment il n'a plus de carte en main il n'a pas à faire de choix pour les cartes restantes à défausser.

### Wharf (*)

<img src="https://gitlabinfo.iutmontp.univ-montp2.fr/dev-objets/projets/dominion-seaside/-/raw/main/ressources/web/cards/Wharf.jpg" alt="Wharf" width="150" />

L'effet est exécuté automatiquement, sans aucune intervention du joueur.

