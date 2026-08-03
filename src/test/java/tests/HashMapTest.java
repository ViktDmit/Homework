package tests;

import hashmap.Product;
import hashmap.SalesReport;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Отчет продаж магазина (вставьте данный текст себе IDEA) над методом<p> 1. Создайте
 * HashMap<String, Integer> и добавьте туда список товаров и сумму продаж<p> 2. Вбейте в idea - iter
 * выберите что предложит idea (итерацию по созданному выше HashMap в методе где вы вбили iter).
 * Вывести в консоль результат по каждому товару в терминал<p> 3. Добавьте по названию из map новую
 * позицию<p> 4. Модифицируйте по названию из map существующую позицию (прибавление вычитание)<p> 5.
 * Удалите по названию из map позицию<p> 6. Изучите метод Map containsKey("тут ваше значение")
 * почитайте что он возвращает, подумайте где может понадобиться и добавьте<p> *7. Задача на
 * рефакторинг кода. Вынесите всё взаимодействие с этим map в класс SalesReport <p> Создайте методы
 * в классе SalesReport, которые будут модифицировать Map:<p> - добавления продажи (находит название
 * товара и прибавляет к имеющемуся либо создает новую позицию)<p> - вычитание продажи (сделали
 * возврат товара надо вычесть из отчета сумму на которую было продано товаров по данной позиции)<p>
 * - удаление позиции (например её ошибочно внесли и необходимо удалить эту позицию)<p> - отчет по
 * продажам (переопределить метод toString который выведет позицию и числовое значение)<p> *-
 * опционально добавьте возможность хранения удаленных и возвратов по позициям товаров в отчет
 * toString <p>
 */

public class HashMapTest {

  @Test
  @DisplayName("Первое задание")
  void testOne() {

    Map<Product, Integer> salesMap = new HashMap<>();

    salesMap.put(Product.NOTEBOOK, 150000);
    salesMap.put(Product.SMARTPHONE, 50000);
    salesMap.put(Product.HEADPHONES, 15000);
    salesMap.put(Product.KEYBOARD, 7500);
    salesMap.put(Product.MOUSE, 5000);

  }

  @Test
  @DisplayName("Второе задание")
  void testTwo() {

    Map<Product, Integer> salesMap = new HashMap<>();

    salesMap.put(Product.NOTEBOOK, 150000);
    salesMap.put(Product.SMARTPHONE, 50000);
    salesMap.put(Product.HEADPHONES, 15000);
    salesMap.put(Product.KEYBOARD, 7500);
    salesMap.put(Product.MOUSE, 5000);

    for (Entry<Product, Integer> stringIntegerEntry : salesMap.entrySet()) {
      System.out.println("Товар: " + stringIntegerEntry.getKey() + " | Продажи: "
          + stringIntegerEntry.getValue() + " руб.");
    }
  }

  @Test
  @DisplayName("Третье задание")
  void testThree() {

    Map<Product, Integer> salesMap = new HashMap<>();

    salesMap.put(Product.NOTEBOOK, 150000);
    salesMap.put(Product.SMARTPHONE, 50000);
    salesMap.put(Product.HEADPHONES, 15000);
    salesMap.put(Product.KEYBOARD, 7500);
    salesMap.put(Product.MOUSE, 5000);

    System.out.println("=== До добавления ===");
    for (Entry<Product, Integer> stringIntegerEntry : salesMap.entrySet()) {
      System.out.println("Товар: " + stringIntegerEntry.getKey() + " | Продажи: "
          + stringIntegerEntry.getValue() + " руб.");
    }

    salesMap.putIfAbsent(Product.MOUSE, 7000);
    salesMap.putIfAbsent(Product.TAB, 18000);

    System.out.println("\n=== После обновления ===");
    for (Entry<Product, Integer> stringIntegerEntry : salesMap.entrySet()) {
      System.out.println("Товар: " + stringIntegerEntry.getKey() + " | Продажи: "
          + stringIntegerEntry.getValue() + " руб.");
    }
  }

  @Test
  @DisplayName("Четвертое задание")
  void testFour() {

    Map<Product, Integer> salesMap = new HashMap<>();

    salesMap.put(Product.NOTEBOOK, 150000);
    salesMap.put(Product.SMARTPHONE, 50000);
    salesMap.put(Product.HEADPHONES, 15000);
    salesMap.put(Product.KEYBOARD, 7500);
    salesMap.put(Product.MOUSE, 5000);

    System.out.println("=== До изменения ===");
    for (Entry<Product, Integer> stringIntegerEntry : salesMap.entrySet()) {
      System.out.println("Товар: " + stringIntegerEntry.getKey() + " | Продажи: "
          + stringIntegerEntry.getValue() + " руб.");
    }

    salesMap.computeIfPresent(Product.NOTEBOOK, (k, v) -> v + 10000);
    salesMap.computeIfPresent(Product.MOUSE, (k, v) -> v - 1000);

    System.out.println("\n=== После изменения ===");
    for (Entry<Product, Integer> stringIntegerEntry : salesMap.entrySet()) {
      System.out.println("Товар: " + stringIntegerEntry.getKey() + " | Продажи: "
          + stringIntegerEntry.getValue() + " руб.");
    }
  }

  @Test
  @DisplayName("Пятое задание")
  void testFive() {

    Map<Product, Integer> salesMap = new HashMap<>();

    salesMap.put(Product.NOTEBOOK, 150000);
    salesMap.put(Product.SMARTPHONE, 50000);
    salesMap.put(Product.HEADPHONES, 15000);
    salesMap.put(Product.KEYBOARD, 7500);
    salesMap.put(Product.MOUSE, 5000);

    System.out.println("=== До удаления ===");
    for (Entry<Product, Integer> stringIntegerEntry : salesMap.entrySet()) {
      System.out.println("Товар: " + stringIntegerEntry.getKey() + " | Продажи: "
          + stringIntegerEntry.getValue() + " руб.");
    }

    salesMap.remove(Product.SMARTPHONE);

    System.out.println("\n=== После удаления ===");
    for (Entry<Product, Integer> stringIntegerEntry : salesMap.entrySet()) {
      System.out.println("Товар: " + stringIntegerEntry.getKey() + " | Продажи: "
          + stringIntegerEntry.getValue() + " руб.");
    }
  }

  @Test
  @DisplayName("Шестое задание")
  void testSix() {

    Map<Product, Integer> salesMap = new HashMap<>();

    salesMap.put(Product.NOTEBOOK, 150000);
    salesMap.put(Product.HEADPHONES, 15000);
    salesMap.put(Product.SMARTPHONE, 50000);
    salesMap.put(Product.KEYBOARD, 7500);
    salesMap.put(Product.MOUSE, 5000);

    if (salesMap.containsKey(Product.SMARTPHONE)) {
      System.out.println("Товар 'Смартфон' присутствует");
    } else {
      throw new RuntimeException("Товар 'Смартфон' отсутствует");
    }

    if (salesMap.containsKey(Product.WEIGHER)) {
      System.out.println("Товар 'Весы' присутствует");
    } else {
      System.out.println("Товар 'Весы' отсутствует");
    }
  }

  private SalesReport createReportWithInitialData() {
    SalesReport report = new SalesReport();
    for (Product p : Product.values()) {
      report.addSale(p, p.getInitialSales());
    }
    return report;
  }

  @Test
  @DisplayName("Седьмое задание")
  void testSeven() {

    SalesReport report = createReportWithInitialData();
    System.out.println("Начальный отчёт:");
    System.out.println(report);

    report.addSale(Product.NOTEBOOK, 10000);
    report.addSale(Product.ROUTER, 10000);

    report.subtractSale(Product.SMARTPHONE, 5000);

    report.removeProduct(Product.MOUSE);

    System.out.println("\nПосле операций:");
    System.out.println(report);

    report.subtractSale(Product.SMARTPHONE, 50000);
  }

}


