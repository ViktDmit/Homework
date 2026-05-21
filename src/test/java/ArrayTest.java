import static arraylist.SameMeltiset.sameMultiset;

import arraylist.RusColor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import arraylist.ColorReplacer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ArrayTest {

  @Test
  @DisplayName("Первое задание")
  void testOne() {
    ArrayList<String> colors = new ArrayList<>();

    colors.add(RusColor.КРАСНЫЙ.rus());
    colors.add(RusColor.ОРАНЖЕВЫЙ.rus());
    colors.add(RusColor.ЖЁЛТЫЙ.rus());
    colors.add(RusColor.ЗЕЛЁНЫЙ.rus());
    colors.add(RusColor.ГОЛУБОЙ.rus());

    System.out.println("Список цветов: " + colors);
  }

  @Test
  @DisplayName("Второе задание")
  void testTwo() {

    ArrayList<String> colors = new ArrayList<>();

    colors.add(RusColor.КРАСНЫЙ.rus());
    colors.add(RusColor.ОРАНЖЕВЫЙ.rus());
    colors.add(RusColor.ЖЁЛТЫЙ.rus());
    colors.add(RusColor.ЗЕЛЁНЫЙ.rus());
    colors.add(RusColor.ГОЛУБОЙ.rus());

    for (int i = 0; i < colors.size(); i++) {
      String color = (String) colors.get(i);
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

    colors.add(RusColor.КРАСНЫЙ.rus());
    colors.add(RusColor.ОРАНЖЕВЫЙ.rus());
    colors.add(RusColor.ЖЁЛТЫЙ.rus());
    colors.add(RusColor.ЗЕЛЁНЫЙ.rus());
    colors.add(RusColor.ГОЛУБОЙ.rus());
    colors.add(RusColor.СИНИЙ.rus());
    colors.add(RusColor.ФИОЛЕТОВЫЙ.rus());
    colors.add(RusColor.БЕЛЫЙ.rus());
    colors.add(RusColor.ЧЁРНЫЙ.rus());
    colors.add(RusColor.РОЗОВЫЙ.rus());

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

    ArrayList<String> colors = new ArrayList<>();
    colors.add(RusColor.КРАСНЫЙ.rus());
    colors.add(RusColor.ЗЕЛЁНЫЙ.rus());
    colors.add(RusColor.СИНИЙ.rus());
    colors.add(RusColor.ЖЁЛТЫЙ.rus());
    colors.add(RusColor.БЕЛЫЙ.rus());

    System.out.println("Исходный список: " + colors);

    ColorReplacer.replaceColors(colors, RusColor.СИНИЙ.rus(), RusColor.ЧЁРНЫЙ.rus());

    System.out.println("Итоговый список: " + colors);

  }

  @Test
  @DisplayName("Четвертое задание без синего цвета в списке")
  void testFourPartTwo() {

    ArrayList<String> colors = new ArrayList<>();
    colors.add(RusColor.КРАСНЫЙ.rus());
    colors.add(RusColor.ЗЕЛЁНЫЙ.rus());
    colors.add(RusColor.ЧЁРНЫЙ.rus());
    colors.add(RusColor.ЖЁЛТЫЙ.rus());
    colors.add(RusColor.БЕЛЫЙ.rus());

    System.out.println("Исходный список: " + colors);

    ColorReplacer.replaceColors(colors, RusColor.СИНИЙ.rus(), RusColor.ЧЁРНЫЙ.rus());

    System.out.println("Итоговый список: " + colors);
  }

  @Test
  @DisplayName("Пятое задание")
  void testFive() {

    ArrayList<String> colors = new ArrayList<>();

    colors.add(RusColor.КРАСНЫЙ.rus());
    colors.add(RusColor.ОРАНЖЕВЫЙ.rus());
    colors.add(RusColor.ЖЁЛТЫЙ.rus());
    colors.add(RusColor.ЗЕЛЁНЫЙ.rus());
    colors.add(RusColor.ГОЛУБОЙ.rus());
    colors.add(RusColor.СИНИЙ.rus());
    colors.add(RusColor.ФИОЛЕТОВЫЙ.rus());
    colors.add(RusColor.БЕЛЫЙ.rus());
    colors.add(RusColor.ЧЁРНЫЙ.rus());
    colors.add(RusColor.РОЗОВЫЙ.rus());

    System.out.println("Весь список: " + colors);

    System.out.println("Элементы с 3-го по 7-й:");

    ArrayList sub = new ArrayList(colors.subList(2, 7));
    System.out.println(sub);

  }

  @Test
  @DisplayName("Шестое задание")
  void testSix() {

    ArrayList<String> colors1 = new ArrayList<>();
    colors1.add(RusColor.КРАСНЫЙ.rus());
    colors1.add(RusColor.ЗЕЛЁНЫЙ.rus());
    colors1.add(RusColor.СИНИЙ.rus());
    colors1.add(RusColor.ЖЁЛТЫЙ.rus());
    colors1.add(RusColor.ЗЕЛЁНЫЙ.rus());

    ArrayList<String> colors2 = new ArrayList<>();
    colors2.add(RusColor.СИНИЙ.rus());
    colors2.add(RusColor.ЧЁРНЫЙ.rus());
    colors2.add(RusColor.ОРАНЖЕВЫЙ.rus());
    colors2.add(RusColor.РОЗОВЫЙ.rus());
    colors2.add(RusColor.БЕЛЫЙ.rus());

    System.out.println("Список 1: " + colors1);
    System.out.println("Список 2: " + colors2);

    ArrayList<String> merged = new ArrayList<>(colors1);
    merged.addAll(colors2);

    System.out.println("Объединённый список: " + merged);

    ArrayList<String> uniqueList = new ArrayList<>(new LinkedHashSet<>(merged));

    Collections.sort(uniqueList);

    System.out.println("Итоговый отсортированный список без дубликатов: " + uniqueList);
  }

  @Test
  @DisplayName("Седьмое задание")
  void testSeven() {

    ArrayList<String> colors1 = new ArrayList<>();
    colors1.add(RusColor.КРАСНЫЙ.rus());
    colors1.add(RusColor.ЗЕЛЁНЫЙ.rus());
    colors1.add(RusColor.ЗЕЛЁНЫЙ.rus());
    colors1.add(RusColor.СИНИЙ.rus());
    colors1.add(RusColor.КРАСНЫЙ.rus());

    ArrayList<String> colors2 = new ArrayList<>();
    colors2.add(RusColor.СИНИЙ.rus());
    colors2.add(RusColor.КРАСНЫЙ.rus());
    colors2.add(RusColor.ЗЕЛЁНЫЙ.rus());
    colors2.add(RusColor.КРАСНЫЙ.rus());
    colors2.add(RusColor.КРАСНЫЙ.rus());

    System.out.println("Список 1: " + colors1);
    System.out.println("Список 2: " + colors2);

    boolean check1 = colors1.size() == colors2.size();

    boolean check2 = sameMultiset(colors1, colors2);

    boolean check3 = colors1.equals(colors2);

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

