package interfacetasks.classes;

import interfacetasks.interfaces.Breakable;
import interfacetasks.interfaces.Flameable;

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
