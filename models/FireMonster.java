/* FireMonster: applique les règles élémentaires via polymorphisme */
package models;

public class FireMonster extends Monsters {
    public FireMonster(String name, Element element, int maxHp, int attackPower) {
        super(name, element, maxHp, attackPower);
    }

    @Override
    public int damageAgainst(Monsters defender) {
        if (!isAlive()) return 0;
        int base = getAttackPower();
        Monsters.Element def = defender.getElement();
        if (def == Monsters.Element.PLANTE) return base * 2; // feu > plante
        return base;
    }
}
