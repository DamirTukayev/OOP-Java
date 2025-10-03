public class Hero {
  private int strength;
  private int intelligence;

  public Hero(int strength, int intelligence) {
    if (strength < 0 || strength > 100) {
      System.out.println("Герой не создан. Введите корректные данные для силы от 0 до 100");
      return;
    }
    if (intelligence < 0 || intelligence > 100) {
      System.out.println("Герой не создан. Введите корректные данные для интелекта от 0 до 100");
      return;
    }
    this.setStrength(strength);
    this.setIntelligence(intelligence);
    System.out.println("Герой создан: сила = " + strength + " интелект = " + intelligence);
  }

  public int getStrength() {
    return strength;
  }

  public int getIntelligence() {
    return intelligence;
  }

  public void setStrength(int strength) {
    if (strength < 0) {
      System.out.println("Герой погиб! Его сила = " + strength);
    }
    this.strength = strength;
  }

  public void setIntelligence(int intelligence) {
    if (intelligence < 0) {
      System.out.println("Герой погиб! Его интелект = " + intelligence);
    }
    this.intelligence = intelligence;
  }
}
