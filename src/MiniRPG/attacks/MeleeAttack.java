package MiniRPG.attacks;

import MiniRPG.characters.Character;

public class MeleeAttack implements AttackStrategy {
  private final int damage = 10;

  @Override
  public void attack(MiniRPG.characters.Character attacker, Character enemy) {
    enemy.takeDamage(damage);
    attacker.notifyObservers(attacker.getName() + " ударил мечом " + enemy.getName() + " на " + damage + " урона!");
  }
}