public class TernaryOperator {
  public static void main(String[] args) {
    int val = 0;
    String str;
    if (val == 0) {
      str = "Morning, ";
    } else {
      str = "Goobye, ";
    }
    IO.println(str+"everyone.");

    str = val == 0 ? "Morning, " : "Goodbye, ";
    IO.println(str+"friends.");
  }
}
