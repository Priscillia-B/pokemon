# Rapport de la semaine 3

## Choix de conception

Nous avons commencé à réfléchir à comment implémenter les pouvoirs dans notre programme, Mais cela nous pose beaucoup de problème jusque là, du au fait que l'utilisation d'un pouvoir demande l'accès à des informations provenant de classes extrèmement éloignées dans notre diagramme de classe, principalement les attributs des Pokémon, ainsi que les joueurs à qui appartiennent ces Pokémon, et ceux de l'adversaire dans cette partie.

La seule solution viable que nous avons trouvé actuellement, est d'inclure un attribut dans la classe abstraite Pouvoir (de laquelle descendra chaque pouvoir) contenant directement la Partie en cours, afin de lui donner indirectement accès à toutes les informations nécessaires via des méthodes appelant d'autres méthodes, sans avoir besoin de lui donner plusieurs attributs des différentes classes, et donc de pouvoir conserver au mieux l'encapsulation forte, même si nous avons conscience que cette solution est loin d'être parfaite.

## Progression

La phase 1 est terminée. Il est maintenant possible de faire des parties avec un affichage de bout en bout, et ce jusqu'à ce que la partie se termine sans encontre, bien que l'ergonomie joueur est loin d'être optimale (ce qui sera amélioré à la fin, en fonction du temps qui nous reste).

Nous avons également nettement amélioré l'implémentation de la classe abstraite Joueur afin de ne pas avoir à copier inutilement du code vers les différentes classes filles.

## À suivre

Nous allons donc commencer par finaliser nos choix de conception quand aux Pouvoir, nottamment sur la construction initiale des Pokémon dans le Deck, ainsi que l'affichage de ceux-ci, avant de commencer à implémenter le tout. Le but est d'avoir une classe abstraite qui fonctionne, et quelques classes de Pouvoirs spécifiques en état de fonctionnement d'ici la fin de la semaine, afin de n'avoir qu'à en ajouter d'autres sur les mêmes bases par la suite.
