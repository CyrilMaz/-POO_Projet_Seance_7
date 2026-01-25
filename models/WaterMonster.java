/* WaterMonster: applique les règles élémentaires via polymorphisme */
package models;

public class WaterMonster extends Monsters {
    public WaterMonster(String name, Element element, int maxHp, int attackPower) {
        super(name, element, maxHp, attackPower);
    }

    @Override
    public int damageAgainst(Monsters defender) {
        if (!isAlive()) return 0;
        int base = getAttackPower();
        Monsters.Element def = defender.getElement();
        if (def == Monsters.Element.FEU) return base * 2; // eau > feu
        if (def == Monsters.Element.PLANTE) return (int)Math.round(base * 0.5); // eau < plante
        return base;
    }
}
