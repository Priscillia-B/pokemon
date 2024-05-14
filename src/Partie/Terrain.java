package Partie;

import PokemonData.Pokemon;

import java.util.ArrayList;
import java.util.Scanner;

public class Terrain {

    private Joueur m_joueur1;
    private Joueur m_joueur2;
    private ArrayList<Pokemon> m_pokeJ1;
    private ArrayList<Pokemon> m_pokeJ2;

    public Terrain(Joueur j1, Joueur j2)
    {
        m_joueur1 = j1;
        m_joueur2 = j2;
        m_pokeJ1 = new ArrayList<>(3);
        m_pokeJ2 = new ArrayList<>(3);
        rempliTerrain(m_joueur1, m_pokeJ1);
        rempliTerrain(m_joueur2, m_pokeJ2);
    }

    private void rempliTerrainJoueur(Joueur joueur, ArrayList<Pokemon> pokeJoues)
    {
        if(!joueur.mainEstVide())
        {
            while(pokeJoues.size() < 3)
            {
                if(joueur.estRobot()) {
                    pokeJoues.add(joueur.jouePoke(1));
                }
                else {
                    System.out.println("Veuillez choisir quel Pokémon jouer avec son numéro :\n");
                    joueur.afficherMain();
                    Scanner nbr = new Scanner(System.in);
                    try {
                        Pokemon poke = joueur.jouePoke(nbr.nextInt());
                        pokeJoues.add(poke);
                    }
                    catch (java.util.InputMismatchException e)
                    {
                        System.out.println("!! Veuillez entrer un nombre !!");
                    }
                    catch (java.lang.IndexOutOfBoundsException e)
                    {
                        System.out.println("Le numéro indiqué n'est pas valide");
                    }
                }
            }
        }
    }

    private void rempliTerrainBot()

    void rempliTerrain(Joueur joueur)
    {
        ArrayList<Pokemon> coteTerrain = null;
        if(joueur == m_joueur1)
        {
            coteTerrain = m_pokeJ1;
        } else if (joueur == m_joueur2) {
            coteTerrain = m_pokeJ2;
        }

        if(!joueur.mainEstVide() && coteTerrain != null)
        {
            if(joueur.estRobot())
            {
                rempliTerrainBot(joueur, coteTerrain);
            }
            else
            {
                rempliTerrainJoueur(joueur, coteTerrain);
            }
        }
    }
}
