package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

import java.util.Scanner;

public class Peur extends Pouvoir{
    public Peur()
    {
        super("Peur", "Le Pokémon choisit un Pokémon du camp adverse. Jusqu'à la fin de la partie ou à la mort du Pokémon choisi, les attaques de celui-ci infligent 10 dégats de moins.");
    }

    @Override
    public void utiliserPouvoir()
    {
        Pokemon receveur = getPokeEnnemi();
        receveur.modifierAttaque(-10);
    }

    @Override
    public void utiliserPouvoir(Pokemon alie, Pokemon ennemi) {
        ennemi.modifierAttaque(-10);
    }
}
