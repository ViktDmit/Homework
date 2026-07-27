package Stream;

import java.util.List;

public class StringCounter {

  public static long countStringsStartingWith(List<String> strings, char ch) {
    if (strings == null) {
      return 0;
    }
    return strings.stream()
        .filter(s -> s != null && !s.isEmpty() && s.charAt(0) == ch)
        .count();
  }

  public static long countStringsStartingWithIgnoreCase(List<String> strings, char ch) {
    if (strings == null) {
      return 0;
    }
    char lowerCh = Character.toLowerCase(ch);
    return strings.stream()
        .filter(s -> s != null && !s.isEmpty()
            && Character.toLowerCase(s.charAt(0)) == lowerCh)
        .count();
  }

}
