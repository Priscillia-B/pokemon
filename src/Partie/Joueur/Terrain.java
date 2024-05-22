package Partie.Joueur;

import PokemonData.Pokemon;

import java.util.ArrayList;
import java.util.Scanner;

public class Terrain {

    private ArrayList<Pokemon> m_poke;

    public Terrain()
    {
        m_poke = new ArrayList<>(3);
    }

    public int getNbrPoke()
    {
        return m_poke.size();
    }

    void ajoutPoke(Pokemon poke)
    {
        m_poke.add(poke);
    }

    Pokemon pokeKO(int num)
    {
        Pokemon poke = m_poke.get(num);
        m_poke.remove(num);
        return poke;
    }

    public void afficheTerrain()
    {   
        int compteurPoke = 0;
        System.out.println("");
        System.out.println("");
        System.out.println("");
        
        for (int i = 0; i < 3; i++) 
        {
            for (int j = 0; j < 18; j++) 
            {
                System.out.print("〰️");
            }
            System.out.print("\t\t");
        }

        System.out.println("");

        for (Pokemon poke : m_poke) 
        {  
            //Calculer la longueur de l'espacement avant et après le nom idem pour chaque nouvelle ligne avec des infos (vie, affinité), sert à mettre les infos au milieu dd'une carte
            int espaceAvant = (34 - poke.getNom().length()) / 2;
            int espaceApres = 34 - poke.getNom().length() - espaceAvant;

            System.out.print("▌");
            for (int i = 0; i < espaceAvant; i++) 
            {
                System.out.print(" ");
            }
            System.out.print(poke.getNom());
            for (int i = 0; i < espaceApres; i++) 
            {
                System.out.print(" ");
            }
            System.out.print(" ▌");
            System.out.print("\t\t");
            compteurPoke++;
        }

        if(compteurPoke != 3)
        {
            for(int k = 0 ; k < compteurPoke ; k++)
            {
                System.out.println("");
                for(int j = 0 ; j < 3 ; j++ )
                {
                    System.out.print("▌");
                    for(int i = 0 ; i < 34 ; i++)
                    {
                        System.out.print(" ");
                    }
                    System.out.print(" ▌");
                    System.out.print("\t\t");
                }
            }
        }

        for(int k = 0 ; k < 2 ; k++)
        {
            System.out.println("");
            for(int j = 0 ; j < 3 ; j++ )
            {
                System.out.print("▌");
                for(int i = 0 ; i < 34 ; i++)
                {
                    System.out.print(" ");
                }
                System.out.print(" ▌");
                System.out.print("\t\t");
            }
        }
            
        System.out.println("");
        compteurPoke = 0 ;
        for (Pokemon poke : m_poke) 
        {
            String Attaque = "Attaque : " + poke.getAttaque() + " 💪";
            int espaceAvant = (34 - Attaque.length()) / 2;
            int espaceApres = 34 - Attaque.length() - espaceAvant;
                
            System.out.print("▌");
            for (int i = 0; i < espaceAvant; i++) 
            {
                System.out.print(" ");
            }

            System.out.print(Attaque);
            for (int i = 0; i < espaceApres; i++) 
            {
                System.out.print(" ");
            }

            System.out.print(" ▌");
            System.out.print("\t\t");   
            compteurPoke++;         
        }

        if(compteurPoke != 3)
        {
            for(int k = 0 ; k < compteurPoke ; k++)
            {
                System.out.println("");
                for(int j = 0 ; j < 3 ; j++ )
                {
                    System.out.print("▌");
                    for(int i = 0 ; i < 34 ; i++)
                    {
                        System.out.print(" ");
                    }
                    System.out.print(" ▌");
                    System.out.print("\t\t");
                }
            }
        }
            
        compteurPoke = 0;
        System.out.println("");
        for (Pokemon poke : m_poke) 
        {
            String vieAff = " Vie : " + poke.getPV() + " PV  Affinité : " + poke.getElement() ;
            int espaceAvant = (34 - vieAff.length()) / 2;
            int espaceApres = 34 - vieAff.length() - espaceAvant;
                
            System.out.print("▌"); // ça 
            for (int i = 0; i < espaceAvant; i++) 
            {
                System.out.print(" ");
            }

            System.out.print(vieAff);
            for (int i = 0; i < espaceApres; i++) 
            {
                System.out.print(" ");
            }
            System.out.print(" ▌"); // ça
            System.out.print("\t\t"); // et ça 

            compteurPoke  ++;
  
        }

        if(compteurPoke != 3)
        {
            for(int k = 0 ; k < compteurPoke ;k++)
            {
                System.out.println("");
                for(int j = 0 ; j < 3 ; j++ )
                {
                    System.out.print("▌");
                    for(int i = 0 ; i < 34 ; i++)
                    {
                        System.out.print(" ");
                    }
                    System.out.print(" ▌");
                    System.out.print("\t\t");
                }
            }
        }

        System.out.println("");
        for(int j = 0 ; j < 3 ; j++ )
        {
            System.out.print("▌");
            for(int i = 0 ; i < 34 ; i++)
            {
                System.out.print(" ");
            }
            System.out.print(" ▌");
            System.out.print("\t\t");
        }

       System.out.println("");
        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 18; j++) 
            {
                System.out.print("〰️");
            }
            System.out.print("\t\t");
        }

        System.out.println("");
        System.out.println("");
        System.out.println("");
    }

    public Pokemon getPoke(int num)
    {
        return m_poke.get(num);
    }

    @Override
    public String toString() {
        String terrain = "Terrain :";
        for(Pokemon poke : m_poke)
        {
            terrain += ("\n" + poke);
        }
        return terrain;
    }
}
