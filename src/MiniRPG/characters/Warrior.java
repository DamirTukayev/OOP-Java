package MiniRPG.characters;

import MiniRPG.attacks.MeleeAttack;

public class Warrior extends Character {
  public Warrior(String name) {
    super(name, 60, new MeleeAttack());
  }
}