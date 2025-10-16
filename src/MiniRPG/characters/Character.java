package MiniRPG.characters;

import MiniRPG.attacks.AttackStrategy;
import MiniRPG.GameObserver;

import java.util.ArrayList;
import java.util.List;

public abstract class Character {
  protected String name;
  protected int health;
  protected AttackStrategy attackStrategy;
  private List<GameObserver> observers = new ArrayList<>();

  public Character(String name, int health, AttackStrategy attackStrategy) {
    this.name = name;
    this.health = health;
    this.attackStrategy = attackStrategy;
  }

  public String getName() {
    return name;
  }

  public int getHealth() {
    return health;
  }

  public void performAttack(Character enemy) {
    if (isAlive()) {
      attackStrategy.attack(this, enemy);
    } else {
      notifyObservers(name + " мёртв и не может атаковать!");
    }
  }

  public void takeDamage(int damage) {
    health -= damage;
    if (health < 0) health = 0;
    notifyObservers(name + " получил " + damage + " урона. Осталось " + health + " HP.");
  }

  public boolean isAlive() {
    return health > 0;
  }

  public void addObserver(GameObserver observer) {
    observers.add(observer);
  }

  public void notifyObservers(String event) {
    for (GameObserver observer : observers) {
      observer.onEvent(event);
    }
  }
}
