/*#############################################################################
  # JAVA ARENA - Fichier SaveMenu : permet l'affichage du menu de sauvegarde  #
  #############################################################################*/
import java.util.Scanner;
public class SaveMenu {
    // constructeur
    public SaveMenu() {
        DisplaySaveMenu();
    }

    // méthode pour afficher le menu de sauvegarde
    public void DisplaySaveMenu() {
        Scanner scanner = new Scanner(System.in);
        // boolean BOOL_DisplaySaveMenu = true; // il n'y a pas besoin de faire une boucle pour l'affichage, puisque chaques actions de tous les menus dirigent vers un autre menu.
        // while (BOOL_DisplaySaveMenu) {
        System.out.println("");
        System.out.println("=== MENU DE SAUVEGARDE ===");
        System.out.println("1. Nouvelle partie");
        System.out.println("2. Charger une partie existante");
        System.out.println("3. Retour au menu principal");
        System.out.print("Choisissez une option: ");
        
        int choice = scanner.nextInt();
        
        switch (choice) {
            // 1. Nouvelle partie
            case 1:
                System.out.println("Démarrage d'une nouvelle partie...");
                // Logique pour démarrer une nouvelle partie
                // BOOL_DisplaySaveMenu = false;
                break;

            // 2. Charger une partie existante
            case 2:
                System.out.println("Chargement d'une partie existante...");
                // Logique pour charger une partie
                // BOOL_DisplaySaveMenu = false;
                break;

            // 3. Retour au menu principal
            case 3:
                System.out.println("Retour au menu principal...");
                // BOOL_DisplaySaveMenu = false;
                break;

            default:
                System.out.println("Option invalide, veuillez réessayer");
        }
        scanner.close();
    }
}

    
