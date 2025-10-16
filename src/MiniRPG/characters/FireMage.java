package MiniRPG.characters;

import MiniRPG.attacks.FireAttack;

public class FireMage extends Character {
  public FireMage(String name) {
    super(name, 55, new FireAttack());
  }
}