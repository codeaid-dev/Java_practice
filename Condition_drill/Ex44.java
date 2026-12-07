public class Ex44 {
  public static void main(String[] args) {
    String s = IO.readln("メール>>");
    int index = s.indexOf("@");
    if (index != -1) {
      String check = s.substring(index);
      if (check.indexOf(".") == -1) {
        IO.println("無効なメールアドレス");
      } else {
        IO.println("有効なメールアドレス");
      }
    }
  }
}
