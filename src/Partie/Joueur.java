package Partie;

import java.util.*;
import PokemonData.Pokemon;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import PokemonData.Elements.*;


/*
Classe d'un joueur contenant ses cartes dans son deck, main, et défausse, avec une gestion de leur initialisation et transfert de l'un à l'autre
@member nom : Pseudonyme du joueur
@member deck : liste de Pokemon dans le deck du joueur (commence à 21)
@member enMain : liste de Pokemon dans la main du joueur, 5 max
@member defausse : liste de Pokemon dans la defausse du joueur (après avoir été mis KO)
 */
public class Joueur {
    private String m_nom;
    private ArrayList<Pokemon> m_deck;
    private ArrayList<Pokemon> m_enMain;
    private ArrayList<Pokemon> m_defausse;
    private Terrain m_pokeEnJeu;
    private final boolean m_estRobot;

    /**
     * Créé un nouveau Joueur avec un pseudo, initialisation de ses Pokémon automatique
     * @param nom : pseudo du joueur
     */
    public Joueur(String nom, boolean estRobot)
    {
        m_nom = nom;
        m_deck = creerDeck();
        m_enMain = new ArrayList<>();
        m_defausse = new ArrayList<>();
        m_pokeEnJeu = new Terrain();
        m_estRobot = estRobot;
        pioche();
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
        while(m_enMain.size() < 5 && !m_deck.isEmpty())
        {
            m_enMain.add(m_deck.get(0));
            m_deck.remove(0);
            carte_piochees++;
        }

        return carte_piochees; 
    }

    int RemplirTerrain()
    {

    }

    Pokemon jouePoke(int numero) throws java.lang.IndexOutOfBoundsException
    {
        if(m_estRobot)
        {
            m_pokeEnJeu.rempliTerrainBot(this);
        }

            /*Pokemon poke = m_enMain.get(numero-1);
            m_enMain.remove(numero-1);
            return poke;

        /*catch (java.lang.IndexOutOfBoundsException e)
        {
            System.out.println("Le numéro indiqué n'est pas valide");
            return null;
        }*/
    }

    public boolean mainEstVide()
    {
        return m_enMain.isEmpty();
    }

    public boolean estRobot()
    {
        return m_estRobot;
    }

    
    
    public ArrayList<Pokemon> getDeck() 
    { 
        return m_deck; 
    } 
    
    public ArrayList<Pokemon> getMain() 
    { 
        return m_enMain; 
    }

    public void afficherDeck() 
    {
        for (Pokemon pokemon : m_deck) 
        {
            System.out.println(pokemon);
        }
    }
    
    public void afficherMain() 
    {
        int num = 1;
        for (Pokemon pokemon : m_enMain) 
        {
            System.out.println(num + " : " + pokemon);
            num++;
        }
    }
    
    
    private String afficherListePokemon(ArrayList<Pokemon> liste) 
    {
        String result = "";
        for (Pokemon pokemon : liste) 
        {
            result += pokemon + "\n";
        }
        return result;
    } 

    @Override
    public String toString()
    {
        return "Nom du joueur : " + m_nom + "\n\nDeck : \n" + afficherListePokemon(m_deck) + "\n\nEn main : \n" + afficherListePokemon(m_enMain) + "\n\nLa défausse : \n" + afficherListePokemon(m_defausse);
    }
}



