package learn.ArrayList;

import java.util.ArrayList;

public class ColorReplacer {

  public static void replaceBlueWithBlack(ArrayList<String> colorList) {

    if (colorList.contains("Черный")) {
      System.out.println("Цвет 'Черный' уже присутствует в списке. Замена не выполнена.");
      return;
    }

    int index = colorList.indexOf("Синий");
    if (index != -1) {
      colorList.set(index, "Черный");
      System.out.println("Произведена замена 'Синий' -> 'Черный' на позиции " + index);
    } else {
      System.out.println("Цвет 'Синий' не найден. Замена не требуется.");
    }
  }

}
