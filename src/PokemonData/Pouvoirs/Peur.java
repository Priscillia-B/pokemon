package PokemonData.Pouvoirs;

import PokemonData.Pokemon;


public class Peur extends Pouvoir{
    public Peur()
    {
        super("Peur", "Le Pokémon choisit un Pokémon du camp adverse. Jusqu'à la fin de la partie ou à la mort du Pokémon choisi, les attaques de celui-ci infligent 10 dégats de moins.");
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur)
    {
        Pokemon receveur = getPokeEnnemi();
        System.out.println(receveur.getNom() + " est apeuré !");
        receveur.modifierAttaque(-10);
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur, Pokemon alie, Pokemon ennemi)    {
        System.out.println(ennemi.getNom() + " est apeuré !");
        ennemi.modifierAttaque(-10);
    }
}
