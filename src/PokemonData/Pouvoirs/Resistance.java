package PokemonData.Pouvoirs;

import Partie.RecupPartie;
import PokemonData.Pokemon;

import java.util.Scanner;

public class Resistance extends Pouvoir {

    public Resistance()
    {
        super("Résistance", "Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Jusqu'à la fin de la partie ou à la mort du Pokémon choisi, à chaque attaque reçue celui-ci subit subit 10 dégâts de moins.");
    }

    @Override
    public void utiliserPouvoir()
    {
        Pokemon receveur = getPokeJoueur();
        receveur.modifierDefense(10);
    }

    @Override
    public void utiliserPouvoir(Pokemon alie, Pokemon ennemi) {
        alie.modifierDefense(10);
    }
}
