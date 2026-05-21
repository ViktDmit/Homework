package interfacetasks.classes;

import interfacetasks.interfaces.Flyable;

public class Spacecraft implements Flyable {

  @Override
  public String flyObj() {
    return "В космосе нет звуков";
  }
}
