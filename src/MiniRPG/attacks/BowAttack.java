package MiniRPG.attacks;

import MiniRPG.characters.Character;

import java.util.Random;

public class BowAttack implements AttackStrategy {
  private Random random = new Random();

  @Override
  public void attack(MiniRPG.characters.Character attacker, Character enemy) {
    int damage = 8;
    boolean crit = random.nextDouble() < 0.3; // 30% шанс крита

    if (crit) {
      damage *= 2;
      attacker.notifyObservers(attacker.getName() + " сделал критический выстрел по " + enemy.getName() + "!");
    }

    enemy.takeDamage(damage);
    attacker.notifyObservers(attacker.getName() + " выстрелил из лука в " + enemy.getName() + " на " + damage + " урона!");
  }
}