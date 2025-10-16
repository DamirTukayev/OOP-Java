package MiniRPG;

import MiniRPG.characters.Character;
import MiniRPG.characters.Mage;
import MiniRPG.characters.Necromancer;
import MiniRPG.characters.factories.*;
import MiniRPG.abilities.Ability;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Game {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    GameObserver log = new BattleLog();

    System.out.println("=== Добро пожаловать в консольную RPG! ===");
    System.out.println("Выберите класс персонажа:");
    System.out.println("1. Воин");
    System.out.println("2. Маг");
    System.out.println("3. Лучник");
    System.out.println("4. Ассасин");
    System.out.println("5. Огненный маг");
    System.out.println("6. Некромант");
    System.out.print("> ");

    int choice = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Введите имя вашего героя: ");
    String playerName = scanner.nextLine();

    CharacterFactory factory;
    switch (choice) {
      case 1: factory = new WarriorFactory(); break;
      case 2: factory = new MageFactory(); break;
      case 3: factory = new ArcherFactory(); break;
      case 4: factory = new AssassinFactory(); break;
      case 5: factory = new FireMageFactory(); break;
      case 6: factory = new NecromancerFactory(); break;
      default:
        System.out.println("Неверный выбор, вы стали воином по умолчанию.");
        factory = new WarriorFactory();
    }

    Character player = factory.createCharacter(playerName);
    player.addObserver(log);

    Character enemy = randomEnemy();
    enemy.addObserver(log);

    System.out.println("\nВаш противник — " + enemy.getName() + "!");
    System.out.println("=== Бой начинается! ===\n");

    Random random = new Random();
    int turn = 0;

    while (player.isAlive() && enemy.isAlive()) {
      turn++;
      System.out.println("\n--- Ход " + turn + " ---");

      playerTurn(player, enemy, scanner);

      if (!enemy.isAlive()) {
        break;
      }

      if (player instanceof Necromancer) {
        Necromancer necromancer = (Necromancer) player;

        if (random.nextDouble() < 0.3 && necromancer.getMinionCount() < 2) {
          necromancer.summonMinion();
        }

        if (!enemy.isAlive()) {
          necromancer.soulAbsorption(enemy);
        }
      }

      if (random.nextBoolean()) {
        enemy.performAttack(player);
      } else {
        if (enemy instanceof Mage) {
          Mage enemyMage = (Mage) enemy;
          List<Ability> enemyAbilities = enemyMage.getAbilities();
          if (!enemyAbilities.isEmpty() && random.nextDouble() < 0.4) {
            Ability randomAbility = enemyAbilities.get(random.nextInt(enemyAbilities.size()));
            if (randomAbility.isReady()) {
              enemyMage.useAbility(randomAbility.getName(), player);
            } else {
              enemy.performAttack(player);
            }
          } else {
            enemy.performAttack(player);
          }
        } else {
          enemy.performAttack(player);
        }
      }

      if (player instanceof Mage) {
        ((Mage) player).reduceAllCooldowns();
      }
      if (enemy instanceof Mage) {
        ((Mage) enemy).reduceAllCooldowns();
      }

      System.out.println("\n[Статус] " + player.getName() + ": " + player.getHealth() + " HP" +
          (player instanceof Necromancer ?
              " (миньонов: " + ((Necromancer) player).getMinionCount() + ")" : "") +
          (player instanceof Mage ?
              " (мана: " + ((Mage) player).getMana() + "/" + ((Mage) player).getMaxMana() + ")" : "") +
          " | " + enemy.getName() + ": " + enemy.getHealth() + " HP");
      System.out.println("------------------------------------");

      try {
        Thread.sleep(1500);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    }

    System.out.println("\n=== Бой окончен! ===");
    if (player.isAlive()) {
      System.out.println("🏆 Победил герой " + player.getName() + "!");
    } else {
      System.out.println("💀 Победил враг " + enemy.getName() + "...");
    }

    scanner.close();
  }

  private static Character randomEnemy() {
    Random random = new Random();
    int enemyType = random.nextInt(6);

    switch (enemyType) {
      case 0: return new WarriorFactory().createCharacter("Гоблин-воин");
      case 1: return new MageFactory().createCharacter("Темный маг");
      case 2: return new ArcherFactory().createCharacter("Орк-лучник");
      case 3: return new AssassinFactory().createCharacter("Разбойник");
      case 4: return new FireMageFactory().createCharacter("Пиромант");
      case 5: return new NecromancerFactory().createCharacter("Некромант");
      // case 6: return createBossEnemy(); // Раскомментировать после создания BossEnemyFactory
      // case 7: return createMinionEnemy(new WarriorFactory().createCharacter("Лидер банды"));
      default: return new WarriorFactory().createCharacter("Гоблин");
    }
  }

  // private static Character createBossEnemy() {
  //     String[] bossNames = {"Дракон", "Король демонов", "Древний лич", "Титан"};
  //     Random random = new Random();
  //     String bossName = bossNames[random.nextInt(bossNames.length)];
  //     return new BossEnemyFactory().createCharacter(bossName);
  // }

  // private static Character createMinionEnemy(Character master) {
  //     String[] minionNames = {"Гоблин", "Скелет", "Зомби", "Имп"};
  //     Random random = new Random();
  //     String minionName = minionNames[random.nextInt(minionNames.length)];
  //     return new MinionFactory(master).createCharacter(minionName);
  // }

  private static void playerTurn(Character player, Character enemy, Scanner scanner) {
    if (player instanceof Mage) {
      Mage mage = (Mage) player;
      List<Ability> abilities = mage.getAbilities();

      System.out.println("\n--- Ход " + player.getName() + " ---");
      System.out.println("Выберите действие:");
      System.out.println("1. Обычная атака");

      for (int i = 0; i < abilities.size(); i++) {
        Ability ability = abilities.get(i);
        String cooldownInfo = ability.isReady() ? "" : " [Перезарядка: " + ability.getCurrentCooldown() + "]";
        System.out.println((i + 2) + ". " + ability.getName() +
            " (Мана: " + ability.getManaCost() + ")" + cooldownInfo +
            " - " + ability.getDescription());
      }

      System.out.print("> ");
      int choice = scanner.nextInt();

      if (choice == 1) {
        player.performAttack(enemy);
      } else if (choice >= 2 && choice < abilities.size() + 2) {
        Ability ability = abilities.get(choice - 2);
        mage.useAbility(choice - 2, enemy);
      } else {
        System.out.println("Неверный выбор, используется обычная атака");
        player.performAttack(enemy);
      }
    } else {
      System.out.println("\n--- Ход " + player.getName() + " ---");
      System.out.println("1. Обычная атака");
      System.out.print("> ");
      scanner.nextInt(); // Просто ждем ввода
      player.performAttack(enemy);
    }
  }
}