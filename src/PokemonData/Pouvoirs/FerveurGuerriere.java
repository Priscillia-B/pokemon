package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

import java.util.Scanner;

public class FerveurGuerriere extends Pouvoir{
    public FerveurGuerriere()
    {
        super("Ferveur Guerrière", "Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Jusqu'à la fin de la partie ou à la mort du Pokémon choisi, les attaques de celui-ci infligent 10 dégâts de plus.");
    }

    @Override
    public void utiliserPouvoir()
    {
        Pokemon receveur = getPokeJoueur();
        receveur.modifierAttaque(10);
    }

    @Override
    public void utiliserPouvoir(Pokemon alie, Pokemon ennemi) {
        alie.modifierAttaque(10);
    }
}
