public class Main {
  void main() {
    Shape circle = new Circle(5);
    Shape rect = new Rect(4, 6);
    IO.println("円の面積：" + circle.area());
    IO.println("四角形の面積：" + rect.area());
  }
}
