import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import PokemonData.*;
import PokemonData.Elements.*;
import PokemonData.Pouvoirs.*;

public class PouvoirsTest 
{   
    @Test
    public void test_Pouvoir_Resistance() 
    {   
        Pouvoir Resistance = new Resistance();
        Pokemon attaquant = new Pokemon("Pikachu", 100, 30, new Feu(), Resistance);
        Pokemon cible = new Pokemon("Bulbasaur", 100, 20, new Air(), null);

        Resistance.utiliserPouvoir(, cible, null);
        attaquant.attaquer(cible);
        
        
        assertEquals(70, cible.getPV()); 
    }

     
    @Test
    public void test_Pouvoir_Peur() 
    {   
        Pouvoir Peur = new Peur();

        Pokemon cible = new Pokemon("Pikachu", 150, 30, new Feu(), null);
        Pokemon attaquant = new Pokemon("Bulbasaur", 100, 30, new Feu(), Peur);

        Peur.utiliserPouvoir(, null, attaquant);
        attaquant.attaquer(cible);
        
        assertEquals(130, cible.getPV()); 
    }

    @Test
    public void test_Pouvoir_FerveurGuerriere() 
    {   
        Pouvoir FerveurGuerriere = new FerveurGuerriere();

        Pokemon cible = new Pokemon("Pikachu", 150, 30, new Feu(), null);
        Pokemon attaquant = new Pokemon("Bulbasaur", 100, 30, new Feu(), FerveurGuerriere);

        FerveurGuerriere.utiliserPouvoir(, attaquant, null);
        attaquant.attaquer(cible);
        
        assertEquals(110, cible.getPV()); 
    }
    @Test
    public void test_Pouvoir_SoinTotal() 
    {   
        Pouvoir soinTotal = new SoinTotal();
        Pokemon cible = new Pokemon("Pikachu", 150, 30, new Feu(), soinTotal);
        Pokemon attaquant = new Pokemon("Pikachu", 100, 30, new Feu(), null);

        int pv = cible.getPV();
        attaquant.attaquer(cible);
        soinTotal.utiliserPouvoir(, cible, null);
        
        assertEquals(pv, cible.getPV()); 
    }
    
    
}   
