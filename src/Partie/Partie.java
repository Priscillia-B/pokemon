package Partie;

import Partie.Joueur.Joueur;

import java.util.Random;
import java.util.Scanner;

public class Partie {

    private Joueur m_joueur1;
    private Joueur m_joueur2;

    public Partie()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Veuillez entrer un nom utilisateur");
        initJoueurs(sc.nextLine(), "Bot");

        lancerPartie();
    }

    public Partie(String nomJoueur)
    {
        initJoueurs(nomJoueur, "Bot");

        lancerPartie();
    }

    /**
     * Permets de déterminer le premier Joueur, et les initialise avec le nombre de cartes en conséquences
     * @param nomPremierJoueur : Pseudo du premier joueur
     * @param nomDeuxiemeJoueur : Pseudo du deuxième joueur, "Bot" si controlé par l'ordinateur
     */
    private void initJoueurs(String nomPremierJoueur, String nomDeuxiemeJoueur)
    {
        Random rnd = new Random();
        if(rnd.nextBoolean())
        {
            m_joueur1 = new Joueur(nomPremierJoueur, false, 20);
            m_joueur2 = new Joueur(nomDeuxiemeJoueur, true, 21);
        }
        else
        {
            m_joueur1 = new Joueur(nomDeuxiemeJoueur, true, 20);
            m_joueur2 = new Joueur(nomPremierJoueur, false, 21);
        }
    }

    public void lancerPartie()
    {
        boolean estEnCours = false;
        int tour = 1;
        while(estEnCours)
        {
            //Ici coder les différentes parties du tour (pioche, pose des cartes, attaques), puis incrémenter tour. Vérifier après attaque si il y a un gagnant
        }
    }

    private void annonceGagnant(Joueur gagnant)
    {
        //petite fonction pour afficher la fin de partie et le gagnant
    }
}
