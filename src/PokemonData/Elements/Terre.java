package PokemonData.Elements;

/*
Classe représentant l'élément Terre d'un Pokémon gérant ses avantages
*/
public class Terre extends Element {

    /**
     * Permet de récupérer le nom de l'élément contre lequel cet élément à l'avantage
     *
     * @return : Nom de l'élément faible
     */
    @Override
    public Element getAvantage() {
        return new Eau();
    }

    @Override
    public Element getDesavantage() {
        return new Air();
    }

    /**
     * Permet de récupérer le nom de cet élément
     * @return : Nom de l'élément
     */
    @Override
    public String toString() {
        return "Terre 🌍";
    }
}
