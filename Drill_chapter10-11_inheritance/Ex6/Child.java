public class Child extends Parent {
  @Override
  void display() {
    IO.println("子のdisplayメソッド");
    super.display();
  }
}
