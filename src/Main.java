import java.util.Scanner;

enum ItemType {
  ОРУЖИЕ,
  ЗЕЛЬЕ,
  БРОНЯ
}

class Main {
  public static void main(String[] args) {
    Potion[] potions = new Potion[4];

    potions[0] = new Potion("Зелье силы", 5, 0);
    potions[1] = new Potion("Зелье разума", 0, 5);
    potions[2] = new Potion("Эликсир мудрости", 3, 3);
    potions[3] = new Potion("Зелье яда", -10, -5);

    Hero hero = new Hero(200, 20);
    for (Potion potion : potions) {
      potion.applyPotion(hero);
    }
  }
}

