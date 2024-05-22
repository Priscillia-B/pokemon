package PokemonData.Elements;

/*
Classe représentant l'élément Feu d'un Pokémon gérant ses avantages
*/
public class Feu extends Element {

    /**
     * Permet de récupérer le nom de l'élément contre lequel cet élément à l'avantage
     *
     * @return : Nom de l'élément faible
     */
    @Override
    public Element getAvantage() {
        return new Air();
    }

    @Override
    public Element getDesavantage() {
        return new Eau();
    }

    /**
     * Permet de récupérer le nom de cet élément
     * @return : Nom de l'élément
     */
    @Override
    public String toString() {
        return "Feu 🔥";
    }
}
