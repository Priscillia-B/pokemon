package Affichage;

import PokemonData.Pokemon;
import PokemonData.Pouvoirs.Pouvoir;
import Partie.Joueur.Joueur;
import Partie.Joueur.MainJoueur;
import java.util.ArrayList;

public class AffichageDescription 
{   
    public static void afficherDescriptionsPouvoirs(Joueur joueur) 
    {   
        if(joueur.existePouvoirTerrain())
        {
            System.out.println("\n Pouvoir sur le terrain : \n");

            for (int i = 0 ; i < joueur.getNbrPokeTerrain() ; i++) 
            {
                if (joueur.getPokeSurTerrain(i).possedePouvoir()) 
                {
                    System.out.println(joueur.getPokeSurTerrain(i).getNomPouvoir() + " : " + joueur.getPokeSurTerrain(i).getDescriptionPouvoir());
                }
            }
        }
        
        if(joueur.existePouvoirMain())
        {   
            System.out.println("\n Pouvoir dans la main : \n");
            ArrayList<Pokemon> poke= joueur.getListeEnMainPoke();

            for (int j = 0 ; j < poke.size() ; j++)
            {   
                if (poke.get(j).possedePouvoir())
                {

                    System.out.println(poke.get(j).getNomPouvoir() + " : " + poke.get(j).getDescriptionPouvoir());
                }
            }
        }
        
    }
}
