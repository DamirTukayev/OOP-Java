import java.util.ArrayList;

public class Potion {
  public String name;
  public int valueStrength;
  public int valueIntelligence;

  public Potion(String name, int valueStrength, int valueIntelligence) {
    this.name = name;
    this.valueStrength = valueStrength;
    this.valueIntelligence = valueIntelligence;
  }

  public void applyPotion(Hero hero) {
    hero.setStrength(hero.getStrength() + this.valueStrength);
    hero.setIntelligence(hero.getIntelligence() + this.valueIntelligence);
    System.out.println("Применяем " + this.name + " ...");
    System.out.println("Новые характеристики героя: сила - " + hero.getStrength() + ", интелект - " + hero.getIntelligence());
  }
}
