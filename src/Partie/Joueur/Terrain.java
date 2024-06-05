package Partie.Joueur;

import PokemonData.Pokemon;

import java.util.ArrayList;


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

    public Pokemon getPoke(int num) throws IndexOutOfBoundsException
    {
        return m_poke.get(num);
    }

    public ArrayList<Pokemon> getListePoke() 
    {
        return m_poke;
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

    public boolean existePouvoir()
    {
        for(Pokemon poke : m_poke)
        {
            if(poke.possedePouvoir())
            {
                return true;
            }
        }
        return false;
    }

    public void appliquerSoin()
    {
        for(Pokemon poke : m_poke)
        {
            poke.appliquerSoinPassif();
        }
    }
}
