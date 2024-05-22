# Rapport de la semaine 2

## Choix de conception

Nous avons utilisé deux classes abstraites : Element, et Joueur.

Dans le premier cas, nous avons fait ce choix car cela nous permettait d'ajouter des éléments facilement sans avoir à modifier quoi que ce soit dans le reste du code, tandis que pour les Joueurs, nous pouvons avoir une différenciation entre les joueurs humain, et ceux controlé par l'ordinateur en redéfinissant les même méthodes en fonction de la différence de comportement. Cela nous permets également de facilement mettre en place des parties humain contre humain, ou ordinateur contre ordinateur si on le souhaite.

Nous avons également décidé de décomposer chaque espace de stockage de Pokémon (Main, Deck, Terrain et défausse) en leurs propres classes, afin d'avoir une meilleure décomposition du code et de pouvoir plus facilement ajouter des méthodes pour chacun de ces éléments.

Enfin, nous avons décidé de mettre en place une classe Partie, gérant entièrement le déroulement des tours, afin que l'utilisateur n'ai qu'à lancer la partie dans le main, sans se préocuper de quoi que ce soit d'autre.

### Progression

Il ne reste que la classe Partie à finir d'implémenter, mais chaque élément des joueurs et Pokémon sont présent et fonctionnels, que ce soit la gestion du passage de Pokémon d'un espace à l'autre (comme la pioche, ou la défausse quand celui-ci est mis KO). L'affichage à également été globalement fini, et permets d'afficher l'état du terrain ou les Pokémon dans la main à tout moment.

## À suivre

La priorité maintenant sera de finir la mise en place du déroulement même de la partie, jusqu'à l'annonce du vainqueur. La deuxième partie du sujet sera également travaillée, et en fonction du temps à disposition et de la charge de travail, nous pourrons également revenir sur certains aspect du code pour le retravailler afin de le rendre plus élégant.
