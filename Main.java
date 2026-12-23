import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionnaireTaches gestionnaire = new GestionnaireTaches();
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        System.out.println("=== Gestionnaire de Taches (tpnumeriquee) ===");

        while (continuer) {
            System.out.println("\n1. Ajouter une tache");
            System.out.println("2. Afficher les taches");
            System.out.println("3. Marquer une tache comme terminee");
            System.out.println("4. Quitter");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine().trim();

            switch (choix) {
                case "1":
                    System.out.print("Titre : ");
                    String titre = scanner.nextLine().trim();
                    if (!titre.isEmpty()) {
                        gestionnaire.ajouterTache(titre);
                        System.out.println("Tache ajoutee.");
                    } else {
                        System.out.println("Titre vide, rien ajoute.");
                    }
                    break;
                case "2":
                    if (gestionnaire.getListe().isEmpty()) {
                        System.out.println("Aucune tache pour le moment.");
                    } else {
                        for (Tache t : gestionnaire.getListe()) {
                            System.out.println(t);
                        }
                    }
                    break;
                case "3":
                    System.out.print("Numero de la tache : ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        if (gestionnaire.terminerTache(id)) {
                            System.out.println("Tache marquee comme terminee.");
                        } else {
                            System.out.println("Numero introuvable.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Merci d'entrer un chiffre.");
                    }
                    break;
                case "4":
                    continuer = false;
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        }
        scanner.close();
    }
}
