package PokemonData.Pouvoirs;
import PokemonData.Pokemon;


public class SoinTotal extends Pouvoir{
    public SoinTotal()
    {
        super("Soin Total", "Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Celui-ci regagne toute sa vie.");
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur) {
        Pokemon receveur = getPokeJoueur();
        System.out.println("Le SAMU est appelé afin de remettre " + receveur.getNom() + " sur pieds");
        receveur.soinTotal();
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur, Pokemon alie, Pokemon ennemi)
    {
        System.out.println("Le SAMU est appelé afin de remettre " + alie.getNom() + " sur pieds");
        alie.soinTotal();
    }
}
