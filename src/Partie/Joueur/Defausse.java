package Partie.Joueur;

import PokemonData.Pokemon;

import java.util.ArrayList;

public class Defausse {

    private ArrayList<Pokemon> m_defausse;

    public Defausse()
    {
        m_defausse = new ArrayList<>();
    }

    void ajouterCarte(Pokemon poke)
    {
        m_defausse.add(poke);
    }

    public int getNbrDefausse()
    {
        return m_defausse.size();
    }

    @Override
    public String toString()
    {
        return "";
    }
}
