package MiniRPG.characters;

import MiniRPG.attacks.AttackStrategy;
import MiniRPG.abilities.Ability;
import MiniRPG.abilities.Fireball;
import MiniRPG.abilities.Heal;

import java.util.ArrayList;
import java.util.List;

public class Mage extends Character {
  protected int mana;
  protected int maxMana;
  protected List<Ability> abilities;

  // Конструктор для обычного мага
  public Mage(String name) {
    super(name, 45, new MiniRPG.attacks.MagicAttack());
    this.mana = 50;
    this.maxMana = 50;
    this.abilities = new ArrayList<>();
    initializeAbilities();
  }

  // Конструктор с параметрами для наследования
  public Mage(String name, int health, AttackStrategy attackStrategy, int mana) {
    super(name, health, attackStrategy);
    this.mana = mana;
    this.maxMana = mana;
    this.abilities = new ArrayList<>();
    initializeAbilities();
  }

  protected void initializeAbilities() {
    // Базовые способности для всех магов
    abilities.add(new Fireball());
    abilities.add(new Heal());
  }

  public void useAbility(int abilityIndex, Character target) {
    if (abilityIndex >= 0 && abilityIndex < abilities.size()) {
      Ability ability = abilities.get(abilityIndex);
      ability.use(this, target);
    }
  }

  public void useAbility(String abilityName, Character target) {
    for (Ability ability : abilities) {
      if (ability.getName().equals(abilityName)) {
        ability.use(this, target);
        return;
      }
    }
    notifyObservers("Способность " + abilityName + " не найдена!");
  }

  public void addAbility(Ability ability) {
    abilities.add(ability);
  }

  public List<Ability> getAbilities() {
    return new ArrayList<>(abilities);
  }

  public void reduceAllCooldowns() {
    for (Ability ability : abilities) {
      ability.reduceCooldown();
    }
  }

  // Методы для управления маной
  public void consumeMana(int amount) {
    this.mana = Math.max(0, mana - amount);
    notifyObservers("Мана: " + mana + "/" + maxMana);
  }

  public void restoreMana(int amount) {
    this.mana = Math.min(maxMana, mana + amount);
    notifyObservers("Мана: " + mana + "/" + maxMana);
  }

  public void heal(int amount) {
    int oldHealth = this.health;
    this.health = Math.min(getMaxHealth(), health + amount);
    int healed = this.health - oldHealth;
    notifyObservers("Восстановлено " + healed + " HP");
  }

  // Геттеры
  public int getMana() { return mana; }
  public int getMaxMana() { return maxMana; }
  public int getMaxHealth() {
    // Возвращаем базовое максимальное здоровье мага
    return 45;
  }
}