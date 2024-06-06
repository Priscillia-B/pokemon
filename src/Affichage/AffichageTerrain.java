package Affichage;
import java.util.ArrayList;

import Partie.Joueur.Terrain;
import PokemonData.Pokemon;

public class AffichageTerrain {
    
    public static void afficheTerrain(Terrain terrain)
    {   
        ArrayList<Pokemon> m_poke = terrain.getListePoke();
        int compteurPoke = 0;
        System.out.println("\n\n");
    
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

        afficheBordureSiPasDePokemon(compteurPoke);
        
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

        afficheBordureSiPasDePokemon(compteurPoke);
            
        compteurPoke = 0;
        System.out.println("");
        for (Pokemon poke : m_poke) 
        {
            String vieAff = " Vie : " + poke.getPV() + " 💖 Affinité : " + poke.getElement() ;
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

        afficheBordureSiPasDePokemon(compteurPoke);
        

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

        compteurPoke = 0;
        System.out.println("");
        for (Pokemon poke : m_poke) 
        {   
            String nomPouv = poke.getNomPouvoir();
            String vieAff;
            if(nomPouv.length() != 0) {
                vieAff = " Pouvoir : " + poke.getNomPouvoir() + " 🦸"; 
            }

            else vieAff = poke.getNomPouvoir();
            
            int espaceAvant = (34 - vieAff.length()) / 2;
            int espaceApres = 34 - vieAff.length() - espaceAvant;
                
            System.out.print("▌"); 
            for (int i = 0; i < espaceAvant; i++) 
            {
                System.out.print(" ");
            }

            System.out.print(vieAff);
            for (int i = 0; i < espaceApres; i++) 
            {
                System.out.print(" ");
            }
            System.out.print(" ▌"); 
            System.out.print("\t\t"); 

            compteurPoke ++;
        }

        afficheBordureSiPasDePokemon(compteurPoke);
        

        compteurPoke = 0;
        System.out.println("");
        for (Pokemon poke : m_poke)
        {   
            String vieAff =  poke.verifEffetAttaque();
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
       
        afficheBordureSiPasDePokemon(compteurPoke);
        

        compteurPoke = 0;
        System.out.println("");
        for (Pokemon poke : m_poke)
        {   
            String vieAff =  poke.verifEffetPassif();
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
 
       
        afficheBordureSiPasDePokemon(compteurPoke);
        System.out.println("");
        compteurPoke = 0;
        for (Pokemon poke : m_poke)
        {   
            String vieAff =  poke.verifEffetDefense();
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
       
        afficheBordureSiPasDePokemon(compteurPoke);
        System.out.println("");
     
        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 18; j++) 
            {
                System.out.print("〰️");
            }
            System.out.print("\t\t");
        }

        System.out.println("\n\n");
    }

    private static void afficheBordureSiPasDePokemon(int compteur)
    {
        if(compteur != 3)
        {
            for(int k = 0 ; k < 3-compteur ; k++)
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
}
