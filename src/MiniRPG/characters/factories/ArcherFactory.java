package MiniRPG.characters.factories;

import MiniRPG.characters.Archer;
import MiniRPG.characters.Character;

public class ArcherFactory extends CharacterFactory {
  @Override
  public Character createCharacter(String name) {
    return new Archer(name);
  }
}