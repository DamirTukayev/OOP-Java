package MiniRPG.characters.factories;

import MiniRPG.characters.Character;
import MiniRPG.characters.Necromancer;

public class NecromancerFactory extends CharacterFactory {
  @Override
  public Character createCharacter(String name) {
    return new Necromancer(name);
  }
}