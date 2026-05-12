package learn;

import static learn.ArrayList.ColorReplacer.replaceBlueWithBlack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import org.junit.jupiter.api.Test;

public class ArrayTest {

  @Test
  void TestOne() {
    ArrayList colors = new ArrayList();

    colors.add("Красный");
    colors.add("Оранжевый");
    colors.add("Жёлтый");
    colors.add("Зелёный");
    colors.add("Голубой");

    System.out.println("Список цветов: " + colors);
  }

  @Test
  void TestTwo() {

    ArrayList colors = new ArrayList();

    colors.add("Красный");
    colors.add("Оранжевый");
    colors.add("Жёлтый");
    colors.add("Зелёный");
    colors.add("Голубой");

    for (int i = 0; i < colors.size(); i++) {
      String color = (String) colors.get(i);
      if (color.length() > 3) {
        colors.set(i, color.substring(0, 3));
      }
    }

    System.out.println("Модифицированный список цветов: " + colors);
  }

  @Test
  void TestThree() {

    ArrayList colors = new ArrayList();

    colors.add("Красный");
    colors.add("Оранжевый");
    colors.add("Жёлтый");
    colors.add("Зелёный");
    colors.add("Голубой");
    colors.add("Синий");
    colors.add("Фиолетовый");
    colors.add("Белый");
    colors.add("Чёрный");
    colors.add("Розовый");

    ArrayList filtered = new ArrayList();
    for (int i = 0; i < colors.size(); i++) {
      if (i % 2 != 0) {
        filtered.add(colors.get(i));
      }
    }
    colors = filtered;

    System.out.println("Модифицированный список (без чётных индексов): " + colors);
  }

  @Test
  void TestFour() {

    ArrayList colors = new ArrayList();
    colors.add("Красный");
    colors.add("Зеленый");
    colors.add("Синий");
    colors.add("Желтый");
    colors.add("Белый");

    System.out.println("Исходный список: " + colors);

    replaceBlueWithBlack(colors);

    System.out.println("Итоговый список: " + colors);

  }

  @Test
  void TestFourPartTwo() {

    ArrayList colors = new ArrayList();
    colors.add("Красный");
    colors.add("Зеленый");
    colors.add("Черный");
    colors.add("Желтый");
    colors.add("Белый");

    System.out.println("Исходный список: " + colors);

    replaceBlueWithBlack(colors);

    System.out.println("Итоговый список: " + colors);
  }

  @Test
  void TestFive() {

    ArrayList colors = new ArrayList();

    colors.add("Красный");
    colors.add("Оранжевый");
    colors.add("Жёлтый");
    colors.add("Зелёный");
    colors.add("Голубой");
    colors.add("Синий");
    colors.add("Фиолетовый");
    colors.add("Белый");
    colors.add("Чёрный");
    colors.add("Розовый");

    System.out.println("Весь список: " + colors);

    System.out.println("Элементы с 3-го по 7-й:");

    ArrayList sub = new ArrayList(colors.subList(2, 7));
    System.out.println(sub);

  }

  @Test
  void TestSix() {

    ArrayList colors1 = new ArrayList();
    colors1.add("Красный");
    colors1.add("Зеленый");
    colors1.add("Синий");
    colors1.add("Желтый");
    colors1.add("Зеленый");

    ArrayList colors2 = new ArrayList();
    colors2.add("Синий");
    colors2.add("Черный");
    colors2.add("Оранжевый");
    colors2.add("Розовый");
    colors2.add("Белый");

    System.out.println("Список 1: " + colors1);
    System.out.println("Список 2: " + colors2);

    ArrayList merged = new ArrayList(colors1);
    merged.addAll(colors2);

    System.out.println("Объединённый список: " + merged);

    ArrayList uniqueList = new ArrayList(new LinkedHashSet(merged));

    Collections.sort(uniqueList);

    System.out.println("Итоговый отсортированный список без дубликатов: " + uniqueList);
  }

  @Test
  void TestSeven() {

    ArrayList colors1 = new ArrayList();
    colors1.add("Красный");
    colors1.add("Зеленый");
    colors1.add("Синий");
    colors1.add("Красный");

    ArrayList colors2 = new ArrayList();
    colors2.add("Синий");
    colors2.add("Красный");
    colors2.add("Зеленый");
    colors2.add("Красный");

    System.out.println("Список 1: " + colors1);
    System.out.println("Список 2: " + colors2);

    boolean check1 = colors1.size() == colors2.size();

    boolean check2 = colors1.containsAll(colors2) && colors2.containsAll(colors1);

    boolean check3 = colors1.equals(colors2);

    ArrayList failedChecks = new ArrayList();
    if (!check1) {
      failedChecks.add("1) Одинаковое количество элементов");
    }
    if (!check2) {
      failedChecks.add("2) Все элементы одного списка присутствуют во втором (без учёта порядка)");
    }
    if (!check3) {
      failedChecks.add("3) Все элементы в том же порядке (с учётом дубликатов)");
    }

    if (failedChecks.isEmpty()) {
      System.out.println("Списки полностью совпадают.");
    } else {
      System.out.println("Следующие проверки НЕ пройдены:");
      for (Object obj : failedChecks) {
        String check = (String) obj;
        System.out.println("- " + check);
      }
    }
  }

}

