import java.util.Scanner;

public class Main {
  void main() {
    Circle en = new Circle(20);
    IO.println("円の面積1：" + en.getArea());

    double radius = Double.parseDouble(IO.readln("半径 >>"));
    IO.println("円の面積2：" + radius*radius*Circle.PI);
  }
}
