package hashmap;

public enum Product {
  NOTEBOOK("Ноутбук", 150000),
  SMARTPHONE("Смартфон", 50000),
  HEADPHONES("Наушники", 15000),
  KEYBOARD("Клавиатура", 7500),
  MOUSE("Мышь", 5000),
  TAB("Планшет", 18000),
  ROUTER("Роутер", 10000),
  WEIGHER("Весы", 1000);



  private final String displayName;
  private final int initialSales;

  Product(String displayName, int initialSales) {
    this.displayName = displayName;
    this.initialSales = initialSales;
  }

  public String getDisplayName() {
    return displayName;
  }

  public int getInitialSales() {
    return initialSales;
  }

  @Override
  public String toString() {
    return displayName;
  }
}
