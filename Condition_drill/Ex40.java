public class Ex40 {
  public static void main(String[] args) {
    int num = Integer.parseInt(IO.readln("入力 >>"));
    for (int i = 0; i < num; i++) {
      IO.print(i % 10);
    }
  }
}
