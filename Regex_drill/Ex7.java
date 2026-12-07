public class Ex7 {
  public static void main(String[] args) {
    String str = IO.readln("入力>>");
    if (str.matches("\\S*")) {
      if (str.length() == 0) {
        IO.println("空です");
      } else {
        IO.println("そうです");
      }
    } else {
      IO.println("空白文字が含まれています");
    }
  }
}
