package PokemonData.Pouvoirs;

import Partie.Partie;
import Partie.RecupPartie;
import PokemonData.Pokemon;

public abstract class Pouvoir {
    
    private int m_numJoueur;
    private Partie m_utilisateur;
    private String m_nom;
    private String m_description;

    public Pouvoir(String nom, String description)
    {
        m_numJoueur = -1;
        m_utilisateur = null;
        m_nom = nom;
        m_description = description;
    }

    public Pouvoir(Partie partie, int numJoueur, String nom, String description)
    {
        m_utilisateur = partie;
        m_numJoueur = numJoueur;
        m_nom = nom;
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

    protected Pokemon getPokeJoueur()
    {
        return RecupPartie.recupPokeAllie(m_numJoueur);
    }

    protected Pokemon getPokeEnnemi()
    {
        return RecupPartie.recupPokeEnnemi(m_numJoueur);
    }

    public abstract void utiliserPouvoir(Pokemon utilisateur);
    public abstract void utiliserPouvoir(Pokemon utilisateur, Pokemon alie, Pokemon ennemi);
    
    public String toString()
    {
        return "";
    }

    public String getDescription()
    {
        return m_description;
    }

    public String getNom()
    {
        return m_nom;
    }

    public void changementDeCamp()
    {
        m_numJoueur = (m_numJoueur % 2) + 1;
    }
}
