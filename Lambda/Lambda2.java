@FunctionalInterface
interface Calculator {
  int calculate(int a, int b);
}

public class Lambda2 {
  public static void main(String[] args) {
    Calculator calculator = (a, b) -> a + b;
    System.out.println(calculator.calculate(10, 20));
  }
}
