package MiniRPG.abilities;

import MiniRPG.characters.Character;

public class Heal extends Ability {
  private int healAmount;

  public Heal() {
    super("Лечение", "Восстанавливает здоровье цели", 20, 3);
    this.healAmount = 35;
  }

  @Override
  public void use(Character user, Character target) {
    if (!canUse(user)) return;

    // Расход маны
    if (user instanceof MiniRPG.characters.Mage) {
      MiniRPG.characters.Mage mage = (MiniRPG.characters.Mage) user;
      mage.consumeMana(manaCost);
    }

    int oldHealth = target.getHealth();

    // Лечение цели
    if (target instanceof MiniRPG.characters.Mage) {
      MiniRPG.characters.Mage mageTarget = (MiniRPG.characters.Mage) target;
      mageTarget.heal(healAmount);
    }

    int healthRestored = target.getHealth() - oldHealth;

    user.notifyObservers("💚 " + user.getName() + " использует " + name + " на " +
        target.getName() + " и восстанавливает " + healthRestored + " HP!");

    startCooldown();
  }
}