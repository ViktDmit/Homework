package arraylist;

public enum RusColor {
  RED("Красный"),
  ORANGE("Оранжевый"),
  YELLOW("Жёлтый"),
  GREEN("Зелёный"),
  CYAN("Голубой"),
  BLUE("Синий"),
  VIOLET("Фиолетовый"),
  WHITE("Белый"),
  BLACK("Чёрный"),
  PINK("Розовый");

  private final String rusName;

  RusColor(String rusName) {
    this.rusName = rusName;
  }

  public String getRus() {
    return rusName;

  }

  @Override
  public String toString() {
    return rusName;
  }
}
