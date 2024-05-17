package Partie;

import Partie.Joueur.JHumain;
import Partie.Joueur.JRobot;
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

        m_joueur1.remplirTerrain();
        m_joueur2.remplirTerrain();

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
            m_joueur1 = new JHumain(nomPremierJoueur, 20);
            m_joueur2 = new JRobot(nomDeuxiemeJoueur, 21);
        }
        else
        {
            m_joueur1 = new JRobot(nomDeuxiemeJoueur, 20);
            m_joueur2 = new JHumain(nomPremierJoueur, 21);
        }
    }

    public void lancerPartie()
    {
        boolean estEnCours = true;
        int tour = 1;
        while(estEnCours)
        {
            System.out.println("DÉBUT DU TOUR " + tour +"\n");

            System.out.println("Au tour de " + m_joueur1.getNom() + "\n");
            m_joueur1.pioche();
            m_joueur1.remplirTerrain();
            
            m_joueur1.getTerrain().afficheTerrain();
            estEnCours = false;
        }
    }

    private void annonceGagnant(JHumain gagnant)
    {
        //petite fonction pour afficher la fin de partie et le gagnant
    }
}
