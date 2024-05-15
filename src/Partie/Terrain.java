package Partie;

import PokemonData.Pokemon;

import java.util.ArrayList;
import java.util.Scanner;

public class Terrain {

    private ArrayList<Pokemon> m_poke;

    public Terrain()
    {
        m_poke = new ArrayList<>(3);
    }

    void rempliTerrainJoueur(Joueur joueur, ArrayList<Pokemon> pokeJoues)
    {
        while(pokeJoues.size() < 3 && !joueur.mainEstVide())
        {
            System.out.println("Veuillez choisir quel Pokémon jouer avec son numéro :\n");
            joueur.afficherMain();
            Scanner nbr = new Scanner(System.in);
            try {
                Pokemon poke = joueur.jouePoke(nbr.nextInt());
                pokeJoues.add(poke);
            } catch (java.util.InputMismatchException e) {
                System.out.println("!! Veuillez entrer un nombre !!");
            } catch (java.lang.IndexOutOfBoundsException e) {
                System.out.println("Le numéro indiqué n'est pas valide");
            }
        }
    }

    void rempliTerrainBot(Joueur joueur)
    {
        while(m_poke.size() < 3 && !joueur.mainEstVide())
        {
            m_poke.add(joueur.jouePoke(1));
        }
    }

    void rempliTerrain(Joueur joueur)
    {
        ArrayList<Pokemon> coteTerrain = null;
        if(joueur == m_joueur1)
        {
            coteTerrain = m_pokeJ1;
        } else if (joueur == m_joueur2) {
            coteTerrain = m_poke;
        }

        if(coteTerrain != null)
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
