package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

public class Usurpation extends Pouvoir {
    public Usurpation()
    {
        super("Usurpation", "Le Pokémon choisit un Pokémon (dans son camp ou dans le camp adverse). Il gagne alors le pouvoir du Pokémon choisi et le Pokémon choisi perd son pouvoir");
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur) {
        Pokemon cible = getPokeEnnemi();
        System.out.println(utilisateur.getNom() + " vole le pouvoir de " + cible.getNom());
        utilisateur.volPouvoir(cible);
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur, Pokemon alie, Pokemon ennemi) {
        System.out.println(utilisateur.getNom() + " vole le pouvoir de " + ennemi.getNom());
        utilisateur.volPouvoir(ennemi);
    }
}
