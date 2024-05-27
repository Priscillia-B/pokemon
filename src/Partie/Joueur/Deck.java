package Partie.Joueur;

import Partie.Partie;
import PokemonData.Pokemon;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Deck {
    private ArrayList<Pokemon> m_deck;

    public Deck(int nbrCartesInit, Partie partie, int numJoueur)
    {
        m_deck = remplirDeck(nbrCartesInit, partie, numJoueur);
    }

    private ArrayList<Pokemon> remplirDeck(int nbrCartesInit, Partie partie, int numJoueur)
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
        for(int i = 0; i < nbrCartesInit ; i++) {
            int nbr_poke = r.nextInt(nomsPoke.size());

            deck.add(new Pokemon(nomsPoke.get(nbr_poke), partie, numJoueur));
            nomsPoke.remove(nbr_poke);
        }
        return deck;
    }

    Pokemon pioche()
    {
        Pokemon poke = m_deck.get(0);
        m_deck.remove(0);
        return poke;
    }

    boolean estVide()
    {
        return m_deck.isEmpty();
    }

    public int getNbrDeck()
    {
        return m_deck.size();
    }
    
    @Override
    public String toString()
    {
        return "";
    }
}
