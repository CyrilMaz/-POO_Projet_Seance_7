/*#############################################################################
  # JAVA ARENA - Fichier SaveManager : gère la sauvegarde et le chargement    #
  #              au format CSV (équipe, inventaire, crédits)                  #
  #############################################################################*/
package utils;

import models.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class SaveManager {

  private static final String SAVE_FILE = "savegame.csv";

  // Sauvegarde le joueur au format CSV
  // Format:
  //   PLAYER,name,teamName,credits
  //   INV,itemName,quantity
  //   MON,Type,Name,MaxHp,CurrentHp,Attack
  public static boolean saveGame(Player player) {
    if (player == null) return false;
    try (FileWriter fw = new FileWriter(SAVE_FILE)) {
      // ligne joueur
      fw.write("PLAYER," + player.getName() + "," + player.getTeamName() + "," + player.getCredits() + "\n");
      // lignes inventaire
      for (java.util.Map.Entry<String,Integer> e : player.getInventory().entrySet()) {
        String itemName = e.getKey().replace(',', '_'); // évite les virgules dans le CSV
        fw.write("INV," + itemName + "," + e.getValue() + "\n");
      }
      // lignes monstres
      for (Monsters m : player.getTeam()) {
        String type = m.getClass().getSimpleName(); // FireMonster, WaterMonster, PlantMonster, Monsters
        String mName = m.getName().replace(',', '_');
        fw.write("MON," + type + "," + mName + "," + m.getMaxHp() + "," + m.getHp() + "," + m.getAttackPower() + "\n");
      }
      return true;
    } catch (IOException ex) {
      System.out.println("Erreur lors de la sauvegarde: " + ex.getMessage());
      return false;
    }
  }

  // Charge un joueur depuis le fichier CSV
  public static Player loadGame() {
    File f = new File(SAVE_FILE);
    if (!f.exists()) return null;

    String name = "Joueur";
    String teamName = "Equipe";
    int credits = 0;
    java.util.List<Monsters> loadedTeam = new java.util.ArrayList<>();
    Inventory loadedInv = new Inventory();

    try (BufferedReader br = new BufferedReader(new FileReader(f))) {
      String line;
      while ((line = br.readLine()) != null) {
        String[] parts = line.split(",", 6);
        if (parts.length == 0) continue;

        switch (parts[0]) {
          case "PLAYER":
            if (parts.length >= 4) {
              name = parts[1];
              teamName = parts[2];
              try { credits = Integer.parseInt(parts[3]); } catch (NumberFormatException ex) { credits = 0; }
            }
            break;

          case "INV":
            if (parts.length >= 3) {
              String item = parts[1].replace('_', ','); // restaure les virgules
              int qty = 0;
              try { qty = Integer.parseInt(parts[2]); } catch (NumberFormatException ex) { qty = 0; }
              if (qty > 0) loadedInv.addItem(item, qty);
            }
            break;

          case "MON":
            if (parts.length >= 6) {
              String type = parts[1];
              String mName = parts[2].replace('_', ',');
              int maxHp = 20, curHp = 20, atk = 5;
              try { maxHp = Integer.parseInt(parts[3]); } catch (Exception ex) {}
              try { curHp = Integer.parseInt(parts[4]); } catch (Exception ex) {}
              try { atk = Integer.parseInt(parts[5]); } catch (Exception ex) {}

              // Détermine l'élément à partir du type
              Monsters.Element el;
              Monsters mon;
              switch (type) {
                case "FireMonster":
                  el = Monsters.Element.FEU;
                  mon = new FireMonster(mName, el, maxHp, atk);
                  break;
                case "WaterMonster":
                  el = Monsters.Element.EAU;
                  mon = new WaterMonster(mName, el, maxHp, atk);
                  break;
                case "PlantMonster":
                  el = Monsters.Element.PLANTE;
                  mon = new PlantMonster(mName, el, maxHp, atk);
                  break;
                default:
                  el = Monsters.Element.FEU;
                  mon = new FireMonster(mName, el, maxHp, atk);
              }

              // Ajuste les PV actuels
              if (curHp < mon.getHp()) {
                mon.takeDamage(mon.getHp() - curHp);
              } else if (curHp > mon.getHp()) {
                mon.heal(curHp - mon.getHp());
              }
              loadedTeam.add(mon);
            }
            break;

          default:
            // ignore les lignes inconnues
        }
      }

      // Crée le joueur avec les données chargées
      Player p = Player.createFromLoad(name, teamName, credits, loadedTeam, loadedInv);
      return p;

    } catch (IOException ex) {
      System.out.println("Erreur lors du chargement: " + ex.getMessage());
      return null;
    }
  }

  // Vérifie si une sauvegarde existe
  public static boolean saveExists() {
    return new File(SAVE_FILE).exists();
  }

  // Supprime la sauvegarde existante
  public static boolean deleteSave() {
    File f = new File(SAVE_FILE);
    if (f.exists()) return f.delete();
    return true;
  }
}
