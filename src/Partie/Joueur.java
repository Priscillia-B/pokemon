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

    private ArrayList<Pokemon> creerDeck() throws FileNotFoundException
    {
        ArrayList<String> nomsPoke = new ArrayList<>();
        ArrayList<Element> elements = new ArrayList <>();
        ArrayList<Pokemon> deck = new ArrayList <>();
        File doc = new File("listeNomPoke.txt");
        Scanner lecteur = new Scanner(doc);

        while(lecteur.hasNextLine())
        {
            nomsPoke.add(lecteur.nextLine());
        }

        Random r = new Random(); 
        int nbr_poke = r.nextInt(1024);
        int nbr_pv = r.nextInt(11);
        int nbr_attaque = r.nextInt(4);
        int nbr_element = r.nextInt(4);
        
        for(int i = 0; i < 21 ; i++)
        {
            deck.add(new Pokemon(nomsPoke.get(nbr_poke), 100 + nbr_pv * 10, 10 + nbr_attaque * 10, elements.get(nbr_element)));
            nomsPoke.remove(nbr_poke);
        }

        return deck;
    }

    int pioche()
    {
        int carte_piochees = 0;
        while(m_enMain.size() < 5)
        {
            m_enMain.add(m_deck.get(carte_piochees));
            m_deck.remove(carte_piochees);
            carte_piochees++;
        }

        return carte_piochees;
        
    }
}
