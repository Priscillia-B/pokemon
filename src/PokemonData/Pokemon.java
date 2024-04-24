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
        cible.recevoirAttaque(m_att);
    }

    boolean recevoirAttaque(int puissance)
    {
        m_pv -= puissance;
        if(m_pv <= 0)
        {
            m_pv = 0;
            return true;
        }
        return false;
    }

    public void test()
    {
        m_element.getAvantage();
    }
}
