package Partie.Joueur;

import PokemonData.Pokemon;

public abstract class Joueur {

    public abstract int remplirTerrain();
    public abstract Pokemon getPokeSurTerrain(int num);
    abstract void pokeKO(int num);
    public abstract String getNom();
    public abstract int pioche();
    public abstract void afficherMain();
    public abstract void attaquer(Joueur ennemi);
    public abstract Terrain getTerrain();
    public abstract int getNbrPokeTerrain();
    protected abstract int determinerCible(Pokemon attaquant);
    public abstract boolean mainEstVide();
    public abstract Deck getDeck();
    public abstract Defausse getDefausse();

    public boolean aPerdu()
    {
        return (getNbrPokeTerrain() == 0 && mainEstVide());
    }
}
