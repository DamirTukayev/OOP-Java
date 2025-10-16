package MiniRPG.attacks;

import MiniRPG.characters.Character;

public interface AttackStrategy {
  void attack(MiniRPG.characters.Character attacker, Character enemy);
}