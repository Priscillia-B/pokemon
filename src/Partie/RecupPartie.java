package Partie;

import PokemonData.Pokemon;

import java.util.ArrayList;
import java.util.Scanner;

public class RecupPartie {
    private static Partie m_partie;

    public RecupPartie(Partie partie)
    {
        m_partie = partie;
    }

    public static Pokemon recupPokeAllie(int numJoueur)
    {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Sélectionnez le numéro du Pokémon qui va recevoir le pouvoir.");
            int num_cible = sc.nextInt() - 1;
            return(m_partie.getPokeDuJoueur(numJoueur, num_cible));
        } catch (java.lang.IndexOutOfBoundsException e) {
            System.out.println("Le numéro indiqué n'est pas valide");
        } catch (java.util.InputMismatchException e) {
            System.out.println("!! Veuillez entrer un nombre !!");
        }
        return null;
    }

    public static Pokemon recupPokeEnnemi(int numJoueur)
    {
        Pokemon cible = null;
        Scanner sc = new Scanner(System.in);
        while (cible == null) {
            try {
                System.out.println("Sélectionnez le numéro du Pokémon qui va subir le pouvoir.");
                int num_cible = sc.nextInt() - 1;
                cible = m_partie.getPokeEnnemi(numJoueur, num_cible);
            } catch (java.lang.IndexOutOfBoundsException e) {
                System.out.println("Le numéro indiqué n'est pas valide");
            } catch (java.util.InputMismatchException e) {
                System.out.println("!! Veuillez entrer un nombre !!");
            }
        }
        return cible;
    }
}
