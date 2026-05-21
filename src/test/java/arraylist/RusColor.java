package arraylist;

public enum RusColor {
  КРАСНЫЙ("Красный"),
  ОРАНЖЕВЫЙ("Оранжевый"),
  ЖЁЛТЫЙ("Жёлтый"),
  ЗЕЛЁНЫЙ("Зелёный"),
  ГОЛУБОЙ("Голубой"),
  СИНИЙ("Синий"),
  ФИОЛЕТОВЫЙ("Фиолетовый"),
  БЕЛЫЙ("Белый"),
  ЧЁРНЫЙ("Чёрный"),
  РОЗОВЫЙ("Розовый")
  ;

  private final String rusName;

  RusColor(String rusName) {
    this.rusName = rusName;
  }

  public String rus() {
    return rusName;
  }
}
