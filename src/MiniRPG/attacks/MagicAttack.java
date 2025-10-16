package MiniRPG.attacks;

import MiniRPG.characters.Character;

public class MagicAttack implements AttackStrategy {
  @Override
  public void attack(MiniRPG.characters.Character attacker, Character enemy) {
    int damage = 15;
    int selfDamage = 5;

    enemy.takeDamage(damage);
    attacker.takeDamage(selfDamage);

    attacker.notifyObservers(attacker.getName() + " применил магию против " + enemy.getName() +
        " (урон " + damage + "), но сам пострадал на " + selfDamage + "!");
  }
}