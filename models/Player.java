/*#############################################################################
  # JAVA ARENA - Fichier Player : classe joueur avec équipe, inventaire etc.  #
  #############################################################################*/
package models;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import utils.MonsterNameLoader;

public class Player {
  private String name;           // nom du joueur
  private String teamName;       // nom de l'équipe
  private List<Monsters> team;   // équipe de monstres (taille 3)
  private Inventory inventory; // consommables : Potion, Revive, Capture
  private int credits;           // crédits gagnés

  private static final Random RNG = new Random();

  // Constructeur principal : crée le joueur, une équipe de 3 monstres aléatoires et un inventaire de départ
  public Player(String name, String teamName) {
    this.name = (name == null || name.isEmpty()) ? "Joueur" : name;
    this.teamName = (teamName == null || teamName.isEmpty()) ? "Equipe" : teamName;
    this.team = new ArrayList<>();
    this.inventory = new Inventory();
    this.credits = 0;

    // inventaire de départ
    inventory.addItem("Potion de soin", 3);
    inventory.addItem("Potion de resurrection", 1);
    inventory.addItem("Objet de capture", 2);

    // génération d'une équipe de 3 monstres aléatoires
    for (int i = 0; i < 3; i++) {
      team.add(generateRandomMonster());
    }
  }

  // Générateur simple de monstre aléatoire
  private Monsters generateRandomMonster() {
    Monsters.Element[] elems = Monsters.Element.values();
    Monsters.Element e = elems[RNG.nextInt(elems.length)];
    String mName = MonsterNameLoader.getRandomName(e);
    int maxHp = 20 + RNG.nextInt(31); // 20..50
    int atk = 5 + RNG.nextInt(11);    // 5..15
    switch (e) {
      case FEU:
        return new FireMonster(mName, e, maxHp, atk);
      case EAU:
        return new WaterMonster(mName, e, maxHp, atk);
      case PLANTE:
        return new PlantMonster(mName, e, maxHp, atk);
      default:
        return new Monsters(mName, e, maxHp, atk);
    }
  }

  // Accesseurs
  public String getName() { return name; }
  public String getTeamName() { return teamName; }
  public void setTeamName(String teamName) { 
    this.teamName = (teamName == null || teamName.isEmpty()) ? "Equipe" : teamName; 
  }
  public List<Monsters> getTeam() { return Collections.unmodifiableList(team); }
  public Map<String,Integer> getInventory() { return inventory.getItems(); }
  public int getCredits() { return credits; }

  // Ajoute des items à l'inventaire (utilisé par la boutique)
  public void addItem(String key, int amount) {
    inventory.addItem(key, amount);
  }

  // Gère dynamiquement l'équipe : ajout/suppression de monstres
  public void addMonster(Monsters m) {
    if (m == null) return;
    team.add(m);
  }

  // Supprime et retourne le monstre à l'index donné, ou null si invalide
  public Monsters removeMonster(int index) {
    if (index < 0 || index >= team.size()) return null;
    return team.remove(index);
  }

  // Débite des crédits si possible, retourne true si débité
  public boolean spendCredits(int amount) {
    if (amount <= 0) return false;
    if (credits < amount) return false;
    credits -= amount;
    return true;
  }

  // Ajoute des crédits au joueur (utilisé par le menu admin/debug)
  public void addCredits(int amount) {
    if (amount <= 0) return;
    credits += amount;
  }

  // Utilitaires inventaire
  // consumeItem delegated to Inventory

  // Utiliser un objet de l'inventaire sur un monstre de l'équipe (index 0..2)
  public boolean useItemOnTeam(String item, int teamIndex) {
    if (inventory.getQuantity(item) <= 0) return false;
    if (teamIndex < 0 || teamIndex >= team.size()) return false;
    Monsters m = team.get(teamIndex);

    switch(item) {
      case "Potion de soin":
        if (!m.isAlive()) return false;
          if (m.getHp() >= m.getMaxHp()) return false; // empêche l'utilisation si déjà full HP
        m.heal(20);
        inventory.consumeItem(item);
        return true;
      case "Potion de resurrection":
        if (m.isAlive()) return false;
        // remet la moitié des PV max
        m.heal(m.getMaxHp() / 2);
        inventory.consumeItem(item);
        return true;
      case "Objet de capture":
        // tentative de capture d'un monstre adverse : ici on applique seulement si cible est non vivante??
        // pour l'usage hors combat on autorise la capture si le monstre est faible (<50% HP)
        if (m.getHp() > m.getMaxHp() / 2) return false;
        // capture réussie selon probabilité
        boolean success = RNG.nextDouble() < 0.35; // 35% chance
        if (success) {
          // on considère que capture transforme l'objet en potion (exemple) : ici juste consomme
          inventory.consumeItem(item);
          return true;
        }
        inventory.consumeItem(item);
        return false;
      default:
        return false;
    }
  }

  // Lancer un combat contre un monstre aléatoire (simulé)
  // Retourne true si le joueur gagne (au moins un monstre survive et l'ennemi meurt)
  public boolean fightRandomMonster() {
    Monsters enemy = generateRandomMonster();
    // choix du premier monstre vivant
    int idx = -1;
    for (int i = 0; i < team.size(); i++) if (team.get(i).isAlive()) { idx = i; break; }
    if (idx == -1) return false; // aucun monstre disponible

    Monsters ally = team.get(idx);

    while (ally.isAlive() && enemy.isAlive()) {
      // l'allié attaque (polymorphisme pour le calcul de dégâts selon le type)
      int dmgA = ally.damageAgainst(enemy);
      int dealtA = enemy.takeDamage(dmgA);
      System.out.println(ally.getName() + " inflige " + dealtA + " dégâts à " + enemy.getName() + " (HP: " + enemy.getHp() + "/" + enemy.getMaxHp() + ")");
      if (dmgA > ally.getAttackPower()) System.out.println("Très efficace (x2) !");
      else if (dmgA < ally.getAttackPower()) System.out.println("Effet faible (x0.5)...");
      if (!enemy.isAlive()) break;
      // l'ennemi attaque
      int dmgE = enemy.damageAgainst(ally);
      int dealtE = ally.takeDamage(dmgE);
      System.out.println(enemy.getName() + " inflige " + dealtE + " dégâts à " + ally.getName() + " (HP: " + ally.getHp() + "/" + ally.getMaxHp() + ")");
      if (!ally.isAlive()) {
        // chercher un autre allié vivant
        idx = -1;
        for (int i = 0; i < team.size(); i++) if (team.get(i).isAlive()) { idx = i; break; }
        if (idx == -1) break; // tous morts
        ally = team.get(idx);
      }
    }

    boolean victory = enemy.isAlive() == false;
    if (victory) {
      int reward = 10 + RNG.nextInt(41); // 10..50
      credits += reward;
    }
    return victory;
  }

  // Sauvegarde simple de la progression dans un fichier texte
  public boolean saveToFile(String path) {
    try (FileWriter fw = new FileWriter(path)) {
      fw.write("Player:" + name + "\n");
      fw.write("TeamName:" + teamName + "\n");
      fw.write("Credits:" + credits + "\n");
      fw.write("Inventory:\n");
      for (Map.Entry<String,Integer> e : inventory.getItems().entrySet()) fw.write(e.getKey() + ":" + e.getValue() + "\n");
      fw.write("Team:\n");
      for (Monsters m : team) fw.write(m.toString() + "\n");
      return true;
    } catch (IOException ex) {
      return false;
    }
  }

  // Factory method pour créer un joueur à partir de données chargées (utilisé par SaveManager)
  public static Player createFromLoad(String name, String teamName, int credits, List<Monsters> loadedTeam, Inventory loadedInv) {
    Player p = new Player(name, teamName);
    p.team.clear();
    p.team.addAll(loadedTeam);
    p.inventory = loadedInv;
    p.credits = credits;
    return p;
  }
}
