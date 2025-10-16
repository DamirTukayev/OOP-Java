package MiniRPG.characters;

import MiniRPG.attacks.AttackStrategy;

public class BossEnemy extends Enemy {
  private int specialAbilityCooldown;
  private static final int SPECIAL_ABILITY_COOLDOWN_MAX = 3;

  public BossEnemy(String name, int health, AttackStrategy attackStrategy, int level) {
    super(name, health, attackStrategy, level, level * 100);
    this.specialAbilityCooldown = SPECIAL_ABILITY_COOLDOWN_MAX;
  }

  @Override
  public String getEnemyType() {
    return "Босс";
  }

  @Override
  public void performAttack(Character target) {
    specialAbilityCooldown--;

    if (specialAbilityCooldown <= 0) {
      useSpecialAbility(target);
      specialAbilityCooldown = SPECIAL_ABILITY_COOLDOWN_MAX;
    } else {
      super.performAttack(target);
    }
  }

  private void useSpecialAbility(Character target) {
    int damage = 25;
    target.takeDamage(damage);
    notifyObservers("⚡ " + name + " использует специальную атаку на " + damage + " урона!");
  }

  @Override
  public void takeDamage(int damage) {
    // Боссы получают на 20% меньше урона
    int reducedDamage = (int)(damage * 0.8);
    super.takeDamage(reducedDamage);
  }
}
