public class FinalSample {
  public static void main(String[] args) {
    Circle circle = new Circle();
    IO.println("半径2.5の円の面積："+circle.getCircleArea(2.5));
    // CircleのPIを使って計算
    IO.println("半径3.5の円の面積："+3.5*3.5*Circle.PI);
  }
}
