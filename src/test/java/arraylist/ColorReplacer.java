package arraylist;

import java.util.ArrayList;

public class ColorReplacer {

  public static void replaceColors(ArrayList<String> colorList,
      String oldColor,
      String newColor) {

    if (colorList.contains(newColor)) {
      System.out.printf("Цвет '%s' уже присутствует. Замена отменена.%n", newColor);
      return;
    }
    boolean found = false;
    for (int i = 0; i < colorList.size(); i++) {
      if (oldColor.equals(colorList.get(i))) {
        colorList.set(i, newColor);
        System.out.printf("Замена '%s' -> '%s' на позиции %d%n", oldColor, newColor, i);
        found = true;
      }
    }
    if (!found) {
      System.out.printf("Цвет '%s' не найден.%n", oldColor);
    }
  }

}
