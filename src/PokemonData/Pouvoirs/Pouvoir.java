package PokemonData.Pouvoirs;

import Partie.Joueur.Joueur;
import Partie.Partie;

public abstract class Pouvoir {
    
    private int m_numJoueur;
    private Partie m_utilisateur;

    public abstract void utiliserPouvoir();
    
    public String toString()
    {
        return "";
    }
}
