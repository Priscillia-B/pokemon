package PokemonData;

import Partie.Partie;
import PokemonData.Elements.*;
import PokemonData.Pouvoirs.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

/*
Classe d'un Pokémon contenant son nom, points de vie, attaque et Element afin d'interagir avec d'autres.
@member nom : Nom du Pokémon
@member pv : Nombre de points de vie (entier), Pokémon considéré KO si ≤ 0
@member att : Puissance d'attaque du Pokémon, entier strictement positif
@member element : Élément du Pokémon déterminant son affinité envers un autre élément.
*/
public class Pokemon {
    private final String m_nom;
    private final int m_pvMax;
    private int m_pv;
    private final int m_att;
    private int m_defense = 0;
    private int m_modifAtt = 0;
    private int m_soinPassif = 0;
    private final Element m_element;
    private Pouvoir m_pouvoir;

    private static ArrayList<Pouvoir> m_listePouvoirs = new ArrayList<Pouvoir>(Arrays.asList(new Resistance(), new FerveurGuerriere(), new Peur(),
            new SoinTotal(), new Kamikaze(), new Empoisonnement(), new SoinPermanent(), new Usurpation()));
    private final static int PROBAPOUVOIR = 99;

    /**
     * Créé un nouveau Pokémon avec toutes ses informations indiquées
     * @param nom : Nom du Pokémon
     * @param vie : Nombre de points de vie strictement positif
     * @param attaque : Puissance d'attaque du Pokémon strictement positif
     * @param element : Élément du Pokémon
     */
    public Pokemon(String nom, int vie, int attaque, Element element, Pouvoir pouvoir)
    {
        m_nom = nom;
        m_pvMax = vie;
        m_pv = m_pvMax;
        m_att = attaque;
        m_element = element;
        m_pouvoir = pouvoir;
    }

    /**
     * Créé un nouveau Pokémon à partir de son nom, avec des stats aléatoires.
     * @param nom : Nom du Pokémon
     */
    public Pokemon(String nom, Partie partie, int numJoueur)
    {
        Random r = new Random();
        ArrayList<Element> elements = new ArrayList <>();
        elements.add(new Feu());
        elements.add(new Eau());
        elements.add(new Air());
        elements.add(new Terre());

        m_nom = nom;
        m_pvMax = 100 + r.nextInt(11) * 10;
        m_pv = m_pvMax;
        m_att = (r.nextInt(4) + 1) * 10;
        m_element = elements.get(r.nextInt(elements.size()));
        genererPouvoir(partie, numJoueur);
    }

    private void genererPouvoir(Partie partie, int numJoueur)
    {
        Random rnd = new Random();

        if(rnd.nextInt(100) < PROBAPOUVOIR && !m_listePouvoirs.isEmpty())
        {
            int numPouvoir = rnd.nextInt(m_listePouvoirs.size());
            m_pouvoir = m_listePouvoirs.get(numPouvoir);
            m_pouvoir.initPouvoir(partie, numJoueur);
            m_listePouvoirs.remove(numPouvoir);
        }
        else
        {
            m_pouvoir = null;
        }
    }

    /**
     * Permet d'attaquer un autre Pokémon pour baisser ses PV
     *
     * @param cible : Pokémon à attaquer
     * @return true si la cible a été mise KO
     */
    public void attaquer(Pokemon cible)
    {
        int puissance = (m_att + avantage(cible) + m_modifAtt);
        cible.recevoirAttaque(puissance);
    }

    /**
     * S'active quand un autre Pokémon attaque celui-ci pour mettre à jour ses PV en fonction des avantages d'éléments
     * @param puissance : Puissance d'attaque de l'attaquant
     * @return true si le Pokémon a été mis KO
     */
    public void recevoirAttaque(int puissance)
    {
        m_pv -= (puissance - m_defense);
    }

    public void utiliserPouvoir()
    {
        if(m_pouvoir != null)
        {
            m_pouvoir.utiliserPouvoir(this);
            m_pouvoir = null;
        }
    }

    public void utiliserPouvoir(Pokemon alie, Pokemon ennemi)
    {
        if(m_pouvoir != null)
        {
            m_pouvoir.utiliserPouvoir(this, alie, ennemi);
            m_pouvoir = null;
        }
    }

    public void volPouvoir(Pokemon cible)
    {
        if(cible.possedePouvoir()) {
            m_pouvoir = cible.m_pouvoir;
            cible.m_pouvoir = null;
            m_pouvoir.changementDeCamp();
        }
    }

    public boolean estKO()
    {
        return m_pv <= 0;
    }
    
    public String getNom()
    {
        return m_nom;
    }

    public String getElement()
    {
        return m_element.toString();
    }

    public int getPV()
    {
        return m_pv;
    }

    public int getAttaque()
    {
        return m_att;
    }

    public String getNomPouvoir()
    {
        if(m_pouvoir != null)
        {
            return(m_pouvoir.getNom());
        }
        return "";
    }

    public String getDescriptionPouvoir()
    {
        if(m_pouvoir != null)
        {
            return(m_pouvoir.getDescription());
        }
        return "";
    }

    public int avantage(Pokemon cible)
    {
        if(m_element.getAvantage().equals(cible.m_element))
        {
            return 10;
        }
        else if(m_element.getDesavantage().equals(cible.m_element))
        {
            return -10;
        }
        else {
            return 0;
        }
    }

    public void appliquerSoinPassif()
    {
        m_pv += m_soinPassif;
        if(m_pv > m_pvMax)
        {
            m_pv = m_pvMax;
        }
    }

    public boolean possedePouvoir()
    {
        return (m_pouvoir != null);
    }

    public void modifierDefense(int modif)
    {
        m_defense += modif;
    }

    public void modifierAttaque(int modif)
    {
        m_modifAtt += modif;
    }

    public void modifierSoin(int modif)
    {
        m_soinPassif += modif;
    }

    public int soinTotal()
    {
        int pvSoignes = m_pvMax - m_pv;
        m_pv = m_pvMax;
        return pvSoignes;
    }

    public String VerifEffetPouvoir()
    {   
        String effet ="";

        if (m_defense != 0) {
            effet += "Effet défense : " + m_defense;
            effet += "\n"; // Ajoute un retour à la ligne si effet n'est pas vide
        }
    
        if (m_modifAtt != 0) {
            effet += "Effet attaque : " + m_modifAtt;
            effet += "\n"; // Ajoute un retour à la ligne si effet n'est pas vide
        }
     
        if (m_soinPassif != 0) {
            effet += "Effet soin : " + m_soinPassif;
            effet += "\n"; // Ajoute un retour à la ligne si effet n'est pas vide
        }
    
        return effet;
    }

    /**
     * Créé un String contenant les informations d'un Pokémon
     * @return : String des informations
     */
    @Override
    public String toString() {

        if(possedePouvoir()) return m_nom + " : type " + m_element.toString() + ", " + m_pv + "PV, " + m_att + " de puissance, pouvoir : " + m_pouvoir.getNom();
        else return m_nom + " : type " + m_element.toString() + ", " + m_pv + "PV, " + m_att + " de puissance";
    }
        
        
}
