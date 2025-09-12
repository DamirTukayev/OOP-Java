class Item {
  String name;
  ItemType type;
  int value;
  int weight;

  public Item(String name, ItemType type, int value, int weight) {
    this.name = name;
    this.type = type;
    this.value = value;
    this.weight = weight;
  }

  public boolean isRare() {
    return value > 50 ? true : false;
  }

  public String getName() {
    return name;
  }

  public int getWeight() {
    return weight;
  }

  public int getValue() {
    return value;
  }

  @Override
  public String toString() {
    return name + " (тип: " + type.toString().toLowerCase() +
        ", мощь: " + value +
        ", вес: " + weight + ")";
  }
}