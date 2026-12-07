import utilities.NumUtils;

public class Main {
  void main() {
    NumUtils nu = new NumUtils();
    int n = Integer.parseInt(IO.readln("整数入力 >>"));
    if (nu.isEven(n)) {
      IO.println(n + "は偶数です");
    } else {
      IO.println(n + "は奇数です");
    }
  }
}
