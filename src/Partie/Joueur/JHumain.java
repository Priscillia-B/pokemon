package Partie.Joueur;

import Affichage.AffichageDescription;
import Partie.Partie;
import PokemonData.Pokemon;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;


/*
Classe d'un joueur contenant ses cartes dans son deck, main, et défausse, avec une gestion de leur initialisation et transfert de l'un à l'autre
@member nom : Pseudonyme du joueur
@member deck : liste de Pokemon dans le deck du joueur (commence à 21)
@member enMain : liste de Pokemon dans la main du joueur, 5 max
@member defausse : liste de Pokemon dans la defausse du joueur (après avoir été mis KO)
 */
public class JHumain extends Joueur {

    public JHumain(String nom, int nbrCartesInit, Partie partie, int numJoueur)
    {
        super(nom, nbrCartesInit, partie, numJoueur);
    }

    @Override
    public int remplirTerrain()
    {
        int nbrPokePoses = 0;
        while(getNbrPokeTerrain() < 3 && !mainEstVide()) {
            try {
                int carteAJouer = choixPokePoser();
                placerPoke(carteAJouer);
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
        Scanner nbr = new Scanner(System.in);

        return nbr.nextInt()-1;
    }

    @Override
    public void pouvoirs(Joueur ennemi) {
        if(!existePouvoirMain() && !existePouvoirTerrain())
        {
            return;
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Souhaitez vous afficher les descriptions de vos pouvoirs ? o/n");
        String reponse = "";
        while(!reponse.equalsIgnoreCase("o") && !reponse.equalsIgnoreCase("oui") && !reponse.equalsIgnoreCase("n") && !reponse.equalsIgnoreCase("non"))
        {
            reponse = sc.nextLine();
        }
        if(reponse.equalsIgnoreCase("o") || reponse.equalsIgnoreCase("oui"))
        {
            AffichageDescription.afficherDescriptionsPouvoirs(this);
        }

        int choix;
        while(existePouvoirTerrain())
        {
            try
            {
                System.out.println("Sélectionnez le numéro du Pokémon sur votre terrain dont vous souhaitez utiliser le pouvoir, 0 si aucun");
                choix = sc.nextInt();
                if(choix == 0)
                {
                    break;
                }
                getPokeSurTerrain(choix - 1).utiliserPouvoir();
                verifierKOTerrain();
            }
            catch (IndexOutOfBoundsException e) {
                System.out.println("Le numéro indiqué n'est pas valide");
            }
            catch (InputMismatchException e) {
                System.out.println("!! Veuillez entrer un nombre !!");
            }
        }
    }

    /**
     * Fonction qui va chercher l'attaquant et la cible dans le Terrain des Joueurs en fonction du numéro, puis lance une attaque
     * Doit aussi récupérer si l'ennemi a été mis KO, et lance la méthode "pokemonKO" si oui
     * @param ennemi : Joueur ennemi qui va se prendre l'attaque
     */
    @Override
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
}