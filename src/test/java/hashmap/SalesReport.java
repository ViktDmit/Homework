package hashmap;

import java.util.EnumMap;
import java.util.Map;
import java.util.Map.Entry;

public class SalesReport {

  private final Map<Product, Integer> salesMap;

  public SalesReport() {
    this.salesMap = new EnumMap<>(Product.class);
  }

  public void addSale(Product product, int amount) {
    if (amount < 0) {
      throw new IllegalArgumentException("Сумма продажи не может быть отрицательной: " + amount);
    }
    salesMap.merge(product, amount, Integer::sum);
  }

  public void subtractSale(Product product, int amount) {
    salesMap.computeIfPresent(product, (k, v) -> {
      if (v - amount < 0) {
        throw new IllegalArgumentException(
            String.format(
                "Недостаточно продаж для возврата по товару '%s': текущая сумма %d, пытаются вычесть %d",
                product.getDisplayName(), v, amount)
        );
      }
      return v - amount;
    });
  }

  public void removeProduct(Product product) {
    salesMap.remove(product);
  }

  @Override
  public String toString() {
    if (salesMap.isEmpty()) {
      return "Отчёт пуст.";
    }
    StringBuilder sb = new StringBuilder("=== Отчёт по продажам ===\n");
    for (Entry<Product, Integer> entry : salesMap.entrySet()) {
      sb.append(entry.getKey())
          .append(" -> ")
          .append(entry.getValue())
          .append(" руб.\n");
    }
    return sb.toString();
  }
}
