// Minion.java
package MiniRPG.characters;

import MiniRPG.attacks.AttackStrategy;

public class Minion extends Enemy {
  private Character master; // Хозяин миньона

  public Minion(String name, int health, AttackStrategy attackStrategy, int level, Character master) {
    super(name, health, attackStrategy, level, level * 10);
    this.master = master;
  }

  @Override
  public String getEnemyType() {
    return "Миньон";
  }

  @Override
  public void performAttack(Character target) {
    if (master != null && master.isAlive()) {
      super.performAttack(target);
    } else {
      // Если хозяин мертв, миньон теряет волю к бою
      notifyObservers(name + " в панике без хозяина!");
    }
  }

  @Override
  public void takeDamage(int damage) {
    // Миньоны получают на 20% больше урона
    int increasedDamage = (int)(damage * 1.2);
    super.takeDamage(increasedDamage);
  }

  public Character getMaster() {
    return master;
  }
}