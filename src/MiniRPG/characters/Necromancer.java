package MiniRPG.characters;

import MiniRPG.attacks.DarkMagicAttack;

import java.util.ArrayList;
import java.util.List;

public class Necromancer extends Mage {
  private List<Character> minions;
  private int maxMinions;

  public Necromancer(String name) {
    // Вызываем конструктор Mage с нужными параметрами
    super(name, 60, new DarkMagicAttack(), 60); // Некромант имеет больше HP и маны
    this.minions = new ArrayList<>();
    this.maxMinions = 2;

    // Добавляем специальные способности для некроманта
    this.abilities.add(new MiniRPG.abilities.CriticalStrike());
  }

  // Специальный метод для призыва миньонов
  public void summonMinion() {
    if (minions.size() < maxMinions) {
      Character minion = new Skeleton("Скелет-слуга " + (minions.size() + 1));
      minions.add(minion);
      notifyObservers(name + " призывает " + minion.getName() + "!");
    } else {
      notifyObservers(name + " не может призвать больше миньонов!");
    }
  }

  // Переопределяем метод атаки - некромант атакует вместе с миньонами
  @Override
  public void performAttack(Character enemy) {
    super.performAttack(enemy);

    // Миньоны также атакуют
    for (Character minion : minions) {
      if (minion.isAlive()) {
        minion.performAttack(enemy);
      }
    }
  }

  // Переопределяем получение урона - миньоны могут принимать урон
  @Override
  public void takeDamage(int damage) {
    if (!minions.isEmpty()) {
      Character minion = minions.get(0);
      notifyObservers(minion.getName() + " защищает " + name + "!");
      minion.takeDamage(damage);

      if (!minion.isAlive()) {
        minions.remove(minion);
        notifyObservers(minion.getName() + " уничтожен!");
      }
    } else {
      super.takeDamage(damage);
    }
  }

  // Метод для поглощения душ
  public void soulAbsorption(Character target) {
    if (!target.isAlive()) {
      int healAmount = 15;
      this.health += healAmount;
      notifyObservers(name + " поглощает душу " + target.getName() +
          " и восстанавливает " + healAmount + " HP!");
    }
  }

  public int getMinionCount() {
    return (int) minions.stream().filter(Character::isAlive).count();
  }

  public boolean hasMinions() {
    return !minions.isEmpty();
  }
}