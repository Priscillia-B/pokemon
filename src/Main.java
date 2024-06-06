import Partie.*;
import java.io.FileNotFoundException;

public class Main
{
  public static void main(String args[]) throws FileNotFoundException {
    System.out.println("Lancement du jeu ...");

    //Pokemon tortipouss = new Pokemon("Tortipouss", 50, 30, new Terre());
    //Pokemon tiplouf = new Pokemon("Tiplouf", 50, 30, new Eau());
    //tortipouss.attaquer(tiplouf);

    //System.out.println(tortipouss);
    //System.out.println(tiplouf + "\n\n");

    Partie partie = new Partie("Thomas");
    partie.lancerPartie();
  }
}
