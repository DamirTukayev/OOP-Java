package MiniRPG.characters.factories;

import MiniRPG.characters.Assassin;
import MiniRPG.characters.Character;

public class AssassinFactory extends CharacterFactory {
  @Override
  public Character createCharacter(String name) {
    return new Assassin(name);
  }
}