import java.util.Random;

public class RPG {

    public static void afficherBienvenue() {
        System.out.println("Bienvenue !");
    }

    public static void pause(int millisecondes) {
        try {
            Thread.sleep(millisecondes);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void afficherCombattant(String nomCombattant) {
        System.out.println("Combattant : " + nomCombattant);
    }
    
    public static void afficherCaracteristiques(String nom, int pointsDeVie, int sagesse, int force, int chance, int agilite, int intelligence) {
        System.out.println("\n== Caractéristiques de " + nom + " ==");
        System.out.println("Nom : " + nom);
        System.out.println("Points de vie : " + pointsDeVie);
        System.out.println("Sagesse : " + sagesse);
        System.out.println("Force : " + force);
        System.out.println("Chance : " + chance);
        System.out.println("Agilité : " + agilite);
        System.out.println("Intelligence : " + intelligence);
        System.out.println("=====================================\n");
    }
    
    public static int calculerDommage() {
        Random random = new Random();
        return random.nextInt(51) + 50;
    }

    public static int calculerDommageAvecStats(int force, int agilite) {
        Random random = new Random();
        int baseDommages = force / 2;
        int dommagesSupplementaires = random.nextInt(agilite + 1);
        return baseDommages + dommagesSupplementaires;
    }

    public static boolean determinerPremierAttaquant(int agilite1, int agilite2) {
        Random random = new Random();
        if (agilite1 > agilite2) {
            return random.nextInt(100) < 70;
        } else if (agilite2 > agilite1) {
            return random.nextInt(100) >= 30;
        } else {
            return random.nextBoolean();
        }
    }

    public static void combat(String nom1, int pv1, int force1, int agilite1, String nom2, int pv2, int force2, int agilite2) {
        int pvActuel1 = pv1;
        int pvActuel2 = pv2;
        int tour = 1;

        System.out.println("\n========== DÉBUT DU COMBAT ==========");
        System.out.println(nom1 + " VS " + nom2);
        System.out.println("=====================================\n");
        pause(1000);

        boolean joueur1Commence = determinerPremierAttaquant(agilite1, agilite2);
        System.out.println("🎲 Détermination de l'initiative...");
        pause(800);
        System.out.println("⚡ " + (joueur1Commence ? nom1 : nom2) + " commence le combat !\n");
        pause(1000);

        while (pvActuel1 > 0 && pvActuel2 > 0) {
            System.out.println("--- Tour " + tour + " ---");
            
            if (joueur1Commence) {
                int dommage1 = calculerDommageAvecStats(force1, agilite1);
                pvActuel2 -= dommage1;
                System.out.println(nom1 + " attaque " + nom2 + " et inflige " + dommage1 + " dommages !");
                System.out.println(nom2 + " : " + (pvActuel2 > 0 ? pvActuel2 : 0) + " PV");
                pause(800);

                if (pvActuel2 <= 0) {
                    System.out.println(nom2 + " est mort !");
                    break;
                }

                int dommage2 = calculerDommageAvecStats(force2, agilite2);
                pvActuel1 -= dommage2;
                System.out.println(nom2 + " attaque " + nom1 + " et inflige " + dommage2 + " dommages !");
                System.out.println(nom1 + " : " + (pvActuel1 > 0 ? pvActuel1 : 0) + " PV");
                pause(800);

                if (pvActuel1 <= 0) {
                    System.out.println(nom1 + " est mort !");
                    break;
                }
            } else {
                int dommage2 = calculerDommageAvecStats(force2, agilite2);
                pvActuel1 -= dommage2;
                System.out.println(nom2 + " attaque " + nom1 + " et inflige " + dommage2 + " dommages !");
                System.out.println(nom1 + " : " + (pvActuel1 > 0 ? pvActuel1 : 0) + " PV");
                pause(800);

                if (pvActuel1 <= 0) {
                    System.out.println(nom1 + " est mort !");
                    break;
                }

                int dommage1 = calculerDommageAvecStats(force1, agilite1);
                pvActuel2 -= dommage1;
                System.out.println(nom1 + " attaque " + nom2 + " et inflige " + dommage1 + " dommages !");
                System.out.println(nom2 + " : " + (pvActuel2 > 0 ? pvActuel2 : 0) + " PV");
                pause(800);

                if (pvActuel2 <= 0) {
                    System.out.println(nom2 + " est mort !");
                    break;
                }
            }

            System.out.println();
            tour++;
        }

        System.out.println("\n========== FIN DU COMBAT ==========");
        if (pvActuel1 > 0) {
            System.out.println("🏆 " + nom1 + " remporte le combat !");
        } else {
            System.out.println("🏆 " + nom2 + " remporte le combat !");
        }
        System.out.println("===================================\n");
    }
    
    public static void main(String[] args) {
        afficherBienvenue();
        afficherCombattant("Guerrier");
        pause(500); 
        afficherCombattant("Mage");
        pause(1500);
        afficherCaracteristiques("Iop", 250, 50, 120, 30, 40, 60);
        pause(1500);
        afficherCaracteristiques("Féca", 300, 80, 60, 50, 45, 90);

        System.out.println("--- Test des dommages ---");
        int dommage1 = calculerDommage();
        System.out.println("Dommage infligé : " + dommage1);

        pause(500);
        
        int dommage2 = calculerDommage();
        System.out.println("Dommage infligé : " + dommage2);

        pause(500);

        int dommage3 = calculerDommage();
        System.out.println("Dommage infligé : " + dommage3);

        pause(1500);

        System.out.println("\n--- Test des dommages avec stats ---");
        int dommageIop = calculerDommageAvecStats(120, 40);
        System.out.println("Dommage Iop (Force: 120, Agilité: 40) : " + dommageIop);

        pause(500);

        int dommageFeca = calculerDommageAvecStats(60, 45);
        System.out.println("Dommage Féca (Force: 60, Agilité: 45) : " + dommageFeca);

        pause(2000);

        combat("Iop", 250, 120, 40, "Féca", 300, 60, 45);
    }
}