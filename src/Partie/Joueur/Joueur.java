package Partie.Joueur;

import PokemonData.Pokemon;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public abstract class Joueur {

    public abstract int remplirTerrain();
    public abstract void attaquer(Joueur ennemi, int numAttaquant, int numCible);
    public abstract Pokemon getPokeSurTerrain(int num);
    abstract void pokeKO(int num);
    public abstract String getNom();
    public abstract int pioche();
    public abstract void afficherMain();

}
