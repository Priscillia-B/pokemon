package Partie;
import java.util.*;
import PokemonData.Pokemon;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import PokemonData.Elements.*;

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
        ArrayList<String> nomsPoke = new ArrayList<>();
        ArrayList<Element> elements = new ArrayList <>();
        ArrayList<Pokemon> deck = new ArrayList <>();

        elements.add(new Feu());
        elements.add(new Eau());
        elements.add(new Air());
        elements.add(new Terre());

        try 
        {
            File doc = new File("../listeNomPoke.txt");
            Scanner lecteur = new Scanner(doc);

            while(lecteur.hasNextLine())
            {
                nomsPoke.add(lecteur.nextLine());
            }

            lecteur.close();
        }
        catch (FileNotFoundException e) { }

        Random r = new Random(); 
        
        
        for(int i = 0; i < 21 ; i++)
        {   
            int nbr_poke = r.nextInt(nomsPoke.size());
            int nbr_pv = r.nextInt(11);
            int nbr_attaque = r.nextInt(4);
            int nbr_element = r.nextInt(4);

            deck.add(new Pokemon(nomsPoke.get(nbr_poke), 100 + nbr_pv * 10, 10 + nbr_attaque * 10, elements.get(nbr_element)));
            nomsPoke.remove(nbr_poke);
        }

        return deck;
    }

    public int pioche()
    {
        int carte_piochees = 0;
        while(m_enMain.size() < 5)
        {
            m_enMain.add(m_deck.get(0));
            m_deck.remove(0);
            carte_piochees++;
        }

        return carte_piochees; 
    }


    
    // Fonctions de test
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
        for (Pokemon pokemon : m_enMain) 
        {
            System.out.println(pokemon);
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



