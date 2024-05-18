package PokemonData.Elements;

/*
Classe représentant l'élément Eau d'un Pokémon gérant ses avantages
*/
public class Eau extends Element{

    /**
     * Permet de récupérer le nom de l'élément contre lequel cet élément à l'avantage
     * @return : Nom de l'élément faible
     */
    @Override
    public String getAvantage() {
        return "Feu";
    }

    @Override
    public String getDesavantage() {
        return "Terre";
    }

    /**
     * Permet de récupérer le nom de cet élément
     * @return : Nom de l'élément
     */
    @Override
    public String toString() {
        return "Eau 💧";
    }
}
