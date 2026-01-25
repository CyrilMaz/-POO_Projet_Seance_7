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
        // consommer le saut de ligne restant pour les menus suivants
        if (scanner.hasNextLine()) scanner.nextLine();
        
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
                // ouvrir la boutique pour le joueur courant
                new StoreMenu(PlayerMenu.getCurrentPlayer(), scanner);
                break;

            // 5. Quitter
            case 5:
                System.out.println("Au revoir!");
                // BOOL_DisplayMainMenu = false;
                break;


            /*########################################################
              # JAVA ARENA - Fichier MainMenu : ACTION ADMIN / DEBUG #
              ########################################################*/
            
            case 99:
                System.out.println("");
                System.out.println("=== MENU ADMIN / DEBUG ===");
                System.out.println("1. Ajouter 50 crédits au joueur");
                System.out.println("2. Ajouter une potion de soin à l'inventaire");
                System.out.println("3. Soigner toute l'équipe");
                System.out.print("Choisissez une option: ");
                
                int adminChoice = scanner.nextInt();
                if (scanner.hasNextLine()) scanner.nextLine();
                Player adminPlayer = PlayerMenu.getCurrentPlayer();
                
                switch (adminChoice) {
                    case 1:
                        adminPlayer.addCredits(50);
                        System.out.println("50 crédits ajoutés. Total crédits: " + adminPlayer.getCredits());
                        MainMenu.DisplayMainMenu();
                        break;
                    case 2:
                        adminPlayer.addItem("Potion de soin", 1);
                        System.out.println("Potion de soin ajoutée à l'inventaire.");
                        MainMenu.DisplayMainMenu();
                        break;
                    case 3:
                        for (Monsters m : adminPlayer.getTeam()) {
                            m.heal(m.getMaxHp());
                        }
                        System.out.println("Toute l'équipe a été soignée.");
                        MainMenu.DisplayMainMenu();
                        break;
                    default:
                        System.out.println("Option invalide, veuillez réessayer");
                        MainMenu.DisplayMainMenu();
                }
                break;
            
            default:
                System.out.println("Option invalide, veuillez réessayer");
                MainMenu.DisplayMainMenu();
        }
        scanner.close();
    }
}            
                        