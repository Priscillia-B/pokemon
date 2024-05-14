package Partie;

import PokemonData.Elements.Terre;

import java.util.Scanner;

public class Partie {

    private Joueur m_joueur1;
    private Joueur m_joueur2;
    private Terrain m_terrain;

    public Partie()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Veuillez entrer un nom utilisateur");
        m_joueur1 = new Joueur(sc.nextLine(), false);
        m_joueur2 = new Joueur("IAn", true);
        m_terrain = new Terrain(m_joueur1, m_joueur2);
    }

    public Partie(String nomJoueur)
    {
        m_joueur1 = new Joueur(nomJoueur, false);
        m_joueur2 = new Joueur("IAn", true);
        m_terrain = new Terrain(m_joueur1, m_joueur2);
    }
}
