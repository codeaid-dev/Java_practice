public class Practice1 {
  public static void main(String[] args) {
    int num = Integer.parseInt(IO.readln("数字を入力してください>>"));
    if (num % 2 == 0) {
      IO.println("偶数です");
    } else {
      IO.println("奇数です");
    }
  }
}