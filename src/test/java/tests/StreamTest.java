package tests;

import Stream.CelestialBody;
import Stream.StringCounter;
import Stream.StringFinder;
import Stream.StringFormatter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

public class StreamTest {

  @Test
  void testOne() {
    List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

    OptionalDouble average = numbers.stream()
        .mapToInt(Integer::intValue)
        .average();

    if (average.isPresent()) {
      System.out.println("Среднее значение: " + average.getAsDouble());
    } else {
      System.out.println("Список пуст, среднее не определено.");
    }
  }

  @Test
  void testTwo() {
    List<String> strings = Arrays.asList("Hello", "WORLD", "Java", null);

    List<String> lowercased = strings.stream()
        .filter(s -> s != null)
        .map(String::toLowerCase)
        .collect(Collectors.toList());

    System.out.println("Исходный список: " + strings);
    System.out.println("В нижнем регистре: " + lowercased);
  }

  @Test
  void testThree() {
    List<Integer> numbers = Arrays.asList(5, 3, null, 8, 3, 2, 5, 9, 8, 1, null);

    List<Integer> uniqueNumbers = numbers.stream()
        .filter(Objects::nonNull)
        .distinct()
        .collect(Collectors.toList());

    System.out.println("Исходный список: " + numbers);
    System.out.println("Список без повторов: " + uniqueNumbers);
  }

  @Test
  void testFour() {
    List<String> words = Arrays.asList("apple", "Banana", "apricot", "cherry", "Avocado", "orange",
        null, "");

    char target = 'a';

    long countCaseSensitive = StringCounter.countStringsStartingWith(words, target);
    long countCaseInsensitive = StringCounter.countStringsStartingWithIgnoreCase(words, target);

    System.out.println("Список: " + words);
    System.out.println(
        "Строк, начинающихся с '" + target + "' (с учётом регистра): " + countCaseSensitive);
    System.out.println(
        "Строк, начинающихся с '" + target + "' (без учёта регистра): " + countCaseInsensitive);
  }

  @Test
  void testFive() {
    List<Integer> numbers = Arrays.asList(10, 5, 8, 20, null, 3, 15);

    List<Integer> sortedDesc = numbers.stream()
        .filter(Objects::nonNull)
        .sorted(Comparator.reverseOrder())
        .collect(Collectors.toList());

    System.out.println("Исходный список: " + numbers);
    System.out.println("Отсортированный по убыванию: " + sortedDesc);
  }

  @Test
  void testSix() {
    List<String> words = Arrays.asList("Apple", "apple", "banana", "apricot", "cherry", "Avocado",
        null, "orange");

    Optional<String> result1 = StringFinder.findFirstStartingWith(words, "ap");
    System.out.println(
        "Первая строка на 'ap' (регистр): " + result1.orElse("не найдено")); // "apple"

    Optional<String> result2 = StringFinder.findFirstStartingWithIgnoreCase(words, "AV");
    System.out.println(
        "Первая строка на 'av' (без учёта регистра): " + result2.orElse("не найдено")); // "avocado"

    Optional<String> result3 = StringFinder.findFirstStartingWith(words, "xyz");
    System.out.println("Первая строка на 'xyz': " + result3.orElse("не найдено")); // "не найдено"

    Optional<String> result4 = StringFinder.findFirstStartingWith(null, "a");
    System.out.println("Поиск в null-списке: " + result4.orElse("не найдено")); // "не найдено"
  }

  @Test
  void testSeven() {
    Map<Integer, String> map = new HashMap<>();
    map.put(1, "apple");
    map.put(2, "banana");
    map.put(3, "cherry");
    map.put(4, "date");
    map.put(5, "elderberry");

    List<String> stringList = map.values()
        .stream()
        .collect(Collectors.toList());

    System.out.println("Исходная карта: " + map);
    System.out.println("Список строк: " + stringList);
  }

  @Test
  void testEight() {
    Map<Integer, String> map = new HashMap<>();
    map.put(1, "apple");
    map.put(2, "banana");
    map.put(3, "cherry");
    map.put(4, "date");
    map.put(5, null);
    map.put(6, "");
    map.put(7, "elderberry");

    map.entrySet().stream().forEach(entry -> {
      Integer key = entry.getKey();
      String value = entry.getValue();

      if (value == null || value.isEmpty()) {
        System.out.println("Ключу " + key + " не присвоено значение");
        return;
      }

      if (key % 2 == 0) {
        StringFormatter.printLower(key, value);
      } else {
        StringFormatter.printUpper(key, value);
      }
    });
  }

  @Test
  void testNine() {
    List<CelestialBody> bodies = Arrays.asList(
        new CelestialBody("Earth", 5.51, new BigDecimal("1.08321E12")),
        new CelestialBody("Moon", 3.34, new BigDecimal("2.1958E10")),
        new CelestialBody("Vesta", 3.46, new BigDecimal("2.59076E8"))

    );

    Map<String, BigInteger> massMap = bodies.stream()
        .filter(body -> body != null)
        .collect(Collectors.toMap(
            CelestialBody::getBodyDesignation,
            CelestialBody::getBodyMass,
            (existing, replacement) -> existing
        ));

    massMap.forEach((name, mass) -> System.out.println(name + "=" + mass));
  }

}
