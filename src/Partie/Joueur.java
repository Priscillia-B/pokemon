package Partie;

import PokemonData.Pokemon;
import java.util.ArrayList;

public class Joueur {
    private String m_nom;
    private ArrayList<Pokemon> m_deck;
    private ArrayList<Pokemon> m_enMain;
    private ArrayList<Pokemon> m_defausse;

    public Joueur(String nom)
    {
        m_nom = nom;
        m_deck = creerDeck();
        m_enMain = new ArrayList<>();
        m_defausse = new ArrayList<>();
        pioche();
    }

    private ArrayList<Pokemon> creerDeck()
    {
        return null;
    }

    void pioche()
    {

    }
}
