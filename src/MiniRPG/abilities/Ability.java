package MiniRPG.abilities;

import MiniRPG.characters.Character;

public abstract class Ability {
  protected String name;
  protected String description;
  protected int manaCost;
  protected int cooldown;
  protected int currentCooldown;

  public Ability(String name, String description, int manaCost, int cooldown) {
    this.name = name;
    this.description = description;
    this.manaCost = manaCost;
    this.cooldown = cooldown;
    this.currentCooldown = 0;
  }

  public abstract void use(Character user, Character target);

  public boolean canUse(Character user) {
    if (currentCooldown > 0) {
      user.notifyObservers(name + " перезаряжается! Осталось ходов: " + currentCooldown);
      return false;
    }

    if (user instanceof MiniRPG.characters.Mage) {
      MiniRPG.characters.Mage mage = (MiniRPG.characters.Mage) user;
      if (mage.getMana() < manaCost) {
        user.notifyObservers("Недостаточно маны для " + name + "! Нужно: " + manaCost);
        return false;
      }
    }

    return true;
  }

  protected void startCooldown() {
    currentCooldown = cooldown;
  }

  public void reduceCooldown() {
    if (currentCooldown > 0) {
      currentCooldown--;
    }
  }

  // Геттеры
  public String getName() { return name; }
  public String getDescription() { return description; }
  public int getManaCost() { return manaCost; }
  public int getCooldown() { return cooldown; }
  public int getCurrentCooldown() { return currentCooldown; }
  public boolean isReady() { return currentCooldown == 0; }
}