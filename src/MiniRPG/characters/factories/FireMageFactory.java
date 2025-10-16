package MiniRPG.characters.factories;

import MiniRPG.characters.Character;
import MiniRPG.characters.Mage;
import MiniRPG.attacks.FireAttack;

public class FireMageFactory extends CharacterFactory {
  @Override
  public Character createCharacter(String name) {
    return new Mage(name, 50, new FireAttack(), 60); // Огненный маг с больше маной
  }
}