package arraylist;

import java.util.ArrayList;

public class ColorReplacer {

  public static void replaceColors(ArrayList<RusColor> colorList,
      RusColor oldColor,
      RusColor newColor) {

    if (colorList.contains(newColor)) {
      System.out.printf("Цвет '%s' уже присутствует. Замена отменена.%n", newColor.getRus() );
      return;
    }
    boolean found = false;
    for (int i = 0; i < colorList.size(); i++) {
      if (colorList.get(i) == oldColor) {   // сравнение enum по ссылке (==)
        colorList.set(i, newColor);
        System.out.printf("Замена '%s' -> '%s' на позиции %d%n",
            oldColor.getRus(), newColor.getRus(), i);
        found = true;
      }
    }
    if (!found) {
      System.out.printf("Цвет '%s' не найден.%n", oldColor);
    }
  }

}
