package MiniRPG.abilities;

import MiniRPG.characters.Character;

public class CriticalStrike extends Ability {
  private double criticalChance;
  private double criticalMultiplier;

  public CriticalStrike() {
    super("Критический удар", "Шанс нанести критический урон", 10, 1);
    this.criticalChance = 0.3; // 30% шанс
    this.criticalMultiplier = 2.5; // 2.5x урон
  }

  @Override
  public void use(Character user, Character target) {
    if (!canUse(user)) return;

    // Расход маны
    if (user instanceof MiniRPG.characters.Mage) {
      MiniRPG.characters.Mage mage = (MiniRPG.characters.Mage) user;
      mage.consumeMana(manaCost);
    }

    int baseDamage = 15;
    boolean isCritical = Math.random() < criticalChance;

    int finalDamage = isCritical ?
        (int)(baseDamage * criticalMultiplier) : baseDamage;

    target.takeDamage(finalDamage);

    if (isCritical) {
      user.notifyObservers("💥 КРИТИЧЕСКИЙ УДАР! " + user.getName() + " использует " +
          name + " и наносит " + finalDamage + " урона!");
    } else {
      user.notifyObservers(user.getName() + " использует " + name +
          " и наносит " + finalDamage + " урона.");
    }

    startCooldown();
  }
}