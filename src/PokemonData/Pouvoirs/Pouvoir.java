package PokemonData.Pouvoirs;

import Partie.Joueur.Joueur;
import Partie.Partie;
import PokemonData.Pokemon;

public abstract class Pouvoir {
    
    private int m_numJoueur;
    private Partie m_utilisateur;
    private String m_description;

    public Pouvoir(String description)
    {
        m_numJoueur = -1;
        m_utilisateur = null;
        m_description = description;
    }

    public Pouvoir(Partie partie, int numJoueur, String description)
    {
        m_utilisateur = partie;
        m_numJoueur = numJoueur;
        m_description = description;
    }

    public void initPouvoir(Partie partie, int numJoueur)
    {
        if(m_numJoueur == -1)
        {
            m_numJoueur = numJoueur;
            m_utilisateur = partie;
        }
    }

    protected Pokemon getPokeJoueur(int numPoke)
    {
        return m_utilisateur.getPokeDuJoueur(m_numJoueur, numPoke);
    }

    protected Pokemon getPokeEnnemi(int numPoke)
    {
        return m_utilisateur.getPokeEnnemi(m_numJoueur, numPoke);
    }

    public abstract void utiliserPouvoir();
    
    public String toString()
    {
        return "";
    }
}
