/*#####################################################################################
  # JAVA ARENA - Fichier Monsters : permet la création de monstres avec ses attributs #
  #####################################################################################*/
package models;

public abstract class Monsters {
    public enum Element { FEU, EAU, PLANTE }

    private String name;        // nom du monstre
    private Element element;    // élément : FEU/EAU/PLANTE
    private int hp;             // PV actuels
    private int maxHp;          // PV maximum
    private int attackPower;    // puissance d'attaque


    // Constructeur principal : initialise le monstre avec nom, élément, PV max et puissance d'attaque.
    protected Monsters(String name, Element element, int maxHp, int attackPower) {
        this.name = (name == null || name.isEmpty()) ? "Monstre" : name;
        this.element = (element == null) ? Element.FEU : element;
        this.maxHp = Math.max(1, maxHp);
        this.hp = this.maxHp;
        this.attackPower = Math.max(0, attackPower);
    }

    // Getters (lecture seule pour respecter l'encapsulation)
    public String getName() { return name; }
    public Element getElement() { return element; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getAttackPower() { return attackPower; }


    // Comportements contrôlés
    public boolean isAlive() { return hp > 0; }


    // Applique des dégâts au monstre. Retourne les dégâts effectivement appliqués.
    public int takeDamage(int damage) {
        // si déjà KO, ne peut plus recevoir de dégâts
        if (!isAlive()) return 0;
        int d = Math.max(0, damage);
        int prev = hp;
        hp = Math.max(0, hp - d);
        return prev - hp;
    }


    // Soigne le monstre (ne dépasse pas maxHp).
    public void heal(int amount) {
        if (amount <= 0) return;
        hp = Math.min(maxHp, hp + amount);
    }

    
    // Renvoie la valeur de l'attaque du monstre (KO ne peut pas attaquer).
    public int attack() { return isAlive() ? attackPower : 0; }

    @Override
    public String toString() {
        String status = isAlive() ? "" : " (KO)";
        return String.format("%s [%s]%s (HP: %d/%d, ATK: %d)", name, element, status, hp, maxHp, attackPower);
    }
    /**
     * Calcule les dégâts infligés par cet attaquant sur le défenseur.
     * Par défaut (classe de base) renvoie la puissance d'attaque (sans modificateur).
     * Les sous-classes peuvent redéfinir cette méthode pour appliquer des modificateurs élémentaires.
     */
    public int damageAgainst(Monsters defender) {
        if (!isAlive()) return 0;
        return getAttackPower();
    }
}
