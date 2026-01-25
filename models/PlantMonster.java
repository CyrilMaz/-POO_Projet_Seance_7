/* PlantMonster: applique les règles élémentaires via polymorphisme */
package models;

public class PlantMonster extends Monsters {
    public PlantMonster(String name, Element element, int maxHp, int attackPower) {
        super(name, element, maxHp, attackPower);
    }

    @Override
    public int damageAgainst(Monsters defender) {
        if (!isAlive()) return 0;
        int base = getAttackPower();
        Monsters.Element def = defender.getElement();
        if (def == Monsters.Element.EAU) return base * 2; // plante > eau
        if (def == Monsters.Element.FEU) return (int)Math.round(base * 0.5); // plante < feu
        return base;
    }
}
