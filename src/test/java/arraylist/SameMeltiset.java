package arraylist;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SameMeltiset {
  public static boolean sameMultiset(List<String> list1, List<String> list2) {
    if (list1.size() != list2.size()) {
      return false;
    }

    Map<String, Integer> freq = new HashMap<>();
    for (String s : list1) {
      freq.put(s, freq.getOrDefault(s, 0) + 1);
    }
    for (String s : list2) {
      Integer count = freq.get(s);
      if (count == null || count == 0) {
        return false;
      }
      freq.put(s, count - 1);
    }
    return true;
  }

}
