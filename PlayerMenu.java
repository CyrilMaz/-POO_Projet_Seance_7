/*########################################################################
  # JAVA ARENA - Fichier PlayerMenu : permet l'affichage du menu joueur  #
  ########################################################################*/
import java.util.Scanner;
public class PlayerMenu {
    // constructeur
    public PlayerMenu() {
        DisplayPlayerMenu();
    }

    // méthode pour afficher le menu du joueur
    public void DisplayPlayerMenu() {
        Scanner scanner = new Scanner(System.in);
        // boolean BOOL_DisplayPlayerMenu = true; // il n'y a pas besoin de faire une boucle pour l'affichage, puisque chaques actions de tous les menus dirigent vers un autre menu.
        // while (BOOL_DisplayPlayerMenu) {
        System.out.println("");
        System.out.println("=== MENU DU JOUEUR ===");
        System.out.println("1. Attaquer un monstre");
        System.out.println("2. Inventaire");
        System.out.println("3. Retour au menu principal");
        System.out.print("Choisissez une option: ");
        
        int choice = scanner.nextInt();
        
        switch (choice) {
            // 1. Attaquer un monstre
            case 1:
                System.out.println("Attaque d'un monstre...");
                // Logique pour attaquer un monstre
                // BOOL_DisplayPlayerMenu = false;
                break;

            // 2. Inventaire
            case 2:
                System.out.println("Ouverture de l'inventaire...");
                // Logique pour afficher l'inventaire
                // BOOL_DisplayPlayerMenu = false;
                break;

            // 3. Retour au menu principal
            case 3:
                System.out.println("Retour au menu principal...");
                // BOOL_DisplayPlayerMenu = false;
                break;

            default:
                System.out.println("Option invalide, veuillez réessayer");
        }
        scanner.close();
    }
}

    
