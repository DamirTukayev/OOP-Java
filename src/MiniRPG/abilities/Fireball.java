package MiniRPG.abilities;

import MiniRPG.characters.Character;

public class Fireball extends Ability {
  private int baseDamage;

  public Fireball() {
    super("Огненный шар", "Мощная огненная атака, наносящая урон и поджигающая цель", 15, 2);
    this.baseDamage = 25;
  }

  @Override
  public void use(Character user, Character target) {
    if (!canUse(user)) return;

    // Расход маны
    if (user instanceof MiniRPG.characters.Mage) {
      MiniRPG.characters.Mage mage = (MiniRPG.characters.Mage) user;
      mage.consumeMana(manaCost);
    }

    // Основной урон
    int damage = baseDamage + (int)(Math.random() * 10); // 25-35 урона
    target.takeDamage(damage);

    // Эффект горения (дополнительный урон в следующих ходах)
    int burnDamage = 5;
    int burnDuration = 3;

    user.notifyObservers("🔥 " + user.getName() + " использует " + name + "! " +
        target.getName() + " получает " + damage + " урона и начинает гореть!");

    startCooldown();
  }
}