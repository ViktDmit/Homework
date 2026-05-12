package learn.classes;

import learn.interfaces.Breakable;
import learn.interfaces.Flameable;

public class Concrete implements Breakable, Flameable {

  @Override
  public boolean objectIsBreakable() {
    return false;
  }

  @Override
  public boolean objectIsFlameable() {
    return false;
  }
}
