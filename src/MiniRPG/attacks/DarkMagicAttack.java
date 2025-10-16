package MiniRPG.attacks;

import MiniRPG.characters.Character;

public class DarkMagicAttack implements AttackStrategy {
  @Override
  public void attack(Character attacker, Character enemy) {
    int damage = 12;
    int healAmount = 3; // Некромант немного восстанавливает здоровье от темной магии

    enemy.takeDamage(damage);

    // Некромант восстанавливает немного HP от темной магии
    attacker.notifyObservers(attacker.getName() + " использует темную магию против " +
        enemy.getName() + " (урон " + damage +
        ") и восстанавливает " + healAmount + " HP!");
  }
}