package learn;

import learn.classes.Airplane;
import learn.classes.BubbleSort;
import learn.classes.Concrete;
import learn.classes.Glass;
import learn.classes.Helicopter;
import learn.classes.SelectionSort;
import learn.classes.Spacecraft;
import learn.classes.SuperConcrete;
import learn.interfaces.Breakable;
import learn.interfaces.Flameable;
import learn.interfaces.Flyable;
import learn.interfaces.Sortable;
import org.junit.jupiter.api.Test;

public class MainTest {

  @Test
  void testOne() {
    Flyable[] flyables = {
        new Spacecraft(),
        new Airplane(),
        new Helicopter()
    };

    for (Flyable f : flyables) {
      System.out.println(f.flyObj());
    }
  }

  @Test
  void testTwo() {
    int[] data = {64, 34, 25, 12, 22, 11, 90};

    Sortable bubble = new BubbleSort();
    Sortable selection = new SelectionSort();

    int[] sortedByBubble = bubble.sort(data);
    int[] sortedBySelection = selection.sort(data);

    System.out.println("Исходный массив: " + java.util.Arrays.toString(data));
    System.out.println("Сортировка пузырьком: " + java.util.Arrays.toString(sortedByBubble));
    System.out.println(
        "Сортировка методом выбора: " + java.util.Arrays.toString(sortedBySelection));
  }

  @Test
  void testThree() {
    Breakable glass = new Glass();
    Breakable concrete = new Concrete();

    System.out.println("Стекло разбивается? " + glass.objectIsBreakable());
    System.out.println("Бетон разбивается? " + concrete.objectIsBreakable());
  }

  @Test
  void testFour() {
    SuperConcrete sc = new SuperConcrete();
    System.out.println(sc.objectIsBreakable());
  }

  @Test
  void testFive() {
    Flameable glass = new Glass();
    Flameable concrete = new Concrete();
    Flameable superConcrete = new SuperConcrete();

    System.out.println("Стекло горит? " + glass.objectIsFlameable());
    System.out.println("Бетон горит? " + concrete.objectIsFlameable());
    System.out.println("Римский бетон горит? " + superConcrete.objectIsFlameable());
  }

}
