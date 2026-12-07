public class StaticTest {
  static String hoge = "静的フィールド";
  private static int testCount = 0;
  public StaticTest() {
    testCount++;
  }
  public void showCount() {
    IO.println(testCount);
  }
  static void foobar() {
    IO.println("静的メソッド");
  }
}
