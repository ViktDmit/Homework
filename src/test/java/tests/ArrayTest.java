package tests;

import arraylist.ColorReplacer;
import arraylist.ListComparator;
import arraylist.RusColor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ArrayTest {

  @Test
  @DisplayName("Первое задание")
  void testOne() {
    ArrayList<RusColor> colors = new ArrayList<>();

    colors.add(RusColor.RED);
    colors.add(RusColor.ORANGE);
    colors.add(RusColor.YELLOW);
    colors.add(RusColor.GREEN);
    colors.add(RusColor.CYAN);

    System.out.println("Список цветов: " + colors);
  }

  @Test
  @DisplayName("Второе задание")
  void testTwo() {

    ArrayList<String> colors = new ArrayList<>();

    colors.add(RusColor.RED.getRus());
    colors.add(RusColor.ORANGE.getRus());
    colors.add(RusColor.YELLOW.getRus());
    colors.add(RusColor.GREEN.getRus());
    colors.add(RusColor.CYAN.getRus());

    for (int i = 0; i < colors.size(); i++) {
      String color = colors.get(i);
      if (color.length() > 3) {
        colors.set(i, color.substring(0, 3));
      }
    }

    System.out.println("Модифицированный список цветов: " + colors);
  }

  @Test
  @DisplayName("Третье задание")
  void testThree() {

    ArrayList<String> colors = new ArrayList<>();

    colors.add(RusColor.RED.getRus());
    colors.add(RusColor.ORANGE.getRus());
    colors.add(RusColor.YELLOW.getRus());
    colors.add(RusColor.GREEN.getRus());
    colors.add(RusColor.CYAN.getRus());
    colors.add(RusColor.BLUE.getRus());
    colors.add(RusColor.VIOLET.getRus());
    colors.add(RusColor.WHITE.getRus());
    colors.add(RusColor.BLACK.getRus());
    colors.add(RusColor.PINK.getRus());

    ArrayList<String> filtered = new ArrayList<>();
    for (int i = 0; i < colors.size(); i++) {
      if (i % 2 != 0) {
        filtered.add(colors.get(i));
      }
    }
    colors = filtered;

    System.out.println("Модифицированный список (без чётных индексов): " + colors);
  }

  @Test
  @DisplayName("Четвертое задание")
  void testFour() {

    ArrayList<RusColor> colors = new ArrayList<>();
    colors.add(RusColor.RED);
    colors.add(RusColor.GREEN);
    colors.add(RusColor.BLUE);
    colors.add(RusColor.YELLOW);
    colors.add(RusColor.WHITE);

    System.out.println("Исходный список: " + colors);

    ColorReplacer.replaceColors(colors, RusColor.BLUE, RusColor.BLACK);

    System.out.println("Итоговый список: " + colors);

  }

  @Test
  @DisplayName("Четвертое задание без синего цвета в списке")
  void testFourPartTwo() {

    ArrayList<RusColor> colors = new ArrayList<>();
    colors.add(RusColor.RED);
    colors.add(RusColor.GREEN);
    colors.add(RusColor.BLACK);
    colors.add(RusColor.YELLOW);
    colors.add(RusColor.WHITE);

    System.out.println("Исходный список: " + colors);

    ColorReplacer.replaceColors(colors, RusColor.BLUE, RusColor.BLACK);

    System.out.println("Итоговый список: " + colors);
  }

  @Test
  @DisplayName("Пятое задание")
  void testFive() {

    ArrayList<RusColor> colors = new ArrayList<>();

    colors.add(RusColor.RED);
    colors.add(RusColor.ORANGE);
    colors.add(RusColor.YELLOW);
    colors.add(RusColor.GREEN);
    colors.add(RusColor.CYAN);
    colors.add(RusColor.BLUE);
    colors.add(RusColor.VIOLET);
    colors.add(RusColor.WHITE);
    colors.add(RusColor.BLACK);
    colors.add(RusColor.PINK);

    System.out.println("Весь список: " + colors);

    System.out.println("Элементы с 3-го по 7-й:");

    ArrayList sub = new ArrayList(colors.subList(2, 7));
    System.out.println(sub);

  }

  @Test
  @DisplayName("Шестое задание")
  void testSix() {

    ArrayList<RusColor> colors1 = new ArrayList<>();
    colors1.add(RusColor.RED);
    colors1.add(RusColor.GREEN);
    colors1.add(RusColor.BLUE);
    colors1.add(RusColor.YELLOW);
    colors1.add(RusColor.GREEN);

    ArrayList<RusColor> colors2 = new ArrayList<>();
    colors2.add(RusColor.BLUE);
    colors2.add(RusColor.BLACK);
    colors2.add(RusColor.ORANGE);
    colors2.add(RusColor.PINK);
    colors2.add(RusColor.WHITE);

    System.out.println("Список 1: " + colors1);
    System.out.println("Список 2: " + colors2);

    ArrayList<RusColor> merged = new ArrayList<>(colors1);
    merged.addAll(colors2);

    System.out.println("Объединённый список: " + merged);

    ArrayList<RusColor> uniqueList = new ArrayList<>(new LinkedHashSet<>(merged));

    Collections.sort(uniqueList);

    System.out.println("Итоговый отсортированный список без дубликатов: " + uniqueList);
  }

  @Test
  @DisplayName("Седьмое задание")
  void testSeven() {

    ArrayList<String> colors1 = new ArrayList<>();
    colors1.add(RusColor.RED.getRus());
    colors1.add(RusColor.GREEN.getRus());
    colors1.add(RusColor.GREEN.getRus());
    colors1.add(RusColor.BLUE.getRus());
    colors1.add(RusColor.RED.getRus());

    ArrayList<String> colors2 = new ArrayList<>();
    colors2.add(RusColor.BLUE.getRus());
    colors2.add(RusColor.RED.getRus());
    colors2.add(RusColor.GREEN.getRus());
    colors2.add(RusColor.RED.getRus());
    colors2.add(RusColor.RED.getRus());

    System.out.println("Список 1: " + colors1);
    System.out.println("Список 2: " + colors2);

    boolean check1 = ListComparator.sameSize(colors1, colors2);

    boolean check2 = ListComparator.sameElements(colors1, colors2);

    boolean check3 = ListComparator.sameOrder(colors1, colors2);

    ArrayList<String> failedChecks = new ArrayList<>();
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

