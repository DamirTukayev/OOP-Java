import java.util.Scanner;

enum ItemType {
  ОРУЖИЕ,
  ЗЕЛЬЕ,
  БРОНЯ
}

class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Inventory inventory = new Inventory(300);

    while (true) {
      System.out.println(
          "1 - Добавить предмет\n" +
              "2 - Показать инвентарь\n" +
              "3 - Удалить предмет\n" +
              "4 - Ценность инвентаря\n" +
              "5 - Поиск предмета по названию\n" +
              "0 - Выйти \n"
      );

      String selectMenu = scanner.nextLine();

      switch (selectMenu) {
        case "1":
          System.out.println("Введите название предмета:");
          String name = scanner.nextLine();

          System.out.println("Выберите тип предмета:");
          for (ItemType t : ItemType.values()) {
            System.out.println("- " + t);
          }
          String typeInput = scanner.nextLine().toUpperCase();
          ItemType type;
          try {
            type = ItemType.valueOf(typeInput);
          } catch (IllegalArgumentException e) {
            System.out.println("Неверный тип! По умолчанию выбран ЗЕЛЬЕ.");
            type = ItemType.ЗЕЛЬЕ;
          }

          System.out.println("Введите мощь предмета:");
          int value = Integer.parseInt(scanner.nextLine());

          System.out.println("Введите вес предмета:");
          int weight = Integer.parseInt(scanner.nextLine());

          Item item = new Item(name, type, value, weight);
          inventory.addItem(item);
          break;

        case "2":
          System.out.println("Введите тип сортировки:");
          System.out.println(
              "1 - Сортировать по ценности\n" +
                  "2 - Сортировать по имени\n" +
                  "3 - Не сортировать\n"
          );

          String selectSort = scanner.nextLine();
          switch (selectSort) {
            case "1":
              inventory.showItems(inventory.getSortedByValue());
              break;
            case "2":
              inventory.showItems(inventory.getSortedByName());
              break;
            case "3":
              inventory.showItems(); // без сортировки
              break;
            default:
              System.out.println("Неверный ввод, показываю без сортировки.");
              inventory.showItems();
          }
          break;

        case "3":
          System.out.println("Введите номер предмета:");
          int index = Integer.parseInt(scanner.nextLine());
          inventory.removeItem(index - 1); // -1, потому что выводим с 1
          break;

        case "4":
          System.out.println("Общая ценность инвентаря:");
          System.out.println(inventory.accumulateValue());
          break;

        case "5":
          System.out.println("Введите название предмета для поиска:");
          String searchName = scanner.nextLine();
          inventory.searchItem(searchName);
          break;

        case "0":
          System.out.println("Выход из программы...");
          scanner.close();
          return;

        default:
          System.out.println("Неверный ввод!");
      }
    }
  }
}

