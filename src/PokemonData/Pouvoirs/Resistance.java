package PokemonData.Pouvoirs;
import PokemonData.Pokemon;

public class Resistance extends Pouvoir {

    public Resistance()
    {
        super("Résistance", "Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Jusqu'à la fin de la partie ou à la mort du Pokémon choisi, à chaque attaque reçue celui-ci subit subit 10 dégâts de moins.");
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur)
    {
        Pokemon receveur = getPokeJoueur();
        System.out.println(receveur.getNom() + " enfile son armure !");
        receveur.modifierDefense(10);
    }

    @Override
    public void utiliserPouvoir(Pokemon utilisateur, Pokemon alie, Pokemon ennemi) {
        System.out.println(alie.getNom() + " enfile son armure !");
        alie.modifierDefense(10);
    }
}
