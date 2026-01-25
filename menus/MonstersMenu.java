/*#########################################################################
  # JAVA ARENA - Fichier MonstersMenu : affichage et actions sur l'équipe #
  #########################################################################*/
package menus;

import models.*;
import java.util.List;
import java.util.Scanner;

public class MonstersMenu {
    public MonstersMenu(Player player, Scanner scanner) {
        DisplayMonstersMenu(player, scanner);
    }

    public void DisplayMonstersMenu(Player player, Scanner scanner) {
        boolean running = true;

        while (running) {
            System.out.println("");
            System.out.println("=== MENU DES MONSTRES ===");
            List<Monsters> team = player.getTeam();
            for (int i = 0; i < team.size(); i++) {
                Monsters m = team.get(i);
                System.out.println((i + 1) + ". " + m.getName() + " - HP: " + m.getHp() + "/" + m.getMaxHp());
            }
            System.out.println("4. Retour");
            System.out.print("Choisissez une option: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception ex) {
                scanner.nextLine();
                System.out.println("Entrée invalide.");
                continue;
            }

            if (choice >= 1 && choice <= team.size()) {
                Monsters m = team.get(choice - 1);
                System.out.println("--- Détails du monstre ---");
                System.out.println(m.toString());
                System.out.println("(Rien d'autre à faire ici pour l'instant)");
                continue;
            }

            switch (choice) {
                case 4:
                    running = false;
                    System.out.println("Retour au menu principal...");
                    MainMenu.DisplayMainMenu();
                    break;

                default:
                    System.out.println("Option invalide, veuillez réessayer");
            }
        }
    }
}
