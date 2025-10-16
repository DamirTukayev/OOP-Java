package MiniRPG.attacks;

import MiniRPG.characters.Character;

public class FireAttack implements AttackStrategy {
  @Override
  public void attack(Character attacker, Character enemy) {
    int damage = 18;
    int selfDamage = 3; // Меньший самоУрон чем у обычной магии

    enemy.takeDamage(damage);
    attacker.takeDamage(selfDamage);

    attacker.notifyObservers("🔥 " + attacker.getName() + " использует огненную атаку против " +
        enemy.getName() + " (урон " + damage + "), получая " + selfDamage + " урона от жара!");
  }
}