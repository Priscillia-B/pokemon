package Partie.Joueur;

import PokemonData.Pokemon;

import java.util.ArrayList;

public class MainJoueur {
    private ArrayList<Pokemon> m_main;

    public MainJoueur()
    {
        m_main = new ArrayList<Pokemon>(5);
    }

    void ajoutCarte(Pokemon poke)
    {
        m_main.add(poke);
    }

    Pokemon poseCarte(int num) throws java.util.InputMismatchException
    {
        Pokemon poke = m_main.get(num);
        m_main.remove(num);
        return poke;
    }

    public ArrayList<Pokemon> getListeEnMain()
    {
        return m_main;
    }
    boolean estPleine()
    {
        return m_main.size() >= 5;
    }

    boolean estVide()
    {
        return m_main.isEmpty();
    }

    public boolean existePouvoir()
    {
        for(Pokemon poke : m_main)
        {
            if(poke.possedePouvoir())
            {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        if(estVide())
        {
            return "La main est vide.";
        }
        else
        {
            String main = "En main :\n";
            for(Pokemon poke : m_main)
            {   
                main += poke.toString() + "\n";
            }
            return main;
        }
    }
}
