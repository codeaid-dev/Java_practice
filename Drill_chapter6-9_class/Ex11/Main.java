import shapes.Rect;
import shapes.Circle;

public class Main {
  void main() {
    Rect r = new Rect();
    Circle c = new Circle();
    IO.println("四角形の面積：" + r.area(12,26));
    IO.println("円の面積：" + c.area(10.5));
  }
}
