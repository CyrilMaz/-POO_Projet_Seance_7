/*#######################################################################
  # JAVA ARENA - Fichier StoreMenu : permet l'affichage du menu magasin #
  #######################################################################*/
package menus;

import models.*;
import java.util.Scanner;

public class StoreMenu {
    public StoreMenu(Player player, Scanner scanner) {
        DisplayStoreMenu(player, scanner);
    }

    public void DisplayStoreMenu(Player player, Scanner scanner) {
        if (player == null || scanner == null) {
            System.out.println("Erreur: player ou scanner manquant.");
            return;
        }

        System.out.println("");
        System.out.println("=== MENU DU MAGASIN ===");
        System.out.println("1. Potion de soin (3 crédits)");
        System.out.println("2. Potion de résurrection (10 crédits)");
        System.out.println("3. Objet de capture (1 crédit)");
        System.out.println("4. Retour au menu principal");
        System.out.print("Choisissez une option: ");

        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            System.out.println("Entrée invalide.");
            return;
        }

        String itemKey = null;
        int cost = 0;
        switch (choice) {
            case 1:
                itemKey = "Potion de soin";
                cost = 3;
                break;
            case 2:
                itemKey = "Potion de resurrection";
                cost = 10;
                break;
            case 3:
                itemKey = "Objet de capture";
                cost = 1;
                break;
            case 4:
                System.out.println("Retour au menu principal...");
                MainMenu.DisplayMainMenu();
                return;
            default:
                System.out.println("Option invalide, veuillez réessayer");
                return;
        }

        // Vérifier les crédits et procéder à l'achat
        if (!player.spendCredits(cost)) {
            System.out.println("Crédits insuffisants. Vous avez : " + player.getCredits());
            System.out.println("Retour au menu principal...");
            MainMenu.DisplayMainMenu();
            return;
        }

        // Ajouter l'objet à l'inventaire
        player.addItem(itemKey, 1);
        System.out.println("Achat réussi : " + itemKey + " (coût : " + cost + ")");
        System.out.println("Crédits restants: " + player.getCredits());

        // Retour au menu principal
        MainMenu.DisplayMainMenu();
    }
}

    
