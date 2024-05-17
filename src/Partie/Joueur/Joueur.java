package Partie.Joueur;

import PokemonData.Pokemon;

public abstract class Joueur {

    public abstract int remplirTerrain();
    public abstract void attaquer(Joueur ennemi, int numAttaquant, int numCible);
    public abstract Pokemon getPokeSurTerrain(int num);
    abstract void pokeKO(int num);
}
