package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

public class SoinPermanent extends Pouvoir {
    public SoinPermanent()
    {
        super("Soin Permanent", " Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Celui-ci regagne au début de chaque tour 10 points de vie (mais ne peut pas dépasser son nombre de points de vie initial).");
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur) {
        Pokemon receveur = getPokeJoueur();
        System.out.println(receveur.getNom() + " est anti-empoisonné !");
        receveur.modifierSoin(10);
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur, Pokemon alie, Pokemon ennemi) {
        System.out.println(alie.getNom() + " est anti-empoisonné !");
        alie.modifierSoin(10);
    }
}
