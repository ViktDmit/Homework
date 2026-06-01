package interfacetasks.interfaces;

public interface Flameable {

  private String defaultCalled() {
    return "Default is called for Flameable";
  }

  default boolean objectIsFlameable() {
    defaultCalled();
    return true;
  }
}
