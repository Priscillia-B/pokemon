package PokemonData.Pouvoirs;

import PokemonData.Pokemon;

import java.util.Scanner;

public class Resistance extends Pouvoir {

    public Resistance()
    {
        super();
    }

    @Override
    public void utiliserPouvoir()
    {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Sélectionnez le numéro du Pokémon qui va recevoir la Résistance.");
            int num_cible = sc.nextInt();
            Pokemon receveur = getPokeJoueur(num_cible);
            receveur.modifierDefense(10);
        } catch (java.lang.IndexOutOfBoundsException e) {
            System.out.println("Le numéro indiqué n'est pas valide");
        } catch (java.util.InputMismatchException e) {
            System.out.println("!! Veuillez entrer un nombre !!");
        }
    }
}
