    package Partie;

    import Partie.Joueur.JHumain;
    import Partie.Joueur.JRobot;
    import Partie.Joueur.Joueur;
    import Partie.Joueur.Terrain;
    import PokemonData.Pokemon;

    import java.util.Random;

    public class Partie {

        private Joueur m_joueur1;
        private Joueur m_joueur2;
        private final static int NB_POKE_JOUEUR = 21;

        //Démarre une partie entre deux robots
        public Partie()
        {
            m_joueur1 = new JRobot("Bot1", NB_POKE_JOUEUR-1, this, 1);
            m_joueur2 = new JRobot("Bot2", NB_POKE_JOUEUR, this, 2);
            new RecupPartie(this);
        }

        //Démarre une partie entre un robot et un humain
        public Partie(String nomJoueur)
        {
            initHumainContreRobot(nomJoueur);
            new RecupPartie(this);
        }

        //Démarre une partie entre deux humains
        public Partie(String nomJ1, String nomJ2)
        {
            initJoueurs(nomJ1, nomJ2);
            new RecupPartie(this);
        }

        /**
         * Permets de déterminer le premier Joueur, et les initialise avec le nombre de cartes en conséquences
         * @param nomJoueur : Pseudo du joueur humain
         */
        private void initHumainContreRobot(String nomJoueur)
        {
            Random rnd = new Random();
            if(rnd.nextBoolean())
            {
                m_joueur1 = new JHumain(nomJoueur, NB_POKE_JOUEUR-1, this, 1);
                m_joueur2 = new JRobot("Bot", NB_POKE_JOUEUR, this, 2);
            }
            else
            {
                m_joueur1 = new JRobot("Bot", NB_POKE_JOUEUR-1, this, 1);
                m_joueur2 = new JHumain(nomJoueur, NB_POKE_JOUEUR, this, 2);
            }
        }

        private void initJoueurs(String nomJ1, String nomJ2)
        {
            Random rnd = new Random();
            if(rnd.nextBoolean())
            {
                m_joueur1 = new JHumain(nomJ1, NB_POKE_JOUEUR-1, this, 1);
                m_joueur2 = new JHumain(nomJ2, NB_POKE_JOUEUR, this, 2);
            }
            else
            {
                m_joueur1 = new JHumain(nomJ2, NB_POKE_JOUEUR-1, this, 1);
                m_joueur2 = new JHumain(nomJ1, NB_POKE_JOUEUR, this, 2);
            }
        }

        public void lancerPartie()
        {   
            boolean estEnCours = true;
            int tour = 1;
            while(estEnCours)
            {
                System.out.println("\t\t\t\t\t\t\t\tTour " + tour);

                System.out.println("\t\t\t\t\t\t\tC'est au tour de " + m_joueur1.getNom() + "\n");
                m_joueur1.pioche();
                m_joueur1.remplirTerrain();
                m_joueur1.appliquerSoinTerrain();
                afficherPartie(m_joueur1);
                m_joueur1.pouvoirs(m_joueur2);
                m_joueur1.attaquer(m_joueur2);

                if(m_joueur2.aPerdu())
                {
                    annonceGagnant(m_joueur1);
                    break;
                }
                System.out.println("\n");

                System.out.println("\t\t\t\t\t\t\tC'est au tour de " + m_joueur2.getNom() + "\n");
                m_joueur2.pioche();
                m_joueur2.remplirTerrain();
                m_joueur2.appliquerSoinTerrain();
                afficherPartie(m_joueur2);
                m_joueur2.pouvoirs(m_joueur1);
                m_joueur2.attaquer(m_joueur1);

                if(m_joueur1.aPerdu())
                {
                    annonceGagnant(m_joueur2);
                    break;
                }

                System.out.println("\n\n");

                tour++;
                
                if(tour == 100)
                {
                    estEnCours = false;
                }
            }
        }

        private void afficherPartie(Joueur j)
        {
            System.out.println("Pioche  : " + m_joueur1.getNbrDeck() + " pokemons");
            System.out.println("Défausse  : " + m_joueur1.getNbrDefausse() + " pokemons");
            m_joueur1.afficherTerrain();
            System.out.println("\t\t\t\t\t\t\t\t" + m_joueur1.getNom());
            for(int i = 0; i <133; i++ ) System.out.print("▃");
            System.out.println("\n\n\t\t\t\t\t\t\t\t" + m_joueur2.getNom());
            m_joueur2.afficherTerrain();
            System.out.println("Pioche  : " + m_joueur2.getNbrDeck() + " pokemons");
            System.out.println("Défausse  : " + m_joueur2.getNbrDefausse() + " pokemons\n\n");
            j.afficherMain();
        }

        private void annonceGagnant(Joueur gagnant)
        {
            //petite fonction pour afficher la fin de partie et le gagnant
            System.out.println("\n\n\t\t\t\t\t\t\t\tLe gagnant est : " + gagnant.getNom());
        }

        Pokemon getPokeDuJoueur(int numJoueur, int numPoke)
        {
            if(numJoueur == 1)
            {
                return m_joueur1.getPokeSurTerrain(numPoke);
            } else if (numJoueur == 2) {
                return m_joueur2.getPokeSurTerrain(numPoke);
            }
            else
                return null;
        }

        Pokemon getPokeEnnemi(int numJoueur, int numPoke)
        {
            if(numJoueur == 1)
            {
                return m_joueur2.getPokeSurTerrain(numPoke);
            } else if (numJoueur == 2) {
                return m_joueur1.getPokeSurTerrain(numPoke);
            }
            else
                return null;
        }
    }
