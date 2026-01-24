/*#######################################################################
  # JAVA ARENA - Fichier StoreMenu : permet l'affichage du menu magasin #
  #######################################################################*/
import java.util.Scanner;
public class StoreMenu {
    // constructeur
    public StoreMenu() {
        DisplayStoreMenu();
    }

    // méthode pour afficher le menu du magasin
    public void DisplayStoreMenu() {
        Scanner scanner = new Scanner(System.in);
        // boolean BOOL_DisplayStoreMenu = true; // il n'y a pas besoin de faire une boucle pour l'affichage, puisque chaques actions de tous les menus dirigent vers un autre menu.
        // while (BOOL_DisplayStoreMenu) {
        System.out.println("");
        System.out.println("=== MENU DU MAGASIN ===");
        System.out.println("1. Item 1");
        System.out.println("2. Item 2");
        System.out.println("3. Item 3");
        System.out.println("4. Retour au menu principal");
        System.out.print("Choisissez une option: ");
        
        int choice = scanner.nextInt();
        
        switch (choice) {
            // 1. achat de l'objet 1
            case 1:
                System.out.println("Achat de l'objet 1...");
                // Logique pour acheter l'objet 1
                // BOOL_DisplayStoreMenu = false;
                break;

            // 2. achat de l'objet 2
            case 2:
                System.out.println("Achat de l'objet 2...");
                // Logique pour acheter l'objet 2
                // BOOL_DisplayStoreMenu = false;
                break;
                
            // 3. achat de l'objet 3
            case 3:
                System.out.println("Achat de l'objet 3...");
                // BOOL_DisplayStoreMenu = false;
                break;

            // 4. Retour au menu principal
            case 4:
                System.out.println("Retour au menu principal...");
                // BOOL_DisplayStoreMenu = false;
                break;


            default:
                System.out.println("Option invalide, veuillez réessayer");
        }
        scanner.close();
    }
}

    
