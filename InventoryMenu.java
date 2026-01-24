/*##############################################################################
  # JAVA ARENA - Fichier InventoryMenu : permet l'affichage du menu inventaire #
  ##############################################################################*/
import java.util.Scanner;
public class InventoryMenu {
    // constructeur
    public InventoryMenu() {
        DisplayInventoryMenu();
    }

    // méthode pour afficher le menu de l'inventaire
    public void DisplayInventoryMenu() {
        Scanner scanner = new Scanner(System.in);
        // boolean BOOL_DisplayInventoryMenu = true; // il n'y a pas besoin de faire une boucle pour l'affichage, puisque chaques actions de tous les menus dirigent vers un autre menu.
        // while (BOOL_DisplayInventoryMenu) {
        System.out.println("");
        System.out.println("=== MENU DE L'INVENTAIRE ===");
        System.out.println("1. Utiliser l'objet 1");
        System.out.println("2. Utiliser l'objet 2");
        System.out.println("3. Utiliser l'objet 3");
        System.out.println("4. Retour au menu du joueur");
        System.out.print("Choisissez une option: ");
        
        int choice = scanner.nextInt();
        
        switch (choice) {
            // 1. utilisation de l'objet 1
            case 1:
                System.out.println("Utilisation de l'objet 1...");
                // Logique pour utiliser l'objet 1
                // BOOL_DisplayInventoryMenu = false;
                break;

            // 2. utilisation de l'objet 2
            case 2:
                System.out.println("Utilisation de l'objet 2...");
                // Logique pour utiliser l'objet 2
                // BOOL_DisplayInventoryMenu = false;
                break;
                
            // 3. utilisation de l'objet 3
            case 3:
                System.out.println("Utilisation de l'objet 3...");
                // BOOL_DisplayInventoryMenu = false;
                break;

            // 4. Retour au menu principal
            case 4:
                System.out.println("Retour au menu du joueur...");
                // BOOL_DisplayInventoryMenu = false;
                break;


            default:
                System.out.println("Option invalide, veuillez réessayer");
        }
        scanner.close();
    }
}

    
