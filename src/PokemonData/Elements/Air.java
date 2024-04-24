package PokemonData.Elements;

public class Air extends Element{

    static final Element AVANTAGE = new Terre();

    @Override
    public Element getAvantage() {
        return AVANTAGE;
    }
}
