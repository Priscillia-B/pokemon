    package Partie;

    import Partie.Joueur.JHumain;
    import Partie.Joueur.JRobot;
    import Partie.Joueur.Joueur;

    import java.util.Random;
    import java.util.Scanner;

    public class Partie {

        private Joueur m_joueur1;
        private Joueur m_joueur2;

        public Partie()
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Veuillez entrer un nom utilisateur");
            initJoueurs(sc.nextLine(), "Bot");

            m_joueur1.remplirTerrain();
            m_joueur2.remplirTerrain();

            lancerPartie();
        }

        public Partie(String nomJoueur)
        {
            //initJoueurs(nomJoueur, "Bot");
            initRobots();

            lancerPartie();
        }

        /**
         * Permets de déterminer le premier Joueur, et les initialise avec le nombre de cartes en conséquences
         * @param nomPremierJoueur : Pseudo du premier joueur
         * @param nomDeuxiemeJoueur : Pseudo du deuxième joueur, "Bot" si controlé par l'ordinateur
         */
        private void initJoueurs(String nomPremierJoueur, String nomDeuxiemeJoueur)
        {
            Random rnd = new Random();
            if(rnd.nextBoolean())
            {
                m_joueur1 = new JHumain(nomPremierJoueur, 20);
                m_joueur2 = new JRobot(nomDeuxiemeJoueur, 21);
            }
            else
            {
                m_joueur1 = new JRobot(nomDeuxiemeJoueur, 20);
                m_joueur2 = new JHumain(nomPremierJoueur, 21);
            }
        }

        private void initRobots()
        {
            m_joueur1 = new JRobot("Bot1", 20);
            m_joueur2 = new JRobot("Bot2", 21);
        }

        public void lancerPartie()
        {   //C'est pas fini et à corriger aussi ! (pour l'instant ce n'est pas fonctionnel à 100%)
            boolean estEnCours = true;
            int tour = 1;
            while(estEnCours)
            {
                System.out.println("\t\t\t\t\t\t\t\tTour " + tour);

                System.out.println("\t\t\t\t\t\t\tC'est au tour de " + m_joueur1.getNom() + "\n");
                m_joueur1.pioche();
                m_joueur1.remplirTerrain();
                afficherPartie();
                m_joueur1.attaquer(m_joueur2);

                if(m_joueur2.aPerdu())
                {
                    annonceGagnant(m_joueur1);
                    break;
                }

                System.out.println("\t\t\t\t\t\t\tC'est au tour de " + m_joueur2.getNom() + "\n");
                m_joueur2.pioche();
                m_joueur2.remplirTerrain();
                afficherPartie();
                m_joueur2.attaquer(m_joueur1);

                if(m_joueur1.aPerdu())
                {
                    annonceGagnant(m_joueur2);
                    break;
                }

                tour++;
                
                if(tour == 100)
                {
                    estEnCours = false;
                }
            }
        }

        private void afficherPartie()
        {
            System.out.println("Pioche  : " + m_joueur1.getDeck().getNbrDeck() + " pokemons");
            System.out.println("Défausse  : " + m_joueur1.getDefausse().getNbrDefausse() + " pokemons");
            m_joueur1.getTerrain().afficheTerrain();
            System.out.println("\t\t\t\t\t\t\t\t" + m_joueur1.getNom());
            for(int i = 0; i <133; i++ ) System.out.print("▃");
            System.out.println("\n\n\t\t\t\t\t\t\t\t" + m_joueur2.getNom());
            m_joueur2.getTerrain().afficheTerrain();
            System.out.println("Pioche  : " + m_joueur2.getDeck().getNbrDeck() + " pokemons");
            System.out.println("Défausse  : " + m_joueur2.getDefausse().getNbrDefausse() + " pokemons\n\n");
            m_joueur1.afficherMain();
        }

        private void annonceGagnant(Joueur gagnant)
        {
            //petite fonction pour afficher la fin de partie et le gagnant
            System.out.println("\n\n\t\t\t\t\t\t\t\tLe gagnant est : " + gagnant.getNom());
        }
    }
