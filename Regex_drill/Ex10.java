public class Ex10 {
  public static void main(String[] args) {
    String str = IO.readln("入力>>");
    if (str.matches("(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!-/:-@\\[-`{-~])[!-~]{8,32}")) {
      IO.println("有効です");
    } else {
      IO.println("無効です");
    }
  }
}
