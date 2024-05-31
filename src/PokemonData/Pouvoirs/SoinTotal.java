package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

import java.util.Scanner;

public class SoinTotal extends Pouvoir{
    public SoinTotal()
    {
        super("Soin Total", "Le Pokémon choisit un Pokémon de son camp (éventuellement lui-même). Celui-ci regagne toute sa vie.");
    }

    @Override
    public void utiliserPouvoir() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Sélectionnez le numéro du Pokémon à soigner.");
            int num_cible = sc.nextInt();
            Pokemon receveur = getPokeJoueur(num_cible);
            System.out.println("Le pokémon à récupéré " + receveur.soinTotal() + " points de vie"); ;
        } catch (java.lang.IndexOutOfBoundsException e) {
            System.out.println("Le numéro indiqué n'est pas valide");
        } catch (java.util.InputMismatchException e) {
            System.out.println("!! Veuillez entrer un nombre !!");
        }
    }
}
