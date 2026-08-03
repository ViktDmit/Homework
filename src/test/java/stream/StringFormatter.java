package stream;

public class StringFormatter {

  public static void printLower(Integer num, String str) {
    String lowerStr = str.toLowerCase();
    System.out.println(num + " " + lowerStr + " четная");
  }

  public static void printUpper(Integer num, String str) {
    String upperStr = str.toUpperCase();
    System.out.println(upperStr + " " + num + " нечетная");
  }

}
