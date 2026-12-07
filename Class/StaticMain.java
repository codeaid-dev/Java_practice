public class StaticMain {
  public static void main(String[] args) {
    IO.println(StaticTest.hoge);
    StaticTest.foobar();
    new StaticTest();
    new StaticTest();
    StaticTest t = new StaticTest();
    t.showCount();
  }
}
