import PokemonData.Pokemon;
import PokemonData.Elements.*;
import Partie.*;
import Partie.Joueur.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
  public static void main(String args[]) throws FileNotFoundException {
    System.out.println("Lancement du jeu ...");

    //Pokemon tortipouss = new Pokemon("Tortipouss", 50, 30, new Terre());
    //Pokemon tiplouf = new Pokemon("Tiplouf", 50, 30, new Eau());
    //tortipouss.attaquer(tiplouf);

    //System.out.println(tortipouss);
    //System.out.println(tiplouf + "\n\n");

    Partie partie = new Partie("Samuel");
    partie.lancerPartie();
  }
}
