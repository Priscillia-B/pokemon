package Partie.Joueur;

import PokemonData.Pokemon;

import java.util.ArrayList;
import java.util.Scanner;

public class Terrain {

    private ArrayList<Pokemon> m_poke;

    public Terrain()
    {
        m_poke = new ArrayList<>(3);
    }

    public int getNbrPoke()
    {
        return m_poke.size();
    }

    void ajoutPoke(Pokemon poke)
    {
        m_poke.add(poke);
    }

    Pokemon pokeKO(int num)
    {
        Pokemon poke = m_poke.get(num);
        m_poke.remove(num);
        return poke;
    }

    @Override
    public String toString() {
        String terrain = "Terrain :";
        for(Pokemon poke : m_poke)
        {
            terrain += ("\n" + poke);
        }
        return terrain;
    }

    public void afficheTerrain()
    {
        for(Pokemon poke : m_poke)
        {    
            System.out.println();
            for(int i = 0; i < 3 ; i++)
            {
                System.out.print("〰️");
            }
            System.out.println(poke.getNom());
            System.out.println(poke.getAttaque());

            for(int i = 0; i < 3 ; i++)
            {
                System.out.print("〰️");
            }1
            System.out.print("\t\t");
        }
        System.out.println();
    }

    public Pokemon getPoke(int num)
    {
        return m_poke.get(num);
    }
}
