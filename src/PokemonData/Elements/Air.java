package PokemonData.Elements;

/*
Classe représentant l'élément Air d'un Pokémon gérant ses avantages
*/
public class Air extends Element{

    /**
     * Permet de récupérer le nom de l'élément contre lequel cet élément à l'avantage
     *
     * @return : Nom de l'élément faible
     */
    @Override
    public Element getAvantage() {
        return new Terre();
    }

    @Override
    public Element getDesavantage() {
        return new Feu();
    }

    /**
     * Permet de récupérer le nom de cet élément
     * @return : Nom de l'élément
     */
    @Override
    public String toString() {
        return "Air 💨";
    }
}
