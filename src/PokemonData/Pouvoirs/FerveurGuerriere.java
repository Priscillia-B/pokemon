package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

import java.util.Scanner;

public class FerveurGuerriere extends Pouvoir{
    public FerveurGuerriere()
    {
        super("Ferveur Guerrière", "Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Jusqu'à la fin de la partie ou à la mort du Pokémon choisi, les attaques de celui-ci infligent 10 dégâts de plus.");
    }

    @Override
    public void utiliserPouvoir()
    {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Sélectionnez le numéro du Pokémon qui va recevoir la Ferveur Guerrière.");
            int num_cible = sc.nextInt();
            Pokemon receveur = getPokeJoueur(num_cible);
            receveur.modifierAttaque(10);
        } catch (java.lang.IndexOutOfBoundsException e) {
            System.out.println("Le numéro indiqué n'est pas valide");
        } catch (java.util.InputMismatchException e) {
            System.out.println("!! Veuillez entrer un nombre !!");
        }
    }
}
