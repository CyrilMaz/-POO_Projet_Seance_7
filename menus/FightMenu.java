/*########################################################################
  # JAVA ARENA - Fichier FightMenu : permet le combat contre un monstre  #
  ########################################################################*/
package menus;

import models.*;
import utils.MonsterNameLoader;
import java.util.Scanner;
import java.util.Random;

public class FightMenu {
    private Player player;
    private Scanner scanner;
    private Monsters playerMonster;  // Monstre actif du joueur
    private Monsters enemyMonster;   // Monstre ennemi
    private static final Random RNG = new Random();

    // Constructeur
    public FightMenu(Player player, Scanner scanner) {
        this.player = player;
        this.scanner = scanner;
        initCombat();
        displayFightMenu();
    }

    // Initialiser le combat
    private void initCombat() {
        // Sélectionner le premier monstre vivant du joueur
        for (Monsters m : player.getTeam()) {
            if (m.isAlive()) {
                playerMonster = m;
                break;
            }
        }

        // Générer un monstre ennemi aléatoire
        enemyMonster = generateRandomEnemy();

        System.out.println("");
        System.out.println("Un monstre sauvage apparaît : " + enemyMonster.toString());
        System.out.println("Votre monstre : " + playerMonster.toString());
    }

    // Générer un monstre ennemi aléatoire
    private Monsters generateRandomEnemy() {
        Monsters.Element[] elems = Monsters.Element.values();
        Monsters.Element e = elems[RNG.nextInt(elems.length)];
        String name = MonsterNameLoader.getRandomName(e);
        int maxHp = 30 + RNG.nextInt(41); // 30..70
        int atk = 8 + RNG.nextInt(13);    // 8..20

        switch (e) {
            case FEU:
                return new FireMonster(name, e, maxHp, atk);
            case EAU:
                return new WaterMonster(name, e, maxHp, atk);
            case PLANTE:
                return new PlantMonster(name, e, maxHp, atk);
            default:
                return new Monsters(name, e, maxHp, atk);
        }
    }

    // Méthode pour afficher le menu de combat
    public void displayFightMenu() {
        System.out.println("");
        System.out.println("=== COMBAT ===");
        System.out.println("1. Attaquer un monstre");
        System.out.println("2. Changer de monstre");
        System.out.println("3. Capturer un monstre");
        System.out.print("Choisissez une option: ");
        
        int choice = scanner.nextInt();
        if (scanner.hasNextLine()) scanner.nextLine();
        
        switch (choice) {
            case 1:
                attack();
                break;
            case 2:
                changeMonster();
                break;
            case 3:
                capture();
                break;
            default:
                System.out.println("Option invalide, veuillez réessayer");
                displayFightMenu();
        }
    }

    // Méthode pour changer de monstre
    private void changeMonster() {
        System.out.println("");
        System.out.println("=== CHANGER DE MONSTRE ===");
        
        java.util.List<Monsters> team = player.getTeam();
        for (int i = 0; i < team.size(); i++) {
            Monsters m = team.get(i);
            String status = m.isAlive() ? "" : " (KO)";
            String current = (m == playerMonster) ? " [ACTUEL]" : "";
            System.out.println((i + 1) + ". " + m.getName() + " [" + m.getElement() + "] - HP: " + m.getHp() + "/" + m.getMaxHp() + " - ATK: " + m.getAttackPower() + status + current);
        }
        System.out.println((team.size() + 1) + ". Retour au combat");
        System.out.print("Choisissez un monstre: ");

        int choice = scanner.nextInt();
        if (scanner.hasNextLine()) scanner.nextLine();

        // Retour au combat
        if (choice == team.size() + 1) {
            displayFightMenu();
            return;
        }

        // Sélection d'un monstre
        if (choice >= 1 && choice <= team.size()) {
            Monsters selected = team.get(choice - 1);
            
            if (selected == playerMonster) {
                System.out.println("Ce monstre est déjà actif !");
                changeMonster();
                return;
            }
            
            if (!selected.isAlive()) {
                System.out.println("Ce monstre est KO et ne peut pas combattre !");
                changeMonster();
                return;
            }

            playerMonster = selected;
            System.out.println(playerMonster.getName() + " entre en combat !");
            System.out.println("");
            displayFightMenu();
        } else {
            System.out.println("Option invalide !");
            changeMonster();
        }
    }

    // Méthode pour capturer un monstre
    private void capture() {
        if (enemyMonster == null) {
            System.out.println("Aucun monstre à capturer !");
            return;
        }

        // Vérifier si le joueur a un objet de capture
        Integer captureItems = player.getInventory().get("Objet de capture");
        if (captureItems == null || captureItems <= 0) {
            System.out.println("Vous n'avez pas d'objet de capture !");
            System.out.println("");
            displayFightMenu();
            return;
        }

        System.out.println("");
        System.out.println("--- Tentative de capture ---");

        // Calculer le pourcentage de PV actuels
        double hpPercent = (double) enemyMonster.getHp() / enemyMonster.getMaxHp() * 100;

        // Consommer l'objet de capture
        player.getInventory().put("Objet de capture", captureItems - 1);
        System.out.println("Vous utilisez un Objet de capture. (Restant: " + (captureItems - 1) + ")");

        if (hpPercent > 30) {
            System.out.println("Échec ! " + enemyMonster.getName() + " a encore " + String.format("%.0f", hpPercent) + "% de ses PV.");
            System.out.println("Affaiblissez-le en dessous de 30% pour le capturer !");
            System.out.println("");
            displayFightMenu();
        } else {
            // Capture réussie
            player.addMonster(enemyMonster);
            System.out.println("Capture réussie ! " + enemyMonster.getName() + " rejoint votre équipe !");
            System.out.println("Votre équipe compte maintenant " + player.getTeam().size() + " monstre(s).");
            endCombat();
        }
    }

    // Méthode de fin de combat
    private void endCombat() {
        player.addCredits(15);
        System.out.println("");
        System.out.println("Vous gagnez 15 crédits ! (Total: " + player.getCredits() + ")");
        System.out.println("Retour au menu principal...");
        MainMenu.DisplayMainMenu();
    }

    // Méthode pour l'attaque tour par tour
    private void attack() {
        if (playerMonster == null || enemyMonster == null) {
            System.out.println("Aucun combat en cours !");
            return;
        }

        // Tour du joueur
        System.out.println("");
        System.out.println("--- Tour du joueur ---");
        int playerDamage = playerMonster.damageAgainst(enemyMonster);
        enemyMonster.takeDamage(playerDamage);
        System.out.println(playerMonster.getName() + " attaque " + enemyMonster.getName() + " et inflige " + playerDamage + " dégâts !");
        System.out.println(enemyMonster.getName() + " : " + enemyMonster.getHp() + "/" + enemyMonster.getMaxHp() + " HP");

        // Vérifier si l'ennemi est KO
        if (!enemyMonster.isAlive()) {
            System.out.println("");
            System.out.println(enemyMonster.getName() + " est KO ! Victoire !");
            endCombat();
            return;
        }

        // Tour de l'ennemi
        System.out.println("");
        System.out.println("--- Tour de l'ennemi ---");
        int enemyDamage = enemyMonster.damageAgainst(playerMonster);
        playerMonster.takeDamage(enemyDamage);
        System.out.println(enemyMonster.getName() + " attaque " + playerMonster.getName() + " et inflige " + enemyDamage + " dégâts !");
        System.out.println(playerMonster.getName() + " : " + playerMonster.getHp() + "/" + playerMonster.getMaxHp() + " HP");

        // Vérifier si le monstre du joueur est KO
        if (!playerMonster.isAlive()) {
            System.out.println("");
            System.out.println(playerMonster.getName() + " est KO !");
            
            // Vérifier s'il reste des monstres vivants (autres que le monstre actuel)
            boolean hasAliveMonster = false;
            for (Monsters m : player.getTeam()) {
                if (m != playerMonster && m.isAlive()) {
                    hasAliveMonster = true;
                }
            }
            
            if (hasAliveMonster) {
                System.out.println("Vous devez choisir un autre monstre !");
                forceChangeMonster();
                return;
            } else {
                System.out.println("Tous vos monstres sont KO ! Défaite...");
                System.out.println("Retour au menu principal...");
                MainMenu.DisplayMainMenu();
                return;
            }
        }

        // Continuer le combat
        System.out.println("");
        displayFightMenu();
    }

    // Méthode pour forcer le changement de monstre (pas de retour possible)
    private void forceChangeMonster() {
        System.out.println("");
        System.out.println("=== CHOISIR UN MONSTRE ===");
        
        java.util.List<Monsters> team = player.getTeam();
        int index = 1;
        for (int i = 0; i < team.size(); i++) {
            Monsters m = team.get(i);
            if (m.isAlive()) {
                System.out.println(index + ". " + m.getName() + " [" + m.getElement() + "] - HP: " + m.getHp() + "/" + m.getMaxHp() + " - ATK: " + m.getAttackPower());
                index++;
            }
        }
        System.out.print("Choisissez un monstre: ");

        int choice = scanner.nextInt();
        if (scanner.hasNextLine()) scanner.nextLine();

        // Trouver le monstre correspondant au choix
        int count = 0;
        for (Monsters m : team) {
            if (m.isAlive()) {
                count++;
                if (count == choice) {
                    playerMonster = m;
                    System.out.println(playerMonster.getName() + " entre en combat !");
                    System.out.println("");
                    displayFightMenu();
                    return;
                }
            }
        }

        System.out.println("Option invalide !");
        forceChangeMonster();
    }
}
