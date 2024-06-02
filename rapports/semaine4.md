# Rapport de la semaine 4

## Choix de conception

Même si nous n'avons pas pu éliminer le cycle, nous avons néanmoins amélioré celui-ci, maintenant uniquement fermé par un "uses".

Faute d'idée facilement réalisable à ce stade du projet, et par manque de temps, nous n'avons pas cherché à améliorer la chose d'avantage, considérant que la dépendence restante reste gérable, et permets tout de même la réutilisation de tout celà assez facilement pour des parties avec plus de joueurs par exemple.

Pour la distribution des Pouvoirs au moment de la génération des Pokémon, nous avons décidé d'utiliser une liste statique des pouvoirs restants, afin de facilement controller le nombre de pouvoirs en jeu. Il peut alors également y avoir un déséquilibre du nombre de pouvoirs entre chaque joueur inconnu de ceux-ci à l'avance pour accentuer le côté aléatoire.

## Progression

4 Pouvoirs sont implémentés et fonctionnels, et l'affichage de ceux-ci est en cours.

## À suivre

Les dernières choses à terminer sont l'affichage des pouvoirs ainsi que la séléction du pouvoir à utiliser par les joueurs. Des améliorations globales de la structure pourront être réalisées en fonction du temps qu'il nous reste. (soyons honnête, comptez pas trop là-desus)