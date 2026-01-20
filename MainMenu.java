/*########################################################################################################
# JAVA ARENA - Fichier DisplayMainMenu : permet l'affichage du menu principal ( appellé au démarrage ) #
########################################################################################################*/

import java.util.Scanner;



public class MainMenu {
    static Scanner scanner = new Scanner(System.in);
    
    public static void DisplayMainMenu() {
        boolean continueMenu = true;
        while (continueMenu) {
            System.out.println("=== MENU PRINCIPAL ===");
            System.out.println("1. Commencer ou charger une partie existante");
            System.out.println("2. Mon équipe");
            System.out.println("3. Mon joueur");
            System.out.println("4. Boutique");
            System.out.println("5. Quitter");
            System.out.print("Choisissez une option: ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    break;
    
                case 2:
                    break;
    
                case 3:
                    break;
    
                case 4:
                    break;
    
                case 5:
                    System.out.println("Au revoir!");
                    continueMenu = false;
                    break;
    
                default:
                    System.out.println("Option invalide, veuillez réessayer");
            }
        }
        scanner.close();
    }
}
                        
                        