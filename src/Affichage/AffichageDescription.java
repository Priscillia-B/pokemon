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
        if(joueur.getNbrPokeTerrain() > 0)
        {
            System.out.println("\n Pouvoir sur le terrain : ");

            for (int i = 0 ; i < joueur.getNbrPokeTerrain() ; i++) 
            {
                if (joueur.getPokeSurTerrain(i).possedePouvoir()) 
                {
                    System.out.println(joueur.getPokeSurTerrain(i).getNomPouvoir() + " : " + joueur.getPokeSurTerrain(i).getDescriptionPouvoir());
                }
            }
        }
        
        if()
        {   
            System.out.println("\n Pouvoir dans la main : ");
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
