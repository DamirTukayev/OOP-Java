package MiniRPG;

import MiniRPG.characters.Character;
import MiniRPG.characters.factories.*;

public class Main {
  public static void main(String[] args) {
    GameObserver log = new BattleLog();

    CharacterFactory warriorFactory = new WarriorFactory();
    CharacterFactory mageFactory = new MageFactory();
    CharacterFactory archerFactory = new ArcherFactory();
    CharacterFactory assassinFactory = new AssassinFactory();
    CharacterFactory fireMageFactory = new FireMageFactory();

    MiniRPG.characters.Character warrior = warriorFactory.createCharacter("Артас");
    MiniRPG.characters.Character mage = mageFactory.createCharacter("Медив");
    MiniRPG.characters.Character archer = archerFactory.createCharacter("Леголас");
    MiniRPG.characters.Character assassin = assassinFactory.createCharacter("Зератул");
    Character fireMage = fireMageFactory.createCharacter("Каэль");

    warrior.addObserver(log);
    mage.addObserver(log);
    archer.addObserver(log);
    assassin.addObserver(log);
    fireMage.addObserver(log);

    warrior.performAttack(mage);
    mage.performAttack(warrior);
    archer.performAttack(assassin);
    assassin.performAttack(fireMage);
    fireMage.performAttack(archer);
  }
}