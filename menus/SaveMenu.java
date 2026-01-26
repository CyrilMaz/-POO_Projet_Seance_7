/*#############################################################################
  # JAVA ARENA - Fichier SaveMenu : permet l'affichage du menu de sauvegarde  #
  #############################################################################*/
package menus;

import models.*;
import utils.SaveManager;
import java.util.Scanner;

public class SaveMenu {
    // constructeur
    public SaveMenu() {
        DisplaySaveMenu();
    }

    // méthode pour afficher le menu de sauvegarde
    public void DisplaySaveMenu() {
        Scanner scanner = MainMenu.scanner;
        System.out.println("");
        System.out.println("=== MENU DE SAUVEGARDE ===");
        System.out.println("1. Nouvelle partie");
        System.out.println("2. Charger une partie existante");
        System.out.println("3. Sauvegarder la partie en cours");
        System.out.println("4. Retour au menu principal");
        System.out.print("Choisissez une option: ");

        int choice = -1;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (Exception ex) {
            System.out.println("Entrée invalide.");
            MainMenu.DisplayMainMenu();
            return;
        }

        switch (choice) {
            // 1. Nouvelle partie
            case 1:
                System.out.println("Démarrage d'une nouvelle partie...");
                Player newPlayer = new Player("Joueur", "Equipe");
                PlayerMenu.setCurrentPlayer(newPlayer);
                // Écrase l'ancienne sauvegarde
                if (SaveManager.saveGame(newPlayer)) {
                    System.out.println("Nouvelle partie créée et sauvegardée.");
                } else {
                    System.out.println("Attention: échec de l'écriture de la sauvegarde.");
                }
                MainMenu.DisplayMainMenu();
                break;

            // 2. Charger une partie existante
            case 2:
                System.out.println("Chargement d'une partie existante...");
                if (!SaveManager.saveExists()) {
                    System.out.println("Aucune sauvegarde trouvée.");
                    MainMenu.DisplayMainMenu();
                    return;
                }
                Player loaded = SaveManager.loadGame();
                if (loaded == null) {
                    System.out.println("Erreur lors du chargement de la sauvegarde.");
                    MainMenu.DisplayMainMenu();
                    return;
                }
                PlayerMenu.setCurrentPlayer(loaded);
                System.out.println("Partie chargée avec succès!");
                System.out.println("Joueur: " + loaded.getName() + " | Équipe: " + loaded.getTeamName() + " | Crédits: " + loaded.getCredits());
                MainMenu.DisplayMainMenu();
                break;

            // 3. Sauvegarder la partie en cours
            case 3:
                System.out.println("Sauvegarde de la partie en cours...");
                Player current = PlayerMenu.getCurrentPlayer();
                if (SaveManager.saveGame(current)) {
                    System.out.println("Partie sauvegardée avec succès!");
                } else {
                    System.out.println("Échec de la sauvegarde.");
                }
                MainMenu.DisplayMainMenu();
                break;

            // 4. Retour au menu principal
            case 4:
                System.out.println("Retour au menu principal...");
                MainMenu.DisplayMainMenu();
                break;

            default:
                System.out.println("Option invalide, veuillez réessayer");
                DisplaySaveMenu();
        }
    }
}

