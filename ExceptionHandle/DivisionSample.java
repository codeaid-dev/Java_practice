public class DivisionSample {
  public static void main(String[] args) {
    try {
        int result = 10 / 0;
        // double result = 10 / 0.0;
        // IO.println(result);
    } catch (ArithmeticException e) {
        IO.println(e.getMessage());
    }
  }
}
