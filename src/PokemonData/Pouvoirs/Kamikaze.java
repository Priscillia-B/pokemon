package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

public class Kamikaze extends Pouvoir{
    public Kamikaze()
    {
        super("Kamikaze", "Le Pokémon choisit un Pokémon du camp adverse. Les deux Pokémon sont alors éliminés.");
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur) {
        Pokemon ennemi = getPokeEnnemi();

        System.out.println(utilisateur.getNom() + " se rappelle de son heure dans l'armée Nippon, et plonge sur " + ennemi.getNom());
        utilisateur.recevoirAttaque(999);
        ennemi.recevoirAttaque(999);
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur, Pokemon alie, Pokemon ennemi) {
        System.out.println(utilisateur.getNom() + " se rappelle de son heure dans l'armée Nippon, et plonge sur " + ennemi.getNom());
        utilisateur.recevoirAttaque(999);
        ennemi.recevoirAttaque(999);
    }
}
