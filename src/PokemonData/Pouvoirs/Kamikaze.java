package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

public class Kamikaze extends Pouvoir{
    public Kamikaze()
    {
        super("Kamikaze", "Le Pokémon choisit un Pokémon du camp adverse. Les deux Pokémon sont alors éliminés.");
    }

    @Override
    public void utiliserPouvoir() {
        Pokemon alie = getPokeJoueur();
        Pokemon ennemi = getPokeEnnemi();

        System.out.println(alie.getNom() + " se rappelle de son heure dans l'armée Nippon, et plonge sur " + ennemi.getNom());
        alie.recevoirAttaque(999);
        ennemi.recevoirAttaque(999);
    }

    @Override
    public void utiliserPouvoir(Pokemon alie, Pokemon ennemi) {
        System.out.println(alie.getNom() + " se rappelle de son heure dans l'armée Nippon, et plonge sur " + ennemi.getNom());
        alie.recevoirAttaque(999);
        ennemi.recevoirAttaque(999);
    }
}
