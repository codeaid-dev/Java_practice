import java.util.Scanner;

public class Main {
  void main() {
    String str = IO.readln("入力 >>");
    String[] strArray = str.split(",");
    int[] intArray = new int[strArray.length];
    for (int i=0; i<strArray.length; i++) {
      intArray[i] = Integer.parseInt(strArray[i]);
    }
    IO.println("大きい値："+MathUtil.max(intArray[0],intArray[1]));
    IO.println("最大値："+MathUtil.max(intArray));
    IO.println("小さい値："+MathUtil.min(intArray[0],intArray[1]));
    IO.println("最小値："+MathUtil.min(intArray));
    IO.println("絶対値："+MathUtil.abs(-10));
  }
}
