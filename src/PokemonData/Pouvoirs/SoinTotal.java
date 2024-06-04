package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

import java.util.Scanner;

public class SoinTotal extends Pouvoir{
    public SoinTotal()
    {
        super("Soin Total", "Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Celui-ci regagne toute sa vie.");
    }

    @Override
    public void utiliserPouvoir() {
        Pokemon receveur = getPokeJoueur();
        receveur.soinTotal();
    }

    @Override
    public void utiliserPouvoir(Pokemon alie, Pokemon ennemi)
    {
        alie.soinTotal();
    }
}
