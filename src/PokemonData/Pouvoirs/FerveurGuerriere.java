package PokemonData.Pouvoirs;

import PokemonData.Pokemon;


public class FerveurGuerriere extends Pouvoir{
    public FerveurGuerriere()
    {
        super("Ferveur Guerrière", "Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Jusqu'à la fin de la partie ou à la mort du Pokémon choisi, les attaques de celui-ci infligent 10 dégâts de plus.");
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur)
    {
        Pokemon receveur = getPokeJoueur();
        System.out.println(receveur.getNom() + " se sent pousser des muscles !");
        receveur.modifierAttaque(10);
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur, Pokemon alie, Pokemon ennemi) {
        System.out.println(alie.getNom() + " se sent pousser des muscles !");
        alie.modifierAttaque(10);
    }
}
