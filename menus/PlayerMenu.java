/*########################################################################
  # JAVA ARENA - Fichier PlayerMenu : permet l'affichage du menu joueur  #
  ########################################################################*/
package menus;

import models.*;
import java.util.Scanner;

public class PlayerMenu {
    private static Player currentPlayer = null;
    public static Player getCurrentPlayer() {
        if (currentPlayer == null) currentPlayer = new Player("Joueur", "Equipe");
        return currentPlayer;
    }
    public static void setCurrentPlayer(Player p) {
        currentPlayer = p;
    }
    // constructeur
    public PlayerMenu() {
        DisplayPlayerMenu();
    }

    // méthode pour afficher le menu du joueur
    public void DisplayPlayerMenu() {
        Scanner scanner = new Scanner(System.in);
        // joueur courant (créé une seule fois et réutilisé)
        if (currentPlayer == null) currentPlayer = new Player("Joueur", "Equipe");
        Player player = currentPlayer;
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
                // AttackMenu attackMenu = new AttackMenu();
                // Logique pour attaquer un monstre
                // BOOL_DisplayPlayerMenu = false;
                break;

            // 2. Inventaire
            case 2:
                System.out.println("Ouverture de l'inventaire...");
                InventoryMenu inventoryMenu = new InventoryMenu();
                // consommer le saut de ligne laissé par nextInt()
                if (scanner.hasNextLine()) scanner.nextLine();
                inventoryMenu.DisplayInventoryMenu(player, scanner);
                // BOOL_DisplayPlayerMenu = false;
                break;

            // 3. Retour au menu principal
            case 3:
                System.out.println("Retour au menu principal...");
                MainMenu.DisplayMainMenu();
                // BOOL_DisplayPlayerMenu = false;
                break;

            default:
                System.out.println("Option invalide, veuillez réessayer");
        }
        scanner.close();
    }
}

    
