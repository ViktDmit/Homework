package arraylist;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListComparator {

  public static boolean sameSize(List<?> list1, List<?> list2) {
    return list1.size() == list2.size();
  }

  public static boolean sameElements(List<String> list1, List<String> list2) {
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

  public static boolean sameOrder(List<String> list1, List<String> list2) {
    if (list1.size() != list2.size()) {
      return false;
    }
    for (int i = 0; i < list1.size(); i++) {
      if (!list1.get(i).equals(list2.get(i))) {
        return false;
      }
    }
    return true;
  }

}
