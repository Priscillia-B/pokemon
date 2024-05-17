package Partie.Joueur;

import java.util.*;
import PokemonData.Pokemon;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;


/*
Classe d'un joueur contenant ses cartes dans son deck, main, et défausse, avec une gestion de leur initialisation et transfert de l'un à l'autre
@member nom : Pseudonyme du joueur
@member deck : liste de Pokemon dans le deck du joueur (commence à 21)
@member enMain : liste de Pokemon dans la main du joueur, 5 max
@member defausse : liste de Pokemon dans la defausse du joueur (après avoir été mis KO)
 */
public class Joueur {
    private String m_nom;
    private Deck m_deck;
    private MainJoueur m_enMain;
    private Defausse m_defausse;
    private Terrain m_pokeEnJeu;
    private final boolean m_estRobot;

    /**
     * Créé un nouveau Joueur avec un pseudo, initialisation de ses Pokémon automatique
     * @param nom : pseudo du joueur
     */
    public Joueur(String nom, boolean estRobot, int nbrCartesInit)
    {
        m_nom = nom;
        m_deck = new Deck(nbrCartesInit);
        m_enMain = new MainJoueur();
        m_defausse = new Defausse();
        m_pokeEnJeu = new Terrain();
        m_estRobot = estRobot;
        pioche();
        remplirTerrain();
    }

    /**
     * Initialise le deck du joueur avec 21 Pokémon générés aléatoirement, liste des noms tirée depuis un fichier texte. Pas deux fois le même nom de Pokémon.
     * @return liste de 21 Pokémon
     */
    private ArrayList<Pokemon> creerDeck() 
    {
        ArrayList<String> nomsPoke = new ArrayList<>();
        ArrayList<Pokemon> deck = new ArrayList <>();

        try 
        {
            File doc = new File("listeNomPoke.txt");
            Scanner lecteur = new Scanner(doc);

            while(lecteur.hasNextLine())
            {
                nomsPoke.add(lecteur.nextLine());
            }

            lecteur.close();
        }
        catch (FileNotFoundException ignored) { }

        Random r = new Random();
        for(int i = 0; i < 21 ; i++) {
            int nbr_poke = r.nextInt(nomsPoke.size());

            deck.add(new Pokemon(nomsPoke.get(nbr_poke)));
            nomsPoke.remove(nbr_poke);
        }

        return deck;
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

    public int remplirTerrain()
    {
        int nbrPokePoses = 0;
        while(m_pokeEnJeu.getNbrPoke() < 3 && !m_enMain.estVide())
        {
            if(estRobot())
            {
                m_pokeEnJeu.ajoutPoke(m_enMain.poseCarte(0));
                nbrPokePoses++;
            }
            else
            {

                try {
                    int carteAJouer = choixPokePoser();
                    m_pokeEnJeu.ajoutPoke(m_enMain.poseCarte(carteAJouer));
                    nbrPokePoses++;
                }
                catch (java.lang.IndexOutOfBoundsException e) {
                    System.out.println("Le numéro indiqué n'est pas valide");
                }
                catch (java.util.InputMismatchException e) {
                System.out.println("!! Veuillez entrer un nombre !!");
                }
            }
        }
        return nbrPokePoses;
    }

    private int choixPokePoser() throws java.util.InputMismatchException
    {
        System.out.println("Veuillez choisir quel Pokémon jouer avec son numéro :\n");
        afficherMain();
        m_enMain.toString();
        Scanner nbr = new Scanner(System.in);

        return nbr.nextInt()-1;
    }

    /**
     * Fonction qui va chercher l'attaquant et la cible dans le Terrain des Joueurs en fonction du numéro, puis lance une attaque
     * Doit aussi récupérer si l'ennemi a été mis KO, et lance la méthode "pokemonKO" si oui
     * @param ennemi : Joueur ennemi qui va se prendre l'attaque
     * @param numAttaquant : numéro entre 0 et 2 correspondant au numéro du Pokémon attaquant sur le terrain
     * @param numCible : pareil, mais pour le Pokémon qui se fait attaquer
     */
    public void attaquer(Joueur ennemi, int numAttaquant, int numCible)
    {   
        boolean attaqueKO;

        attaqueKO = m_pokeEnJeu.getPoke(numAttaquant).attaquer(ennemi.m_pokeEnJeu.getPoke(numCible));

        if(attaqueKO) 
        {   
            Pokemon poke = ennemi.m_pokeEnJeu.pokeKO(numCible); 

            ennemi.m_defausse.ajouterCarte(poke);
            System.out.println("Pokemon envoyé dans la défausse ! ");
        }

        else System.out.println("Pokemon en vie");
    } 

    /**
     * Permet de récupérer un Pokémon sur le terrain du joueur (pour l'attaquer par exemple)
     * @param num
     * @return
     */
    public Pokemon getPokeSurTerrain(int num)
    {
        return m_pokeEnJeu.getPoke(num);
    }

    public boolean mainEstVide()
    {
        return m_enMain.estVide();
    }

    public boolean estRobot()
    {
        return m_estRobot;
    }

    public void afficherDeck()
    {
        System.out.println(m_deck);
    }
    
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

    @Override
    public String toString()
    {
        return "Faire les toString des différentes classes d'abord";
        //return "Nom du joueur : " + m_nom + "\n\nDeck : \n" + afficherDeck() + "\n\nEn main : \n" + afficherMain() + "\n\nLa défausse : \n" + afficherDefausse();
    }
}



