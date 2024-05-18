package Partie.Joueur;

import PokemonData.Pokemon;

import java.util.Random;

public class JRobot extends Joueur {
    private String m_nom;
    private Deck m_deck;
    private MainJoueur m_enMain;
    private Defausse m_defausse;
    private Terrain m_pokeEnJeu;

    public JRobot(String nom, int nbrCartesInit)
    {
        m_nom = nom;
        m_deck = new Deck(nbrCartesInit);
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

    @Override
    public int remplirTerrain() {
        int nbrPokePoses = 0;
        while(m_pokeEnJeu.getNbrPoke() < 3 && !m_enMain.estVide()) {
            m_pokeEnJeu.ajoutPoke(m_enMain.poseCarte(0));
            nbrPokePoses++;
        }
        return nbrPokePoses;
    }

    @Override
    public void attaquer(Joueur ennemi) {
        for(int i = 0; i < getNbrPokeTerrain(); i++)
        {
            Pokemon attaquant = getPokeSurTerrain(i);
            int numCible = determinerCible(attaquant);
            Pokemon cible = getPokeSurTerrain(numCible);

            attaquant.attaquer(cible);

            if(cible.estKO())
            {
                ennemi.pokeKO(numCible);
            }
        }
    }

    protected int determinerCible(Pokemon attaquant)
    {
        int avantageCible = -20;
        int vieCible = 1000;
        Pokemon cible;
        int numCible = -1;
        for(int i = 0; i < getNbrPokeTerrain(); i++)
        {
            Pokemon ciblePotentielle = m_pokeEnJeu.getPoke(i);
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
     * @return
     */
    @Override
    public Pokemon getPokeSurTerrain(int num)
    {
        return m_pokeEnJeu.getPoke(num);
    }

    @Override
    void pokeKO(int num)
    {
        Pokemon poke = m_pokeEnJeu.pokeKO(num);

        m_defausse.ajouterCarte(poke);
        System.out.println("Pokemon envoyé dans la défausse ! ");
    }

    public boolean mainEstVide()
    {
        return m_enMain.estVide();
    }

    public void afficherDeck()
    {
        System.out.println(m_deck);
    }

    @Override
    public void afficherMain()
    {
        System.out.println(m_enMain);
    }

    public void afficherTerrain()
    {
        System.out.println(m_pokeEnJeu);
    }

    public void afficherDefausse()
    {
        System.out.println(m_defausse);
    }

    public Terrain getTerrain()
    {
        return m_pokeEnJeu;
    }

    @Override
    public int getNbrPokeTerrain() {
        return m_pokeEnJeu.getNbrPoke();
    }

    @Override
    public String getNom()
    {
        return m_nom;
    }

    public Deck getDeck()
    {
        return m_deck;
    }

    public Defausse getDefausse()
    {
        return m_defausse;
    }

    @Override
    public String toString()
    {
        return "Faire les toString des différentes classes d'abord";
        //return "Nom du joueur : " + m_nom + "\n\nDeck : \n" + afficherDeck() + "\n\nEn main : \n" + afficherMain() + "\n\nLa défausse : \n" + afficherDefausse();
    }
}
