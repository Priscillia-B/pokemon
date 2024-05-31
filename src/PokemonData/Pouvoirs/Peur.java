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
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Sélectionnez le numéro du Pokémon ennemi qui sera apeuré.");
            int num_cible = sc.nextInt();
            Pokemon receveur = getPokeEnnemi(num_cible);
            receveur.modifierAttaque(-10);
        } catch (java.lang.IndexOutOfBoundsException e) {
            System.out.println("Le numéro indiqué n'est pas valide");
        } catch (java.util.InputMismatchException e) {
            System.out.println("!! Veuillez entrer un nombre !!");
        }
    }
}
