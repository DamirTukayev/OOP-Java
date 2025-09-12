import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Inventory {
  private ArrayList<Item> items;
  private int weightLimit;

  public Inventory(int weightLimit) {
    this.items = new ArrayList<>();
    this.weightLimit = weightLimit;
  }

  // считаем суммарный вес всех предметов
  public int getCurrentWeight() {
    int total = 0;
    for (Item item : items) {
      total += item.getWeight();
    }
    return total;
  }

  public void addItem(Item item) {
    int newWeight = getCurrentWeight() + item.getWeight();
    if (newWeight <= weightLimit) {
      items.add(item);
      System.out.println("Предмет добавлен! Текущий вес: " + newWeight + "/" + weightLimit);
    } else {
      System.out.println("Нельзя добавить предмет! Превышен лимит веса (" +
          newWeight + "/" + weightLimit + ").");
    }
  }

  public void removeItem(int index) {
    if (index >= 0 && index < items.size()) {
      Item removed = items.remove(index);
      System.out.println("Удалён: " + removed.name +
          ". Текущий вес: " + getCurrentWeight() + "/" + weightLimit);
    } else {
      System.out.println("Неверный индекс!");
    }
  }

  public void showItems(List<Item> list) {
    if (list.isEmpty()) {
      System.out.println("Инвентарь пуст.");
      return;
    }

    final String RESET = "\u001B[0m";
    final String GOLD = "\u001B[33;1m";

    System.out.println("Ваш инвентарь (вес: " + getCurrentWeight() + "/" + weightLimit + "):");
    for (int i = 0; i < list.size(); i++) {
      Item item = list.get(i);
      String displayText = (i + 1) + ". " + item;

      if (item.isRare()) {
        System.out.println(GOLD + displayText + RESET);
      } else {
        System.out.println(displayText);
      }
    }
  }

  public void showItems() {
    showItems(this.items);
  }

  public void searchItem(String name) {
    boolean found = false;
    final String RESET = "\u001B[0m";
    final String GOLD = "\u001B[33;1m";

    for (int i = 0; i < items.size(); i++) {
      Item item = items.get(i);
      if (item.getName().equalsIgnoreCase(name)) {
        String displayText = (i + 1) + ". " + item;
        if (item.isRare()) {
          System.out.println(GOLD + displayText + RESET);
        } else {
          System.out.println(displayText);
        }
        found = true;
      }
    }

    if (!found) {
      System.out.println("Предмет \"" + name + "\" не найден в инвентаре.");
    }
  }

  public int accumulateValue() {
    int total = 0;
    for (Item item : items) {
      total += item.getValue();
    }
    return total;
  }
  public List<Item> getSortedByValue() {
    List<Item> sorted = new ArrayList<>(items);
    sorted.sort(Comparator.comparingInt(Item::getValue).reversed());
    return sorted;
  }

  public List<Item> getSortedByName() {
    List<Item> sorted = new ArrayList<>(items);
    sorted.sort(Comparator.comparing(Item::getName));
    return sorted;
  }
}
