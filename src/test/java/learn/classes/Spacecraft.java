package learn.classes;

import learn.interfaces.Flyable;

public class Spacecraft implements Flyable {

  @Override
  public String flyObj() {
    return "В космосе нет звуков";
  }
}
