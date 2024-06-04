import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import PokemonData.*;
import PokemonData.Elements.*;


public class AttaqueTest 
{
    @Test
    public void test_Attaque_PuissanceSuperieure() {
        Pokemon attaquant = new Pokemon("Pikachu", 100, 30, new Feu(), null);
        Pokemon cible = new Pokemon("Bulbasaur", 100, 20, new Air(), null);

        attaquant.attaquer(cible);

        assertEquals(60, cible.getPV()); 
    }

    @Test
    public void test_Attaque_PuissanceInferieure() {
        Pokemon attaquant = new Pokemon("Charmander", 100, 20, new Feu(), null);
        Pokemon cible = new Pokemon("Squirtle", 100, 30, new Eau(), null);

        attaquant.attaquer(cible);

        assertEquals(90, cible.getPV()); 
    }

    @Test
    public void test_Attaque_EgalitePuissance() {
        Pokemon attaquant = new Pokemon("Blastoise", 100, 25, new Eau(), null);
        Pokemon cible = new Pokemon("Charmeleon", 100, 25, new Air(), null);

        attaquant.attaquer(cible);

        assertEquals(75, cible.getPV()); 
    }

    @Test
    public void test_Attaque_PokemonKO() {
        Pokemon attaquant = new Pokemon("Bulbasaur", 100, 30, new Terre(), null);
        Pokemon cible = new Pokemon("Squirtle", 10, 10, new Eau(), null);

        attaquant.attaquer(cible);

        assertTrue(cible.estKO()); 
    }
}

