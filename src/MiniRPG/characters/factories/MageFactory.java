package MiniRPG.characters.factories;

import MiniRPG.characters.Character;
import MiniRPG.characters.Mage;

public class MageFactory extends CharacterFactory {
  @Override
  public Character createCharacter(String name) {
    return new Mage(name);
  }
}