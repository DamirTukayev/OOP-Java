package MiniRPG.characters.factories;

import MiniRPG.characters.Character;
import MiniRPG.characters.Minion;
import MiniRPG.attacks.MeleeAttack;

public class MinionFactory extends CharacterFactory {
  private Character master;

  public MinionFactory(Character master) {
    this.master = master;
  }

  @Override
  public Character createCharacter(String name) {
    return new Minion(name, 30, new MeleeAttack(), 1, master);
  }
}
