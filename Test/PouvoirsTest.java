import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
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

        Resistance.utiliserPouvoir(cible, cible, null);
        attaquant.attaquer(cible);
        
        assertEquals(70, cible.getPV()); 
    }

     
    @Test
    public void test_Pouvoir_Peur() 
    {   
        Pouvoir Peur = new Peur();

        Pokemon cible = new Pokemon("Pikachu", 150, 30, new Feu(), null);
        Pokemon attaquant = new Pokemon("Bulbasaur", 100, 30, new Feu(), Peur);

        Peur.utiliserPouvoir(cible, null, attaquant);
        attaquant.attaquer(cible);
        
        assertEquals(130, cible.getPV()); 
    }

    @Test
    public void test_Pouvoir_FerveurGuerriere() 
    {   
        Pouvoir FerveurGuerriere = new FerveurGuerriere();

        Pokemon cible = new Pokemon("Pikachu", 150, 30, new Feu(), null);
        Pokemon attaquant = new Pokemon("Bulbasaur", 100, 30, new Feu(), FerveurGuerriere);

        FerveurGuerriere.utiliserPouvoir(attaquant, attaquant, null);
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
        soinTotal.utiliserPouvoir(cible, cible, null);
        
        assertEquals(pv, cible.getPV()); 
    }

    @Test
    public void test_Pouvoir_Empoisonnement()
    {
        Pouvoir empoisonnement = new Empoisonnement();
        Pokemon cible = new Pokemon("Pikachu", 150, 30, new Feu(),null );
        Pokemon attaquant = new Pokemon("Pikachu", 100, 30, new Feu(),empoisonnement);

        attaquant.attaquer(cible);
        empoisonnement.utiliserPouvoir(attaquant, null, cible);
        cible.appliquerSoinPassif();
        
        assertEquals(110, cible.getPV()); 
    }
    @Test
    public void test_Pouvoir_Kamikaze()
    {
        Pouvoir kamikaze = new Kamikaze();
        Pokemon cible = new Pokemon("Pikachu", 150, 30, new Feu(), null);
        Pokemon attaquant = new Pokemon("Pikachu", 100, 30, new Feu(), kamikaze);

        
        kamikaze.utiliserPouvoir(attaquant, attaquant, cible);
        
        assertEquals(true, cible.estKO()); 
        assertEquals(true, attaquant.estKO());
    }

    @Test
    public void test_Pouvoir_Usurpation()
    {
        Pouvoir usurpation = new Usurpation();
        Pokemon cible = new Pokemon("Pikachu", 150, 30, new Feu(), new Kamikaze());
        Pokemon attaquant = new Pokemon("Pikachu", 100, 30, new Feu(), usurpation);

        String nomPouvoirCibleAvant = cible.getNomPouvoir();
        usurpation.utiliserPouvoir(attaquant, attaquant, cible);
     
       assertEquals(nomPouvoirCibleAvant, attaquant.getNomPouvoir());
       assertEquals(false, cible.possedePouvoir());
        
    }
    

    @Test
    public void test_Pouvoir_SoinPermanent()
    {   
        Pouvoir soinPermanent = new SoinPermanent();
        Pokemon cible = new Pokemon("Pikachu", 150, 30, new Feu(), soinPermanent);
        Pokemon attaquant = new Pokemon("Pikachu", 100, 30, new Feu(), null);

        attaquant.attaquer(cible);
        soinPermanent.utiliserPouvoir(cible, cible, null);
        cible.appliquerSoinPassif();
        
        assertEquals(130, cible.getPV()); 
    }
    
    
    
}   
