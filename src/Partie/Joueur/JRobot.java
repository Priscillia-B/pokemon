package Partie.Joueur;

import Partie.Partie;
import PokemonData.Pokemon;

import java.util.Random;

public class JRobot extends Joueur {

    public JRobot(String nom, int nbrCartesInit, Partie partie, int numJoueur)
    {
        super(nom, nbrCartesInit, partie, numJoueur);
    }

    @Override
    public int remplirTerrain() {
        int nbrPokePoses = 0;
        while(getNbrPokeTerrain() < 3 && !mainEstVide()) {
            placerPoke(0);
            nbrPokePoses++;
        }
        return nbrPokePoses;
    }

    @Override
    public void pouvoirs(Joueur ennemi) {
        if(!existePouvoirMain() && !existePouvoirTerrain())
        {
            return;
        }

        for(int i = 0; i < getNbrPokeTerrain(); i++)
        {
            Random rnd = new Random();
            if(getPokeSurTerrain(i).possedePouvoir() && rnd.nextBoolean())
            {
                Pokemon alie = getPokeSurTerrain(rnd.nextInt(getNbrPokeTerrain()));
                Pokemon cible = ennemi.getPokeSurTerrain(rnd.nextInt(ennemi.getNbrPokeTerrain()));

                getPokeSurTerrain(i).utiliserPouvoir(alie, cible);
                verifierKOTerrain();
            }
        }
    }

    @Override
    public void attaquer(Joueur ennemi) {
        for(int i = 0; i < getNbrPokeTerrain(); i++)
        {
            Pokemon attaquant = getPokeSurTerrain(i);
            int numCible = ennemi.determinerCible(attaquant);
            Pokemon cible = ennemi.getPokeSurTerrain(numCible);

            attaquant.attaquer(cible);

            if(cible.estKO())
            {
                ennemi.pokeKO(numCible);
            }

            if(ennemi.getNbrPokeTerrain() == 0)
            {
                break;
            }
        }
    }

    protected int determinerCible(Pokemon attaquant)
    {
        int avantageCible = -20;
        int vieCible = 1000;
        Pokemon cible;
        int numCible = -1;
        for(int i = 0; i < getNbrPokeTerrain(); i++)
        {
            Pokemon ciblePotentielle = getPokeSurTerrain(i);
            int avantagePotentiel = attaquant.avantage(ciblePotentielle);
            Random rnd = new Random();
            if(avantagePotentiel > avantageCible || (avantagePotentiel == avantageCible && ciblePotentielle.getPV() < vieCible))
            {
                cible = ciblePotentielle;
                avantageCible = avantagePotentiel;
                vieCible = ciblePotentielle.getPV();
                numCible = i;
            }
            else if (avantagePotentiel == avantageCible && ciblePotentielle.getPV() == vieCible && rnd.nextBoolean()) {
                cible = ciblePotentielle;
                numCible = i;
            }
        }

        return numCible;
    }
}
