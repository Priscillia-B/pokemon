package Partie.Joueur;

import Partie.Partie;
import PokemonData.Pokemon;
import java.util.ArrayList;
import java.util.Random;

import Affichage.AffichageTerrain;

public abstract class Joueur {
    private String m_nom;
    private Deck m_deck;
    private MainJoueur m_enMain;
    private Defausse m_defausse;
    private Terrain m_pokeEnJeu;

    public abstract int remplirTerrain();
    public abstract void pouvoirs(Joueur ennemi);
    public abstract void attaquer(Joueur ennemi);

    /**
     * Créé un nouveau Joueur avec un pseudo, initialisation de ses Pokémon automatique
     * @param nom : pseudo du joueur
     */
    public Joueur(String nom, int nbrCartesInit, Partie partie, int numJoueur)
    {
        m_nom = nom;
        m_deck = new Deck(nbrCartesInit, partie, numJoueur);
        m_enMain = new MainJoueur();
        m_defausse = new Defausse();
        m_pokeEnJeu = new Terrain();
        pioche();
        remplirTerrain();
    }


    /**
     * Fais "piocher" (transfert de Pokémon depuis le deck vers la main) jusqu'à ce qu'il ait 5 cartes en main
     * @return le nombre de cartes piochées (0 si aucune carte)
     */
    public int pioche()
    {
        int carte_piochees = 0;
        while(!m_enMain.estPleine() && !m_deck.estVide())
        {
            m_enMain.ajoutCarte(m_deck.pioche());
            carte_piochees++;
        }

        return carte_piochees;
    }

    public void appliquerSoinTerrain()
    {
        m_pokeEnJeu.appliquerSoin();
    }

    public void placerPoke(int numcarte)
    {
        m_pokeEnJeu.ajoutPoke(m_enMain.poseCarte(numcarte));
    }

    public int getNbrPokeTerrain() {
        return m_pokeEnJeu.getNbrPoke();
    }

    void pokeKO(int num)
    {
        Pokemon poke = m_pokeEnJeu.pokeKO(num);

        m_defausse.ajouterCarte(poke);
        System.out.println("Pokemon envoyé dans la défausse ! ");
    }

    protected int determinerCible(Pokemon attaquant)
    {
        int avantageCible = -20;
        int vieCible = 1000;
        Pokemon cible;
        int numCible = -1;
        for(int i = 0; i < getNbrPokeTerrain(); i++)
        {
            Pokemon ciblePotentielle = getPokeSurTerrain(i);
            int avantagePotentiel = attaquant.avantage(ciblePotentielle);
            Random rnd = new Random();
            if(avantagePotentiel > avantageCible || (avantagePotentiel == avantageCible && ciblePotentielle.getPV() < vieCible))
            {
                cible = ciblePotentielle;
                avantageCible = avantagePotentiel;
                vieCible = ciblePotentielle.getPV();
                numCible = i;
            }
            else if (avantagePotentiel == avantageCible && ciblePotentielle.getPV() == vieCible && rnd.nextBoolean()) {
                cible = ciblePotentielle;
                numCible = i;
            }
        }
        return numCible;
    }

    /**
     * Permet de récupérer un Pokémon sur le terrain du joueur (pour l'attaquer par exemple)
     * @param num
     * @return Pokémon sélectionné
     */
    public Pokemon getPokeSurTerrain(int num) throws IndexOutOfBoundsException
    {
        return m_pokeEnJeu.getPoke(num);
    }

    public boolean existePouvoirTerrain()
    {
        return m_pokeEnJeu.existePouvoir();
    }

    public int getNbrDeck()
    {
        return m_deck.getNbrDeck();
    }

    public int getNbrDefausse()
    {
        return m_defausse.getNbrDefausse();
    }

    public boolean mainEstVide()
    {
        return m_enMain.estVide();
    }

    public boolean existePouvoirMain()
    {
        return m_enMain.existePouvoir();
    }

    public boolean aPerdu()
    {
        return (getNbrPokeTerrain() == 0 && mainEstVide());
    }

    public String getNom()
    {
        return m_nom;
    }

    public void afficherMain()
    {
        System.out.println(m_enMain);
    }

    public void afficherTerrain()
    {
        AffichageTerrain.afficheTerrain(m_pokeEnJeu);
    }

    public ArrayList<Pokemon> getListeEnMainPoke()
    {
        return m_enMain.getListeEnMain();
    }

    public void verifierKOTerrain()
    {
        for(int i = 0; i < getNbrPokeTerrain(); i++)
        {
            Pokemon poke = getPokeSurTerrain(i);
            if(poke.estKO())
            {
                pokeKO(i);
            }
        }
    }

    @Override
    public String toString()
    {
        return "";
    }
}
