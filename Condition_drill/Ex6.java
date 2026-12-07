public class Ex6 {
  public static void main(String[] args) {
    int m = Integer.parseInt(IO.readln("所持金 >>"));
    int f = Integer.parseInt(IO.readln("借りられる金額 >>"));
    int b = Integer.parseInt(IO.readln("本の値段 >>"));
    if (m+f < b) {
      IO.println("購入できません");
    } else if (m >= b) {
      IO.println("0円です");
    } else {
      IO.println((b-m)+"円です");
    }
  }
}
