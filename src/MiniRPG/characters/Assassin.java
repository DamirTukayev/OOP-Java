package MiniRPG.characters;

import MiniRPG.attacks.PoisonAttack;

public class Assassin extends Character {
  public Assassin(String name) {
    super(name, 40, new PoisonAttack());
  }
}