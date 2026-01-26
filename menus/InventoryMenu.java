/*##############################################################################
  # JAVA ARENA - Fichier InventoryMenu : permet l'affichage du menu inventaire #
  ##############################################################################*/
package menus;

import models.*;
import java.util.Map;
import java.util.Scanner;

public class InventoryMenu {
    // Constructeur par défaut : invite à appeler la méthode prenant un Player
    public InventoryMenu() {}

    // Affiche le menu d'inventaire pour un joueur donné. Scanner partagé passé depuis Main.
    public void DisplayInventoryMenu(Player player, Scanner scanner) {
        if (player == null || scanner == null) {
            System.out.println("Erreur: player ou scanner manquant.");
            return;
        }

        System.out.println("");
        System.out.println("=== MENU DE L'INVENTAIRE ===");

        // Affiche l'inventaire
        Map<String,Integer> inv = player.getInventory();
        if (inv.isEmpty()) {
            System.out.println("Inventaire vide.");
            return;
        }

        java.util.List<String> items = new java.util.ArrayList<>(inv.keySet());
        for (int idx = 0; idx < items.size(); idx++) {
            String key = items.get(idx);
            System.out.println((idx + 1) + ". " + key + " x" + inv.get(key));
        }
        int backOption = items.size() + 1;
        System.out.println(backOption + ". Retour au menu du joueur");

        System.out.print("Choisissez un objet: ");
        String line = scanner.nextLine().trim();
        int choiceNum;
        try {
            choiceNum = Integer.parseInt(line);
        } catch (NumberFormatException ex) {
            System.out.println("Entrée invalide.");
            DisplayInventoryMenu(player, scanner);
            return;
        }

        if (choiceNum == backOption) {
            System.out.println("Retour au menu du joueur...");
            MainMenu.DisplayMainMenu();
            return;
        }
        if (choiceNum < 1 || choiceNum > items.size()) {
            System.out.println("Choix invalide.");
            DisplayInventoryMenu(player, scanner);
            return;
        }

        String selectedItem = items.get(choiceNum - 1);
        int available = inv.getOrDefault(selectedItem, 0);
        if (available <= 0) {
            System.out.println("Vous n'avez plus de '" + selectedItem + "'.");
            DisplayInventoryMenu(player, scanner);
            return;
        }

        // montrer l'équipe et demander la cible
        java.util.List<Monsters> team = player.getTeam();
        System.out.println("");
        System.out.println("Sélectionnez un monstre cible (1-" + team.size() + ") : ");
        for (int idx = 0; idx < team.size(); idx++) {
            Monsters m = team.get(idx);
            System.out.println((idx + 1) + ". " + m.getName() + " - HP: " + m.getHp() + "/" + m.getMaxHp());
        }

        int targetBackOption = team.size() + 1;
        System.out.println(targetBackOption + ". Retour");
        System.out.print("Choisissez le numéro du monstre cible: ");
        int rawTarget;
        try {
            rawTarget = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            System.out.println("Index invalide.");
            DisplayInventoryMenu(player, scanner);
            return;
        }

        if (rawTarget == targetBackOption) {
            System.out.println("Retour à l'inventaire...");
            DisplayInventoryMenu(player, scanner);
            return;
        }

        int target = rawTarget - 1;
        if (target < 0 || target >= team.size()) {
            System.out.println("Index de cible invalide.");
            DisplayInventoryMenu(player, scanner);
            return;
        }

        boolean result = player.useItemOnTeam(selectedItem, target);
        if (result) {
            System.out.println("Objet utilisé avec succès. Retour au menu principal...");
            DisplayInventoryMenu(player, scanner);
            return;
        } else {
            System.out.println("Échec de l'utilisation de l'objet.");
            DisplayInventoryMenu(player, scanner);
            return;
        }
    }
}

    
