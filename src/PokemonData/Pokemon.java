package PokemonData;

import PokemonData.Elements.*;

public class Pokemon {
    private String m_nom;
    private int m_pv;
    private int m_att;
    private Element m_element;

    public Pokemon(String nom, int vie, int attaque, Element element)
    {
        m_nom = nom;
        m_pv = vie;
        m_att = attaque;
        m_element = element;
    }

    public void attaquer(Pokemon cible)
    {
        cible.recevoirAttaque(m_att, m_element.getAvantage());
    }

    void recevoirAttaque(int puissance, String element)
    {
        m_pv -= puissance;
        if(element.equals(m_element.toString()))
        {
            m_pv -= 10;
        }
    }

    public void test()
    {
        m_element.getAvantage();
    }

    @Override
    public String toString() {
        return m_nom + " : type " + m_element.toString() + ", " + m_pv + "PV, " + m_att + " de puissance";
    }
}
