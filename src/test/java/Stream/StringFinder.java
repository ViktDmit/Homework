package Stream;

import java.util.List;
import java.util.Optional;

public class StringFinder {

  public static Optional<String> findFirstStartingWith(List<String> strings, String prefix) {
    if (strings == null || prefix == null) {
      return Optional.empty();
    }
    return strings.stream()
        .filter(s -> s != null && s.startsWith(prefix))
        .findFirst();
  }

  public static Optional<String> findFirstStartingWithIgnoreCase(List<String> strings,
      String prefix) {
    if (strings == null || prefix == null) {
      return Optional.empty();
    }
    String lowerPrefix = prefix.toLowerCase();
    return strings.stream()
        .filter(s -> s != null && s.toLowerCase().startsWith(lowerPrefix))
        .findFirst();
  }
}
