package PokemonData.Elements;

/*
Classe abstraite d'un élément de Pokémon, duquel découle les classes de chaque élément.
 */
public abstract class Element {
    /**
     * Permet de récupérer le nom de l'élément contre lequel cet élément à l'avantage
     *
     * @return : Nom de l'élément faible
     */
    public abstract Element getAvantage();

    public abstract Element getDesavantage();

    /**
     * Permet de récupérer le nom de cet élément
     * @return : Nom de l'élément
     */
    public abstract String toString();

    public boolean equals(Element autre)
    {
        return (toString().equals(autre.toString()));
    }
}
    