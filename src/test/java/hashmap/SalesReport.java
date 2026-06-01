package hashmap;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class SalesReport {

  private final Map<Product, Integer> salesMap;

  public SalesReport() {
    this.salesMap = new EnumMap<>(Product.class);
  }

  public static SalesReport createWithInitialData() {
    SalesReport report = new SalesReport();
    for (Product p : Product.values()) {
      report.addSale(p, p.getInitialSales());
    }
    return report;
  }

  public void addSale(Product product, int amount) {
    salesMap.merge(product, amount, Integer::sum);
  }

  public void subtractSale(Product product, int amount) {
    salesMap.computeIfPresent(product, (k, v) -> (v - amount >= 0) ? v - amount : v);
  }

  public void removeProduct(Product product) {
    salesMap.remove(product);
  }

  public boolean hasProduct(Product product) {
    return salesMap.containsKey(product);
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
