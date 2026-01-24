/*########################################################################################################
# JAVA ARENA - Fichier DisplayMainMenu : permet l'affichage du menu principal ( appellé au démarrage ) #
########################################################################################################*/

import java.util.Scanner;



public class MainMenu {
    static Scanner scanner = new Scanner(System.in);
    
    public static void DisplayMainMenu() {
        
        // boolean BOOL_DisplayMainMenu = true; // il n'y a pas besoin de faire une boucle pour l'affichage, puisque chaques actions de tous les menus dirigent vers un autre menu.
        // while (BOOL_DisplayMainMenu) {
        System.out.println("");
        System.out.println("=== MENU PRINCIPAL ===");
        System.out.println("1. Commencer ou charger une partie existante");
        System.out.println("2. Mon équipe");
        System.out.println("3. Mon joueur");
        System.out.println("4. Boutique");
        System.out.println("5. Quitter");
        System.out.print("Choisissez une option: ");
        
        int choice = scanner.nextInt();
        
        switch (choice) {
            // 1. Commencer ou charger une partie existante
            case 1:
                // appelle de la méthode pour afficher le menu de sauvegarde
                SaveMenu saveMenu = new SaveMenu();
                break;

            // 2. Mon équipe
            case 2:
                // utilise le joueur courant exposé par PlayerMenu
                new MonstersMenu(PlayerMenu.getCurrentPlayer(), scanner);
                break;

            // 3. Mon joueur
            case 3:
                PlayerMenu playerMenu = new PlayerMenu();
                break;

            // 4. Boutique
            case 4:
                StoreMenu storeMenu = new StoreMenu();
                break;

            // 5. Quitter
            case 5:
                System.out.println("Au revoir!");
                // BOOL_DisplayMainMenu = false;
                break;

            default:
                System.out.println("Option invalide, veuillez réessayer");
        }
        scanner.close();
    }
}            
                        