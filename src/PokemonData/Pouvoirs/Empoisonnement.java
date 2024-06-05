package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

public class Empoisonnement extends Pouvoir {
    public Empoisonnement()
    {
        super("Empoisonnement", "Le Pokémon choisit un Pokémon du camp adverse à empoisonner. Au début de chaque tour de l'adversaire, le Pokémon empoisonné perd 10 points de vie.");
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur) {
        Pokemon cible = getPokeEnnemi();
        System.out.println(cible.getNom() + " est empoisonné !");
        cible.modifierSoin(-10);
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur, Pokemon alie, Pokemon ennemi) {
        System.out.println(ennemi.getNom() + " est empoisonné !");
        ennemi.modifierSoin(-10);
    }
}
