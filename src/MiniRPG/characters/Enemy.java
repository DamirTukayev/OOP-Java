package MiniRPG.characters;

import MiniRPG.attacks.AttackStrategy;

public abstract class Enemy extends Character {
  protected int level;
  protected int experienceReward;

  public Enemy(String name, int health, AttackStrategy attackStrategy, int level, int experienceReward) {
    super(name, health, attackStrategy);
    this.level = level;
    this.experienceReward = experienceReward;
  }

  public abstract String getEnemyType();

  public int getLevel() {
    return level;
  }

  public int getExperienceReward() {
    return experienceReward;
  }
}