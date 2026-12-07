public class Ex44 {
  public static void main(String[] args) {
    IO.print("メール>>");
    String s = new java.util.Scanner(System.in).nextLine();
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
