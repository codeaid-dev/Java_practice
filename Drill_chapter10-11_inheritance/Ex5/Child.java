public class Child extends Parent {
  String name = "子";
  void printNames() {
    IO.println("Parentクラス：" + super.name);
    IO.println("Childクラス：" + name);
  }
}
