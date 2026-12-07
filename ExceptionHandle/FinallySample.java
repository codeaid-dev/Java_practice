public class FinallySample {
  public static void main(String[] args) {
    try {
      testException();
    } catch (Exception e) {
      IO.println(e.getMessage());
    } finally {
      IO.println("Do finally block.");
    }
  }
  public static void testException() {
    throw new IllegalArgumentException("Test Exception");
  }
}
