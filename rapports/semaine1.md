# Rapport de la semaine 1

## Mise en place git

Pas de problème particulier rencontré, nous avons tous les deux ajouté le dépot local et fait des push/pull, vérifiant que tout marchait bien, et sans rencontrer de conflit.

## Choix de conception

Dans l'état actuel, nous sommes partis sur l'idée d'une classe Pokémon contenant les informations de ceux-ci et leur permettant de s'attaquer entre eux.

Pour les éléments, nous avons fait une classe abstraite élément de laquelle découle une classe par élément, dont la seule utilité est de retourner le nom de l'élément ainsi que celui faible face à l'élément (donc Eau pourra retourner "Eau" pour son nom, ou "Feu" pour l'élément faible face à lui), afin de calculer directement les dégats infligés lors d'une attaque en comparant les String retournés.

Le joueur quand à lui, aurait un nom, puis des listes de Pokémon pour son deck, sa main, et sa défausse. Pour initialiser un joueur, on entre que son nom, et le constructeur se chargera de générer son deck en créant 21 (ou 20) Pokémon, dont les noms proviennent aléatoirement d'une liste générée à partir d'un fichier txt.
Le joueur possède également une fonction pour Piocher jusqu'à avoir 5 cartes en main, transférant donc des Pokémon du deck vers la main, et retourne le nombre de cartes piochées (et donc 0 si la main était déjà pleine)

Les cartes dans la main d'un joueur pourront être ajouté sur un terrain (commun aux deux joueurs d'une classe à part), et quand ceux-ci seront mis KO, ils rejoindront la défausse du joueur l'ayant joué.
Les attaques seront initiées depuis le terrain entre les Pokémon situés sur celui-ci.

## Implémentation

Les classes lié aux Pokémon et leurs Élements sont implémentées et fonctionnent pous s'attaquer en prenant en compte les affinités de type.
La classe joueur est partiellement implémentée, permettant de générer le deck et la main du joueur.

Les commentaires des classes Pokémon et des Éléments sont à jour.

### À suivre

Par la suite, il faudra finir la conception pour déterminer comment le jeu doit se dérouler et s'afficher, et implémenter la Classe Terrain pour gérer l'arrivée et départ des Pokémon sur celui-ci, ainsi que détecter lorsqu'un Pokémon tombe KO (donc que ses PV sont égal ou inférieur à 0).

Une fois cela fait, nous commenceront la partie affichage.
