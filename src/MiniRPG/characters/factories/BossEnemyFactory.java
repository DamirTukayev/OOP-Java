package MiniRPG.characters.factories;

import MiniRPG.characters.BossEnemy;
import MiniRPG.characters.Character;
import MiniRPG.attacks.MeleeAttack;

public class BossEnemyFactory extends CharacterFactory {
  @Override
  public Character createCharacter(String name) {
    return new BossEnemy(name, 150, new MeleeAttack(), 5);
  }
}