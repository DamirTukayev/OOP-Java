package MiniRPG.characters.factories;

import MiniRPG.characters.Character;
import MiniRPG.characters.Warrior;

public class WarriorFactory extends CharacterFactory {
  @Override
  public Character createCharacter(String name) {
    return new Warrior(name);
  }
}