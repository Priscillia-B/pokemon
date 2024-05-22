package Partie.Joueur;

import PokemonData.Pokemon;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


/*
Classe d'un joueur contenant ses cartes dans son deck, main, et défausse, avec une gestion de leur initialisation et transfert de l'un à l'autre
@member nom : Pseudonyme du joueur
@member deck : liste de Pokemon dans le deck du joueur (commence à 21)
@member enMain : liste de Pokemon dans la main du joueur, 5 max
@member defausse : liste de Pokemon dans la defausse du joueur (après avoir été mis KO)
 */
public class JHumain extends Joueur {
    private String m_nom;
    private Deck m_deck;
    private MainJoueur m_enMain;
    private Defausse m_defausse;
    private Terrain m_pokeEnJeu;

    /**
     * Créé un nouveau Joueur avec un pseudo, initialisation de ses Pokémon automatique
     * @param nom : pseudo du joueur
     */
    public JHumain(String nom, int nbrCartesInit)
    {
        m_nom = nom;
        m_deck = new Deck(nbrCartesInit);
        m_enMain = new MainJoueur();
        m_defausse = new Defausse();
        m_pokeEnJeu = new Terrain();
        pioche();
        remplirTerrain();
    }

    /**
     * Fais "piocher" (transfert de Pokémon depuis le deck vers la main) jusqu'à ce qu'il ait 5 cartes en main
     * @return le nombre de cartes piochées (0 si aucune carte)
     */
    @Override
    public int pioche()
    {
        int carte_piochees = 0;
        while(!m_enMain.estPleine() && !m_deck.estVide())
        {
            m_enMain.ajoutCarte(m_deck.pioche());
            carte_piochees++;
        }

        return carte_piochees;
    }

    @Override
    public int remplirTerrain()
    {
        int nbrPokePoses = 0;
        while(m_pokeEnJeu.getNbrPoke() < 3 && !m_enMain.estVide()) {
            try {
                int carteAJouer = choixPokePoser();
                m_pokeEnJeu.ajoutPoke(m_enMain.poseCarte(carteAJouer));
                nbrPokePoses++;
            } catch (java.lang.IndexOutOfBoundsException e) {
                System.out.println("Le numéro indiqué n'est pas valide");
            } catch (java.util.InputMismatchException e) {
                System.out.println("!! Veuillez entrer un nombre !!");
            }
        }
        return nbrPokePoses;
    }

    private int choixPokePoser() throws java.util.InputMismatchException
    {
        System.out.println("Veuillez choisir quel Pokémon jouer avec son numéro :\n");
        afficherMain();
        m_enMain.toString();
        Scanner nbr = new Scanner(System.in);

        return nbr.nextInt()-1;
    }

    /**
     * Fonction qui va chercher l'attaquant et la cible dans le Terrain des Joueurs en fonction du numéro, puis lance une attaque
     * Doit aussi récupérer si l'ennemi a été mis KO, et lance la méthode "pokemonKO" si oui
     * @param ennemi : Joueur ennemi qui va se prendre l'attaque
     */
    public void attaquer(Joueur ennemi)
    {
        Scanner sc = new Scanner(System.in);
        int attaquesEffectuees = 0;
        ArrayList<Pokemon> dejaAttaque = new ArrayList<>();
        while(attaquesEffectuees < getNbrPokeTerrain() && ennemi.getNbrPokeTerrain() > 0) {
            try {
                System.out.println("Veuillez sélectionner le numéro du Pokémon qui va attaquer");
                Pokemon attaquant = getPokeSurTerrain(sc.nextInt() - 1);

                System.out.println("Veuillez sélectionner le numéro du Pokémon à attaquer");
                int numCible = sc.nextInt() - 1;
                
                Pokemon cible = ennemi.getPokeSurTerrain(numCible);

                if(!dejaAttaque.contains(attaquant)) {
                    attaquant.attaquer(cible);
                    attaquesEffectuees++;
                    dejaAttaque.add(attaquant);

                    if(cible.estKO())
                    {
                        ennemi.pokeKO(numCible);
                    }
                }
            }
            catch (java.util.InputMismatchException e) {
                System.out.println("!! Veuillez entrer un nombre !!");
                sc.nextLine();
            }
            catch (java.lang.IndexOutOfBoundsException e) {
                System.out.println("Le numéro indiqué n'est pas valide");
            }
        }
    }

    protected int determinerCible(Pokemon attaquant)
    {
        int avantageCible = -20;
        int vieCible = 1000;
        Pokemon cible;
        int numCible = -1;
        for(int i = 0; i < getNbrPokeTerrain(); i++)
        {
            Pokemon ciblePotentielle = m_pokeEnJeu.getPoke(i);
            int avantagePotentiel = attaquant.avantage(ciblePotentielle);
            Random rnd = new Random();
            if(avantagePotentiel > avantageCible || (avantagePotentiel == avantageCible && ciblePotentielle.getPV() < vieCible))
            {
                cible = ciblePotentielle;
                avantageCible = avantagePotentiel;
                vieCible = ciblePotentielle.getPV();
                numCible = i;
            }
            else if (avantagePotentiel == avantageCible && ciblePotentielle.getPV() == vieCible && rnd.nextBoolean()) {
                cible = ciblePotentielle;
                numCible = i;
            }
        }

        return numCible;
    }

    /**
     * Permet de récupérer un Pokémon sur le terrain du joueur (pour l'attaquer par exemple)
     * @param num
     * @return Pokémon sélectionné
     */
    @Override
    public Pokemon getPokeSurTerrain(int num)
    {
        return m_pokeEnJeu.getPoke(num);
    }

    @Override
    void pokeKO(int num)
    {
        Pokemon poke = m_pokeEnJeu.pokeKO(num);

        m_defausse.ajouterCarte(poke);
        System.out.println("Pokemon envoyé dans la défausse ! ");
    }

    @Override
    public boolean mainEstVide()
    {
        return m_enMain.estVide();
    }

    @Override
    public void afficherMain()
    {
        System.out.println(m_enMain);
    }

    @Override
    public String getNom()
    {
        return m_nom;
    }
    
    @Override
    public Terrain getTerrain()
    {
        return m_pokeEnJeu;
    }

    @Override
    public int getNbrPokeTerrain() {
        return m_pokeEnJeu.getNbrPoke();
    }

    @Override
    public Deck getDeck()
    {
        return m_deck;
    }

    @Override
    public Defausse getDefausse()
    {
        return m_defausse;
    }

    @Override
    public String toString()
    {
        return "Faire les toString des différentes classes d'abord";
        //return "Nom du joueur : " + m_nom + "\n\nDeck : \n" + afficherDeck() + "\n\nEn main : \n" + afficherMain() + "\n\nLa défausse : \n" + afficherDefausse();
    }
}