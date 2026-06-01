package interfacetasks.classes;

import interfacetasks.interfaces.Sortable;

public class SelectionSort implements Sortable {

  @Override
  public int[] sort(int[] array) {
    if (array == null) {
      return null;
    }
    int[] result = array.clone();
    int n = result.length;

    for (int i = 0; i < n - 1; i++) {
      int minIndex = i;
      for (int j = i + 1; j < n; j++) {
        if (result[j] < result[minIndex]) {
          minIndex = j;
        }
      }

      int temp = result[minIndex];
      result[minIndex] = result[i];
      result[i] = temp;
    }
    return result;
  }
}
