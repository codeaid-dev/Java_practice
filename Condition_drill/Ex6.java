public class Ex6 {
  public static void main(String[] args) {
    IO.print("所持金 >>");
    int m = new java.util.Scanner(System.in).nextInt();
    IO.print("借りられる金額 >>");
    int f = new java.util.Scanner(System.in).nextInt();
    IO.print("本の値段 >>");
    int b = new java.util.Scanner(System.in).nextInt();
    if (m+f < b) {
      IO.println("購入できません");
    } else if (m >= b) {
      IO.println("0円です");
    } else {
      IO.println((b-m)+"円です");
    }
  }
}
