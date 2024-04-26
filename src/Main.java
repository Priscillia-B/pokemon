import PokemonData.Pokemon;
import PokemonData.Elements.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
  public static void main(String args[]) throws FileNotFoundException {
    System.out.println("Lancement du jeu ...");

    File doc = new File("src/listeNomPoke.txt");
    Scanner lecteur = new Scanner(doc);

    ArrayList<String> nomsPoke = new ArrayList<>();
    while(lecteur.hasNextLine())
    {
      nomsPoke.add(lecteur.nextLine());
    }

    Pokemon tortipouss = new Pokemon("Tortipouss", 50, 30, new Terre());
    Pokemon tiplouf = new Pokemon("Tiplouf", 50, 30, new Eau());
    tortipouss.attaquer(tiplouf);

    System.out.println(tortipouss);
    System.out.println(tiplouf);
    System.out.println(nomsPoke);

  }
}
