package Partie.Joueur;

public class JRobot extends Joueur {

    public JRobot(String nom, int nbrCartesInit)
    {

    }

    @Override
    public int remplirTerrain() {
        super.m_pokeEnJeu.ajoutPoke(m_enMain.poseCarte(0));
        nbrPokePoses++;
    }
}
