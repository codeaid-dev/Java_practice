import java.util.Scanner;

import utilities.NumUtils;

public class Main {
  void main() {
    NumUtils nu = new NumUtils();
    IO.print("整数入力 >>");
    int n = new Scanner(System.in).nextInt();
//    int n = new Scanner(System.in, "Shift-JIS").nextInt(); //for Windows
    if (nu.isEven(n)) {
      IO.println(n + "は偶数です");
    } else {
      IO.println(n + "は奇数です");
    }
  }
}
