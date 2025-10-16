package MiniRPG.attacks;

import MiniRPG.characters.Character;

public class PoisonAttack implements AttackStrategy {
  @Override
  public void attack(MiniRPG.characters.Character attacker, Character enemy) {
    int initialDamage = 5;
    int poisonDamage = 3;

    enemy.takeDamage(initialDamage);
    attacker.notifyObservers(attacker.getName() + " отравил " + enemy.getName() +
        "! Мгновенный урон: " + initialDamage + ", яд наносит " + poisonDamage + " урона.");

    // можно позже добавить таймер или повторный урон
    enemy.takeDamage(poisonDamage);
  }
}