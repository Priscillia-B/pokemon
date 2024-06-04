package Affichage;

import PokemonData.Pokemon;
import PokemonData.Pouvoirs.Pouvoir;
import Partie.Joueur.Joueur;
import Partie.Joueur.MainJoueur;

public class AffichageDescription 
{
    public static void afficherDescriptionsPouvoirs(Joueur joueur) 
    {   
      
        for (int i = 0 ; i < joueur.getNbrPokeTerrain() ; i++) 
        {
            if (joueur.getPokeSurTerrain(i)) 
            {
                System.out.println(poke.getNomPouvoir() + " : " + poke.getDescriptionPouvoir());
            }
        }
        
        for (Pokemon poke : joueur.getPoke().getListePoke()) 
        {
            if (poke.)
            {

                System.out.println(poke.getNomPouvoir() + " : " + poke.getDescriptionPouvoir());
            }
        }
    }
}
