public class Duck implements Flyable, Swimmable {
  @Override
  public void fly() {
    IO.println("アヒルは飛んでいる");
  }

  @Override
  public void swim() {
    IO.println("アヒルは泳いでいる");
  }
}
