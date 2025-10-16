package MiniRPG.characters;

import MiniRPG.attacks.BowAttack;

public class Archer extends Character {
  public Archer(String name) {
    super(name, 50, new BowAttack());
  }
}